package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {
    public static final p311p0.d0 a(p507z1.Q r8, int r9, int r10, int r11, long r12, boolean r14, boolean r15) {
            p0.d0 r0 = new p0.d0
            if (r14 == 0) goto L6
            r12 = 0
            goto L32
        L6:
            p0.D r14 = new p0.D
            p0.D$a r1 = new p0.D$a
            int r2 = p507z1.W.f86328c
            r2 = 32
            long r2 = r12 >> r2
            int r2 = (int) r2
            K1.g r3 = com.apple.android.music.library3.librarypin.p.i(r8, r2)
            r4 = 1
            r1.<init>(r3, r2, r4)
            p0.D$a r2 = new p0.D$a
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r12
            int r3 = (int) r6
            K1.g r6 = com.apple.android.music.library3.librarypin.p.i(r8, r3)
            r2.<init>(r6, r3, r4)
            boolean r12 = p507z1.W.h(r12)
            r14.<init>(r1, r2, r12)
            r12 = r14
        L32:
            p0.B r13 = new p0.B
            r13.<init>(r9, r10, r11, r8)
            r0.<init>(r15, r12, r13)
            return r0
    }
}
