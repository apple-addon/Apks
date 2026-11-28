package com.apple.mediaservices.amskit.bindings.accounts;

import com.apple.mediaservices.amskit.accounts.Cookie;
import com.apple.mediaservices.amskit.bindings.Chrono;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0000¨\u0006\u0004"}, m26487d2 = {"toJavaCookie", "Lcom/apple/mediaservices/amskit/accounts/Cookie;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "toHTTPCookieImpl", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPCookieImplKt {
    public static final HTTPCookieImpl toHTTPCookieImpl(Cookie cookie) {
        C19981l.m26525g(cookie, "<this>");
        HTTPCookieImpl hTTPCookieImplMake = HTTPCookieImpl.INSTANCE.make(cookie.getName(), cookie.getValue(), cookie.getDomain(), cookie.getPath());
        hTTPCookieImplMake.setIsSessionOnly(cookie.isSessionOnly());
        hTTPCookieImplMake.setIsSecureOnly(cookie.isSecureOnly());
        Long expirationTimePoint = cookie.getExpirationTimePoint();
        if (expirationTimePoint == null) {
            hTTPCookieImplMake.setExpirationTimePoint(new Chrono.TimePoint.Optional(null));
            return hTTPCookieImplMake;
        }
        long jLongValue = expirationTimePoint.longValue();
        Chrono.TimePoint.Companion companion = Chrono.TimePoint.INSTANCE;
        hTTPCookieImplMake.setExpirationTimePoint(companion.toOptional$AMSKit_fullRelease(companion.fromSeconds(jLongValue)));
        return hTTPCookieImplMake;
    }

    public static final Cookie toJavaCookie(HTTPCookieImpl hTTPCookieImpl) {
        C19981l.m26525g(hTTPCookieImpl, "<this>");
        String domain = hTTPCookieImpl.getDomain();
        Chrono.TimePoint timePoint = hTTPCookieImpl.getExpirationTimePoint().get();
        return new Cookie(hTTPCookieImpl.getName(), hTTPCookieImpl.getValue(), domain, hTTPCookieImpl.getPath(), timePoint != null ? Long.valueOf(timePoint.toSeconds()) : null, hTTPCookieImpl.getIsSecureOnly(), hTTPCookieImpl.getIsSessionOnly());
    }
}
