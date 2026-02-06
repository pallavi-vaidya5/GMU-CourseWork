
public class RealRankingService implements RankingService{
//real dependency
	public Rank getRank(Customer C) {
		
		if(C.age>= 55) {
			return new Rank(1);
		}
		else{
			return new Rank(2);
		}
	}

}
