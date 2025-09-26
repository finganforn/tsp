import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;

import java.util.ArrayList;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JCheckBox;

public class LinesComponent extends JComponent{

private static class Line{
    final int x1; 
    final int y1;
    final int x2;
    final int y2;   
    final Color color;
	
	

    public Line(int x1, int y1, int x2, int y2, Color color) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.color = color;
    }               
}

private final LinkedList<Line> lines = new LinkedList<Line>();


public void addLine(int x1, int x2, int x3, int x4) {
    addLine(x1, x2, x3, x4, Color.black);
}

public void addLine(int x1, int x2, int x3, int x4, Color color) {
    lines.add(new Line(x1,x2,x3,x4, color));        
    repaint();
}

public void clearLines() {
    lines.clear();
    repaint();
}

@Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    for (Line line : lines) {
        g.setColor(line.color);
        g.drawLine(line.x1, line.y1, line.x2, line.y2);
    }
}

public static void main(String[] args) {
	
	Random rnd = new Random();	
	int delay = 500;
	int width = 1000;
	int height = 800;
	int citiesAmount = 20;
	int generationsAmount = 40000;
	int individualsAmount = 10000;
	
	/*
	TspIndividual testInd = new TspIndividual(citiesAmount, width, height);
	TspGeneration testGen = new TspGeneration(testInd, individualsAmount);
	testGen.calculateAll();
	
	System.out.println("best initial individual: " + testGen.getInd(0).toStrin());
	boolean giveUp = false;
	int best = -1;
	int turnsWithoutImproving = 0;
	for (int i = 0; i < generationsAmount && !giveUp; i++) {
		testGen.evolveGen();
		double bestThisGen = testGen.getInd(0).getTotalDistance();
		if (best == -1)
			best = (int)bestThisGen;
		else {
			if (best > (int)bestThisGen) {
				best = (int)bestThisGen;
				System.out.println("new best: " + best);
				turnsWithoutImproving = 0;
			}
			else
				turnsWithoutImproving++;
		}
		if (turnsWithoutImproving == 2)
			System.out.println("2 evolves without improving!");
		if (turnsWithoutImproving > 20) {
			System.out.println("20 evolves without improving!");
			giveUp = true;
		}
		//testGen.sortGen();
		//testGen.printGen(false);
	}
	System.out.println("best final individual: " + testGen.getInd(0).toStrin());
	
	*/

	
	
	//TspIndividual tsp = new TspIndividual(citiesAmount, width, height);
	//TspIndividual tsp = null;
	//TspIndividual tsp = testGen.getInd(0);
	
    JFrame testFrame = new JFrame();
    testFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    final LinesComponent comp = new LinesComponent();
    comp.setPreferredSize(new Dimension(width, height));
    testFrame.getContentPane().add(comp, BorderLayout.CENTER);
    JPanel buttonsPanel = new JPanel();
    JButton newLineButton = new JButton("Iterative clicking");
    JButton clearButton = new JButton("Loop until done (DOESNT WORK");
    buttonsPanel.add(newLineButton);
    buttonsPanel.add(clearButton);
    testFrame.getContentPane().add(buttonsPanel, BorderLayout.SOUTH);
	JPanel settingsPanel = new JPanel();
	JLabel citiesLabel = new JLabel("Cities");
	JTextField citiesBox = new JTextField("15");
	JLabel individualsLabels = new JLabel("Individuals");
	JTextField indsBox = new JTextField("1000");
	JCheckBox reverseBox = new JCheckBox("reverse");
	settingsPanel.add(citiesLabel);
	settingsPanel.add(citiesBox);
	settingsPanel.add(individualsLabels);
	settingsPanel.add(indsBox);
	settingsPanel.add(reverseBox);
	
	
	
	testFrame.getContentPane().add(settingsPanel, BorderLayout.NORTH);
	
	
	//tspg = null;
    newLineButton.addActionListener(new ActionListener() {
		
		TspGeneration tspg = null;
		Color randomColor = new Color((float)0.5, (float)Math.random(), (float)Math.random());
		
        @Override
        public void actionPerformed(ActionEvent e) {
			
			boolean goodSolution = true;
			if (reverseBox.isSelected())
				goodSolution = false;
				
			
			int generationsAmount2 = 20000;
			int citiesAmount2 = 15;
			int individualsAmount2 = 5000;
			try {
				citiesAmount2 = Integer.parseInt(citiesBox.getText());
				//System.out.println("parsed " + citiesBox.getText() + " to " + citiesAmount2);
				individualsAmount2 = Integer.parseInt(indsBox.getText());
				//System.out.println("parsed " + indsBox.getText() + " to " + individualsAmount2);
			}	
			catch (Exception ex) {
				System.out.println("EXCEPTION");
				citiesAmount2 = 15;
				individualsAmount2 = 5000;
			}
			if (tspg == null) {
				TspIndividual realInd = new TspIndividual(citiesAmount2, width, height);
				tspg = new TspGeneration(realInd, individualsAmount2);
				//tspg.sortGen();
			}
			else
			{
				tspg.evolveGen(goodSolution);
				tspg.sortGen(goodSolution);
			}
			
			
			
			
			
			
			comp.clearLines();

			TspIndividual tsp = tspg.getInd(0);
				
			City prevC = tsp.getCity(citiesAmount2-1);
			City currC = tsp.getCity(0);		
			//System.out.println("currC: " + currC.citStr() + " prevC: " + prevC.citStr());				
			comp.addLine(currC.getX(), currC.getY(), prevC.getX(), prevC.getY(), randomColor);
			prevC = currC;
			for (int j = 1; j < citiesAmount2; j++) {
				currC = tsp.getCity(j);
				prevC = tsp.getCity(j-1);
					//System.out.println("currC: " + currC.citStr() + " prevC: " + prevC.citStr());
				comp.addLine(currC.getX(), currC.getY(), prevC.getX(), prevC.getY(), randomColor);
			}
			tsp.calcTotalDistance();
			System.out.println("total distance: " +  tsp.getTotalDistance());
			System.out.println(tsp.toStrin());
		//}
        }
    });
	
    clearButton.addActionListener(new ActionListener() {

		TspGeneration tspg = null;
		Color randomColor = new Color((float)0.5, (float)Math.random(), (float)Math.random());
		
        @Override
        public void actionPerformed(ActionEvent e) {
            comp.clearLines();
			
			
			int generationsAmount2 = 500;
			int citiesAmount2 = 15;
			int individualsAmount2 = 5000;
			try {
				citiesAmount2 = Integer.parseInt(citiesBox.getText());
				//System.out.println("parsed " + citiesBox.getText() + " to " + citiesAmount2);
				individualsAmount2 = Integer.parseInt(indsBox.getText());
				//System.out.println("parsed " + indsBox.getText() + " to " + individualsAmount2);
			}	
			catch (Exception ex) {
				System.out.println("EXCEPTION");
				citiesAmount2 = 15;
				individualsAmount2 = 5000;
			}
			TspIndividual realInd = new TspIndividual(citiesAmount2, width, height);
			tspg = new TspGeneration(realInd, individualsAmount2);
			//tspg.sortGen();
			
			for (int i = 0; i < generationsAmount2; i++) {
				comp.clearLines();
				tspg.evolveGen();
				tspg.sortGen();
				TspIndividual tsp = tspg.getInd(0);
				
				City prevC = tsp.getCity(citiesAmount2-1);
				City currC = tsp.getCity(0);		
				//System.out.println("currC: " + currC.citStr() + " prevC: " + prevC.citStr());				
				comp.addLine(currC.getX(), currC.getY(), prevC.getX(), prevC.getY(), randomColor);
				prevC = currC;
				for (int j = 1; j < citiesAmount2; j++) {
					currC = tsp.getCity(j);
					prevC = tsp.getCity(j-1);
					//System.out.println("currC: " + currC.citStr() + " prevC: " + prevC.citStr());
					comp.addLine(currC.getX(), currC.getY(), prevC.getX(), prevC.getY(), randomColor);
				}
				
			}
			System.out.println("BIG LOOP DONE");
			
        }
    });
	
    testFrame.pack();
    testFrame.setVisible(true);
}

}