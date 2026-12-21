import javax.swing.*;
import java.io.*;

public class PlayerData
{
	private String ign,id,team,game,status;
	private File file;
	private FileWriter fw;
	
	public PlayerData()
	{
	}
	
	public PlayerData(String ign,String id,String team,String game,String status)
	{
		this.ign=ign;
		this.id=id;
		this.team=team;
		this.game=game;
		this.status=status;
	}
	
	public void insertInfo()
	{
		try
		{
			file=new File("players.txt");
			if(!file.exists())
			{
				file.createNewFile();
			}
			
			int lines=0;
			FileReader fr=new FileReader(file);
			BufferedReader br=new BufferedReader(fr);
			String line;
			while((line=br.readLine())!=null)
			{
				if(!line.isEmpty())
				{
					lines++;
				}
			}
			
			int playerNo=(lines/6)+1;
			
			fw=new FileWriter(file,true);
			fw.write("Player "+playerNo+" Information \n");
			fw.write("IGN: "+ign+"\n");
			fw.write("ID: "+id+"\n");
			fw.write("Team: "+team+"\n");
			fw.write("Game: "+game+"\n");
			fw.write(status+"\n\n");
			
			fw.flush();
			fw.close();
		}
		catch(IOException ie)
		{
			JOptionPane.showMessageDialog(null,"Error");
		}
	}
}