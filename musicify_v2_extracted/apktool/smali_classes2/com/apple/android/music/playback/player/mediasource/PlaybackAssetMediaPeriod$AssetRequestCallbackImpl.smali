.class Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AssetRequestCallbackImpl"
.end annotation


# instance fields
.field playbackAssetMediaPeriodRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->playbackAssetMediaPeriodRef:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    return-void
.end method

.method private getAssetType(Lcom/apple/android/music/playback/model/PlayerMediaItem;)I
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p1, 0x1

    .line 6
    if-eq p0, p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x2

    .line 9
    if-eq p0, p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    if-eq p0, p1, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_0
    return p1
.end method

.method private getStreamSource(Lcom/apple/android/music/playback/model/MediaAssetInfo;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getType()Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$3;->$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType:[I

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    aget p0, p1, p0

    .line 12
    .line 13
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :pswitch_0
    const/16 p0, 0x8

    .line 19
    .line 20
    return p0

    .line 21
    :pswitch_1
    const/4 p0, 0x7

    .line 22
    return p0

    .line 23
    :pswitch_2
    const/4 p0, 0x6

    .line 24
    return p0

    .line 25
    :pswitch_3
    const/4 p0, 0x5

    .line 26
    return p0

    .line 27
    :pswitch_4
    const/4 p0, 0x3

    .line 28
    return p0

    .line 29
    :pswitch_5
    const/4 p0, 0x2

    .line 30
    return p0

    .line 31
    :pswitch_6
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public onAssetRequestCancelled(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAssetRequestComplete(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 13

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->h(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->playbackAssetMediaPeriodRef:Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 17
    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    :goto_0
    return-void

    .line 21
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->b(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->f(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->j(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->getStreamSource(Lcom/apple/android/music/playback/model/MediaAssetInfo;)I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->e(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-virtual/range {v2 .. v7}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onAssetProperties(JILjava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->e(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onAssetRequestCompleted(J)V

    .line 61
    .line 62
    .line 63
    :cond_2
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    invoke-static {v2}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    const/4 v0, 0x1

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    const/4 v0, 0x0

    .line 82
    :goto_1
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    if-nez v0, :cond_4

    .line 86
    .line 87
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->g(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->getAssetType(Lcom/apple/android/music/playback/model/PlayerMediaItem;)I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->e(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileSize()J

    .line 104
    .line 105
    .line 106
    move-result-wide v5

    .line 107
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 108
    .line 109
    invoke-static {v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->c(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)J

    .line 110
    .line 111
    .line 112
    move-result-wide v7

    .line 113
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 114
    .line 115
    invoke-static {p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->d(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;)J

    .line 116
    .line 117
    .line 118
    move-result-wide v9

    .line 119
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 120
    .line 121
    .line 122
    move-result-wide v11

    .line 123
    invoke-virtual/range {v1 .. v12}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onDownloadAssetProperties(Landroid/net/Uri;ILjava/lang/String;JJJJ)V

    .line 124
    .line 125
    .line 126
    :cond_4
    invoke-static {p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->i(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public onAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/io/IOException;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$AssetRequestCallbackImpl;->playbackAssetMediaPeriodRef:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {p0, p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->k(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Ljava/io/IOException;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
