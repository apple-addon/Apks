package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O0 {
    public static S.T0 a(float r3, int r4) {
            float r0 = p057cb.C3172l.f37050c
            r1 = r4 & 1
            r2 = 0
            if (r1 == 0) goto L8
            float r3 = (float) r2
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto Ld
            float r0 = (float) r2
        Ld:
            S.T0 r4 = new S.T0
            r4.<init>(r3, r0, r3, r0)
            return r4
    }

    public static S.T0 b(float r2, float r3, float r4, float r5, int r6) {
            r0 = r6 & 1
            r1 = 0
            if (r0 == 0) goto L6
            float r2 = (float) r1
        L6:
            r0 = r6 & 2
            if (r0 == 0) goto Lb
            float r3 = (float) r1
        Lb:
            r0 = r6 & 4
            if (r0 == 0) goto L10
            float r4 = (float) r1
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            float r5 = (float) r1
        L15:
            S.T0 r6 = new S.T0
            r6.<init>(r2, r3, r4, r5)
            return r6
    }

    public static final float c(S.R0 r1, O1.n r2) {
            O1.n r0 = O1.n.Ltr
            if (r2 != r0) goto L9
            float r1 = r1.b(r2)
            return r1
        L9:
            float r1 = r1.c(r2)
            return r1
    }

    public static final float d(S.R0 r1, O1.n r2) {
            O1.n r0 = O1.n.Ltr
            if (r2 != r0) goto L9
            float r1 = r1.c(r2)
            return r1
        L9:
            float r1 = r1.b(r2)
            return r1
    }

    public static final O0.i e(O0.i r3, S.R0 r4) {
            S.S0 r0 = new S.S0
            S.M0 r1 = new S.M0
            r2 = 0
            r1.<init>(r4, r2)
            r0.<init>(r4, r1)
            O0.i r3 = r3.d1(r0)
            return r3
    }

    public static final O0.i f(O0.i r6, float r7) {
            S.K0 r0 = new S.K0
            I.Y0 r5 = new I.Y0
            r1 = 3
            r5.<init>(r1)
            r2 = r7
            r3 = r7
            r4 = r7
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            O0.i r6 = r6.d1(r0)
            return r6
    }

    public static final O0.i g(O0.i r6, float r7, float r8) {
            S.K0 r0 = new S.K0
            S.N0 r5 = new S.N0
            r5.<init>(r7, r8)
            r3 = r7
            r4 = r8
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            O0.i r6 = r6.d1(r0)
            return r6
    }

    public static O0.i h(O0.i r2, float r3, float r4, int r5) {
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            float r3 = (float) r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            float r4 = (float) r1
        Lb:
            O0.i r2 = g(r2, r3, r4)
            return r2
    }

    public static final O0.i i(O0.i r6, float r7, float r8, float r9, float r10) {
            S.K0 r0 = new S.K0
            S.L0 r5 = new S.L0
            r5.<init>(r7, r8, r9, r10)
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            O0.i r6 = r6.d1(r0)
            return r6
    }

    public static O0.i j(O0.i r2, float r3, float r4, float r5, float r6, int r7) {
            r0 = r7 & 1
            r1 = 0
            if (r0 == 0) goto L6
            float r3 = (float) r1
        L6:
            r0 = r7 & 2
            if (r0 == 0) goto Lb
            float r4 = (float) r1
        Lb:
            r0 = r7 & 4
            if (r0 == 0) goto L10
            float r5 = (float) r1
        L10:
            r7 = r7 & 8
            if (r7 == 0) goto L15
            float r6 = (float) r1
        L15:
            O0.i r2 = i(r2, r3, r4, r5, r6)
            return r2
    }
}
