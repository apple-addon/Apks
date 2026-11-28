.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ReadChannel"
.end annotation


# instance fields
.field mCache:Ljava/util/TreeMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeMap<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;>;"
        }
    .end annotation
.end field

.field private mClosed:Z

.field mPlaylistName:Ljava/lang/String;

.field private mSizeChangeCallBack:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;Ljava/lang/String;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/TreeMap;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mCache:Ljava/util/TreeMap;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mClosed:Z

    .line 15
    .line 16
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 17
    .line 18
    new-instance v0, Ljava/util/TreeMap;

    .line 19
    .line 20
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel$1;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mCache:Ljava/util/TreeMap;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 v0, 0x1

    .line 35
    invoke-interface {p1, p2, p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->registerContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;I)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mClosed:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mCache:Ljava/util/TreeMap;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/TreeMap;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 13
    .line 14
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$300(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 26
    .line 27
    .line 28
    monitor-exit v0

    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception v1

    .line 31
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw v1
.end method

.method public find(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "try to read closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->find(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public getRealSize()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->realSize(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public invalidate()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mCache:Ljava/util/TreeMap;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/TreeMap;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mSizeChangeCallBack:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 16
    .line 17
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 22
    .line 23
    invoke-interface {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 28
    .line 29
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 34
    .line 35
    invoke-interface {v4, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->realSize(Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    invoke-interface {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;->onSizeChange(Ljava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    :goto_0
    monitor-exit v0

    .line 46
    return-void

    .line 47
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw v1
.end method

.method public onAdd()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "onAdd"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onClear()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "onClear"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onInserted()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "onInserted"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onMediaListInfoUpdate(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    if-eqz p1, :cond_6

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$1;->$SwitchMap$com$hiby$music$smartlink$client$SmartLinkUI:[I

    .line 6
    .line 7
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    aget v0, v0, v2

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-eq v0, v2, :cond_5

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    if-eq v0, v3, :cond_0

    .line 18
    .line 19
    goto/16 :goto_5

    .line 20
    .line 21
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_6

    .line 32
    .line 33
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getSongList()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_6

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-lez v3, :cond_6

    .line 44
    .line 45
    new-instance v3, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    sget-object v5, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    const/4 v6, 0x0

    .line 65
    const/4 v11, 0x0

    .line 66
    const/4 v12, 0x0

    .line 67
    const/4 v15, 0x0

    .line 68
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_3

    .line 73
    .line 74
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    check-cast v6, Lcom/hiby/music/smartlink/source/BriefSongInfo;

    .line 79
    .line 80
    if-nez v15, :cond_1

    .line 81
    .line 82
    invoke-virtual {v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getIndex()I

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    move/from16 v17, v7

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    move/from16 v17, v11

    .line 90
    .line 91
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    sub-int/2addr v7, v2

    .line 96
    if-ne v15, v7, :cond_2

    .line 97
    .line 98
    invoke-virtual {v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getIndex()I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    move/from16 v18, v7

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    move/from16 v18, v12

    .line 106
    .line 107
    :goto_2
    new-instance v13, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 108
    .line 109
    invoke-virtual {v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getUuid()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    iget-object v8, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getIndex()I

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    invoke-virtual {v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getSongName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v10

    .line 123
    invoke-virtual {v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getArtist()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v11

    .line 127
    invoke-virtual {v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getQuality()I

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    invoke-virtual {v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getSampleRate()J

    .line 132
    .line 133
    .line 134
    move-result-wide v19

    .line 135
    invoke-virtual {v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getSampleBits()I

    .line 136
    .line 137
    .line 138
    move-result v16

    .line 139
    move-object v6, v13

    .line 140
    move-object v2, v13

    .line 141
    move-wide/from16 v13, v19

    .line 142
    .line 143
    move/from16 v19, v15

    .line 144
    .line 145
    move/from16 v15, v16

    .line 146
    .line 147
    move-object/from16 v16, v4

    .line 148
    .line 149
    invoke-direct/range {v6 .. v16}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IJILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    add-int/lit8 v15, v19, 0x1

    .line 156
    .line 157
    move/from16 v11, v17

    .line 158
    .line 159
    move/from16 v12, v18

    .line 160
    .line 161
    const/4 v2, 0x1

    .line 162
    goto :goto_0

    .line 163
    :cond_3
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mCache:Ljava/util/TreeMap;

    .line 164
    .line 165
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;

    .line 166
    .line 167
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 168
    .line 169
    invoke-direct {v2, v4, v11, v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;II)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v2, v3}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 176
    .line 177
    monitor-enter v2

    .line 178
    :try_start_0
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 179
    .line 180
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    iget-object v8, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 185
    .line 186
    const/4 v9, 0x0

    .line 187
    const/4 v10, 0x0

    .line 188
    invoke-interface/range {v7 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->setPlaylistSize(Ljava/lang/String;ZIII)V

    .line 189
    .line 190
    .line 191
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mSizeChangeCallBack:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;

    .line 192
    .line 193
    if-eqz v0, :cond_4

    .line 194
    .line 195
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 196
    .line 197
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 198
    .line 199
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 204
    .line 205
    invoke-interface {v4, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 210
    .line 211
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    iget-object v6, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 216
    .line 217
    invoke-interface {v5, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->realSize(Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    invoke-interface {v0, v3, v4, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;->onSizeChange(Ljava/lang/String;II)V

    .line 222
    .line 223
    .line 224
    goto :goto_3

    .line 225
    :catchall_0
    move-exception v0

    .line 226
    goto :goto_4

    .line 227
    :cond_4
    :goto_3
    monitor-exit v2

    .line 228
    goto :goto_5

    .line 229
    :goto_4
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 230
    throw v0

    .line 231
    :cond_5
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistName()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 236
    .line 237
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_6

    .line 242
    .line 243
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 244
    .line 245
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 250
    .line 251
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistSize()I

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    const/4 v6, 0x0

    .line 256
    const/4 v7, 0x0

    .line 257
    const/4 v4, 0x1

    .line 258
    invoke-interface/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->setPlaylistSize(Ljava/lang/String;ZIII)V

    .line 259
    .line 260
    .line 261
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mSizeChangeCallBack:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;

    .line 262
    .line 263
    if-eqz v0, :cond_6

    .line 264
    .line 265
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 266
    .line 267
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 268
    .line 269
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 274
    .line 275
    invoke-interface {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 280
    .line 281
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 286
    .line 287
    invoke-interface {v4, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->realSize(Ljava/lang/String;)I

    .line 288
    .line 289
    .line 290
    move-result v4

    .line 291
    invoke-interface {v0, v2, v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;->onSizeChange(Ljava/lang/String;II)V

    .line 292
    .line 293
    .line 294
    :cond_6
    :goto_5
    return-void
.end method

.method public onMove()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "onMove"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onRemove()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "onRemove"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public pauseGetItems()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->pauseGetItems(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public playIndex(II)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, "try to read closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v0, v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->playIndex(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1
.end method

.method public position(Ljava/lang/String;)J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "try to read closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->position(Ljava/lang/String;Ljava/lang/String;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    return-wide v0
.end method

.method public read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mClosed:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "try to read closed channel."

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 20
    .line 21
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-le p1, v2, :cond_1

    .line 32
    .line 33
    monitor-exit v0

    .line 34
    return-object v1

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto/16 :goto_9

    .line 37
    .line 38
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 39
    .line 40
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mCache:Ljava/util/TreeMap;

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/util/TreeMap;->navigableKeySet()Ljava/util/NavigableSet;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v3}, Ljava/util/NavigableSet;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const/4 v4, 0x0

    .line 51
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_6

    .line 56
    .line 57
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;

    .line 62
    .line 63
    iget v6, v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->start:I

    .line 64
    .line 65
    if-ge p1, v6, :cond_2

    .line 66
    .line 67
    add-int/lit8 v2, v6, -0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    iget v4, v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->end:I

    .line 71
    .line 72
    if-le p1, v4, :cond_3

    .line 73
    .line 74
    add-int/lit8 v4, v4, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mCache:Ljava/util/TreeMap;

    .line 78
    .line 79
    invoke-virtual {v2, v5}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Ljava/util/List;

    .line 84
    .line 85
    iget v3, v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->start:I

    .line 86
    .line 87
    sub-int/2addr p1, v3

    .line 88
    if-ltz p1, :cond_5

    .line 89
    .line 90
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-lt p1, v3, :cond_4

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 102
    .line 103
    monitor-exit v0

    .line 104
    return-object p1

    .line 105
    :cond_5
    :goto_1
    monitor-exit v0

    .line 106
    return-object v1

    .line 107
    :cond_6
    :goto_2
    if-le v4, v2, :cond_7

    .line 108
    .line 109
    monitor-exit v0

    .line 110
    return-object v1

    .line 111
    :cond_7
    if-lt p1, v4, :cond_13

    .line 112
    .line 113
    if-le p1, v2, :cond_8

    .line 114
    .line 115
    goto :goto_8

    .line 116
    :cond_8
    rem-int/lit8 v3, p1, 0x1e

    .line 117
    .line 118
    sub-int v3, p1, v3

    .line 119
    .line 120
    if-ge v3, v4, :cond_9

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_9
    move v4, v3

    .line 124
    :goto_3
    add-int/lit8 v3, v4, 0x1e

    .line 125
    .line 126
    if-le v3, v2, :cond_a

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_a
    sub-int v5, v2, v3

    .line 130
    .line 131
    const/16 v6, 0xf

    .line 132
    .line 133
    if-ge v5, v6, :cond_b

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_b
    move v2, v3

    .line 137
    :goto_4
    if-le v4, v2, :cond_c

    .line 138
    .line 139
    monitor-exit v0

    .line 140
    return-object v1

    .line 141
    :cond_c
    if-lt p1, v4, :cond_12

    .line 142
    .line 143
    if-le p1, v2, :cond_d

    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_d
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;

    .line 147
    .line 148
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 149
    .line 150
    invoke-direct {v3, v5, v4, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;II)V

    .line 151
    .line 152
    .line 153
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 154
    .line 155
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 160
    .line 161
    invoke-interface {v5, v6, v4, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->loadToList(Ljava/lang/String;II)Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    if-eqz v2, :cond_11

    .line 166
    .line 167
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    if-eqz v5, :cond_e

    .line 172
    .line 173
    goto :goto_6

    .line 174
    :cond_e
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mCache:Ljava/util/TreeMap;

    .line 175
    .line 176
    invoke-virtual {v5, v3, v2}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    sub-int/2addr p1, v4

    .line 180
    if-ltz p1, :cond_10

    .line 181
    .line 182
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-lt p1, v3, :cond_f

    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_f
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 194
    .line 195
    monitor-exit v0

    .line 196
    return-object p1

    .line 197
    :cond_10
    :goto_5
    monitor-exit v0

    .line 198
    return-object v1

    .line 199
    :cond_11
    :goto_6
    monitor-exit v0

    .line 200
    return-object v1

    .line 201
    :cond_12
    :goto_7
    monitor-exit v0

    .line 202
    return-object v1

    .line 203
    :cond_13
    :goto_8
    monitor-exit v0

    .line 204
    return-object v1

    .line 205
    :goto_9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 206
    throw p1
.end method

.method public resumeGetItems()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->resumeGetItems(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setRealSize(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->setRealSize(Ljava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mSizeChangeCallBack:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "try to get closed channel size."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    monitor-exit v0

    .line 32
    return v1

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw v1
.end method
