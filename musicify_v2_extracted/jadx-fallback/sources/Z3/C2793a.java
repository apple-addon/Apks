package Z3;

/* JADX INFO: renamed from: Z3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2793a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28019a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f28020b = null;

    /* JADX INFO: renamed from: Z3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0310a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f28023c;

        public C0310a(int r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f28021a = r1
                r0.f28022b = r2
                r0.f28023c = r3
                return
        }
    }

    static {
            r0 = 13
            int[] r0 = new int[r0]
            r0 = {x0014: FILL_ARRAY_DATA , data: [96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350} // fill-array
            Z3.C2793a.f28019a = r0
            r0 = 16
            int[] r0 = new int[r0]
            r0 = {x0032: FILL_ARRAY_DATA , data: [0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1} // fill-array
            Z3.C2793a.f28020b = r0
            return
    }

    public static int a(C3.I r3) throws p509z3.B {
            r0 = 4
            int r0 = r3.g(r0)
            r1 = 15
            r2 = 0
            if (r0 != r1) goto L1e
            int r0 = r3.b()
            r1 = 24
            if (r0 < r1) goto L17
            int r3 = r3.g(r1)
            return r3
        L17:
            java.lang.String r3 = "AAC header insufficient data"
            z3.B r3 = p509z3.B.a(r2, r3)
            throw r3
        L1e:
            r3 = 13
            if (r0 >= r3) goto L27
            int[] r3 = Z3.C2793a.f28019a
            r3 = r3[r0]
            return r3
        L27:
            java.lang.String r3 = "AAC header wrong Sampling Frequency Index"
            z3.B r3 = p509z3.B.a(r2, r3)
            throw r3
    }

    public static Z3.C2793a.C0310a b(C3.I r11, boolean r12) throws p509z3.B {
            r0 = 5
            int r1 = r11.g(r0)
            r2 = 31
            r3 = 6
            if (r1 != r2) goto L10
            int r1 = r11.g(r3)
            int r1 = r1 + 32
        L10:
            int r4 = a(r11)
            r5 = 4
            int r6 = r11.g(r5)
            java.lang.String r7 = "mp4a.40."
            java.lang.String r7 = F9.c.a(r1, r7)
            r8 = 22
            if (r1 == r0) goto L27
            r9 = 29
            if (r1 != r9) goto L3e
        L27:
            int r4 = a(r11)
            int r0 = r11.g(r0)
            if (r0 != r2) goto L37
            int r0 = r11.g(r3)
            int r0 = r0 + 32
        L37:
            r1 = r0
            if (r1 != r8) goto L3e
            int r6 = r11.g(r5)
        L3e:
            if (r12 == 0) goto Ld0
            r12 = 17
            r0 = 1
            r2 = 3
            r9 = 2
            if (r1 == r0) goto L6a
            if (r1 == r9) goto L6a
            if (r1 == r2) goto L6a
            if (r1 == r5) goto L6a
            if (r1 == r3) goto L6a
            r5 = 7
            if (r1 == r5) goto L6a
            if (r1 == r12) goto L6a
            switch(r1) {
                case 19: goto L6a;
                case 20: goto L6a;
                case 21: goto L6a;
                case 22: goto L6a;
                case 23: goto L6a;
                default: goto L57;
            }
        L57:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Unsupported audio object type: "
            r11.<init>(r12)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            z3.B r11 = p509z3.B.c(r11)
            throw r11
        L6a:
            boolean r5 = r11.f()
            if (r5 == 0) goto L75
            java.lang.String r5 = "Unexpected frameLengthFlag = 1"
            C3.C1005x.g(r5)
        L75:
            boolean r5 = r11.f()
            if (r5 == 0) goto L80
            r5 = 14
            r11.o(r5)
        L80:
            boolean r5 = r11.f()
            if (r6 == 0) goto Lca
            r10 = 20
            if (r1 == r3) goto L8c
            if (r1 != r10) goto L8f
        L8c:
            r11.o(r2)
        L8f:
            if (r5 == 0) goto Laa
            if (r1 != r8) goto L98
            r3 = 16
            r11.o(r3)
        L98:
            if (r1 == r12) goto La4
            r12 = 19
            if (r1 == r12) goto La4
            if (r1 == r10) goto La4
            r12 = 23
            if (r1 != r12) goto La7
        La4:
            r11.o(r2)
        La7:
            r11.o(r0)
        Laa:
            switch(r1) {
                case 17: goto Lae;
                case 18: goto Lad;
                case 19: goto Lae;
                case 20: goto Lae;
                case 21: goto Lae;
                case 22: goto Lae;
                case 23: goto Lae;
                default: goto Lad;
            }
        Lad:
            goto Ld0
        Lae:
            int r11 = r11.g(r9)
            if (r11 == r9) goto Lb7
            if (r11 == r2) goto Lb7
            goto Ld0
        Lb7:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported epConfig: "
            r12.<init>(r0)
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            z3.B r11 = p509z3.B.c(r11)
            throw r11
        Lca:
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException
            r11.<init>()
            throw r11
        Ld0:
            int[] r11 = Z3.C2793a.f28020b
            r11 = r11[r6]
            r12 = -1
            if (r11 == r12) goto Ldd
            Z3.a$a r12 = new Z3.a$a
            r12.<init>(r4, r11, r7)
            return r12
        Ldd:
            r11 = 0
            z3.B r11 = p509z3.B.a(r11, r11)
            throw r11
    }
}
