.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;
.super Lcom/auraudio/music/smartplayer/meta/playlist/Component;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$DefaultPlayer;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistSaveEventWrapper;
    }
.end annotation


# static fields
.field public static final CURRENT_PLAYLIST_VERSION:I = 0x3

.field public static final MY_NAME:Ljava/lang/String; = "PlaylistManager"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mStorePolicyList:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private mDefaultPlayer:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

.field private mFavList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

.field private mFavName:Ljava/lang/String;

.field private mLock:Ljava/lang/Object;

.field private mMemoryPlaylist:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

.field private mName2Playlist:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;",
            ">;"
        }
    .end annotation
.end field

.field private mName2PlaylistAvail:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;",
            ">;"
        }
    .end annotation
.end field

.field private mName2PlaylistPersist:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;",
            ">;"
        }
    .end annotation
.end field

.field private mRecentAddFileList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

.field private mRecentAddName:Ljava/lang/String;

.field private mTaskExecutor:Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Landroid/util/SparseArray;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mStorePolicyList:Landroid/util/SparseArray;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "PlaylistManager"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/Object;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mLock:Ljava/lang/Object;

    .line 12
    .line 13
    new-instance v0, Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 19
    .line 20
    new-instance v0, Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 26
    .line 27
    new-instance v0, Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 33
    .line 34
    return-void
.end method

.method private getMemoryPlayRestoreMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/reflect/Method;"
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "memoryPlayRestore"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Class;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    goto :goto_0

    .line 11
    :catch_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "clz "

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, " have no method called : memoryPlaySave"

    .line 31
    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    :goto_0
    return-object p1
.end method

.method private getMemoryPlaySaveMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/reflect/Method;"
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "memoryPlaySave"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Class;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    goto :goto_0

    .line 11
    :catch_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "clz "

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, " have no method called : memoryPlaySave"

    .line 31
    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    :goto_0
    return-object p1
.end method

