.class Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/server/JNIManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "PlayStateListener"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onAudioStarted(Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->access$100()Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSongName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    array-length v1, v0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-lez v1, :cond_0

    .line 16
    .line 17
    array-length v1, v0

    .line 18
    sub-int/2addr v1, v2

    .line 19
    aget-byte v1, v0, v1

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    array-length v1, v0

    .line 24
    sub-int/2addr v1, v2

    .line 25
    new-array v1, v1, [B

    .line 26
    .line 27
    array-length v3, v0

    .line 28
    sub-int/2addr v3, v2

    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-static {v0, v4, v1, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Ljava/lang/String;

    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([B)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setSongName(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->access$200(Lcom/hiby/music/smartlink/source/BriefMetaInfo;)I

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->access$300(Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    :cond_1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->access$400()V

    .line 70
    .line 71
    .line 72
    invoke-static {v2}, Lcom/hiby/music/smartlink/server/JNIManager;->access$500(I)I

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->access$600()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->access$700(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->startNotifyLoop()V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public onError(I)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->access$1002(I)I

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->access$1100(I)I

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->stopNotifyLoop()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->access$500(I)I

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->access$800()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->access$900(I)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->startNotifyLoop()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->access$500(I)I

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->stopNotifyLoop()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->access$500(I)I

    .line 10
    .line 11
    .line 12
    return-void
.end method
