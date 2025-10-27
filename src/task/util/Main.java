package task.util;

public class Main {

	public static void main(String[] args) {
		
		TaskManager t1 = new TaskManager();
		TaskManager t2 = new TaskManager("期末試験勉強");
		TaskManager t3 = new TaskManager("Javaブロンズ資格試験", 2);
		TaskManager t4 = new TaskManager("環境プログラミングⅠ試験勉強","10月29日", 3);
	
		t1.showTask();
		t2.showTask();
		t3.showTask();
		t4.showTask();
		
		t1.setTitle ("大学祭に参加");
		t1.setDeadline ("11月1日");
		t1.setPriority (3);
		
		t2.setDeadline ("1月10日");
		t2.setPriority (1);
		
		t3.setDeadline ("12月31日");
		
		System.out.println("更新情報の表示");
		t1.showTask();
		t2.showTask();
		t3.showTask();
		
		TaskManager.showTaskCount();
	}
	
}
