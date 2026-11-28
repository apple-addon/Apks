.class public final Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\u0008\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0006H\u0087 J\t\u0010\u0007\u001a\u00020\u0008H\u0087 J\t\u0010\t\u001a\u00020\nH\u0087 J\t\u0010\u000b\u001a\u00020\u000cH\u0087 J\t\u0010\r\u001a\u00020\u000eH\u0087 J\t\u0010\u000f\u001a\u00020\u000eH\u0087 J\t\u0010\u0010\u001a\u00020\u000eH\u0087 J\t\u0010\u0011\u001a\u00020\u000eH\u0087 J\t\u0010\u0012\u001a\u00020\u0013H\u0087 J\t\u0010\u0014\u001a\u00020\u0015H\u0087 J\t\u0010\u0016\u001a\u00020\u0017H\u0087 \u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "pointer",
        "<init>",
        "(Lorg/bytedeco/javacpp/Pointer;)V",
        "getBody",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
        "getHeaders",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "getStatusCode",
        "",
        "getURL",
        "",
        "getIsStatusCodeRedirect",
        "",
        "getIsStatusCodeSuccessful",
        "getIsStatusCodeClientError",
        "getIsStatusCodeServerError",
        "getDecodedBody",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;",
        "getDecodedObject",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedAnyMapReferenceWrapper;",
        "getMetrics",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->Companion:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public synthetic constructor <init>(Lorg/bytedeco/javacpp/Pointer;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public static final native make(Lcom/apple/mediaservices/amskit/bindings/AMSURL;SLcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # S
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::HTTPResponse::StatusCode"
            }
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "::std::make_shared<AMSCore::HTTPResponse>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public final native getBody()Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getDecodedBody()Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/ExpectedAnyMapReferenceWrapper;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getHeaders()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public final native getIsStatusCodeClientError()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getIsStatusCodeRedirect()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getIsStatusCodeServerError()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getIsStatusCodeSuccessful()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getMetrics()Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public final native getStatusCode()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getURL().getStringRepresentation"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method
