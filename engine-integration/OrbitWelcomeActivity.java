package net.kdt.pojavlaunch;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Original Orbit entry screen. The Amethyst backend is opened only after the user chooses to continue. */
public final class OrbitWelcomeActivity extends Activity {
    private static final int BG = Color.rgb(7, 12, 22);
    private static final int PANEL = Color.rgb(15, 25, 41);
    private static final int PANEL_ALT = Color.rgb(19, 34, 53);
    private static final int ICE = Color.rgb(189, 235, 255);
    private static final int BLUE = Color.rgb(76, 178, 235);
    private static final int WHITE = Color.rgb(239, 247, 255);
    private static final int MUTED = Color.rgb(133, 154, 179);

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(22), dp(22), dp(22));
        scroll.addView(root);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setOrientation(LinearLayout.HORIZONTAL);
        OrbitalMark mark = new OrbitalMark(this);
        header.addView(mark, new LinearLayout.LayoutParams(dp(54), dp(54)));

        LinearLayout brand = new LinearLayout(this);
        brand.setOrientation(LinearLayout.VERTICAL);
        brand.setPadding(dp(12), 0, 0, 0);
        TextView title = text("ORBIT", 25, ICE, true);
        title.setLetterSpacing(0.24f);
        brand.addView(title);
        TextView sub = text("JAVA EDITION  /  MOBILE", 10, MUTED, true);
        sub.setLetterSpacing(0.12f);
        brand.addView(sub);
        header.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));
        TextView version = text("PREVIEW 0.5", 9, MUTED, true);
        version.setPadding(dp(10), dp(7), dp(10), dp(7));
        version.setBackground(pill(PANEL_ALT, BLUE));
        header.addView(version);
        root.addView(header);

        TextView eyebrow = text("SEU PRÓXIMO MUNDO COMEÇA AQUI", 10, BLUE, true);
        eyebrow.setLetterSpacing(0.14f);
        LinearLayout.LayoutParams eyebrowLp = params(-2, -2);
        eyebrowLp.topMargin = dp(34);
        root.addView(eyebrow, eyebrowLp);

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(20), dp(22), dp(20), dp(20));
        hero.setBackground(panel(PANEL, ICE, 22));
        LinearLayout.LayoutParams heroLp = params(-1, -2);
        heroLp.topMargin = dp(12);
        root.addView(hero, heroLp);

        TextView game = text("Minecraft", 29, WHITE, true);
        hero.addView(game);
        TextView edition = text("JAVA EDITION", 11, ICE, true);
        edition.setLetterSpacing(0.18f);
        LinearLayout.LayoutParams editionLp = params(-2, -2);
        editionLp.topMargin = dp(2);
        hero.addView(edition, editionLp);

        View line = new View(this);
        line.setBackgroundColor(Color.rgb(42, 65, 91));
        LinearLayout.LayoutParams lineLp = params(-1, dp(1));
        lineLp.topMargin = dp(18);
        lineLp.bottomMargin = dp(16);
        hero.addView(line, lineLp);

        TextView engine = text("PERFIL DE JOGO", 9, MUTED, true);
        engine.setLetterSpacing(0.12f);
        hero.addView(engine);
        TextView details = text("Contas, versões, mods e controles ficam reunidos no painel de jogo.", 13, WHITE, false);
        LinearLayout.LayoutParams detailsLp = params(-1, -2);
        detailsLp.topMargin = dp(6);
        detailsLp.bottomMargin = dp(18);
        hero.addView(details, detailsLp);

        Button play = new Button(this);
        play.setText("ABRIR ORBIT");
        play.setTextColor(Color.rgb(5, 17, 29));
        play.setTextSize(15);
        play.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        play.setAllCaps(false);
        play.setLetterSpacing(0.08f);
        play.setBackground(panel(ICE, ICE, 14));
        hero.addView(play, new LinearLayout.LayoutParams(-1, dp(56)));
        play.setOnClickListener(v -> {
            play.setEnabled(false);
            startActivity(new Intent(this, TestStorageActivity.class));
            finish();
        });

        TextView note = text("O primeiro acesso pode solicitar a configuração do armazenamento do Minecraft.", 10, MUTED, false);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams noteLp = params(-1, -2);
        noteLp.topMargin = dp(12);
        hero.addView(note, noteLp);

        TextView toolsTitle = text("CENTRAL DO LAUNCHER", 10, MUTED, true);
        toolsTitle.setLetterSpacing(0.15f);
        LinearLayout.LayoutParams toolsTitleLp = params(-2, -2);
        toolsTitleLp.topMargin = dp(26);
        root.addView(toolsTitle, toolsTitleLp);

        LinearLayout grid = new LinearLayout(this);
        grid.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams gridLp = params(-1, -2);
        gridLp.topMargin = dp(10);
        root.addView(grid, gridLp);
        addInfoRow(grid, "01", "CONTAS", "Microsoft e perfil local");
        addInfoRow(grid, "02", "VERSÕES", "Instalação e gerenciamento");
        addInfoRow(grid, "03", "CONTROLES", "Layout de toque e teclado");
        addInfoRow(grid, "04", "CONFIGURAÇÕES", "Java, memória e renderização");

        TextView footer = text("ORBIT  •  UM PROJETO INDEPENDENTE DE INTERFACE", 9, MUTED, true);
        footer.setGravity(Gravity.CENTER);
        footer.setLetterSpacing(0.07f);
        LinearLayout.LayoutParams footerLp = params(-1, -2);
        footerLp.topMargin = dp(28);
        footerLp.bottomMargin = dp(12);
        root.addView(footer, footerLp);

        setContentView(scroll);
    }

    private void addInfoRow(LinearLayout parent, String number, String heading, String description) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(dp(14), dp(12), dp(14), dp(12));
        row.setBackground(panel(PANEL_ALT, Color.rgb(31, 55, 79), 14));
        LinearLayout.LayoutParams rowLp = params(-1, -2);
        rowLp.bottomMargin = dp(8);
        parent.addView(row, rowLp);

        TextView index = text(number, 11, BLUE, true);
        row.addView(index, new LinearLayout.LayoutParams(dp(34), -2));
        LinearLayout words = new LinearLayout(this);
        words.setOrientation(LinearLayout.VERTICAL);
        words.addView(text(heading, 11, ICE, true));
        TextView detail = text(description, 10, MUTED, false);
        LinearLayout.LayoutParams detailLp = params(-1, -2);
        detailLp.topMargin = dp(3);
        words.addView(detail, detailLp);
        row.addView(words, new LinearLayout.LayoutParams(0, -2, 1));
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        return view;
    }

    private GradientDrawable panel(int color, int stroke, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        drawable.setStroke(dp(1), stroke);
        return drawable;
    }

    private GradientDrawable pill(int color, int stroke) {
        GradientDrawable drawable = panel(color, stroke, 40);
        return drawable;
    }

    private LinearLayout.LayoutParams params(int width, int height) {
        return new LinearLayout.LayoutParams(width < 0 ? width : dp(width), height < 0 ? height : dp(height));
    }

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private final class OrbitalMark extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        OrbitalMark(Activity context) { super(context); }
        @Override protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float cx = getWidth() / 2f;
            float cy = getHeight() / 2f;
            float radius = Math.min(cx, cy) * 0.58f;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(dp(2));
            paint.setColor(BLUE);
            canvas.drawCircle(cx, cy, radius, paint);
            paint.setColor(ICE);
            canvas.save();
            canvas.rotate(-32, cx, cy);
            canvas.drawOval(new RectF(cx - radius * 1.34f, cy - radius * 0.42f,
                    cx + radius * 1.34f, cy + radius * 0.42f), paint);
            canvas.restore();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(ICE);
            canvas.drawCircle(cx, cy, dp(4), paint);
        }
    }
}
