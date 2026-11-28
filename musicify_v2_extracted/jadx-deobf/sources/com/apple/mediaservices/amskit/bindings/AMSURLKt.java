package com.apple.mediaservices.amskit.bindings;

import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m26487d2 = {"toAMSURL", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "Ljava/net/URL;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSURLKt {
    public static final AMSURL toAMSURL(URL url) {
        C19981l.m26525g(url, "<this>");
        AMSURL.Companion companion = AMSURL.INSTANCE;
        String string = url.toString();
        C19981l.m26524f(string, "toString(...)");
        AMSURL orThrow = companion.parse(string).toExpected().getOrThrow();
        C19981l.m26524f(orThrow, "getOrThrow(...)");
        return orThrow;
    }
}
