package Online.Voting.System.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import Online.Voting.System.pojo.Voters;
import Online.Voting.System.services.VotersServices;
@RestController
@RequestMapping("/api/voters")
public class VotersController {
 @Autowired
 private VotersServices votersServices;

 @PostMapping("/register")
 public Voters registerVoter(@RequestBody Voters voter) {
     return votersServices.registerVoters(voter);
 }

 @PostMapping("/login")
 public ResponseEntity<String> login(@RequestBody Voters voter) {
     return votersServices.login(voter.getEmailId(), voter.getPassword());
 }

 @PostMapping("/castvote")
 public ResponseEntity<String> castVote(@RequestBody Map<String, Object> request) {
     Long voterId = Long.valueOf(request.get("voterId").toString());
     String password = request.get("password").toString();

     String message = votersServices.castVote(voterId, password);

     return ResponseEntity.ok(message);
 }
}