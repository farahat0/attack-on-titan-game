package game.gui;

import game.engine.Battle;
import game.engine.exceptions.InsufficientResourcesException;
import game.engine.exceptions.InvalidLaneException;
import game.engine.lanes.Lane;
import game.engine.titans.AbnormalTitan;
import game.engine.titans.ArmoredTitan;
import game.engine.titans.PureTitan;
import game.engine.titans.Titan;
import game.engine.weapons.WeaponRegistry;

import java.awt.Font;
import java.io.IOException;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Modality;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBase;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;


public class Main extends Application implements EventHandler<ActionEvent>{
	Battle battle;
	StackPane createdStackPane;
	Pane lane1;
	Pane lane2;
	Pane lane3;
	Label wall1Status;
	Label wall2Status;
	Label wall3Status;
	Image castleImaga4;
	Label scoreToChange;
	Label turnToSet;
	Label phaseToSet;
	Label resourceToSet;
	AnchorPane easyRoot;
	Boolean lane1IsLost=false;
	Boolean lane2IsLost=false;
	Boolean lane3IsLost=false;
	Label gameOver;
	Button exitGame;
	Button backToHomeScreen;
	Stage primaryStage;
	Scene homeScene;
	Scene endScene;
	AnchorPane endRoot;
	Label endText;
	HBox weaponShop;
	Button weapon1Button;
	Button weapon2Button;
	Button weapon3Button;
	Button weapon4Button;
	HBox laneToAddWeapon;
	int numOfLanes;
	Button laneNum1;
    Button laneNum2;
    Button laneNum3;
    Button laneNum4;
    Button laneNum5;
	int exactLane;
	int exactWeapon;
	///////////////////////// Rana//////////////
	Label chooseLane;
	HBox lanesToDeploy;
	Button l1;
	Button l2;
	Button l3;
	int weaponLane;
	int weaponCode;
    HBox weaponsToBy;
	HBox weapon1Box;
	HBox weapon2Box;
	HBox weapon3Box;
	Label WN;
	Rectangle alertbg;
	Label alertLabel;
	Button BAlert;
    Button pass;
    
   


	///////////////////////// Rana//////////////
	public String getWeaponName(int code){

		if(code==1)
			return("percingCanon.jpg");
		if(code==2)
			return("sniper.jpg");
		if(code==3)
			return("volyCanon.png");
		else
			return("trap2.png");
	}
	public void set3Lanes(){
		weaponsToBy.setVisible(false);
		lanesToDeploy=new HBox();
		lanesToDeploy.setLayoutX(1200);
		lanesToDeploy.setLayoutY(10);
		lanesToDeploy.setPrefWidth(300);
		lanesToDeploy.setPrefHeight(20);
		//weaponShop();
		chooseLane =new Label("Choose Lane : ");
		chooseLane.setLayoutX(1050);
		chooseLane.setLayoutY(20);
		chooseLane.setTextFill(javafx.scene.paint.Color.WHITE);
		l1=new Button("Lane 1");
		l1.setOnAction(event ->{
			weaponLane=0;
			l1.setVisible(false);
			l2.setVisible(false);
			l3.setVisible(false);
			chooseLane.setVisible(false);
			weaponsToBy.setVisible(true);
		//	weaponShop();
			//WN=new Label(getWeaponName(weaponCode)+" ");
		/*	weapon1Box.setPrefSize(200, 50);//
			weapon1Box.setLayoutX(60);//
			weapon1Box.setLayoutY(200);//
			weapon1Box.getChildren().add(WN);
			easyRoot.getChildren().add(weapon1Box);//
*/			if(!battle.getOriginalLanes().get(0).isLaneLost()){
			weaponShop();
			Image weaponImage=new Image(getWeaponName(weaponCode));
			ImageView weaponImageView=new ImageView (weaponImage);
			weaponImageView.setFitHeight(50);
			weaponImageView.setFitWidth(50);
			
			weapon1Box.getChildren().add(weaponImageView);}
			else {event.consume();InvaildLane();}
			
		});
		
		l2=new Button("Lane 2");
		l2.setOnAction(event ->{
			weaponLane=1;
			l1.setVisible(false);
			l2.setVisible(false);
			l3.setVisible(false);
			chooseLane.setVisible(false);
			weaponsToBy.setVisible(true);
			//WN=new Label(""+getWeaponName(weaponCode));
			//weapon2Box.getChildren().add(WN);
			if(!battle.getOriginalLanes().get(1).isLaneLost()){
			Image weaponImage=new Image(getWeaponName(weaponCode));
			ImageView weaponImageView=new ImageView (weaponImage);
			weaponImageView.setFitHeight(50);
			weaponImageView.setFitWidth(50);
			
			weapon2Box.getChildren().add(weaponImageView);}
			else {event.consume();InvaildLane();}
		});
		
		l3=new Button("Lane 3");
		l3.setOnAction(event ->{
			weaponLane=2;
			l1.setVisible(false);
			l2.setVisible(false);
			l3.setVisible(false);
			chooseLane.setVisible(false);
			weaponsToBy.setVisible(true);
		//	WN=new Label(getWeaponName(weaponCode)+" ");
		//	weapon3Box.getChildren().add(WN);
			if(!battle.getOriginalLanes().get(2).isLaneLost()){
				weaponShop();
			Image weaponImage=new Image(getWeaponName(weaponCode));
			ImageView weaponImageView=new ImageView (weaponImage);
			weaponImageView.setFitHeight(50);
			weaponImageView.setFitWidth(50);
			//if(!battle.getOriginalLanes().get(2).isLaneLost())
			weapon3Box.getChildren().add(weaponImageView);}
			else {event.consume();InvaildLane();}
		});
		//weaponShop();
		lanesToDeploy.getChildren().addAll(l1,l2,l3);
		easyRoot.getChildren().add(lanesToDeploy);
		easyRoot.getChildren().add(chooseLane);
	}
	
///////////////////////// Rana//////////////

