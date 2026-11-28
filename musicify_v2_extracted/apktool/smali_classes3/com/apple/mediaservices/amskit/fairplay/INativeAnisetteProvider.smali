.class public interface abstract Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;,
        Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;,
        Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;,
        Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008f\u0018\u0000 \u001f2\u00020\u0001:\u0004\u001f !\"J\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\'\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J%\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\'\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J%\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH\'\u00a2\u0006\u0004\u0008\u0016\u0010\rJ\u001d\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\'\u00a2\u0006\u0004\u0008\u0018\u0010\u0007J-\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\'\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006#\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;",
        "",
        "Lai/z;",
        "dsid",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;",
        "request-VKZWuLQ",
        "(J)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "request",
        "",
        "sim",
        "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;",
        "synchronize-4PLdz1A",
        "(J[B)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "synchronize",
        "sessionId",
        "",
        "dispose-VKZWuLQ",
        "(J)V",
        "dispose",
        "spim",
        "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;",
        "startProvisioning-4PLdz1A",
        "startProvisioning",
        "eraseProvisioning-VKZWuLQ",
        "eraseProvisioning",
        "ptm",
        "tk",
        "finishProvisioning-E0BElUM",
        "(J[B[B)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "finishProvisioning",
        "Companion",
        "OTPResponse",
        "StartProvisionResponse",
        "SyncResponse",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;->$$INSTANCE:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;->Companion:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract dispose-VKZWuLQ(J)V
.end method

.method public abstract eraseProvisioning-VKZWuLQ(J)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end method

.method public abstract finishProvisioning-E0BElUM(J[B[B)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J[B[B)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end method

.method public abstract request-VKZWuLQ(J)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;",
            ">;"
        }
    .end annotation
.end method

.method public abstract startProvisioning-4PLdz1A(J[B)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J[B)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;",
            ">;"
        }
    .end annotation
.end method

.method public abstract synchronize-4PLdz1A(J[B)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J[B)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;",
            ">;"
        }
    .end annotation
.end method
