package com.apple.mediaservices.amskit.webcontainers;

import Gj.C1149a;
import O4.C1813x;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "", "Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;)V", "Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;", "LHj/a;", "getDuration-UwyO8pc", "()J", "duration", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getBody", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", TtmlNode.TAG_BODY, "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "getRequest", "()Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "request", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebJSResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.WebJSResponse internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "request", "", TtmlNode.TAG_BODY, "LHj/a;", "duration", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "make-SxA4cEA", "(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;[BJ)Lcom/apple/mediaservices/amskit/bindings/Expected;", "make", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WebJSResponse make_SxA4cEA$lambda$0(com.apple.mediaservices.amskit.bindings.WebJSResponse webJSResponse) {
            kotlin.jvm.internal.l.d(webJSResponse);
            return new WebJSResponse(webJSResponse);
        }

        /* JADX INFO: renamed from: make-SxA4cEA, reason: not valid java name */
        public final Expected<WebJSResponse> m368makeSxA4cEA(WebJSRequest request, byte[] body, long duration) {
            kotlin.jvm.internal.l.g(request, "request");
            kotlin.jvm.internal.l.g(body, "body");
            return ExpectedKt.map(com.apple.mediaservices.amskit.bindings.WebJSResponse.make(request.getInternal(), new DataBuffer(body), new Chrono.Milliseconds(Hj.a.n(duration))).toExpected(), new C1813x(9));
        }

        private Companion() {
        }
    }

    public WebJSResponse(com.apple.mediaservices.amskit.bindings.WebJSResponse internal) {
        kotlin.jvm.internal.l.g(internal, "internal");
        this.internal = internal;
    }

    public final AMSAnyMap getBody() {
        return this.internal.getBody().wrap();
    }

    /* JADX INFO: renamed from: getDuration-UwyO8pc, reason: not valid java name */
    public final long m367getDurationUwyO8pc() {
        int i10 = Hj.a.f6551d;
        return C1149a.v(this.internal.getDuration().count(), Hj.c.MILLISECONDS);
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebJSResponse getInternal() {
        return this.internal;
    }

    public final WebJSRequest getRequest() {
        com.apple.mediaservices.amskit.bindings.WebJSRequest request = this.internal.getRequest();
        kotlin.jvm.internal.l.f(request, "getRequest(...)");
        return new WebJSRequest(request);
    }
}
