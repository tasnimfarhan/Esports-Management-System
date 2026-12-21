import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class PlayerForm extends JFrame implements ActionListener
{
	private JPanel panel;
	private JLabel label1,label2,label3,label4,label5,label6,label7,labelPic;
	private JTextField tf1,tf2,tf3;
	private JComboBox cb;
	private JRadioButton rb1,rb2;
	private ButtonGroup bg;
	private JCheckBox chb1,chb2,chb3;
	private JTable table;
	private DefaultTableModel model;
	private File file;
	private JButton saveButton,closeButton;
	private ImageIcon img;
	private Font titleFont,defaultFont,buttonFont;
	private Color c1,c2,c3,c4,c5;
	
	public PlayerForm()
	{
		super("Esports Management System");
		super.setBounds(1000,500,850,900);
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		panel=new JPanel();
		panel.setLayout(null);
		
		c1=new Color(0,0,0);
		c2=new Color(255,255,255);
		c3=new Color(185,35,45);
		c4=new Color(45,45,50);
		c5=new Color(210,242,248);
		
		titleFont=new Font("Cambria",Font.BOLD,30);
		defaultFont=new Font("Arial",Font.PLAIN,18);
		buttonFont=new Font("Cambria",Font.BOLD,18);
		
		panel.setBackground(c1);
		
		label1=new JLabel("Player Form");
		label1.setBounds(320,30,220,40);
		label1.setFont(titleFont);
		label1.setForeground(c2);
		panel.add(label1);
		
		label2=new JLabel("In-Game Name:");
		label2.setBounds(50,110,180,35);
		label2.setFont(defaultFont);
		label2.setForeground(c2);
		panel.add(label2);
		
		label3=new JLabel("Player ID:");
		label3.setBounds(50,160,180,35);
		label3.setFont(defaultFont);
		label3.setForeground(c2);
		panel.add(label3);
		
		label4=new JLabel("Team Name:");
		label4.setBounds(50,210,180,35);
		label4.setFont(defaultFont);
		label4.setForeground(c2);
		panel.add(label4);
		
		label5=new JLabel("Game:");
		label5.setBounds(50,260,180,35);
		label5.setFont(defaultFont);
		label5.setForeground(c2);
		panel.add(label5);
		
		label6=new JLabel("Roster Status:");
		label6.setBounds(50,310,180,35);
		label6.setFont(defaultFont);
		label6.setForeground(c2);
		panel.add(label6);
		
		label7=new JLabel("Tournament Mode:");
		label7.setBounds(50,360,180,35);
		label7.setFont(defaultFont);
		label7.setForeground(c2);
		panel.add(label7);
		
		tf1=new JTextField();
		tf1.setBounds(240,110,250,35);
		tf1.setFont(defaultFont);
		tf1.setBackground(c5);
		panel.add(tf1);
		
		tf2=new JTextField();
		tf2.setBounds(240,160,250,35);
		tf2.setFont(defaultFont);
		tf2.setBackground(c5);
		panel.add(tf2);
		
		tf3=new JTextField();
		tf3.setBounds(240,210,250,35);
		tf3.setFont(defaultFont);
		tf3.setBackground(c5);
		panel.add(tf3);
		
		String games[]=new String[] {"","Valorant","CS2","Dota 2","PUBG"};
		cb=new JComboBox(games);
		cb.setBounds(240,260,250,35);
		cb.setFont(defaultFont);
		cb.setBackground(c5);
		panel.add(cb);
		
		rb1=new JRadioButton("Starter");
		rb1.setBounds(240,310,110,35);
		rb1.setFont(defaultFont);
		rb1.setBackground(c1);
		rb1.setForeground(c2);
		panel.add(rb1);
		
		rb2=new JRadioButton("Substitute");
		rb2.setBounds(360,310,130,35);
		rb2.setFont(defaultFont);
		rb2.setBackground(c1);
		rb2.setForeground(c2);
		panel.add(rb2);
		
		bg=new ButtonGroup();
		bg.add(rb1);
		bg.add(rb2);
		
		chb1=new JCheckBox("LAN");
		chb1.setBounds(240,360,80,35);
		chb1.setFont(defaultFont);
		chb1.setBackground(c1);
		chb1.setForeground(c2);
		panel.add(chb1);
		
		chb2=new JCheckBox("Online");
		chb2.setBounds(320,360,95,35);
		chb2.setFont(defaultFont);
		chb2.setBackground(c1);
		chb2.setForeground(c2);
		panel.add(chb2);
		
		chb3=new JCheckBox("Scrims");
		chb3.setBounds(415,360,100,35);
		chb3.setFont(defaultFont);
		chb3.setBackground(c1);
		chb3.setForeground(c2);
		panel.add(chb3);
		
		saveButton=new JButton("Save");
		saveButton.setBounds(250,770,150,45);
		saveButton.setFont(buttonFont);
		saveButton.setBackground(c3);
		saveButton.setForeground(c2);
		panel.add(saveButton);
		saveButton.addActionListener(this);
		
		closeButton=new JButton("Close");
		closeButton.setBounds(440,770,150,45);
		closeButton.setFont(buttonFont);
		closeButton.setBackground(c4);
		closeButton.setForeground(c2);
		panel.add(closeButton);
		closeButton.addActionListener(this);
		
		String columns[]=new String[] {"In-Game Name","Player ID","Team Name","Game","Status"};
		model=new DefaultTableModel(columns,0);
		table=new JTable(model);
		table.setFont(defaultFont);
		table.setRowHeight(25);
		
		JScrollPane scroll=new JScrollPane(table);
		scroll.setBounds(50,430,720,300);
		panel.add(scroll);
		
		img=new ImageIcon("DeSync.png");
		labelPic=new JLabel(img);
		labelPic.setBounds(525,75,260,260);
		panel.add(labelPic);
		
		super.add(panel);
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==closeButton)
		{
			System.exit(0);
		}
		if(ae.getSource()==saveButton)
		{
			String ign,id,team,game,status;
			ign=tf1.getText();
			id=tf2.getText();
			team=tf3.getText();
			game=cb.getSelectedItem().toString();
			
			if(rb1.isSelected())
			{
				status=rb1.getText();
			}
			else if(rb2.isSelected())
			{
				status=rb2.getText();
			}
			else
			{
				status="";
			}
			
			if(ign.isEmpty() || id.isEmpty() || game.isEmpty() || status.isEmpty())
			{
				JOptionPane.showMessageDialog(this,"Please fill up the required fields");
			}
			else
			{
				JOptionPane.showMessageDialog(this,"Submitted");
				PlayerData obj=new PlayerData(ign,id,team,game,status);
				obj.insertInfo();
				showInfo();
				
				tf1.setText("");
				tf2.setText("");
				tf3.setText("");
				cb.setSelectedIndex(0);
				bg.clearSelection();
				chb1.setSelected(false);
				chb2.setSelected(false);
				chb3.setSelected(false);
			}
		}
	}
	
	private void showInfo()
	{
		try
		{
			model.setRowCount(0);
			file=new File("players.txt");
			if(file.exists())
			{
				FileReader fr=new FileReader(file);
				BufferedReader br=new BufferedReader(fr);
				
				String line;
				while((line=br.readLine())!=null)
				{
					if(!line.isEmpty())
					{
					    String ign=br.readLine().substring(5);
					    String id=br.readLine().substring(4);
					    String team=br.readLine().substring(6);
					    String game=br.readLine().substring(6);
					    String status=br.readLine();
					
					    model.addRow(new String[] {ign,id,team,game,status});
					}
				}
			}
		}
		catch(IOException ie)
		{
			JOptionPane.showMessageDialog(null,"Error");
		}
	}
}
	
	
	
			
		
		
		
		
		
		
		
		
		
		
		
