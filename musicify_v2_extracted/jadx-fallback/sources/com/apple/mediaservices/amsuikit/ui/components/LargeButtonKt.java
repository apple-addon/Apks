package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001aY\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u0012\u001a3\u0010\u0016\u001a\u00020\f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001b\u0010\u0019¨\u0006\u001d²\u0006\u000e\u0010\u001c\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"", "text", "LO0/i;", "modifier", "subline", "", "enabled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "buttonStyle", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading", "Lkotlin/Function0;", "", "onClick", "LargeButton", "(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V", "hasSubline", "content", "(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;Lz0/n;II)V", "header", "Lkotlin/Function1;", "block", "ForAllButtonStyles", "(Loi/p;Loi/q;Lz0/n;II)V", "LargeButtonPreview", "(Lz0/n;I)V", "LargeButtonDisabledPreview", "LargeButtonLoadingPreview", "withSubText", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LargeButtonKt {


    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> $buttonContent;
        final /* synthetic */ com.apple.mediaservices.amsuikit.ui.components.ButtonStyle $buttonStyle;
        final /* synthetic */ com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState $isLoading;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$2$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[] r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.NotLoading     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.Loading     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.LoadingInLine     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.AnonymousClass2.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        public AnonymousClass2(com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1, p308oi.q<? super O0.i, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r3) {
                r0 = this;
                r0.$isLoading = r1
                r0.$buttonContent = r2
                r0.$buttonStyle = r3
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(p506z0.InterfaceC6996r0 r0, p252m1.A r1) {
                kotlin.Unit r0 = invoke$lambda$4$lambda$3$lambda$2(r0, r1)
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(p506z0.InterfaceC6996r0 r0, p252m1.A r1) {
                kotlin.Unit r0 = invoke$lambda$7$lambda$6$lambda$5(r0, r1)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$4$lambda$3$lambda$2(p506z0.InterfaceC6996r0 r4, p252m1.A r5) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r5, r0)
                long r0 = r5.a()
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r2
                int r5 = (int) r0
                r4.f(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }

        private static final kotlin.Unit invoke$lambda$7$lambda$6$lambda$5(p506z0.InterfaceC6996r0 r4, p252m1.A r5) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r5, r0)
                long r0 = r5.a()
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r2
                int r5 = (int) r0
                r4.f(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r0.invoke(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(p506z0.InterfaceC6988n r18, int r19) {
                r17 = this;
                r0 = r17
                r8 = r18
                r1 = 3
                r2 = r19 & 3
                r3 = 2
                if (r2 != r3) goto L15
                boolean r2 = r8.j()
                if (r2 != 0) goto L11
                goto L15
            L11:
                r8.I()
                return
            L15:
                r2 = 1849434622(0x6e3c21fe, float:1.4556069E28)
                r8.P(r2)
                java.lang.Object r2 = r8.A()
                z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
                r4 = 0
                if (r2 != r11) goto L2c
                z0.A0 r2 = new z0.A0
                r2.<init>(r4)
                r8.t(r2)
            L2c:
                r12 = r2
                z0.r0 r12 = (p506z0.InterfaceC6996r0) r12
                r8.J()
                z0.E1 r2 = p312p1.C5675o0.f67966h
                java.lang.Object r2 = r8.y(r2)
                O1.c r2 = (O1.c) r2
                int r5 = r12.p()
                float r2 = r2.q1(r5)
                com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r5 = r0.$isLoading
                int[] r6 = com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.AnonymousClass2.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r6[r5]
                O0.i$a r13 = O0.i.a.f14365a
                r6 = 1
                if (r5 == r6) goto L1c0
                r6 = 0
                r15 = 5004770(0x4c5de2, float:7.013177E-39)
                if (r5 == r3) goto L11a
                if (r5 != r1) goto L10b
                r1 = 1397717973(0x534f7bd5, float:8.911358E11)
                r8.P(r1)
                O0.e$b r1 = O0.c.a.f14349k
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r3 = r0.$buttonStyle
                oi.q<O0.i, z0.n, java.lang.Integer, kotlin.Unit> r0 = r0.$buttonContent
                S.e$k r5 = S.C2057e.f18731a
                r7 = 48
                S.a1 r1 = S.Y0.a(r5, r1, r8, r7)
                long r9 = r8.m()
                int r5 = java.lang.Long.hashCode(r9)
                z0.J0 r7 = r8.q()
                O0.i r9 = O0.h.c(r13, r8)
                o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
                r10.getClass()
                o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r16 = r8.k()
                if (r16 == 0) goto L107
                r8.G()
                boolean r6 = r8.g()
                if (r6 == 0) goto L97
                r8.H(r10)
                goto L9a
            L97:
                r8.r()
            L9a:
                o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r1, r6, r8)
                o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r7, r1, r8)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
                o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r8, r1, r5)
                o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r8, r1)
                o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r9, r1, r8)
                r1 = r0
                O0.i r0 = S.C2062f1.n(r13, r2)
                long r2 = r3.getTextColor(r8, r4)
                r6 = 0
                r7 = 0
                r4 = r1
                r1 = r2
                r3 = 0
                r9 = r4
                r4 = 0
                r10 = r9
                r9 = 0
                r16 = r10
                r10 = 60
                r14 = r16
                r19 = 54
                p446w0.C6522w3.a(r0, r1, r3, r4, r6, r7, r8, r9, r10)
                r0 = 10
                float r0 = (float) r0
                O0.i r0 = S.C2062f1.s(r13, r0)
                E1.M.c(r0, r8)
                r8.P(r15)
                java.lang.Object r0 = r8.A()
                if (r0 != r11) goto Lf0
                com.apple.mediaservices.amsuikit.ui.components.A r0 = new com.apple.mediaservices.amsuikit.ui.components.A
                r0.<init>(r12)
                r8.t(r0)
            Lf0:
                oi.l r0 = (p308oi.l) r0
                r8.J()
                O0.i r0 = p252m1.C5460n0.a(r13, r0)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r19)
                r14.invoke(r0, r8, r1)
                r8.u()
                r8.J()
                return
            L107:
                Nj.K.g()
                throw r6
            L10b:
                r0 = 599253052(0x23b7e03c, float:1.9935867E-17)
                r8.P(r0)
                r8.J()
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
            L11a:
                r19 = 54
                r1 = 1397084798(0x5345d27e, float:8.4964E11)
                r8.P(r1)
                O0.e r1 = O0.c.a.f14343e
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r3 = r0.$buttonStyle
                oi.q<O0.i, z0.n, java.lang.Integer, kotlin.Unit> r14 = r0.$buttonContent
                m1.a0 r0 = S.C2076l.d(r1, r4)
                long r9 = r8.m()
                int r1 = java.lang.Long.hashCode(r9)
                z0.J0 r5 = r8.q()
                O0.i r7 = O0.h.c(r13, r8)
                o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
                r9.getClass()
                o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r10 = r8.k()
                if (r10 == 0) goto L1bc
                r8.G()
                boolean r6 = r8.g()
                if (r6 == 0) goto L156
                r8.H(r9)
                goto L159
            L156:
                r8.r()
            L159:
                o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r6, r8)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r5, r0, r8)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r8, r0, r1)
                o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r8, r0)
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r7, r0, r8)
                O0.i r0 = S.C2062f1.n(r13, r2)
                java.lang.String r1 = "loading-spinner"
                O0.i r0 = p312p1.C5651c1.a(r0, r1)
                long r1 = r3.getTextColor(r8, r4)
                r6 = 0
                r7 = 0
                r3 = 0
                r4 = 0
                r9 = 0
                r10 = 60
                p446w0.C6522w3.a(r0, r1, r3, r4, r6, r7, r8, r9, r10)
                r8.P(r15)
                java.lang.Object r0 = r8.A()
                if (r0 != r11) goto L1a0
                com.apple.mediaservices.amsuikit.ui.components.z r0 = new com.apple.mediaservices.amsuikit.ui.components.z
                r0.<init>(r12)
                r8.t(r0)
            L1a0:
                oi.l r0 = (p308oi.l) r0
                r8.J()
                O0.i r0 = p252m1.C5460n0.a(r13, r0)
                r1 = 0
                O0.i r0 = R6.b.d(r0, r1)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r19)
                r14.invoke(r0, r8, r1)
                r8.u()
                r8.J()
                return
            L1bc:
                Nj.K.g()
                throw r6
            L1c0:
                r19 = 54
                r1 = 599253897(0x23b7e389, float:1.9937265E-17)
                r8.P(r1)
                oi.q<O0.i, z0.n, java.lang.Integer, kotlin.Unit> r0 = r0.$buttonContent
                java.lang.Integer r1 = java.lang.Integer.valueOf(r19)
                r0.invoke(r13, r8, r1)
                r8.J()
                return
        }
    }


    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C43421 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> $withSubText$delegate;

        public C43421(p506z0.InterfaceC7000t0<java.lang.Boolean> r1) {
                r0 = this;
                r0.$withSubText$delegate = r1
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(p506z0.InterfaceC7000t0 r0, boolean r1) {
                kotlin.Unit r0 = invoke$lambda$2$lambda$1$lambda$0(r0, r1)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$2$lambda$1$lambda$0(p506z0.InterfaceC7000t0 r0, boolean r1) {
                com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.access$LargeButtonLoadingPreview$lambda$11(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r0.invoke(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(p506z0.InterfaceC6988n r26, int r27) {
                r25 = this;
                r5 = r26
                r0 = r27 & 3
                r1 = 2
                if (r0 != r1) goto L12
                boolean r0 = r5.j()
                if (r0 != 0) goto Le
                goto L12
            Le:
                r5.I()
                return
            L12:
                O0.e$b r0 = O0.c.a.f14349k
                r1 = r25
                z0.t0<java.lang.Boolean> r1 = r1.$withSubText$delegate
                O0.i$a r2 = O0.i.a.f14365a
                S.e$k r3 = S.C2057e.f18731a
                r4 = 48
                S.a1 r0 = S.Y0.a(r3, r0, r5, r4)
                long r3 = r5.m()
                int r3 = java.lang.Long.hashCode(r3)
                z0.J0 r4 = r5.q()
                O0.i r2 = O0.h.c(r2, r5)
                o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
                r6.getClass()
                o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r7 = r5.k()
                if (r7 == 0) goto Lc1
                r5.G()
                boolean r7 = r5.g()
                if (r7 == 0) goto L4c
                r5.H(r6)
                goto L4f
            L4c:
                r5.r()
            L4f:
                o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r6, r5)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r4, r0, r5)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r5, r0, r3)
                o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r5, r0)
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r2, r0, r5)
                boolean r0 = com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.access$LargeButtonLoadingPreview$lambda$10(r1)
                r2 = 5004770(0x4c5de2, float:7.013177E-39)
                r5.P(r2)
                java.lang.Object r2 = r5.A()
                z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r3) goto L86
                com.apple.mediaservices.amsuikit.ui.components.B r2 = new com.apple.mediaservices.amsuikit.ui.components.B
                r2.<init>(r1)
                r5.t(r2)
            L86:
                r1 = r2
                oi.l r1 = (p308oi.l) r1
                r5.J()
                r3 = 0
                r4 = 0
                r2 = 0
                r6 = 48
                r7 = 124(0x7c, float:1.74E-43)
                p446w0.C6503t5.a(r0, r1, r2, r3, r4, r5, r6, r7)
                r20 = 0
                r22 = 6
                java.lang.String r0 = "With subtext"
                r1 = 0
                r2 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r23 = 0
                r24 = 262142(0x3fffe, float:3.67339E-40)
                r21 = r26
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                r26.u()
                return
            Lc1:
                Nj.K.g()
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C43432 implements p308oi.q<com.apple.mediaservices.amsuikit.ui.components.ButtonStyle, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState $loading;
        final /* synthetic */ p506z0.InterfaceC6996r0 $loadingInt;
        final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> $withSubText$delegate;

        public C43432(com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1, p506z0.InterfaceC6996r0 r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r3) {
                r0 = this;
                r0.$loading = r1
                r0.$loadingInt = r2
                r0.$withSubText$delegate = r3
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(p506z0.InterfaceC6996r0 r0) {
                kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$1$lambda$0(p506z0.InterfaceC6996r0 r1) {
                int r0 = r1.p()
                int r0 = r0 + 1
                r1.f(r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r1 = (com.apple.mediaservices.amsuikit.ui.components.ButtonStyle) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r0.invoke(r1, r2, r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r12, p506z0.InterfaceC6988n r13, int r14) {
                r11 = this;
                java.lang.String r0 = "style"
                kotlin.jvm.internal.l.g(r12, r0)
                r0 = r14 & 6
                if (r0 != 0) goto L1c
                r0 = r14 & 8
                if (r0 != 0) goto L12
                boolean r0 = r13.O(r12)
                goto L16
            L12:
                boolean r0 = r13.C(r12)
            L16:
                if (r0 == 0) goto L1a
                r0 = 4
                goto L1b
            L1a:
                r0 = 2
            L1b:
                r14 = r14 | r0
            L1c:
                r0 = r14 & 19
                r1 = 18
                if (r0 != r1) goto L2d
                boolean r0 = r13.j()
                if (r0 != 0) goto L29
                goto L2d
            L29:
                r13.I()
                return
            L2d:
                z0.t0<java.lang.Boolean> r0 = r11.$withSubText$delegate
                boolean r0 = com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.access$LargeButtonLoadingPreview$lambda$10(r0)
                if (r0 == 0) goto L39
                java.lang.String r0 = "Caption1"
            L37:
                r3 = r0
                goto L3b
            L39:
                r0 = 0
                goto L37
            L3b:
                com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r6 = r11.$loading
                r0 = 5004770(0x4c5de2, float:7.013177E-39)
                r13.P(r0)
                z0.r0 r0 = r11.$loadingInt
                boolean r0 = r13.O(r0)
                z0.r0 r11 = r11.$loadingInt
                java.lang.Object r1 = r13.A()
                if (r0 != 0) goto L55
                z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
                if (r1 != r0) goto L5d
            L55:
                com.apple.mediaservices.amsuikit.ui.components.C r1 = new com.apple.mediaservices.amsuikit.ui.components.C
                r1.<init>(r11)
                r13.t(r1)
            L5d:
                r7 = r1
                oi.a r7 = (p308oi.a) r7
                r13.J()
                int r11 = r14 << 12
                r14 = 57344(0xe000, float:8.0356E-41)
                r11 = r11 & r14
                r9 = r11 | 6
                r2 = 0
                r4 = 0
                java.lang.String r1 = "Headline"
                r10 = 10
                r5 = r12
                r8 = r13
                com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                return
        }
    }

    private static final void ForAllButtonStyles(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r15, p308oi.q<? super com.apple.mediaservices.amsuikit.ui.components.ButtonStyle, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r16, p506z0.InterfaceC6988n r17, int r18, int r19) {
            r0 = r16
            r1 = r18
            r2 = r19
            r3 = -1092486122(0xffffffffbee1fc16, float:-0.4413764)
            r4 = r17
            z0.q r12 = r4.i(r3)
            r3 = r2 & 1
            if (r3 == 0) goto L16
            r4 = r1 | 6
            goto L26
        L16:
            r4 = r1 & 6
            if (r4 != 0) goto L25
            boolean r4 = r12.C(r15)
            if (r4 == 0) goto L22
            r4 = 4
            goto L23
        L22:
            r4 = 2
        L23:
            r4 = r4 | r1
            goto L26
        L25:
            r4 = r1
        L26:
            r5 = r2 & 2
            if (r5 == 0) goto L2d
            r4 = r4 | 48
            goto L3d
        L2d:
            r5 = r1 & 48
            if (r5 != 0) goto L3d
            boolean r5 = r12.C(r0)
            if (r5 == 0) goto L3a
            r5 = 32
            goto L3c
        L3a:
            r5 = 16
        L3c:
            r4 = r4 | r5
        L3d:
            r4 = r4 & 19
            r5 = 18
            if (r4 != r5) goto L4e
            boolean r4 = r12.j()
            if (r4 != 0) goto L4a
            goto L4e
        L4a:
            r12.I()
            goto L71
        L4e:
            if (r3 == 0) goto L56
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt r15 = com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt.INSTANCE
            oi.p r15 = r15.getLambda$1880649243$AMSUIKit_release()
        L56:
            com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$ForAllButtonStyles$1 r3 = new com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$ForAllButtonStyles$1
            r3.<init>(r15, r0)
            r4 = 1624666074(0x60d66fda, float:1.2361447E20)
            r5 = 1
            H0.h r11 = H0.i.c(r4, r5, r3, r12)
            r9 = 0
            r10 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r14 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L71:
            z0.S0 r3 = r12.a0()
            if (r3 == 0) goto L7e
            com.apple.mediaservices.amsuikit.ui.components.y r4 = new com.apple.mediaservices.amsuikit.ui.components.y
            r4.<init>(r15, r0, r1, r2)
            r3.f85921d = r4
        L7e:
            return
    }

    private static final kotlin.Unit ForAllButtonStyles$lambda$4(p308oi.p r0, p308oi.q r1, int r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            ForAllButtonStyles(r0, r1, r4, r2, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final void LargeButton(java.lang.String r18, O0.i r19, java.lang.String r20, boolean r21, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r22, com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r23, p308oi.a<kotlin.Unit> r24, p506z0.InterfaceC6988n r25, int r26, int r27) {
            r1 = r18
            r0 = r22
            r7 = r24
            r8 = r26
            java.lang.String r2 = "text"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "onClick"
            kotlin.jvm.internal.l.g(r7, r2)
            r2 = -1482865451(0xffffffffa79d44d5, float:-4.365088E-15)
            r3 = r25
            z0.q r15 = r3.i(r2)
            r2 = r27 & 1
            if (r2 == 0) goto L22
            r2 = r8 | 6
            goto L32
        L22:
            r2 = r8 & 6
            if (r2 != 0) goto L31
            boolean r2 = r15.O(r1)
            if (r2 == 0) goto L2e
            r2 = 4
            goto L2f
        L2e:
            r2 = 2
        L2f:
            r2 = r2 | r8
            goto L32
        L31:
            r2 = r8
        L32:
            r3 = r27 & 2
            if (r3 == 0) goto L3b
            r2 = r2 | 48
        L38:
            r4 = r19
            goto L4d
        L3b:
            r4 = r8 & 48
            if (r4 != 0) goto L38
            r4 = r19
            boolean r5 = r15.O(r4)
            if (r5 == 0) goto L4a
            r5 = 32
            goto L4c
        L4a:
            r5 = 16
        L4c:
            r2 = r2 | r5
        L4d:
            r5 = r27 & 4
            if (r5 == 0) goto L56
            r2 = r2 | 384(0x180, float:5.38E-43)
        L53:
            r6 = r20
            goto L68
        L56:
            r6 = r8 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L53
            r6 = r20
            boolean r9 = r15.O(r6)
            if (r9 == 0) goto L65
            r9 = 256(0x100, float:3.59E-43)
            goto L67
        L65:
            r9 = 128(0x80, float:1.8E-43)
        L67:
            r2 = r2 | r9
        L68:
            r9 = r27 & 8
            if (r9 == 0) goto L71
            r2 = r2 | 3072(0xc00, float:4.305E-42)
        L6e:
            r10 = r21
            goto L83
        L71:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L6e
            r10 = r21
            boolean r11 = r15.c(r10)
            if (r11 == 0) goto L80
            r11 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r11 = 1024(0x400, float:1.435E-42)
        L82:
            r2 = r2 | r11
        L83:
            r11 = r27 & 16
            if (r11 == 0) goto L8a
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            goto La5
        L8a:
            r12 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto La5
            r12 = 32768(0x8000, float:4.5918E-41)
            r12 = r12 & r8
            if (r12 != 0) goto L99
            boolean r12 = r15.O(r0)
            goto L9d
        L99:
            boolean r12 = r15.C(r0)
        L9d:
            if (r12 == 0) goto La2
            r12 = 16384(0x4000, float:2.2959E-41)
            goto La4
        La2:
            r12 = 8192(0x2000, float:1.148E-41)
        La4:
            r2 = r2 | r12
        La5:
            r12 = r27 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto Laf
            r2 = r2 | r14
        Lac:
            r25 = r14
            goto Lcd
        Laf:
            r16 = r8 & r14
            if (r16 != 0) goto Lac
            if (r23 != 0) goto Lbc
            r16 = -1
        Lb7:
            r25 = r14
            r14 = r16
            goto Lc1
        Lbc:
            int r16 = r23.ordinal()
            goto Lb7
        Lc1:
            boolean r14 = r15.e(r14)
            if (r14 == 0) goto Lca
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lcc
        Lca:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lcc:
            r2 = r2 | r14
        Lcd:
            r14 = r27 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Ld6
            r2 = r2 | r17
            goto Le6
        Ld6:
            r14 = r8 & r17
            if (r14 != 0) goto Le6
            boolean r14 = r15.C(r7)
            if (r14 == 0) goto Le3
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Le5
        Le3:
            r14 = 524288(0x80000, float:7.34684E-40)
        Le5:
            r2 = r2 | r14
        Le6:
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r2
            r13 = 599186(0x92492, float:8.39638E-40)
            if (r14 != r13) goto L101
            boolean r13 = r15.j()
            if (r13 != 0) goto Lf6
            goto L101
        Lf6:
            r15.I()
            r5 = r0
            r2 = r4
            r3 = r6
            r4 = r10
            r6 = r23
            goto L187
        L101:
            if (r3 == 0) goto L106
            O0.i$a r3 = O0.i.a.f14365a
            goto L107
        L106:
            r3 = r4
        L107:
            if (r5 == 0) goto L10b
            r4 = 0
            r6 = r4
        L10b:
            r4 = 1
            if (r9 == 0) goto L10f
            r10 = r4
        L10f:
            if (r11 == 0) goto L113
            com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledFilled r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledFilled.INSTANCE
        L113:
            if (r12 == 0) goto L118
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r5 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.NotLoading
            goto L11a
        L118:
            r5 = r23
        L11a:
            com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1 r9 = new com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
            r9.<init>(r0, r1, r6)
            r11 = 2045744365(0x79ef94ed, float:1.5549744E35)
            H0.h r9 = H0.i.c(r11, r4, r9, r15)
            r11 = 0
            if (r6 != 0) goto L12b
            r12 = r4
            goto L12c
        L12b:
            r12 = r11
        L12c:
            r13 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r15.P(r13)
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r2
            r14 = 131072(0x20000, float:1.83671E-40)
            if (r13 != r14) goto L13b
            r13 = r4
            goto L13c
        L13b:
            r13 = r11
        L13c:
            r14 = 3670016(0x380000, float:5.142788E-39)
            r14 = r14 & r2
            r4 = 1048576(0x100000, float:1.469368E-39)
            if (r14 != r4) goto L145
            r4 = 1
            goto L146
        L145:
            r4 = r11
        L146:
            r4 = r4 | r13
            java.lang.Object r13 = r15.A()
            if (r4 != 0) goto L151
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r4) goto L15a
        L151:
            Sb.K r13 = new Sb.K
            r4 = 3
            r13.<init>(r5, r4, r7)
            r15.t(r13)
        L15a:
            oi.a r13 = (p308oi.a) r13
            r15.Y(r11)
            com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$2 r4 = new com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$2
            r4.<init>(r5, r9, r0)
            r9 = -1746860526(0xffffffff97e10612, float:-1.4541817E-24)
            r11 = 1
            H0.h r14 = H0.i.c(r9, r11, r4, r15)
            r4 = r2 & 112(0x70, float:1.57E-43)
            r4 = r4 | r25
            int r2 = r2 >> 3
            r9 = r2 & 896(0x380, float:1.256E-42)
            r4 = r4 | r9
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r16 = r4 | r2
            r17 = 0
            r11 = r10
            r9 = r12
            r12 = r0
            r10 = r3
            LargeButton(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3 = r6
            r2 = r10
            r4 = r11
            r6 = r5
            r5 = r12
        L187:
            z0.S0 r10 = r15.a0()
            if (r10 == 0) goto L196
            com.apple.mediaservices.amsuikit.ui.components.v r0 = new com.apple.mediaservices.amsuikit.ui.components.v
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L196:
            return
    }

    private static final void LargeButton(boolean r21, O0.i r22, boolean r23, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r24, p308oi.a<kotlin.Unit> r25, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r26, p506z0.InterfaceC6988n r27, int r28, int r29) {
            r1 = r21
            r2 = r22
            r0 = r24
            r6 = r26
            r7 = r28
            r3 = 1665970487(0x634cb137, float:3.7759055E21)
            r4 = r27
            z0.q r3 = r4.i(r3)
            r4 = r29 & 1
            if (r4 == 0) goto L1a
            r4 = r7 | 6
            goto L2a
        L1a:
            r4 = r7 & 6
            if (r4 != 0) goto L29
            boolean r4 = r3.c(r1)
            if (r4 == 0) goto L26
            r4 = 4
            goto L27
        L26:
            r4 = 2
        L27:
            r4 = r4 | r7
            goto L2a
        L29:
            r4 = r7
        L2a:
            r5 = r29 & 2
            r8 = 16
            if (r5 == 0) goto L33
            r4 = r4 | 48
            goto L42
        L33:
            r5 = r7 & 48
            if (r5 != 0) goto L42
            boolean r5 = r3.O(r2)
            if (r5 == 0) goto L40
            r5 = 32
            goto L41
        L40:
            r5 = r8
        L41:
            r4 = r4 | r5
        L42:
            r5 = r29 & 4
            if (r5 == 0) goto L4b
            r4 = r4 | 384(0x180, float:5.38E-43)
        L48:
            r9 = r23
            goto L5d
        L4b:
            r9 = r7 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L48
            r9 = r23
            boolean r10 = r3.c(r9)
            if (r10 == 0) goto L5a
            r10 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r10 = 128(0x80, float:1.8E-43)
        L5c:
            r4 = r4 | r10
        L5d:
            r10 = r29 & 8
            if (r10 == 0) goto L64
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L64:
            r11 = r7 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L7d
            r11 = r7 & 4096(0x1000, float:5.74E-42)
            if (r11 != 0) goto L71
            boolean r11 = r3.O(r0)
            goto L75
        L71:
            boolean r11 = r3.C(r0)
        L75:
            if (r11 == 0) goto L7a
            r11 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r11 = 1024(0x400, float:1.435E-42)
        L7c:
            r4 = r4 | r11
        L7d:
            r11 = r29 & 16
            if (r11 == 0) goto L86
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
        L83:
            r11 = r25
            goto L98
        L86:
            r11 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L83
            r11 = r25
            boolean r12 = r3.C(r11)
            if (r12 == 0) goto L95
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L95:
            r12 = 8192(0x2000, float:1.148E-41)
        L97:
            r4 = r4 | r12
        L98:
            r12 = r29 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La0
            r4 = r4 | r13
            goto Lb0
        La0:
            r12 = r7 & r13
            if (r12 != 0) goto Lb0
            boolean r12 = r3.C(r6)
            if (r12 == 0) goto Lad
            r12 = 131072(0x20000, float:1.83671E-40)
            goto Laf
        Lad:
            r12 = 65536(0x10000, float:9.1835E-41)
        Laf:
            r4 = r4 | r12
        Lb0:
            r12 = 74899(0x12493, float:1.04956E-40)
            r12 = r12 & r4
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r12 != r13) goto Lc9
            boolean r12 = r3.j()
            if (r12 != 0) goto Lc0
            goto Lc9
        Lc0:
            r3.I()
            r18 = r3
            r3 = r9
        Lc6:
            r4 = r0
            goto L133
        Lc9:
            r12 = 1
            if (r5 == 0) goto Lcd
            r9 = r12
        Lcd:
            if (r10 == 0) goto Ld1
            com.apple.mediaservices.amsuikit.ui.components.ButtonStyle$BezeledFilled r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonStyle.BezeledFilled.INSTANCE
        Ld1:
            int r5 = r4 >> 9
            r10 = 14
            r5 = r5 & r10
            w0.B r5 = r0.getButtonColors(r3, r5)
            float r13 = (float) r10
            a0.g r11 = p003a0.h.a(r13)
            if (r1 == 0) goto Le9
            float r8 = (float) r8
            S.T0 r14 = new S.T0
            r14.<init>(r8, r13, r8, r13)
        Le7:
            r15 = r14
            goto Lf2
        Le9:
            r13 = 6
            float r13 = (float) r13
            float r8 = (float) r8
            S.T0 r14 = new S.T0
            r14.<init>(r8, r13, r8, r13)
            goto Le7
        Lf2:
            O0.i$a r8 = O0.i.a.f14365a
            r13 = 360(0x168, float:5.04E-43)
            float r13 = (float) r13
            r14 = 0
            O0.i r8 = S.C2062f1.t(r8, r14, r13, r12)
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.e(r8, r13)
            float r13 = (float) r12
            O0.i r8 = S.C2062f1.a(r8, r13, r13)
            O0.i r8 = r8.d1(r2)
            com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$4 r13 = new com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$4
            r13.<init>(r6)
            r14 = 1187979079(0x46cf1f47, float:26511.639)
            H0.h r17 = H0.i.c(r14, r12, r13, r3)
            int r12 = r4 >> 12
            r10 = r10 & r12
            r12 = 807075840(0x301b0000, float:5.638867E-10)
            r10 = r10 | r12
            r4 = r4 & 896(0x380, float:1.256E-42)
            r19 = r10 | r4
            r14 = 0
            r16 = 0
            r13 = 0
            r20 = 256(0x100, float:3.59E-43)
            r18 = r3
            r12 = r5
            r10 = r9
            r9 = r8
            r8 = r25
            p446w0.L.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r3 = r10
            goto Lc6
        L133:
            z0.S0 r9 = r18.a0()
            if (r9 == 0) goto L144
            com.apple.mediaservices.amsuikit.ui.components.x r0 = new com.apple.mediaservices.amsuikit.ui.components.x
            r5 = r25
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L144:
            return
    }

    private static final kotlin.Unit LargeButton$lambda$1$lambda$0(com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1, p308oi.a r2) {
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.NotLoading
            if (r1 != r0) goto L7
            r2.invoke()
        L7:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit LargeButton$lambda$2(java.lang.String r11, O0.i r12, java.lang.String r13, boolean r14, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r15, com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r16, p308oi.a r17, int r18, int r19, p506z0.InterfaceC6988n r20, int r21) {
            r0 = r18 | 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r0)
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r10 = r19
            r8 = r20
            LargeButton(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    private static final kotlin.Unit LargeButton$lambda$3(boolean r10, O0.i r11, boolean r12, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r13, p308oi.a r14, p308oi.p r15, int r16, int r17, p506z0.InterfaceC6988n r18, int r19) {
            r0 = r16 | 1
            int r8 = com.apple.android.music.library3.librarypin.o.m(r0)
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r9 = r17
            r7 = r18
            LargeButton(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }

    private static final void LargeButtonDisabledPreview(p506z0.InterfaceC6988n r4, int r5) {
            r0 = -142169356(0xfffffffff786aaf4, float:-5.4627744E33)
            z0.q r4 = r4.i(r0)
            if (r5 != 0) goto L14
            boolean r0 = r4.j()
            if (r0 != 0) goto L10
            goto L14
        L10:
            r4.I()
            goto L21
        L14:
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt r0 = com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt.INSTANCE
            oi.q r0 = r0.getLambda$1060591589$AMSUIKit_release()
            r1 = 1
            r2 = 0
            r3 = 48
            ForAllButtonStyles(r2, r0, r4, r3, r1)
        L21:
            z0.S0 r4 = r4.a0()
            if (r4 == 0) goto L2f
            com.apple.applemediaservices.onboardingkit.e r0 = new com.apple.applemediaservices.onboardingkit.e
            r1 = 1
            r0.<init>(r5, r1)
            r4.f85921d = r0
        L2f:
            return
    }

    private static final kotlin.Unit LargeButtonDisabledPreview$lambda$6(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            LargeButtonDisabledPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void LargeButtonLoadingPreview(p506z0.InterfaceC6988n r7, int r8) {
            r0 = 1843488982(0x6de168d6, float:8.720108E27)
            z0.q r7 = r7.i(r0)
            if (r8 != 0) goto L14
            boolean r0 = r7.j()
            if (r0 != 0) goto L10
            goto L14
        L10:
            r7.I()
            goto L87
        L14:
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r7.P(r2)
            java.lang.Object r3 = r7.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto L2e
            J0.b r3 = new J0.b
            r5 = 3
            r3.<init>(r5)
            r7.t(r3)
        L2e:
            oi.a r3 = (p308oi.a) r3
            r7.Y(r0)
            r5 = 48
            java.lang.Object r1 = L0.d.d(r1, r3, r7, r5)
            z0.r0 r1 = (p506z0.InterfaceC6996r0) r1
            hi.a r3 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.getEntries()
            int r5 = r1.p()
            hi.a r6 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.getEntries()
            int r6 = r6.size()
            int r5 = r5 % r6
            java.lang.Object r3 = r3.get(r5)
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r3 = (com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState) r3
            r7.P(r2)
            java.lang.Object r2 = r7.A()
            if (r2 != r4) goto L64
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            z0.C0 r2 = C4.f.h(r2)
            r7.t(r2)
        L64:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r7.Y(r0)
            com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$1 r4 = new com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$1
            r4.<init>(r2)
            r5 = -49957955(0xfffffffffd05b3bd, float:-1.1107536E37)
            r6 = 1
            H0.h r4 = H0.i.c(r5, r6, r4, r7)
            com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$2 r5 = new com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$2
            r5.<init>(r3, r1, r2)
            r1 = 635361733(0x25ded9c5, float:3.8658428E-16)
            H0.h r1 = H0.i.c(r1, r6, r5, r7)
            r2 = 54
            ForAllButtonStyles(r4, r1, r7, r2, r0)
        L87:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L95
            com.apple.android.music.player.H r0 = new com.apple.android.music.player.H
            r1 = 1
            r0.<init>(r8, r1)
            r7.f85921d = r0
        L95:
            return
    }

    private static final boolean LargeButtonLoadingPreview$lambda$10(p506z0.InterfaceC7000t0<java.lang.Boolean> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void LargeButtonLoadingPreview$lambda$11(p506z0.InterfaceC7000t0<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final kotlin.Unit LargeButtonLoadingPreview$lambda$12(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            LargeButtonLoadingPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final p506z0.InterfaceC6996r0 LargeButtonLoadingPreview$lambda$8$lambda$7() {
            hi.a r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.getEntries()
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.LoadingInLine
            int r0 = r0.indexOf(r1)
            z0.A0 r1 = new z0.A0
            r1.<init>(r0)
            return r1
    }

    private static final void LargeButtonPreview(p506z0.InterfaceC6988n r4, int r5) {
            r0 = 2082611544(0x7c222158, float:3.3673135E36)
            z0.q r4 = r4.i(r0)
            if (r5 != 0) goto L14
            boolean r0 = r4.j()
            if (r0 != 0) goto L10
            goto L14
        L10:
            r4.I()
            goto L21
        L14:
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt r0 = com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt.INSTANCE
            oi.q r0 = r0.getLambda$2028162889$AMSUIKit_release()
            r1 = 1
            r2 = 0
            r3 = 48
            ForAllButtonStyles(r2, r0, r4, r3, r1)
        L21:
            z0.S0 r4 = r4.a0()
            if (r4 == 0) goto L2e
            com.apple.mediaservices.amsuikit.ui.components.w r0 = new com.apple.mediaservices.amsuikit.ui.components.w
            r0.<init>(r5)
            r4.f85921d = r0
        L2e:
            return
    }

    private static final kotlin.Unit LargeButtonPreview$lambda$5(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            LargeButtonPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = LargeButtonDisabledPreview$lambda$6(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ boolean access$LargeButtonLoadingPreview$lambda$10(p506z0.InterfaceC7000t0 r0) {
            boolean r0 = LargeButtonLoadingPreview$lambda$10(r0)
            return r0
    }

    public static final /* synthetic */ void access$LargeButtonLoadingPreview$lambda$11(p506z0.InterfaceC7000t0 r0, boolean r1) {
            LargeButtonLoadingPreview$lambda$11(r0, r1)
            return
    }

    public static /* synthetic */ p506z0.InterfaceC6996r0 b() {
            z0.r0 r0 = LargeButtonLoadingPreview$lambda$8$lambda$7()
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = LargeButtonPreview$lambda$5(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(p308oi.p r0, p308oi.q r1, int r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            kotlin.Unit r0 = ForAllButtonStyles$lambda$4(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = LargeButtonLoadingPreview$lambda$12(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0, p308oi.a r1) {
            kotlin.Unit r0 = LargeButton$lambda$1$lambda$0(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit g(boolean r0, O0.i r1, boolean r2, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r3, p308oi.a r4, p308oi.p r5, int r6, int r7, p506z0.InterfaceC6988n r8, int r9) {
            kotlin.Unit r0 = LargeButton$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(java.lang.String r0, O0.i r1, java.lang.String r2, boolean r3, com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r4, com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r5, p308oi.a r6, int r7, int r8, p506z0.InterfaceC6988n r9, int r10) {
            kotlin.Unit r0 = LargeButton$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }
}
