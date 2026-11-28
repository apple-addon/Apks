package com.apple.mediaservices.amskit.bindings;

import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toAMSURL", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "Ljava/net/URL;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSURLKt {
    public static final AMSURL toAMSURL(URL url) {
        l.g(url, "<this>");
        AMSURL.Companion companion = AMSURL.INSTANCE;
        String string = url.toString();
        l.f(string, "toString(...)");
        AMSURL orThrow = companion.parse(string).toExpected().getOrThrow();
        l.f(orThrow, "getOrThrow(...)");
        return orThrow;
    }
}
