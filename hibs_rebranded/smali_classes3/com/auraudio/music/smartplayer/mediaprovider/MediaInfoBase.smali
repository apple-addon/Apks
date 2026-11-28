.class public abstract Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;


# static fields
.field public static final OWNER_MEDIA_STORE:I = 0x1

.field public static final OWNER_PLAYLIST:I = 0x2

.field public static final OWNER_UNKNOWN:I = -0x1

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field protected mIndexInList:I

.field protected mOwnerName:Ljava/lang/String;

.field protected mOwnerType:I

.field protected mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

.field protected mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;"
        }
    .end annotation
.end field

.field private mResultModCount:I

.field protected myUri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mIndexInList:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mResultModCount:I

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mOwnerType:I

    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p0}, Ljava/util/AbstractList;->indexOf(Ljava/lang/Object;)I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)V

    return-void
.end method

.method public attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;I)V"
        }
    .end annotation

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mIndexInList:I

    return-void
.end method

.method public attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;IILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;II",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 5
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mIndexInList:I

    .line 6
    iput p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mOwnerType:I

    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mOwnerName:Ljava/lang/String;

    return-void
.end method

.method public belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public canPlay(Lcom/auraudio/music/smartplayer/player/IPlayer;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public exist()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public getHibyUri()Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->myUri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->myUri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->onCreateHibyUri()Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->myUri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit p0

    .line 20
    goto :goto_2

    .line 21
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v0

    .line 23
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->myUri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 24
    .line 25
    return-object v0
.end method

.method public indexInResult()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mIndexInList:I

    .line 2
    .line 3
    return v0
.end method

.method public isCloudAudio()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public meta(I)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public myQueryResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 2
    .line 3
    return-object v0
.end method

.method public onCreateHibyUri()Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public ownerName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mOwnerName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public ownerType()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mOwnerType:I

    .line 2
    .line 3
    return v0
.end method

.method public play()V
    .locals 2

    .line 3
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "MediaInfoBase can\'t be play"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 1

    .line 4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "MediaInfoBase can\'t be play with PrepareAudioPlayCallback"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public play(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "MediaInfoBase can\'t be play"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public play(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 0

    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "MediaInfoBase can\'t be play with PrepareAudioPlayCallback"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mIndexInList:I

    .line 2
    .line 3
    return-void
.end method

.method public setProvider(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 2
    .line 3
    return-void
.end method
