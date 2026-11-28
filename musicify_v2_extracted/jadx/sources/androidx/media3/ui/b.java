package androidx.media3.ui;

import Bg.d;
import L4.j;
import android.text.Html;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f32106a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f32107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f32108b;

        public a(String str, Map map) {
            this.f32107a = str;
            this.f32108b = map;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0378b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f32109e = new d(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final j f32110f = new j();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f32113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f32114d;

        public C0378b(int i10, int i11, String str, String str2) {
            this.f32111a = i10;
            this.f32112b = i11;
            this.f32113c = str;
            this.f32114d = str2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f32115a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f32116b = new ArrayList();
    }

    public static String a(CharSequence charSequence) {
        return f32106a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
