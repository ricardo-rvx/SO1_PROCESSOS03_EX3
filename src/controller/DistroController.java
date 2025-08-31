package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;


public class DistroController {

	public DistroController() {
		super();
	}
	private String os(){
		return System.getProperty("os.name");
	}
	
	public void exibeDistro() {
		String OS = os();
		
		if(!OS.contains("Linux")) {
			String res = OS+" "+System.getProperty("os.version");
			System.out.println(res);
		}
		String[] cmd = {"cat","/etc/os-release"};
		try {
			Process p = Runtime.getRuntime().exec(cmd);
			BufferedReader buffer = new BufferedReader(new InputStreamReader(p.getInputStream()));
			String linha;
			while((linha = buffer.readLine()) != null) {
				if(linha.startsWith("NAME")) {
					String nomeDistro = linha.split("=")[1].replaceAll("\"", "");
					System.out.println("Nome: "+nomeDistro);
				}else if(linha.startsWith("VERSION=")){
					String versaoDistro = linha.split("=")[1].replaceAll("\"", "");
					System.out.println("Versao: "+versaoDistro);
				}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
	
	}
}
