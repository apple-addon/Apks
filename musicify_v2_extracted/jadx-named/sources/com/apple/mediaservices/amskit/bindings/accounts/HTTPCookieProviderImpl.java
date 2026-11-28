package com.apple.mediaservices.amskit.bindings.accounts;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.UniquePtr;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/Cookies/HTTPCookieProvider.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0097 J\u0013\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0097 J\t\u0010\r\u001a\u00020\u0007H\u0097 J\t\u0010\u000e\u001a\u00020\u000fH\u0097 J\u0013\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 J\u0013\u0010\u0011\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0097 J\t\u0010\u0012\u001a\u00020\u0007H\u0097 J\t\u0010\u0013\u001a\u00020\u000fH\u0087 ¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "addCookieVirtual", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "cookie", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "addCookiesVirtual", AccountProperties.Cookies, "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;", "clearVirtual", "getCookiesVirtual", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;", "addCookie", "addCookies", "clear", "getCookies", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IHTTPCookieProvider"})
public class HTTPCookieProviderImpl extends Pointer {
    public HTTPCookieProviderImpl() {
        allocate();
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIHTTPCookieProvider>"})
    @SharedPtr
    private final native void allocate();

    @ByVal
    @StdMove
    public final native UnitTask addCookie(@ByRef(true) @Cast({"", "std::unique_ptr<AMSCore::HTTPCookie>", "std::unique_ptr<AMSCore::HTTPCookie>&&"}) @UniquePtr HTTPCookieImpl cookie);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove
    @Name({"addCookie"})
    public native UnitTask addCookieVirtual(@ByRef(true) @Cast({"", "std::unique_ptr<AMSCore::HTTPCookie>", "std::unique_ptr<AMSCore::HTTPCookie>&&"}) @UniquePtr HTTPCookieImpl cookie);

    @ByVal
    @StdMove
    public native UnitTask addCookies(@ByVal @Cast({"", "std::vector<std::unique_ptr<AMSCore::HTTPCookie>>"}) @StdMove HTTPCookieVector cookies);

    @ByVal
    @NoException(true)
    @Virtual(subclasses = false, value = true)
    @StdMove
    @Name({"addCookies"})
    public native UnitTask addCookiesVirtual(@ByVal @Cast({"", "std::vector<std::unique_ptr<AMSCore::HTTPCookie>>"}) @StdMove HTTPCookieVector cookies);

    @ByVal
    @StdMove
    public native UnitTask clear();

    @ByVal
    @NoException(true)
    @Virtual(subclasses = false, value = true)
    @StdMove
    @Name({"clear"})
    public native UnitTask clearVirtual();

    @ByVal
    @StdMove
    public final native HTTPCookieVectorTask getCookies();

    @ByVal
    @NoException(true)
    @Virtual(subclasses = false, value = true)
    @StdMove
    @Name({"getCookies"})
    public native HTTPCookieVectorTask getCookiesVirtual();
}
