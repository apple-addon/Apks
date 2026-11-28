package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "wv", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1", f = "UIKitWebView.kt", l = {BR.isActionDisabled}, m = "invokeSuspend")
public final class UIKitWebView$evaluateJavaScript$result$1 extends p150gi.i implements p308oi.p<IUIKitAndroidWebView, Continuation<? super String>, Object> {
    final /* synthetic */ String $function;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebView$evaluateJavaScript$result$1(String str, Continuation<? super UIKitWebView$evaluateJavaScript$result$1> continuation) {
        super(2, continuation);
        this.$function = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UIKitWebView$evaluateJavaScript$result$1 uIKitWebView$evaluateJavaScript$result$1 = new UIKitWebView$evaluateJavaScript$result$1(this.$function, continuation);
        uIKitWebView$evaluateJavaScript$result$1.L$0 = obj;
        return uIKitWebView$evaluateJavaScript$result$1;
    }

    @Override // p308oi.p
    public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super String> continuation) {
        return ((UIKitWebView$evaluateJavaScript$result$1) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
        String str = this.$function;
        this.label = 1;
        Object objEvaluateJavascriptAsync = iUIKitAndroidWebView.evaluateJavascriptAsync(str, this);
        return objEvaluateJavascriptAsync == aVar ? aVar : objEvaluateJavascriptAsync;
    }
}