	public void InvaildLane(){
		//
		alertbg=new Rectangle();
		alertbg.setFill(javafx.scene.paint.Color.BLACK);
		alertbg.setWidth(1920);
		alertbg.setHeight(1080);
		//alertbg.setLayoutX(900);
		//alertbg.setLayoutY(500);
		
	    alertLabel=new Label("choose othe lane ");
		alertLabel.setLayoutX(910);
		alertLabel.setLayoutY(600);
		alertLabel.setTextFill(javafx.scene.paint.Color.WHITE);
//		alertLabel.setFont(new Font(20));
//		alertLabel.setFont(Font.font("Comic Sans MS", 20));
		
	    BAlert=new Button("resume my game");
	    BAlert.setLayoutX(900);
	    BAlert.setLayoutY(800);
	    BAlert.setOnAction(event ->{
	    	
	    	weaponsToBy.setVisible(true);
	    	BAlert.setVisible(false);
	    	alertbg.setVisible(false);
	    	alertLabel.setVisible(false);
	    	
		});
		
		easyRoot.getChildren().addAll(alertbg,alertLabel,BAlert);
	
	//updateLaneData();
		lanesToDeploy.setVisible(false);
    weaponsToBy.setVisible(true);
    //lanesToDeploy.setVisible(true);

	updateLaneData();
	}
	@Override
	public void handle(ActionEvent event) {

	}
	public void checkIfLost(){
		if(battle.getOriginalLanes().get(0).isLaneLost())
			lane1IsLost=true;
		if(battle.getOriginalLanes().get(1).isLaneLost())
			lane2IsLost=true;
		if(battle.getOriginalLanes().get(2).isLaneLost())
			lane3IsLost=true;
		
		if(battle.isGameOver())
			gameOver();
		

	}
	public void setColor(Region r,String s){
		r.setStyle(s);		
	}
	public void easyWallData() throws IOException{
		battle =new Battle(1,0,1700/10,numOfLanes,250);
		wall1Status=new Label("health="+battle.getOriginalLanes().get(0).getLaneWall().getCurrentHealth()+'\n'+
				"danger level="+battle.getOriginalLanes().get(0).getDangerLevel());
		wall2Status=new Label("health="+battle.getOriginalLanes().get(1).getLaneWall().getCurrentHealth()+'\n'+
				"danger level="+battle.getOriginalLanes().get(1).getDangerLevel());
		wall3Status=new Label("health="+battle.getOriginalLanes().get(2).getLaneWall().getCurrentHealth()+'\n'+
				"danger level="+battle.getOriginalLanes().get(2).getDangerLevel());
		wall1Status.setStyle("-fx-background-color: #ffffff;"+"-fx-text-fill: #000000;");
		wall2Status.setStyle("-fx-background-color: #ffffff;"+"-fx-text-fill: #000000;");
		wall3Status.setStyle("-fx-background-color: #ffffff;"+"-fx-text-fill: #000000;");
		wall1Status.setLayoutX(20);
		wall1Status.setLayoutY(150);
		wall1Status.setPrefSize(200, 50);
		wall2Status.setLayoutX(20);
		wall2Status.setLayoutY(350);
		wall2Status.setPrefSize(200, 50);
		wall3Status.setLayoutX(20);
		wall3Status.setLayoutY(550);
		wall3Status.setPrefSize(200, 50);
		easyRoot.getChildren().add(wall1Status);
		easyRoot.getChildren().add(wall2Status);
		easyRoot.getChildren().add(wall3Status);
		//easyRoot.getChildren().addAll(weapon1Box,weapon2Box,weapon3Box);
		
	   	weapon1Box=new HBox();
		 weapon1Box.setLayoutX(230);
		 weapon1Box.setLayoutY(150);
		 weapon1Box.setPrefWidth(1200);
		 weapon1Box.setPrefHeight(50);
		 weapon1Box.setStyle("-fx-background-color: WHITE;");
		 
		 weapon2Box=new HBox();
		 weapon2Box.setLayoutX(230);
		 weapon2Box.setLayoutY(350);
		 weapon2Box.setPrefWidth(1200);
		 weapon2Box.setPrefHeight(50);
		 weapon2Box.setStyle("-fx-background-color: WHITE;");
		 
		 weapon3Box=new HBox();
		 weapon3Box.setLayoutX(230);
		 weapon3Box.setLayoutY(550);
		 weapon3Box.setPrefWidth(1200);
		 weapon3Box.setPrefHeight(50);
		 weapon3Box.setStyle("-fx-background-color: WHITE;");
		 easyRoot.getChildren().addAll(weapon1Box,weapon2Box,weapon3Box);
		
	}
	public void updateLaneData(){
		scoreToChange.setText( ""+battle.getScore()); 
		turnToSet.setText(""+battle.getNumberOfTurns());
		phaseToSet.setText(""+battle.getBattlePhase());
		resourceToSet.setText(""+battle.getResourcesGathered());

		if(!lane1IsLost){	
			wall1Status.setText("health="+battle.getOriginalLanes().get(0).getLaneWall().getCurrentHealth()+'\n'+
					"danger level="+battle.getOriginalLanes().get(0).getDangerLevel());}
		if(lane1IsLost)
			wall1Status.setText("lane lost !!!!!");

		if(!lane2IsLost){	
			wall2Status.setText("health="+battle.getOriginalLanes().get(1).getLaneWall().getCurrentHealth()+'\n'+
					"danger level="+battle.getOriginalLanes().get(1).getDangerLevel());}
		if(lane2IsLost)
			wall2Status.setText("lane lost !!!!!");

		if(!lane3IsLost){	
			wall3Status.setText("health="+battle.getOriginalLanes().get(2).getLaneWall().getCurrentHealth()+'\n'+
					"danger level="+battle.getOriginalLanes().get(2).getDangerLevel());}
		if(lane3IsLost)
			wall3Status.setText("lane lost !!!!!");


	}
	public void gameOver() {
		
		alertbg=new Rectangle();
		alertbg.setFill(javafx.scene.paint.Color.BLACK);
		alertbg.setWidth(1920);
		alertbg.setHeight(1080);
		//alertbg.setLayoutX(900);
		//alertbg.setLayoutY(500);
		
	    alertLabel=new Label("you lost ma man "+battle.getScore()+"\n");
		alertLabel.setLayoutX(910);
		alertLabel.setLayoutY(600);
		alertLabel.setTextFill(javafx.scene.paint.Color.WHITE);
//		alertLabel.setFont(new Font(20));
//		alertLabel.setFont(Font.font("Comic Sans MS", 20));
		
	    BAlert=new Button("back to main");
	    BAlert.setLayoutX(900);
	    BAlert.setLayoutY(800);
	    BAlert.setOnAction(e->primaryStage.setScene(homeScene));
	    easyRoot.getChildren().addAll(alertbg,alertLabel,BAlert);
	}

