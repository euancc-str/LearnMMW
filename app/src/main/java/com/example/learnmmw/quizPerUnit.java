package com.example.learnmmw;

import java.util.ArrayList;
import java.util.List;

public class quizPerUnit {

    public static List<Questions> getUnit1Questions() {
        List<Questions> questions = new ArrayList<>();

        String[] options1 = {"a. 1, 1, 2, 3, 5, 8, 13", "b. 2, 4, 6, 8, 10", "c. 1, 3, 5, 7, 9", "d. 1, 2, 4, 8, 16"};
        questions.add(new Questions("Which of the following represents the Fibonacci sequence?", options1, "a. 1, 1, 2, 3, 5, 8, 13", 10));

        String[] options2 = {"a. 1.414", "b. 3.141", "c. 1.618", "d. 2.718"};
        questions.add(new Questions("The Golden Ratio, often denoted by φ (phi), is approximately equal to:", options2, "c. 1.618", 10));

        String[] options3 = {"a. Fₙ = Fₙ₋₁ + Fₙ₋₂", "b. Fₙ = Fₙ₋₁ × Fₙ₋₂", "c. Fₙ = Fₙ₋₁ − Fₙ₋₂", "d. Fₙ = Fₙ₋₁ ÷ Fₙ₋₂"};
        questions.add(new Questions("What is the formula for the Fibonacci sequence?", options3, "a. Fₙ = Fₙ₋₁ + Fₙ₋₂", 10));

        String[] options4 = {"a. Spiral patterns", "b. Zigzag patterns", "c. Square patterns", "d. Random patterns"};
        questions.add(new Questions("The Golden Ratio is most often associated with which natural pattern?", options4, "a. Spiral patterns", 10));

        return questions;
    }

    public static List<Questions> getUnit2Questions() {
        List<Questions> questions = new ArrayList<>();

        String[] options5 = {"a. x + y = y + x", "b. x + y = x − y", "c. x + y = xy", "d. x + y = 0"};
        questions.add(new Questions("Which equation shows the Commutative Property of Addition?", options5, "a. x + y = y + x", 10));

        String[] options6 = {"a. (x + y) + z = x + (y + z)", "b. x + y + z = 0", "c. x(y + z) = y(x + z)", "d. x + y = z"};
        questions.add(new Questions("Which property states that grouping of addends does not change their sum?", options6, "a. (x + y) + z = x + (y + z)", 10));

        String[] options7 = {"a. x + (-x) = 0", "b. x + x = 2x", "c. x − x = 1", "d. x × 0 = x"};
        questions.add(new Questions("Which of the following expresses the additive inverse property?", options7, "a. x + (-x) = 0", 10));

        String[] options8 = {"a. x(y + z) = xy + xz", "b. x + y = y + x", "c. (x + y) + z = x + (y + z)", "d. x ÷ y = y ÷ x"};
        questions.add(new Questions("Which property is shown by the equation x(y + z) = xy + xz?", options8, "a. x(y + z) = xy + xz", 10));

        return questions;
    }

    public static List<Questions> getUnit3Questions() {
        List<Questions> questions = new ArrayList<>();

        String[] options1 = {
                "A. Find the most frequently occurring value in the data set.",
                "B. Determine the central location of a data set.",
                "C. Provide information about the variation or spread among data set values.",
                "D. Calculate the average of the squared deviations from the mean."
        };
        questions.add(new Questions(
                "1. Purpose of Measures of Dispersion\nThe primary reason for using measures of dispersion along with the mean, median, or mode is to:",
                options1,
                "C. Provide information about the variation or spread among data set values.",
                10
        ));

        String[] options2 = {
                "A. Standard Deviation",
                "B. Range",
                "C. Variance",
                "D. Mean Absolute Deviation"
        };
        questions.add(new Questions(
                "2. Easiest Measure to Compute\nAmong the three common measures of dispersion (Range, Variance, and Standard Deviation), which one is known for being easy to compute and easy to understand?",
                options2,
                "B. Range",
                10
        ));

        String[] options3 = {
                "A. Approximate average of the squared deviations from the sample mean.",
                "B. Difference between the highest value and the lowest value in the data set.",
                "C. Square root of the variance.",
                "D. Sum of the deviations from the mean."
        };
        questions.add(new Questions(
                "3. Definition of Range\nThe Range is defined as the:",
                options3,
                "B. Difference between the highest value and the lowest value in the data set.",
                10
        ));

        String[] options4 = {
                "A. Cube root.",
                "B. Absolute value.",
                "C. Reciprocal.",
                "D. Square root."
        };
        questions.add(new Questions(
                "4. Variance and Standard Deviation\nThe Variance (s²) is a measure of variation that considers the position of each observation relative to the mean. The Standard Deviation (s) is derived from the variance by taking its:",
                options4,
                "D. Square root.",
                10
        ));

        String[] options5 = {
                "A. The more spread apart the data, the lower the deviation.",
                "B. The more spread apart the data, the higher the deviation.",
                "C. The standard deviation is not related to the spread of the data.",
                "D. The spread of the data only affects the range, not the standard deviation."
        };
        questions.add(new Questions(
                "5. Data Spread Relationship\nThe lesson material indicates a relationship between the spread of the data and the value of the standard deviation. What is this relationship?",
                options5,
                "B. The more spread apart the data, the higher the deviation.",
                10
        ));

        return questions;
    }

