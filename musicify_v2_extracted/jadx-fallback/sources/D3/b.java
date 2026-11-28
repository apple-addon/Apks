package D3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f2542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2545d;

    public b(java.lang.String r6, byte[] r7, int r8, int r9) {
            r5 = this;
            r0 = 4
            r1 = 1
            r2 = 0
            r5.<init>()
            r6.getClass()
            r3 = -1
            int r4 = r6.hashCode()
            switch(r4) {
                case -1949883051: goto L3e;
                case -269399509: goto L33;
                case 1011693540: goto L28;
                case 1098277265: goto L1d;
                case 2002123038: goto L12;
                default: goto L11;
            }
        L11:
            goto L48
        L12:
            java.lang.String r4 = "auxiliary.tracks.map"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L1b
            goto L48
        L1b:
            r3 = r0
            goto L48
        L1d:
            java.lang.String r4 = "auxiliary.tracks.offset"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L26
            goto L48
        L26:
            r3 = 3
            goto L48
        L28:
            java.lang.String r4 = "auxiliary.tracks.length"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L31
            goto L48
        L31:
            r3 = 2
            goto L48
        L33:
            java.lang.String r4 = "auxiliary.tracks.interleaved"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L3c
            goto L48
        L3c:
            r3 = r1
            goto L48
        L3e:
            java.lang.String r4 = "com.android.capture.fps"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L47
            goto L48
        L47:
            r3 = r2
        L48:
            switch(r3) {
                case 0: goto L76;
                case 1: goto L63;
                case 2: goto L54;
                case 3: goto L54;
                case 4: goto L4c;
                default: goto L4b;
            }
        L4b:
            goto L82
        L4c:
            if (r9 != 0) goto L4f
            goto L50
        L4f:
            r1 = r2
        L50:
            F3.m.n(r1)
            goto L82
        L54:
            r0 = 78
            if (r9 != r0) goto L5e
            int r0 = r7.length
            r3 = 8
            if (r0 != r3) goto L5e
            goto L5f
        L5e:
            r1 = r2
        L5f:
            F3.m.n(r1)
            goto L82
        L63:
            r0 = 75
            if (r9 != r0) goto L71
            int r0 = r7.length
            if (r0 != r1) goto L71
            r0 = r7[r2]
            if (r0 == 0) goto L72
            if (r0 != r1) goto L71
            goto L72
        L71:
            r1 = r2
        L72:
            F3.m.n(r1)
            goto L82
        L76:
            r3 = 23
            if (r9 != r3) goto L7e
            int r3 = r7.length
            if (r3 != r0) goto L7e
            goto L7f
        L7e:
            r1 = r2
        L7f:
            F3.m.n(r1)
        L82:
            r5.f2542a = r6
            r5.f2543b = r7
            r5.f2544c = r8
            r5.f2545d = r9
            return
    }

    public final java.util.ArrayList b() {
            r4 = this;
            java.lang.String r0 = r4.f2542a
            java.lang.String r1 = "auxiliary.tracks.map"
            boolean r0 = r0.equals(r1)
            java.lang.String r1 = "Metadata is not an auxiliary tracks map"
            F3.m.x(r1, r0)
            byte[] r4 = r4.f2543b
            r0 = 1
            r0 = r4[r0]
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
        L18:
            if (r2 >= r0) goto L28
            int r3 = r2 + 2
            r3 = r4[r3]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.add(r3)
            int r2 = r2 + 1
            goto L18
        L28:
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L33
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<D3.b> r3 = D3.b.class
            if (r3 == r2) goto L10
            goto L33
        L10:
            D3.b r5 = (D3.b) r5
            java.lang.String r2 = r4.f2542a
            java.lang.String r3 = r5.f2542a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L33
            byte[] r2 = r4.f2543b
            byte[] r3 = r5.f2543b
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L33
            int r2 = r4.f2544c
            int r3 = r5.f2544c
            if (r2 != r3) goto L33
            int r4 = r4.f2545d
            int r5 = r5.f2545d
            if (r4 != r5) goto L33
            return r0
        L33:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f2542a
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            byte[] r1 = r3.f2543b
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * r2
            int r0 = r3.f2544c
            int r1 = r1 + r0
            int r1 = r1 * r2
            int r3 = r3.f2545d
            int r1 = r1 + r3
            return r1
    }

    public final java.lang.String toString() {
            r9 = this;
            java.lang.String r0 = r9.f2542a
            byte[] r1 = r9.f2543b
            int r2 = r9.f2545d
            if (r2 == 0) goto L82
            r9 = 1
            if (r2 == r9) goto L78
            r3 = 23
            r4 = 3
            r5 = 2
            java.lang.String r6 = "array too small: %s < %s"
            r7 = 4
            r8 = 0
            if (r2 == r3) goto L59
            r3 = 67
            if (r2 == r3) goto L3e
            r9 = 75
            if (r2 == r9) goto L32
            r9 = 78
            if (r2 == r9) goto L23
            goto Lab
        L23:
            C3.K r9 = new C3.K
            r9.<init>(r1)
            long r1 = r9.G()
            java.lang.String r9 = java.lang.String.valueOf(r1)
            goto Laf
        L32:
            r9 = r1[r8]
            int r9 = java.lang.Byte.toUnsignedInt(r9)
            java.lang.String r9 = java.lang.String.valueOf(r9)
            goto Laf
        L3e:
            int r2 = r1.length
            if (r2 < r7) goto L43
            r2 = r9
            goto L44
        L43:
            r2 = r8
        L44:
            int r3 = r1.length
            F3.m.l(r6, r3, r7, r2)
            r2 = r1[r8]
            r9 = r1[r9]
            r3 = r1[r5]
            r1 = r1[r4]
            int r9 = Yf.b.k1(r2, r9, r3, r1)
            java.lang.String r9 = java.lang.String.valueOf(r9)
            goto Laf
        L59:
            int r2 = r1.length
            if (r2 < r7) goto L5e
            r2 = r9
            goto L5f
        L5e:
            r2 = r8
        L5f:
            int r3 = r1.length
            F3.m.l(r6, r3, r7, r2)
            r2 = r1[r8]
            r9 = r1[r9]
            r3 = r1[r5]
            r1 = r1[r4]
            int r9 = Yf.b.k1(r2, r9, r3, r1)
            float r9 = java.lang.Float.intBitsToFloat(r9)
            java.lang.String r9 = java.lang.String.valueOf(r9)
            goto Laf
        L78:
            int r9 = C3.d0.f1720a
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            r9.<init>(r1, r2)
            goto Laf
        L82:
            java.lang.String r2 = "auxiliary.tracks.map"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto Lab
            java.util.ArrayList r9 = r9.b()
            java.lang.String r1 = "track types = "
            java.lang.StringBuilder r1 = G3.f.c(r1)
            Tf.f r2 = new Tf.f
            r3 = 44
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.<init>(r3)
            java.util.Iterator r9 = r9.iterator()
            r2.a(r1, r9)
            java.lang.String r9 = r1.toString()
            goto Laf
        Lab:
            java.lang.String r9 = C3.d0.c0(r1)
        Laf:
            java.lang.String r1 = "mdta: key="
            java.lang.String r2 = ", value="
            java.lang.String r9 = J4.C1480w1.d(r1, r0, r2, r9)
            return r9
    }
}
