.class Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MultiPlaylistThread"
.end annotation


# instance fields
.field private isCancel:Z

.field private isWait:Z

.field private lastWaitTime:J

.field private playlistName:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;Ljava/lang/String;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isWait:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isCancel:Z

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->lastWaitTime:J

    .line 14
    .line 15
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->playlistName:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public cancelThread()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isCancel:Z

    .line 3
    .line 4
    return-void
.end method

.method public isCancel()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isCancel:Z

    .line 2
    .line 3
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->playlistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public run()V
    .locals 5

    .line 1
    :goto_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isCancel:Z

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->lastWaitTime:J

    .line 10
    .line 11
    sub-long/2addr v0, v2

    .line 12
    const-wide/16 v2, 0xbb8

    .line 13
    .line 14
    cmp-long v4, v0, v2

    .line 15
    .line 16
    if-lez v4, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->setWaitEnd()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->access$000(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->access$000(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->access$100(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x1

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->access$100(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isWait:Z

    .line 64
    .line 65
    if-nez v0, :cond_3

    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 68
    .line 69
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->playlistName:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->getItemsFromRemote(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isWait:Z

    .line 75
    .line 76
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 77
    .line 78
    .line 79
    move-result-wide v0

    .line 80
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->lastWaitTime:J

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    :goto_1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isWait:Z

    .line 84
    .line 85
    if-nez v0, :cond_3

    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->playlistName:Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/MediaListInfoService;->getPlaylistSizeFromRemote(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isWait:Z

    .line 93
    .line 94
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 95
    .line 96
    .line 97
    move-result-wide v0

    .line 98
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->lastWaitTime:J

    .line 99
    .line 100
    :cond_3
    :goto_2
    const-wide/16 v0, 0xc8

    .line 101
    .line 102
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catch_0
    move-exception v0

    .line 107
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_4
    return-void
.end method

.method public setWaitEnd()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl$MultiPlaylistThread;->isWait:Z

    .line 3
    .line 4
    return-void
.end method
