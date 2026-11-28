package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z extends p312p1.AbstractC5643a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.common.EmojiModel f42545k;
    public final p308oi.l<android.view.View, kotlin.Unit> l;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.views.EmojisView$Content$2$1", f = "EmojisView.kt", l = {131}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.Z f42547b;

        public a(com.apple.android.music.common.views.Z r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.views.Z.a> r2) {
                r0 = this;
                r0.f42547b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.views.Z$a r1 = new com.apple.android.music.common.views.Z$a
                com.apple.android.music.common.views.Z r0 = r0.f42547b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.views.Z$a r0 = (com.apple.android.music.common.views.Z.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42546a
                r2 = 1
                com.apple.android.music.common.views.Z r3 = r6.f42547b
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r7)
                goto L40
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                com.apple.android.music.common.EmojiModel r7 = r3.getViewModel()
                z0.t0 r7 = r7.getAction()
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                r7.setValue(r1)
                int r7 = Hj.a.f6551d
                com.apple.android.music.common.EmojiModel r7 = r3.getViewModel()
                int r7 = r7.getMCompleteDuration()
                Hj.c r1 = Hj.c.MILLISECONDS
                long r4 = Gj.C1149a.u(r7, r1)
                r6.f42546a = r2
                java.lang.Object r6 = Nj.S.c(r4, r6)
                if (r6 != r0) goto L40
                return r0
            L40:
                oi.l r6 = r3.getOnAnimationFinished()
                r6.invoke(r3)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public Z(android.content.Context r3, com.apple.android.music.common.EmojiModel r4, p308oi.l r5) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            r2.f42545k = r4
            r2.l = r5
            return
    }

    @Override // p312p1.AbstractC5643a
    public final void a(p506z0.InterfaceC6988n r33, int r34) {
            r32 = this;
            r0 = r32
            r4 = r33
            r1 = -88975675(0xfffffffffab256c5, float:-4.6299437E35)
            r4.P(r1)
            p1.i1$c r1 = p1.i1.c.f67935a
            r0.setViewCompositionStrategy(r1)
            O0.i$a r7 = O0.i.a.f14365a
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r7, r8)
            O0.e r2 = O0.c.a.f14339a
            r9 = 0
            m1.a0 r2 = S.C2076l.d(r2, r9)
            long r5 = r4.m()
            int r3 = java.lang.Long.hashCode(r5)
            z0.J0 r5 = r4.q()
            O0.i r1 = O0.h.c(r1, r4)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r4.k()
            r11 = 0
            if (r10 == 0) goto L32e
            r4.G()
            boolean r10 = r4.g()
            if (r10 == 0) goto L49
            r4.H(r6)
            goto L4c
        L49:
            r4.r()
        L4c:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r6, r4)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r4)
            r1 = -1538624876(0xffffffffa44a7294, float:-4.389882E-17)
            r4.P(r1)
            com.apple.android.music.common.EmojiModel r10 = r0.f42545k
            int r12 = r10.getNumberOfEmojis()
            r13 = r9
        L76:
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 >= r12) goto L2fd
            java.util.Map r1 = r10.getEmojiMap()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto La3
            java.util.List r1 = r10.getEmojiList()
            java.util.Collection r1 = (java.util.Collection) r1
            si.c$a r2 = p387si.c.f75702a
            java.lang.Object r1 = p042bi.v.w0(r1, r2)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            java.util.Map r3 = r10.getEmojiMap()
            r3.put(r2, r1)
        La1:
            r15 = r1
            goto Lb2
        La3:
            java.util.Map r1 = r10.getEmojiMap()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            goto La1
        Lb2:
            java.util.List r1 = r10.getMRandomXList()
            java.lang.Object r1 = r1.get(r13)
            ui.f r1 = (p425ui.f) r1
            si.c$a r2 = p387si.c.f75702a
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "random"
            kotlin.jvm.internal.l.g(r2, r3)
            int r1 = com.apple.android.music.library3.librarypin.o.l(r2, r1)     // Catch: java.lang.IllegalArgumentException -> L2f2
            int r2 = r10.getMBoxSize()
            float r2 = (float) r2
            O0.i r2 = S.C2062f1.s(r7, r2)
            int r3 = r10.getMBoxSize()
            float r3 = (float) r3
            O0.i r2 = S.C2062f1.f(r2, r3)
            z0.t0 r3 = r10.getAction()
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            float r1 = (float) r1
            int r3 = r10.getMDurationMillis()
            java.util.List r5 = r10.getMDelayMillis()
            java.lang.Object r5 = r5.get(r13)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r6 = 4
            I.R0 r3 = I.C1251m.f(r3, r5, r11, r6)
            r6 = 12
            r5 = r2
            r2 = r3
            r3 = 0
            r16 = r5
            r5 = 0
            r8 = r16
            z0.D1 r1 = I.C1239g.a(r1, r2, r3, r4, r5, r6)
            java.lang.Object r1 = r1.getValue()
            O1.f r1 = (O1.f) r1
            float r1 = r1.f14397a
            z0.t0 r2 = r10.getAction()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L135
            int r2 = r10.getPosYDp()
            int r3 = r10.getAnimationVerticalDistance()
            int r2 = r2 - r3
        L133:
            float r2 = (float) r2
            goto L13a
        L135:
            int r2 = r10.getPosYDp()
            goto L133
        L13a:
            int r3 = r10.getMDurationMillis()
            java.util.List r4 = r10.getMDelayMillis()
            java.lang.Object r4 = r4.get(r13)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            I.w r5 = I.D.f6596c
            r6 = r1
            r1 = r2
            I.R0 r2 = new I.R0
            r2.<init>(r3, r4, r5)
            r3 = r6
            r6 = 12
            r4 = r3
            r3 = 0
            r5 = 0
            r11 = r4
            r4 = r33
            z0.D1 r1 = I.C1239g.a(r1, r2, r3, r4, r5, r6)
            java.lang.Object r1 = r1.getValue()
            O1.f r1 = (O1.f) r1
            float r1 = r1.f14397a
            O0.i r1 = S.D0.b(r8, r11, r1)
            O0.e r2 = O0.c.a.f14346h
            m1.a0 r2 = S.C2076l.d(r2, r9)
            long r5 = r4.m()
            int r3 = java.lang.Long.hashCode(r5)
            z0.J0 r5 = r4.q()
            O0.i r1 = O0.h.c(r1, r4)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r4.k()
            if (r8 == 0) goto L2ed
            r4.G()
            boolean r8 = r4.g()
            if (r8 == 0) goto L19e
            r4.H(r6)
            goto L1a1
        L19e:
            r4.r()
        L1a1:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r6, r4)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r4)
            int r1 = r10.getMSize()
            float r1 = (float) r1
            O0.i r1 = S.C2062f1.s(r7, r1)
            int r2 = r10.getMTextHeight()
            float r2 = (float) r2
            O0.i r8 = S.C2062f1.f(r1, r2)
            z0.t0 r1 = r10.getAction()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r11 = 0
            if (r1 == 0) goto L1e3
            r1 = r11
            goto L1e5
        L1e3:
            r1 = 1065353216(0x3f800000, float:1.0)
        L1e5:
            r2 = -9736565(0xffffffffff6b6e8b, float:-3.1294255E38)
            r4.P(r2)
            boolean r2 = r4.C(r0)
            boolean r3 = r4.e(r13)
            r2 = r2 | r3
            java.lang.Object r3 = r4.A()
            if (r2 != 0) goto L1fc
            if (r3 != r14) goto L205
        L1fc:
            Ta.W r3 = new Ta.W
            r2 = 1
            r3.<init>(r13, r2, r0)
            r4.t(r3)
        L205:
            oi.l r3 = (p308oi.l) r3
            r4.J()
            I.X r2 = I.C1251m.b(r3)
            r6 = 28
            r3 = 0
            r5 = 0
            z0.D1 r1 = I.C1239g.b(r1, r2, r3, r4, r5, r6)
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            O0.i r8 = R6.b.d(r8, r1)
            z0.t0 r1 = r10.getAction()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L237
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L238
        L237:
            r1 = r11
        L238:
            r2 = -9712921(0xffffffffff6bcae7, float:-3.134221E38)
            r4.P(r2)
            boolean r2 = r4.C(r0)
            boolean r3 = r4.e(r13)
            r2 = r2 | r3
            java.lang.Object r3 = r4.A()
            if (r2 != 0) goto L24f
            if (r3 != r14) goto L258
        L24f:
            U5.P r3 = new U5.P
            r2 = 2
            r3.<init>(r13, r2, r0)
            r4.t(r3)
        L258:
            oi.l r3 = (p308oi.l) r3
            r4.J()
            I.X r2 = I.C1251m.b(r3)
            r6 = 28
            r3 = 0
            r5 = 0
            z0.D1 r1 = I.C1239g.b(r1, r2, r3, r4, r5, r6)
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            O0.i r2 = F3.m.I(r8, r1, r1)
            kotlin.jvm.internal.l.d(r15)
            java.lang.String r1 = "\n"
            java.lang.String r1 = r1.concat(r15)
            int r3 = r10.getTextSize()
            long r5 = O1.q.k(r3)
            r3 = r13
            K1.h r13 = new K1.h
            r4 = 3
            r13.<init>(r4)
            r21 = 0
            r23 = 0
            r8 = r3
            r3 = 0
            r11 = r7
            r7 = 0
            r14 = r8
            r8 = 0
            r15 = r9
            r9 = 0
            r18 = r10
            r17 = r11
            r10 = 0
            r19 = r12
            r12 = 0
            r22 = r14
            r20 = r15
            r14 = 0
            r24 = 0
            r16 = 0
            r25 = r17
            r17 = 0
            r26 = r18
            r18 = 0
            r27 = r19
            r19 = 0
            r28 = r20
            r20 = 0
            r29 = r24
            r24 = 0
            r30 = r25
            r25 = 261100(0x3fbec, float:3.65879E-40)
            r31 = r22
            r0 = r29
            r22 = r33
            r29 = r27
            r27 = r26
            r26 = 1065353216(0x3f800000, float:1.0)
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r4 = r22
            r4.u()
            int r13 = r31 + 1
            r11 = r0
            r8 = r26
            r10 = r27
            r9 = r28
            r12 = r29
            r7 = r30
            r0 = r32
            goto L76
        L2ed:
            r0 = 0
            Nj.K.g()
            throw r0
        L2f2:
            r0 = move-exception
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = r0.getMessage()
            r1.<init>(r0)
            throw r1
        L2fd:
            r0 = r11
            r4.J()
            r4.u()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r2 = 1656898777(0x62c244d9, float:1.7918147E21)
            r4.P(r2)
            r2 = r32
            boolean r3 = r4.C(r2)
            java.lang.Object r5 = r4.A()
            if (r3 != 0) goto L31a
            if (r5 != r14) goto L322
        L31a:
            com.apple.android.music.common.views.Z$a r5 = new com.apple.android.music.common.views.Z$a
            r5.<init>(r2, r0)
            r4.t(r5)
        L322:
            oi.p r5 = (p308oi.p) r5
            r4.J()
            p506z0.V.g(r1, r5, r4)
            r4.J()
            return
        L32e:
            r0 = r11
            Nj.K.g()
            throw r0
    }

    public final p308oi.l<android.view.View, kotlin.Unit> getOnAnimationFinished() {
            r0 = this;
            oi.l<android.view.View, kotlin.Unit> r0 = r0.l
            return r0
    }

    public final com.apple.android.music.common.EmojiModel getViewModel() {
            r0 = this;
            com.apple.android.music.common.EmojiModel r0 = r0.f42545k
            return r0
    }
}
