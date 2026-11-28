.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$WriteChannel;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;
    }
.end annotation


# static fields
.field public static final PER_LOAD_COUNTS:I = 0x1e

.field public static final PER_LOAD_COUNTS_LARGE:I = 0x1e

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mOpenedReadChannel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;",
            ">;"
        }
    .end annotation
.end field

.field private mOpenedWriteChannel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$WriteChannel;",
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
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p2, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

    .line 10
    .line 11
    new-instance p2, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

    .line 17
    .line 18
    const-string p2, "PersistenceManager"

    .line 19
    .line 20
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 25
    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    const-string v0, "Playlist_SmartLinkPersistencePolicy"

    .line 29
    .line 30
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findPolicyByName(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 35
    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->getDataAccessProvider()Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 43
    .line 44
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistFileSystemCallback:Lcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 50
    .line 51
    new-instance p2, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string p3, "policy "

    .line 57
    .line 58
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string p3, " not found."

    .line 65
    .line 66
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p1

    .line 77
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 78
    .line 79
    const-string p2, "wtf?! Can\'t find PersistenceManager"

    .line 80
    .line 81
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;->close()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$WriteChannel;

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$WriteChannel;->close()V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistFileSystemCallback:Lcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;

    .line 46
    .line 47
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;->fileClosed(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 53
    .line 54
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->clear(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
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
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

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
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$WriteChannel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$WriteChannel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->logger:Lorg/apache/log4j/Logger;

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
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public persistType()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->rename(Ljava/lang/String;Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 29
    .line 30
    :cond_1
    return v0

    .line 31
    :cond_2
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->logger:Lorg/apache/log4j/Logger;

    .line 32
    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v1, "mOpenedReadChannel "

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedReadChannel:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, ", mOpenedWriteChannel "

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mOpenedWriteChannel:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance v0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v1, "rename failed because of more than one opened channel of PlaylistFile "

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const/4 p1, 0x0

    .line 96
    return p1
.end method

.method public unregisterContentChangedCallback(Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;->mPlaylistName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->unregisterContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
