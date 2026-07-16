package com.project.jobportal.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.jobportal.entities.User;
import com.project.jobportal.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    //private static List <User> list = new ArrayList<>();

    //static {
    //  list.add(new User(12, "Nikita", "nikita12@gmail.com", "N12@", null, "6204176014", null));
    //   list.add(new User(13, "Sumit", "sumit121@gmail.com", "S13@", null, "9142016144", null));
   //   list.add(new User(15, "Smriti", "smriti123@gmail.com", "Sm15@", null, "7690321114", null));
    //}

    //get all books
    public List<User> getAllUsers(){
        List<User> list=(List<User>)this.userRepository.findAll();
        return list;
    }
    
    //get single book by id
    public User getUserById(int id){

        User user = null;
       // user =  list.stream().filter(e->e.getId()==id).findFirst().get();

       return this.userRepository.findById(id)
             .orElseThrow(() -> new RuntimeException("User not found"));
    
    }

    //adding the user
    public User adduser(User u){
       User result = userRepository.save(u);
        return result;
    }

    //delete user
    public void deleteUser(int uId){
       // list = list.stream().filter(user->user.getId()!=uId).collect(Collectors.toList());
      
       userRepository.deleteById(uId);
    }

    //update user
    public void updateUser(User user,int userId){
      //list = list.stream().map(u->{
      //  if(u.getId()== userId)
      //  {
      //      u.setName(user.getName());
      //      u.setEmail(user.getEmail());
      //      u.setPhone(user.getPhone());
      //  }
      //  return u;
      // }).collect(Collectors.toList());

      user.setId(userId);
      userRepository.save(user);
    }
}
