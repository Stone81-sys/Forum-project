package org.example.forumproject.utils;


import org.apache.commons.codec.digest.DigestUtils;

public class MD5Util {
    /**
     *
     * @param str
     * @return
     */
    public static String md5(String str){
        return DigestUtils.md5Hex(str);
    }

    public static String md5Salt(String str,String salt){
        return md5(md5(str)+salt);
    }
}
