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
import p292Nj.InterfaceC4066N;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25539M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"Lz0/M0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "", "<anonymous>", "(Lz0/M0;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1", m24904f = "UIKitWebView.kt", m24905l = {C13449BR.onClickListener}, m24906m = "invokeSuspend")
public final class UIKitWebView$webViewState$1$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC25539M0<IUIKitAndroidWebView>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UIKitWebView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebView$webViewState$1$1(UIKitWebView uIKitWebView, Continuation<? super UIKitWebView$webViewState$1$1> continuation) {
        super(2, continuation);
        this.this$0 = uIKitWebView;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UIKitWebView$webViewState$1$1 uIKitWebView$webViewState$1$1 = new UIKitWebView$webViewState$1$1(this.this$0, continuation);
        uIKitWebView$webViewState$1$1.L$0 = obj;
        return uIKitWebView$webViewState$1$1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC25539M0 interfaceC25539M0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC25539M0 interfaceC25539M1 = (InterfaceC25539M0) this.L$0;
            InterfaceC4066N<IUIKitAndroidWebView> webViewCompletable = this.this$0.getWebViewCompletable();
            this.L$0 = interfaceC25539M1;
            this.label = 1;
            Object objMo6171l = webViewCompletable.mo6171l(this);
            if (objMo6171l == enumC18475a) {
                return enumC18475a;
            }
            obj = objMo6171l;
            interfaceC25539M0 = interfaceC25539M1;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC25539M0 = (InterfaceC25539M0) this.L$0;
            C8541r.m11034b(obj);
        }
        interfaceC25539M0.setValue(obj);
        return Unit.f64582a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC25539M0<IUIKitAndroidWebView> interfaceC25539M0, Continuation<? super Unit> continuation) {
        return ((UIKitWebView$webViewState$1$1) create(interfaceC25539M0, continuation)).invokeSuspend(Unit.f64582a);
    }
}
