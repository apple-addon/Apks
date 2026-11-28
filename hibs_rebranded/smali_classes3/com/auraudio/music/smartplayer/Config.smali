.class public Lcom/auraudio/music/smartplayer/Config;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ALIYUNPAN_ENABLED:Z = false

.field public static final AUDIOUNIT_ENABLED:Z = true

.field public static final CAR_LYRICS_ENABLED:Z = true

.field public static final EXTERNAL_LYRICS_ENABLED:Z = true

.field public static final HIFI_MUSIC_ENABLED:Ljava/lang/String; = "hifi_music_enabled"

.field public static final JELLYFIN_V2:Z = true

.field public static final KEY_IS_SLIDING_WINDOW_ENABLED:Ljava/lang/String; = "is_sliding_window_enabled"

.field public static final LOCAL_ALBUMPLAYLIST_V2:Z = false

.field public static final PAGING_ENABLED:Z = true

.field public static final QOBUZ_MUSIC_ENABLED:Ljava/lang/String; = "qobuz_music_enabled"

.field public static final SONY_MUSIC_ENABLED:Ljava/lang/String; = "sony_music_enabled"

.field public static final TIDAL_MUSIC_ENABLED:Ljava/lang/String; = "tidal_music_enabled"

.field public static final VUMETER_ENABLED:Z = false

.field public static final isLocalFilesScanAppend:Z = true


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static isSlidingWindowEnabled()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "is_sliding_window_enabled"

    .line 26
    .line 27
    invoke-virtual {v0, v3, v2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    return v0
.end method
