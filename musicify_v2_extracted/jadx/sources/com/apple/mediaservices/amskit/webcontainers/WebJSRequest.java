package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;", "logKey", "", "getLogKey", "()Ljava/lang/String;", "options", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getOptions", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "service", "getService", "toJson", "", "getToJson", "()[B", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebJSRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.WebJSRequest internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "service", "", "options", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "logKey", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public static /* synthetic */ WebJSRequest make$default(Companion companion, String str, AMSAnyMap aMSAnyMap, String str2, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            return companion.make(str, aMSAnyMap, str2);
        }

        public final WebJSRequest make(String service, AMSAnyMap options, String logKey) {
            kotlin.jvm.internal.l.g(service, "service");
            kotlin.jvm.internal.l.g(options, "options");
            com.apple.mediaservices.amskit.bindings.WebJSRequest webJSRequestMake = com.apple.mediaservices.amskit.bindings.WebJSRequest.make(service, options.getInternal(), logKey);
            kotlin.jvm.internal.l.d(webJSRequestMake);
            return new WebJSRequest(webJSRequestMake);
        }

        private Companion() {
        }
    }

    public WebJSRequest(com.apple.mediaservices.amskit.bindings.WebJSRequest internal) {
        kotlin.jvm.internal.l.g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebJSRequest getInternal() {
        return this.internal;
    }

    public final String getLogKey() {
        return this.internal.getLogKey();
    }

    public final AMSAnyMap getOptions() {
        return this.internal.getOptions().wrap();
    }

    public final String getService() {
        return BytePointerUtilsKt.stringOrEmpty(this.internal.getService());
    }

    public final byte[] getToJson() {
        return this.internal.toJson().getData();
    }
}
