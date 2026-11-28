package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$1$1", f = "UIKitWebView.kt", l = {}, m = "invokeSuspend")
public final class UIKitWebView$Render$1$1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ Y0.e $graphicsLayer;
    int label;
    final /* synthetic */ UIKitWebView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebView$Render$1$1(UIKitWebView uIKitWebView, Y0.e eVar, Continuation<? super UIKitWebView$Render$1$1> continuation) {
        super(2, continuation);
        this.this$0 = uIKitWebView;
        this.$graphicsLayer = eVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UIKitWebView$Render$1$1(this.this$0, this.$graphicsLayer, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((UIKitWebView$Render$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        this.this$0._graphicsLayer.setValue(this.$graphicsLayer);
        return Unit.f62964a;
    }
}
