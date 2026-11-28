package com.apple.android.music.common.coil;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpImage$drawables$1", f = "ImageUtil.kt", l = {105}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.List<? extends android.graphics.drawable.Drawable>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f41400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.String> f41401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f41402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f41403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f41404f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpImage$drawables$1$1$1", f = "ImageUtil.kt", l = {103}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super android.graphics.drawable.Drawable>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f41406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f41408d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f41409e;

        public a(android.content.Context r1, java.lang.String r2, int r3, int r4, kotlin.coroutines.Continuation<? super com.apple.android.music.common.coil.k.a> r5) {
                r0 = this;
                r0.f41406b = r1
                r0.f41407c = r2
                r0.f41408d = r3
                r0.f41409e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.common.coil.k$a r0 = new com.apple.android.music.common.coil.k$a
                android.content.Context r1 = r6.f41406b
                java.lang.String r2 = r6.f41407c
                int r3 = r6.f41408d
                int r4 = r6.f41409e
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super android.graphics.drawable.Drawable> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.coil.k$a r0 = (com.apple.android.music.common.coil.k.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f41405a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L43
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                i6.g$a r6 = new i6.g$a
                android.content.Context r1 = r5.f41406b
                r6.<init>(r1)
                java.lang.String r3 = r5.f41407c
                r6.f59616c = r3
                int r3 = r5.f41408d
                int r3 = r3 / 2
                int r4 = r5.f41409e
                int r4 = r4 / 2
                r6.e(r3, r4)
                java.lang.Boolean r3 = java.lang.Boolean.FALSE
                r6.l = r3
                i6.g r6 = r6.a()
                X5.g r1 = X5.a.a(r1)
                r5.f41405a = r2
                java.lang.Object r6 = r1.b(r6, r5)
                if (r6 != r0) goto L43
                return r0
            L43:
                i6.h r6 = (p178i6.h) r6
                android.graphics.drawable.Drawable r5 = r6.a()
                return r5
        }
    }

    public k(int r1, int r2, android.content.Context r3, java.util.List r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f41401c = r4
            r0.f41402d = r3
            r0.f41403e = r1
            r0.f41404f = r2
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.common.coil.k r0 = new com.apple.android.music.common.coil.k
            java.util.List<java.lang.String> r4 = r6.f41401c
            android.content.Context r3 = r6.f41402d
            int r1 = r6.f41403e
            int r2 = r6.f41404f
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f41400b = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<? extends android.graphics.drawable.Drawable>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.coil.k r0 = (com.apple.android.music.common.coil.k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f41399a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r12)
            return r12
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L15:
            p020ai.r.b(r12)
            java.lang.Object r12 = r11.f41400b
            Nj.G r12 = (Nj.G) r12
            java.util.List<java.lang.String> r1 = r11.f41401c
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r1, r4)
            r3.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L2f:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L52
            java.lang.Object r4 = r1.next()
            r7 = r4
            java.lang.String r7 = (java.lang.String) r7
            com.apple.android.music.common.coil.k$a r5 = new com.apple.android.music.common.coil.k$a
            int r8 = r11.f41403e
            int r9 = r11.f41404f
            android.content.Context r6 = r11.f41402d
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r4 = 3
            r6 = 0
            Nj.O r4 = Nj.C1699g.a(r12, r6, r6, r5, r4)
            r3.add(r4)
            goto L2f
        L52:
            r11.f41399a = r2
            java.lang.Object r11 = G.b.d(r3, r11)
            if (r11 != r0) goto L5b
            return r0
        L5b:
            return r11
    }
}
