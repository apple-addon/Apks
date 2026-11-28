package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25617r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView$Render$2$4$1", m24904f = "UIKitNavigationView.kt", m24905l = {73}, m24906m = "invokeSuspend")
public final class UIKitNavigationView$Render$2$4$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC25617r0 $height;
    int label;
    final /* synthetic */ UIKitNavigationView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitNavigationView$Render$2$4$1(InterfaceC25617r0 interfaceC25617r0, UIKitNavigationView uIKitNavigationView, Continuation<? super UIKitNavigationView$Render$2$4$1> continuation) {
        super(2, continuation);
        this.$height = interfaceC25617r0;
        this.this$0 = uIKitNavigationView;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UIKitNavigationView$Render$2$4$1(this.$height, this.this$0, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((UIKitNavigationView$Render$2$4$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            int iMo31950p = this.$height.mo31950p();
            if (iMo31950p == Integer.MIN_VALUE) {
                return Unit.f64582a;
            }
            UIKitWebView webview = this.this$0.getWebview();
            if (webview == null) {
                return Unit.f64582a;
            }
            this.label = 1;
            if (webview.setTopPaddingPx(iMo31950p, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
