package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$CoverContent$2$1", f = "PlaylistEditCoverFragment.kt", l = {404}, m = "invokeSuspend")
public final class C3310p0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f39254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, kotlin.Unit> f39255c;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Integer, kotlin.Unit> f39256a;

        public a(p308oi.l<? super java.lang.Integer, kotlin.Unit> r1) {
                r0 = this;
                r0.<init>()
                r0.f39256a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r1)
                oi.l<java.lang.Integer, kotlin.Unit> r0 = r0.f39256a
                r0.invoke(r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C3310p0(X.C2677d r1, p308oi.l r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f39254b = r1
            r0.f39255c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.fragment.p0 r2 = new com.apple.android.music.collection.mediaapi.fragment.p0
            X.d r0 = r1.f39254b
            oi.l<java.lang.Integer, kotlin.Unit> r1 = r1.f39255c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.p0 r0 = (com.apple.android.music.collection.mediaapi.fragment.C3310p0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f39253a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L34
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            Ba.N r5 = new Ba.N
            X.d r1 = r4.f39254b
            r3 = 4
            r5.<init>(r1, r3)
            Qj.m0 r5 = C4.f.l(r5)
            com.apple.android.music.collection.mediaapi.fragment.p0$a r1 = new com.apple.android.music.collection.mediaapi.fragment.p0$a
            oi.l<java.lang.Integer, kotlin.Unit> r3 = r4.f39255c
            r1.<init>(r3)
            r4.f39253a = r2
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
