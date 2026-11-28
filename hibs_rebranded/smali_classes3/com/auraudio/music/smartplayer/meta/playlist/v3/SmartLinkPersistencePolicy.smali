.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;
    }
.end annotation


# static fields
.field public static final MY_NAME:Ljava/lang/String; = "Playlist_SmartLinkPersistencePolicy"

.field public static final MY_TPYE:I = 0x3ec

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

.field private myProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->logger:Lorg/apache/log4j/Logger;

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
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->myProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public clear(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->reset(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public create(Ljava/lang/String;)Z
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "SmartLink don\'t support void create(String name)"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public delete(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->delete(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public exist(Ljava/lang/String;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public getDataAccessProvider()Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->myProvider:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public isHibyClientLoad()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->isClientSyncAllSong()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Playlist_SmartLinkPersistencePolicy"

    .line 2
    .line 3
    return-object v0
.end method

.method public rename(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "SmartLink don\'t support boolean rename(String oldName, String newName)"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "SmartLink don\'t support GenenicPlaylist restore(String name)"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public type()I
    .locals 1

    const/16 v0, 0x3ec

    return v0
.end method