    // ===================== UNIT 4 =====================
    public static List<Questions> getUnit4Questions() {
        List<Questions> questions = new ArrayList<>();

        String[] options1 = {
                "A. Draw conclusions.",
                "B. Make predictions.",
                "C. Construct explanations.",
                "D. Perform experiments."
        };
        questions.add(new Questions(
                "1. Definition of Reasoning\nReasoning is defined as the process of using existing knowledge to do all of the following except:",
                options1,
                "D. Perform experiments.",
                10
        ));

        String[] options2 = {
                "A. Axiom",
                "B. Theorem",
                "C. Conjecture",
                "D. Postulate"
        };
        questions.add(new Questions(
                "2. Inductive Reasoning Conclusion\nThe general conclusion formed by using inductive reasoning (from specific examples to a general rule) is called a:",
                options2,
                "C. Conjecture",
                10
        ));

        String[] options3 = {
                "A. Inductive Reasoning",
                "B. Observational Reasoning",
                "C. Conjecture",
                "D. Deductive Reasoning"
        };
        questions.add(new Questions(
                "3. Deductive Reasoning Characteristic\nThe process of reaching a conclusion by applying general assumptions, procedures, or principles is known as:",
                options3,
                "D. Deductive Reasoning",
                10
        ));

        String[] options4 = {
                "A. Two",
                "B. Three",
                "C. Four",
                "D. Five"
        };
        questions.add(new Questions(
                "4. Polya's Strategy\nHow many distinct steps are there in George Polya's famous Problem-Solving Strategy?",
                options4,
                "C. Four",
                10
        ));

        String[] options5 = {
                "A. Understand the problem",
                "B. Devise a Plan",
                "C. Carry Out the Plan",
                "D. Review the Solution"
        };
        questions.add(new Questions(
                "5. Step in Polya's Strategy\nWhich of the following is the third step in Polya's Four-Step Problem Solving Strategy?",
                options5,
                "C. Carry Out the Plan",
                10
        ));

        return questions;
    }


    // ===================== UNIT 5 =====================
    public static List<Questions> getUnit5Questions() {
        List<Questions> questions = new ArrayList<>();

        String[] options1 = {
                "A. Collection and calculation of raw, unorganized numbers.",
                "B. Collection, organization, presentation, analysis, and interpretation of data so as to give a more meaningful information.",
                "C. Prediction of future events using only numerical data.",
                "D. Exclusive use of qualitative data for government censuses."
        };
        questions.add(new Questions(
                "1. Definition of Statistics\nStatistics is defined as the science that deals with the:",
                options1,
                "B. Collection, organization, presentation, analysis, and interpretation of data so as to give a more meaningful information.",
                10
        ));

        String[] options2 = {
                "A. Primary and Secondary.",
                "B. Discrete and Continuous.",
                "C. Qualitative (categorical) and Quantitative (numerical).",
                "D. Observed and Measured."
        };
        questions.add(new Questions(
                "2. Data Categories\nThe two main categories of data discussed in the lesson are:",
                options2,
                "C. Qualitative (categorical) and Quantitative (numerical).",
                10
        ));

        String[] options3 = {
                "A. The speed of a vehicle.",
                "B. A person's native language.",
                "C. A student's grade average.",
                "D. The body temperature of a patient."
        };
        questions.add(new Questions(
                "3. Qualitative Data Example\nWhich of the following is an example of Qualitative Data?",
                options3,
                "B. A person's native language.",
                10
        ));

        String[] options4 = {
                "A. Is categorized based on traits, characteristics, or attributes.",
                "B. Can only be observed but not measured.",
                "C. Can be counted, measured, and expressed using numbers.",
                "D. Is accessed only by government entities for conducting censuses."
        };
        questions.add(new Questions(
                "4. Quantitative Data Definition\nQuantitative Data is defined as data that:",
                options4,
                "C. Can be counted, measured, and expressed using numbers.",
                10
        ));

        String[] options5 = {
                "A. Histogram",
                "B. Bar Graph",
                "C. Pie Chart",
                "D. Pareto Chart"
        };
        questions.add(new Questions(
                "5. Pie Chart\nWhat type of chart is described as a special chart that uses 'pie slices' to show the relative sizes of data, where each sector shows the relative size of a value?",
                options5,
                "C. Pie Chart",
                10
        ));

        return questions;
    }

