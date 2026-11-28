package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final R1.d.a f16369a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p154h1.a {
    }

    static {
            R1.d$a r0 = new R1.d$a
            r0.<init>()
            R1.d.f16369a = r0
            return
    }

    public static final void a(R1.s r4, p291o1.E r5) {
            o1.b0 r5 = r5.f66494i0
            o1.v r5 = r5.f66677c
            r0 = 0
            long r0 = r5.I(r0)
            r5 = 32
            long r2 = r0 >> r5
            int r5 = (int) r2
            float r5 = java.lang.Float.intBitsToFloat(r5)
            int r5 = java.lang.Math.round(r5)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = java.lang.Math.round(r0)
            int r1 = r4.getMeasuredWidth()
            int r1 = r1 + r5
            int r2 = r4.getMeasuredHeight()
            int r2 = r2 + r0
            r4.layout(r5, r0, r1, r2)
            return
    }
}
