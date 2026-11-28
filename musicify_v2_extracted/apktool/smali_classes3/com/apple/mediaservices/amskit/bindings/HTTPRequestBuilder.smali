.class public final Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\u0008\u0001\u0018\u00002\u00020\u0001B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0008J\u0013\u0010\t\u001a\u00020\n2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u0013\u0010\t\u001a\u00020\n2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0007H\u0082 J\t\u0010\u000b\u001a\u00020\u0007H\u0087 J\u0013\u0010\u000c\u001a\u00020\n2\u0008\u0008\u0001\u0010\r\u001a\u00020\u000eH\u0087 J\u001d\u0010\u000f\u001a\u00020\n2\u0008\u0008\u0001\u0010\u0010\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0012\u001a\u00020\u0013H\u0087 J\u0013\u0010\u000f\u001a\u00020\n2\u0008\u0008\u0001\u0010\u0010\u001a\u00020\u0014H\u0087 J\u001f\u0010\u0015\u001a\u00020\n2\u0008\u0008\u0001\u0010\u0016\u001a\u00020\u00172\n\u0008\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0087 J\u0013\u0010\u0019\u001a\u00020\n2\u0008\u0008\u0001\u0010\r\u001a\u00020\u000eH\u0087 J\u0013\u0010\u001a\u001a\u00020\n2\u0008\u0008\u0001\u0010\u001b\u001a\u00020\u001cH\u0087 J\u0013\u0010\u001d\u001a\u00020\n2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0003H\u0087 J\u0013\u0010\u001e\u001a\u00020\n2\u0008\u0008\u0001\u0010\u001f\u001a\u00020 H\u0087 J\u0011\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#H\u0087 \u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "url",
        "Lcom/apple/mediaservices/amskit/bindings/AMSURL;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V",
        "request",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;",
        "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V",
        "allocate",
        "",
        "buildSPtr",
        "withAdditionalHeaders",
        "headers",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "withBody",
        "body",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;",
        "encoding",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;",
        "withHeader",
        "name",
        "",
        "value",
        "withHeaders",
        "withMethod",
        "method",
        "",
        "withURL",
        "withURLAdditionalEncodedCharacters",
        "characters",
        "Lcom/apple/mediaservices/amskit/bindings/CharSet;",
        "withUseOnlyCacheData",
        "useOnlyCacheData",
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
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V
    .locals 1

    const-string v0, "url"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->allocate(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V
    .locals 1

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->allocate(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V

    return-void
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
.end method


# virtual methods
.method public final native buildSPtr()Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "buildSPtr().value"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public final native withAdditionalHeaders(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public final native withBody(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public final native withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;B)V
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IData::Encoding"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public final native withHeader(Ljava/lang/String;Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public final native withHeaders(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public final native withMethod(I)V
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IHTTPMethod"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public final native withURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public final native withURLAdditionalEncodedCharacters(Lcom/apple/mediaservices/amskit/bindings/CharSet;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/CharSet;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public final native withUseOnlyCacheData(Z)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method
