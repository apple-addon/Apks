package com.apple.android.svgroupactivities.impl.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ+\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u000eH&¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;", "", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;", "listener", "", "addListener", "(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V", "removeListener", "release", "()V", "", "call", "evaluateJavaScript", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "callback", "(Ljava/lang/String;Loi/l;)V", "", "isPageLoaded", "()Z", "Listener", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebViewHolder {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007H&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH&J\u0016\u0010\u0010\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH&¨\u0006\u0011"}, d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;", "", "onPageLoadComplete", "", "onPageLoadError", "onHandleMessage", "participantId", "", "message", "onHandleEvent", "event", "onHandleError", "error", "onHandleParticipantsAdded", "participants", "", "onHandleParticipantsRemoved", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        void onHandleError(java.lang.String r1);

        void onHandleEvent(java.lang.String r1);

        void onHandleMessage(java.lang.String r1, java.lang.String r2);

        void onHandleParticipantsAdded(java.util.List<java.lang.String> r1);

        void onHandleParticipantsRemoved(java.util.List<java.lang.String> r1);

        void onPageLoadComplete();

        void onPageLoadError();
    }

    void addListener(com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r1);

    void evaluateJavaScript(java.lang.String r1);

    void evaluateJavaScript(java.lang.String r1, p308oi.l<? super java.lang.String, kotlin.Unit> r2);

    boolean isPageLoaded();

    void release();

    void removeListener(com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener r1);
}
