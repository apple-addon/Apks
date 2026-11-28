package com.apple.mediaservices.amskit.bindings.accounts;

import com.apple.mediaservices.amskit.bindings.Chrono;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.UniquePtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Accounts/PersistentHTTPCookieProvider.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0086 J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0086 J\t\u0010\n\u001a\u00020\u0007H\u0086 J\t\u0010\u000b\u001a\u00020\u0007H\u0086 J\t\u0010\f\u001a\u00020\u0005H\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 J\t\u0010\u000e\u001a\u00020\u0005H\u0087 J\t\u0010\u000f\u001a\u00020\u0010H\u0087 J\u0013\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u0010H\u0086 J\u0013\u0010\u0014\u001a\u00020\u00122\b\b\u0001\u0010\u0015\u001a\u00020\u0005H\u0086 J\u0011\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0007H\u0086 J\u0011\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0086 J\u0013\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010\u001b\u001a\u00020\u0005H\u0086 J\u0013\u0010\u001c\u001a\u00020\u00122\b\b\u0001\u0010\u001d\u001a\u00020\u0005H\u0086 J\u0013\u0010\u001e\u001a\u00020\u00122\b\b\u0001\u0010\u001f\u001a\u00020\u0005H\u0086 ¨\u0006!"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getDomain", "", "getIsExpired", "", "now", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "getIsSecureOnly", "getIsSessionOnly", "getName", "getPath", "getValue", "getExpirationTimePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "setExpirationTimePoint", "", "expiration", "setDomain", "domain", "setIsSecureOnly", "isSecureOnly", "setIsSessionOnly", "isSessionOnly", "setName", "name", "setPath", "path", "setValue", "value", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"HTTPCookie"})
public final class HTTPCookieImpl extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u0007H\u0087 J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0007H\u0087 ¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "name", "", "value", "domain", "path", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @UniquePtr
        public final HTTPCookieImpl make(@StdString String name, @StdString String value, @StdString String domain) {
            return HTTPCookieImpl.make(name, value, domain);
        }

        private Companion() {
        }

        @UniquePtr
        public final HTTPCookieImpl make(@StdString String name, @StdString String value, @StdString String domain, @StdString String path) {
            return HTTPCookieImpl.make(name, value, domain, path);
        }
    }

    @UniquePtr
    public static final native HTTPCookieImpl make(@StdString String str, @StdString String str2, @StdString String str3);

    @UniquePtr
    public static final native HTTPCookieImpl make(@StdString String str, @StdString String str2, @StdString String str3, @StdString String str4);

    @StdString
    public final native String getDomain();

    @ByVal
    public final native Chrono.TimePoint.Optional getExpirationTimePoint();

    public final native boolean getIsExpired();

    public final native boolean getIsExpired(@ByVal Chrono.TimePoint now);

    public final native boolean getIsSecureOnly();

    public final native boolean getIsSessionOnly();

    @StdString
    public final native String getName();

    @StdString
    public final native String getPath();

    @StdString
    public final native String getValue();

    public final native void setDomain(@ByRef String domain);

    public final native void setExpirationTimePoint(@ByVal Chrono.TimePoint.Optional expiration);

    public final native void setIsSecureOnly(boolean isSecureOnly);

    public final native void setIsSessionOnly(boolean isSessionOnly);

    public final native void setName(@StdString String name);

    public final native void setPath(@StdString String path);

    public final native void setValue(@StdString String value);
}
