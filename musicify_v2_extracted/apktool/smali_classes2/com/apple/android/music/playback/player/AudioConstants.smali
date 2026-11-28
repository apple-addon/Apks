.class public final Lcom/apple/android/music/playback/player/AudioConstants;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/AudioConstants$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/AudioConstants;",
        "",
        "<init>",
        "()V",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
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
.field public static final Companion:Lcom/apple/android/music/playback/player/AudioConstants$Companion;

.field public static final HQ_STEREO_AUDIO_GROUP_ID:Ljava/lang/String; = "audio-stereo-256"

.field public static final TRACK_VARIANTS_AAC_STEREO:I = 0x0

.field public static final TRACK_VARIANTS_AAC_STEREO_HIGH_QUALITY:I = 0x1

.field public static final TRACK_VARIANTS_DOLBY_ATMOS:I = 0x4

.field public static final TRACK_VARIANTS_DOLBY_AUDIO:I = 0x5

.field public static final TRACK_VARIANTS_HI_RES_LOSSLESS:I = 0x3

.field public static final TRACK_VARIANTS_LOSSLESS:I = 0x2

.field public static final TRACK_VARIANTS_UNKNOWN:I = -0x1


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/AudioConstants$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/AudioConstants$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/AudioConstants;->Companion:Lcom/apple/android/music/playback/player/AudioConstants$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
