package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC6996r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$Render$2$4$1", f = "UIKitNavigationView.kt", l = {73}, m = "invokeSuspend")
public final class UIKitNavigationView$Render$2$4$1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC6996r0 $height;
    int label;
    final /* synthetic */ UIKitNavigationView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitNavigationView$Render$2$4$1(InterfaceC6996r0 interfaceC6996r0, UIKitNavigationView uIKitNavigationView, Continuation<? super UIKitNavigationView$Render$2$4$1> continuation) {
        super(2, continuation);
        this.$height = interfaceC6996r0;
        this.this$0 = uIKitNavigationView;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UIKitNavigationView$Render$2$4$1(this.$height, this.this$0, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((UIKitNavigationView$Render$2$4$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            p020ai.r.b(obj);
            int iP = this.$height.p();
            if (iP == Integer.MIN_VALUE) {
                return Unit.f62964a;
            }
            UIKitWebView webview = this.this$0.getWebview();
            if (webview == null) {
                return Unit.f62964a;
            }
            this.label = 1;
            if (webview.setTopPaddingPx(iP, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
