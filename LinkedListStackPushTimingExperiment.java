package assign06;

import java.util.ArrayList;

import timing.ArrayListGenerator;
import timing.TimingExperiment;

public class LinkedListStackPushTimingExperiment extends TimingExperiment {
	private static String problemSizeDescription = null; // TODO
	private static int problemSizeMin = 10000; // TODO
	private static int problemSizeCount = 20; // TODO
	private static int problemSizeStep = 10000; // TODO
	private static int experimentIterationCount = 1000; // TODO

	private LinkedListStack<Integer> linkedListStack;
	private ArrayList<Integer> arrayList;

	public static void main(String[] args) {
		TimingExperiment timingExperiment = new LinkedListStackPushTimingExperiment();
		timingExperiment.printResults();
	}

	public LinkedListStackPushTimingExperiment() {
		super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);

	}

	@Override
	protected void setupExperiment(int problemSize) {
		arrayList = ArrayListGenerator.generateNearlyAscendingArray(problemSize);
		linkedListStack = new LinkedListStack<Integer>();
		for (Integer intVal : arrayList) {
			linkedListStack.push(intVal);
		}

	}

	@Override
	protected void runComputation() {
		linkedListStack.push(5);
	}



}
