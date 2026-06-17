package utils;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Md5Util {
    public static String encode(String password){
        if (password.length() < 4){
            System.out.println("Password's length < 4");
            return null;
        }

        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] messageDigestArray = messageDigest.digest(password.toLowerCase().getBytes());
            BigInteger bigInteger = new BigInteger(1,messageDigestArray);
             String str = bigInteger.toString(16);
            while(str.length() < 32){
                str = "0" + str;

            }
            return str;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

    }





}

