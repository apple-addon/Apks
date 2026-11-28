.class public final Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\u0008\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\u000bH\u0087 J\t\u0010\u000c\u001a\u00020\rH\u0087 \u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "getURL",
        "Lcom/apple/mediaservices/amskit/bindings/AMSURL;",
        "getBody",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
        "getHeaders",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "getMethod",
        "",
        "getUseOnlyCacheData",
        "",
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
        "AMSKit/Core/URL Handling/HTTPResponse.hpp"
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
    return-void
.end method


# virtual methods
.method public final native getBody()Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getHeaders()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getMethod()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "int"
        }
    .end annotation
.end method

.method public final native getURL()Lcom/apple/mediaservices/amskit/bindings/AMSURL;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getUseOnlyCacheData()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
