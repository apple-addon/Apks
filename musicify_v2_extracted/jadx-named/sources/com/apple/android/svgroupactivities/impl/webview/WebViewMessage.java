package com.apple.android.svgroupactivities.impl.webview;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\fB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage;", "", "type", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;", "message", "", "<init>", "(Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;Ljava/lang/String;)V", "getType", "()Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;", "getMessage", "()Ljava/lang/String;", "Type", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebViewMessage {
    private final String message;
    private final Type type;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "PageLoadComplete", "PageLoadError", "SessionMessage", "SessionEvent", "SessionError", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Type {
        PageLoadComplete(1),
        PageLoadError(2),
        SessionMessage(3),
        SessionEvent(4),
        SessionError(5);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int type;

        Type(int i10) {
            this.type = i10;
        }

        public static InterfaceC18961a<Type> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }
    }

    public WebViewMessage(Type type, String str) {
        C19981l.m26525g(type, "type");
        this.type = type;
        this.message = str;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Type getType() {
        return this.type;
    }

    public /* synthetic */ WebViewMessage(Type type, String str, int i10, C19976g c19976g) {
        this(type, (i10 & 2) != 0 ? null : str);
    }
}
