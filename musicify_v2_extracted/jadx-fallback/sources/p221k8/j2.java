package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j2 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.Ticket> f62396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.Ticket, kotlin.Unit> f62397b;

        public a(java.util.List<com.apple.android.music.mediaapi.models.Ticket> r1, p308oi.l<? super com.apple.android.music.mediaapi.models.Ticket, kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f62396a = r1
                r0.f62397b = r2
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(U.InterfaceC2404d r2, java.lang.Integer r3, p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
                r1 = this;
                U.d r2 = (U.InterfaceC2404d) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                java.lang.String r0 = "$this$items"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = r5 & 48
                if (r2 != 0) goto L25
                boolean r2 = r4.e(r3)
                if (r2 == 0) goto L22
                r2 = 32
                goto L24
            L22:
                r2 = 16
            L24:
                r5 = r5 | r2
            L25:
                r2 = r5 & 145(0x91, float:2.03E-43)
                r5 = 144(0x90, float:2.02E-43)
                if (r2 != r5) goto L36
                boolean r2 = r4.j()
                if (r2 != 0) goto L32
                goto L36
            L32:
                r4.I()
                goto L72
            L36:
                java.util.List<com.apple.android.music.mediaapi.models.Ticket> r2 = r1.f62396a
                java.lang.Object r2 = r2.get(r3)
                com.apple.android.music.mediaapi.models.Ticket r2 = (com.apple.android.music.mediaapi.models.Ticket) r2
                java.lang.String r3 = r2.getVendor()
                if (r3 == 0) goto L72
                r5 = -1135092559(0xffffffffbc57dcb1, float:-0.0131751755)
                r4.P(r5)
                oi.l<com.apple.android.music.mediaapi.models.Ticket, kotlin.Unit> r1 = r1.f62397b
                boolean r5 = r4.O(r1)
                boolean r0 = r4.C(r2)
                r5 = r5 | r0
                java.lang.Object r0 = r4.A()
                if (r5 != 0) goto L5f
                z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != r5) goto L68
            L5f:
                G5.k r0 = new G5.k
                r5 = 6
                r0.<init>(r1, r5, r2)
                r4.t(r0)
            L68:
                oi.a r0 = (p308oi.a) r0
                r4.J()
                r1 = 0
                r2 = 0
                p221k8.f2.a(r1, r3, r0, r4, r2)
            L72:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.DataProvider f62398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f62399b;

        public b(com.apple.android.music.mediaapi.models.DataProvider r1, p308oi.l<? super java.lang.String, kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f62398a = r1
                r0.f62399b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r7 = this;
                U.d r8 = (U.InterfaceC2404d) r8
                r4 = r9
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                java.lang.String r10 = "$this$item"
                kotlin.jvm.internal.l.g(r8, r10)
                r8 = r9 & 17
                r9 = 16
                if (r8 != r9) goto L21
                boolean r8 = r4.j()
                if (r8 != 0) goto L1d
                goto L21
            L1d:
                r4.I()
                goto L40
            L21:
                r8 = 0
                com.apple.android.music.mediaapi.models.DataProvider r9 = r7.f62398a
                if (r9 == 0) goto L2c
                java.lang.String r10 = r9.getName()
                r1 = r10
                goto L2d
            L2c:
                r1 = r8
            L2d:
                if (r9 == 0) goto L33
                java.lang.String r8 = r9.getUrl()
            L33:
                r2 = r8
                if (r1 == 0) goto L40
                if (r2 == 0) goto L40
                r0 = 0
                oi.l<java.lang.String, kotlin.Unit> r3 = r7.f62399b
                r5 = 0
                r6 = 1
                p221k8.m2.a(r0, r1, r2, r3, r4, r5, r6)
            L40:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public static final void a(java.util.List<com.apple.android.music.mediaapi.models.Ticket> r35, com.apple.android.music.mediaapi.models.DataProvider r36, p308oi.l<? super com.apple.android.music.mediaapi.models.Ticket, kotlin.Unit> r37, p308oi.l<? super java.lang.String, kotlin.Unit> r38, p506z0.InterfaceC6988n r39, int r40) {
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            java.lang.String r0 = "tickets"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onTicketClicked"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onVendorFootnoteClicked"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 547845591(0x20a775d7, float:2.836888E-19)
            r5 = r39
            z0.q r14 = r5.i(r0)
            boolean r0 = r14.C(r1)
            if (r0 == 0) goto L28
            r0 = 4
            goto L29
        L28:
            r0 = 2
        L29:
            r0 = r40 | r0
            boolean r5 = r14.C(r2)
            if (r5 == 0) goto L34
            r5 = 32
            goto L36
        L34:
            r5 = 16
        L36:
            r0 = r0 | r5
            boolean r5 = r14.C(r3)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L41
            r5 = r6
            goto L43
        L41:
            r5 = 128(0x80, float:1.8E-43)
        L43:
            r0 = r0 | r5
            boolean r5 = r14.C(r4)
            r7 = 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L4e
            r5 = r7
            goto L50
        L4e:
            r5 = 1024(0x400, float:1.435E-42)
        L50:
            r0 = r0 | r5
            r5 = r0 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r5 != r8) goto L64
            boolean r5 = r14.j()
            if (r5 != 0) goto L5e
            goto L64
        L5e:
            r14.I()
            r0 = r3
            goto L192
        L64:
            O0.i$a r5 = O0.i.a.f14365a
            java.lang.String r8 = "ticket_modal_bottom_sheet"
            O0.i r8 = com.apple.android.music.utils.ExtensionsKt.b(r5, r8, r14)
            S.e$l r9 = S.C2057e.f18733c
            O0.e$a r10 = O0.c.a.f14350m
            r11 = 0
            S.z r9 = S.C2099x.a(r9, r10, r14, r11)
            long r12 = r14.f86140T
            int r10 = java.lang.Long.hashCode(r12)
            z0.J0 r12 = r14.T()
            O0.i r8 = O0.h.c(r8, r14)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r15 = r14.f86139S
            if (r15 == 0) goto L95
            r14.H(r13)
            goto L98
        L95:
            r14.r()
        L98:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r13, r14)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r9, r14)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r9, r10)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r9)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r9, r14)
            O0.e$a r8 = O0.c.a.f14351n
            r9 = r6
            S.e0 r6 = new S.e0
            r6.<init>(r8)
            r10 = 2132018577(0x7f140591, float:1.9675465E38)
            java.lang.String r10 = O1.q.s(r14, r10)
            z0.E1 r12 = Rb.n.f17010e
            java.lang.Object r12 = r14.y(r12)
            bc.g r12 = (p036bc.g) r12
            g8.a r12 = r12.f35710n
            z1.X r25 = r12.d(r14)
            r24 = 0
            r27 = 0
            r12 = r7
            r13 = r8
            r7 = 0
            r16 = r5
            r15 = r9
            r5 = r10
            r9 = 0
            r17 = r11
            r11 = 0
            r18 = r12
            r12 = 0
            r19 = r13
            r13 = 0
            r26 = r14
            r20 = r15
            r14 = 0
            r21 = r16
            r16 = 0
            r22 = r17
            r17 = 0
            r23 = r18
            r28 = r19
            r18 = 0
            r29 = r20
            r20 = 0
            r30 = r21
            r21 = 0
            r31 = r22
            r22 = 0
            r32 = r23
            r23 = 0
            r33 = r28
            r28 = 0
            r34 = r29
            r29 = 131068(0x1fffc, float:1.83665E-40)
            r3 = r30
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r14 = r26
            java.lang.String r5 = "ticket_modal_ticket_list"
            O0.i r5 = com.apple.android.music.utils.ExtensionsKt.b(r3, r5, r14)
            r3 = 3
            r6 = 0
            U.L r3 = U.O.a(r6, r14, r3)
            float r6 = p221k8.k2.f62415c
            float r7 = p221k8.k2.f62413a
            float r8 = p221k8.k2.f62414b
            S.T0 r9 = new S.T0
            r9.<init>(r6, r7, r6, r8)
            float r6 = p221k8.k2.f62416d
            S.e$j r8 = S.C2057e.g(r6)
            r6 = 1636353032(0x6188c408, float:3.1536034E20)
            r14.P(r6)
            boolean r6 = r14.C(r1)
            r7 = r0 & 896(0x380, float:1.256E-42)
            r11 = 1
            r15 = 256(0x100, float:3.59E-43)
            if (r7 != r15) goto L14d
            r7 = r11
            goto L14e
        L14d:
            r7 = 0
        L14e:
            r6 = r6 | r7
            boolean r7 = r14.C(r2)
            r6 = r6 | r7
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r12 = 2048(0x800, float:2.87E-42)
            if (r0 != r12) goto L15c
            r0 = r11
            goto L15d
        L15c:
            r0 = 0
        L15d:
            r0 = r0 | r6
            java.lang.Object r6 = r14.A()
            if (r0 != 0) goto L16c
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r0) goto L169
            goto L16c
        L169:
            r0 = r37
            goto L176
        L16c:
            k8.h2 r6 = new k8.h2
            r0 = r37
            r6.<init>(r1, r0, r2, r4)
            r14.t(r6)
        L176:
            r13 = r6
            oi.l r13 = (p308oi.l) r13
            r6 = 0
            r14.Y(r6)
            r6 = r11
            r11 = 0
            r12 = 0
            r10 = 0
            r15 = 221184(0x36000, float:3.09945E-40)
            r16 = 456(0x1c8, float:6.39E-43)
            r7 = r6
            r6 = r3
            r3 = r7
            r7 = r9
            r9 = r33
            U.C2403c.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r14.Y(r3)
        L192:
            z0.S0 r7 = r14.a0()
            if (r7 == 0) goto L1a4
            k8.i2 r0 = new k8.i2
            r6 = 0
            r3 = r37
            r5 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L1a4:
            return
    }
}
