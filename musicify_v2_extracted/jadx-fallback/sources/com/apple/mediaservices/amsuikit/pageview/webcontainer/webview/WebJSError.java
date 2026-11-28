package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u0000 52\u00020\u0001:\u000265B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0012J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010\"JL\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0012J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u001dJ\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u0012\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b0\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b1\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b2\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\"¨\u00067"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "", "", "type", "", "code", "domain", "title", "message", "Lgk/y;", "userInfo", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/y;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/y;Lfk/k0;)V", "component1", "()Ljava/lang/String;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;Lek/b;Ldk/e;)V", "write$Self", "component2", "()I", "component3", "component4", "component5", "component6", "()Lgk/y;", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/y;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType$annotations", "()V", "I", "getCode", "getDomain", "getTitle", "getMessage", "Lgk/y;", "getUserInfo", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@android.annotation.SuppressLint({"UnsafeOptInUsageError"})
@p044bk.h
public final class WebJSError {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError.Companion Companion = null;
    private final int code;
    private final java.lang.String domain;
    private final java.lang.String message;
    private final java.lang.String title;
    private final java.lang.String type;
    private final gk.y userInfo;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError> serializer() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError.Companion = r0
            r0 = 8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError.$stable = r0
            return
    }

    public /* synthetic */ WebJSError(int r2, java.lang.String r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, gk.y r8, fk.k0 r9) {
            r1 = this;
            r9 = r2 & 62
            r0 = 62
            if (r0 != r9) goto L1f
            r1.<init>()
            r2 = r2 & 1
            if (r2 != 0) goto L12
            java.lang.String r2 = "Error"
            r1.type = r2
            goto L14
        L12:
            r1.type = r3
        L14:
            r1.code = r4
            r1.domain = r5
            r1.title = r6
            r1.message = r7
            r1.userInfo = r8
            return
        L1f:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public WebJSError(java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, gk.y r7) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "domain"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "userInfo"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.type = r2
            r1.code = r3
            r1.domain = r4
            r1.title = r5
            r1.message = r6
            r1.userInfo = r7
            return
    }

    public /* synthetic */ WebJSError(java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, gk.y r6, int r7, kotlin.jvm.internal.C5263g r8) {
            r0 = this;
            r7 = r7 & 1
            if (r7 == 0) goto L6
            java.lang.String r1 = "Error"
        L6:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return
    }

    private final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r0, java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, gk.y r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r1 = r0.type
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lc
            int r2 = r0.code
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L12
            java.lang.String r3 = r0.domain
        L12:
            r8 = r7 & 8
            if (r8 == 0) goto L18
            java.lang.String r4 = r0.title
        L18:
            r8 = r7 & 16
            if (r8 == 0) goto L1e
            java.lang.String r5 = r0.message
        L1e:
            r7 = r7 & 32
            if (r7 == 0) goto L24
            gk.y r6 = r0.userInfo
        L24:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r0 = r2.copy(r3, r4, r5, r6, r7, r8)
            return r0
    }

    private static /* synthetic */ void getType$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$AMSUIKit_release(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r2, ek.b r3, p088dk.e r4) {
            java.lang.String r0 = r2.type
            r1 = 0
            r3.w0(r4, r1, r0)
            r0 = 1
            int r1 = r2.code
            r3.Y(r0, r1, r4)
            r0 = 2
            java.lang.String r1 = r2.domain
            r3.w0(r4, r0, r1)
            r0 = 3
            java.lang.String r1 = r2.title
            r3.w0(r4, r0, r1)
            r0 = 4
            java.lang.String r1 = r2.message
            r3.w0(r4, r0, r1)
            gk.A r0 = gk.A.f58892a
            gk.y r2 = r2.userInfo
            r1 = 5
            r3.v(r4, r1, r0, r2)
            return
    }

    public final int component2() {
            r0 = this;
            int r0 = r0.code
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.domain
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final gk.y component6() {
            r0 = this;
            gk.y r0 = r0.userInfo
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError copy(java.lang.String r8, int r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, gk.y r13) {
            r7 = this;
            java.lang.String r7 = "type"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r7 = "domain"
            kotlin.jvm.internal.l.g(r10, r7)
            java.lang.String r7 = "title"
            kotlin.jvm.internal.l.g(r11, r7)
            java.lang.String r7 = "message"
            kotlin.jvm.internal.l.g(r12, r7)
            java.lang.String r7 = "userInfo"
            kotlin.jvm.internal.l.g(r13, r7)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError) r5
            java.lang.String r1 = r4.type
            java.lang.String r3 = r5.type
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.code
            int r3 = r5.code
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r4.domain
            java.lang.String r3 = r5.domain
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.String r1 = r4.title
            java.lang.String r3 = r5.title
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            java.lang.String r1 = r4.message
            java.lang.String r3 = r5.message
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            gk.y r4 = r4.userInfo
            gk.y r5 = r5.userInfo
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4a
            return r2
        L4a:
            return r0
    }

    public final int getCode() {
            r0 = this;
            int r0 = r0.code
            return r0
    }

    public final java.lang.String getDomain() {
            r0 = this;
            java.lang.String r0 = r0.domain
            return r0
    }

    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final gk.y getUserInfo() {
            r0 = this;
            gk.y r0 = r0.userInfo
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.type
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.code
            int r0 = I.W.a(r2, r0, r1)
            java.lang.String r2 = r3.domain
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.title
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.message
            int r0 = J3.C.a(r0, r1, r2)
            gk.y r3 = r3.userInfo
            java.util.Map<java.lang.String, gk.l> r3 = r3.f58943a
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WebJSError(type="
            r0.<init>(r1)
            java.lang.String r1 = r2.type
            r0.append(r1)
            java.lang.String r1 = ", code="
            r0.append(r1)
            int r1 = r2.code
            r0.append(r1)
            java.lang.String r1 = ", domain="
            r0.append(r1)
            java.lang.String r1 = r2.domain
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.title
            r0.append(r1)
            java.lang.String r1 = ", message="
            r0.append(r1)
            java.lang.String r1 = r2.message
            r0.append(r1)
            java.lang.String r1 = ", userInfo="
            r0.append(r1)
            gk.y r2 = r2.userInfo
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
