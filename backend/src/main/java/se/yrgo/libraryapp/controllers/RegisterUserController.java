package se.yrgo.libraryapp.controllers;

import javax.inject.Inject;

import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;

import io.jooby.annotations.GET;
import io.jooby.annotations.POST;
import io.jooby.annotations.Path;
import io.jooby.annotations.QueryParam;
import se.yrgo.libraryapp.dao.UserDao;
import se.yrgo.libraryapp.entities.forms.RegisterUserData;
import se.yrgo.libraryapp.validators.RealName;
import se.yrgo.libraryapp.validators.Username;

@Path("/register")
public class RegisterUserController {
    private UserDao userDao;

    @Inject
    RegisterUserController(UserDao userDao) {
        this.userDao = userDao;
    }

    @POST
    public boolean register(RegisterUserData userData) {
        if (Username.validate(userData.getName()) && RealName.validate(userData.getRealName())) {
            // skapa en password hash grej
            Argon2PasswordEncoder encoder = new Argon2PasswordEncoder();
            String passwordHash = encoder.encode(userData.getPassword());

            return userDao.saveToDb(userData.getName(), userData.getRealName(), userData.getPassword(), passwordHash);
        }

        return false;
    }

    @GET
    @Path("/available")
    public boolean isNameAvailable(@QueryParam String name) {
        return userDao.isNameAvailable(name);
    }
}
