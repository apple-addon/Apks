package K;

/* JADX INFO: renamed from: K.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1555q0 implements V0.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K.C1555q0 f9772a = null;

    static {
            K.q0 r0 = new K.q0
            r0.<init>()
            K.C1555q0.f9772a = r0
            return
    }

    @Override // V0.f0
    public final V0.U a(long r5, O1.n r7, O1.c r8) {
            r4 = this;
            float r4 = K.X.f9558a
            int r4 = r8.x0(r4)
            float r4 = (float) r4
            V0.U$b r7 = new V0.U$b
            U0.d r8 = new U0.d
            float r0 = -r4
            r1 = 32
            long r1 = r5 >> r1
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r5 = r5 + r4
            r4 = 0
            r8.<init>(r4, r0, r1, r5)
            r7.<init>(r8)
            return r7
    }
}
