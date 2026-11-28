package com.apple.android.svgroupactivities.impl.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\fB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage;", "", "type", "Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;", "message", "", "<init>", "(Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;Ljava/lang/String;)V", "getType", "()Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;", "getMessage", "()Ljava/lang/String;", "Type", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewMessage {
    private final java.lang.String message;
    private final com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type type;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "PageLoadComplete", "PageLoadError", "SessionMessage", "SessionEvent", "SessionError", "SV_GroupActivities_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Type extends java.lang.Enum<com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type[] $VALUES = null;
        public static final com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type PageLoadComplete = null;
        public static final com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type PageLoadError = null;
        public static final com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type SessionError = null;
        public static final com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type SessionEvent = null;
        public static final com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type SessionMessage = null;
        private final int type;

        private static final /* synthetic */ com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type[] $values() {
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r0 = com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.PageLoadComplete
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r1 = com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.PageLoadError
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r2 = com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.SessionMessage
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r3 = com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.SessionEvent
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r4 = com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.SessionError
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type[] r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type
                java.lang.String r1 = "PageLoadComplete"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.PageLoadComplete = r0
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type
                java.lang.String r1 = "PageLoadError"
                r2 = 2
                r0.<init>(r1, r3, r2)
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.PageLoadError = r0
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type
                java.lang.String r1 = "SessionMessage"
                r3 = 3
                r0.<init>(r1, r2, r3)
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.SessionMessage = r0
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type
                java.lang.String r1 = "SessionEvent"
                r2 = 4
                r0.<init>(r1, r3, r2)
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.SessionEvent = r0
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r0 = new com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type
                java.lang.String r1 = "SessionError"
                r3 = 5
                r0.<init>(r1, r2, r3)
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.SessionError = r0
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type[] r0 = $values()
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.$ENTRIES = r0
                return
        }

        private Type(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static p169hi.a<com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type> getEntries() {
                hi.a r0 = com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.$ENTRIES
                return r0
        }

        public static com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type> r0 = com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r1 = (com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type[] values() {
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type[] r0 = com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type[] r0 = (com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type[]) r0
                return r0
        }

        public final int getType() {
                r0 = this;
                int r0 = r0.type
                return r0
        }
    }

    public WebViewMessage(com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.type = r2
            r1.message = r3
            return
    }

    public /* synthetic */ WebViewMessage(com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type r1, java.lang.String r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final com.apple.android.svgroupactivities.impl.webview.WebViewMessage.Type getType() {
            r0 = this;
            com.apple.android.svgroupactivities.impl.webview.WebViewMessage$Type r0 = r0.type
            return r0
    }
}
