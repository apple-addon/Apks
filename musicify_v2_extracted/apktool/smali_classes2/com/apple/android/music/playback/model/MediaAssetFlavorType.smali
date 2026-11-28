.class public interface abstract annotation Lcom/apple/android/music/playback/model/MediaAssetFlavorType;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation


# static fields
.field public static final AUDIO_FLAVORS_SORTED:[Ljava/lang/String;

.field public static final FLAVOR_TYPE_AUDIO_HIGH_BITRATE:Ljava/lang/String; = "HQ"

.field public static final FLAVOR_TYPE_AUDIO_HIGH_BITRATE_LIGHTWEIGHT:Ljava/lang/String; = "LWHQ"

.field public static final FLAVOR_TYPE_AUDIO_HLS:Ljava/lang/String; = "HLS"

.field public static final FLAVOR_TYPE_AUDIO_LOW_BITRATE:Ljava/lang/String; = "LW"

.field public static final FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE:Ljava/lang/String; = "SLW"

.field public static final FLAVOR_TYPE_VIDEO_1080P:Ljava/lang/String; = "1080p"

.field public static final FLAVOR_TYPE_VIDEO_480P:Ljava/lang/String; = "480p"

.field public static final FLAVOR_TYPE_VIDEO_720P:Ljava/lang/String; = "720p"

.field public static final FLAVOR_TYPE_VIDEO_HD_MUSIC_VIDEO:Ljava/lang/String; = "hdmv"

.field public static final FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO:Ljava/lang/String; = "sdmv"

.field public static final VIDEO_FLAVORS_SORTED:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-string v0, "LW"

    .line 2
    .line 3
    const-string v1, "SLW"

    .line 4
    .line 5
    const-string v2, "HLS"

    .line 6
    .line 7
    const-string v3, "HQ"

    .line 8
    .line 9
    const-string v4, "LWHQ"

    .line 10
    .line 11
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/apple/android/music/playback/model/MediaAssetFlavorType;->AUDIO_FLAVORS_SORTED:[Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "480p"

    .line 18
    .line 19
    const-string v1, "sdmv"

    .line 20
    .line 21
    const-string v2, "1080p"

    .line 22
    .line 23
    const-string v3, "720p"

    .line 24
    .line 25
    const-string v4, "hdmv"

    .line 26
    .line 27
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/apple/android/music/playback/model/MediaAssetFlavorType;->VIDEO_FLAVORS_SORTED:[Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method
