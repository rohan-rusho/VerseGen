package com.app.jatimcok;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.util.*;

public class MainActivity extends AppCompatActivity {

    private EditText themeInput;
    private Spinner styleSpinner;
    private Button btnGenerate;
    private CardView inputCard, resultCard;
    private AppCompatButton btnCopy, btnShare, btnReset;
    private TextView textResult, textResultLabel;
    private LinearLayout actionButtons;
    private HashMap<String, List<String>> rhymedPoems;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        themeInput     = findViewById(R.id.themeInput);
        styleSpinner   = findViewById(R.id.styleSpinner);
        btnGenerate    = findViewById(R.id.btnGenerate);
        inputCard      = findViewById(R.id.inputCard);
        resultCard     = findViewById(R.id.resultCard);
        btnCopy        = findViewById(R.id.btnCopy);
        btnShare       = findViewById(R.id.btnShare);
        btnReset       = findViewById(R.id.btnReset);
        textResult     = findViewById(R.id.textResult);
        textResultLabel= findViewById(R.id.textResultLabel);
        actionButtons  = findViewById(R.id.actionButtons);

        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        // Populate style spinner (example styles)
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.poem_styles, // In res/values/strings.xml
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        styleSpinner.setAdapter(adapter);

        // Initialize rhymed poems database
        initPoems();

        btnGenerate.setOnClickListener(v -> {
            String theme = themeInput.getText().toString().trim();
            String style = styleSpinner.getSelectedItem().toString();
            if (theme.isEmpty()) {
                Toast.makeText(this, "Please enter a theme or keyword.", Toast.LENGTH_SHORT).show();
                return;
            }
            String poem = generatePoem(theme, style);
            textResult.setText(poem);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnCopy.setOnClickListener(v -> {
            String result = textResult.getText().toString();
            if (!result.isEmpty()) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Poem", result);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
            }
        });

        btnShare.setOnClickListener(v -> {
            String result = textResult.getText().toString();
            if (!result.isEmpty()) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, result);
                startActivity(Intent.createChooser(shareIntent, "Share poem"));
            }
        });

        btnReset.setOnClickListener(v -> {
            themeInput.setText("");
            textResult.setText("");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
            styleSpinner.setSelection(0);
        });
    }

    private void initPoems() {
        rhymedPoems = new HashMap<>();
        rhymedPoems.put("Love", Arrays.asList(
                "Love is the song in every heart,\nA gentle touch, a work of art.",
                "In the garden of love we grow,\nFeelings blossom, gently flow.",
                "Love finds ways through darkest night,\nTurns our worries into light."
        ));
        rhymedPoems.put("Nature", Arrays.asList(
                "Nature calls with vibrant cheer,\nBeauty blooming far and near.",
                "Leaves that dance in morning sun,\nNature's magic, never done.",
                "Fields and forests, seas of green,\nNature's wonders to be seen."
        ));
        rhymedPoems.put("Hope", Arrays.asList(
                "Hope is light that always grows,\nIn darkest times it softly glows.",
                "Hold to hope, let spirits rise,\nSee the future in your eyes.",
                "Hope will guide you on your way,\nTurning night to brightest day."
        ));
        rhymedPoems.put("Friendship", Arrays.asList(
                "Friendship’s warmth will never fade,\nA bond of joy together made.",
                "Side by side through thick and thin,\nFriendship's circle, love within.",
                "Friends are stars that always shine,\nLighting up your path and mine."
        ));
        // Add more topics and rhymes here as desired!
    }

    private String generatePoem(String theme, String style) {
        if (style.equalsIgnoreCase("Haiku")) {
            // You can randomize Haiku too if you want
            return theme + " in the breeze\nGentle whispers, soft and free\nNature’s silent song";
        } else if (style.equalsIgnoreCase("Rhymed")) {
            List<String> rhymes = rhymedPoems.get(theme);
            if (rhymes != null && !rhymes.isEmpty()) {
                return rhymes.get(random.nextInt(rhymes.size()));
            } else {
                // For unknown topics, generate a generic random rhyme for variety
                String[] genericRhymes = {
                        "Upon the theme of " + theme + ", I write,\nA gentle verse in glowing light.\nWords that dance, emotions blend,\nA poem for your soul to send.",
                        theme + " comes softly, day and night,\nBringing dreams both bold and bright.",
                        "Let " + theme + " inspire your heart,\nEvery ending, a new start."
                };
                return genericRhymes[random.nextInt(genericRhymes.length)];
            }
        } else if (style.equalsIgnoreCase("Free Verse")) {
            String[] freeVerses = {
                    theme + " flows\nlike water in wild rivers—\nuntamed, alive, unbroken.",
                    "In the silence, " + theme + " appears,\nShape and meaning shifting through the years.",
                    theme + "\nA whisper, a shout,\nBreathing across the page."
            };
            return freeVerses[random.nextInt(freeVerses.length)];
        } else {
            return "This is a poem about " + theme + ".\nLet your thoughts and dreams take flight.";
        }
    }
}