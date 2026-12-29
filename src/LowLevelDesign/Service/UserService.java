package LowLevelDesign.Service;

import LowLevelDesign.Models.User;

import java.util.HashMap;
import java.util.Map;

//Register and Retrieve User
public class UserService {
    private Map<String, User> userMap;

    public UserService(){
        this.userMap= new HashMap<>();
    }

    //register user
    public void registerUser(User user){
        if(userMap.containsKey(user.getUserId())){
            System.out.println("User Already Exists");
            return;
        }
        userMap.put(user.getUserId(),user);
        System.out.println("User Successfully Added..!!");
    }

    public User getUser(String userId){
        return userMap.get(userId);
    }

    //get all users
    public Map<String,User> getAllUsers(){
        return new HashMap<>(userMap);
    }
}
