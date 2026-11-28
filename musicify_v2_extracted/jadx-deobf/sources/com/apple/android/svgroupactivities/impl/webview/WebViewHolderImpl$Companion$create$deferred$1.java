package com.apple.android.svgroupactivities.impl.webview;

import ai.C8541r;
import android.content.Context;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;", "<anonymous>", "(LNj/G;)Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1", m24904f = "WebViewHolderImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class WebViewHolderImpl$Companion$create$deferred$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super WebViewHolderImpl>, Object> {
    final /* synthetic */ String $clientName;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewHolderImpl$Companion$create$deferred$1(Context context, String str, Continuation<? super WebViewHolderImpl$Companion$create$deferred$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$clientName = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebViewHolderImpl$Companion$create$deferred$1(this.$context, this.$clientName, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super WebViewHolderImpl> continuation) {
        return ((WebViewHolderImpl$Companion$create$deferred$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        return new WebViewHolderImpl(this.$context, this.$clientName, null);
    }
}
