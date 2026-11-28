package androidx.media3.ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.regex.Pattern f32106a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f32107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f32108b;

        public a(java.lang.String r1, java.util.Map r2) {
                r0 = this;
                r0.<init>()
                r0.f32107a = r1
                r0.f32108b = r2
                return
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0378b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Bg.d f32109e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final L4.j f32110f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f32113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f32114d;

        static {
                Bg.d r0 = new Bg.d
                r1 = 1
                r0.<init>(r1)
                androidx.media3.ui.b.C0378b.f32109e = r0
                L4.j r0 = new L4.j
                r0.<init>()
                androidx.media3.ui.b.C0378b.f32110f = r0
                return
        }

        public C0378b(int r1, int r2, java.lang.String r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.f32111a = r1
                r0.f32112b = r2
                r0.f32113c = r3
                r0.f32114d = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f32115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f32116b;

        public c() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f32115a = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f32116b = r0
                return
        }
    }

    static {
            java.lang.String r0 = "(&#13;)?&#10;"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            androidx.media3.ui.b.f32106a = r0
            return
    }

    public static java.lang.String a(java.lang.CharSequence r1) {
            java.lang.String r1 = android.text.Html.escapeHtml(r1)
            java.util.regex.Pattern r0 = androidx.media3.ui.b.f32106a
            java.util.regex.Matcher r1 = r0.matcher(r1)
            java.lang.String r0 = "<br>"
            java.lang.String r1 = r1.replaceAll(r0)
            return r1
    }
}
