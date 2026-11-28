.class public final Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "NoSync"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00082\u000c\u0008\u0001\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0082 \u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "accountClientIdentifier",
        "",
        "Lcom/apple/mediaservices/amskit/accounts/ClientIdentifier;",
        "<init>",
        "(Ljava/lang/String;)V",
        "allocate",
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
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "accountClientIdentifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;->allocate(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final native allocate(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method
