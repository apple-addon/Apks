package androidx.media3.p556ui;

import android.text.Html;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;
import p038Bg.C0399d;
import p238L4.C3468j;

/* JADX INFO: renamed from: androidx.media3.ui.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9242b {

    /* JADX INFO: renamed from: a */
    public static final Pattern f32589a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: renamed from: androidx.media3.ui.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final String f32590a;

        /* JADX INFO: renamed from: b */
        public final Object f32591b;

        public a(String str, Map map) {
            this.f32590a = str;
            this.f32591b = map;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: e */
        public static final C0399d f32592e = new C0399d(1);

        /* JADX INFO: renamed from: f */
        public static final C3468j f32593f = new C3468j();

        /* JADX INFO: renamed from: a */
        public final int f32594a;

        /* JADX INFO: renamed from: b */
        public final int f32595b;

        /* JADX INFO: renamed from: c */
        public final String f32596c;

        /* JADX INFO: renamed from: d */
        public final String f32597d;

        public b(int i10, int i11, String str, String str2) {
            this.f32594a = i10;
            this.f32595b = i11;
            this.f32596c = str;
            this.f32597d = str2;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final ArrayList f32598a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final ArrayList f32599b = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static String m13045a(CharSequence charSequence) {
        return f32589a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
