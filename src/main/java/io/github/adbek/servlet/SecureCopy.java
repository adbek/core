package io.github.adbek.servlet;

import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.firebase.auth.UserRecord;

import io.github.adbek.exceptions.HttpError;
import io.github.adbek.kit.Kit;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SecureCopy extends SecureEndpoint{

    private static final long serialVersionUID = 1L;

    protected Map<String,Object> process(UserRecord user, HttpServletRequest request, HttpServletResponse response) throws HttpError, InterruptedException, ExecutionException{

        Map<String,Object> success = Kit.toMap("status","success");

        return success;
    }
}
