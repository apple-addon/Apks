.class public final Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;,
        Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u00020\u0001:\u0002\u000c\rB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000bH\u0087 \u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;",
        "",
        "<init>",
        "()V",
        "perform",
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestResultTask;",
        "session",
        "Lcom/apple/mediaservices/amskit/bindings/Session;",
        "result",
        "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;",
        "options",
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;",
        "Result",
        "Options",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/URL Handling/Request Executing/ExecuteHTTPRequestTask.hpp",
        "AMSKit/Android/library/src/main/cpp/ExecuteHttpRequestHelper.hpp"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final native perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;)Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestResultTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::ExecuteHTTPRequestTask"
    .end annotation
.end method
