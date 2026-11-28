package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1", f = "UIKitViewFactory.kt", l = {}, m = "invokeSuspend")
public final class UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageInfo $pageInfo;
    final /* synthetic */ UIKitView $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1(PageInfo pageInfo, UIKitView uIKitView, Continuation<? super UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.$pageInfo = pageInfo;
        this.$view = uIKitView;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1(this.$pageInfo, this.$view, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        this.$pageInfo.getNavigationView().swapTo(this.$view, this.$pageInfo.pop());
        return Unit.f62964a;
    }
}