.method private prepareForAllPlaylist()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->isScan()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    monitor-exit v0

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto/16 :goto_1

    .line 35
    .line 36
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_5

    .line 51
    .line 52
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 73
    .line 74
    iget-object v5, v5, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v6, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v5, :cond_2

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->restore()Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_4

    .line 90
    .line 91
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 92
    .line 93
    iget-object v5, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    iget v4, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPersistType:I

    .line 99
    .line 100
    const/16 v5, 0x3e9

    .line 101
    .line 102
    if-ne v4, v5, :cond_1

    .line 103
    .line 104
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 105
    .line 106
    new-instance v5, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string v6, "1 mName2PlaylistPersist, name "

    .line 112
    .line 113
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    iget-object v6, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 129
    .line 130
    iget-object v5, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_4
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 137
    .line 138
    new-instance v5, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 141
    .line 142
    .line 143
    const-string v6, "getAll playlist "

    .line 144
    .line 145
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v3, " initFromDb failed."

    .line 154
    .line 155
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    invoke-virtual {v4, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_5
    monitor-exit v0

    .line 167
    return-void

    .line 168
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 169
    throw v1
.end method


# virtual methods
.method public componentName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "PlaylistManager"

    .line 2
    .line 3
    return-object v0
.end method

.method public copy(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 9
    .line 10
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 15
    .line 16
    invoke-virtual {v1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->copy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 21
    .line 22
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v1, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    iput v1, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    .line 35
    .line 36
    iget v1, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPersistType:I

    .line 37
    .line 38
    iput v1, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPersistType:I

    .line 39
    .line 40
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mType:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 41
    .line 42
    iput-object p1, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mType:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->save()Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-virtual {p1, p2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 53
    .line 54
    invoke-virtual {p1, p2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 58
    .line 59
    invoke-virtual {p1, p2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    :cond_0
    return-object v0
.end method

.method public create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;",
            "Ljava/lang/String;",
            "Lorg/json/JSONArray;",
            "Lcom/auraudio/music/smartplayer/utils/CursorInfo;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Z)",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;"
        }
    .end annotation

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v9, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move/from16 v11, p9

    .line 2
    invoke-virtual/range {v0 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    return-object v0
.end method

.method public create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;",
            "Ljava/lang/String;",
            "Lorg/json/JSONArray;",
            "Lcom/auraudio/music/smartplayer/utils/CursorInfo;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "ZZZZ)",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;"
        }
    .end annotation

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v0, p4

    move/from16 v4, p9

    xor-int/lit8 v5, v4, 0x1

    .line 3
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "create playlist, name "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, ", type "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v8, ", persist "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 4
    iget-object v7, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    invoke-virtual {v7, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 5
    const-string v8, " already exist."

    const-string v9, "Playlist "

    const/4 v10, 0x0

    if-eqz v7, :cond_1

    if-eqz v5, :cond_0

    .line 6
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->delete()V

    .line 7
    iget-object v7, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    invoke-virtual {v7, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    iget-object v7, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    invoke-virtual {v7, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iget-object v7, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    invoke-virtual {v7, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-object v10

    .line 11
    :cond_1
    :goto_0
    iget-object v7, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    invoke-virtual {v7, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    if-eqz v7, :cond_3

    if-eqz v5, :cond_2

    .line 12
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->restore()Z

    move-result v5

    if-eqz v5, :cond_2

    .line 13
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->delete()V

    goto :goto_1

    .line 14
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-object v10

    .line 15
    :cond_3
    :goto_1
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$v3$PlaylistManager$PlaylistType:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v5, v5, v7

    const-class v7, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    const-class v8, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    const/16 v9, 0x3ea

    packed-switch v5, :pswitch_data_0

    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Unsupported PlaylistType : "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    move-object v0, v10

    move-object v5, v0

    goto/16 :goto_8

    .line 17
    :pswitch_0
    :try_start_0
    invoke-static {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->createFromJSONArray(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v0

    .line 18
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->createByAudioInfo(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    .line 19
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    move-object v0, v10

    .line 20
    :goto_2
    invoke-virtual {v8}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v5

    goto/16 :goto_8

    .line 21
    :pswitch_1
    :try_start_1
    invoke-static {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->createFromJSONArray(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v0

    .line 22
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->createByAudioInfo(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    move-object v0, v10

    .line 24
    :goto_3
    invoke-virtual {v8}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v5

    goto/16 :goto_8

    .line 25
    :pswitch_2
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;

    invoke-direct {v5, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)V

    .line 26
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    :goto_4
    move-object v11, v5

    move-object v5, v0

    move-object v0, v11

    goto/16 :goto_8

    .line 27
    :pswitch_3
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/CursorOftenPlaylist;

    invoke-direct {v5, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/CursorOftenPlaylist;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)V

    .line 28
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/CursorOftenPlaylist;

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    goto :goto_4

    :pswitch_4
    if-eqz p12, :cond_4

    const/4 v0, 0x1

    .line 29
    :try_start_2
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->create(Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    move-result-object v5
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3

    .line 30
    :try_start_3
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_4

    :catch_2
    move-exception v0

    move-object v11, v5

    move-object v5, v0

    move-object v0, v11

    goto :goto_5

    :catch_3
    move-exception v0

    move-object v5, v0

    move-object v0, v10

    goto :goto_5

    .line 31
    :cond_4
    :try_start_4
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/CursorPlaylist;

    invoke-direct {v5, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/CursorPlaylist;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 32
    :try_start_5
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/CursorPlaylist;

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2

    goto :goto_4

    .line 33
    :goto_5
    invoke-virtual {v5}, Ljava/lang/Throwable;->printStackTrace()V

    move-object v5, v10

    goto :goto_8

    .line 34
    :pswitch_5
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    move-object/from16 v5, p7

    invoke-direct {v0, p2, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 35
    invoke-virtual {v7}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v5

    goto :goto_8

    :pswitch_6
    if-nez p6, :cond_5

    .line 36
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;

    move-object/from16 v5, p8

    move/from16 v6, p11

    invoke-direct {v0, p2, v5, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 37
    const-class v5, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;

    invoke-virtual {v5}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v5

    goto :goto_8

    .line 38
    :cond_5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 39
    invoke-interface/range {p6 .. p6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/io/File;

    .line 40
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 41
    :cond_6
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    invoke-direct {v5, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 42
    invoke-virtual {v7}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    goto :goto_4

    :pswitch_7
    move-object/from16 v0, p5

    .line 43
    :try_start_6
    invoke-static {p2, v0, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->createByAudioItem(Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    move-result-object v0
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    goto :goto_7

    :catch_4
    move-exception v0

    move-object v5, v0

    .line 44
    invoke-static {v5}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    move-object v0, v10

    .line 45
    :goto_7
    invoke-virtual {v8}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v5

    const/16 v9, 0x3e9

    :goto_8
    if-nez v0, :cond_7

    return-object v10

    .line 46
    :cond_7
    new-instance v6, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    invoke-direct {v6, v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 47
    iput-object v3, v6, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 48
    iput-object v5, v6, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 49
    iput-object v10, v6, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    const/4 v0, 0x3

    .line 50
    iput v0, v6, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    .line 51
    iput v9, v6, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPersistType:I

    .line 52
    iput-object v2, v6, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mType:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 53
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    invoke-virtual {v0, p2, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    invoke-virtual {v0, p2, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v4, :cond_8

    .line 55
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "2 mName2PlaylistPersist, name "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 56
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    invoke-virtual {v0, p2, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    return-object v6

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
    .locals 10

    .line 1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->COMMON_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    const/4 v8, 0x0

    const/4 v9, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move-object v2, p1

    invoke-virtual/range {v0 .. v9}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object p1

    return-object p1
.end method

.method public createNetPlaylist(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p2, :cond_2

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    const/4 v1, 0x0

    .line 2
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-string v3, "[common]smb"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;

    invoke-direct {v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;)V

    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 4
    iput-object p1, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 5
    const-class p2, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;

    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p2

    iput-object p2, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 6
    iput-object v0, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    :goto_0
    move-object v0, v1

    goto :goto_1

    .line 7
    :cond_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "[common]http"

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 8
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;

    invoke-direct {v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;)V

    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 9
    iput-object p1, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 10
    const-class p2, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;

    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p2

    iput-object p2, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 11
    iput-object v0, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    goto :goto_0

    .line 12
    :cond_1
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    const-string v1, "unknown uri."

    invoke-virtual {p2, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    :goto_1
    if-eqz v0, :cond_2

    .line 13
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-object v0
.end method

.method public createNetPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p2, :cond_2

    .line 15
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    const/4 v1, 0x0

    .line 16
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-string v3, "[common]smb"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 17
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;

    invoke-direct {v2, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 18
    iput-object p1, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 19
    const-class p2, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;

    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p2

    iput-object p2, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 20
    iput-object v0, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    :goto_0
    move-object v0, v1

    goto :goto_1

    .line 21
    :cond_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "[common]http"

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 22
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;

    invoke-direct {v2, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 23
    iput-object p1, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 24
    const-class p2, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;

    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p2

    iput-object p2, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 25
    iput-object v0, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    goto :goto_0

    .line 26
    :cond_1
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    const-string p3, "unknown uri."

    invoke-virtual {p2, p3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    :goto_1
    if-eqz v0, :cond_2

    .line 27
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-object v0
.end method

.method public createNetPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;"
        }
    .end annotation

    const/4 p4, 0x0

    if-eqz p2, :cond_2

    .line 29
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    .line 30
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "[common]smb"

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 31
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;

    invoke-direct {v1, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 32
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 33
    const-class p2, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;

    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p2

    iput-object p2, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 34
    iput-object p4, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    :goto_0
    move-object p4, v0

    goto :goto_1

    .line 35
    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "[common]http"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 36
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;

    const/4 v2, 0x1

    invoke-direct {v1, p1, p2, p3, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)V

    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 37
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 38
    const-class p2, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;

    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p2

    iput-object p2, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 39
    iput-object p4, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    goto :goto_0

    .line 40
    :cond_1
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    const-string p3, "unknown uri."

    invoke-virtual {p2, p3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    :goto_1
    if-eqz p4, :cond_2

    .line 41
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    invoke-virtual {p2, p1, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    invoke-virtual {p2, p1, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-object p4
.end method

.method public deletePlaylist(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->delete()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 26
    .line 27
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 28
    .line 29
    .line 30
    const-class v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v1, "Name=?"

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    new-array v2, v2, [Ljava/lang/Object;

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    aput-object p1, v2, v3

    .line 43
    .line 44
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 53
    .line 54
    const-string v1, "deletePlaylist "

    .line 55
    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->restore()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_1

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->delete()V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 69
    .line 70
    new-instance v2, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p1, " initFromDb failed"

    .line 82
    .line 83
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 95
    .line 96
    new-instance v2, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string p1, " restore from db failed"

    .line 108
    .line 109
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :goto_0
    return-void
.end method

.method public get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    if-nez v0, :cond_5

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->restore()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 40
    .line 41
    new-instance v2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v3, "Playlist "

    .line 47
    .line 48
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p1, " initFromDb failed."

    .line 55
    .line 56
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return-object v1

    .line 67
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mContext:Landroid/content/Context;

    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->myfavourite:I

    .line 74
    .line 75
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mFavList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 86
    .line 87
    if-nez v0, :cond_2

    .line 88
    .line 89
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mFavList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->save()Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mFavList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 102
    .line 103
    const-string v0, "recreate fav playlist"

    .line 104
    .line 105
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p1

    .line 109
    :cond_3
    move-object v0, v1

    .line 110
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mContext:Landroid/content/Context;

    .line 111
    .line 112
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->recently_add_file:I

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_5

    .line 127
    .line 128
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mRecentAddFileList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 129
    .line 130
    if-nez v0, :cond_4

    .line 131
    .line 132
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mRecentAddFileList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 137
    .line 138
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->save()Ljava/lang/Long;

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mRecentAddFileList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 145
    .line 146
    const-string v0, "recreate recent Add File"

    .line 147
    .line 148
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p1

    .line 152
    :cond_5
    :goto_1
    return-object v0
.end method

.method public getAll()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->isScan()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    monitor-exit v0

    .line 32
    return-object v1

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_4

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    :cond_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_2

    .line 66
    .line 67
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 72
    .line 73
    iget-object v5, v5, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v6, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-eqz v5, :cond_1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->restore()Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_3

    .line 89
    .line 90
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 91
    .line 92
    iget-object v5, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 99
    .line 100
    new-instance v5, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v6, "getAll playlist "

    .line 106
    .line 107
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v3, " initFromDb failed."

    .line 116
    .line 117
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v4, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_4
    new-instance v1, Ljava/util/ArrayList;

    .line 129
    .line 130
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 131
    .line 132
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 137
    .line 138
    .line 139
    monitor-exit v0

    .line 140
    return-object v1

    .line 141
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 142
    throw v1
.end method

.method public getAllPersist()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/PlaylistModel;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->prepareForAllPlaylist()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mDefaultPlayer:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getStorePolicyByVersion(I)Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public getDefaultTaskExecutor()Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mTaskExecutor:Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFavPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mFavName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRecentAddlistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mRecentAddName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStorePolicyByVersion(I)Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mStorePolicyList:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 8
    .line 9
    return-object p1
.end method

.method public isAvailable()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public isFavorite(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mFavList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-ltz p1, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    :cond_0
    return v0
.end method

.method public memoryPlayRestore()Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mMemoryPlaylist:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    const-string v1, "playlist_pref"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_a

    .line 17
    .line 18
    const-string v3, "tmp_pl_name"

    .line 19
    .line 20
    invoke-interface {v0, v3, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const-string v4, "tmp_pl_clzimpl"

    .line 25
    .line 26
    invoke-interface {v0, v4, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    const-string v5, "tmp_pl_position"

    .line 31
    .line 32
    invoke-interface {v0, v5, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v3, :cond_a

    .line 37
    .line 38
    const-class v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 39
    .line 40
    invoke-virtual {v6}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    const-string v7, "1a2bppppppppp888"

    .line 49
    .line 50
    if-eqz v6, :cond_4

    .line 51
    .line 52
    const-string v6, "mp_pl_persist_type"

    .line 53
    .line 54
    invoke-interface {v0, v6, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    const/16 v6, 0x3ea

    .line 59
    .line 60
    if-ne v2, v6, :cond_3

    .line 61
    .line 62
    const-string v2, "mp_snapshots_id"

    .line 63
    .line 64
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-nez v0, :cond_1

    .line 69
    .line 70
    return-object v1

    .line 71
    :cond_1
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->restoreFromSnapshots(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-nez v0, :cond_2

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_2
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 79
    .line 80
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>()V

    .line 81
    .line 82
    .line 83
    iput-object v4, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 84
    .line 85
    iput-object v7, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    .line 86
    .line 87
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 88
    .line 89
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V

    .line 90
    .line 91
    .line 92
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 93
    .line 94
    iput-object v3, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 95
    .line 96
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->setName(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 100
    .line 101
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->initIfNeeded()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v5}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->setPosition(I)V

    .line 105
    .line 106
    .line 107
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mMemoryPlaylist:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 110
    .line 111
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 115
    .line 116
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mMemoryPlaylist:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 117
    .line 118
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    return-object v1

    .line 122
    :cond_3
    invoke-virtual {p0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {v0, v5}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->setPosition(I)V

    .line 127
    .line 128
    .line 129
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mMemoryPlaylist:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 130
    .line 131
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 132
    .line 133
    invoke-virtual {v1, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 137
    .line 138
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mMemoryPlaylist:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 139
    .line 140
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    return-object v0

    .line 144
    :cond_4
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_5

    .line 155
    .line 156
    return-object v1

    .line 157
    :cond_5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->prepareForAllPlaylist()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getAllPersist()Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    move-object v2, v1

    .line 169
    :cond_6
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    if-eqz v6, :cond_7

    .line 174
    .line 175
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 180
    .line 181
    iget-object v8, v6, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v8

    .line 187
    if-eqz v8, :cond_6

    .line 188
    .line 189
    move-object v2, v6

    .line 190
    goto :goto_0

    .line 191
    :cond_7
    if-nez v2, :cond_9

    .line 192
    .line 193
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 194
    .line 195
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;-><init>()V

    .line 196
    .line 197
    .line 198
    iput-object v4, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 199
    .line 200
    iput-object v7, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    .line 201
    .line 202
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-interface {v0, v7}, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;->restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    iput-object v0, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 211
    .line 212
    if-nez v0, :cond_8

    .line 213
    .line 214
    return-object v1

    .line 215
    :cond_8
    iput-object v3, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 216
    .line 217
    invoke-interface {v0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->setName(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    :cond_9
    iget-object v0, v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 221
    .line 222
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->initIfNeeded()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v2, v5}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->setPosition(I)V

    .line 226
    .line 227
    .line 228
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mMemoryPlaylist:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 229
    .line 230
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 231
    .line 232
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 236
    .line 237
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mMemoryPlaylist:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 238
    .line 239
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    return-object v2

    .line 243
    :cond_a
    return-object v1
.end method

.method public memoryPlaySave(Lcom/auraudio/music/smartplayer/meta/PlaylistModel;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "playlist_pref"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 17
    .line 18
    const-string v4, "tmp_pl_name"

    .line 19
    .line 20
    invoke-interface {v1, v4, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 21
    .line 22
    .line 23
    const-string v3, "tmp_pl_clzimpl"

    .line 24
    .line 25
    iget-object v4, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 28
    .line 29
    .line 30
    const-string v3, "tmp_pl_position"

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getPosition()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 37
    .line 38
    .line 39
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 40
    .line 41
    const-string v4, "memoryPlaySave 1"

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v4, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 47
    .line 48
    instance-of v5, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 49
    .line 50
    if-eqz v5, :cond_3

    .line 51
    .line 52
    const-string v4, "memoryPlaySave 2"

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v4, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 58
    .line 59
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 60
    .line 61
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPersistType:I

    .line 62
    .line 63
    const/16 v5, 0x3ea

    .line 64
    .line 65
    if-ne p1, v5, :cond_2

    .line 66
    .line 67
    const-string p1, "memoryPlaySave 3"

    .line 68
    .line 69
    invoke-virtual {v3, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getPlaylistFile()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->snapshots(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-nez p1, :cond_0

    .line 81
    .line 82
    return v2

    .line 83
    :cond_0
    const-string v2, "memoryPlaySave 4"

    .line 84
    .line 85
    invoke-virtual {v3, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    const/4 v2, 0x0

    .line 89
    const-string v5, "mp_snapshots_id"

    .line 90
    .line 91
    invoke-interface {v0, v5, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-eqz v0, :cond_1

    .line 96
    .line 97
    const-string v2, "memoryPlaySave 5"

    .line 98
    .line 99
    invoke-virtual {v3, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->deleteSnapshots(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    invoke-interface {v1, v5, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 106
    .line 107
    .line 108
    :cond_2
    const-string p1, "mp_pl_persist_type"

    .line 109
    .line 110
    iget v0, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPersistType:I

    .line 111
    .line 112
    invoke-interface {v1, p1, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_3
    invoke-interface {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 121
    .line 122
    const-string v3, "1a2bppppppppp888"

    .line 123
    .line 124
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->setName(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 128
    .line 129
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->save()Z

    .line 130
    .line 131
    .line 132
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 133
    .line 134
    invoke-interface {v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->setName(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    iput-object v0, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 138
    .line 139
    :goto_0
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    :cond_4
    return v2
.end method

.method public onInit(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->onInit(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->myfavourite:I

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mFavName:Ljava/lang/String;

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mContext:Landroid/content/Context;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->recently_add_file:I

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mRecentAddName:Ljava/lang/String;

    .line 31
    .line 32
    :try_start_0
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mStorePolicyList:Landroid/util/SparseArray;

    .line 33
    .line 34
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/SerializableStorePolicy;-><init>(Landroid/content/Context;)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-virtual {p1, v1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$DefaultPlayer;

    .line 51
    .line 52
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$DefaultPlayer;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mDefaultPlayer:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    .line 56
    .line 57
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 58
    .line 59
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mTaskExecutor:Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;

    .line 63
    .line 64
    new-instance p1, Lcom/activeandroid/query/Select;

    .line 65
    .line 66
    invoke-direct {p1}, Lcom/activeandroid/query/Select;-><init>()V

    .line 67
    .line 68
    .line 69
    const-class v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    :cond_0
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_2

    .line 88
    .line 89
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 96
    .line 97
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 103
    .line 104
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mFavName:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_1

    .line 111
    .line 112
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mFavList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 113
    .line 114
    :cond_1
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mRecentAddName:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_0

    .line 123
    .line 124
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mRecentAddFileList:Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_2
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->onStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onUpdate(IILcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V
    .locals 7

    .line 1
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string p2, "============ Start Playlist update ============"

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x0

    .line 24
    const/4 v2, 0x0

    .line 25
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    const/4 v4, 0x3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 37
    .line 38
    iget v3, v3, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    .line 39
    .line 40
    if-ge v3, v4, :cond_0

    .line 41
    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iput v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->countNeedToUpdate:I

    .line 46
    .line 47
    iput v1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->currentCount:I

    .line 48
    .line 49
    invoke-virtual {p0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->notifyUpdateStart(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    :cond_2
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    const/16 v2, 0x64

    .line 61
    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 69
    .line 70
    iget v3, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    .line 71
    .line 72
    if-ge v3, v4, :cond_2

    .line 73
    .line 74
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 75
    .line 76
    new-instance v5, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v6, "start update playlist : "

    .line 82
    .line 83
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    invoke-virtual {v3, v5}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget v5, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->currentCount:I

    .line 99
    .line 100
    const/4 v6, 0x1

    .line 101
    add-int/2addr v5, v6

    .line 102
    iput v5, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->currentCount:I

    .line 103
    .line 104
    iput v1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->stage:I

    .line 105
    .line 106
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 107
    .line 108
    iput-object v5, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->currentUpdatingPlaylist:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {p0, p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->notifyUpdateProgress(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->restore()Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    iput v6, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->stage:I

    .line 118
    .line 119
    const-string v6, "update playlist "

    .line 120
    .line 121
    if-eqz v5, :cond_3

    .line 122
    .line 123
    new-instance v5, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v6, " success."

    .line 137
    .line 138
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-virtual {v3, v5}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 149
    .line 150
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {v3, v5, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 156
    .line 157
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v3, v5, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_3
    new-instance v5, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v6, " failed, delete it."

    .line 177
    .line 178
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    invoke-virtual {v3, v5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->delete()V

    .line 189
    .line 190
    .line 191
    :goto_2
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->currentCount:I

    .line 192
    .line 193
    mul-int/lit8 v0, v0, 0x64

    .line 194
    .line 195
    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->countNeedToUpdate:I

    .line 196
    .line 197
    div-int/2addr v0, v2

    .line 198
    iput v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;->progress:I

    .line 199
    .line 200
    invoke-virtual {p0, p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->notifyUpdateProgress(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;)V

    .line 201
    .line 202
    .line 203
    goto/16 :goto_1

    .line 204
    .line 205
    :cond_4
    iput v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;->progress:I

    .line 206
    .line 207
    invoke-virtual {p0, p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->notifyUpdateProgress(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->notifyUpdateComplete(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V

    .line 211
    .line 212
    .line 213
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 214
    .line 215
    const-string p2, "============ End Playlist update ============"

    .line 216
    .line 217
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    return-void
.end method

.method public renamePlaylist(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    return v1

    .line 23
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->restore()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->logger:Lorg/apache/log4j/Logger;

    .line 30
    .line 31
    new-instance v0, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v2, "renamePlaylist "

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, " initFromDb failed."

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return v1

    .line 57
    :cond_1
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 58
    .line 59
    invoke-interface {v1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->rename(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    if-eqz p2, :cond_2

    .line 64
    .line 65
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 71
    .line 72
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 81
    .line 82
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->save()Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistAvail:Ljava/util/HashMap;

    .line 92
    .line 93
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2Playlist:Ljava/util/HashMap;

    .line 99
    .line 100
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->mName2PlaylistPersist:Ljava/util/HashMap;

    .line 106
    .line 107
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    :cond_2
    return p2
.end method

.method public version()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method
