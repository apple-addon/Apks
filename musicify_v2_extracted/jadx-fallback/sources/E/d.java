package E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f3007a = 0.0d;

    static {
            r0 = 4631530004285489152(0x4046800000000000, double:45.0)
            double r0 = java.lang.Math.toRadians(r0)
            double r0 = java.lang.Math.cos(r0)
            E.d.f3007a = r0
            return
    }

    public static float a(float r6, float r7, boolean r8) {
            if (r8 == 0) goto Lc
            double r0 = (double) r6
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = E.d.f3007a
            double r2 = r2 - r4
            double r6 = (double) r7
            double r2 = r2 * r6
            double r2 = r2 + r0
            float r6 = (float) r2
        Lc:
            return r6
    }

    public static float b(float r6, float r7, boolean r8) {
            r0 = 1069547520(0x3fc00000, float:1.5)
            if (r8 == 0) goto L10
            float r6 = r6 * r0
            double r0 = (double) r6
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = E.d.f3007a
            double r2 = r2 - r4
            double r6 = (double) r7
            double r2 = r2 * r6
            double r2 = r2 + r0
            float r6 = (float) r2
            return r6
        L10:
            float r6 = r6 * r0
            return r6
    }
}
