package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz0/M0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "", "<anonymous>", "(Lz0/M0;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1", f = "UIKitWebView.kt", l = {BR.onClickListener}, m = "invokeSuspend")
public final class UIKitWebView$webViewState$1$1 extends p150gi.i implements p308oi.p<M0<IUIKitAndroidWebView>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UIKitWebView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebView$webViewState$1$1(UIKitWebView uIKitWebView, Continuation<? super UIKitWebView$webViewState$1$1> continuation) {
        super(2, continuation);
        this.this$0 = uIKitWebView;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UIKitWebView$webViewState$1$1 uIKitWebView$webViewState$1$1 = new UIKitWebView$webViewState$1$1(this.this$0, continuation);
        uIKitWebView$webViewState$1$1.L$0 = obj;
        return uIKitWebView$webViewState$1$1;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        M0 m10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            p020ai.r.b(obj);
            M0 m11 = (M0) this.L$0;
            Nj.N<IUIKitAndroidWebView> webViewCompletable = this.this$0.getWebViewCompletable();
            this.L$0 = m11;
            this.label = 1;
            Object objL = webViewCompletable.l(this);
            if (objL == aVar) {
                return aVar;
            }
            obj = objL;
            m10 = m11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m10 = (M0) this.L$0;
            p020ai.r.b(obj);
        }
        m10.setValue(obj);
        return Unit.f62964a;
    }

    @Override // p308oi.p
    public final Object invoke(M0<IUIKitAndroidWebView> m10, Continuation<? super Unit> continuation) {
        return ((UIKitWebView$webViewState$1$1) create(m10, continuation)).invokeSuspend(Unit.f62964a);
    }
}
