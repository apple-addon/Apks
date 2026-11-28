package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0000¨\u0006\u0004"}, d2 = {"toJavaCookie", "Lcom/apple/mediaservices/amskit/accounts/Cookie;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "toHTTPCookieImpl", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HTTPCookieImplKt {
    public static final com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl toHTTPCookieImpl(com.apple.mediaservices.amskit.accounts.Cookie r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl$Companion r0 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl.Companion
            java.lang.String r1 = r5.getName()
            java.lang.String r2 = r5.getValue()
            java.lang.String r3 = r5.getDomain()
            java.lang.String r4 = r5.getPath()
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r0 = r0.make(r1, r2, r3, r4)
            boolean r1 = r5.isSessionOnly()
            r0.setIsSessionOnly(r1)
            boolean r1 = r5.isSecureOnly()
            r0.setIsSecureOnly(r1)
            java.lang.Long r5 = r5.getExpirationTimePoint()
            if (r5 == 0) goto L41
            long r1 = r5.longValue()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r5 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r1 = r5.fromSeconds(r1)
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r5 = r5.toOptional$AMSKit_fullRelease(r1)
            r0.setExpirationTimePoint(r5)
            return r0
        L41:
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r5 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional
            r1 = 0
            r5.<init>(r1)
            r0.setExpirationTimePoint(r5)
            return r0
    }

    public static final com.apple.mediaservices.amskit.accounts.Cookie toJavaCookie(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r4 = r9.getDomain()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r0 = r9.getExpirationTimePoint()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r0 = r0.get()
            if (r0 == 0) goto L1d
            long r0 = r0.toSeconds()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L1b:
            r6 = r0
            goto L1f
        L1d:
            r0 = 0
            goto L1b
        L1f:
            boolean r7 = r9.getIsSecureOnly()
            boolean r8 = r9.getIsSessionOnly()
            java.lang.String r2 = r9.getName()
            java.lang.String r5 = r9.getPath()
            java.lang.String r3 = r9.getValue()
            com.apple.mediaservices.amskit.accounts.Cookie r1 = new com.apple.mediaservices.amskit.accounts.Cookie
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
    }
}
