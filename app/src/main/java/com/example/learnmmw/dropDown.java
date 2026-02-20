package com.example.learnmmw;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;


public class dropDown extends AppCompatActivity {

    private boolean isUnit1Expanded = false;
    private LinearLayout unit1Content;
    private LinearLayout unit2Content;
    private LinearLayout unit3Content;
    private LinearLayout unit4Content;
    private LinearLayout unit5Content;
    private LinearLayout unit6Content;
    private LinearLayout unit7Content;



    private ImageView unit1Arrow;

    private ImageView unit2Arrow;
    private ImageView unit3Arrow;
    private ImageView unit4Arrow;
    private ImageView unit5Arrow;
    private ImageView unit6Arrow;
    private ImageView unit7Arrow;


    protected Button b;
    private ImageView fibImg;
    private ImageView pyramid;
    private ImageView mean1;
    private ImageView relations;
    private ImageView mod;
    private ImageView quali;
    private ImageView unit1url;
    private ImageView binary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.drop_down);

        LinearLayout unit1Header = findViewById(R.id.unit1_header);
        unit1Content = findViewById(R.id.unit1_content);
        unit1Arrow = findViewById(R.id.unit1_arrow);
        unit1Header.setOnClickListener(v -> toggleDropdown(unit1Content, unit1Arrow));

        LinearLayout unit2Header = findViewById(R.id.unit2_header);
        unit2Content = findViewById(R.id.unit2_content);
        unit2Arrow = findViewById(R.id.unit2_arrow);
        unit2Header.setOnClickListener( v -> toggleDropdown(unit2Content, unit2Arrow));
        b=findViewById(R.id.button7);
        b.setOnClickListener(v -> finish());
        //
        fibImg=findViewById(R.id.unit2url);
        fibImg.setOnClickListener(v -> {
            Intent intent = new Intent(this, click_image_from_dropdowninput.class);
            intent.putExtra("title", "Binet’s Formula");
            intent.putExtra("description", "Binet’s Formula is a closed-form expression used to find any Fibonacci number without computing all the preceding ones.");
            intent.putExtra("pdfFile", "GEC3Lesson1.pdf");
            intent.putExtra("imageRes", R.drawable.binet);
            intent.putExtra("imageRes2", R.drawable.fib);
            intent.putExtra("description2", "Answer: \n1: 610\n2: 6765\n3: 75025\n\nWhy? Because these values are obtained using Binet’s Formula:\n\nFn = ((1 + √5)^n - (1 - √5)^n) / (2^n × √5)\n\nThis formula directly calculates the nth Fibonacci number (Fn) without recursion. Using it for n = 15, 20, and 25 gives 610, 6765, and 75025 respectively.");
            startActivity(intent);
        });

        unit1url=findViewById(R.id.unit1url);
        unit1url.setOnClickListener(v -> {
            Intent intent = new Intent(this, click_image_from_dropdowninput.class);
            intent.putExtra("imageRes", R.drawable.fibseq);
            intent.putExtra("title", "Fibonacci Sequence");
            intent.putExtra("description", "The Fibonacci sequence is a series of numbers where each number is the sum of the two preceding ones, starting from 0 and 1.");
            intent.putExtra("pdfFile", "GEC3Lesson1.pdf");
            intent.putExtra("imageRes2", R.drawable.fibseq2);
            intent.putExtra("description2", "Question: Why does the Fibonacci spiral appear so often in nature?\n\nAnswer: Because the Fibonacci sequence models natural growth patterns. Each square’s size in the spiral is based on a Fibonacci number, showing how living things expand in efficient proportions. This ratio leads to the golden spiral seen in shells, flowers, hurricanes, and even galaxies.");
            startActivity(intent);

        });

        binary = findViewById(R.id.binary);
        binary.setOnClickListener(v -> {
            Intent intent = new Intent(this, click_image_from_dropdowninput.class);
            intent.putExtra("imageRes", R.drawable.imgclickunit2);
            intent.putExtra("title", "Binary");
            intent.putExtra("description", "Binary Operations are mathematical operations that combine two elements to produce another element. Examples include addition, subtraction, multiplication, and division. These operations follow important properties such as the Commutative, Associative, Identity, Distributive, and Inverse Properties, which help us simplify and solve mathematical expressions correctly.");
            intent.putExtra("pdfFile", "GEC3Lesson2.pdf");
            intent.putExtra("imageRes2", R.drawable.binary_operations);
            intent.putExtra("description2", "Question: How does 'Binary' relate to 'Binary Operations'?\n\nAnswer: The word 'binary' means 'involving two parts.' In the binary number system, only two digits (0 and 1) are used. In binary operations, two numbers or variables are combined using operations like addition, multiplication, or subtraction. These operations follow key properties such as Commutative (x + y = y + x), Associative ((x + y) + z = x + (y + z)), and Distributive (x(y + z) = xy + xz).");
            startActivity(intent);

        });


        LinearLayout unit3Header = findViewById(R.id.unit3_header);
        unit3Content = findViewById(R.id.unit3_content);
        unit3Arrow = findViewById(R.id.unit3_arrow);
        unit3Header.setOnClickListener(v -> toggleDropdown(unit3Content, unit3Arrow));
        relations = findViewById(R.id.relations);
        relations.setOnClickListener(v->{
            Intent intent = new Intent(this, click_image_from_dropdowninput.class);
            intent.putExtra("imageRes", R.drawable.relations);
            intent.putExtra("title", "Relations and Functions");
            intent.putExtra("description", "A relation is any set of ordered pairs that shows how elements from one set (the domain) are connected to elements of another set (the co-domain). When each input x corresponds to exactly one output y, the relation becomes a function. This mapping diagram helps visualize those connections.");
            intent.putExtra("imageRes2", R.drawable.relations2);
            intent.putExtra("pdfFile", "GEC3Lesson2B.pdf");
            intent.putExtra("description2", "Question: How can you tell if a relation is a function?\n\nAnswer: You can use both tables and graphs to test this. In a function, no two ordered pairs have the same x-value. Graphically, we apply the Vertical Line Test — if a vertical line touches the graph more than once, the relation is not a function. This ensures that each input has only one output.");
            startActivity(intent);
        });


        LinearLayout unit4Header = findViewById(R.id.unit4_header);
        unit4Content = findViewById(R.id.unit4_content);
        unit4Arrow = findViewById(R.id.unit4_arrow);
        unit4Header.setOnClickListener(v -> toggleDropdown(unit4Content, unit4Arrow));
        pyramid = findViewById(R.id.pyramid);
        pyramid.setOnClickListener(v -> {
            Intent intent = new Intent(this, click_image_from_dropdowninput.class);
            intent.putExtra("imageRes", R.drawable.pyramid);
            intent.putExtra("title", "Reasoning in Mathematics");
            intent.putExtra("description", "Reasoning is the process of using known facts, logic, and evidence to reach conclusions or make predictions. It connects fluency and problem-solving by helping us understand why a solution works, not just how to compute it.");
            intent.putExtra("imageRes2", R.drawable.circles);
            intent.putExtra("pdfFile", "GEC3Lesson3.pdf");
            intent.putExtra("description2", "Question: What are Polya’s four steps in problem solving?\n\nAnswer: George Polya outlined a simple yet powerful strategy for solving problems:\n1. Understand the problem.\n2. Devise a plan.\n3. Carry out the plan.\n4. Review the solution.\nThese steps guide logical reasoning from recognizing a problem to verifying your answer.");
            startActivity(intent);
        });

        LinearLayout unit5Header = findViewById(R.id.unit5_header);
        unit5Content = findViewById(R.id.unit5_content);
        unit5Arrow = findViewById(R.id.unit5_arrow);
        unit5Header.setOnClickListener(v -> toggleDropdown(unit5Content, unit5Arrow));
        quali = findViewById(R.id.quali);
        quali.setOnClickListener(v -> {
            Intent intent = new Intent(this, click_image_from_dropdowninput.class);
            intent.putExtra("imageRes", R.drawable.quali);
            intent.putExtra("title", "Qualitative vs Quantitative Data");
            intent.putExtra("description", "In Statistics, data are classified into two main types: Qualitative and Quantitative. Qualitative data describe categories or labels such as colors, languages, or gender. Quantitative data are numerical and measurable, like height, age, or test scores. Understanding these differences helps us choose the right methods to analyze and present data.");
            intent.putExtra("imageRes2", R.drawable.chart);
            intent.putExtra("pdfFile", "GEC3Lesson4A.pdf");
            intent.putExtra("description2", "Question: Why do we use a Pie Chart in Statistics?\n\nAnswer: A Pie Chart visually shows how parts relate to a whole. Each slice represents a category’s proportion or percentage. It’s ideal for comparing categories at a glance—for example, showing how survey responses or student preferences are distributed.");
            startActivity(intent);
        });

        LinearLayout unit6Header = findViewById(R.id.unit6_header);
        unit6Content = findViewById(R.id.unit6_content);
        unit6Arrow = findViewById(R.id.unit6_arrow);
        unit6Header.setOnClickListener(v -> toggleDropdown(unit6Content, unit6Arrow));
        mean1 = findViewById(R.id.mean);
        mean1.setOnClickListener(v -> {
            Intent intent = new Intent(this, click_image_from_dropdowninput.class);
            intent.putExtra("imageRes", R.drawable.mean1);
            intent.putExtra("title", "Measures of Central Tendency");
            intent.putExtra("description", "Measures of Central Tendency are statistical values that represent the center of a data set. The three most common measures are the Mean, Median, and Mode. The Mean is the arithmetic average, the Median is the middle value when data are ordered, and the Mode is the most frequent value. Together, they describe how data values are distributed around the center.");
            intent.putExtra("imageRes2", R.drawable.mean2);
            intent.putExtra("pdfFile", "GEC3Lesson4B.pdf");
            intent.putExtra("description2", "Question: Why are the Mean, Median, and Mode not always equal?\n\nAnswer: In a perfectly symmetrical (normal) distribution, all three measures are equal. However, in skewed data, they separate. In a positively skewed distribution, the Mean is greater than the Median and Mode, while in a negatively skewed distribution, the Mean is less than both. This helps identify how data values lean toward higher or lower numbers.");
            startActivity(intent);
        });
        LinearLayout unit7Header = findViewById(R.id.unit7_header);
        unit7Content = findViewById(R.id.unit7_content);
        unit7Arrow = findViewById(R.id.unit7_arrow);
        unit7Header.setOnClickListener(v -> toggleDropdown(unit7Content, unit7Arrow));
        mod = findViewById(R.id.mod);
        mod.setOnClickListener(v-> {
            Intent intent = new Intent(this, click_image_from_dropdowninput.class);
            intent.putExtra("imageRes", R.drawable.mod);
            intent.putExtra("title", "Measures of Dispersion");
            intent.putExtra("description", "Measures of Dispersion provide information about how data values are spread out from the center. The most common ones are the Range, Variance, and Standard Deviation. They help us understand how consistent or varied the data is around the mean.");
            intent.putExtra("imageRes2", R.drawable.mod1);
            intent.putExtra("pdfFile", "GEC3Lesson4C.pdf");
            intent.putExtra("description2", "Question: What happens when data values are more spread out?\n\nAnswer: The Standard Deviation increases as the data spread widens. A narrow curve means low variability, while a wide curve means high variability. Measures of dispersion help describe this spread, giving context to the mean, median, or mode.");
            startActivity(intent);
        });





    }

    private void toggleDropdown(LinearLayout contentLayout, ImageView arrowIcon) {
        if (contentLayout.getVisibility() == View.VISIBLE) {
            contentLayout.setVisibility(View.GONE);
            arrowIcon.setRotation(0);
        } else {
            contentLayout.setVisibility(View.VISIBLE);
            arrowIcon.setRotation(180);
        }
    }
}
