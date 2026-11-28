package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import V0.C2558y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1", f = "UIKitWebView.kt", l = {}, m = "invokeSuspend")
public final class UIKitWebView$Render$2$1$1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $tint;
    int label;
    final /* synthetic */ UIKitWebView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebView$Render$2$1$1(UIKitWebView uIKitWebView, long j10, Continuation<? super UIKitWebView$Render$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = uIKitWebView;
        this.$tint = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UIKitWebView$Render$2$1$1(this.this$0, this.$tint, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((UIKitWebView$Render$2$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        boolean zC;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        C2558y value = this.this$0.getTintColorHint().getValue();
        if (value == null) {
            zC = false;
        } else {
            zC = C2558y.c(value.f23313a, this.$tint);
        }
        if (!zC) {
            this.this$0.getTintColorHint().setValue(new C2558y(this.$tint));
            this.this$0.getWebClientContext().onPropertiesChanged();
        }
        return Unit.f62964a;
    }
}
