package Online.Voting.System.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Voters {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String candidateName;
	private String emailId;
	private String votersID;
	private String password;
	private boolean hasvoted = false;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCandidateName() {
		return candidateName;
	}
	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getVotersID() {
		return votersID;
	}
	public void setVotersID(String votersID) {
		this.votersID = votersID;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public boolean isHasvoted() {
		return hasvoted;
	}
	public void setHasvoted(boolean hasvoted) {
		this.hasvoted = hasvoted;
	}
}