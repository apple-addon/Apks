package com.apple.android.svgroupactivities.impl.webview;

import android.webkit.JavascriptInterface;
import com.apple.android.music.collection.mediaapi.fragment.C10828J1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p389Sb.C5863F5;
import p389Sb.C5887J1;
import p389Sb.C5894K1;
import p517Z.C8037k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H\u0007¨\u0006\u0010"}, m26487d2 = {"com/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1", "", "heartbeat", "", "beat", "", "onSessionError", "error", "onSessionEvent", "event", "onSessionMessage", "participantId", "message", "onParticipantsAdded", "participantsIds", "onParticipantsRemoved", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebViewHolderImpl$createAndInitWebView$1$1 {
    final /* synthetic */ WebViewHolderImpl this$0;

    public WebViewHolderImpl$createAndInitWebView$1$1(WebViewHolderImpl webViewHolderImpl) {
        this.this$0 = webViewHolderImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onParticipantsAdded$lambda$3(List list, WebViewHolder.Listener listener) {
        C19981l.m26525g(listener, "listener");
        listener.onHandleParticipantsAdded(list);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onParticipantsRemoved$lambda$4(List list, WebViewHolder.Listener listener) {
        C19981l.m26525g(listener, "listener");
        listener.onHandleParticipantsRemoved(list);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSessionError$lambda$0(String str, WebViewHolder.Listener listener) {
        C19981l.m26525g(listener, "listener");
        listener.onHandleError(str);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSessionEvent$lambda$1(String str, WebViewHolder.Listener listener) {
        C19981l.m26525g(listener, "listener");
        listener.onHandleEvent(str);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSessionMessage$lambda$2(String str, String str2, WebViewHolder.Listener listener) {
        C19981l.m26525g(listener, "listener");
        listener.onHandleMessage(str, str2);
        return Unit.f64582a;
    }

    @JavascriptInterface
    public final void heartbeat(String beat) {
        C19981l.m26525g(beat, "beat");
        String unused = WebViewHolderImpl.TAG;
    }

    @JavascriptInterface
    public final void onParticipantsAdded(String participantsIds) {
        C19981l.m26525g(participantsIds, "participantsIds");
        String unused = WebViewHolderImpl.TAG;
        List<String> listM2870a0 = C1708A.m2870a0(participantsIds, new String[]{"|"}, 6);
        for (String str : listM2870a0) {
            String unused2 = WebViewHolderImpl.TAG;
        }
        this.this$0.notifyListeners(new C5894K1(listM2870a0, 9));
    }

    @JavascriptInterface
    public final void onParticipantsRemoved(String participantsIds) {
        C19981l.m26525g(participantsIds, "participantsIds");
        String unused = WebViewHolderImpl.TAG;
        List<String> listM2870a0 = C1708A.m2870a0(participantsIds, new String[]{"|"}, 6);
        for (String str : listM2870a0) {
            String unused2 = WebViewHolderImpl.TAG;
        }
        this.this$0.notifyListeners(new C5887J1(listM2870a0, 1));
    }

    @JavascriptInterface
    public final void onSessionError(String error) {
        C19981l.m26525g(error, "error");
        String unused = WebViewHolderImpl.TAG;
        this.this$0.notifyListeners(new C5863F5(error, 11));
    }

    @JavascriptInterface
    public final void onSessionEvent(String event) {
        C19981l.m26525g(event, "event");
        String unused = WebViewHolderImpl.TAG;
        this.this$0.notifyListeners(new C8037k(event, 8));
    }

    @JavascriptInterface
    public final void onSessionMessage(String participantId, String message) {
        C19981l.m26525g(participantId, "participantId");
        C19981l.m26525g(message, "message");
        String unused = WebViewHolderImpl.TAG;
        this.this$0.notifyListeners(new C10828J1(participantId, 2, message));
    }
}
