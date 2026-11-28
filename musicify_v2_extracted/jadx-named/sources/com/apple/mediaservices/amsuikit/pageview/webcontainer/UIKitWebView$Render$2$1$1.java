package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p438V0.C7017y;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1", m24904f = "UIKitWebView.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class UIKitWebView$Render$2$1$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $tint;
    int label;
    final /* synthetic */ UIKitWebView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebView$Render$2$1$1(UIKitWebView uIKitWebView, long j10, Continuation<? super UIKitWebView$Render$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = uIKitWebView;
        this.$tint = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UIKitWebView$Render$2$1$1(this.this$0, this.$tint, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((UIKitWebView$Render$2$1$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        boolean zM9470c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        C7017y value = this.this$0.getTintColorHint().getValue();
        if (value == null) {
            zM9470c = false;
        } else {
            zM9470c = C7017y.m9470c(value.f23614a, this.$tint);
        }
        if (!zM9470c) {
            this.this$0.getTintColorHint().setValue(new C7017y(this.$tint));
            this.this$0.getWebClientContext().onPropertiesChanged();
        }
        return Unit.f64582a;
    }
}
