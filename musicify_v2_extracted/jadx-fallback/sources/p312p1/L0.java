package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p312p1.L0 f67815a = null;

    static {
            p1.L0 r0 = new p1.L0
            r0.<init>()
            p312p1.L0.f67815a = r0
            return
    }

    public final boolean a(android.view.MotionEvent r3, int r4) {
            r2 = this;
            float r2 = r3.getRawX(r4)
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2 = r2 & r0
            r1 = 2139095040(0x7f800000, float:Infinity)
            if (r2 >= r1) goto L1d
            float r2 = r3.getRawY(r4)
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            r2 = r2 & r0
            if (r2 >= r1) goto L1d
            r2 = 1
            return r2
        L1d:
            r2 = 0
            return r2
    }
}
