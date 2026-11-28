package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Accounts/PersistentHTTPCookieProvider.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0086 J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0086 J\t\u0010\n\u001a\u00020\u0007H\u0086 J\t\u0010\u000b\u001a\u00020\u0007H\u0086 J\t\u0010\f\u001a\u00020\u0005H\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 J\t\u0010\u000e\u001a\u00020\u0005H\u0087 J\t\u0010\u000f\u001a\u00020\u0010H\u0087 J\u0013\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u0010H\u0086 J\u0013\u0010\u0014\u001a\u00020\u00122\b\b\u0001\u0010\u0015\u001a\u00020\u0005H\u0086 J\u0011\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0007H\u0086 J\u0011\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0086 J\u0013\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010\u001b\u001a\u00020\u0005H\u0086 J\u0013\u0010\u001c\u001a\u00020\u00122\b\b\u0001\u0010\u001d\u001a\u00020\u0005H\u0086 J\u0013\u0010\u001e\u001a\u00020\u00122\b\b\u0001\u0010\u001f\u001a\u00020\u0005H\u0086 ¨\u0006!"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getDomain", "", "getIsExpired", "", "now", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "getIsSecureOnly", "getIsSessionOnly", "getName", "getPath", "getValue", "getExpirationTimePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "setExpirationTimePoint", "", "expiration", "setDomain", "domain", "setIsSecureOnly", "isSecureOnly", "setIsSessionOnly", "isSessionOnly", "setName", "name", "setPath", "path", "setValue", "value", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"HTTPCookie"})
public final class HTTPCookieImpl extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u0007H\u0087 J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0007H\u0087 ¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "name", "", "value", "domain", "path", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        @org.bytedeco.javacpp.annotation.UniquePtr
        public final com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r0 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl.make(r1, r2, r3)
                return r0
        }

        @org.bytedeco.javacpp.annotation.UniquePtr
        public final com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r0 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl.make(r1, r2, r3, r4)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl$Companion r0 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl.Companion = r0
            return
    }

    public HTTPCookieImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.UniquePtr
    public static final native com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

    @org.bytedeco.javacpp.annotation.UniquePtr
    public static final native com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3);

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getDomain();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional getExpirationTimePoint();

    public final native boolean getIsExpired();

    public final native boolean getIsExpired(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

    public final native boolean getIsSecureOnly();

    public final native boolean getIsSessionOnly();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getName();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getPath();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getValue();

    public final native void setDomain(@org.bytedeco.javacpp.annotation.ByRef java.lang.String r1);

    public final native void setExpirationTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    public final native void setIsSecureOnly(boolean r1);

    public final native void setIsSessionOnly(boolean r1);

    public final native void setName(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    public final native void setPath(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    public final native void setValue(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
}
