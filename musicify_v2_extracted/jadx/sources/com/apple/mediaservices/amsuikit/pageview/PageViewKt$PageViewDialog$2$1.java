package com.apple.mediaservices.amsuikit.pageview;

import Nj.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageViewDialog$2$1", f = "PageView.kt", l = {}, m = "invokeSuspend")
public final class PageViewKt$PageViewDialog$2$1 extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ p308oi.a<Unit> $onClose;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageViewKt$PageViewDialog$2$1(p308oi.a<Unit> aVar, Continuation<? super PageViewKt$PageViewDialog$2$1> continuation) {
        super(2, continuation);
        this.$onClose = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PageViewKt$PageViewDialog$2$1(this.$onClose, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((PageViewKt$PageViewDialog$2$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        this.$onClose.invoke();
        return Unit.f62964a;
    }
}
