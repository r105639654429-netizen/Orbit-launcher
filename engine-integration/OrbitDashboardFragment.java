package net.kdt.pojavlaunch.fragments;

import android.content.Context;
import android.graphics.Color;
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

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import net.kdt.pojavlaunch.CustomControlsActivity;
import net.kdt.pojavlaunch.LauncherActivity;
import net.kdt.pojavlaunch.Tools;
import net.kdt.pojavlaunch.prefs.screens.LauncherPreferenceFragment;

/** Orbit-owned dashboard that routes actions into the real Minecraft engine screens. */
public final class OrbitDashboardFragment extends Fragment {
    private static final int BG = Color.rgb(7, 12, 22);
    private static final int PANEL = Color.rgb(15, 25, 41);
    private static final int PANEL_ALT = Color.rgb(19, 34, 53);
    private static final int ICE = Color.rgb(189, 235, 255);
    private static final int BLUE = Color.rgb(76, 178, 235);
    private static final int WHITE = Color.rgb(239, 247, 255);
    private static final int MUTED = Color.rgb(133, 154, 179);

    public OrbitDashboardFragment() { super(); }

    @Nullable
    @Override
    public View onCreateView(@NonNull android.view.LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        Context context = requireContext();
        ScrollView scroll = new ScrollView(context);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);

        LinearLayout root = new LinearLayout(context);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(18), dp(20), dp(24));
        scroll.addView(root);

        TextView eyebrow = label("ORBIT  /  JAVA EDITION", 10, BLUE, true);
        eyebrow.setLetterSpacing(0.16f);
        root.addView(eyebrow);

        TextView heading = label("Seu mundo.\nSuas regras.", 30, WHITE, true);
        LinearLayout.LayoutParams headingLp = lp(-1, -2);
        headingLp.topMargin = dp(12);
        root.addView(heading, headingLp);

        TextView intro = label("Escolha uma área para continuar.", 13, MUTED, false);
        LinearLayout.LayoutParams introLp = lp(-1, -2);
        introLp.topMargin = dp(7);
        introLp.bottomMargin = dp(20);
        root.addView(intro, introLp);

        LinearLayout playCard = new LinearLayout(context);
        playCard.setOrientation(LinearLayout.VERTICAL);
        playCard.setPadding(dp(18), dp(18), dp(18), dp(18));
        playCard.setBackground(panel(PANEL, Color.rgb(57, 105, 145), 20));
        root.addView(playCard, lp(-1, -2));

        TextView tag = label("CENTRAL DE JOGO", 9, BLUE, true);
        tag.setLetterSpacing(0.14f);
        playCard.addView(tag);
        TextView game = label("Minecraft Java", 23, WHITE, true);
        LinearLayout.LayoutParams gameLp = lp(-1, -2);
        gameLp.topMargin = dp(7);
        playCard.addView(game, gameLp);
        TextView description = label("Selecione uma versão, confira seu perfil e inicie a sessão.", 12, MUTED, false);
        LinearLayout.LayoutParams descLp = lp(-1, -2);
        descLp.topMargin = dp(5);
        descLp.bottomMargin = dp(16);
        playCard.addView(description, descLp);

        Button play = button("JOGAR  /  ESCOLHER VERSÃO", true);
        playCard.addView(play, new LinearLayout.LayoutParams(-1, dp(54)));
        play.setOnClickListener(v -> open(MainMenuFragment.class, MainMenuFragment.TAG));

        TextView section = label("ACESSO RÁPIDO", 10, MUTED, true);
        section.setLetterSpacing(0.14f);
        LinearLayout.LayoutParams sectionLp = lp(-1, -2);
        sectionLp.topMargin = dp(24);
        sectionLp.bottomMargin = dp(10);
        root.addView(section, sectionLp);

        addAction(root, "01", "CONTAS", "Adicionar conta Microsoft ou perfil local",
                () -> open(OrbitAccountFragment.class, OrbitAccountFragment.TAG));
        addAction(root, "02", "CONTROLES PERSONALIZADOS", "Editar botões, posições e layout de toque",
                () -> startActivity(new android.content.Intent(requireContext(), CustomControlsActivity.class)));
        addAction(root, "03", "CONFIGURAÇÕES", "Memória, renderizador, Java e preferências",
                () -> open(LauncherPreferenceFragment.class, LauncherActivity.SETTING_FRAGMENT_TAG));
        addAction(root, "04", "VERSÕES E PERFIS", "Gerenciar versões instaladas e perfis do jogo",
                () -> open(MainMenuFragment.class, MainMenuFragment.TAG));

        TextView footer = label("ORBIT UI  •  BACKEND JAVA OPEN-SOURCE", 9, MUTED, true);
        footer.setGravity(Gravity.CENTER);
        footer.setLetterSpacing(0.06f);
        LinearLayout.LayoutParams footerLp = lp(-1, -2);
        footerLp.topMargin = dp(22);
        root.addView(footer, footerLp);
        return scroll;
    }

    private void addAction(LinearLayout root, String number, String title, String detail, Runnable action) {
        LinearLayout row = new LinearLayout(requireContext());
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(14), dp(13), dp(12), dp(13));
        row.setBackground(panel(PANEL_ALT, Color.rgb(31, 55, 79), 14));
        LinearLayout.LayoutParams rowLp = lp(-1, -2);
        rowLp.bottomMargin = dp(8);
        root.addView(row, rowLp);

        TextView index = label(number, 11, BLUE, true);
        row.addView(index, new LinearLayout.LayoutParams(dp(34), -2));
        LinearLayout words = new LinearLayout(requireContext());
        words.setOrientation(LinearLayout.VERTICAL);
        words.addView(label(title, 11, ICE, true));
        TextView sub = label(detail, 10, MUTED, false);
        LinearLayout.LayoutParams subLp = lp(-1, -2);
        subLp.topMargin = dp(4);
        words.addView(sub, subLp);
        row.addView(words, new LinearLayout.LayoutParams(0, -2, 1));
        TextView arrow = label("›", 25, ICE, false);
        row.addView(arrow);
        row.setOnClickListener(v -> action.run());
    }

    private void open(Class<? extends Fragment> fragment, String tag) {
        Tools.swapFragment(requireActivity(), fragment, tag, null);
    }

    private Button button(String title, boolean primary) {
        Button b = new Button(requireContext());
        b.setText(title);
        b.setAllCaps(false);
        b.setTextSize(13);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setTextColor(primary ? Color.rgb(5, 17, 29) : ICE);
        b.setBackground(panel(primary ? ICE : PANEL_ALT, primary ? ICE : BLUE, 14));
        return b;
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView view = new TextView(requireContext());
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        return view;
    }

    private GradientDrawable panel(int color, int stroke, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), stroke);
        return d;
    }

    private LinearLayout.LayoutParams lp(int width, int height) {
        return new LinearLayout.LayoutParams(width < 0 ? width : dp(width), height < 0 ? height : dp(height));
    }

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
