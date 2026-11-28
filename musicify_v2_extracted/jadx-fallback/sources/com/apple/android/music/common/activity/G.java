package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.activity.FavoritingListenerHelper$Companion$startListeningFavoriteUpdateEvents$1", f = "FavoritingListenerHelper.kt", l = {30}, m = "invokeSuspend")
public final class G extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f41219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.common.v0, kotlin.Unit> f41220c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.G f41221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.apple.android.music.common.v0, kotlin.Unit> f41222b;

        public a(Nj.G r1, p308oi.l<? super com.apple.android.music.common.v0, kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f41221a = r1
                r0.f41222b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                com.apple.android.music.common.v0 r1 = (com.apple.android.music.common.v0) r1
                java.lang.String r2 = r1.f41790a
                Nj.G r2 = r0.f41221a
                boolean r2 = Nj.H.g(r2)
                if (r2 == 0) goto L11
                oi.l<com.apple.android.music.common.v0, kotlin.Unit> r0 = r0.f41222b
                r0.invoke(r1)
            L11:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public G(p308oi.l<? super com.apple.android.music.common.v0, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.activity.G> r2) {
            r0 = this;
            r0.f41220c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.common.activity.G r0 = new com.apple.android.music.common.activity.G
            oi.l<com.apple.android.music.common.v0, kotlin.Unit> r1 = r1.f41220c
            r0.<init>(r1, r3)
            r0.f41219b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.activity.G r0 = (com.apple.android.music.common.activity.G) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f41218a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L11:
            p020ai.r.b(r6)
            goto L35
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f41219b
            Nj.G r6 = (Nj.G) r6
            Qj.k0 r1 = com.apple.android.music.common.activity.F.f41212a
            if (r1 != 0) goto L23
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L23:
            com.apple.android.music.common.activity.G$a r3 = new com.apple.android.music.common.activity.G$a
            oi.l<com.apple.android.music.common.v0, kotlin.Unit> r4 = r5.f41220c
            r3.<init>(r6, r4)
            r5.f41218a = r2
            Qj.i0 r6 = r1.f16132a
            java.lang.Object r5 = r6.collect(r3, r5)
            if (r5 != r0) goto L35
            return r0
        L35:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
    }
}
