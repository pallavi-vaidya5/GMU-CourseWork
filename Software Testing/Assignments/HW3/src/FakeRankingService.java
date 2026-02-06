import java.util.ArrayList;
import java.util.List;

public class FakeRankingService implements RankingService {
//dependency using test doubles
	public Rank getRank(Customer C) {
		// TODO Auto-generated method stub
		
		 List<String> CustNames = new ArrayList<>();
		 CustNames.add("Harry Potter");
		 CustNames.add("Hermione");
		 CustNames.add("Ron");
		 CustNames.add("Hagrid");
		 
		 
		 
		if(CustNames.contains(C.name)) {
			return new Rank(1);
		}
		else {
			return new Rank(2);
		}
		
	}

}
