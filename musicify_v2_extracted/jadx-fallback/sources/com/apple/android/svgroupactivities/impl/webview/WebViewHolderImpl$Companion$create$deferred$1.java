package com.apple.android.svgroupactivities.impl.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;", "<anonymous>", "(LNj/G;)Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1", f = "WebViewHolderImpl.kt", l = {}, m = "invokeSuspend")
public final class WebViewHolderImpl$Companion$create$deferred$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl>, java.lang.Object> {
    final /* synthetic */ java.lang.String $clientName;
    final /* synthetic */ android.content.Context $context;
    int label;

    public WebViewHolderImpl$Companion$create$deferred$1(android.content.Context r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1> r3) {
            r0 = this;
            r0.$context = r1
            r0.$clientName = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1 r2 = new com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1
            android.content.Context r0 = r1.$context
            java.lang.String r1 = r1.$clientName
            r2.<init>(r0, r1, r3)
            return r2
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1 r0 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r2.label
            if (r0 != 0) goto L14
            p020ai.r.b(r3)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r3 = new com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl
            android.content.Context r0 = r2.$context
            java.lang.String r2 = r2.$clientName
            r1 = 0
            r3.<init>(r0, r2, r1)
            return r3
        L14:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
    }
}
