package Online.Voting.System.DAO;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Online.Voting.System.pojo.Voters;
@Repository
public interface VotersRepository extends JpaRepository<Voters,Long>{
Voters findByemailId(String emailId);




}
