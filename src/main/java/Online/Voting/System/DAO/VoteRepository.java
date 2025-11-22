package Online.Voting.System.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Online.Voting.System.pojo.Vote;


@Repository
public interface VoteRepository extends JpaRepository<Vote, Long>{

	
	

}