    // ===================== UNIT 6 =====================
    public static List<Questions> getUnit6Questions() {
        List<Questions> questions = new ArrayList<>();

        String[] options1 = {
                "A. Represents the largest value in the data set.",
                "B. Indicates or locates the center of a distribution or data set.",
                "C. Is used exclusively for qualitative data analysis.",
                "D. Is the difference between the largest and smallest values."
        };
        questions.add(new Questions(
                "1. Definition of Central Tendency\nA measure of central tendency, often referred to in layman's terms as an average, is a single number or value that:",
                options1,
                "B. Indicates or locates the center of a distribution or data set.",
                10
        ));

        String[] options2 = {
                "A. Median",
                "B. Mode",
                "C. Mean",
                "D. Range"
        };
        questions.add(new Questions(
                "2. Most Popular Measure\nAmong the three common measures of central tendency (Mean, Median, Mode), which one is described as the most popular and widely used?",
                options2,
                "C. Mean",
                10
        ));

        String[] options3 = {
                "A. Sum all the measurements and divide by the number of measurements.",
                "B. Find the value that occurs most frequently.",
                "C. Arrange the measurements in either ascending or descending order.",
                "D. Subtract the minimum value from the maximum value."
        };
        questions.add(new Questions(
                "3. Finding the Median\nTo find the Median of a data set, the first step is always to:",
                options3,
                "C. Arrange the measurements in either ascending or descending order.",
                10
        ));

        String[] options4 = {
                "A. It is significantly affected by extremely large or small values.",
                "B. It is the only measure that requires the data to be arranged in order.",
                "C. There can be more than one mode or even no mode in any given data set.",
                "D. It is exclusively applied to ratio and interval data."
        };
        questions.add(new Questions(
                "4. Mode Property\nWhich of the following is a key property of the Mode?",
                options4,
                "C. There can be more than one mode or even no mode in any given data set.",
                10
        ));

        String[] options5 = {
                "A. x (x bar)",
                "B. ∑ (sigma)",
                "C. μ (mu)",
                "D. σ (lowercase sigma)"
        };
        questions.add(new Questions(
                "5. Symbol for Population Mean\nThe mean of the population, also called the parametric mean, is denoted by which Greek letter symbol?",
                options5,
                "C. μ (mu)",
                10
        ));

        return questions;
    }

    // ===================== UNIT 7 =====================
    public static List<Questions> getUnit7Questions() {
        List<Questions> questions = new ArrayList<>();

        String[] options1 = {
                "A. Find the most frequently occurring value in the data set.",
                "B. Determine the central location of a data set.",
                "C. Provide information about the variation or spread among data set values.",
                "D. Calculate the average of the squared deviations from the mean."
        };
        questions.add(new Questions(
                "1. Purpose of Measures of Dispersion\nThe primary reason for using measures of dispersion along with the mean, median, or mode is to:",
                options1,
                "C. Provide information about the variation or spread among data set values.",
                10
        ));

        String[] options2 = {
                "A. Standard Deviation",
                "B. Range",
                "C. Variance",
                "D. Mean Absolute Deviation"
        };
        questions.add(new Questions(
                "2. Easiest Measure to Compute\nAmong the three common measures of dispersion (Range, Variance, and Standard Deviation), which one is known for being easy to compute and easy to understand?",
                options2,
                "B. Range",
                10
        ));

        String[] options3 = {
                "A. Approximate average of the squared deviations from the sample mean.",
                "B. Difference between the highest value and the lowest value in the data set.",
                "C. Square root of the variance.",
                "D. Sum of the deviations from the mean."
        };
        questions.add(new Questions(
                "3. Definition of Range\nThe Range is defined as the:",
                options3,
                "B. Difference between the highest value and the lowest value in the data set.",
                10
        ));

        String[] options4 = {
                "A. Cube root.",
                "B. Absolute value.",
                "C. Reciprocal.",
                "D. Square root."
        };
        questions.add(new Questions(
                "4. Variance and Standard Deviation\nThe Variance (s²) is a measure of variation that considers the position of each observation relative to the mean. The Standard Deviation (s) is derived from the variance by taking its:",
                options4,
                "D. Square root.",
                10
        ));

        String[] options5 = {
                "A. The more spread apart the data, the lower the deviation.",
                "B. The more spread apart the data, the higher the deviation.",
                "C. The standard deviation is not related to the spread of the data.",
                "D. The spread of the data only affects the range, not the standard deviation."
        };
        questions.add(new Questions(
                "5. Data Spread Relationship\nThe lesson material indicates a relationship between the spread of the data and the value of the standard deviation. What is this relationship?",
                options5,
                "B. The more spread apart the data, the higher the deviation.",
                10
        ));

        return questions;
    }


    // TODO: Later add getUnit3Questions(), getUnit4Questions(), ... getUnit7Questions()
}
