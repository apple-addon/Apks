.class public Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final STATE_ALBUMLIST:I = 0x2

.field private static final STATE_AUDIOLIST:I = 0x1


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

.method public static getArtistAudioSortState(Landroid/content/Context;)I
    .locals 2

    .line 1
    const-string v0, "sp_key_artist_sort_state"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {p0, v0, v1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getInt(Landroid/content/Context;Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static getInt(Landroid/content/Context;Ljava/lang/String;I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p0, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static getStyleAudioSortState(Landroid/content/Context;)I
    .locals 2

    .line 1
    const-string v0, "sp_key_style_sort_state"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {p0, v0, v1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getInt(Landroid/content/Context;Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static setArtistAudioSortState(Landroid/content/Context;I)V
    .locals 1

    .line 1
    const-string v0, "sp_key_artist_sort_state"

    .line 2
    .line 3
    invoke-static {p0, v0, p1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->setInt(Landroid/content/Context;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static setInt(Landroid/content/Context;Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static setStyleAudioSortState(Landroid/content/Context;I)V
    .locals 1

    .line 1
    const-string v0, "sp_key_style_sort_state"

    .line 2
    .line 3
    invoke-static {p0, v0, p1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->setInt(Landroid/content/Context;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
