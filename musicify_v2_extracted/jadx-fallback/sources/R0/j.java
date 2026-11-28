package R0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final boolean a(R0.h r10, long r11) {
            O0.i$c r0 = r10.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L7
            goto L5b
        L7:
            o1.E r0 = p291o1.C5571k.g(r10)
            o1.b0 r0 = r0.f66494i0
            o1.v r0 = r0.f66677c
            o1.I0 r1 = r0.f66811z0
            boolean r1 = r1.f14366H
            if (r1 != 0) goto L16
            goto L5b
        L16:
            r1 = 0
            long r0 = r0.I(r1)
            r2 = 32
            long r3 = r0 >> r2
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r6 = r10.f16300U
            long r8 = r6 >> r2
            int r10 = (int) r8
            float r10 = (float) r10
            float r10 = r10 + r3
            long r6 = r6 & r4
            int r1 = (int) r6
            float r1 = (float) r1
            float r1 = r1 + r0
            long r6 = r11 >> r2
            int r2 = (int) r6
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 > 0) goto L5b
            int r10 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r10 > 0) goto L5b
            long r10 = r11 & r4
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r11 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r11 > 0) goto L5b
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 > 0) goto L5b
            r10 = 1
            return r10
        L5b:
            r10 = 0
            return r10
    }
}
