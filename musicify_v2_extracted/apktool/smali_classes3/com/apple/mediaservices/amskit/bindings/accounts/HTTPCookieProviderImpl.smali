.class public Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0011\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\u0013\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0097 J\u0013\u0010\n\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u000cH\u0097 J\t\u0010\r\u001a\u00020\u0007H\u0097 J\t\u0010\u000e\u001a\u00020\u000fH\u0097 J\u0013\u0010\u0010\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0087 J\u0013\u0010\u0011\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u000cH\u0097 J\t\u0010\u0012\u001a\u00020\u0007H\u0097 J\t\u0010\u0013\u001a\u00020\u000fH\u0087 \u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "addCookieVirtual",
        "Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "cookie",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;",
        "addCookiesVirtual",
        "cookies",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;",
        "clearVirtual",
        "getCookiesVirtual",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;",
        "addCookie",
        "addCookies",
        "clear",
        "getCookies",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "IHTTPCookieProvider"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/URL Handling/Cookies/HTTPCookieProvider.hpp"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final native allocate()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIHTTPCookieProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public final native addCookie(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::unique_ptr<AMSCore::HTTPCookie>",
                "std::unique_ptr<AMSCore::HTTPCookie>&&"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public native addCookieVirtual(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::unique_ptr<AMSCore::HTTPCookie>",
                "std::unique_ptr<AMSCore::HTTPCookie>&&"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "addCookie"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native addCookies(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::vector<std::unique_ptr<AMSCore::HTTPCookie>>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public native addCookiesVirtual(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::vector<std::unique_ptr<AMSCore::HTTPCookie>>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "addCookies"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        subclasses = false
        value = true
    .end annotation
.end method

.method public native clear()Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public native clearVirtual()Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "clear"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        subclasses = false
        value = true
    .end annotation
.end method

.method public final native getCookies()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public native getCookiesVirtual()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getCookies"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        subclasses = false
        value = true
    .end annotation
.end method
