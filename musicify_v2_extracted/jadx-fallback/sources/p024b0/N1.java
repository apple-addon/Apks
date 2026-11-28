package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N1 {
    public static final float a(p507z1.Q r3, int r4) {
            if (r4 < 0) goto L4d
            z1.P r0 = r3.f86313a
            z1.c r0 = r0.f86303a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            if (r0 != 0) goto Lf
            goto L4d
        Lf:
            z1.s r3 = r3.f86314b
            int r0 = r3.d(r4)
            int r1 = r3.f86398b
            int r1 = r1 + (-1)
            int r2 = r3.f86402f
            int r2 = r2 + (-1)
            int r1 = java.lang.Math.min(r1, r2)
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 0
            int r1 = r3.c(r0, r1)
            if (r4 <= r1) goto L2d
            goto L4d
        L2d:
            r3.m(r0)
            java.util.ArrayList r3 = r3.f86404h
            int r4 = com.apple.android.music.library3.Q0.s(r0, r3)
            java.lang.Object r3 = r3.get(r4)
            z1.u r3 = (p507z1.C7032u) r3
            z1.b r4 = r3.f86410a
            int r3 = r3.f86413d
            int r0 = r0 - r3
            A1.D r3 = r4.f86340d
            float r4 = r3.e(r0)
            float r3 = r3.g(r0)
            float r4 = r4 - r3
            return r4
        L4d:
            r3 = 0
            return r3
    }
}
