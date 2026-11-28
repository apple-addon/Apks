.class public final Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Result"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B!\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\'\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0082 J\t\u0010\u000c\u001a\u00020\u0007H\u0087 J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0087 \u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "account",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;",
        "options",
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;",
        "response",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V",
        "allocate",
        "",
        "getResponse",
        "getAccount",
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
    value = "AMSCore::ExecuteHTTPRequestTask"
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V
    .locals 1

    .line 1
    const-string v0, "account"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "options"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "response"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;->allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<::AMSCore::IMediaAccount>&&"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
.end method


# virtual methods
.method public final native getAccount()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        value = "const AMSCore::IMediaAccount"
    .end annotation
.end method

.method public final native getResponse()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        value = "const AMSCore::HTTPResponse"
    .end annotation
.end method
