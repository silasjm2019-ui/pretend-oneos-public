package com.silas.pretendoneos;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class MainActivity extends Activity {

    static class Os {
        final String name, tag, letter, widget, search, apps, boot;
        final int c1, c2, radius;
        Os(String n, String t, String l, int a, int b, int r, String w, String se, String ap, String bo) {
            name = n; tag = t; letter = l; c1 = a; c2 = b; radius = r; widget = w; search = se; apps = ap; boot = bo;
        }
    }

    static final Os[] OSES = {
        new Os("Android 18", "The newest pretend Android", "18", 0xFF0B8043, 0xFF34A853, 31,
            "At a Glance\nSunny 18\u00B0 \u2022 Next: Build something cool", "G  Search", "OneOS,Phone,Messages,Chrome,Photos,Keep Notes,Clock,Camera,YT Music,Maps,Weather,Settings", "android 18"),
        new Os("ColorOS", "Bright and colourful", "C", 0xFF0B57D0, 0xFF4FC3F7, 20,
            "\u25CF Aqua Dynamics \u2022 Music playing\nColorOS Smart Sidebar ready", "Search apps", "OneOS,Phone,Messages,Camera,Photos,Clock,Browser,Music,Calculator,Notes,Weather,Settings", "ColorOS"),
        new Os("OriginOS", "Smooth widgets everywhere", "O", 0xFF5E35B1, 0xFF9575CD, 22,
            "Atomic Widgets\nSteps 7,777 \u2022 Battery 92% \u2022 Weather 18\u00B0", "Search", "OneOS,Phone,Messages,Camera,Album,Clock,Browser,Music,Calculator,Notes,Weather,Settings", "OriginOS"),
        new Os("NothingOS", "Black, white and dotty", "N", 0xFF000000, 0xFF2B2B2B, 8,
            "GLYPH \u2022 \u25CF\u25CB\u25CF\u25CB\u25CF\nNothing Phone (pretend)", "Search", "OneOS,Phone,Messages,Camera,Photos,Clock,Browser,Music,Calculator,Notes,Weather,Settings", "NOTHING"),
        new Os("Pixel", "Clean Google style", "P", 0xFF1A73E8, 0xFF8AB4F8, 31,
            "At a Glance\nSunny 18\u00B0 \u2022 Next: Build something cool", "G  Search", "OneOS,Phone,Messages,Chrome,Photos,Keep Notes,Clock,Camera,YT Music,Maps,Weather,Settings", "G"),
        new Os("Infinity X", "Endless customising", "X", 0xFFAD1457, 0xFFFF6F00, 18,
            "Infinity X Tweaks\nStatus bar \u2022 Gestures \u2022 Themes \u221E", "Search", "OneOS,Phone,Messages,Camera,Photos,Clock,Browser,Music,Calculator,Notes,Weather,Settings", "Infinity X"),
        new Os("LineageOS", "Free and open", "L", 0xFF167C80, 0xFF4DB6AC, 16,
            "Trebuchet Launcher\nLineageOS \u2022 Free and open", "Search apps", "OneOS,Phone,Messages,Aperture,Gallery,Clock,Browser,Eleven,Calculator,Notes,Etar,Settings", "LineageOS"),
        new Os("HyperOS", "Fast and glassy", "H", 0xFFFF6900, 0xFFFFB74D, 20,
            "HyperOS Super Widget\nWeather 18\u00B0 \u2022 Battery 92% \u2022 Steps 7,777", "Search", "OneOS,Phone,Messages,Camera,Gallery,Clock,Mi Browser,Mi Music,Calculator,Mi Notes,Weather,Settings", "Xiaomi HyperOS"),
        new Os("Bliss OS 16", "Blissful Android 16", "B16", 0xFF00695C, 0xFF26A69A, 12,
            "Bliss Desktop\nWindow widget \u2022 Taskbar ready", "Search", "OneOS,Files,Browser,Terminal,Photos,Clock,Music,Calculator,Notes,Weather,Games,Settings", "Bliss OS 16"),
        new Os("Bliss OS 17", "Blissful Android 17", "B17", 0xFF283593, 0xFF5C6BC0, 12,
            "Bliss Desktop\nWindow widget \u2022 Taskbar ready", "Search", "OneOS,Files,Browser,Terminal,Photos,Clock,Music,Calculator,Notes,Weather,Games,Settings", "Bliss OS 17"),
        new Os("Bliss OS 18", "Blissful Android 18", "B18", 0xFF6A1B9A, 0xFFAB47BC, 12,
            "Bliss Desktop\nWindow widget \u2022 Taskbar ready", "Search", "OneOS,Files,Browser,Terminal,Photos,Clock,Music,Calculator,Notes,Weather,Games,Settings", "Bliss OS 18"),
        new Os("One UI", "Your pretend Samsung home", "1", 0xFF1428A0, 0xFF3D5AFE, 22,
            "Weather 18\u00B0 Sunny\nGalaxy AI \u2022 Now Brief ready", "Search", "OneOS,Phone,Messages,Camera,Gallery,Clock,Samsung Internet,Samsung Music,Calculator,Samsung Notes,Weather,Settings", "SAMSUNG\nGalaxy"),
    };

    static final String[] DEVICES = {"Galaxy S25 Ultra (pretend)", "Galaxy Z Flip7 (pretend)", "Galaxy A15 (pretend)"};
    static final String[] ONEUI_APPS = {"Phone", "Messages", "Camera", "Photos", "Clock", "Browser", "Music", "Calculator", "Notes", "Weather", "Games", "Files"};

    SharedPreferences prefs;
    final Handler handler = new Handler(Looper.getMainLooper());
    String screen = "list";
    Os currentOs = OSES[11];

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences("pretend_oneos", MODE_PRIVATE);
        showList();
    }

    @Override public void onBackPressed() {
        if (screen.equals("home") || screen.equals("lock")) { backToOneUi(); }
        else if (screen.equals("boot")) { toast("Pretend booting, tech user support — one moment"); }
        else super.onBackPressed();
    }

    // ---------- state ----------
    Set<String> set(String key) { return new HashSet<>(prefs.getStringSet(key, new HashSet<>())); }
    void saveSet(String key, Set<String> v) { prefs.edit().putStringSet(key, v).apply(); }
    boolean rootOn() { return prefs.getBoolean("root", false); }
    int device() { return prefs.getInt("device", 0); }

    boolean supported(Os os) {
        int d = device();
        if (d == 0) return true;
        if (d == 1) return !os.name.equals("Android 18") && !os.name.equals("Bliss OS 18");
        return Arrays.asList("Pixel", "LineageOS", "Infinity X", "Bliss OS 16", "One UI").contains(os.name);
    }

    // ---------- small UI helpers ----------
    int dp(int v) { return Math.round(v * getResources().getDisplayMetrics().density); }

    GradientDrawable round(int color, int radius) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color); g.setCornerRadius(dp(radius));
        return g;
    }

    GradientDrawable gradient(int a, int b) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{a, b});
        return g;
    }

    TextView text(String s, int sp, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(sp); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    Button bigButton(String label, int bg, int fg) {
        Button b = new Button(this);
        b.setText(label); b.setTextSize(17); b.setTextColor(fg);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setBackground(round(bg, 26));
        b.setAllCaps(false);
        b.setMinHeight(dp(56));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(6), 0, dp(6));
        b.setLayoutParams(lp);
        return b;
    }

    TextView badge(String s, int bg, int fg) {
        TextView t = text(s, 13, fg, true);
        t.setBackground(round(bg, 20));
        t.setPadding(dp(12), dp(6), dp(12), dp(6));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(4), dp(8), dp(4));
        t.setLayoutParams(lp);
        return t;
    }

    LinearLayout column(int pad) {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(pad), dp(pad), dp(pad), dp(pad));
        return l;
    }

    void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_LONG).show(); }

    View statusBar(boolean dark) {
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(14), dp(8), dp(14), dp(4));
        int fg = dark ? 0xFF111111 : Color.WHITE;
        TextView time = text(new SimpleDateFormat("HH:mm", Locale.UK).format(new Date()), 14, fg, true);
        bar.addView(time);
        TextView hole = text("\u25CF", 12, 0xFF000000, true);
        hole.setGravity(Gravity.CENTER);
        hole.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        bar.addView(hole);
        bar.addView(text("5G  Wi-Fi  \uD83D\uDD0B92%", 13, fg, true));
        return bar;
    }

    View phoneFrame(View inner) {
        FrameLayout frame = new FrameLayout(this);
        frame.setBackgroundColor(0xFF111318);
        frame.setPadding(dp(7), dp(7), dp(7), dp(7));
        inner.setBackground(inner.getBackground());
        frame.addView(inner, new FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        return frame;
    }

    LinearLayout widgetCard(Os os) {
        LinearLayout w = column(16);
        boolean nothing = os.name.equals("NothingOS");
        w.setBackground(round(nothing ? 0xFF161616 : 0xDDFFFFFF, os.radius));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(10), 0, dp(10));
        w.setLayoutParams(lp);
        String time = new SimpleDateFormat("HH:mm", Locale.UK).format(new Date());
        TextView clock = text(os.name.equals("OriginOS") || nothing ? time : time, nothing ? 44 : 38,
            nothing ? Color.WHITE : os.c1, true);
        w.addView(clock);
        w.addView(text(os.widget, 16, nothing ? 0xFFDDDDDD : 0xFF333333, false));
        return w;
    }

    TextView searchBar(Os os) {
        boolean hyper = os.name.equals("HyperOS");
        TextView t = text((hyper ? "\uD83D\uDD0D " : "") + os.search, 16,
            hyper ? Color.WHITE : 0xFF444444, false);
        t.setBackground(round(hyper ? 0xFFFF6900 : 0xF2FFFFFF, 28));
        t.setPadding(dp(18), dp(13), dp(18), dp(13));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(6), 0, dp(10));
        t.setLayoutParams(lp);
        t.setOnClickListener(v -> toast("Pretend search in " + os.name));
        return t;
    }

    // ---------- OneOS list screen ----------
    void showList() {
        screen = "list";
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(0xFFF2F4F7);
        LinearLayout root = column(18);
        root.addView(statusBar(true));
        root.addView(text("OneOS", 40, 0xFF111111, true));
        root.addView(text("Pretend edition for tech user support", 17, 0xFF444444, false));

        LinearLayout badges = new LinearLayout(this);
        badges.setOrientation(LinearLayout.HORIZONTAL);
        badges.addView(badge("Bootloader: Locked", 0xFF1428A0, Color.WHITE));
        badges.addView(badge(rootOn() ? "Pretend root: Active" : "Pretend root: Off",
            rootOn() ? 0xFF0B8043 : 0xFFDDDDDD, rootOn() ? Color.WHITE : 0xFF333333));
        root.addView(badges);

        LinearLayout safe = column(14);
        safe.setBackground(round(Color.WHITE, 24));
        safe.addView(text("Safe and pretend", 19, 0xFF111111, true));
        safe.addView(text("No real root, no bootloader unlock, no flashing. "
            + "Your real tablet never changes — every OS here is pretend, "
            + "and your One UI things stay right where you left them.", 15, 0xFF444444, false));
        Button rootBtn = bigButton(rootOn() ? "Turn pretend root off" : "Get pretend temporary root",
            rootOn() ? 0xFFE8EAED : 0xFF1428A0, rootOn() ? 0xFF111111 : Color.WHITE);
        rootBtn.setOnClickListener(v -> {
            prefs.edit().putBoolean("root", !rootOn()).apply();
            toast(rootOn() ? "Pretend root is active (still totally pretend)" : "Pretend root is off");
            showList();
        });
        safe.addView(rootBtn);
        Button deviceBtn = bigButton("Pretend device: " + DEVICES[device()], 0xFFE8EAED, 0xFF111111);
        deviceBtn.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("Choose a pretend device")
            .setItems(DEVICES, (d, which) -> {
                prefs.edit().putInt("device", which).apply();
                showList();
            }).show());
        safe.addView(deviceBtn);
        root.addView(safe);

        root.addView(text("Choose an OS to boot", 24, 0xFF111111, true));
        root.addView(text("12 pretend OSes. Download, set up, then boot — just like the real OneOS.", 15, 0xFF555555, false));

        Set<String> downloaded = set("downloaded");
        Set<String> setup = set("setup");
        for (Os os : OSES) root.addView(osCard(os, downloaded, setup));

        Button bring = bigButton("Bring apps from One UI", 0xFFE8EAED, 0xFF111111);
        bring.setOnClickListener(v -> bringAppsDialog(null));
        root.addView(bring);

        Button remove = bigButton("Remove OneOS data", 0xFFFCE8E6, 0xFFB3261E);
        remove.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("Remove OneOS data?")
            .setMessage("This deletes every pretend download, setup and brought-over app inside Pretend OneOS. Your One UI things stay safe.")
            .setPositiveButton("Remove", (d, w) -> {
                prefs.edit().clear().apply();
                toast("OneOS data removed. One UI is untouched.");
                showList();
            })
            .setNegativeButton("Keep it", null).show());
        root.addView(remove);

        root.addView(text("Pretend OneOS — made for tech user support. Ask a grown-up before installing apps.", 13, 0xFF777777, false));
        scroll.addView(root);
        setContentView(phoneFrame(scroll));
    }

    View osCard(Os os, Set<String> downloaded, Set<String> setup) {
        LinearLayout card = column(16);
        card.setBackground(round(Color.WHITE, 28));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(8), 0, dp(8));
        card.setLayoutParams(lp);

        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView icon = text(os.letter, os.letter.length() > 1 ? 20 : 26, Color.WHITE, true);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(gradient(os.c1, os.c2));
        icon.setLayoutParams(new LinearLayout.LayoutParams(dp(64), dp(64)));
        top.addView(icon);
        LinearLayout titles = column(10);
        titles.addView(text(os.name, 23, 0xFF111111, true));
        titles.addView(text(os.tag, 15, 0xFF555555, false));
        top.addView(titles);
        card.addView(top);
        LinearLayout preview = column(10);
        preview.setBackground(gradient(os.c1, os.c2));
        LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        plp.setMargins(0, dp(10), 0, dp(6));
        preview.setLayoutParams(plp);
        preview.addView(text(os.widget, 13, Color.WHITE, true));
        preview.addView(text("\u25CF \u25CF \u25CF \u25CF    " + os.search, 12, Color.WHITE, false));
        card.addView(preview);

        boolean sup = supported(os);
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.addView(badge(sup ? "Supported" : "Unsupported on this device",
            sup ? 0xFFE6F4EA : 0xFFFCE8E6, sup ? 0xFF137333 : 0xFFB3261E));
        if (downloaded.contains(os.name)) row.addView(badge("Downloaded", 0xFFE8F0FE, 0xFF1A56DB));
        if (setup.contains(os.name)) row.addView(badge("Set up", 0xFFE8F0FE, 0xFF1A56DB));
        card.addView(row);

        if (!sup) {
            card.addView(text("Pick a different pretend device above to try this one.", 14, 0xFF777777, false));
            return card;
        }
        if (os.name.equals("One UI")) {
            Button b = bigButton("Boot into One UI", os.c1, Color.WHITE);
            b.setOnClickListener(v -> boot(os));
            card.addView(b);
        } else if (!downloaded.contains(os.name)) {
            Button b = bigButton("Download " + os.name, os.c1, Color.WHITE);
            b.setOnClickListener(v -> download(os));
            card.addView(b);
        } else if (!setup.contains(os.name)) {
            Button b = bigButton("Set up " + os.name, os.c1, Color.WHITE);
            b.setOnClickListener(v -> setupOs(os));
            card.addView(b);
        } else {
            Button b = bigButton("Boot into " + os.name, os.c1, Color.WHITE);
            b.setOnClickListener(v -> boot(os));
            card.addView(b);
        }
        return card;
    }

    // ---------- pretend download / setup / boot ----------
    void needRoot(Runnable next) {
        if (rootOn()) { next.run(); return; }
        new AlertDialog.Builder(this)
            .setTitle("Pretend root needed")
            .setMessage("The real OneOS needs temporary root. Here it is only pretend — nothing on your tablet changes.")
            .setPositiveButton("Get pretend root", (d, w) -> {
                prefs.edit().putBoolean("root", true).apply();
                next.run();
            })
            .setNegativeButton("Not now", null).show();
    }

    void progressDialog(String title, String done, Runnable finish) {
        LinearLayout box = column(20);
        TextView label = text(title + "  0%", 18, 0xFF111111, true);
        ProgressBar bar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        bar.setMax(100);
        box.addView(label); box.addView(bar);
        AlertDialog dialog = new AlertDialog.Builder(this).setView(box).setCancelable(false).create();
        dialog.show();
        final int[] p = {0};
        Runnable tick = new Runnable() {
            @Override public void run() {
                p[0] += 4;
                if (p[0] >= 100) {
                    dialog.dismiss();
                    toast(done);
                    finish.run();
                } else {
                    bar.setProgress(p[0]);
                    label.setText(title + "  " + p[0] + "%");
                    handler.postDelayed(this, 60);
                }
            }
        };
        handler.postDelayed(tick, 60);
    }

    void download(Os os) {
        needRoot(() -> progressDialog("Downloading " + os.name + " (pretend)", os.name + " downloaded", () -> {
            Set<String> s = set("downloaded"); s.add(os.name); saveSet("downloaded", s);
            showList();
        }));
    }

    void setupOs(Os os) {
        needRoot(() -> progressDialog("Setting up " + os.name + " (pretend)", os.name + " is ready to boot", () -> {
            Set<String> s = set("setup"); s.add(os.name); saveSet("setup", s);
            showList();
        }));
    }

    void boot(Os os) {
        screen = "boot";
        currentOs = os;
        LinearLayout splash = column(24);
        splash.setGravity(Gravity.CENTER);
        splash.setBackground(os.name.equals("NothingOS") ? round(Color.BLACK, 0) : gradient(os.c1, os.c2));
        splash.addView(statusBar(false));
        TextView logo = text(os.boot, os.boot.length() > 12 ? 34 : 52, Color.WHITE, true);
        logo.setGravity(Gravity.CENTER);
        splash.addView(logo);
        TextView name = text(os.name + " (pretend)", 24, Color.WHITE, true);
        name.setGravity(Gravity.CENTER);
        splash.addView(name);
        TextView sub = text("Pretend booting\u2026 bootloader still locked", 16, Color.WHITE, false);
        sub.setGravity(Gravity.CENTER);
        splash.addView(sub);
        ProgressBar bar = new ProgressBar(this);
        splash.addView(bar);
        setContentView(phoneFrame(splash));
        handler.postDelayed(() -> showLock(os), 1700);
    }

    void showLock(Os os) {
        screen = "lock";
        currentOs = os;
        LinearLayout root = column(22);
        root.setBackground(os.name.equals("NothingOS") ? round(Color.BLACK, 0) : gradient(os.c1, os.c2));
        root.addView(statusBar(false));
        TextView time = text(new SimpleDateFormat("HH:mm", Locale.UK).format(new Date()), 64, Color.WHITE, true);
        time.setGravity(Gravity.CENTER);
        root.addView(time);
        TextView date = text(new SimpleDateFormat("EEEE d MMMM", Locale.UK).format(new Date()), 18, Color.WHITE, false);
        date.setGravity(Gravity.CENTER);
        root.addView(date);
        for (String n : new String[]{"OneOS \u2022 " + os.name + " is ready (pretend)", "Weather \u2022 Sunny 18\u00B0"}) {
            TextView card = text(n, 15, 0xFF111111, false);
            card.setBackground(round(0xE6FFFFFF, 22));
            card.setPadding(dp(16), dp(12), dp(16), dp(12));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(0, dp(6), 0, dp(6));
            card.setLayoutParams(lp);
            root.addView(card);
        }
        TextView unlock = text("Tap to unlock", 18, Color.WHITE, true);
        unlock.setGravity(Gravity.CENTER);
        unlock.setPadding(0, dp(30), 0, dp(10));
        root.addView(unlock);
        LinearLayout shortcuts = new LinearLayout(this);
        shortcuts.setOrientation(LinearLayout.HORIZONTAL);
        for (String q : new String[]{"Phone", "Camera"}) {
            Button b = new Button(this);
            b.setText(q); b.setAllCaps(false); b.setTextColor(Color.WHITE);
            b.setBackground(round(0x55000000, 28));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(8), dp(8), dp(8), dp(8));
            b.setLayoutParams(lp);
            b.setOnClickListener(v -> showHome(os));
            shortcuts.addView(b);
        }
        root.addView(shortcuts);
        root.setOnClickListener(v -> showHome(os));
        setContentView(phoneFrame(root));
    }

    void backToOneUi() {
        toast("Back to One UI — all your One UI things are still here");
        showList();
    }

    // ---------- pretend home screen ----------
    void showHome(Os os) {
        screen = "home";
        currentOs = os;
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = column(18);
        root.setBackground(os.name.equals("NothingOS") ? round(Color.BLACK, 0) : gradient(os.c1, os.c2));
        root.addView(statusBar(false));
        String time = new SimpleDateFormat("HH:mm", Locale.UK).format(new Date());
        String date = new SimpleDateFormat("EEEE d MMMM", Locale.UK).format(new Date());
        root.addView(text(time, 52, Color.WHITE, true));
        root.addView(text(date + "  •  " + os.name + " (pretend)", 16, Color.WHITE, false));
        root.addView(widgetCard(os));
        root.addView(searchBar(os));
        root.addView(badge("Bootloader: Locked  •  Pretend root: " + (rootOn() ? "Active" : "Off"), 0x66000000, Color.WHITE));

        // quick settings
        LinearLayout qs = new LinearLayout(this);
        qs.setOrientation(LinearLayout.HORIZONTAL);
        for (String q : new String[]{"Wi-Fi", "Bluetooth", "Torch", "Airplane"}) {
            Button b = new Button(this);
            b.setText(q); b.setAllCaps(false); b.setTextSize(13);
            b.setTextColor(Color.WHITE); b.setBackground(round(os.name.equals("NothingOS") ? 0xFF222222 : 0x66000000, os.radius));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(3), dp(8), dp(3), dp(8));
            b.setLayoutParams(lp);
            final boolean[] on = {q.equals("Wi-Fi")};
            b.setAlpha(on[0] ? 1f : 0.55f);
            b.setOnClickListener(v -> {
                on[0] = !on[0];
                b.setAlpha(on[0] ? 1f : 0.55f);
                toast(q + (on[0] ? " on (pretend)" : " off (pretend)"));
            });
            qs.addView(b);
        }
        root.addView(qs);

        List<String> apps = new ArrayList<>(Arrays.asList(os.apps.split(",")));
        for (String a : set("brought")) if (!apps.contains(a)) apps.add(a);

        for (int i = 0; i < apps.size(); i += 4) {
            LinearLayout rowLayout = new LinearLayout(this);
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);
            for (int j = i; j < Math.min(i + 4, apps.size()); j++) {
                rowLayout.addView(appIcon(os, apps.get(j)));
            }
            root.addView(rowLayout);
        }

        boolean bliss = os.name.startsWith("Bliss OS");
        LinearLayout dock = new LinearLayout(this);
        dock.setOrientation(LinearLayout.HORIZONTAL);
        dock.setGravity(Gravity.CENTER);
        dock.setBackground(round(bliss ? 0xE6111111 : 0x55FFFFFF, bliss ? 10 : 28));
        dock.setPadding(dp(10), dp(8), dp(10), dp(8));
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dlp.setMargins(0, dp(10), 0, dp(6));
        dock.setLayoutParams(dlp);
        dock.addView(text(bliss ? "\u25A3  OneOS   Files   Browser   Terminal        " + new SimpleDateFormat("HH:mm", Locale.UK).format(new Date())
            : "\u25CF  \u25CF  \u25CF  \u25CF", 15, bliss ? Color.WHITE : os.c1, true));
        root.addView(dock);
        Button bring = bigButton("Bring apps from One UI", Color.WHITE, 0xFF111111);
        bring.setOnClickListener(v -> bringAppsDialog(os));
        root.addView(bring);

        if (!os.name.equals("One UI")) {
            Button back = bigButton("Back to One UI", Color.WHITE, os.c1);
            back.setOnClickListener(v -> backToOneUi());
            root.addView(back);
        } else {
            Button back = bigButton("Open OneOS", Color.WHITE, os.c1);
            back.setOnClickListener(v -> showList());
            root.addView(back);
        }
        root.addView(text("Everything on this screen is pretend. Your real tablet is safe.", 13, Color.WHITE, false));
        scroll.addView(root);
        setContentView(phoneFrame(scroll));
    }

    View appIcon(Os os, String app) {
        LinearLayout cell = column(6);
        cell.setGravity(Gravity.CENTER_HORIZONTAL);
        cell.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        int[] palette = {0xFF1A73E8, 0xFF34A853, 0xFFFBBC04, 0xFFEA4335, 0xFF8E24AA, 0xFFFF6900, 0xFF00897B, 0xFF3949AB};
        int bg = os.name.equals("NothingOS") ? 0xFF1C1C1C
            : app.equals("OneOS") ? os.c1
            : palette[Math.abs(app.hashCode()) % palette.length];
        String glyph = app.equals("Phone") ? "\u260E" : app.equals("Camera") || app.equals("Aperture") ? "\u25CE"
            : app.equals("Clock") ? "\u25F7" : app.equals("Weather") ? "\u2600"
            : app.equals("Music") || app.contains("Music") ? "\u266B" : app.substring(0, 1);
        TextView icon = text(glyph, 26, Color.WHITE, true);
        icon.setGravity(Gravity.CENTER);
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{bg, os.name.equals("NothingOS") ? 0xFF333333 : os.c2});
        g.setCornerRadius(dp(os.radius));
        icon.setBackground(g);
        icon.setLayoutParams(new LinearLayout.LayoutParams(dp(62), dp(62)));
        cell.addView(icon);
        TextView label = text(app, 12, Color.WHITE, true);
        label.setGravity(Gravity.CENTER);
        cell.addView(label);
        cell.setOnClickListener(v -> {
            if (app.equals("OneOS")) showList();
            else pretendApp(os, app);
        });
        return cell;
    }

    void pretendApp(Os os, String app) {
        if (app.contains("Notes") || app.equals("Keep Notes")) {
            EditText edit = new EditText(this);
            edit.setText(prefs.getString("note_" + os.name, ""));
            edit.setHint("Write a pretend note in " + os.name);
            edit.setMinLines(4);
            new AlertDialog.Builder(this)
                .setTitle(app + " \u2014 " + os.name)
                .setView(edit)
                .setPositiveButton("Save note", (d, w) -> {
                    prefs.edit().putString("note_" + os.name, edit.getText().toString()).apply();
                    toast("Note saved in pretend " + os.name);
                })
                .setNegativeButton("Close", null).show();
            return;
        }
        String body;
        switch (app) {
            case "Phone": body = "Pretend dialler. Ring 17775 to pretend-call Muse inside this app only — it is not a real phone number."; break;
            case "Messages": body = "Muse: Hello tech user support!\nYou: I booted " + os.name + "!\nMuse: Amazing — and the bootloader stayed locked."; break;
            case "Camera": body = "Pretend camera. Cheese! (No real photo was taken.)"; break;
            case "Photos": body = "Pretend gallery: rainbow, rocket, robot parade and a very good dog."; break;
            case "Clock": body = "The pretend time in " + os.name + " is " + new SimpleDateFormat("HH:mm", Locale.UK).format(new Date()) + "."; break;
            case "Browser": body = "Pretend browser. Search: \"how does OneOS work\" — answer: pretend magic, locked bootloader."; break;
            case "Music": body = "Now pretend-playing: Blissful Beats. Tap along!"; break;
            case "Calculator": body = "12 OSes + 1 tech user support = the best tablet ever."; break;
            case "Weather": body = "Pretend weather in " + os.name + ": sunny with a chance of rainbows."; break;
            case "Settings": body = os.name + " (pretend)\nBootloader: Locked\nRoot: Pretend only\nReal tablet: Safe and unchanged"; break;
            default: body = "This is the pretend " + app + " app inside pretend " + os.name + ".";
        }
        new AlertDialog.Builder(this)
            .setTitle(app + " — " + os.name)
            .setMessage(body)
            .setPositiveButton("Close", null).show();
    }

    void bringAppsDialog(Os os) {
        Set<String> brought = set("brought");
        boolean[] checked = new boolean[ONEUI_APPS.length];
        for (int i = 0; i < ONEUI_APPS.length; i++) checked[i] = brought.contains(ONEUI_APPS[i]);
        new AlertDialog.Builder(this)
            .setTitle("Bring apps from One UI")
            .setMultiChoiceItems(ONEUI_APPS, checked, (d, which, isChecked) -> checked[which] = isChecked)
            .setPositiveButton("Bring them over", (d, w) -> {
                Set<String> s = new HashSet<>();
                for (int i = 0; i < ONEUI_APPS.length; i++) if (checked[i]) s.add(ONEUI_APPS[i]);
                saveSet("brought", s);
                toast(s.size() + " pretend apps brought over — still signed in, just like real OneOS");
                if (os != null) showHome(os); else showList();
            })
            .setNegativeButton("Cancel", null).show();
    }
}
