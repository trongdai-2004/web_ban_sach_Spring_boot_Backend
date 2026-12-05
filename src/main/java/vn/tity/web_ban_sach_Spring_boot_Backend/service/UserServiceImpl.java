package vn.tity.web_ban_sach_Spring_boot_Backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import vn.tity.web_ban_sach_Spring_boot_Backend.dao.RoleRepository;
import vn.tity.web_ban_sach_Spring_boot_Backend.dao.UserRepository;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.Role;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;

import java.beans.SimpleBeanInfo;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;


    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }
    @Override
    public User findByUsername(String username) {
        return userRepository.findByUserName((username));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByUserName(username);
        if(user == null){
            throw new UsernameNotFoundException("tài khoản không tồn tại");

        }
        org.springframework.security.core.userdetails.User newuser = new org.springframework.security.core.userdetails.User(user.getUserName(), user.getPassword(), rolesToAuthorities(user.getListRole()));

        return newuser;
    }

        private Collection<? extends GrantedAuthority> rolesToAuthorities(Collection<Role>roles){
          return roles.stream().map(role -> new SimpleGrantedAuthority(role.getRoleName())).collect(Collectors.toList());
        }


}
