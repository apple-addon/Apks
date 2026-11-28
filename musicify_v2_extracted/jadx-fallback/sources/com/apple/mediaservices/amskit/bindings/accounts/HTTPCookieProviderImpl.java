package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/Cookies/HTTPCookieProvider.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0097 J\u0013\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0097 J\t\u0010\r\u001a\u00020\u0007H\u0097 J\t\u0010\u000e\u001a\u00020\u000fH\u0097 J\u0013\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 J\u0013\u0010\u0011\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0097 J\t\u0010\u0012\u001a\u00020\u0007H\u0097 J\t\u0010\u0013\u001a\u00020\u000fH\u0087 ¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "addCookieVirtual", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "cookie", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "addCookiesVirtual", "cookies", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;", "clearVirtual", "getCookiesVirtual", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;", "addCookie", "addCookies", "clear", "getCookies", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IHTTPCookieProvider"})
public class HTTPCookieProviderImpl extends org.bytedeco.javacpp.Pointer {
    public HTTPCookieProviderImpl() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIHTTPCookieProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private final native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public final native com.apple.mediaservices.amskit.bindings.UnitTask addCookie(@org.bytedeco.javacpp.annotation.ByRef(true) @org.bytedeco.javacpp.annotation.Cast({"", "std::unique_ptr<AMSCore::HTTPCookie>", "std::unique_ptr<AMSCore::HTTPCookie>&&"}) @org.bytedeco.javacpp.annotation.UniquePtr com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Name({"addCookie"})
    public native com.apple.mediaservices.amskit.bindings.UnitTask addCookieVirtual(@org.bytedeco.javacpp.annotation.ByRef(true) @org.bytedeco.javacpp.annotation.Cast({"", "std::unique_ptr<AMSCore::HTTPCookie>", "std::unique_ptr<AMSCore::HTTPCookie>&&"}) @org.bytedeco.javacpp.annotation.UniquePtr com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask addCookies(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::vector<std::unique_ptr<AMSCore::HTTPCookie>>"}) @org.bytedeco.javacpp.annotation.StdMove com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(subclasses = false, value = true)
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Name({"addCookies"})
    public native com.apple.mediaservices.amskit.bindings.UnitTask addCookiesVirtual(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::vector<std::unique_ptr<AMSCore::HTTPCookie>>"}) @org.bytedeco.javacpp.annotation.StdMove com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask clear();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(subclasses = false, value = true)
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Name({"clear"})
    public native com.apple.mediaservices.amskit.bindings.UnitTask clearVirtual();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public final native com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask getCookies();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(subclasses = false, value = true)
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Name({"getCookies"})
    public native com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask getCookiesVirtual();
}
