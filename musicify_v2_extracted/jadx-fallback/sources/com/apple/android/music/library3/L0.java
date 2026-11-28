package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryMainTabKt$RecentItem$1$1", f = "LibraryMainTab.kt", l = {301, 312, 317}, m = "invokeSuspend")
public final class L0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f44376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f44377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f44379f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f44380a;

        public a(p506z0.InterfaceC7000t0<java.lang.String> r1) {
                r0 = this;
                r0.<init>()
                r0.f44380a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                java.lang.String[] r1 = (java.lang.String[]) r1
                java.lang.Object r1 = p042bi.n.S(r1)
                java.lang.String r1 = (java.lang.String) r1
                if (r1 == 0) goto L19
                int r2 = r1.length()
                if (r2 <= 0) goto L11
                goto L12
            L11:
                r1 = 0
            L12:
                if (r1 == 0) goto L19
                z0.t0<java.lang.String> r0 = r0.f44380a
                r0.setValue(r1)
            L19:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public L0(com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.String r2, android.content.Context r3, com.apple.android.music.library2.LibraryViewModel r4, p506z0.InterfaceC7000t0<java.lang.String> r5, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.L0> r6) {
            r0 = this;
            r0.f44375b = r1
            r0.f44376c = r2
            r0.f44377d = r3
            r0.f44378e = r4
            r0.f44379f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.library3.L0 r0 = new com.apple.android.music.library3.L0
            com.apple.android.music.library2.LibraryViewModel r4 = r7.f44378e
            z0.t0<java.lang.String> r5 = r7.f44379f
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.f44375b
            java.lang.String r2 = r7.f44376c
            android.content.Context r3 = r7.f44377d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library3.L0 r0 = (com.apple.android.music.library3.L0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f44374a
            z0.t0<java.lang.String> r2 = r9.f44379f
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r9.f44375b
            if (r1 == 0) goto L29
            if (r1 == r6) goto L25
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            p020ai.r.b(r10)
            goto Lc5
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L21:
            p020ai.r.b(r10)
            goto L7b
        L25:
            p020ai.r.b(r10)
            goto L43
        L29:
            p020ai.r.b(r10)
            r9.f44374a = r6
            Xj.c r10 = Nj.Y.f13596a
            Xj.b r10 = Xj.b.f26480b
            com.apple.android.music.library3.c1 r1 = new com.apple.android.music.library3.c1
            android.content.Context r6 = r9.f44377d
            java.lang.String r8 = r9.f44376c
            r1.<init>(r7, r6, r8, r3)
            java.lang.Object r10 = Nj.C1699g.f(r10, r1, r9)
            if (r10 != r0) goto L43
            goto Lc4
        L43:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L54
            int r1 = r10.length()
            if (r1 != 0) goto L4e
            goto L54
        L4e:
            r2.setValue(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L54:
            java.lang.Object r10 = r2.getValue()
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L66
            int r10 = r10.length()
            if (r10 != 0) goto L63
            goto L66
        L63:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L66:
            r10 = 0
            com.apple.android.music.model.CollectionItemView r10 = r7.toCollectionItemView(r3, r10)
            if (r10 != 0) goto L70
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L70:
            r9.f44374a = r5
            com.apple.android.music.library2.LibraryViewModel r1 = r9.f44378e
            java.io.Serializable r10 = com.apple.android.music.library3.C3716v0.l(r7, r10, r1, r9)
            if (r10 != r0) goto L7b
            goto Lc4
        L7b:
            com.apple.android.music.model.CollectionItemView r10 = (com.apple.android.music.model.CollectionItemView) r10
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r1 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r1.<init>(r10)
            com.apple.android.music.common.N r10 = com.apple.android.music.common.N.INSTANCE
            java.util.Map r3 = r7.getAllArtworkTokens()
            java.util.Set r3 = r3.keySet()
            com.apple.android.music.model.ArtworkVariantType r5 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            boolean r6 = r3.contains(r5)
            if (r6 == 0) goto L9d
            com.apple.android.music.model.ArtworkVariantType r6 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            boolean r3 = r3.contains(r6)
            if (r3 != 0) goto L9d
            goto L9f
        L9d:
            com.apple.android.music.model.ArtworkVariantType r5 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
        L9f:
            r10.x(r1, r5)
            r1.notifyInitialImageUrl()
            androidx.lifecycle.H r10 = r1.getLiveImageUrls()
            Qj.g r10 = androidx.lifecycle.C2916n.a(r10)
            com.apple.android.music.library3.L0$a r1 = new com.apple.android.music.library3.L0$a
            r1.<init>(r2)
            r9.f44374a = r4
            Qj.a0$a r2 = new Qj.a0$a
            r2.<init>(r1)
            java.lang.Object r9 = r10.collect(r2, r9)
            if (r9 != r0) goto Lc0
            goto Lc2
        Lc0:
            kotlin.Unit r9 = kotlin.Unit.f62964a
        Lc2:
            if (r9 != r0) goto Lc5
        Lc4:
            return r0
        Lc5:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
