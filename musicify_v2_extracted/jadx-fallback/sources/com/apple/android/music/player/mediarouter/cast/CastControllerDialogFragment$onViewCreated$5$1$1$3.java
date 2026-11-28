package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "sessionState", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3", f = "CastControllerDialogFragment.kt", l = {}, m = "invokeSuspend")
public final class CastControllerDialogFragment$onViewCreated$5$1$1$3 extends p150gi.i implements p308oi.p<com.apple.android.music.player.mediarouter.cast.CastSessionState, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment this$0;

    public CastControllerDialogFragment$onViewCreated$5$1$1$3(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3 r0 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r1 = r1.this$0
            r0.<init>(r1, r3)
            r0.L$0 = r2
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(com.apple.android.music.player.mediarouter.cast.CastSessionState r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3 r0 = (com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.android.music.player.mediarouter.cast.CastSessionState r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastSessionState r1 = (com.apple.android.music.player.mediarouter.cast.CastSessionState) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r1.label
            if (r0 != 0) goto L40
            p020ai.r.b(r2)
            java.lang.Object r2 = r1.L$0
            com.apple.android.music.player.mediarouter.cast.CastSessionState r2 = (com.apple.android.music.player.mediarouter.cast.CastSessionState) r2
            boolean r0 = r2 instanceof com.apple.android.music.player.mediarouter.cast.CastSessionState.Connected
            if (r0 == 0) goto L22
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0 = r1.this$0
            com.apple.android.music.player.mediarouter.cast.CastSessionState$Connected r2 = (com.apple.android.music.player.mediarouter.cast.CastSessionState.Connected) r2
            ce.e r2 = r2.getSession()
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$setCastSession$p(r0, r2)
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r1 = r1.this$0
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$updateCastInfo(r1)
            goto L3d
        L22:
            boolean r2 = r2 instanceof com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected
            if (r2 == 0) goto L3d
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r2 = r1.this$0
            O4.w r2 = E1.M.g(r2)
            R4.m r2 = r2.f14735b
            O4.G r2 = r2.f()
            if (r2 == 0) goto L3d
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r1 = r1.this$0
            O4.w r1 = E1.M.g(r1)
            r1.f()
        L3d:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L40:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
    }
}
