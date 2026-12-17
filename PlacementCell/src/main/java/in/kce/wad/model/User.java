package in.kce.wad.model;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class User {
	  private int id;
	  private String username, password, email, created;
	  public User() {}
	  public int getId() { return id; }
	  public void setId(int id) { this.id = id; }
	  public String getUsername() { return username; }
	  public void setUsername(String u) { this.username = u; }
	  public String getPassword() { return password; }
	  public void setPassword(String p) { this.password = p; }
	  public String getEmail() { return email; }
	  public void setEmail(String e) { this.email = e; }
	  public String getCreated() { return created; }
	  public void setCreated(String c) { this.created = c; }
	}