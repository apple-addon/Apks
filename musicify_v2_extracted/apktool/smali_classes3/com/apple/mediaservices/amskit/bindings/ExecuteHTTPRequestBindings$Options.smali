.class public final Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Options"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0087 J\t\u0010\u0008\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\u0005H\u0087 J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u000cH\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 \u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "getCanPersistAccountHeaders",
        "",
        "getGrandSlamTokenIdentifier",
        "",
        "getMaxRetryCount",
        "",
        "getSendLoadURLMetrics",
        "getTimeout",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;",
        "getURLKnownToBeTrusted",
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
.method public final native getCanPersistAccountHeaders()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getGrandSlamTokenIdentifier()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation
.end method

.method public final native getMaxRetryCount()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getSendLoadURLMetrics()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native getTimeout()Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public final native getURLKnownToBeTrusted()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method
