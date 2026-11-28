package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LPj/t;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1", f = "CastManager.kt", l = {272}, m = "invokeSuspend")
public final class CastManager$observeConnectedRoute$routeChangedFlow$1 extends p150gi.i implements p308oi.p<Pj.t<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ N4.m $mediaRouter;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager this$0;

    public CastManager$observeConnectedRoute$routeChangedFlow$1(N4.m r1, com.apple.android.music.player.mediarouter.cast.CastManager r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1> r3) {
            r0 = this;
            r0.$mediaRouter = r1
            r0.this$0 = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    public static /* synthetic */ kotlin.Unit c(N4.m r0, com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1 r1) {
            kotlin.Unit r0 = invokeSuspend$lambda$0(r0, r1)
            return r0
    }

    private static final kotlin.Unit invokeSuspend$lambda$0(N4.m r0, com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1 r1) {
            r0.j(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1
            N4.m r1 = r2.$mediaRouter
            com.apple.android.music.player.mediarouter.cast.CastManager r2 = r2.this$0
            r0.<init>(r1, r2, r4)
            r0.L$0 = r3
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Pj.t<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Pj.t<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L3d
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.L$0
            Pj.t r7 = (Pj.t) r7
            com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1
            r1.<init>(r7)
            N4.m r3 = r6.$mediaRouter
            com.apple.android.music.player.mediarouter.cast.CastManager r4 = r6.this$0
            N4.l r4 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getMediaRouteSelector$p(r4)
            r5 = 4
            r3.a(r4, r1, r5)
            N4.m r3 = r6.$mediaRouter
            com.apple.android.music.player.mediarouter.cast.c r4 = new com.apple.android.music.player.mediarouter.cast.c
            r4.<init>(r3, r1)
            r6.label = r2
            java.lang.Object r6 = Pj.r.a(r7, r4, r6)
            if (r6 != r0) goto L3d
            return r0
        L3d:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
