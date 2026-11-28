package com.apple.android.svgroupactivities.impl.webview;

import Gj.A;
import Sb.F5;
import Sb.J1;
import Sb.K1;
import Z.k;
import android.webkit.JavascriptInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H\u0007¨\u0006\u0010"}, d2 = {"com/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1", "", "heartbeat", "", "beat", "", "onSessionError", "error", "onSessionEvent", "event", "onSessionMessage", "participantId", "message", "onParticipantsAdded", "participantsIds", "onParticipantsRemoved", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewHolderImpl$createAndInitWebView$1$1 {
    final /* synthetic */ WebViewHolderImpl this$0;

    public WebViewHolderImpl$createAndInitWebView$1$1(WebViewHolderImpl webViewHolderImpl) {
        this.this$0 = webViewHolderImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onParticipantsAdded$lambda$3(List list, WebViewHolder.Listener listener) {
        l.g(listener, "listener");
        listener.onHandleParticipantsAdded(list);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onParticipantsRemoved$lambda$4(List list, WebViewHolder.Listener listener) {
        l.g(listener, "listener");
        listener.onHandleParticipantsRemoved(list);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSessionError$lambda$0(String str, WebViewHolder.Listener listener) {
        l.g(listener, "listener");
        listener.onHandleError(str);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSessionEvent$lambda$1(String str, WebViewHolder.Listener listener) {
        l.g(listener, "listener");
        listener.onHandleEvent(str);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSessionMessage$lambda$2(String str, String str2, WebViewHolder.Listener listener) {
        l.g(listener, "listener");
        listener.onHandleMessage(str, str2);
        return Unit.f62964a;
    }

    @JavascriptInterface
    public final void heartbeat(String beat) {
        l.g(beat, "beat");
        String unused = WebViewHolderImpl.TAG;
    }

    @JavascriptInterface
    public final void onParticipantsAdded(String participantsIds) {
        l.g(participantsIds, "participantsIds");
        String unused = WebViewHolderImpl.TAG;
        List<String> listA0 = A.a0(participantsIds, new String[]{"|"}, 6);
        for (String str : listA0) {
            String unused2 = WebViewHolderImpl.TAG;
        }
        this.this$0.notifyListeners(new K1(listA0, 9));
    }

    @JavascriptInterface
    public final void onParticipantsRemoved(String participantsIds) {
        l.g(participantsIds, "participantsIds");
        String unused = WebViewHolderImpl.TAG;
        List<String> listA0 = A.a0(participantsIds, new String[]{"|"}, 6);
        for (String str : listA0) {
            String unused2 = WebViewHolderImpl.TAG;
        }
        this.this$0.notifyListeners(new J1(listA0, 1));
    }

    @JavascriptInterface
    public final void onSessionError(String error) {
        l.g(error, "error");
        String unused = WebViewHolderImpl.TAG;
        this.this$0.notifyListeners(new F5(error, 11));
    }

    @JavascriptInterface
    public final void onSessionEvent(String event) {
        l.g(event, "event");
        String unused = WebViewHolderImpl.TAG;
        this.this$0.notifyListeners(new k(event, 8));
    }

    @JavascriptInterface
    public final void onSessionMessage(String participantId, String message) {
        l.g(participantId, "participantId");
        l.g(message, "message");
        String unused = WebViewHolderImpl.TAG;
        this.this$0.notifyListeners(new com.apple.android.music.collection.mediaapi.fragment.J1(participantId, 2, message));
    }
}
