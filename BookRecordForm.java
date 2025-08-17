package bookrecordmanagementsystem;
import javax.swing.*;
import java.awt.event.*;
import java.security.PublicKey;

public class BookRecordForm {
    private JFrame frame;
    private  JLabel id,title,author,publisher,price;
    private JButton store;
    private JTextField id1,title1,author1,publisher1,price1;
    private JTable table;
    public void initComponent(){
        frame=new JFrame("Book Record System");
        frame.setSize(500,700);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        id=new JLabel("ID");
        id.setBounds(20,20,70,20);
        frame.add(id);
        id1=new JTextField("Enter id");
        id1.setBounds(20,50,100,20);
        frame.add(id1);
        title=new JLabel("Title");
        title.setBounds(20,80,70,20);
        frame.add(title);
        title1=new JTextField("Enter Title");
        title1.setBounds(20,110,100,20);
        frame.add(title1);
        author=new JLabel("Author");
        author.setBounds(20,140,70,20);
        frame.add(author);
        author1=new JTextField("Enter Author");
        author1.setBounds(20,170,100,20);
        frame.add(author1);
        publisher=new JLabel("Publisher");
        publisher.setBounds(20,200,70,20);
        frame.add(publisher);
        publisher1=new JTextField("Enter Publisher");
        publisher1.setBounds(20,230,100,20);
        frame.add(publisher1);
        price=new JLabel("Price");
        price.setBounds(20,260,100,20);
        frame.add(price);
        price1=new JTextField("Enter Price");
        price1.setBounds(20,290,100,20);
        frame.add(price1);
        store=new JButton("Store");
        store.setBounds(20,320,100,20);
        frame.add(store);
        table=new JTable();
        

    }
    public BookRecordForm(){
        initComponent();
    }
}
