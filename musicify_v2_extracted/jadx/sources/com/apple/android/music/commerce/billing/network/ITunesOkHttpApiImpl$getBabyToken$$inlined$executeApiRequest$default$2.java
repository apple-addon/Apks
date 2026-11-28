package com.apple.android.music.commerce.billing.network;

import Nj.G;
import jk.D;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V", "x9/e1"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$3", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2 extends i implements p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ D $response;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2(D d10, Continuation continuation) {
        super(2, continuation);
        this.$response = d10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2(this.$response, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        D d10 = this.$response;
        if (d10 == null) {
            return null;
        }
        d10.close();
        return Unit.f62964a;
    }
}
