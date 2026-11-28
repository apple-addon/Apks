.class public final Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "HTTPRequest"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0008\n\u0000\u0008\u0004\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\u0008\u001a\u00020\u0007H\u0087 J\t\u0010\t\u001a\u00020\nH\u0087 J\t\u0010\u000b\u001a\u00020\u000cH\u0087 \u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "urlString",
        "",
        "method",
        "",
        "headers",
        "body",
        "",
        "msTimeout",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final native body()[B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
    .end annotation
.end method

.method public final native headers()Ljava/lang/Object;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
    .end annotation
.end method

.method public final native method()Ljava/lang/Object;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native msTimeout()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native urlString()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
    .end annotation
.end method
