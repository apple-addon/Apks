.class public final Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SyncOption"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;,
        Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001:\u0002\u000b\u000cB\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0008J\u0013\u0010\t\u001a\u00020\n2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u0013\u0010\t\u001a\u00020\n2\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0082 \u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "noSync",
        "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;)V",
        "sync",
        "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;",
        "(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;)V",
        "allocate",
        "",
        "NoSync",
        "Sync",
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
    value = "::AMSCore::AcceptPrivacyTask"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;)V
    .locals 1

    const-string v0, "noSync"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;->allocate(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;)V
    .locals 1

    const-string v0, "sync"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;->allocate(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;)V

    return-void
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method
