package com.apple.android.svgroupactivities.impl.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H\u0007¨\u0006\u0010"}, d2 = {"com/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1", "", "heartbeat", "", "beat", "", "onSessionError", "error", "onSessionEvent", "event", "onSessionMessage", "participantId", "message", "onParticipantsAdded", "participantsIds", "onParticipantsRemoved", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewHolderImpl$createAndInitWebView$1$1 {
    final /* synthetic */ com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl this$0;

    public WebViewHolderImpl$createAndInitWebView$1$1(com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(java.lang.String r0, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r1) {
            kotlin.Unit r0 = onSessionError$lambda$0(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(java.util.List r0, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r1) {
            kotlin.Unit r0 = onParticipantsRemoved$lambda$4(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(java.lang.String r0, java.lang.String r1, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r2) {
            kotlin.Unit r0 = onSessionMessage$lambda$2(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(java.lang.String r0, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r1) {
            kotlin.Unit r0 = onSessionEvent$lambda$1(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(java.util.List r0, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r1) {
            kotlin.Unit r0 = onParticipantsAdded$lambda$3(r0, r1)
            return r0
    }

    private static final kotlin.Unit onParticipantsAdded$lambda$3(java.util.List r1, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r2) {
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.onHandleParticipantsAdded(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit onParticipantsRemoved$lambda$4(java.util.List r1, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r2) {
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.onHandleParticipantsRemoved(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit onSessionError$lambda$0(java.lang.String r1, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r2) {
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.onHandleError(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit onSessionEvent$lambda$1(java.lang.String r1, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r2) {
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.onHandleEvent(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit onSessionMessage$lambda$2(java.lang.String r1, java.lang.String r2, com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r3) {
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.onHandleMessage(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @android.webkit.JavascriptInterface
    public final void heartbeat(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "beat"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
            return
    }

    @android.webkit.JavascriptInterface
    public final void onParticipantsAdded(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "participantsIds"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
            java.lang.String r0 = "|"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 6
            java.util.List r3 = Gj.A.a0(r3, r0, r1)
            java.util.Iterator r0 = r3.iterator()
        L17:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
            goto L17
        L27:
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r2 = r2.this$0
            Sb.K1 r0 = new Sb.K1
            r1 = 9
            r0.<init>(r3, r1)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$notifyListeners(r2, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public final void onParticipantsRemoved(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "participantsIds"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
            java.lang.String r0 = "|"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 6
            java.util.List r3 = Gj.A.a0(r3, r0, r1)
            java.util.Iterator r0 = r3.iterator()
        L17:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
            goto L17
        L27:
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r2 = r2.this$0
            Sb.J1 r0 = new Sb.J1
            r1 = 1
            r0.<init>(r3, r1)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$notifyListeners(r2, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public final void onSessionError(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r2 = r2.this$0
            Sb.F5 r0 = new Sb.F5
            r1 = 11
            r0.<init>(r3, r1)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$notifyListeners(r2, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public final void onSessionEvent(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r2 = r2.this$0
            Z.k r0 = new Z.k
            r1 = 8
            r0.<init>(r3, r1)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$notifyListeners(r2, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public final void onSessionMessage(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "participantId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$getTAG$cp()
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl r2 = r2.this$0
            com.apple.android.music.collection.mediaapi.fragment.J1 r0 = new com.apple.android.music.collection.mediaapi.fragment.J1
            r1 = 2
            r0.<init>(r3, r1, r4)
            com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.access$notifyListeners(r2, r0)
            return
    }
}
