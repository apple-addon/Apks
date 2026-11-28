.class public final Lcom/apple/android/music/foothill/javanative/FootHillPublic;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/foothill/javanative/FootHillPublic;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "Companion",
        "StoreApi_musicRelease"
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
        "FairPlayPublicJSSign.h",
        "FairPlayStructuresPublic.h",
        "FairPlayInterfacePublic.h",
        "PlatformTypes.h"
    }
    link = {
        "storeapi"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

.field private static final kFPJSKeyStorePlatformAndroid:I

.field private static final kFPJSKeyStorePlatformMac:I

.field private static final kFPJSKeyStorePlatformWin:I

.field private static kFPSAPComplete:I

.field private static kFPSAPFailure:I

.field private static kFPSAPMSGNegotiating:I

.field private static kFPSAP_REMOTE:I

.field private static kFPSAP_STORE:I

.field private static kFPSAP_STORE_PRIME:I

.field private static kFPSAP_UNSET:I

.field private static kFPSAP_V1:I

.field private static kFPSAP_V2:I

.field private static kFPSAP_V2_5:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    sput v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_V1:I

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    sput v1, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_V2:I

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    sput v2, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_V2_5:I

    .line 17
    .line 18
    const/16 v2, 0x64

    .line 19
    .line 20
    sput v2, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_REMOTE:I

    .line 21
    .line 22
    const/16 v2, 0xc8

    .line 23
    .line 24
    sput v2, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_STORE:I

    .line 25
    .line 26
    const/16 v2, 0xd2

    .line 27
    .line 28
    sput v2, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_STORE_PRIME:I

    .line 29
    .line 30
    sput v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAPMSGNegotiating:I

    .line 31
    .line 32
    const/4 v2, -0x1

    .line 33
    sput v2, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAPFailure:I

    .line 34
    .line 35
    sput v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPJSKeyStorePlatformMac:I

    .line 36
    .line 37
    sput v1, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPJSKeyStorePlatformWin:I

    .line 38
    .line 39
    const/4 v0, 0x5

    .line 40
    sput v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPJSKeyStorePlatformAndroid:I

    .line 41
    .line 42
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getKFPJSKeyStorePlatformAndroid$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPJSKeyStorePlatformAndroid:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPJSKeyStorePlatformMac$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPJSKeyStorePlatformMac:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPJSKeyStorePlatformWin$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPJSKeyStorePlatformWin:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAPComplete$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAPComplete:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAPFailure$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAPFailure:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAPMSGNegotiating$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAPMSGNegotiating:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAP_REMOTE$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_REMOTE:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAP_STORE$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_STORE:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAP_STORE_PRIME$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_STORE_PRIME:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAP_UNSET$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_UNSET:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAP_V1$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_V1:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAP_V2$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_V2:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFPSAP_V2_5$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_V2_5:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$setKFPSAPComplete$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAPComplete:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setKFPSAPFailure$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAPFailure:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setKFPSAPMSGNegotiating$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAPMSGNegotiating:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setKFPSAP_REMOTE$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_REMOTE:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setKFPSAP_STORE$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_STORE:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setKFPSAP_STORE_PRIME$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_STORE_PRIME:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setKFPSAP_UNSET$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_UNSET:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setKFPSAP_V1$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_V1:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setKFPSAP_V2$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_V2:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setKFPSAP_V2_5$cp(I)V
    .locals 0

    .line 1
    sput p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->kFPSAP_V2_5:I

    .line 2
    .line 3
    return-void
.end method
