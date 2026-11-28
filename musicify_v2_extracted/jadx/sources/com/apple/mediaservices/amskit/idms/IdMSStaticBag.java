package com.apple.mediaservices.amskit.idms;

import I.X0;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;", "getURL", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Ljava/net/URL;", "bagKey", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdMSStaticBag {
    private final com.apple.mediaservices.amskit.bindings.IdMSStaticBag internal;

    public IdMSStaticBag(com.apple.mediaservices.amskit.bindings.IdMSStaticBag internal) {
        l.g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.IdMSStaticBag getInternal() {
        return this.internal;
    }

    public final Expected<URL> getURL(String bagKey) {
        l.g(bagKey, "bagKey");
        return ExpectedKt.map(this.internal.getURL(bagKey).toExpected(), new X0(3));
    }
}
