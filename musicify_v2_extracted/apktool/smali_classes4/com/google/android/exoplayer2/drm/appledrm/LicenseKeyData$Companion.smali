.class public final Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0008\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000c8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;",
        "",
        "<init>",
        "()V",
        "Lbk/c;",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "serializer",
        "()Lbk/c;",
        "EMPTY_LICENSE_KEY_DATA",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "getEMPTY_LICENSE_KEY_DATA",
        "()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "",
        "DEFAULT_SHARED_LICENSE_KEY_URI",
        "Ljava/lang/String;",
        "ExoPlayerCore_release"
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
    invoke-direct {p0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getEMPTY_LICENSE_KEY_DATA()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 0

    .line 1
    invoke-static {}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->access$getEMPTY_LICENSE_KEY_DATA$cp()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final serializer()Lbk/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbk/c<",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$$serializer;->INSTANCE:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$$serializer;

    .line 2
    .line 3
    return-object p0
.end method
