import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(AppConfig.class);

		HelloWorld bean1 = (HelloWorld) context.getBean("helloworld");
		HelloWorld bean2 = (HelloWorld) context.getBean("helloworld");

		Cat cat1 = (Cat) context.getBean("cat");
		Cat cat2 = (Cat) context.getBean("cat");

		System.out.println("HelloWorld beans are the same: " + (bean1 == bean2));
		System.out.println("Cat beans are the same: " + (cat1 == cat2));

		context.close();
	}
}