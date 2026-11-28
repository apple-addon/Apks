package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2384a = null;

        static {
                O.D0[] r0 = O.D0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O.D0 r1 = O.D0.Vertical     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O.D0 r1 = O.D0.Horizontal     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Ck.n0.a.f2384a = r0
                return
        }
    }

    public static final void a(U.InterfaceC2404d r18, Ck.r0 r19, java.lang.Integer r20, O0.i r21, boolean r22, O0.i r23, H0.h r24, p506z0.InterfaceC6988n r25, int r26) {
            r1 = r18
            r2 = r19
            r3 = r20
            r0 = r26
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "state"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = 1460064126(0x5706cf7e, float:1.4822573E14)
            r5 = r25
            z0.q r8 = r5.i(r4)
            r4 = r0 & 6
            if (r4 != 0) goto L2a
            boolean r4 = r8.O(r1)
            if (r4 == 0) goto L27
            r4 = 4
            goto L28
        L27:
            r4 = 2
        L28:
            r4 = r4 | r0
            goto L2b
        L2a:
            r4 = r0
        L2b:
            r6 = r0 & 48
            r7 = 32
            if (r6 != 0) goto L3c
            boolean r6 = r8.O(r2)
            if (r6 == 0) goto L39
            r6 = r7
            goto L3b
        L39:
            r6 = 16
        L3b:
            r4 = r4 | r6
        L3c:
            r6 = r0 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L4c
            boolean r6 = r8.C(r3)
            if (r6 == 0) goto L49
            r6 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r6 = 128(0x80, float:1.8E-43)
        L4b:
            r4 = r4 | r6
        L4c:
            r4 = r4 | 27648(0x6c00, float:3.8743E-41)
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r0
            r10 = r23
            if (r6 != 0) goto L61
            boolean r6 = r8.O(r10)
            if (r6 == 0) goto L5e
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L60
        L5e:
            r6 = 65536(0x10000, float:9.1835E-41)
        L60:
            r4 = r4 | r6
        L61:
            r6 = 1572864(0x180000, float:2.204052E-39)
            r6 = r6 & r0
            if (r6 != 0) goto L75
            r6 = r24
            boolean r9 = r8.C(r6)
            if (r9 == 0) goto L71
            r9 = 1048576(0x100000, float:1.469368E-39)
            goto L73
        L71:
            r9 = 524288(0x80000, float:7.34684E-40)
        L73:
            r4 = r4 | r9
            goto L77
        L75:
            r6 = r24
        L77:
            r9 = 599187(0x92493, float:8.3964E-40)
            r9 = r9 & r4
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r9 != r11) goto L90
            boolean r9 = r8.j()
            if (r9 != 0) goto L87
            goto L90
        L87:
            r8.I()
            r4 = r21
            r5 = r22
            goto L250
        L90:
            r8.z0()
            r9 = r0 & 1
            O0.i$a r11 = O0.i.a.f14365a
            if (r9 == 0) goto La8
            boolean r9 = r8.g0()
            if (r9 == 0) goto La0
            goto La8
        La0:
            r8.I()
            r13 = r21
            r9 = r22
            goto Laa
        La8:
            r13 = r11
            r9 = 1
        Laa:
            r8.Z()
            r14 = -1662944388(0xffffffff9ce17b7c, float:-1.4921171E-21)
            r8.P(r14)
            r14 = r4 & 112(0x70, float:1.57E-43)
            r15 = 0
            if (r14 != r7) goto Lbb
            r16 = 1
            goto Lbd
        Lbb:
            r16 = r15
        Lbd:
            java.lang.Object r7 = r8.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r16 != 0) goto Lc7
            if (r7 != r5) goto Ld0
        Lc7:
            Ck.h0 r7 = new Ck.h0
            r12 = 0
            r7.<init>(r2, r12)
            r8.t(r7)
        Ld0:
            oi.a r7 = (p308oi.a) r7
            r8.Y(r15)
            z0.M r7 = C4.f.f(r7)
            Ck.E r12 = new Ck.E
            r15 = 0
            r12.<init>(r3, r15, r2)
            z0.M r12 = C4.f.f(r12)
            java.lang.Object r15 = r12.getValue()
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L186
            r15 = -11550209(0xffffffffff4fc1ff, float:-2.7615748E38)
            r8.P(r15)
            O0.i r15 = com.apple.android.music.library3.X0.j(r11)
            java.lang.Object r7 = r7.getValue()
            O.D0 r7 = (O.D0) r7
            int[] r17 = Ck.n0.a.f2384a
            int r7 = r7.ordinal()
            r7 = r17[r7]
            r0 = 1
            if (r7 == r0) goto L14a
            r0 = 2
            if (r7 != r0) goto L141
            r0 = -1662931418(0xffffffff9ce1ae26, float:-1.4934267E-21)
            r8.P(r0)
            r0 = -1662930984(0xffffffff9ce1afd8, float:-1.4934706E-21)
            r8.P(r0)
            r0 = 32
            if (r14 != r0) goto L120
            r16 = 1
            goto L122
        L120:
            r16 = 0
        L122:
            java.lang.Object r0 = r8.A()
            if (r16 != 0) goto L12a
            if (r0 != r5) goto L133
        L12a:
            Ck.j0 r0 = new Ck.j0
            r5 = 0
            r0.<init>(r2, r5)
            r8.t(r0)
        L133:
            oi.l r0 = (p308oi.l) r0
            r5 = 0
            r8.Y(r5)
            O0.i r0 = V0.L.a(r11, r0)
            r8.Y(r5)
            goto L17d
        L141:
            r5 = 0
            r0 = -1662938162(0xffffffff9ce193ce, float:-1.4927458E-21)
            ai.n r0 = J3.A.a(r0, r8, r5)
            throw r0
        L14a:
            r0 = -1662936154(0xffffffff9ce19ba6, float:-1.4929485E-21)
            r8.P(r0)
            r0 = -1662935720(0xffffffff9ce19d58, float:-1.4929923E-21)
            r8.P(r0)
            r0 = 32
            if (r14 != r0) goto L15d
            r16 = 1
            goto L15f
        L15d:
            r16 = 0
        L15f:
            java.lang.Object r0 = r8.A()
            if (r16 != 0) goto L167
            if (r0 != r5) goto L170
        L167:
            Ck.i0 r0 = new Ck.i0
            r5 = 0
            r0.<init>(r2, r5)
            r8.t(r0)
        L170:
            oi.l r0 = (p308oi.l) r0
            r5 = 0
            r8.Y(r5)
            O0.i r0 = V0.L.a(r11, r0)
            r8.Y(r5)
        L17d:
            O0.i r0 = r15.d1(r0)
            r8.Y(r5)
            goto L233
        L186:
            z0.C0 r0 = r2.f2235s
            java.lang.Object r0 = r0.getValue()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L228
            r0 = -11093021(0xffffffffff56bbe3, float:-2.8543035E38)
            r8.P(r0)
            O0.i r0 = com.apple.android.music.library3.X0.j(r11)
            java.lang.Object r7 = r7.getValue()
            O.D0 r7 = (O.D0) r7
            int[] r15 = Ck.n0.a.f2384a
            int r7 = r7.ordinal()
            r7 = r15[r7]
            r15 = 1
            if (r7 == r15) goto L1ed
            r15 = 2
            if (r7 != r15) goto L1e4
            r7 = -1662916236(0xffffffff9ce1e974, float:-1.4949597E-21)
            r8.P(r7)
            r7 = -1662915802(0xffffffff9ce1eb26, float:-1.4950035E-21)
            r8.P(r7)
            r7 = 32
            if (r14 != r7) goto L1c3
            r16 = 1
            goto L1c5
        L1c3:
            r16 = 0
        L1c5:
            java.lang.Object r7 = r8.A()
            if (r16 != 0) goto L1cd
            if (r7 != r5) goto L1d6
        L1cd:
            Ck.l0 r7 = new Ck.l0
            r5 = 0
            r7.<init>(r2, r5)
            r8.t(r7)
        L1d6:
            oi.l r7 = (p308oi.l) r7
            r5 = 0
            r8.Y(r5)
            O0.i r7 = V0.L.a(r11, r7)
            r8.Y(r5)
            goto L220
        L1e4:
            r5 = 0
            r0 = -1662923414(0xffffffff9ce1cd6a, float:-1.4942349E-21)
            ai.n r0 = J3.A.a(r0, r8, r5)
            throw r0
        L1ed:
            r7 = -1662921420(0xffffffff9ce1d534, float:-1.4944363E-21)
            r8.P(r7)
            r7 = -1662920986(0xffffffff9ce1d6e6, float:-1.4944801E-21)
            r8.P(r7)
            r7 = 32
            if (r14 != r7) goto L200
            r16 = 1
            goto L202
        L200:
            r16 = 0
        L202:
            java.lang.Object r7 = r8.A()
            if (r16 != 0) goto L20a
            if (r7 != r5) goto L213
        L20a:
            Ck.k0 r7 = new Ck.k0
            r5 = 0
            r7.<init>(r2, r5)
            r8.t(r7)
        L213:
            oi.l r7 = (p308oi.l) r7
            r5 = 0
            r8.Y(r5)
            O0.i r7 = V0.L.a(r11, r7)
            r8.Y(r5)
        L220:
            O0.i r0 = r0.d1(r7)
            r8.Y(r5)
            goto L233
        L228:
            r5 = 0
            r0 = -10663144(0xffffffffff5d4b18, float:-2.941493E38)
            r8.P(r0)
            r8.Y(r5)
            r0 = r10
        L233:
            O0.i r0 = r13.d1(r0)
            java.lang.Object r5 = r12.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            int r4 = r4 >> 3
            r7 = 466046(0x71c7e, float:6.5307E-40)
            r4 = r4 & r7
            r7 = r6
            r6 = r5
            r5 = r9
            r9 = r4
            r4 = r0
            Ck.C1040z.a(r2, r3, r4, r5, r6, r7, r8, r9)
            r4 = r13
        L250:
            z0.S0 r9 = r8.a0()
            if (r9 == 0) goto L266
            Ck.m0 r0 = new Ck.m0
            r2 = r19
            r3 = r20
            r7 = r24
            r8 = r26
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L266:
            return
    }
}
