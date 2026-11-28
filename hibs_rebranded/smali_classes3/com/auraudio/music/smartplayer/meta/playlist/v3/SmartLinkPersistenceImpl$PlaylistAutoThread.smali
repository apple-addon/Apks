.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlaylistAutoThread"
.end annotation


# instance fields
.field private isCancel:Z

.field private isWait:Z

.field private lastWaitTime:J

.field private playlistName:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;Ljava/lang/String;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isWait:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isCancel:Z

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->lastWaitTime:J

    .line 14
    .line 15
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->playlistName:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isWait:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isCancel:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public cancelThread()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isCancel:Z

    .line 3
    .line 4
    return-void
.end method

.method public isCancel()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isCancel:Z

    .line 2
    .line 3
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->playlistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public run()V
    .locals 5

    .line 1
    :goto_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isCancel:Z

    .line 2
    .line 3
    if-nez v0, :cond_5

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->isBleConnnect()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    const v2, 0x493e0

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/16 v2, 0x1388

    .line 22
    .line 23
    :goto_1
    iget-wide v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->lastWaitTime:J

    .line 24
    .line 25
    sub-long/2addr v0, v3

    .line 26
    int-to-long v2, v2

    .line 27
    cmp-long v4, v0, v2

    .line 28
    .line 29
    if-lez v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->setWaitEnd()V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;)Ljava/util/HashMap;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->playlistName:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Ljava/lang/Boolean;

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->access$300(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;)Ljava/util/HashMap;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->playlistName:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Ljava/lang/Boolean;

    .line 69
    .line 70
    const/4 v1, 0x1

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isWait:Z

    .line 81
    .line 82
    if-nez v0, :cond_4

    .line 83
    .line 84
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isWait:Z

    .line 85
    .line 86
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 87
    .line 88
    .line 89
    move-result-wide v0

    .line 90
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->lastWaitTime:J

    .line 91
    .line 92
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 93
    .line 94
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->playlistName:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->getItemsFromRemote(Ljava/lang/String;)Ljava/util/List;

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_3
    :goto_2
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isWait:Z

    .line 101
    .line 102
    if-nez v0, :cond_4

    .line 103
    .line 104
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isWait:Z

    .line 105
    .line 106
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 107
    .line 108
    .line 109
    move-result-wide v0

    .line 110
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->lastWaitTime:J

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->playlistName:Ljava/lang/String;

    .line 113
    .line 114
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/MediaListInfoService;->getPlaylistSizeFromRemote(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    :cond_4
    :goto_3
    const-wide/16 v0, 0x1f4

    .line 118
    .line 119
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :catch_0
    move-exception v0

    .line 124
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_5
    return-void
.end method

.method public setWaitEnd()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl$PlaylistAutoThread;->isWait:Z

    .line 3
    .line 4
    return-void
.end method
