.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mOpenedReadChannel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;",
            ">;"
        }
    .end annotation
.end field

.field private mOpenedWriteChannel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;",
            ">;"
        }
    .end annotation
.end field

.field private mPlaylistFileSystemCallback:Lcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;

.field private mPlaylistName:Ljava/lang/String;

.field private mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

.field private mProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

    .line 17
    .line 18
    const-string v0, "PersistenceManager"

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 25
    .line 26
    if-eqz v0, :cond_5

    .line 27
    .line 28
    const-string v1, "Playlist_MemoryPersistencePolicy"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findPolicyByName(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 35
    .line 36
    const-string v2, " not found."

    .line 37
    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->getDataAccessProvider()Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 45
    .line 46
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistFileSystemCallback:Lcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 49
    .line 50
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 51
    .line 52
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->exist(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    if-eqz p3, :cond_0

    .line 57
    .line 58
    and-int/lit8 p2, p2, 0x2

    .line 59
    .line 60
    if-eqz p2, :cond_1

    .line 61
    .line 62
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 63
    .line 64
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->clear(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    and-int/lit8 p2, p2, 0x1

    .line 69
    .line 70
    if-eqz p2, :cond_3

    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 73
    .line 74
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->ensurePlaylistExist(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    :cond_1
    :goto_0
    return-void

    .line 81
    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 82
    .line 83
    const-string p2, "ensurePlaylistExist failed in constor"

    .line 84
    .line 85
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p1

    .line 89
    :cond_3
    new-instance p2, Ljava/lang/UnsupportedOperationException;

    .line 90
    .line 91
    new-instance p3, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v0, "playlist "

    .line 97
    .line 98
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-direct {p2, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p2

    .line 115
    :cond_4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 116
    .line 117
    new-instance p2, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    const-string p3, "policy "

    .line 123
    .line 124
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw p1

    .line 141
    :cond_5
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 142
    .line 143
    const-string p2, "wtf?! Can\'t find PersistenceManager"

    .line 144
    .line 145
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p1
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private ensurePlaylistExist(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->create(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->close()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->close()V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistFileSystemCallback:Lcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;

    .line 46
    .line 47
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;->fileClosed(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public createReadChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public createWriteChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public delete()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->delete(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_1
    :goto_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->logger:Lorg/apache/log4j/Logger;

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "delete failed because of more than one opened channel of PlaylistFile "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public persistType()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->type()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public registerContentChangedCallback(Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->registerContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->rename(Ljava/lang/String;Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_1
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->logger:Lorg/apache/log4j/Logger;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v1, "more than one opened channel of PlaylistFile "

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    return p1
.end method

.method public unregisterContentChangedCallback(Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->unregisterContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