	public void weaponShop(){
		
		try {
			battle.purchaseWeapon(weaponCode, battle.getOriginalLanes().get(weaponLane));
			updateLaneData();
		} catch (InsufficientResourcesException e) {
			 alertbg=new Rectangle();
				alertbg.setFill(javafx.scene.paint.Color.BLACK);
				alertbg.setWidth(1920);
				alertbg.setHeight(1080);
				//alertbg.setLayoutX(900);
				//alertbg.setLayoutY(500);
				
			    alertLabel=new Label("You have insufficient resources, you resource ="+battle.getResourcesGathered() +'\n'+ "you can't purchase this weapon");
				alertLabel.setLayoutX(910);
				alertLabel.setLayoutY(600);
				alertLabel.setTextFill(javafx.scene.paint.Color.WHITE);
//				alertLabel.setFont(new Font(20));
//				alertLabel.setFont(Font.font("Comic Sans MS", 20));
				
			    BAlert=new Button("resume my game");
			    BAlert.setLayoutX(900);
			    BAlert.setLayoutY(800);
			    BAlert.setOnAction(event ->{
			    	lanesToDeploy.setVisible(false);
			    	weaponsToBy.setVisible(true);
			    	BAlert.setVisible(false);
			    	alertbg.setVisible(false);
			    	alertLabel.setVisible(false);
			    	
				});
				
				easyRoot.getChildren().addAll(alertbg,alertLabel,BAlert);

		} catch (InvalidLaneException e) {
/*			lanesToDeploy.setVisible(false);
			alertbg=new Rectangle();
			alertbg.setFill(javafx.scene.paint.Color.BLACK);
			alertbg.setWidth(1920);
			alertbg.setHeight(1080);
			//alertbg.setLayoutX(900);
			//alertbg.setLayoutY(500);
			
		    alertLabel=new Label("choose othe lane ");
			alertLabel.setLayoutX(910);
			alertLabel.setLayoutY(600);
			alertLabel.setTextFill(javafx.scene.paint.Color.WHITE);
//			alertLabel.setFont(new Font(20));
//			alertLabel.setFont(Font.font("Comic Sans MS", 20));
			
		    BAlert=new Button("resume my game");
		    BAlert.setLayoutX(900);
		    BAlert.setLayoutY(800);
		    BAlert.setOnAction(event ->{
		    	
		    	weaponsToBy.setVisible(true);
		    	BAlert.setVisible(false);
		    	alertbg.setVisible(false);
		    	alertLabel.setVisible(false);
		    	
			});
			
			easyRoot.getChildren().addAll(alertbg,alertLabel,BAlert);
		}*/
		//updateLaneData();
		InvaildLane(); }
        weaponsToBy.setVisible(true);
        lanesToDeploy.setVisible(false);
	
		updateLaneData();
	
}
	public WeaponRegistry getWeapon (int x){
		return battle.getWeaponFactory().getWeaponShop().get(x);
	}
	public void moveTitan(){
		for(int i=0;i<battle.getOriginalLanes().size();i++){
			Lane laneForTitan = battle.getOriginalLanes().get(i);
			if(laneForTitan.compareTo(battle.getOriginalLanes().get(0))==0)
				lane1.getChildren().clear();
			else if(laneForTitan.compareTo(battle.getOriginalLanes().get(1))==0)
				lane2.getChildren().clear();
			else if(laneForTitan.compareTo(battle.getOriginalLanes().get(2))==0)
				lane3.getChildren().clear();
			for(Titan titan : laneForTitan.getTitans()){
				ImageView titanImage=new ImageView(getTitanImage(titan));
				titanImage.setFitHeight(50);
				titanImage.setFitWidth(50);
				Label titanInfo= new Label(""+titan.getCurrentHealth());
				titanInfo.setPrefSize(50, 50);
				titanInfo.setTextFill(Color.WHITE);
				StackPane stackTitan =new StackPane();
				stackTitan.setLayoutX(titan.getDistance()*10);
				stackTitan.getChildren().addAll(titanImage,titanInfo);
				if(laneForTitan.compareTo(battle.getOriginalLanes().get(0))==0)
					lane1.getChildren().add(stackTitan);
				if(laneForTitan.compareTo(battle.getOriginalLanes().get(1))==0)
					lane2.getChildren().add(stackTitan);
				if(laneForTitan.compareTo(battle.getOriginalLanes().get(2))==0)
					lane3.getChildren().add(stackTitan);
			}
		}
	}
	public String getTitanImage(Titan x){
		if(x instanceof PureTitan)
			return("titan1.jpg");
		if(x instanceof AbnormalTitan)
			return("titan2.png");
		if(x instanceof ArmoredTitan)
			return("titan4.png");
		else
			return("titan3.jpg");
	}


