package vn.tity.web_ban_sach_Spring_boot_Backend.security;

public class Endpoints {


    public static final String front_end_host = "http://localhost:3000";

    public static final String [] PUBLIC_GET_ENDPOINS ={
            "/book",
            "/book/**",
            "/image",
            "/image/**",
            "/user/search/existsByUserName",
            "/user/search/existsByEmail",
            "/account/activate",


    };

    public static final String [] PUBLIC_POST_ENDPOINS ={
            "/account/register",
            "/account/login",


    };


    public static final String [] ADMIN_GET_ENDPOINS ={
            "/user",
            "/user/**",

    };


    public static final String [] ADMIN_POST_ENDPOINS ={
            "/book",


    };




}
