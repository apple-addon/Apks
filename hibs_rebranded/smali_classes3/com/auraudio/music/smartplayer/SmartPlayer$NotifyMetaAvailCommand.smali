.class Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;
.super Lcom/auraudio/music/smartplayer/meta/playlist/Command;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/SmartPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "NotifyMetaAvailCommand"
.end annotation


# instance fields
.field mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/SmartPlayer;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    const-string p1, "NotifyMeta"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$000()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "fxxk, audio is null"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$300(Lcom/auraudio/music/smartplayer/SmartPlayer;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$000()Lorg/apache/log4j/Logger;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "fxxk, mCurrentPlayingUri is null"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$300(Lcom/auraudio/music/smartplayer/SmartPlayer;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "[common]"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/16 v3, 0x8

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 54
    .line 55
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    :cond_3
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_4

    .line 72
    .line 73
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 74
    .line 75
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 76
    .line 77
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1102(Lcom/auraudio/music/smartplayer/SmartPlayer;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 81
    .line 82
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1100(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;->updateAudioCount(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception v0

    .line 98
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 99
    .line 100
    .line 101
    :cond_4
    :goto_0
    return-void
.end method
