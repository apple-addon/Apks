package p246lf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f64473a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Map<java.lang.String, lf.a.c> f64474b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.Map<java.lang.String, lf.a.c> f64475c = null;

    /* JADX INFO: renamed from: lf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0760a implements lf.a.c {
        @Override // lf.a.c
        public final boolean a() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements lf.a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Long f64476a;

        @Override // lf.a.c
        public final boolean a() {
                r6 = this;
                java.lang.Long r0 = r6.f64476a
                r1 = 1
                if (r0 != 0) goto L31
                java.lang.Class<android.os.Build> r0 = android.os.Build.class
                java.lang.String r2 = "getLong"
                java.lang.Class<java.lang.String> r3 = java.lang.String.class
                java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.Exception -> L29
                java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r3)     // Catch: java.lang.Exception -> L29
                r0.setAccessible(r1)     // Catch: java.lang.Exception -> L29
                java.lang.String r2 = "ro.build.version.oneui"
                java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L29
                r3 = 0
                java.lang.Object r0 = r0.invoke(r3, r2)     // Catch: java.lang.Exception -> L29
                java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Exception -> L29
                r0.longValue()     // Catch: java.lang.Exception -> L29
                r6.f64476a = r0     // Catch: java.lang.Exception -> L29
                goto L31
            L29:
                r2 = -1
                java.lang.Long r0 = java.lang.Long.valueOf(r2)
                r6.f64476a = r0
            L31:
                java.lang.Long r6 = r6.f64476a
                long r2 = r6.longValue()
                r4 = 40100(0x9ca4, double:1.9812E-319)
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r6 < 0) goto L3f
                goto L40
            L3f:
                r1 = 0
            L40:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        boolean a();
    }

    static {
            r0 = 2130969104(0x7f040210, float:1.754688E38)
            int[] r0 = new int[]{r0}
            p246lf.a.f64473a = r0
            lf.a$a r0 = new lf.a$a
            r0.<init>()
            lf.a$b r1 = new lf.a$b
            r1.<init>()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = "fcnt"
            r2.put(r3, r0)
            java.lang.String r3 = "google"
            r2.put(r3, r0)
            java.lang.String r3 = "hmd global"
            r2.put(r3, r0)
            java.lang.String r3 = "infinix"
            r2.put(r3, r0)
            java.lang.String r3 = "infinix mobility limited"
            r2.put(r3, r0)
            java.lang.String r3 = "itel"
            r2.put(r3, r0)
            java.lang.String r3 = "kyocera"
            r2.put(r3, r0)
            java.lang.String r3 = "lenovo"
            r2.put(r3, r0)
            java.lang.String r3 = "lge"
            r2.put(r3, r0)
            java.lang.String r3 = "meizu"
            r2.put(r3, r0)
            java.lang.String r3 = "motorola"
            r2.put(r3, r0)
            java.lang.String r3 = "nothing"
            r2.put(r3, r0)
            java.lang.String r3 = "oneplus"
            r2.put(r3, r0)
            java.lang.String r3 = "oppo"
            r2.put(r3, r0)
            java.lang.String r3 = "realme"
            r2.put(r3, r0)
            java.lang.String r3 = "robolectric"
            r2.put(r3, r0)
            java.lang.String r3 = "samsung"
            r2.put(r3, r1)
            java.lang.String r1 = "sharp"
            r2.put(r1, r0)
            java.lang.String r1 = "shift"
            r2.put(r1, r0)
            java.lang.String r1 = "sony"
            r2.put(r1, r0)
            java.lang.String r1 = "tcl"
            r2.put(r1, r0)
            java.lang.String r1 = "tecno"
            r2.put(r1, r0)
            java.lang.String r1 = "tecno mobile limited"
            r2.put(r1, r0)
            java.lang.String r1 = "vivo"
            r2.put(r1, r0)
            java.lang.String r1 = "wingtech"
            r2.put(r1, r0)
            java.lang.String r1 = "xiaomi"
            r2.put(r1, r0)
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r2)
            p246lf.a.f64474b = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "asus"
            r1.put(r2, r0)
            java.lang.String r2 = "jio"
            r1.put(r2, r0)
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r1)
            p246lf.a.f64475c = r0
            return
    }
}
