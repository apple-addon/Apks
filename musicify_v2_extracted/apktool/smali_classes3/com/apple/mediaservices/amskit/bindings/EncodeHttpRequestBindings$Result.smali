.class public final Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Result"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\u0008\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\u000bH\u0087 J\t\u0010\u000c\u001a\u00020\u0007H\u0087 \u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "getURL",
        "",
        "getMethod",
        "",
        "getHeaders",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "getBody",
        "Lorg/bytedeco/javacpp/BytePointer;",
        "getBodySize",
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
    value = "AMSCore::EncodeHTTPRequestTask"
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
.method public final native getBody()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "signed char *"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getRequest()->getBody().data"
        }
    .end annotation
.end method

.method public final native getBodySize()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getRequest()->getBody().size"
        }
    .end annotation
.end method

.method public final native getHeaders()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getRequest()->getHeaders"
        }
    .end annotation
.end method

.method public final native getMethod()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "int"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getRequest()->getMethod"
        }
    .end annotation
.end method

.method public final native getURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getRequest()->getURL().getStringRepresentation"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method
