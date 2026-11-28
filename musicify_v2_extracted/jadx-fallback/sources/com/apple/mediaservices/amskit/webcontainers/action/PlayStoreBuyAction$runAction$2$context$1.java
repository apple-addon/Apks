package com.apple.mediaservices.amskit.webcontainers.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Landroid/content/Context;", "<anonymous>", "(LNj/G;)Landroid/content/Context;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1", f = "AndroidBuyAction.kt", l = {79}, m = "invokeSuspend")
public final class PlayStoreBuyAction$runAction$2$context$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super android.content.Context>, java.lang.Object> {
    int label;
    final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction this$0;

    public PlayStoreBuyAction$runAction$2$context$1(com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1 r1 = new com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction r0 = r0.this$0
            r1.<init>(r0, r2)
            return r1
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super android.content.Context> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1 r0 = (com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super android.content.Context> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction r4 = r3.this$0
            Qj.j0 r4 = r4.getActivityContextHint()
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1$invokeSuspend$$inlined$mapNotNull$1 r1 = new com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1$invokeSuspend$$inlined$mapNotNull$1
            r1.<init>(r4)
            r3.label = r2
            java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r1, r3)
            if (r3 != r0) goto L2c
            return r0
        L2c:
            return r3
    }
}
