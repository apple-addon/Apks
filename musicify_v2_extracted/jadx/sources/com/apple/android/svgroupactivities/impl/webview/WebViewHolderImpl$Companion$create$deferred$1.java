package com.apple.android.svgroupactivities.impl.webview;

import Nj.G;
import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;", "<anonymous>", "(LNj/G;)Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1", f = "WebViewHolderImpl.kt", l = {}, m = "invokeSuspend")
public final class WebViewHolderImpl$Companion$create$deferred$1 extends i implements p<G, Continuation<? super WebViewHolderImpl>, Object> {
    final /* synthetic */ String $clientName;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewHolderImpl$Companion$create$deferred$1(Context context, String str, Continuation<? super WebViewHolderImpl$Companion$create$deferred$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$clientName = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebViewHolderImpl$Companion$create$deferred$1(this.$context, this.$clientName, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super WebViewHolderImpl> continuation) {
        return ((WebViewHolderImpl$Companion$create$deferred$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        return new WebViewHolderImpl(this.$context, this.$clientName, null);
    }
}
