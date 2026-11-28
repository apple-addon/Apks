package com.apple.android.music.commerce.billing.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V", "x9/e1"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$3", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ jk.D $response;
    int label;

    public ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2(jk.D r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.$response = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2 r1 = new com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2
            jk.D r0 = r0.$response
            r1.<init>(r0, r2)
            return r1
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2 r0 = (com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r1.label
            if (r0 != 0) goto L15
            p020ai.r.b(r2)
            jk.D r1 = r1.$response
            if (r1 == 0) goto L13
            r1.close()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L13:
            r1 = 0
            return r1
        L15:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
    }
}
