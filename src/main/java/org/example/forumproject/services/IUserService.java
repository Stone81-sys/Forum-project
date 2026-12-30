package org.example.forumproject.services;

import org.example.forumproject.model.User;

public interface IUserService {
    /**
     * 新增用户
     * @param user
     */
    void createNormalUser(User user);
}
