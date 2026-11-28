package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "wv", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.isActionDisabled}, m24906m = "invokeSuspend")
public final class UIKitWebView$evaluateJavaScript$result$1 extends AbstractC18781i implements InterfaceC21237p<IUIKitAndroidWebView, Continuation<? super String>, Object> {
    final /* synthetic */ String $function;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebView$evaluateJavaScript$result$1(String str, Continuation<? super UIKitWebView$evaluateJavaScript$result$1> continuation) {
        super(2, continuation);
        this.$function = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UIKitWebView$evaluateJavaScript$result$1 uIKitWebView$evaluateJavaScript$result$1 = new UIKitWebView$evaluateJavaScript$result$1(this.$function, continuation);
        uIKitWebView$evaluateJavaScript$result$1.L$0 = obj;
        return uIKitWebView$evaluateJavaScript$result$1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(IUIKitAndroidWebView iUIKitAndroidWebView, Continuation<? super String> continuation) {
        return ((UIKitWebView$evaluateJavaScript$result$1) create(iUIKitAndroidWebView, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        IUIKitAndroidWebView iUIKitAndroidWebView = (IUIKitAndroidWebView) this.L$0;
        String str = this.$function;
        this.label = 1;
        Object objEvaluateJavascriptAsync = iUIKitAndroidWebView.evaluateJavascriptAsync(str, this);
        return objEvaluateJavascriptAsync == enumC18475a ? enumC18475a : objEvaluateJavascriptAsync;
    }
}
