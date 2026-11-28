.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;
    }
.end annotation


# static fields
.field public static final MY_NAME:Ljava/lang/String; = "Playlist_DatabasePersistencePolicy"

.field public static final MY_TPYE:I = 0x3e9

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

.field private myProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->myProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public clear(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->clear(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public create(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createPlaylistIfNotExist(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public delete(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->delete(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public exist(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->exist(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getDataAccessProvider()Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->myProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Playlist_DatabasePersistencePolicy"

    .line 2
    .line 3
    return-object v0
.end method

.method public rename(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->rename(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public type()I
    .locals 1

    const/16 v0, 0x3e9

    return v0
.end method
