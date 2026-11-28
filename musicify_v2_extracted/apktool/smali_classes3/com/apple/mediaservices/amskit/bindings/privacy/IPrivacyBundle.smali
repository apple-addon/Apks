.class public Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\"\u0010\n\u001a\u00020\t2\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0008H\u0083 \u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "",
        "identifier",
        "Lai/z;",
        "version",
        "<init>",
        "(Ljava/lang/String;JLkotlin/jvm/internal/g;)V",
        "",
        "",
        "allocate",
        "(Ljava/lang/String;J)V",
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
    value = "::AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Privacy/PrivacyBundle.hpp",
        "AMSKit/Android/library/src/main/cpp/AndroidPrivacyBundle.hpp"
    }
.end annotation


# direct methods
.method private constructor <init>(Ljava/lang/String;J)V
    .locals 1

    const-string v0, "identifier"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;->allocate(Ljava/lang/String;J)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;JLkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;-><init>(Ljava/lang/String;J)V

    return-void
.end method

.method private final native allocate(Ljava/lang/String;J)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "::std::make_unique<AMSCore::AndroidPrivacyBundle>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
    .end annotation
.end method
