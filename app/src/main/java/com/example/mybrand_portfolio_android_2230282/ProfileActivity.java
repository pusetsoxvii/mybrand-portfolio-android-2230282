package com.example.mybrand_portfolio_android_2230282;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class ProfileActivity extends AppCompatActivity {

    private LinearLayout skillsContainer;
    private LinearLayout projectsContainer;
    private LinearLayout achievementsContainer;
    private MaterialButton btnContactMe;
    private MaterialButton btnLogout;

    // Skills data
    private String[] skills = {"TypeScript", "JavaScript", "Java", "C++", "C#", "MERN Stack", "MySQL", "GitHub"};
    private int[] skillLevels = {85, 85, 80, 75, 75, 80, 80, 90};

    // Projects data
    private String[][] projects = {
            {"Sammy - Social Media AI Agent", "AI-powered social media agent deployed at sammy.africacodefoundry.com", "React, Node.js, AI/ML, ERP Integration", "Project Manager"},
            {"Tic Tac Toe Game", "Interactive tic-tac-toe game with modern UI and game logic", "React, JavaScript, Vercel", "Full Stack Developer"},
            {"Movie Finder", "Movie search and discovery app with real-time API integration", "React, REST API, Vercel", "Frontend Developer"},
            {"GitHub Quiz App", "Interactive quiz application for testing coding knowledge", "React, JavaScript, GitHub API, Vercel", "Full Stack Developer"}
    };

    // Achievements data
    private String[][] achievements = {
            {"TypeScript Certification", "2024"},
            {"2023 Dean's Award", "2023"},
            {"Google Developer Member", "2024"},
            {"Clean Code Certification", "2024"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.appBarLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });

        // Initialize views
        skillsContainer = findViewById(R.id.skillsContainer);
        projectsContainer = findViewById(R.id.projectsContainer);
        achievementsContainer = findViewById(R.id.achievementsContainer);
        btnContactMe = findViewById(R.id.btnContactMe);
        btnLogout = findViewById(R.id.btnLogout);

        // Populate data
        populateSkills();
        populateProjects();
        populateAchievements();

        // Set button listeners
        btnContactMe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showContactOptions();
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Return to login screen
                Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    private void populateSkills() {
        for (int i = 0; i < skills.length; i++) {
            View skillItem = getLayoutInflater().inflate(R.layout.item_skill, skillsContainer, false);
            
            TextView tvSkillName = skillItem.findViewById(R.id.tvSkillName);
            TextView tvSkillLevel = skillItem.findViewById(R.id.tvSkillLevel);
            ProgressBar progressBar = skillItem.findViewById(R.id.progressBar);

            tvSkillName.setText(skills[i]);
            tvSkillLevel.setText(skillLevels[i] + "%");
            progressBar.setProgress(skillLevels[i]);

            skillsContainer.addView(skillItem);
        }
    }

    private void populateProjects() {
        for (int i = 0; i < projects.length; i++) {
            View projectItem = getLayoutInflater().inflate(R.layout.item_project, projectsContainer, false);
            
            TextView tvProjectName = projectItem.findViewById(R.id.tvProjectName);
            TextView tvProjectDesc = projectItem.findViewById(R.id.tvProjectDesc);
            TextView tvProjectTools = projectItem.findViewById(R.id.tvProjectTools);
            TextView tvProjectRole = projectItem.findViewById(R.id.tvProjectRole);

            tvProjectName.setText(projects[i][0]);
            tvProjectDesc.setText(projects[i][1]);
            tvProjectTools.setText("Tools: " + projects[i][2]);
            tvProjectRole.setText("Role: " + projects[i][3]);

            projectsContainer.addView(projectItem);
        }
    }

    private void populateAchievements() {
        for (int i = 0; i < achievements.length; i++) {
            View achievementItem = getLayoutInflater().inflate(R.layout.item_achievement, achievementsContainer, false);
            
            TextView tvAchievementTitle = achievementItem.findViewById(R.id.tvAchievementTitle);
            TextView tvAchievementYear = achievementItem.findViewById(R.id.tvAchievementYear);

            tvAchievementTitle.setText(achievements[i][0]);
            tvAchievementYear.setText(achievements[i][1]);

            achievementsContainer.addView(achievementItem);
        }
    }

    private void showContactOptions() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Contact Me");
        builder.setMessage("Choose how you would like to contact me:");
        
        builder.setPositiveButton("Email", new android.content.DialogInterface.OnClickListener() {
            @Override
            public void onClick(android.content.DialogInterface dialog, int which) {
                openEmail();
            }
        });
        
        builder.setNegativeButton("Call", new android.content.DialogInterface.OnClickListener() {
            @Override
            public void onClick(android.content.DialogInterface dialog, int which) {
                openDialer();
            }
        });
        
        builder.setNeutralButton("Cancel", null);
        builder.show();
    }

    private void openEmail() {
        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("message/rfc822");
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"pusetro142@gmail.com"});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Contact from MyBrand Portfolio");
        emailIntent.putExtra(Intent.EXTRA_TEXT, "Hi Pusetso,\n\n");
        
        try {
            startActivity(Intent.createChooser(emailIntent, "Choose Email App"));
        } catch (android.content.ActivityNotFoundException ex) {
            android.widget.Toast.makeText(this, "No email app installed", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void openDialer() {
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        dialIntent.setData(android.net.Uri.parse("tel:+26659036416"));
        
        try {
            startActivity(dialIntent);
        } catch (android.content.ActivityNotFoundException ex) {
            android.widget.Toast.makeText(this, "No dialer app found", android.widget.Toast.LENGTH_SHORT).show();
        }
    }
}
