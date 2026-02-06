
public class ReservationService {
 private RankingService rankingService;
 
	public void setRankingService(RankingService rankingService) {
		
		this.rankingService= rankingService;
	}
	
	
	public void reserve (Customer customer) {
	//	RankingService rankingService= new RankingService();  // create a ranking service
	
		Rank CustRank = rankingService.getRank(customer);
		if(CustRank.rank == 1) {
			customer.boardingGroup = "Group1";
			System.out.println("Group 1");
		}
		else {
			customer.boardingGroup = "Group2";
			System.out.println("Group 2");
		}
		
		
		
}
}