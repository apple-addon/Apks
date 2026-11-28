package p028b4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p028b4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.l0 f35070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35071b;

    public f(int r1, Uf.l0 r2) {
            r0 = this;
            r0.<init>()
            r0.f35071b = r1
            r0.f35070a = r2
            return
    }

    public static p028b4.f b(int r14, C3.K r15) {
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            int r1 = r15.f1640c
            r2 = -2
        L8:
            int r3 = r15.a()
            r4 = 8
            if (r3 <= r4) goto L1a5
            int r3 = r15.o()
            int r5 = r15.o()
            int r6 = r15.f1639b
            int r6 = r6 + r5
            r15.M(r6)
            r5 = 1414744396(0x5453494c, float:3.6298713E12)
            if (r3 != r5) goto L2d
            int r3 = r15.o()
            b4.f r3 = b(r3, r15)
            goto L188
        L2d:
            r5 = 12
            r7 = 0
            r8 = 4
            switch(r3) {
                case 1718776947: goto L93;
                case 1751742049: goto L73;
                case 1752331379: goto L48;
                case 1852994675: goto L37;
                default: goto L34;
            }
        L34:
            r3 = r7
            goto L188
        L37:
            b4.h r3 = new b4.h
            int r4 = r15.a()
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r4 = r15.y(r4, r5)
            r3.<init>(r4)
            goto L188
        L48:
            r3 = r8
            int r8 = r15.o()
            r15.O(r5)
            r15.o()
            int r9 = r15.o()
            int r10 = r15.o()
            r15.O(r3)
            int r11 = r15.o()
            int r12 = r15.o()
            r15.O(r3)
            int r13 = r15.o()
            b4.d r7 = new b4.d
            r7.<init>(r8, r9, r10, r11, r12, r13)
            goto L34
        L73:
            r3 = r8
            int r7 = r15.o()
            r15.O(r4)
            int r4 = r15.o()
            int r8 = r15.o()
            r15.O(r3)
            r15.o()
            r15.O(r5)
            b4.c r3 = new b4.c
            r3.<init>(r7, r4, r8)
            goto L188
        L93:
            r3 = r8
            r4 = 2
            if (r2 != r4) goto Le1
            r15.O(r3)
            int r4 = r15.o()
            int r5 = r15.o()
            r15.O(r3)
            int r3 = r15.o()
            switch(r3) {
                case 808802372: goto Lba;
                case 826496577: goto Lb7;
                case 828601953: goto Lb7;
                case 842289229: goto Lb4;
                case 859066445: goto Lb1;
                case 875967048: goto Lb7;
                case 877677894: goto Lba;
                case 1145656883: goto Lba;
                case 1145656920: goto Lba;
                case 1196444237: goto Lae;
                case 1482049860: goto Lba;
                case 1684633208: goto Lba;
                case 1735420525: goto Lae;
                case 2021026148: goto Lba;
                default: goto Lac;
            }
        Lac:
            r8 = r7
            goto Lbc
        Lae:
            java.lang.String r8 = "video/mjpeg"
            goto Lbc
        Lb1:
            java.lang.String r8 = "video/mp43"
            goto Lbc
        Lb4:
            java.lang.String r8 = "video/mp42"
            goto Lbc
        Lb7:
            java.lang.String r8 = "video/avc"
            goto Lbc
        Lba:
            java.lang.String r8 = "video/mp4v-es"
        Lbc:
            if (r8 != 0) goto Lc5
            java.lang.String r4 = "Ignoring track with unsupported compression "
            A3.f.f(r3, r4)
            goto L34
        Lc5:
            z3.r$a r3 = new z3.r$a
            r3.<init>()
            r3.f86966u = r4
            r3.f86967v = r5
            java.lang.String r4 = p509z3.A.n(r8)
            r3.f86959n = r4
            b4.g r4 = new b4.g
            z3.r r5 = new z3.r
            r5.<init>(r3)
            r4.<init>(r5)
            r3 = r4
            goto L188
        Le1:
            r3 = 1
            if (r2 != r3) goto L171
            int r4 = r15.t()
            java.lang.String r5 = "audio/raw"
            java.lang.String r8 = "audio/mp4a-latm"
            if (r4 == r3) goto L10b
            r3 = 85
            if (r4 == r3) goto L108
            r3 = 255(0xff, float:3.57E-43)
            if (r4 == r3) goto L106
            r3 = 8192(0x2000, float:1.148E-41)
            if (r4 == r3) goto L103
            r3 = 8193(0x2001, float:1.1481E-41)
            if (r4 == r3) goto L100
            r3 = r7
            goto L10c
        L100:
            java.lang.String r3 = "audio/vnd.dts"
            goto L10c
        L103:
            java.lang.String r3 = "audio/ac3"
            goto L10c
        L106:
            r3 = r8
            goto L10c
        L108:
            java.lang.String r3 = "audio/mpeg"
            goto L10c
        L10b:
            r3 = r5
        L10c:
            if (r3 != 0) goto L115
            java.lang.String r3 = "Ignoring track with unsupported format tag "
            A3.f.f(r4, r3)
            goto L34
        L115:
            int r4 = r15.t()
            int r7 = r15.o()
            r9 = 6
            r15.O(r9)
            int r9 = r15.t()
            int r10 = C3.d0.f1720a
            java.nio.ByteOrder r10 = java.nio.ByteOrder.LITTLE_ENDIAN
            int r9 = C3.d0.A(r9, r10)
            int r10 = r15.a()
            r11 = 0
            if (r10 <= 0) goto L139
            int r10 = r15.t()
            goto L13a
        L139:
            r10 = r11
        L13a:
            z3.r$a r12 = new z3.r$a
            r12.<init>()
            java.lang.String r13 = p509z3.A.n(r3)
            r12.f86959n = r13
            r12.f86931F = r4
            r12.f86932G = r7
            boolean r4 = r3.equals(r5)
            if (r4 == 0) goto L153
            if (r9 == 0) goto L153
            r12.f86933H = r9
        L153:
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L166
            if (r10 <= 0) goto L166
            byte[] r3 = new byte[r10]
            r15.k(r3, r11, r10)
            Uf.l0 r3 = Uf.E.E(r3)
            r12.f86962q = r3
        L166:
            b4.g r3 = new b4.g
            z3.r r4 = new z3.r
            r4.<init>(r12)
            r3.<init>(r4)
            goto L188
        L171:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Ignoring strf box for unsupported track type: "
            r3.<init>(r4)
            java.lang.String r4 = C3.d0.D(r2)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            C3.C1005x.g(r3)
            goto L34
        L188:
            if (r3 == 0) goto L19d
            int r4 = r3.getType()
            r5 = 1752331379(0x68727473, float:4.5798432E24)
            if (r4 != r5) goto L19a
            r2 = r3
            b4.d r2 = (p028b4.d) r2
            int r2 = r2.a()
        L19a:
            r0.c(r3)
        L19d:
            r15.N(r6)
            r15.M(r1)
            goto L8
        L1a5:
            b4.f r15 = new b4.f
            Uf.l0 r0 = r0.g()
            r15.<init>(r14, r0)
            return r15
    }

    public final <T extends p028b4.a> T a(java.lang.Class<T> r3) {
            r2 = this;
            r0 = 0
            Uf.l0 r2 = r2.f35070a
            Uf.E$b r2 = r2.B(r0)
        L7:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r2.next()
            b4.a r0 = (p028b4.a) r0
            java.lang.Class r1 = r0.getClass()
            if (r1 != r3) goto L7
            return r0
        L1a:
            r2 = 0
            return r2
    }

    @Override // p028b4.a
    public final int getType() {
            r0 = this;
            int r0 = r0.f35071b
            return r0
    }
}
