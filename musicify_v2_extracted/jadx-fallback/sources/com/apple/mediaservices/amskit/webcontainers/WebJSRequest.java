package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;", "logKey", "", "getLogKey", "()Ljava/lang/String;", "options", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getOptions", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "service", "getService", "toJson", "", "getToJson", "()[B", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebJSRequest {
    public static final com.apple.mediaservices.amskit.webcontainers.WebJSRequest.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.WebJSRequest internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "service", "", "options", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "logKey", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebJSRequest make$default(com.apple.mediaservices.amskit.webcontainers.WebJSRequest.Companion r0, java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, java.lang.String r3, int r4, java.lang.Object r5) {
                r4 = r4 & 4
                if (r4 == 0) goto L5
                r3 = 0
            L5:
                com.apple.mediaservices.amskit.webcontainers.WebJSRequest r0 = r0.make(r1, r2, r3)
                return r0
        }

        public final com.apple.mediaservices.amskit.webcontainers.WebJSRequest make(java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, java.lang.String r3) {
                r0 = this;
                java.lang.String r0 = "service"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "options"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.WebJSRequest r0 = com.apple.mediaservices.amskit.bindings.WebJSRequest.make(r1, r0, r3)
                com.apple.mediaservices.amskit.webcontainers.WebJSRequest r1 = new com.apple.mediaservices.amskit.webcontainers.WebJSRequest
                kotlin.jvm.internal.l.d(r0)
                r1.<init>(r0)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.WebJSRequest$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.WebJSRequest$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.WebJSRequest.Companion = r0
            return
    }

    public WebJSRequest(com.apple.mediaservices.amskit.bindings.WebJSRequest r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.bindings.WebJSRequest getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebJSRequest r0 = r0.internal
            return r0
    }

    public final java.lang.String getLogKey() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebJSRequest r0 = r0.internal
            java.lang.String r0 = r0.getLogKey()
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getOptions() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebJSRequest r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getOptions()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final java.lang.String getService() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebJSRequest r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getService()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final byte[] getToJson() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebJSRequest r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.DataBuffer r0 = r0.toJson()
            byte[] r0 = r0.getData()
            return r0
    }
}
