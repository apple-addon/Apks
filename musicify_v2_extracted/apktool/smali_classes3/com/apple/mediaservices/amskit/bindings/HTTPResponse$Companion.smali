.class public final Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J1\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\rH\u0087 J\u0006\u0010\u000e\u001a\u00020\u0005\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;",
        "",
        "<init>",
        "()V",
        "make",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;",
        "url",
        "Lcom/apple/mediaservices/amskit/bindings/AMSURL;",
        "statusCode",
        "",
        "headerMap",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "body",
        "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;",
        "nullType",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final make(Lcom/apple/mediaservices/amskit/bindings/AMSURL;SLcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # S
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::HTTPResponse::StatusCode"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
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

    .line 1
    invoke-static {p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->make(Lcom/apple/mediaservices/amskit/bindings/AMSURL;SLcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final nullType()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
    .locals 2

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/Pointer;

    .line 4
    .line 5
    invoke-direct {v0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;-><init>(Lorg/bytedeco/javacpp/Pointer;Lkotlin/jvm/internal/g;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method
