package extendedapplication;
import java.util.ArrayList;
import java.util.List;

import javafx.animation.AnimationTimer;
import javafx.application.*;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;

public class ConstellationsEvolution extends Application {
	int pulse = 0,limit=0; double speed = 299_000_000.0, distance=0.0; //m/s 
	@Override
	public void start(Stage stg) throws Exception {
		
		Pane cpane = new Pane();
		int w=1450, h=760;
		List<Constellation> constellations = new ArrayList<Constellation>();
		cpane.setStyle("-fx-background-color: linear-gradient(black, #1f1f1f);");
		cpane.setPrefSize(w, h);
		String [] constellationsname = "Cassiopeia".split(",");
		//Cassiopeia
		
		
		String [] cassiopeiastars = "Alpha,Beta,Gamma,Delta,Epsilon".split(",");
		int [] cassiopeiadists = {228,54,613,99,442};
		double [] cassiopeiamags = {2.24,2.28,2.47,2.68,3.35};
		int [] cassiopeiaxs = {12,15,10,7,2};
		int [] cassiopeiays = {10,6,4,4,2};
		// Right ascension proper motion
		double[] cassiopeiaxmas = {50.88, 523.5, 25.17, 296.57, 29.587};

		// Declination proper motion
		double[] cassiopeiaymas = {-32.13, -179.77, -3.92, -49.22, -18.387};
		
		Constellation cassiopeia = new Constellation();
		cassiopeia.relx=((w/24)*20);cassiopeia.rely=(h/9)*4;cassiopeia.name= "cassiopeia";
		for (int i =0; i<cassiopeiastars.length; i++) {
			int idx = i;
			Star star = new Star(cassiopeiastars[idx],cassiopeiadists[idx], cassiopeiamags[idx], new V2D(cassiopeiaxs[idx],cassiopeiays[idx]));
			cassiopeia.stars.add(star);
		}
		cassiopeia.xmas=cassiopeiaxmas;
		cassiopeia.ymas=cassiopeiaymas;
		constellations.add(cassiopeia);
		
		List<Circle> circlesl = new ArrayList<Circle>();
		//Taurus
		String [] taurusstars = "Adelbaran,Beta,Alcyone A,Sigma,Theta,Lambda,Epsilon,Omicron,Atlas A,Gamma,Electra".split(",");

		int [] taurusdists = {65,131,368,417,149,370,155,211,380,154,372};
		double [] taurusmags = {0.87,1.65,2.85,2.97,3.40,3.41,3.53,3.61,3.62,3.65,3.71};
		int [] taurusxs = {8,3,10,9,8,15,2,10,10,10,10};
		int [] taurusys = {10,3,10,10,9,15,5,10,10,10,10};
		// Right ascension proper motion
		double[] taurusxmas = {1.0, 22.76, 1.0, 1.0, 1.0, -8.02, 107.526, -67.04, 1.0, 115.29, 1.0};

		// Declination proper motion
		double[] taurusymas = {1.0, -173.58, 1.0, 1.0, 1.0, -14.42, -36.2, -78.04, 1.0, -23.86, 1.0};
		
		Constellation taurus = new Constellation();
		taurus.relx=((w/24)*19);taurus.rely=(h/9)*4;taurus.name= "Taurus";
		for (int i =0; i<taurusstars.length; i++) {
			int idx = i;
			Star star = new Star(taurusstars[idx],taurusdists[idx], taurusmags[idx], new V2D(taurusxs[idx],taurusys[idx]));
			taurus.stars.add(star);
			

		}
		taurus.xmas=taurusxmas;
		taurus.ymas=taurusymas;
		constellations.add(taurus);
		
		//Orion
		String [] orionstars = "Rigel,Betelgeuse,Bellatrix,Alnilam,Alnitak A,Saiph,Mintaka AB,Iota".split(",");

		int [] oriondists = {773,643,243,1342,817,721,916,1325};
		double [] orionmags = {0.18,0.42,1.64,1.69,1.88,2.07,2.20,2.75};
		int [] orionxs = {8,1,5,4,3,2,5,3};
		int [] orionys = {10,1,2,6,7,11,5,-1};
		double[] orionxmas = {1.31, 26.42, -8.11, 1.49, 1.0, 1.46, 1.0, 1.42};
		double[] orionymas = {0.5, 9.6, -12.88, -1.06, 1.0, -1.28, 1.0, -0.46};
		Constellation orion = new Constellation();
		orion.relx=((w/24)*14);orion.rely=(h/9)*6;orion.name= "Orion";
		for (int i =0; i<orionstars.length; i++) {
			int idx = i;
			Star star = new Star(orionstars[idx],oriondists[idx], orionmags[idx], new V2D(orionxs[idx],orionys[idx]));
			orion.stars.add(star);
		}
		orion.xmas=orionxmas;
		orion.ymas=orionymas;
		constellations.add(orion);
		
		//Auriga
		String [] aurigastars = "Capella,Beta,Theta,Iota,Epsilon,Eta,Sigma,Delta".split(",");

		int [] aurigadists = {42,82,173,512,2037,219,787,140};
		double [] aurigamags = {0.08,1.9,2.6,2.69,3.03,3.18,3.69,3.72};
		int [] aurigaxs = {14,7,7,16,15,15,15,7};
		int [] aurigays = {6,7,11,17,8,9,9,1};
		// Right ascension proper motion
		double[] aurigaxmas = {75.52, -56.44, 43.63, 3.817, -0.86, 31.45, -0.564, 85.814};

		// Declination proper motion
		double[] aurigaymas = {-427.11, -0.95, -73.79, -17.786, -2.66, -67.87, -10.953, -142.928};		
				Constellation auriga = new Constellation();
				auriga.relx=((w/24)*13);auriga.rely=(int) ((h/9)*6.5);auriga.name= "Auriga";
				for (int i =0; i<aurigastars.length; i++) {
					int idx = i;
					Star star = new Star(aurigastars[idx],
							aurigadists[idx], 
							aurigamags[idx]
									, new V2D(aurigaxs[idx],
											aurigays[idx]));
					auriga.stars.add(star);
				}
				auriga.xmas=aurigaxmas;
				auriga.ymas=aurigaymas;
				constellations.add(auriga);
		
				
		//Cancer
				String [] cancerstars = "Beta,Delta,Iota,Alpha,Gamma".split(",");

				int [] cancerdists = {290,136,298,173,181};
				double [] cancermags = {3.53,3.94,4.03,4.26,4.66};
				int [] cancerxs = {13,6,5,2,6};
				int [] cancerys = {15,9,2,13,7};
				// Right ascension proper motion
				double[] cancerxmas = {-46.82, -18.435, -22.07, 42.181, -105.76};

				// Declination proper motion
				double[] cancerymas = {-49.24, -227.813, -43.699, -31.16, -39.157};
				Constellation cancer = new Constellation();
				cancer.relx=((w/24)*11);cancer.rely=(int) ((h/9)*7);cancer.name= "cancer";
				for (int i =0; i<cancerstars.length; i++) {
					int idx = i;
					Star star = new Star(cancerstars[idx],cancerdists[idx], cancermags[idx], new V2D(cancerxs[idx],cancerys[idx]));
					cancer.stars.add(star);
				}
				constellations.add(cancer);
				cancer.xmas=cancerxmas;
				cancer.ymas=cancerymas;
		//Leo
				String [] leostars = "Regulus,Denebola,Gamma,Delta,Epsilon,Theta,Zeta,Eta,Mi,Iota,Sigma,Lambda,Kappa".split(",");

				int [] leodists = {77,36,126,58,251,178,260,2131,130,133,79,214,336,213};
				double [] leomags = {1.36,2.14,2.37,2.56,2.97,3.33,3.43,3.48,3.8,3.88,4.0,4.32,4.47};
				int [] leoxs = {15,1,12,4,17,4,12,19,12,3,4,22,23};//12
				int [] leoys = {13,11,7,7,5,10,9,7,7,2,14,17,4,1};//11
				
				double[] leoxmas = {-248.73, -497.68, 304.3, 143.42, -45.61, -60.31, 18.39, -2.8, -217.31, 141.45, -91.76, -20.17, 48.2};

				// Declination proper motion
				double[] leoymas = {5.59, -114.67, -154.28, -129.88, -9.21, -79.1, -6.84, -1.82, -54.26, -79.14, -12.83, -39.47, 16.2};
				
				Constellation leo = new Constellation();
				leo.relx=((w/24)*10);leo.rely=(int) ((h/9)*7.5);leo.name= "leo";
				for (int i =0; i<leostars.length; i++) {
					int idx = i;
					Star star = new Star(leostars[idx],
							leodists[idx],
							leomags[idx], 
							new V2D(leoxs[idx],
									leoys[idx]));
					leo.stars.add(star);
				}
				leo.xmas=leoxmas;
				leo.ymas=leoymas;
				constellations.add(leo);
				//Cepheus
				String [] cepheusstars = "Adelbaran (Alpha),Alfrik (Beta), Errai (Gamma),Zeta,Theta,Iota,Delta,Epsilon,Mi".split(",");

				int [] cepheusdists = {49,595,45,726,47,115,887,84,5258};
				double [] cepheusmags = {2.45,3.23,3.21,3.39,3.41,3.5,4.07,4.18,4.23};
				int [] cepheusxs = {12,8,0,6,14,4,3,3,3};
				int [] cepheusys = {12,5,0,18,11,8,18,18,18};
				// Right ascension proper motion
				double[] cepheusxmas = {150.55, 12.54, 13.359, 34.798, -65.89, 15.35, 423.159, 3.439};

				// Declination proper motion
				double[] cepheusymas = {49.09, 8.39, 5.275, -13.904, -125.17, 3.52, 52.691, -4.108};
				Constellation cepheus = new Constellation();
				cepheus.relx=((w/24)*21);cepheus.rely=(int) ((h/9)*2);cepheus.name= "Cepheus";
				for (int i =0; i<cepheusstars.length; i++) {
					int idx = i;
					Star star = new Star(cepheusstars[idx],
							cepheusdists[idx],
							cepheusmags[idx], 
							new V2D(cepheusxs[idx],
									cepheusys[idx]));
					cepheus.stars.add(star);
				}
				cepheus.xmas=cepheusxmas;
				cepheus.ymas=cepheusymas;
				constellations.add(cepheus);

		for(int i =0; i<constellations.size(); i++) {
			List<Star> list = constellations.get(i).stars;
			Constellation cn = constellations.get(i);
			double clx = cn.relx,cly=cn.rely;
			for(int j =0;j<list.size();j++) {
				int id = j;
				Circle c = new Circle();
				Pane p = new Pane();
				
				Star s = list.get(id);
				double radius = Math.abs(3-list.get(id).magnitude);
				p.setShape(c);p.setStyle("-fx-background-color: white;");
				c.setRadius(radius);
				c.setFill(Color.WHITE);
				p.setPrefSize(radius, radius);
				double slx = clx+(s.pos().x*3),sly=cly+(s.pos().y*3);
				p.setLayoutX(slx);p.setLayoutY(sly);
				circlesl.add(c);

				cpane.getChildren().add(c);
			}
		}
		Scene sc = new Scene(cpane);
		stg.setScene(sc);
		stg.setTitle("Constellations evolution");
		stg.show();
		
		
		Button ma300= new Button("+300 Ma"),ma200= new Button("+200 Ma"), ma100= new Button("+100 Ma"), present = new Button("Present"),
				paleogene = new Button("Paleogene"),cretaceous = new Button("Cretaceous"),jurassic=  new Button("Jurassic"),triassic= new Button("Triassic");
		
		Button [] eonbtns = {triassic,jurassic,cretaceous,paleogene,present,ma100,ma200,ma300};
		
		HBox buttonsBox = new HBox(2);
		int [] limits = {-225,-173,-100,-43,0,100,200,300};
		for(int i =0; i<eonbtns.length; i++) {
			int id=i;
			Button b = eonbtns[id];
			b.setStyle("-fx-background-color: linear-gradient(#1e1e1e,#3f3f3f); -fx-text-fill:white;");
			buttonsBox.getChildren().add(b);
			b.setOnAction(ev->limit=limits[id]);
		}
		
		Label [] currentState = {new Label ("0"), new Label(" Ma "), new Label("years ago")};
		currentState[0].setStyle("-fx-font-family: 'System';-fx-font-size: 20px; -fx-text-fill: green");
		currentState[1].setStyle("-fx-font-family: 'Consolas';-fx-font-size: 16px; -fx-text-fill: lightblue");
		currentState[2].setStyle("-fx-font-family: 'Arial';-fx-font-size: 14px; -fx-text-fill: white");
		
		HBox labels = new HBox(1,currentState);
		
		labels.setLayoutX(w-200);
		labels.setLayoutY(50);
		
		sc.addEventHandler(KeyEvent.KEY_PRESSED, ev->{
			switch(ev.getCode()) {
			case javafx.scene.input.KeyCode.Q->{
				speed+=0.5;
			}
			case javafx.scene.input.KeyCode.A->{
				if(speed>0)speed-=0.5;
			}
			
			case javafx.scene.input.KeyCode.W->{
				speed+=5.5;
			}
			case javafx.scene.input.KeyCode.S->{
				if(speed>0)speed-=5.5;
			}	
			case javafx.scene.input.KeyCode.E->{
				speed+=55.5;
			}
			case javafx.scene.input.KeyCode.D->{
				if(speed>0)speed-=55.5;
			}	
			case javafx.scene.input.KeyCode.R->{
				speed+=985.5;
			}
			case javafx.scene.input.KeyCode.F->{
				if(speed>0)speed-=985.5;
			}
			case javafx.scene.input.KeyCode.Z->{
				speed+=9850.5;
			}
			case javafx.scene.input.KeyCode.H->{
				if(speed>0)speed-=9850.5;
			}	
			}
		});
		Label [] currentMovement = {new Label ("0"), new Label(" m/s"), new Label("0"), new Label("km")};
		currentMovement[0].setStyle("-fx-font-family: 'System';-fx-font-size: 20px; -fx-text-fill: green");
		currentMovement[1].setStyle("-fx-font-family: 'Consolas';-fx-font-size: 16px; -fx-text-fill: lightblue");
		currentMovement[2].setStyle("-fx-font-family: 'System';-fx-font-size: 20px; -fx-text-fill: cyan");
		currentMovement[3].setStyle("-fx-font-family: 'Consolas';-fx-font-size: 16px; -fx-text-fill: lightblue");

		Label secondData = new Label("");
		secondData.setStyle("-fx-font-family: 'Consolas';-fx-font-size: 12px; -fx-text-fill: white");
		Label aproxData = new Label("");
		aproxData.setStyle("-fx-font-family: 'Consolas';-fx-font-size: 12px; -fx-text-fill: lightgreen");

		HBox movementLabels =  new HBox(10,new HBox(2,currentMovement[0],currentMovement[1]),new HBox(2,currentMovement[2],currentMovement[3]));
		
		movementLabels.setLayoutX(100);
		movementLabels.setLayoutY(40);
		secondData.setLayoutX(w-400);
		secondData.setLayoutY(h-100);
		aproxData.setLayoutX(secondData.getLayoutX());
		aproxData.setLayoutY(secondData.getLayoutY()-50);
		
		buttonsBox.setLayoutX(30);buttonsBox.setLayoutY((h/9)*8);
		final double earthdiameterkms = (6378*2);
		final double au = 149_600_000_000.0,lyau = 63241*au;
		String [] objs = {"Mars","Jupiter","Saturn","Uranus", "Neptune","Alpa Centauri A/B"};
		double [][] visibs = {{220_000_000_000.0,230_000_000_000.0},{(5.2*au)-100_000_000_000.0,5.2*au},{(8.59*au)-100_000_000_000.0,8.59*au},{(19*au)-100_000_000_000.0,19*au},
				{(29.1*au)-100_000_000_000.0,29.1*au},{(lyau*4.33)-100_000_000_000.0,lyau*4.33}};
		
		AnimationPane ap = buildAnimationPane(cpane);
		ap.animationPane.setOpacity(0);
		ap.animationPane.getChildren().addAll(movementLabels,secondData,aproxData);
		cpane.getChildren().addAll(ap.animationPane,buttonsBox,labels);

		ImageView pl = ap.planet;
		new AnimationTimer() {
			int star=0; int second=0; int cycle= 0;boolean setImg = false;
			@Override public void handle(long n) {
				if(limit>0)pulse++;
				if(limit<0)pulse--;
				distance+=speed;
				second++;
				cycle++;
				if(cycle==1)distance =220_000_000_000.0;
				Platform.runLater(()->{if(cycle%5==0)
					for(int i =0; i<visibs.length;i++) {
						
						double lb= visibs[i][0],ub=visibs[i][1];
						boolean sp = false;
						double dif = ub-distance;
						if(dif<(ub-lb)&&(distance>lb)&&(distance<ub)) {
							sp=true;
						}
						if(sp) {
							double fac = ((ub-lb)/(ub-distance))/20;
							ap.planet.setScaleX(fac);							ap.planet.setScaleY(fac);
							if(speed>250_000_000)speed=110_000;
							setImg =true;
							if(ub-distance<150_000_000_000.0)setImg=false;
							System.out.println(pl.getScaleX());
						}
						if(ap.planet.getScaleX()>5) {
							pl.setScaleX(0.0);							pl.setScaleY(0.0);

						}
						if(setImg&&cycle%35==0)pl.setImage(new javafx.scene.image.Image("file:files/imgs/sobjico/"+objs[i].replace("/", "")+".png"));

						String text = (sp) ?"Aproaching "+objs[i]: "...";
						aproxData.setMinWidth(text.length()*2);
						aproxData.setText(text);
					}
				});
				if(Math.abs(pulse)>Math.abs(limit))pulse=limit;
				Platform.runLater(()->{
					double distancekms = distance/1000;
					currentMovement[0].setText(String.format("%.1f", speed));
					currentMovement[2].setText(String.format("%.1f", distancekms));
					secondData.setText("Navigation seconds: "+second + " ("+second/60+" minutes/ "+second/3600+" hours). "+
					"\n"+"Average navigation speed: "+String.format("%.1f", distance/cycle)+ " m/s"+"\n"+
							"Distance vs. Earth Diameter (\"%\"):"+ String.format("%.1f", (distancekms/(earthdiameterkms*Math.PI))*100)+" %"+
					"\n"+"Distance vs. Distance to Sun (\"%\"):"+ String.format("%.1f", (distancekms/au)*100)+" %"
					+
					"\n"+"Distance vs. Distance to Juppiter (\"%\"):"+ String.format("%.1f", (distancekms/(au*5.2))*100)+" %"
					+
					"\n"+"Distance vs. Distance to Centauri System, (\"%\"):"+ String.format("%.1f", (distancekms/(lyau*4.33))*100)+" %");
				});
				for(int i =0; i<constellations.size(); i++) {
					List<Star> list = constellations.get(i).stars;
					Constellation cn = constellations.get(i);
					double [] xmas =cn.xmas,ymas=cn.ymas;
					double clx = cn.relx,cly=cn.rely;
					for(int j =0;j<list.size();j++) {
						int id = j;
						
						Star s = list.get(id);
						int fac = 3;
						double df = (400-s.distancely)/100;
						double slx = (((pulse/25)*df)/fac)+clx+(s.pos().x*3),sly=(((pulse/25)*df)/(fac/1.5))+cly+(s.pos().y*3);
						try {
						Circle c = circlesl.get(star);
						star+=1;

						double bnslx = xmas[id]+clx+(s.pos().x*3), bnsly = ymas[id]+cly+(s.pos().y*3);
						double nslx = (bnslx *(1/3600000))*(1e06*pulse), nsly = (bnsly *(1/3600000))*(1e06*pulse);
						Platform.runLater(()->{
							c.setLayoutX(slx);c.setLayoutY(sly);
							//c.setLayoutX(nslx);c.setLayoutY(nsly);

							currentState[0].setText(pulse+"");
						currentState[2].setText((limit>0)? "years in the future" : "years ago");
						});}catch(Exception ig) {}
					}
				
				}
				star=0;
			}
		}.start();

	}
	public static void main (String[] args) {
		launch(args);
	}
	class Constellation {
		String name;
		int relx, rely;
		List<Star> stars = new ArrayList<Star>();
		double [] xmas,ymas;
	}
	record Star(String name, int distancely, double magnitude,V2D pos) {
		
	}
	class V2D{
		int x, y;
		public V2D(int x, int y) {
			this.x=x;this.y=y;
		}
	}
	AnimationPane buildAnimationPane(Pane root) {
		Pane ap = new Pane();
		int w= (int) root.getPrefWidth(),h= (int) root.getPrefHeight();
		ap.setPrefSize(w, h);
		ImageView pl = new ImageView(new javafx.scene.image.Image("file:files/imgs/sobjico/Mars.png"));
		pl.setScaleX(0.01);
		pl.setScaleY(0.01);
		pl.setLayoutX(2);
		pl.setLayoutY(-300);
		ap.getChildren().add(pl);
		Button hide = new Button();
		hide.setStyle("-fx-background-color:blue");
		hide.setShape(new Polygon(3.0,0.0,6.0,0.0,0.0,3.0,3.0,6.0,6.0,9.0,3.0,9.0,6.0,9.0));
		hide.setLayoutX(ap.getPrefWidth()-60);
		hide.setLayoutY(50);
		ap.getChildren().add(hide);
		hide.setOnAction(ev->{
			for (int i =0; i<ap.getChildren().size();i++) {
				Node n = ap.getChildren().get(i);
				if(n.getOpacity()==1) {n.setOpacity(0);}
				else n.setOpacity(1);
			}
			hide.setOpacity(1);
		});
		ImageView spc = new ImageView(new javafx.scene.image.Image("file:files/imgs/objects/spacecraftRear.png"));
		spc.setScaleX(0.25);
		spc.setScaleY(0.25);
		spc.setLayoutX(2);
		spc.setLayoutY(20);
		ap.getChildren().add(spc);

		return new AnimationPane(ap, pl);
	}
	static class AnimationPane{
		Pane animationPane;
		ImageView planet;
		public AnimationPane(Pane animationPane, ImageView planet) {
			this.animationPane=animationPane;this.planet=planet;
			
		}
	}

}
