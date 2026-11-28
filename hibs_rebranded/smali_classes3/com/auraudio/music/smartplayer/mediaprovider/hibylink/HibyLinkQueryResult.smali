.class public Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E::",
        "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
        ">",
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
        "TE;>;"
    }
.end annotation


# static fields
.field private static final ListType_Filelist:I = 0x2

.field private static final ListType_Playlist:I = 0x1

.field private static final ListType_Songlist:I

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mCurSize:I

.field private mFileAudioList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;"
        }
    .end annotation
.end field

.field private mFileList:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

.field private mListType:I

.field protected mMediaInfos:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "TE;>;"
        }
    .end annotation
.end field

.field private mPlaylist:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

.field private mPlaylistName:Ljava/lang/String;

.field private mRealSize:I

.field private mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult<",
            "TE;>.SizeData;"
        }
    .end annotation
.end field

.field private mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field private nameList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private tag:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 6
    .line 7
    const/4 p1, -0x1

    .line 8
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mCurSize:I

    .line 9
    .line 10
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mRealSize:I

    .line 11
    .line 12
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 13
    .line 14
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 18
    .line 19
    new-instance p1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 25
    .line 26
    new-instance p1, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 32
    .line 33
    new-instance p1, Landroid/util/SparseArray;

    .line 34
    .line 35
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 39
    .line 40
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->checkDeleteAudioResult(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->reset(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1002(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mRealSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1302(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->updateData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->checkDeletePlaylistResult(Ljava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->checkAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->checkFileList(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->checkListInfo(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mCurSize:I

    .line 2
    .line 3
    return p1
.end method

.method private checkAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->curSize:I

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getRealSize()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->realSize:I

    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->updateData()V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$17;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$17;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method private checkDeleteAudioResult(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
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
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-eqz p2, :cond_1

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-ne p2, p3, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    :cond_1
    const-string p2, "1#1@[01]"

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_4

    .line 34
    .line 35
    const-string p2, "2#1@[05]"

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_4

    .line 42
    .line 43
    const-string p2, "2#1@[03]"

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-nez p2, :cond_4

    .line 50
    .line 51
    const-string p2, "2#1@[04]"

    .line 52
    .line 53
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-nez p2, :cond_4

    .line 58
    .line 59
    const-string p2, "4#1@[03]"

    .line 60
    .line 61
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-nez p2, :cond_4

    .line 66
    .line 67
    const-string p2, "4#1@[04]"

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-eqz p2, :cond_2

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    const-string p2, "1#1@[08]"

    .line 77
    .line 78
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-nez p2, :cond_3

    .line 83
    .line 84
    const-string p2, "1#1@[09]"

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-nez p2, :cond_3

    .line 91
    .line 92
    const-string p2, "2#1@[02]"

    .line 93
    .line 94
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_4

    .line 99
    .line 100
    :cond_3
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->PlayListAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 101
    .line 102
    :cond_4
    :goto_1
    invoke-static {v0, v2, v1}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method private checkDeletePlaylistResult(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Playlist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    const-string v1, "1#0@[02]"

    .line 4
    .line 5
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v1, "1#0@[05]"

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Album:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const-string v1, "1#0@[03]"

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Artist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const-string v1, "1#0@[04]"

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Style:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const-string v1, "2#0@[06]"

    .line 46
    .line 47
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_4

    .line 52
    .line 53
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->File:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 54
    .line 55
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 56
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private checkFileList(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileList:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileList:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->loadAllFromCache()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 v0, 0x0

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ge v0, v1, :cond_1

    .line 28
    .line 29
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    const-string v3, "m3u"

    .line 50
    .line 51
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_0

    .line 56
    .line 57
    const-string v3, "m3u8"

    .line 58
    .line 59
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_0

    .line 64
    .line 65
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 66
    .line 67
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iput v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->curSize:I

    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    iput v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->realSize:I

    .line 92
    .line 93
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->updateData()V

    .line 94
    .line 95
    .line 96
    :cond_2
    return-void
.end method

.method private checkListInfo(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylist:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->getSize()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->curSize:I

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->getRealSize()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->realSize:I

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->updateData()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method private loadAlbum()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->isWhereEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$18;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$18;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllAlbumPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->getWhereSize()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-ne v1, v2, :cond_3

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->elements()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 44
    .line 45
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 46
    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v2, "Artist"

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_1

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Ljava/lang/String;

    .line 68
    .line 69
    const/16 v1, 0x15

    .line 70
    .line 71
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 72
    .line 73
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$19;

    .line 83
    .line 84
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$19;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylistListForArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    const-string v2, "Style"

    .line 92
    .line 93
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_3

    .line 98
    .line 99
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Ljava/lang/String;

    .line 104
    .line 105
    const/16 v1, 0x16

    .line 106
    .line 107
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 108
    .line 109
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$20;

    .line 119
    .line 120
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$20;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylistListForStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_2
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 128
    .line 129
    if-eqz v1, :cond_3

    .line 130
    .line 131
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 132
    .line 133
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const-string v3, "Name"

    .line 138
    .line 139
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_3

    .line 144
    .line 145
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    check-cast v0, Ljava/lang/String;

    .line 150
    .line 151
    const/16 v1, 0xd

    .line 152
    .line 153
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 154
    .line 155
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 156
    .line 157
    const-string v3, "1"

    .line 158
    .line 159
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$21;

    .line 167
    .line 168
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$21;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 169
    .line 170
    .line 171
    invoke-interface {v1, v0, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->searchTypePlaylist(Ljava/lang/String;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 172
    .line 173
    .line 174
    :cond_3
    :goto_0
    return-void
.end method

.method private loadArtist()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->isWhereEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$22;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$22;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllArtistPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->getWhereSize()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v3, 0x1

    .line 32
    if-ne v1, v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->elements()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 43
    .line 44
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-string v3, "Name"

    .line 55
    .line 56
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Ljava/lang/String;

    .line 67
    .line 68
    const/16 v1, 0xd

    .line 69
    .line 70
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 71
    .line 72
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 73
    .line 74
    const-string v3, "0"

    .line 75
    .line 76
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$23;

    .line 84
    .line 85
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$23;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v1, v0, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->searchTypePlaylist(Ljava/lang/String;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 89
    .line 90
    .line 91
    :cond_1
    :goto_0
    return-void
.end method

.method private loadAudioInfo()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->isWhereEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$7;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$7;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllSongPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->getWhereSize()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const-string v2, "Style"

    .line 33
    .line 34
    const-string v3, "Artist"

    .line 35
    .line 36
    const-string v4, "Album"

    .line 37
    .line 38
    const/4 v5, 0x1

    .line 39
    const/4 v6, 0x2

    .line 40
    const/4 v7, 0x0

    .line 41
    if-ne v1, v5, :cond_8

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->elements()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 52
    .line 53
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 54
    .line 55
    if-eqz v1, :cond_7

    .line 56
    .line 57
    move-object v1, v0

    .line 58
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;->key()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_1

    .line 69
    .line 70
    iput v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 71
    .line 72
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Ljava/lang/String;

    .line 77
    .line 78
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 79
    .line 80
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$8;

    .line 88
    .line 89
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$8;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_0

    .line 96
    .line 97
    :cond_1
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_2

    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Ljava/lang/String;

    .line 108
    .line 109
    iput v7, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 110
    .line 111
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 112
    .line 113
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$9;

    .line 121
    .line 122
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$9;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 123
    .line 124
    .line 125
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getArtistPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 126
    .line 127
    .line 128
    goto/16 :goto_0

    .line 129
    .line 130
    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_3

    .line 135
    .line 136
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Ljava/lang/String;

    .line 141
    .line 142
    iput v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 143
    .line 144
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 145
    .line 146
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$10;

    .line 154
    .line 155
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$10;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getStylePlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 159
    .line 160
    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_3
    const-string v2, "Songlist"

    .line 164
    .line 165
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-eqz v2, :cond_4

    .line 170
    .line 171
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Ljava/lang/String;

    .line 176
    .line 177
    const/4 v1, 0x3

    .line 178
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 179
    .line 180
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 181
    .line 182
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$11;

    .line 190
    .line 191
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$11;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 192
    .line 193
    .line 194
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getSongListPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 195
    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :cond_4
    const-string v2, "CurrentList"

    .line 200
    .line 201
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-eqz v0, :cond_b

    .line 206
    .line 207
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    check-cast v0, Ljava/lang/String;

    .line 212
    .line 213
    if-eqz v0, :cond_b

    .line 214
    .line 215
    const-string v1, ""

    .line 216
    .line 217
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    if-nez v1, :cond_b

    .line 222
    .line 223
    const-string v1, "2#0@[06]"

    .line 224
    .line 225
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    if-eqz v1, :cond_5

    .line 230
    .line 231
    iput v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 232
    .line 233
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 238
    .line 239
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$12;

    .line 243
    .line 244
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$12;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 245
    .line 246
    .line 247
    invoke-interface {v1, v2, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;)V

    .line 248
    .line 249
    .line 250
    goto/16 :goto_0

    .line 251
    .line 252
    :cond_5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 253
    .line 254
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 255
    .line 256
    .line 257
    const-string v2, "[SmartLink]"

    .line 258
    .line 259
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    if-nez v1, :cond_6

    .line 274
    .line 275
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->createSmartLink(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    :cond_6
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->checkAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 280
    .line 281
    .line 282
    goto/16 :goto_0

    .line 283
    .line 284
    :cond_7
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 285
    .line 286
    if-eqz v1, :cond_b

    .line 287
    .line 288
    move-object v1, v0

    .line 289
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 290
    .line 291
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;->key()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    check-cast v1, Ljava/lang/String;

    .line 300
    .line 301
    const-string v2, "Name"

    .line 302
    .line 303
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_b

    .line 308
    .line 309
    const/16 v0, 0xd

    .line 310
    .line 311
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 312
    .line 313
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 314
    .line 315
    const-string v2, "4"

    .line 316
    .line 317
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$13;

    .line 325
    .line 326
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$13;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->searchAllSongPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 330
    .line 331
    .line 332
    goto/16 :goto_0

    .line 333
    .line 334
    :cond_8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->getWhereSize()I

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    if-ne v1, v6, :cond_b

    .line 339
    .line 340
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    if-eqz v1, :cond_a

    .line 353
    .line 354
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 355
    .line 356
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    check-cast v1, Ljava/lang/String;

    .line 361
    .line 362
    if-eqz v3, :cond_9

    .line 363
    .line 364
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 365
    .line 366
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    check-cast v0, Ljava/lang/String;

    .line 371
    .line 372
    const/16 v2, 0x15

    .line 373
    .line 374
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 375
    .line 376
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 377
    .line 378
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 382
    .line 383
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$14;

    .line 391
    .line 392
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$14;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 393
    .line 394
    .line 395
    invoke-interface {v2, v0, v1, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylistForArtist(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 396
    .line 397
    .line 398
    goto :goto_0

    .line 399
    :cond_9
    if-eqz v0, :cond_b

    .line 400
    .line 401
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 402
    .line 403
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    check-cast v0, Ljava/lang/String;

    .line 408
    .line 409
    const/16 v2, 0x16

    .line 410
    .line 411
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 412
    .line 413
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 414
    .line 415
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 419
    .line 420
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$15;

    .line 428
    .line 429
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$15;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 430
    .line 431
    .line 432
    invoke-interface {v2, v0, v1, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylistForStyle(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 433
    .line 434
    .line 435
    goto :goto_0

    .line 436
    :cond_a
    if-eqz v3, :cond_b

    .line 437
    .line 438
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 439
    .line 440
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    check-cast v0, Ljava/lang/String;

    .line 445
    .line 446
    iput v7, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 447
    .line 448
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 449
    .line 450
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$16;

    .line 458
    .line 459
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$16;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 460
    .line 461
    .line 462
    invoke-interface {v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getArtistPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 463
    .line 464
    .line 465
    :cond_b
    :goto_0
    return-void
.end method

.method private loadPlaylist()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->isWhereEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$26;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$26;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method private loadStyle()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->isWhereEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$24;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$24;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllStylePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->getWhereSize()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v3, 0x1

    .line 32
    if-ne v1, v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;->elements()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 44
    .line 45
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 46
    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v3, "Name"

    .line 56
    .line 57
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Ljava/lang/String;

    .line 68
    .line 69
    const/16 v1, 0xd

    .line 70
    .line 71
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->tag:I

    .line 72
    .line 73
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->nameList:Ljava/util/List;

    .line 74
    .line 75
    const-string v3, "2"

    .line 76
    .line 77
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$25;

    .line 85
    .line 86
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$25;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v1, v0, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->searchTypePlaylist(Ljava/lang/String;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 90
    .line 91
    .line 92
    :cond_1
    :goto_0
    return-void
.end method

.method private reset(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->curSize:I

    .line 5
    .line 6
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mCurSize:I

    .line 7
    .line 8
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->realSize:I

    .line 9
    .line 10
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mRealSize:I

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 15
    .line 16
    .line 17
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    if-eq v0, p1, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x2

    .line 25
    if-eq v0, p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileList:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 29
    .line 30
    if-eqz p1, :cond_4

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->reset()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylist:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 37
    .line 38
    if-eqz p1, :cond_4

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v1, "[SmartLink]"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-nez v0, :cond_3

    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->createSmartLink(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    :cond_3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 77
    .line 78
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->checkAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->resumeGetItems()V

    .line 84
    .line 85
    .line 86
    :cond_4
    :goto_0
    return-void
.end method

.method private updateData()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 2
    .line 3
    iget v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->curSize:I

    .line 4
    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 13
    .line 14
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$28;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$28;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$27;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$27;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 49
    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public checkIfLoaded()Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mCurSize:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, -0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    iget v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mRealSize:I

    .line 8
    .line 9
    if-ne v3, v2, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    iget v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mRealSize:I

    .line 13
    .line 14
    if-eq v0, v2, :cond_1

    .line 15
    .line 16
    return v1

    .line 17
    :cond_1
    const/4 v0, 0x1

    .line 18
    return v0
.end method

.method public clear()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileList:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 18
    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->reset()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylist:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 38
    .line 39
    .line 40
    :cond_3
    :goto_0
    return-void
.end method

.method public delete(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->deleteAll(Ljava/util/List;)Z

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public deleteAll(Ljava/util/List;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-ge v1, v2, :cond_1

    .line 45
    .line 46
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;->uuid()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylistName:Ljava/lang/String;

    .line 67
    .line 68
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$6;

    .line 69
    .line 70
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$6;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {p1, v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->deleteFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)V

    .line 74
    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    return p1

    .line 78
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 83
    .line 84
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 85
    .line 86
    .line 87
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$5;

    .line 88
    .line 89
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$5;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v0, v2, p1, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->deletePlaylists(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    new-instance v0, Ljava/util/ArrayList;

    .line 97
    .line 98
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    :cond_5
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_6

    .line 110
    .line 111
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Ljava/lang/Integer;

    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 122
    .line 123
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    if-eqz v2, :cond_5

    .line 128
    .line 129
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 142
    .line 143
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$4;

    .line 148
    .line 149
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 150
    .line 151
    .line 152
    invoke-interface {p1, v2, v0, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->deleteFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)V

    .line 153
    .line 154
    .line 155
    :goto_2
    return v1
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    if-nez v1, :cond_c

    .line 4
    iget v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    const/4 v4, 0x0

    if-eqz v2, :cond_8

    const/4 v5, 0x1

    if-eq v2, v5, :cond_2

    const/4 v5, 0x2

    if-eq v2, v5, :cond_0

    goto/16 :goto_1

    .line 5
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_c

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-le v2, p1, :cond_c

    if-ne v0, v3, :cond_1

    .line 6
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v1, v2, v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 8
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_1

    .line 9
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylist:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v2, :cond_c

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->getSize()I

    move-result v2

    if-le v2, p1, :cond_c

    .line 10
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylist:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->getPlaylist(I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v2

    if-nez v2, :cond_3

    return-object v4

    .line 11
    :cond_3
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v3

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    move-result-object v4

    invoke-interface {v4, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 13
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getRealSize()I

    move-result v9

    .line 14
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    if-ne v0, v3, :cond_4

    .line 15
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v10

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v5, v1

    invoke-direct/range {v5 .. v10}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/Album;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    goto :goto_0

    .line 16
    :cond_4
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    if-ne v0, v3, :cond_5

    .line 17
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    invoke-direct {v1, v6, v9, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    goto :goto_0

    .line 18
    :cond_5
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    if-ne v0, v3, :cond_6

    .line 19
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    invoke-direct {v1, v6, v9, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    goto :goto_0

    .line 20
    :cond_6
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-ne v0, v3, :cond_7

    move-object v1, v2

    .line 21
    :cond_7
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_1

    .line 22
    :cond_8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v2, :cond_c

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v2

    if-le v2, p1, :cond_c

    .line 23
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne v0, v2, :cond_a

    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v1

    if-nez v1, :cond_9

    return-object v4

    .line 25
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setProvider(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 26
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_1

    :cond_a
    if-ne v0, v3, :cond_c

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v0

    if-nez v0, :cond_b

    return-object v4

    .line 28
    :cond_b
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setProvider(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 29
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-direct {v1, v2, v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 30
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_c
    :goto_1
    if-eqz v1, :cond_d

    .line 31
    move-object v0, v1

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)V

    :cond_d
    return-object v1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public getFileAudioList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMultiFileImpl()Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileList:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMultiPlaylist()Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylist:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object v0
.end method

.method public indexOf(Ljava/lang/Object;)I
    .locals 3

    const/4 v0, -0x1

    if-eqz p1, :cond_2

    .line 11
    instance-of v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->size()I

    move-result v2

    if-ge v1, v2, :cond_2

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-ne p1, v2, :cond_1

    .line 14
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setIndex(I)V

    move v0, v1

    goto :goto_1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    return v0
.end method

.method public indexOf(Ljava/lang/String;)I
    .locals 4

    const/4 v0, -0x1

    if-eqz p1, :cond_5

    .line 1
    const-string v1, ""

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_3

    .line 2
    :cond_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    const/4 v3, 0x2

    if-eq v1, v3, :cond_1

    goto :goto_3

    .line 3
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    if-eqz v1, :cond_5

    .line 4
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v2, v1, :cond_5

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    if-eqz v1, :cond_2

    .line 6
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;->uuid()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    :goto_1
    move v0, v2

    goto :goto_3

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 7
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v1, :cond_5

    .line 8
    :goto_2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v1

    if-ge v2, v1, :cond_5

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v1

    if-eqz v1, :cond_4

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_5
    :goto_3
    return v0
.end method

.method public isFileList()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public isSongList()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public lastIndexOf(Ljava/lang/Object;)I
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    instance-of v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ge v1, v2, :cond_2

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-ne p1, v2, :cond_1

    .line 23
    .line 24
    move-object v0, p1

    .line 25
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setIndex(I)V

    .line 28
    .line 29
    .line 30
    move v0, v1

    .line 31
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    :goto_1
    return v0
.end method

.method public loadAsync()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 10
    .line 11
    .line 12
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    if-eq v0, v1, :cond_5

    .line 15
    .line 16
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 17
    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->loadAlbum()V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 33
    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 37
    .line 38
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->loadArtist()V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 43
    .line 44
    if-ne v0, v1, :cond_3

    .line 45
    .line 46
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 47
    .line 48
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->loadStyle()V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 53
    .line 54
    if-ne v0, v1, :cond_4

    .line 55
    .line 56
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 57
    .line 58
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->loadPlaylist()V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 63
    .line 64
    const-string v1, "wtf?!"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_5
    :goto_0
    const/4 v0, 0x0

    .line 71
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 72
    .line 73
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->loadAudioInfo()V

    .line 74
    .line 75
    .line 76
    :goto_1
    return-void
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, ""

    .line 7
    .line 8
    return-object v0
.end method

.method public realSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mRealSize:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    return v0
.end method

.method public release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSizeData:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->curSize:I

    .line 5
    .line 6
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mCurSize:I

    .line 7
    .line 8
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->realSize:I

    .line 9
    .line 10
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mRealSize:I

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 15
    .line 16
    .line 17
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-eq v0, v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    if-eq v0, v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileList:Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->delete()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylist:Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->delete()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->delete()V

    .line 49
    .line 50
    .line 51
    :cond_3
    :goto_0
    return-void
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->removeAll(Ljava/util/List;)Z

    return-object v0
.end method

.method public bridge synthetic remove(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 2

    .line 2
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 3
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->indexOf(Ljava/lang/Object;)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public removeAll(Ljava/util/List;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mListType:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz v1, :cond_4

    .line 10
    .line 11
    if-eq v1, v2, :cond_3

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    if-eq v1, v0, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-ge v1, v2, :cond_1

    .line 49
    .line 50
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mFileAudioList:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;->uuid()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mPlaylistName:Ljava/lang/String;

    .line 71
    .line 72
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$3;

    .line 73
    .line 74
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p1, v1, v0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->deleteFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 86
    .line 87
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 88
    .line 89
    .line 90
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$2;

    .line 91
    .line 92
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->deletePlaylists(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V

    .line 96
    .line 97
    .line 98
    :goto_1
    const/4 p1, 0x0

    .line 99
    return p1

    .line 100
    :cond_4
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_6

    .line 109
    .line 110
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 121
    .line 122
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-eqz v1, :cond_5

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mSonglist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$1;

    .line 147
    .line 148
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 149
    .line 150
    .line 151
    invoke-interface {p1, v1, v0, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->removeFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;)V

    .line 152
    .line 153
    .line 154
    return v2
.end method

.method public removeRange(II)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    :goto_0
    if-gt p1, p2, :cond_0

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->removeAll(Ljava/util/List;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->mCurSize:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    return v0
.end method
