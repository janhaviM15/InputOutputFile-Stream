package IO;

import java.io.FileInputStream;

public class FileInputStreamEx 
{
		public static void main(String[] args) 
		{
		try
		{
			
			FileInputStream file = new FileInputStream("D:\\HELLO.txt");
			int i = file.read();
			while((i=file.read())!=-1)
			{
			System.out.print((char)i);
			}
			file.close();
			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