	@Override
	public void start(Stage primaryStage) throws IOException {
		primaryStage.setFullScreen(true);
		//	Group root = new Group();
		StackPane root = new StackPane();
		homeScene = new Scene(root,1920,1080);

		Image backgroundImage=new Image("startScene.png"); 
		ImageView backgroundView = new ImageView(backgroundImage);
		backgroundView.setFitWidth(1920);
		backgroundView.setFitHeight(1080);
		//backgroundView.setPreserveRatio(true);
		//backgroundView.setFitWidth(800); 


		Rectangle rectangle = new Rectangle(400, 100, Color.DIMGRAY);

		//  StackPane.setAlignment(rectangle, Pos.CENTER);

		// Set constraints on the image to anchor it to the edges of the scene

		// Create a label
		Label text = new Label("select game mode");
		//text.setFont(Font.font("Arial", 24));
		//		Label t = new Label("select game mode");
		//		t.setStyle(value);
		//		t.setAlignment(Pos.BASELINE_CENTER);
		text.setStyle("-fx-text-fill: #000000;");
		StackPane.setMargin(text, new javafx.geometry.Insets(0, 0, 65, 0));

		Button startButton = new Button("Start");
		StackPane.setMargin(startButton, new javafx.geometry.Insets(150, 0,0, 0));
		//   startButton.sett

		//       StackPane.setMargin(text, new javafx.geometry.Insets(50, 0,50, 0));
		// Position the label
		//	            label.setLayoutX(100);
		//	            label.setLayoutY(50);
		RadioButton easyRadioButton = new RadioButton("Easy");
		RadioButton hardRadioButton = new RadioButton("Hard");
		easyRadioButton.setTextFill(Color.CADETBLUE);
		hardRadioButton.setTextFill(Color.CRIMSON);

		// Create a ToggleGroup to ensure only one RadioButton is selected at a time
		ToggleGroup toggleGroup = new ToggleGroup();
		easyRadioButton.setToggleGroup(toggleGroup);
		hardRadioButton.setToggleGroup(toggleGroup);

		StackPane.setMargin(easyRadioButton, new javafx.geometry.Insets(50, 250, 0, 50)); // Position the Easy RadioButton
		StackPane.setMargin(hardRadioButton, new javafx.geometry.Insets(50, 0, 0, 250));
		//rules scene
		StackPane root2=new StackPane();
		Scene scene2=new Scene(root2,1920,1080);
//		primaryStage.setFullScreen(true);
		Button backToMain=new Button("return to main");
	//	StackPane.setMargin(backToMain, new javafx.geometry.Insets(100, 0, 0, 0));
		scene2.setFill(Color.BEIGE);
		Text rulesText=new Text("1)In this game, your main goal is to protect" +'\n'+
				" your wall with its lanes from titans attacking them." +'\n'+'\n'+
				"2)Each turn you can choose to either Purchase and Deploy a Weapon" +'\n'+
				" or pass your turn without any actions. " +'\n'+'\n'+
				"3)In order to purchase any weapon you must have" +'\n'+
				"sufficient resources (equal to the weapon�s price or above it), " +'\n'+
				"you gain these resources by defeating titans." +'\n'+'\n'+
				"4)Each turn, only weapons that are deployed into active lanes will " +'\n'+
				"perform their attack action on the titans their lane." +'\n'+
				"5)The game has no winning condition, you lose when all your " +'\n'+
				"lanes are lost (damaged)");
		StackPane.setAlignment(rulesText,Pos.CENTER);
		StackPane.setAlignment(backToMain, Pos.TOP_CENTER);
		rulesText.setFill(Color.BLACK);
		backToMain.setOnAction(e-> {
		primaryStage.setFullScreen(true);
		primaryStage.setScene(homeScene);});
		root2.getChildren().add(backToMain);
		root2.getChildren().add(rulesText);

		Button rulesButton= new Button("click to view the rules!!! ");
		StackPane.setMargin(rulesButton, new javafx.geometry.Insets(300, 0, 0, 0));
		rulesButton.setOnAction(e-> {
		primaryStage.setFullScreen(true);	
		primaryStage.setScene(scene2);});

		//easy scene 
		easyRoot = new AnchorPane();
		Scene easyScene=new Scene(easyRoot,1920,1080);
		Image easybackgroundImage=new Image("secScene.png"); 
		ImageView easybackgroundView = new ImageView(easybackgroundImage);
		easybackgroundView.setFitWidth(1920);
		easybackgroundView.setFitHeight(1080);

		easyRadioButton.setOnAction(e->{
			try {
				numOfLanes=3;easyWallData(); 
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}	});
			startButton.setOnAction(e->{
			primaryStage.setScene(easyScene);
			primaryStage.setFullScreen(true);
			primaryStage.show();});
		
		primaryStage.setFullScreen(true);
		
		Label label1 = new Label("score=");
		label1.setLayoutX(38);
		label1.setLayoutY(24);
		setColor(label1,"-fx-text-fill: #ffffff;");

		scoreToChange = new Label("0");
		scoreToChange.setLayoutX(90);
		scoreToChange.setLayoutY(24);
		scoreToChange.setStyle("-fx-text-fill: #ffffff;");

		Label label2 = new Label("turn=");
		label2.setLayoutX(139);
		label2.setLayoutY(24);
		setColor(label2,"-fx-text-fill: #ffffff;");

		turnToSet = new Label("1");
		turnToSet.setLayoutX(180);
		turnToSet.setLayoutY(24);
		turnToSet.setStyle("-fx-text-fill: #ffffff;");

		Label label3 = new Label("phase=");
		label3.setLayoutX(250);
		label3.setLayoutY(24);
		setColor(label3,"-fx-text-fill: #ffffff;");

		phaseToSet = new Label("EARLY");
		phaseToSet.setLayoutX(350);
		phaseToSet.setLayoutY(24);
		phaseToSet.setStyle("-fx-text-fill: #ffffff;");

		Label label4 = new Label("resource=");
		label4.setLayoutX(500);
		label4.setLayoutY(24);
		setColor(label4,"-fx-text-fill: #ffffff;");

		resourceToSet = new Label("750");
		resourceToSet.setLayoutX(600);
		resourceToSet.setLayoutY(24);
		resourceToSet.setStyle("-fx-text-fill: #ffffff;");
		//to add the titan move
		lane1 = new Pane();
		lane1.setId("lane1");
		lane1.setLayoutX(100);
		lane1.setLayoutY(200.0);
		lane1.setPrefSize(1707, 130);
		lane1.setStyle("-fx-background-color: black; ");
	//	lane1.setOpacity(.20);

		lane2 = new Pane();
		lane2.setId("lane2");
		lane2.setLayoutX(100);
		lane2.setLayoutY(400.0);
		lane2.setPrefSize(1707.0, 130.0);
		lane2.setStyle("-fx-background-color: black; ");
	//	lane2.setOpacity(.20);

		lane3 = new Pane();
		lane3.setId("lane3");
		lane3.setLayoutX(100);
		lane3.setLayoutY(600.0);
		lane3.setPrefSize(1707.0, 130.0);
		lane3.setStyle("-fx-background-color: black; ");
	//	lane3.setOpacity(.20);

		Image castleImaga= new Image("Big-Sand-Castle2.png");
		ImageView castleImageView= new ImageView(castleImaga);
		//  castleImageView.setLayoutX(0);
		AnchorPane.setTopAnchor(castleImageView, 200.0);
		castleImageView.setFitHeight(150);
		castleImageView.setFitWidth(90);

		Image castleImaga2= new Image("Big-Sand-Castle2.png");
		ImageView castleImageView2= new ImageView(castleImaga2);
		AnchorPane.setTopAnchor(castleImageView2, 400.0);;
		//    castleImageView.setLayoutY(400);
		castleImageView2.setFitHeight(150);
		castleImageView2.setFitWidth(90);

		Image castleImaga3= new Image("Big-Sand-Castle2.png");
		ImageView castleImageView3= new ImageView(castleImaga3);
		//       castleImageView.setLayoutX(0);
		AnchorPane.setTopAnchor(castleImageView3, 600.0);
		castleImageView3.setFitHeight(150);
		castleImageView3.setFitWidth(90);
		/////////////////////////////////////////////////////////////////
		
///////////////////////// Rana//////////////
		weaponsToBy = new HBox();
		weaponsToBy.setLayoutX(1200);
		weaponsToBy.setLayoutY(10);
		weaponsToBy.setPrefWidth(800);
		weaponsToBy.setPrefHeight(200);
		Button pc=new Button("Anti-Titan Shell"+'\n'+"Piercing Cannon"+'\n'+"25 $"+'\n'+"10");
		Button sc=new Button("Long Range Spear"+'\n'+"Sniper Cannon"+'\n'+"25 $"+'\n'+"35");
		Button vs=new Button("Wall Spread Cannon"+'\n'+"Volley Spread Cannon"+'\n'+"100 $"+'\n'+"5");
		Button wt= new Button("Proximity Trap"+'\n'+"Wall Trap"+'\n'+"75 $"+'\n'+"100");
		weaponsToBy.getChildren().addAll(pc,sc,vs,wt);
		
		pc.setOnAction(event ->{;
		  
		   weaponCode=1; set3Lanes();
//		   weaponShop();
		});
		sc.setOnAction(event ->{;
		   
		   weaponCode=2;set3Lanes();
		//   weaponShop();
		});
		vs.setOnAction(event ->{;
		   set3Lanes();
		   weaponCode=3;
		 //  weaponShop();
		});
		wt.setOnAction(event ->{;
		   
		   weaponCode=4;set3Lanes();
		  // weaponShop();
		});

		
///////////////////////// Rana//////////////
		Button turnButton= new Button("pass tern");
		turnButton.setAlignment(Pos.BOTTOM_CENTER);
		Image playButton=new Image ("playButton76.png");
		ImageView imageView = new ImageView(playButton);
		turnButton.setGraphic(imageView);
		turnButton.setLayoutX(900);
		turnButton.setLayoutY(900);
		turnButton.setPrefSize(10, 10);
		//////////////////////////////////////////////////////////////////////////////
		turnButton.setOnAction(event -> {
			updateLaneData();
			battle.passTurn();
			updateLaneData();
			checkIfLost();	
			moveTitan();
		});
		primaryStage.setFullScreen(true);
	//	backToHomeScreen.setOnAction(e-> primaryStage.setScene(scene));



		easyRoot.getChildren().addAll(easybackgroundView,label1, scoreToChange, label2, turnToSet, label3, phaseToSet, label4, resourceToSet,
				lane1, lane2, lane3,turnButton,castleImageView,castleImageView2,castleImageView3,weaponsToBy);



		//hard scene 
		StackPane hardRoot=new StackPane();
		Scene hardScene=new Scene(hardRoot,800,800);
		hardRadioButton.setOnAction(e->primaryStage.setScene(hardScene));

		//weapon shop

		root.getChildren().add(backgroundView);
		root.getChildren().add(rectangle);
		root.getChildren().add(text);
		root.getChildren().add(startButton);
		root.getChildren().add(easyRadioButton);
		root.getChildren().add(hardRadioButton);
		root.getChildren().add(rulesButton);
		//root.getChildren().add(easyRoot);



		//primaryStage.setResizable(false);
		primaryStage.setScene(homeScene);
		primaryStage.setFullScreen(true);
		primaryStage.show();

	}

	public static void main(String[] args) {
		launch(args);
	}




}
