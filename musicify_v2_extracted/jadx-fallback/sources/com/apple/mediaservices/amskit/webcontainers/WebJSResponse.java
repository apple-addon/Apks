package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "", "Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;)V", "Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;", "LHj/a;", "getDuration-UwyO8pc", "()J", "duration", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getBody", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "body", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "getRequest", "()Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "request", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebJSResponse {
    public static final com.apple.mediaservices.amskit.webcontainers.WebJSResponse.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.WebJSResponse internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "request", "", "body", "LHj/a;", "duration", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "make-SxA4cEA", "(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;[BJ)Lcom/apple/mediaservices/amskit/bindings/Expected;", "make", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebJSResponse a(com.apple.mediaservices.amskit.bindings.WebJSResponse r0) {
                com.apple.mediaservices.amskit.webcontainers.WebJSResponse r0 = make_SxA4cEA$lambda$0(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.webcontainers.WebJSResponse make_SxA4cEA$lambda$0(com.apple.mediaservices.amskit.bindings.WebJSResponse r1) {
                com.apple.mediaservices.amskit.webcontainers.WebJSResponse r0 = new com.apple.mediaservices.amskit.webcontainers.WebJSResponse
                kotlin.jvm.internal.l.d(r1)
                r0.<init>(r1)
                return r0
        }

        /* JADX INFO: renamed from: make-SxA4cEA, reason: not valid java name */
        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.WebJSResponse> m368makeSxA4cEA(com.apple.mediaservices.amskit.webcontainers.WebJSRequest r1, byte[] r2, long r3) {
                r0 = this;
                java.lang.String r0 = "request"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.WebJSRequest r0 = r1.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.DataBuffer r1 = new com.apple.mediaservices.amskit.bindings.DataBuffer
                r1.<init>(r2)
                com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r2 = new com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds
                long r3 = Hj.a.n(r3)
                r2.<init>(r3)
                com.apple.mediaservices.amskit.bindings.ExpectedWebJSResponse r0 = com.apple.mediaservices.amskit.bindings.WebJSResponse.make(r0, r1, r2)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r0.toExpected()
                O4.x r1 = new O4.x
                r2 = 9
                r1.<init>(r2)
                com.apple.mediaservices.amskit.bindings.Expected r0 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r0, r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.WebJSResponse$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.WebJSResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.WebJSResponse.Companion = r0
            return
    }

    public WebJSResponse(com.apple.mediaservices.amskit.bindings.WebJSResponse r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getBody() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebJSResponse r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getBody()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    /* JADX INFO: renamed from: getDuration-UwyO8pc, reason: not valid java name */
    public final long m367getDurationUwyO8pc() {
            r2 = this;
            int r0 = Hj.a.f6551d
            com.apple.mediaservices.amskit.bindings.WebJSResponse r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.Chrono$Milliseconds r2 = r2.getDuration()
            long r0 = r2.count()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.WebJSResponse getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebJSResponse r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.WebJSRequest getRequest() {
            r2 = this;
            com.apple.mediaservices.amskit.webcontainers.WebJSRequest r0 = new com.apple.mediaservices.amskit.webcontainers.WebJSRequest
            com.apple.mediaservices.amskit.bindings.WebJSResponse r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.WebJSRequest r2 = r2.getRequest()
            java.lang.String r1 = "getRequest(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }
}
