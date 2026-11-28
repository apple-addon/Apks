.class public abstract Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;,
        Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008!\u0018\u00002\u00020\u0001:\u0002\r\u000eB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\t\u0010\u0006\u001a\u00020\u0005H\u0083 J\u001c\u0010\u0007\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000bH%J\u0008\u0010\u000c\u001a\u00020\u0005H$\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "init",
        "submitRequest",
        "httpResponse",
        "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;",
        "callback",
        "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;",
        "shutdown",
        "Callback",
        "HTTPRequest",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Android/library/src/main/cpp/AndroidHTTPProvider.hpp"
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;->allocate()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;->init()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final native allocate()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIAndroidHTTPProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method private final native init()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method


# virtual methods
.method public abstract shutdown()V
.end method

.method public abstract submitRequest(Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method
