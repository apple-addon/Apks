.class public Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final REPLAY_GAIN_ALBUM:Ljava/lang/String; = "SA_IMETA_ALBUM_GAIN"

.field public static final REPLAY_GAIN_AUDIO_TRACK:Ljava/lang/String; = "SA_IMETA_TRACK_GAIN"

.field public static final REPLAY_GAIN_DEFAULT_VALUE:I = -0x6

.field public static final REPLAY_GAIN_DISIABLED:Ljava/lang/String; = "Disabled"

.field public static final REPLAY_GAIN_MAX:I = 0x0

.field public static final REPLAY_GAIN_MIN:I = -0xc

.field public static final SP_KEY_REPLAY_GAIN_DEFAULT_VALUE:Ljava/lang/String; = "SP_KEY_REPLAY_GAIN_DEFAULT_VALUE"

.field public static final SP_KEY_REPLAY_GAIN_TYPE:Ljava/lang/String; = "SP_KEY_REPLAY_GAIN_TYPE"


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

.method public static getDefaultGainValue(Landroid/content/Context;)I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "SP_KEY_REPLAY_GAIN_DEFAULT_VALUE"

    .line 6
    .line 7
    const/4 v2, -0x6

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static getReplayGainFixValueProgressSum()I
    .locals 1

    const/16 v0, 0xc

    return v0
.end method

.method public static getSettings(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "SP_KEY_REPLAY_GAIN_TYPE"

    .line 6
    .line 7
    const-string v2, "Disabled"

    .line 8
    .line 9
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static saveDefaultGainValue(Landroid/content/Context;I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "SP_KEY_REPLAY_GAIN_DEFAULT_VALUE"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static saveSettings(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "SP_KEY_REPLAY_GAIN_TYPE"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static startSettings(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getSettings(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getDefaultGainValue(Landroid/content/Context;)I

    move-result p0

    .line 3
    invoke-static {v0, p1, p0}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->startSettings(Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public static startSettings(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 5

    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const-string v1, "SA_IMETA_ALBUM_GAIN"

    const-string v2, "SA_IMETA_TRACK_GAIN"

    const-string v3, "Disabled"

    const/4 v4, -0x1

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_1
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v4, 0x1

    goto :goto_0

    :sswitch_2
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v4, 0x0

    :goto_0
    packed-switch v4, :pswitch_data_0

    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p0

    invoke-virtual {p0, p1, v3, p2}, Lcom/hiby/music/sdk/MediaPlayer;->replayGain(Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1

    .line 6
    :pswitch_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p0

    invoke-virtual {p0, p1, v1, p2}, Lcom/hiby/music/sdk/MediaPlayer;->replayGain(Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1

    .line 7
    :pswitch_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p0

    invoke-virtual {p0, p1, v3, p2}, Lcom/hiby/music/sdk/MediaPlayer;->replayGain(Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1

    .line 8
    :pswitch_2
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p0

    invoke-virtual {p0, p1, v2, p2}, Lcom/hiby/music/sdk/MediaPlayer;->replayGain(Ljava/lang/String;Ljava/lang/String;I)V

    :goto_1
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x638e750b -> :sswitch_2
        0x14009e9c -> :sswitch_1
        0x24de9451 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
