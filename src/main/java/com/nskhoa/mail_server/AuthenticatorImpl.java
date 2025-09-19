package com.nskhoa.mail_server;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;

public class AuthenticatorImpl extends Authenticator {
    String username;
    String password;

    @Override
    protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(username, password);
    }

    public AuthenticatorImpl() {
        super();
    }

    public AuthenticatorImpl(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
