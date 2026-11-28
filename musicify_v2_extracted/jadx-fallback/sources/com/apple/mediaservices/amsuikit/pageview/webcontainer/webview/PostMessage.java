package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u0000 *2\u00020\u0001:\u0002+*B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bB/\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0018R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u001a¨\u0006,"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;", "", "", "command", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "data", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "copy", "(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCommand", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "getData", "getData$annotations", "()V", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@android.annotation.SuppressLint({"UnsafeOptInUsageError"})
@p044bk.h
public final class PostMessage {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage.Companion Companion = null;
    private final java.lang.String command;
    private final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject data;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage> serializer() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage$$serializer r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage.Companion = r0
            return
    }

    public /* synthetic */ PostMessage(int r2, java.lang.String r3, com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r4, fk.k0 r5) {
            r1 = this;
            r5 = r2 & 3
            r0 = 3
            if (r0 != r5) goto Ld
            r1.<init>()
            r1.command = r3
            r1.data = r4
            return
        Ld:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage$$serializer r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public PostMessage(java.lang.String r2, com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r3) {
            r1 = this;
            java.lang.String r0 = "command"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.command = r2
            r1.data = r3
            return
    }

    public PostMessage(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "command"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue
            r0.<init>(r3)
            r1.<init>(r2, r0)
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage r0, java.lang.String r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.command
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r2 = r0.data
        Lc:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage r0 = r0.copy(r1, r2)
            return r0
    }

    @p044bk.h(with = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer.class)
    public static /* synthetic */ void getData$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$AMSUIKit_release(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage r2, ek.b r3, p088dk.e r4) {
            java.lang.String r0 = r2.command
            r1 = 0
            r3.w0(r4, r1, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer.INSTANCE
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r2 = r2.data
            r1 = 1
            r3.v(r4, r1, r0, r2)
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.command
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject component2() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r0 = r0.data
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage copy(java.lang.String r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r2) {
            r0 = this;
            java.lang.String r0 = "command"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage) r5
            java.lang.String r1 = r4.command
            java.lang.String r3 = r5.command
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r4 = r4.data
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r5 = r5.data
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getCommand() {
            r0 = this;
            java.lang.String r0 = r0.command
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject getData() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r0 = r0.data
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.command
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r1 = r1.data
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PostMessage(command="
            r0.<init>(r1)
            java.lang.String r1 = r2.command
            r0.append(r1)
            java.lang.String r1 = ", data="
            r0.append(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r2 = r2.data
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
