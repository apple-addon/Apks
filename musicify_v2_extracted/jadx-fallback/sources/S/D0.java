package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {
    public static final O0.i a(O0.i r3, p308oi.l<? super O1.c, O1.j> r4) {
            S.G0 r0 = new S.G0
            S.B0 r1 = new S.B0
            r2 = 0
            r1.<init>(r4, r2)
            r0.<init>(r4, r1)
            O0.i r3 = r3.d1(r0)
            return r3
    }

    public static final O0.i b(O0.i r2, float r3, float r4) {
            S.A0 r0 = new S.A0
            S.C0 r1 = new S.C0
            r1.<init>(r3, r4)
            r0.<init>(r3, r4, r1)
            O0.i r2 = r2.d1(r0)
            return r2
    }

    public static O0.i c(O0.i r2, float r3, float r4, int r5) {
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            float r3 = (float) r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            float r4 = (float) r1
        Lb:
            O0.i r2 = b(r2, r3, r4)
            return r2
    }
}
