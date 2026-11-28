package com.apple.android.music.radio3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioScreenKt$RadioScreen$1$1", f = "RadioScreen.kt", l = {83}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g<kotlin.Unit> f48319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ U.L f48320c;

        /* JADX INFO: renamed from: com.apple.android.music.radio3.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0561a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ U.L f48321a;

            public C0561a(U.L r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f48321a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    kotlin.Unit r1 = (kotlin.Unit) r1
                    r1 = 0
                    U.L r0 = r0.f48321a
                    java.lang.Object r0 = U.L.f(r0, r1, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto Le
                    return r0
                Le:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(Qj.InterfaceC1832g<kotlin.Unit> r1, U.L r2, kotlin.coroutines.Continuation<? super com.apple.android.music.radio3.f.a> r3) {
                r0 = this;
                r0.f48319b = r1
                r0.f48320c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.radio3.f$a r2 = new com.apple.android.music.radio3.f$a
                Qj.g<kotlin.Unit> r0 = r1.f48319b
                U.L r1 = r1.f48320c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.radio3.f$a r0 = (com.apple.android.music.radio3.f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48318a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.radio3.f$a$a r4 = new com.apple.android.music.radio3.f$a$a
                U.L r1 = r3.f48320c
                r4.<init>(r1)
                r3.f48318a = r2
                Qj.g<kotlin.Unit> r1 = r3.f48319b
                java.lang.Object r3 = r1.collect(r4, r3)
                if (r3 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f48322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f48323b;

        public b(p308oi.a r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f48322a = r2
                r0.f48323b = r1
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
                if (r8 != r9) goto L22
                boolean r8 = r4.j()
                if (r8 != 0) goto L1d
                goto L22
            L1d:
                r4.I()
                goto Le1
            L22:
                r8 = -688570372(0xffffffffd6f53ffc, float:-1.3482758E14)
                r4.P(r8)
                java.lang.Object r8 = r4.A()
                z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
                if (r8 != r9) goto L44
                ja.a1 r8 = p202ja.a1.f60659a
                r8.getClass()
                ja.E0 r8 = p202ja.a1.j()
                java.lang.Boolean r10 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r0 = p202ja.a1.f60678u
                Qj.g r8 = r8.c(r0, r10)
                r4.t(r8)
            L44:
                Qj.g r8 = (Qj.InterfaceC1832g) r8
                r4.J()
                java.lang.Boolean r10 = java.lang.Boolean.TRUE
                r0 = 48
                z0.t0 r8 = p333q3.b.b(r8, r10, r4, r0)
                r10 = -688563777(0xffffffffd6f559bf, float:-1.348829E14)
                r4.P(r10)
                java.lang.Object r10 = r4.A()
                java.lang.String r1 = ""
                if (r10 != r9) goto L71
                ja.a1 r9 = p202ja.a1.f60659a
                r9.getClass()
                ja.E0 r9 = p202ja.a1.j()
                O2.e$a<java.lang.String> r10 = p202ja.a1.f60675r
                Qj.g r10 = r9.c(r10, r1)
                r4.t(r10)
            L71:
                Qj.g r10 = (Qj.InterfaceC1832g) r10
                r4.J()
                z0.t0 r9 = p333q3.b.b(r10, r1, r4, r0)
                java.lang.Object r8 = r8.getValue()
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto La4
                r8 = 129604295(0x7b99ac7, float:2.7926676E-34)
                r4.P(r8)
                java.lang.Object r8 = r9.getValue()
                java.lang.String r8 = (java.lang.String) r8
                int r9 = r8.length()
                if (r9 != 0) goto L9f
                r8 = 2132018190(0x7f14040e, float:1.967468E38)
                java.lang.String r8 = O1.q.s(r4, r8)
            L9f:
                r4.J()
            La2:
                r1 = r8
                goto Laf
            La4:
                r8 = 129772749(0x7bc2ccd, float:2.8313428E-34)
                r9 = 2132018189(0x7f14040d, float:1.9674678E38)
                java.lang.String r8 = C3.C0993k.b(r4, r8, r9, r4)
                goto La2
            Laf:
                float r8 = Sb.C2192f4.f20155a
                boolean r9 = r7.f48322a
                if (r9 == 0) goto Lb8
                float r9 = p446w0.k6.f79333a
                goto Lba
            Lb8:
                r9 = 0
                float r9 = (float) r9
            Lba:
                float r9 = r9 + r8
                O0.i$a r10 = O0.i.a.f14365a
                z0.E1 r0 = Rb.n.f17008c
                java.lang.Object r2 = r4.y(r0)
                bc.l r2 = (p036bc.l) r2
                float r2 = r2.f35817b
                java.lang.Object r0 = r4.y(r0)
                bc.l r0 = (p036bc.l) r0
                float r0 = r0.f35817b
                O0.i r8 = S.O0.i(r10, r2, r9, r0, r8)
                r9 = 1065353216(0x3f800000, float:1.0)
                O0.i r0 = S.C2062f1.e(r8, r9)
                r5 = 0
                r6 = 4
                r2 = 0
                oi.a<kotlin.Unit> r3 = r7.f48323b
                Sb.C2185e4.a(r0, r1, r2, r3, r4, r5, r6)
            Le1:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O0.i f48324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p268mh.C5525w f48325b;

        public c(O0.i r1, p268mh.C5525w r2) {
                r0 = this;
                r0.<init>()
                r0.f48324a = r1
                r0.f48325b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                U.d r9 = (U.InterfaceC2404d) r9
                r5 = r10
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                java.lang.String r11 = "$this$item"
                kotlin.jvm.internal.l.g(r9, r11)
                r9 = r10 & 17
                r10 = 16
                if (r9 != r10) goto L21
                boolean r9 = r5.j()
                if (r9 != 0) goto L1d
                goto L21
            L1d:
                r5.I()
                goto L34
            L21:
                r9 = 2132019277(0x7f14084d, float:1.9676884E38)
                java.lang.String r1 = O1.q.s(r5, r9)
                mh.w r4 = r8.f48325b
                r6 = 3456(0xd80, float:4.843E-42)
                r7 = 0
                O0.i r0 = r8.f48324a
                r2 = 0
                r3 = 1
                Sb.T3.a(r0, r1, r2, r3, r4, r5, r6, r7)
            L34:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f48326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f48327b;

        public d(U.L r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f48326a = r2
                r0.f48327b = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L3f
            L18:
                boolean r4 = r2.f48326a
                r0 = 48
                if (r4 == 0) goto L2f
                r2 = 214612031(0xccab83f, float:3.1233917E-31)
                r3.P(r2)
                Ba.C r2 = Ba.C.f988a
                r4 = 0
                r1 = 1
                r2.i(r4, r3, r0, r1)
                r3.J()
                goto L3f
            L2f:
                r4 = 214692848(0xccbf3f0, float:3.1423917E-31)
                r3.P(r4)
                Ba.C r4 = Ba.C.f988a
                U.L r2 = r2.f48327b
                r4.j(r2, r3, r0)
                r3.J()
            L3f:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public static final void a(com.apple.android.music.radio3.g r21, p308oi.a<kotlin.Unit> r22, p308oi.p<? super com.apple.android.music.mediaapi.models.MediaEntity, ? super java.lang.Boolean, kotlin.Unit> r23, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r24, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r25, p308oi.a<kotlin.Unit> r26, Zb.g r27, p506z0.InterfaceC6988n r28, int r29) {
            r1 = r21
            r11 = r22
            r3 = r23
            r4 = r24
            r7 = r25
            r13 = r26
            r9 = r27
            java.lang.String r0 = "radioUiState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onUpSellButtonClick"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "onHeaderClicked"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onLockupClicked"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onLockupLongClicked"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onRetryButtonClicked"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "mixedContentLockupFactory"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -1331358838(0xffffffffb0a5138a, float:-1.2010883E-9)
            r2 = r28
            z0.q r14 = r2.i(r0)
            boolean r0 = r14.O(r1)
            if (r0 == 0) goto L42
            r0 = 4
            goto L43
        L42:
            r0 = 2
        L43:
            r0 = r29 | r0
            boolean r6 = r14.C(r11)
            if (r6 == 0) goto L4e
            r6 = 32
            goto L50
        L4e:
            r6 = 16
        L50:
            r0 = r0 | r6
            boolean r6 = r14.C(r3)
            if (r6 == 0) goto L5a
            r6 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r6 = 128(0x80, float:1.8E-43)
        L5c:
            r0 = r0 | r6
            boolean r6 = r14.C(r4)
            if (r6 == 0) goto L66
            r6 = 2048(0x800, float:2.87E-42)
            goto L68
        L66:
            r6 = 1024(0x400, float:1.435E-42)
        L68:
            r0 = r0 | r6
            boolean r6 = r14.C(r7)
            if (r6 == 0) goto L72
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r6 = 8192(0x2000, float:1.148E-41)
        L74:
            r0 = r0 | r6
            boolean r6 = r14.C(r13)
            if (r6 == 0) goto L7e
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L80
        L7e:
            r6 = 65536(0x10000, float:9.1835E-41)
        L80:
            r0 = r0 | r6
            boolean r6 = r14.O(r9)
            if (r6 == 0) goto L8a
            r6 = 1048576(0x100000, float:1.469368E-39)
            goto L8c
        L8a:
            r6 = 524288(0x80000, float:7.34684E-40)
        L8c:
            r0 = r0 | r6
            r6 = 599187(0x92493, float:8.3964E-40)
            r6 = r6 & r0
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r6 != r15) goto La3
            boolean r6 = r14.j()
            if (r6 != 0) goto L9d
            goto La3
        L9d:
            r14.I()
        La0:
            r10 = r14
            goto L2d5
        La3:
            boolean r6 = r1 instanceof com.apple.android.music.radio3.g.b
            r15 = 1
            r12 = 0
            r10 = 0
            if (r6 == 0) goto Lb7
            r0 = -1919614792(0xffffffff8d9500b8, float:-9.183007E-31)
            r14.P(r0)
            Sb.E1.a(r10, r14, r12, r15)
            r14.Y(r12)
            goto La0
        Lb7:
            boolean r6 = r1 instanceof com.apple.android.music.radio3.g.a
            if (r6 == 0) goto Ld1
            r2 = -1919529790(0xffffffff8d964cc2, float:-9.2629425E-31)
            r14.P(r2)
            r2 = r1
            com.apple.android.music.radio3.g$a r2 = (com.apple.android.music.radio3.g.a) r2
            int r0 = r0 >> 12
            r0 = r0 & 112(0x70, float:1.57E-43)
            java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f48328a
            Sb.C2189f1.d(r2, r13, r14, r0, r12)
            r14.Y(r12)
            goto La0
        Ld1:
            boolean r6 = r1 instanceof com.apple.android.music.radio3.g.c
            if (r6 == 0) goto L2f3
            r6 = -1919175057(0xffffffff8d9bb66f, float:-9.596532E-31)
            r14.P(r6)
            z0.E1 r6 = Rb.n.f17013h
            java.lang.Object r6 = r14.y(r6)
            Zb.g r6 = (Zb.g) r6
            r15 = 3
            U.L r15 = U.O.a(r12, r14, r15)
            z0.E1 r8 = Rb.n.f17017m
            java.lang.Object r8 = r14.y(r8)
            Qj.g r8 = (Qj.InterfaceC1832g) r8
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r5 = -200453993(0xfffffffff40d5097, float:-4.478445E31)
            r14.P(r5)
            boolean r5 = r14.C(r8)
            boolean r17 = r14.O(r15)
            r5 = r5 | r17
            java.lang.Object r12 = r14.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto L10c
            if (r12 != r10) goto L115
        L10c:
            com.apple.android.music.radio3.f$a r12 = new com.apple.android.music.radio3.f$a
            r5 = 0
            r12.<init>(r8, r15, r5)
            r14.t(r12)
        L115:
            oi.p r12 = (p308oi.p) r12
            r5 = 0
            r14.Y(r5)
            p506z0.V.g(r2, r12, r14)
            r2 = r1
            com.apple.android.music.radio3.g$c r2 = (com.apple.android.music.radio3.g.c) r2
            java.util.ArrayList r2 = r2.f48331b
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L12c:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L13e
            java.lang.Object r5 = r2.next()
            boolean r8 = r5 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r8 == 0) goto L12c
            r4.add(r5)
            goto L12c
        L13e:
            java.util.Iterator r2 = r4.iterator()
        L142:
            boolean r5 = r2.hasNext()
            r8 = 316(0x13c, float:4.43E-43)
            if (r5 == 0) goto L15e
            java.lang.Object r5 = r2.next()
            r12 = r5
            com.apple.android.music.mediaapi.models.EditorialElement r12 = (com.apple.android.music.mediaapi.models.EditorialElement) r12
            java.lang.String r12 = r12.getKind()
            if (r12 == 0) goto L142
            int r12 = java.lang.Integer.parseInt(r12)
            if (r12 != r8) goto L142
            goto L15f
        L15e:
            r5 = 0
        L15f:
            com.apple.android.music.mediaapi.models.EditorialElement r5 = (com.apple.android.music.mediaapi.models.EditorialElement) r5
            if (r5 == 0) goto L17b
            java.util.Map r2 = r5.getRelationships()
            if (r2 == 0) goto L17b
            java.lang.String r5 = "children"
            java.lang.Object r2 = r2.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L17b
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L17b
            int r2 = r2.length
            goto L17c
        L17b:
            r2 = 2
        L17c:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r8 = 0
            W8.c r2 = b(r5, r8, r2)
            z0.E1 r5 = Rb.n.f17008c
            java.lang.Object r8 = r14.y(r5)
            bc.l r8 = (p036bc.l) r8
            oi.q<W8.c, z0.n, java.lang.Integer, W8.b> r8 = r8.f35816a
            r17 = 0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r17)
            java.lang.Object r2 = r8.invoke(r2, r14, r12)
            W8.b r2 = (W8.b) r2
            float r2 = r2.f24803c
            int r8 = (int) r2
            O0.i$a r2 = O0.i.a.f14365a
            java.lang.Object r5 = r14.y(r5)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35817b
            r12 = 0
            r1 = 2
            O0.i r5 = S.O0.h(r2, r5, r12, r1)
            boolean r1 = Rb.I.a(r14)
            mh.w r12 = Gj.f.m(r14)
            O0.e r3 = O0.c.a.f14339a
            r7 = 0
            m1.a0 r3 = S.C2076l.d(r3, r7)
            r7 = r10
            long r9 = r14.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r14.T()
            r19 = r7
            O0.i r7 = O0.h.c(r2, r14)
            o1.g$a r20 = p291o1.InterfaceC5563g.f66765I
            r20.getClass()
            r20 = r9
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r11 = r14.f86139S
            if (r11 == 0) goto L1e2
            r14.H(r9)
            goto L1e5
        L1e2:
            r14.r()
        L1e5:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r9, r14)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r3, r14)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r3, r9)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r3, r14)
            r3 = 6
            r7 = 0
            O0.i r18 = Gj.f.k(r2, r12, r7, r3)
            Sb.v r2 = Sb.C2298v.f20504a
            r2.getClass()
            r2 = 390(0x186, float:5.47E-43)
            r3 = 0
            r9 = 2
            S.T0 r16 = Sb.C2298v.e(r3, r7, r14, r2, r9)
            r2 = -1327020613(0xffffffffb0e745bb, float:-1.6827281E-9)
            r14.P(r2)
            r2 = r0 & 14
            r7 = 4
            if (r2 == r7) goto L222
            r2 = r3
            goto L223
        L222:
            r2 = 1
        L223:
            boolean r7 = r14.c(r1)
            r2 = r2 | r7
            r7 = r0 & 112(0x70, float:1.57E-43)
            r9 = 32
            if (r7 != r9) goto L230
            r7 = 1
            goto L231
        L230:
            r7 = r3
        L231:
            r2 = r2 | r7
            boolean r7 = r14.O(r5)
            r2 = r2 | r7
            boolean r7 = r14.O(r12)
            r2 = r2 | r7
            boolean r7 = r14.C(r4)
            r2 = r2 | r7
            r7 = r0 & 896(0x380, float:1.256E-42)
            r9 = 256(0x100, float:3.59E-43)
            if (r7 != r9) goto L249
            r7 = 1
            goto L24a
        L249:
            r7 = r3
        L24a:
            r2 = r2 | r7
            r7 = r0 & 7168(0x1c00, float:1.0045E-41)
            r9 = 2048(0x800, float:2.87E-42)
            if (r7 != r9) goto L253
            r7 = 1
            goto L254
        L253:
            r7 = r3
        L254:
            r2 = r2 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r0
            r9 = 16384(0x4000, float:2.2959E-41)
            if (r7 != r9) goto L25f
            r7 = 1
            goto L260
        L25f:
            r7 = r3
        L260:
            r2 = r2 | r7
            boolean r7 = r14.e(r8)
            r2 = r2 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r0 = r0 & r7
            r7 = 1048576(0x100000, float:1.469368E-39)
            if (r0 == r7) goto L26f
            r0 = r3
            goto L270
        L26f:
            r0 = 1
        L270:
            r0 = r0 | r2
            boolean r2 = r14.C(r6)
            r0 = r0 | r2
            java.lang.Object r2 = r14.A()
            if (r0 != 0) goto L285
            r7 = r19
            if (r2 != r7) goto L281
            goto L285
        L281:
            r0 = r2
            r13 = r3
            r2 = r1
            goto L29d
        L285:
            oa.o r0 = new oa.o
            r11 = r22
            r7 = r25
            r9 = r27
            r2 = r1
            r13 = r3
            r3 = r5
            r10 = r6
            r1 = r21
            r5 = r23
            r6 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r14.t(r0)
        L29d:
            r9 = r0
            oi.l r9 = (p308oi.l) r9
            r14.Y(r13)
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r11 = 0
            r0 = r12
            r12 = 504(0x1f8, float:7.06E-43)
            r10 = r14
            r3 = r16
            r1 = r18
            r14 = r0
            r0 = r2
            r2 = r15
            U.C2403c.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            z0.E1 r1 = Rb.n.f17007b
            z0.P0 r1 = r1.b(r14)
            com.apple.android.music.radio3.f$d r3 = new com.apple.android.music.radio3.f$d
            r3.<init>(r2, r0)
            r0 = -742799088(0xffffffffd3b9c910, float:-1.5958844E12)
            r2 = 1
            H0.h r0 = H0.i.c(r0, r2, r3, r10)
            r3 = 56
            p506z0.F.a(r1, r0, r10, r3)
            r10.Y(r2)
            r10.Y(r13)
        L2d5:
            z0.S0 r9 = r10.a0()
            if (r9 == 0) goto L2f2
            oa.p r0 = new oa.p
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L2f2:
            return
        L2f3:
            r13 = r12
            r10 = r14
            r0 = -200466770(0xfffffffff40d1eae, float:-4.4722663E31)
            ai.n r0 = J3.A.a(r0, r10, r13)
            throw r0
    }

    public static final W8.c b(java.lang.Integer r2, java.lang.String r3, int r4) {
            if (r2 != 0) goto L3
            goto Le
        L3:
            int r0 = r2.intValue()
            r1 = 488(0x1e8, float:6.84E-43)
            if (r0 != r1) goto Le
            W8.c r2 = W8.c.f24804a
            return r2
        Le:
            if (r2 != 0) goto L11
            goto L2f
        L11:
            int r2 = r2.intValue()
            r0 = 316(0x13c, float:4.43E-43)
            if (r2 != r0) goto L2f
            r2 = 6
            if (r4 > r2) goto L1f
            W8.c r2 = W8.c.lsm6
            return r2
        L1f:
            r2 = 7
            if (r4 != r2) goto L25
            W8.c r2 = W8.c.lsm7
            return r2
        L25:
            r2 = 9
            if (r4 > r2) goto L2c
            W8.c r2 = W8.c.lsm9
            return r2
        L2c:
            W8.c r2 = W8.c.lsm12
            return r2
        L2f:
            java.lang.String r2 = "expanded"
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L3a
            W8.c r2 = W8.c.f24804a
            return r2
        L3a:
            W8.c r2 = W8.c.f24807b
            return r2
    }
}
