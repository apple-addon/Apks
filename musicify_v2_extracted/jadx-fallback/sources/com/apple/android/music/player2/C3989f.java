package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5", f = "FullScreenVideoActivity.kt", l = {399}, m = "invokeSuspend")
public final class C3989f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47399b;

    /* JADX INFO: renamed from: com.apple.android.music.player2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5$1", f = "FullScreenVideoActivity.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<com.apple.android.music.player2.C3980a, java.util.Locale, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends com.apple.android.music.player2.C3980a, ? extends java.util.Locale>>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ com.apple.android.music.player2.C3980a f47400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.util.Locale f47401b;

        @Override // p308oi.q
        public final java.lang.Object invoke(com.apple.android.music.player2.C3980a r2, java.util.Locale r3, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends com.apple.android.music.player2.C3980a, ? extends java.util.Locale>> r4) {
                r1 = this;
                com.apple.android.music.player2.a r2 = (com.apple.android.music.player2.C3980a) r2
                java.util.Locale r3 = (java.util.Locale) r3
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.player2.f$a r1 = new com.apple.android.music.player2.f$a
                r0 = 3
                r1.<init>(r0, r4)
                r1.f47400a = r2
                r1.f47401b = r3
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                com.apple.android.music.player2.a r2 = r1.f47400a
                java.util.Locale r1 = r1.f47401b
                kotlin.Pair r0 = new kotlin.Pair
                r0.<init>(r2, r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.f$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5$2", f = "FullScreenVideoActivity.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<kotlin.Pair<? extends com.apple.android.music.player2.C3980a, ? extends java.util.Locale>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47403b;

        public b(com.apple.android.music.player2.FullScreenVideoActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.C3989f.b> r2) {
                r0 = this;
                r0.f47403b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player2.f$b r0 = new com.apple.android.music.player2.f$b
                com.apple.android.music.player2.FullScreenVideoActivity r1 = r1.f47403b
                r0.<init>(r1, r3)
                r0.f47402a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(kotlin.Pair<? extends com.apple.android.music.player2.C3980a, ? extends java.util.Locale> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.Pair r1 = (kotlin.Pair) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player2.f$b r0 = (com.apple.android.music.player2.C3989f.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.f47402a
                kotlin.Pair r14 = (kotlin.Pair) r14
                java.lang.Object r0 = r14.component1()
                com.apple.android.music.player2.a r0 = (com.apple.android.music.player2.C3980a) r0
                java.lang.Object r14 = r14.component2()
                java.util.Locale r14 = (java.util.Locale) r14
                com.apple.android.music.player2.FullScreenVideoActivity r13 = r13.f47403b
                q8.G r1 = r13.f47221j0
                r2 = 0
                java.lang.String r3 = "binding"
                if (r1 == 0) goto Lf0
                m1.o r4 = com.apple.android.music.utils.ExtensionsKt.f51081a
                r4 = 1
                if (r0 == 0) goto L2b
                boolean r5 = r0.f47359b
                if (r5 != r4) goto L2b
                int r5 = r0.f47358a
            L29:
                r7 = r5
                goto L34
            L2b:
                bc.a r5 = p036bc.i.f35805a
                long r5 = r5.f35667z
                int r5 = F3.m.L(r5)
                goto L29
            L34:
                r5 = 0
                if (r0 == 0) goto L3f
                boolean r6 = r0.f47361d
                if (r6 != r4) goto L3f
                int r6 = r0.f47360c
            L3d:
                r8 = r6
                goto L5e
            L3f:
                if (r14 == 0) goto L46
                java.lang.String r6 = r14.getLanguage()
                goto L47
            L46:
                r6 = r2
            L47:
                java.util.Locale r8 = java.util.Locale.JAPANESE
                java.lang.String r8 = r8.getLanguage()
                boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
                if (r6 == 0) goto L55
                r8 = r5
                goto L5e
            L55:
                bc.a r6 = p036bc.i.f35805a
                long r8 = r6.f35630Q
                int r6 = F3.m.L(r8)
                goto L3d
            L5e:
                if (r0 == 0) goto L68
                boolean r6 = r0.f47367j
                if (r6 != r4) goto L68
                int r6 = r0.f47366i
                r9 = r6
                goto L69
            L68:
                r9 = r5
            L69:
                if (r0 == 0) goto L73
                boolean r6 = r0.f47363f
                if (r6 != r4) goto L73
                int r6 = r0.f47362e
                r10 = r6
                goto L8a
            L73:
                if (r14 == 0) goto L7a
                java.lang.String r6 = r14.getLanguage()
                goto L7b
            L7a:
                r6 = r2
            L7b:
                java.util.Locale r10 = java.util.Locale.JAPANESE
                java.lang.String r10 = r10.getLanguage()
                boolean r6 = kotlin.jvm.internal.l.c(r6, r10)
                if (r6 == 0) goto L89
                r10 = r4
                goto L8a
            L89:
                r10 = r5
            L8a:
                if (r0 == 0) goto L94
                boolean r6 = r0.f47365h
                if (r6 != r4) goto L94
                int r5 = r0.f47364g
            L92:
                r11 = r5
                goto Lab
            L94:
                if (r14 == 0) goto L9b
                java.lang.String r14 = r14.getLanguage()
                goto L9c
            L9b:
                r14 = r2
            L9c:
                java.util.Locale r4 = java.util.Locale.JAPANESE
                java.lang.String r4 = r4.getLanguage()
                boolean r14 = kotlin.jvm.internal.l.c(r14, r4)
                if (r14 == 0) goto L92
                r5 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                goto L92
            Lab:
                if (r0 == 0) goto Lb4
                android.graphics.Typeface r14 = r0.f47368k
                if (r14 != 0) goto Lb2
                goto Lb4
            Lb2:
                r12 = r14
                goto Lcb
            Lb4:
                Ba.q r14 = p036bc.x.f35864a
                java.lang.Boolean r4 = java.lang.Boolean.FALSE
                java.lang.Object r14 = r14.invoke(r4)
                bc.g r14 = (p036bc.g) r14
                com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
                g8.a r14 = r14.l
                android.graphics.Typeface r14 = r14.b(r4)
                goto Lb2
            Lcb:
                L4.b r6 = new L4.b
                r6.<init>(r7, r8, r9, r10, r11, r12)
                androidx.media3.ui.SubtitleView r14 = r1.f69965Z
                r14.setStyle(r6)
                if (r0 == 0) goto Lda
                float r14 = r0.l
                goto Ldc
            Lda:
                r14 = 1065353216(0x3f800000, float:1.0)
            Ldc:
                q8.G r13 = r13.f47221j0
                if (r13 == 0) goto Lec
                r0 = 1029329178(0x3d5a511a, float:0.0533)
                float r14 = r14 * r0
                androidx.media3.ui.SubtitleView r13 = r13.f69965Z
                r13.setFractionalTextSize(r14)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            Lec:
                kotlin.jvm.internal.l.m(r3)
                throw r2
            Lf0:
                kotlin.jvm.internal.l.m(r3)
                throw r2
        }
    }

    public C3989f(com.apple.android.music.player2.FullScreenVideoActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.C3989f> r2) {
            r0 = this;
            r0.f47399b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.player2.f r1 = new com.apple.android.music.player2.f
            com.apple.android.music.player2.FullScreenVideoActivity r0 = r0.f47399b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player2.f r0 = (com.apple.android.music.player2.C3989f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f47398a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L46
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            int r8 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
            com.apple.android.music.player2.FullScreenVideoActivity r8 = r7.f47399b
            com.apple.android.music.player2.FullScreenVideoViewModel r1 = r8.U()
            Qj.x0 r1 = r1.getSelectedSubtitleStyle()
            ai.t r3 = r8.f47223l0
            java.lang.Object r3 = r3.getValue()
            Qj.g r3 = (Qj.InterfaceC1832g) r3
            com.apple.android.music.player2.f$a r4 = new com.apple.android.music.player2.f$a
            r5 = 3
            r6 = 0
            r4.<init>(r5, r6)
            Qj.f0 r5 = new Qj.f0
            r5.<init>(r1, r3, r4)
            com.apple.android.music.player2.f$b r1 = new com.apple.android.music.player2.f$b
            r1.<init>(r8, r6)
            r7.f47398a = r2
            java.lang.Object r7 = com.apple.android.music.library3.Q0.k(r5, r1, r7)
            if (r7 != r0) goto L46
            return r0
        L46:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
