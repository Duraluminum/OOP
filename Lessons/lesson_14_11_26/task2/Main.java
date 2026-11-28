package task2;


public class Main {
    public static void main(String[] args) {
        AuthChain userExistsCheck = new UserExistsHandler();
        AuthChain passwordCheck = new PasswordHandler();
        AuthChain roleCheck = new RoleHandler();

        userExistsCheck.setNextChain(passwordCheck);
        passwordCheck.setNextChain(roleCheck);

        System.out.println("number 1 (sucsessful)");
        AuthRequest validRequest = new AuthRequest("admin", "12345", "ADMIN");
        userExistsCheck.check(validRequest);

        System.out.println("number 2(error)");
        AuthRequest wrongPassRequest = new AuthRequest("admin", "00000", "ADMIN");
        userExistsCheck.check(wrongPassRequest);

        System.out.println("number 3 (havent role)");
        AuthRequest wrongRoleRequest = new AuthRequest("admin", "12345", "GUEST");
        userExistsCheck.check(wrongRoleRequest);
    }

}


class AuthRequest {
    private String username;
    private String password;
    private String role;

    public AuthRequest(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }
}

interface AuthChain {
    void setNextChain(AuthChain nextChain);
    boolean check(AuthRequest request);
}

abstract class BaseAuthHandler implements AuthChain {
    protected AuthChain next;

    @Override 
    public void setNextChain(AuthChain nextChain) {
        this.next = nextChain;
    }

    protected boolean checkNext(AuthRequest request) {
        if (next == null) {
            System.out.println("all check pass!");
            return true;
        }
        return next.check(request);
    }
}

class UserExistsHandler extends BaseAuthHandler {
    @Override 
    public boolean check(AuthRequest request) {
        if ("admin".equals(request.getUsername())) {
            System.out.println("ok" + request.getUsername() + "find");
            return checkNext(request);
        }
        else {
            System.out.println("user not found");
            return false;
        }
    } 
}

class PasswordHandler extends BaseAuthHandler {
    @Override 
    public boolean check(AuthRequest request) {
        if ("12345".equals(request.getPassword())) {
            System.out.println("ok" + request.getPassword() + "right");
            return checkNext(request);
        }
        else {
            System.out.println("wrong password");
            return false;
        }
    } 
}

class RoleHandler extends BaseAuthHandler {
    @Override 
    public boolean check(AuthRequest request) {
        if ("ADMIN".equals(request.getRole())) {
            System.out.println("ok");
            return checkNext(request);
        }
        else {
            System.out.println("error/");
            return false;
        }
    } 
}