package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p024b0.a2 f34474a = null;

    static {
            b0.a2 r0 = new b0.a2
            E1.B$a$a r1 = E1.B.a.f3049a
            r2 = 0
            r0.<init>(r1, r2, r2)
            p024b0.b2.f34474a = r0
            return
    }

    public static final E1.Y a(E1.Z r8, p507z1.C7015c r9) {
            E1.Y r8 = r8.a(r9)
            java.lang.String r0 = r9.f86347b
            int r0 = r0.length()
            z1.c r1 = r8.f3104a
            java.lang.String r2 = r1.f86347b
            int r2 = r2.length()
            r3 = 100
            int r4 = java.lang.Math.min(r0, r3)
            r5 = 0
            r6 = r5
        L1a:
            E1.B r7 = r8.f3105b
            if (r6 >= r4) goto L28
            int r7 = r7.b(r6)
            b(r7, r2, r6)
            int r6 = r6 + 1
            goto L1a
        L28:
            int r8 = r7.b(r0)
            b(r8, r2, r0)
            int r8 = java.lang.Math.min(r2, r3)
        L33:
            if (r5 >= r8) goto L3f
            int r3 = r7.a(r5)
            c(r3, r0, r5)
            int r5 = r5 + 1
            goto L33
        L3f:
            int r8 = r7.a(r2)
            c(r8, r0, r2)
            E1.Y r8 = new E1.Y
            b0.a2 r0 = new b0.a2
            java.lang.String r9 = r9.f86347b
            int r9 = r9.length()
            java.lang.String r2 = r1.f86347b
            int r2 = r2.length()
            r0.<init>(r7, r9, r2)
            r8.<init>(r1, r0)
            return r8
    }

    public static final void b(int r3, int r4, int r5) {
            r0 = 0
            if (r3 < 0) goto L6
            if (r3 > r4) goto L6
            r0 = 1
        L6:
            if (r0 != 0) goto L21
            java.lang.String r0 = "OffsetMapping.originalToTransformed returned invalid mapping: "
            java.lang.String r1 = " -> "
            java.lang.String r2 = " is not in range of transformed text [0, "
            java.lang.StringBuilder r3 = A.e.d(r0, r5, r1, r3, r2)
            r3.append(r4)
            r4 = 93
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            R.d.c(r3)
        L21:
            return
    }

    public static final void c(int r3, int r4, int r5) {
            r0 = 0
            if (r3 < 0) goto L6
            if (r3 > r4) goto L6
            r0 = 1
        L6:
            if (r0 != 0) goto L21
            java.lang.String r0 = "OffsetMapping.transformedToOriginal returned invalid mapping: "
            java.lang.String r1 = " -> "
            java.lang.String r2 = " is not in range of original text [0, "
            java.lang.StringBuilder r3 = A.e.d(r0, r5, r1, r3, r2)
            r3.append(r4)
            r4 = 93
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            R.d.c(r3)
        L21:
            return
    }
}
