package task.util;

public class TaskManager {

    private String title;
    private String deadline;
    private int priority; // 1=低, 2=中, 3=高
    private static int taskCount;
    
    static {
    	System.out.println("=== Taskクラスを読み込みました ===");
    	taskCount = 0;
    	showTaskCount();
    }
    
    {
    		title = "未設定";
    		deadline = "未定";
    		priority = -1;
    		taskCount++;
    }
    
	// 引数なしのコンストラクター（自分で定義）
    public TaskManager() {
        System.out.println("※未設定のタスクを作成しました");
    }
    
    // 3つの値を受け取るコンストラクター
    public TaskManager(String title, String deadline, int priority) {
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }
    
    public TaskManager(String title) {
    	this.title = title;
    }
    
    public TaskManager(int priority) {
    	this.priority = priority;
    }
    
    public TaskManager(String title,int priority) {
    	this.title = title;
    	this.priority = priority;
    }
    
    public TaskManager(String title, String deadline) {
    	this.title = title;
    	this.deadline = deadline;
    }
    
    
    public void showTask() {
    System.out.println("【タスク】" + title + " / 締め切り: " + deadline + " / 優先度: " + priority);
    }
    
    public void setTitle(String title) {
    	this.title = title;
    }
    
    public void setDeadline(String deadline) {
    	this.deadline = deadline;
    }
    
    public void setPriority(int priority) {
    	this.priority = priority;
    }
    
    public static void showTaskCount() {
    	System.out.println("現在の登録タスク数:" + taskCount + "件");
    }
}

