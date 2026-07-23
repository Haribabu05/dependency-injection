
public class TESTAOP {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		 
		ApplicationContext context = new ClassPathXmlApplicationContext("com/howtodoinjava/aop/applicationContext.xml");
		
		EmployeeManager manager = context.getBean(EmployeeManager.class);
		
		manager.getEmployeeId(1);
				
	}
}
