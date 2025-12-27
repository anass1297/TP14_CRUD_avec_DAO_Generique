package ma.projet;

import ma.projet.bean.Profile;
import ma.projet.bean.Utilisateur;
import ma.projet.services.ProfileService;
import ma.projet.services.UserService;

import java.util.List;

public class TestApp {

    public static void main(String[] args) {

        ProfileService ps = new ProfileService();
        UserService us = new UserService();

        // CREATE
        Profile mn = ps.create("MN", "Manager");
        Profile cp = ps.create("CP", "Chef de projet");

        us.create("youssef", "pwd1", mn);
        us.create("fatima", "pwd2", cp);
        us.create("omar", "pwd3", mn);

      
        System.out.println("Profils : " + ps.findAll());
        System.out.println("Utilisateurs : " + us.findAll());

      
        mn.setDescription("Manager confirmé");
        ps.update(mn);

        Utilisateur u2 = us.findById(2);
        u2.setPassword("newPwd");
        us.update(u2);

  
        us.delete(1);
        ps.delete(cp.getId());

      
        System.out.println("\nManagers :");
        List<Utilisateur> managers = us.findByProfile(mn);
        managers.forEach(System.out::println);
    }
}
