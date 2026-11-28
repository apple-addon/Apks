package Sb;

/* JADX INFO: renamed from: Sb.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2287t2 {

    /* JADX INFO: renamed from: Sb.t2$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20477a = null;

        static {
                Sb.T4[] r0 = Sb.T4.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Sb.T4 r1 = Sb.T4.RED_CARPET     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Sb.T4 r1 = Sb.T4.PLAYLIST_PLAYGROUND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Sb.T4 r1 = Sb.T4.PINS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Sb.T4 r1 = Sb.T4.NONE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Sb.C2287t2.a.f20477a = r0
                return
        }
    }

    public static final void a(com.apple.android.music.library.model.LibraryState r21, boolean r22, N8.q r23, p506z0.InterfaceC6988n r24, int r25) {
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r25
            r4 = 1
            r5 = 2
            r6 = 701845641(0x29d55089, float:9.473071E-14)
            r7 = r24
            z0.q r6 = r7.i(r6)
            boolean r7 = r6.O(r0)
            r8 = 4
            if (r7 == 0) goto L1c
            r7 = r8
            goto L1d
        L1c:
            r7 = r5
        L1d:
            r7 = r7 | r3
            boolean r9 = r6.c(r1)
            if (r9 == 0) goto L27
            r9 = 32
            goto L29
        L27:
            r9 = 16
        L29:
            r7 = r7 | r9
            boolean r9 = r6.C(r2)
            if (r9 == 0) goto L33
            r9 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r9 = 128(0x80, float:1.8E-43)
        L35:
            r7 = r7 | r9
            r7 = r7 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r7 != r9) goto L4a
            boolean r7 = r6.j()
            if (r7 != 0) goto L43
            goto L4a
        L43:
            r6.I()
        L46:
            r18 = r6
            goto L257
        L4a:
            r7 = -1423047902(0xffffffffab2e0322, float:-6.1821566E-13)
            r6.P(r7)
            java.lang.Object r7 = r6.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r9) goto L60
            Sa.j r7 = new Sa.j
            r7.<init>(r5)
            r6.t(r7)
        L60:
            oi.a r7 = (p308oi.a) r7
            r10 = 0
            r11 = -1423043229(0xffffffffab2e1563, float:-6.18469E-13)
            java.lang.Object r11 = J3.C.d(r11, r6, r10)
            java.lang.String r12 = ""
            if (r11 != r9) goto Lfe
            com.apple.android.music.library.model.LibraryState r11 = com.apple.android.music.library.model.LibraryState.NORMAL
            if (r0 != r11) goto Lf0
            ja.c r11 = p202ja.C5107c.f60731a
            r11.getClass()
            ja.E0 r14 = p202ja.C5107c.f()
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r13 = p202ja.C5107c.f60707C
            java.lang.Object r13 = r14.d(r13, r15)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r11.getClass()
            ja.E0 r11 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r14 = p202ja.C5107c.f60708D
            java.lang.Object r11 = r11.d(r14, r12)
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            int r14 = r11.length()
            if (r14 != 0) goto L9f
            r11 = 0
        L9f:
            java.lang.String r11 = (java.lang.String) r11
            if (r11 != 0) goto La4
            r11 = r12
        La4:
            int r14 = r11.length()
            if (r14 <= 0) goto Lb8
            java.time.LocalDate r11 = java.time.LocalDate.parse(r11)     // Catch: java.lang.Exception -> Lb8
            java.time.LocalDate r14 = java.time.LocalDate.now()     // Catch: java.lang.Exception -> Lb8
            boolean r11 = r11.isAfter(r14)     // Catch: java.lang.Exception -> Lb8
            r11 = r11 ^ r4
            goto Lb9
        Lb8:
            r11 = r10
        Lb9:
            com.apple.android.music.utils.i r14 = com.apple.android.music.utils.C4153i.f51285a
            r14.getClass()
            lb.b r14 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r14 = r14.d()
            com.apple.android.music.storeapi.model.BagConfig r14 = r14.lastBagConfig()
            if (r14 == 0) goto Lf0
            boolean r14 = r14.isAnthemEnabled()
            if (r14 == 0) goto Lf0
            Qb.a r14 = Qb.a.f15781a
            r14.getClass()
            boolean r14 = Qb.a.h()
            if (r14 == 0) goto Lf0
            com.apple.android.music.AppleMusicApplication r14 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r14 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r14 = com.apple.android.music.utils.C4153i.y(r14)
            if (r14 != 0) goto Lf0
            if (r13 != 0) goto Lf0
            if (r11 != 0) goto Lf0
            Sb.T4 r11 = Sb.T4.PLAYLIST_PLAYGROUND
            goto Lf7
        Lf0:
            if (r1 == 0) goto Lf5
            Sb.T4 r11 = Sb.T4.PINS
            goto Lf7
        Lf5:
            Sb.T4 r11 = Sb.T4.NONE
        Lf7:
            z0.C0 r11 = C4.f.h(r11)
            r6.t(r11)
        Lfe:
            z0.t0 r11 = (p506z0.InterfaceC7000t0) r11
            r6.Y(r10)
            java.lang.Object r13 = r11.getValue()
            Sb.T4 r13 = (Sb.T4) r13
            int[] r14 = Sb.C2287t2.a.f20477a
            int r13 = r13.ordinal()
            r13 = r14[r13]
            r15 = 2132018697(0x7f140609, float:1.9675708E38)
            r16 = 2131231650(0x7f0803a2, float:1.8079387E38)
            r14 = 2132018698(0x7f14060a, float:1.967571E38)
            if (r13 == r4) goto L1fd
            if (r13 == r5) goto L172
            r5 = 3
            if (r13 == r5) goto L139
            if (r13 != r8) goto L131
            r5 = -1162004361(0xffffffffbabd3877, float:-0.0014436383)
            r6.P(r5)
            r6.Y(r10)
            r8 = 0
            r9 = 0
            r10 = 0
            goto L22e
        L131:
            r0 = -1423023915(0xffffffffab2e60d5, float:-6.19516E-13)
            ai.n r0 = J3.A.a(r0, r6, r10)
            throw r0
        L139:
            r5 = -1162764915(0xffffffffbab19d8d, float:-0.0013550982)
            r6.P(r5)
            r5 = -1422981117(0xffffffffab2f0803, float:-6.218361E-13)
            r6.P(r5)
            boolean r5 = r6.C(r2)
            java.lang.Object r7 = r6.A()
            if (r5 != 0) goto L151
            if (r7 != r9) goto L159
        L151:
            G5.k r7 = new G5.k
            r7.<init>(r2, r4, r11)
            r6.t(r7)
        L159:
            oi.a r7 = (p308oi.a) r7
            r6.Y(r10)
            java.lang.String r13 = O1.q.s(r6, r14)
            java.lang.String r5 = O1.q.s(r6, r15)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r16)
            r6.Y(r10)
        L16d:
            r9 = r5
            r10 = r8
            r8 = r13
            goto L22e
        L172:
            r7 = -1163691784(0xffffffffbaa378f8, float:-0.0012471965)
            r6.P(r7)
            r7 = -1423007340(0xffffffffab2ea194, float:-6.204145E-13)
            r6.P(r7)
            java.lang.Object r7 = r6.A()
            if (r7 != r9) goto L1cd
            ja.c r7 = p202ja.C5107c.f60731a
            r7.getClass()
            ja.E0 r8 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r13 = p202ja.C5107c.f60708D
            java.lang.Object r8 = r8.d(r13, r12)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            int r14 = r8.length()
            if (r14 != 0) goto L19c
            r8 = 0
        L19c:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L1a1
            goto L1a2
        L1a1:
            r12 = r8
        L1a2:
            int r8 = r12.length()
            if (r8 != 0) goto L1c8
            java.time.LocalDate r8 = java.time.LocalDate.now()
            java.lang.Object r12 = r11.getValue()
            Sb.T4 r12 = (Sb.T4) r12
            long r14 = r12.a()
            java.time.LocalDate r8 = r8.plusDays(r14)
            java.lang.String r8 = r8.toString()
            r7.getClass()
            ja.E0 r7 = p202ja.C5107c.f()
            r7.h(r13, r8)
        L1c8:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            r6.t(r7)
        L1cd:
            r7 = -1422995692(0xffffffffab2ecf14, float:-6.2104597E-13)
            java.lang.Object r7 = J3.C.d(r7, r6, r10)
            if (r7 != r9) goto L1de
            Ba.N r7 = new Ba.N
            r7.<init>(r11, r5)
            r6.t(r7)
        L1de:
            oi.a r7 = (p308oi.a) r7
            r6.Y(r10)
            r5 = 2132019185(0x7f1407f1, float:1.9676698E38)
            java.lang.String r13 = O1.q.s(r6, r5)
            r5 = 2132019184(0x7f1407f0, float:1.9676696E38)
            java.lang.String r5 = O1.q.s(r6, r5)
            r8 = 2131231649(0x7f0803a1, float:1.8079385E38)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6.Y(r10)
            goto L16d
        L1fd:
            r5 = -1164065396(0xffffffffba9dc58c, float:-0.0012037023)
            r6.P(r5)
            r5 = -1423023068(0xffffffffab2e6424, float:-6.195619E-13)
            r6.P(r5)
            java.lang.Object r5 = r6.A()
            if (r5 != r9) goto L217
            Ck.w r5 = new Ck.w
            r5.<init>(r11, r4)
            r6.t(r5)
        L217:
            r7 = r5
            oi.a r7 = (p308oi.a) r7
            r6.Y(r10)
            java.lang.String r13 = O1.q.s(r6, r14)
            java.lang.String r5 = O1.q.s(r6, r15)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r16)
            r6.Y(r10)
            goto L16d
        L22e:
            java.lang.Object r5 = r11.getValue()
            Sb.T4 r5 = (Sb.T4) r5
            Sb.T4 r11 = Sb.T4.NONE
            if (r5 == r11) goto L46
            O0.i$a r5 = O0.i.a.f14365a
            r11 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r11 = E1.M.f(r6, r11)
            r12 = 0
            O0.i r11 = S.O0.h(r5, r12, r11, r4)
            r17 = 0
            r19 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r20 = 2016(0x7e0, float:2.825E-42)
            r18 = r6
            Sb.D0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        L257:
            z0.S0 r4 = r18.a0()
            if (r4 == 0) goto L264
            Sb.s2 r5 = new Sb.s2
            r5.<init>(r0, r1, r2, r3)
            r4.f85921d = r5
        L264:
            return
    }
}
