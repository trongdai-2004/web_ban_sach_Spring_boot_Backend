package vn.tity.web_ban_sach_Spring_boot_Backend.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.impl.crypto.MacProvider;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.websocket.Decoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.Role;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;

import java.security.Key;
import java.util.*;
import java.util.function.Function;

@Component
public class JwtService {
    public static final String SECRET = "a7f3c9e2b8d14f605e9a2c7d3b6f814c9e5a0d2b7f3c6a184d9e2b5f7c0a631e";

    @Autowired
    private UserService userService;

    // tạo jwwt dựa trên userName
     public String generateToken(String userName){
         Map<String,Object>claims = new HashMap<>();
         User user = userService.findByUsername(userName);

         boolean isAdmin = false;
         boolean isStaff = false;
         boolean isUser = false;
         if(user!=null && user.getListRole().size()>0){
           List<Role> list =  user.getListRole();
           for (Role q: list){
               if(q.getRoleName().equals("ADMIN")){
                    isAdmin = true;
               }

               if(q.getRoleName().equals("STAFF")){
                    isStaff = true;
               }

               if(q.getRoleName().equals("USER")){
                   isUser = true;
               }
           }
             claims.put("isAdmin", isAdmin);
             claims.put("isStaff", isStaff);
             claims.put("isUser", isUser);


         }
         return createToken (claims, userName);
     }

     // tạo Jwt với cac claims đã chọn

    private String createToken(Map<String, Object> claims, String userName) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userName)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 30 * 60 * 1000))
                .signWith(SignatureAlgorithm.HS256, getSigneKey())
                .compact();
    }

    // Lấy serect key
    private Key getSigneKey(){
         byte[] keyBytes = Decoders.BASE64.decode(SECRET);
         return Keys.hmacShaKeyFor(keyBytes);

    }

    // trích xuất thông tin
    private Claims extractAllClaím(String token){

         return Jwts.parser().setSigningKey(getSigneKey()).parseClaimsJws(token).getBody();

    }

    // Trích xuất thông tin cho 1 claims
    public <T> T extractClaim(String token, Function<Claims, T> claimsTFunction){
         final Claims claims = extractAllClaím(token);
         return claimsTFunction.apply(claims);
    }

    // kiểm tra thời gian hết hạn từu Jwt
    public Date extractExpiration(String token){
         return extractClaim(token, Claims::getExpiration);

    }

    // kiểm tra thời gian hết hạn từu Jwt
    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject);

    }

    // kiểm tra jwt đã hết hạn

    private Boolean isTokenExpired(String token){
         return extractExpiration(token).before(new Date());
    }

    // Kiểm tra tính hợp lệ của token
    public Boolean validateToken(String token, UserDetails userDetails){
        final String userName = extractUsername(token);
        return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));

    }
}
