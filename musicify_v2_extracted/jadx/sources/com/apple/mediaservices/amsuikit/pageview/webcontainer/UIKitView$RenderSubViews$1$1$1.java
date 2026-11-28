package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import I.C1230b0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$RenderSubViews$1$1$1", f = "UIKitView.kt", l = {}, m = "invokeSuspend")
public final class UIKitView$RenderSubViews$1$1$1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ C1230b0<Boolean> $state;
    final /* synthetic */ UIKitView $view;
    int label;
    final /* synthetic */ UIKitView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitView$RenderSubViews$1$1$1(C1230b0<Boolean> c1230b0, UIKitView uIKitView, UIKitView uIKitView2, Continuation<? super UIKitView$RenderSubViews$1$1$1> continuation) {
        super(2, continuation);
        this.$state = c1230b0;
        this.$view = uIKitView;
        this.this$0 = uIKitView2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UIKitView$RenderSubViews$1$1$1(this.$state, this.$view, this.this$0, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((UIKitView$RenderSubViews$1$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        if (this.$state.C() && !((Boolean) this.$state.f6713c.getValue()).booleanValue() && !((Boolean) this.$state.f6712b.getValue()).booleanValue()) {
            this.$view.getParent$AMSUIKit_release().setValue(null);
            this.this$0._presentedView.setValue(null);
        }
        return Unit.f62964a;
    }
}
