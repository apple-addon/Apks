package p507z1;

/* JADX INFO: renamed from: z1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7024l implements V0.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p507z1.C7024l f86380a = null;

    static {
            z1.l r0 = new z1.l
            r0.<init>()
            p507z1.C7024l.f86380a = r0
            return
    }

    @Override // V0.f0
    public final V0.U a(long r12, O1.n r14, O1.c r15) {
            r11 = this;
            float r11 = U0.f.c(r12)
            r14 = 1073741824(0x40000000, float:2.0)
            float r11 = r11 / r14
            int r14 = java.lang.Float.floatToRawIntBits(r11)
            long r14 = (long) r14
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r0 = (long) r11
            r11 = 32
            long r14 = r14 << r11
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r3 = r14 | r0
            V0.U$c r11 = new V0.U$c
            r14 = 0
            U0.d r2 = L0.a.e(r14, r12)
            r5 = r3
            r7 = r3
            r9 = r3
            U0.e r12 = Ei.N.a(r2, r3, r5, r7, r9)
            r11.<init>(r12)
            return r11
    }
}
