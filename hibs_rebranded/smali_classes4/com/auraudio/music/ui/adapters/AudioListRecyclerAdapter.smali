.class public Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Landroid/widget/SectionIndexer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerItemClickListener;,
        Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "Landroid/view/View$OnLongClickListener;",
        "Landroid/widget/SectionIndexer;"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AllSongPlaylistRecycler"


# instance fields
.field private artistDbName:Ljava/lang/String;

.field private cacheDatas:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private data_source:I

.field private isCurrentStatistics:Z

.field private lastSize:I

.field private mArtistName:Ljava/lang/String;

.field private mContext:Landroid/content/Context;

.field private mIsSlidingWindowEnabled:Z

.field protected mListener:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerItemClickListener;

.field protected mLongClickListener:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;

.field private mMap_ItemModel:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public mOptionListener:Landroid/view/View$OnClickListener;

.field private mSections:Ljava/lang/String;

.field private requestBuilder:LI2/f;

.field private unknowName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->isCurrentStatistics:Z

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->lastSize:I

    .line 15
    .line 16
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->data_source:I

    .line 17
    .line 18
    new-instance v1, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->cacheDatas:Ljava/util/HashMap;

    .line 24
    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mIsSlidingWindowEnabled:Z

    .line 26
    .line 27
    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 30
    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 42
    .line 43
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 48
    .line 49
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 50
    .line 51
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    const v0, 0x7f130737

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-class p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 69
    .line 70
    invoke-virtual {p1, p2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, LI2/f;->g0()LI2/f;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    sget-object p2, LO2/c;->c:LO2/c;

    .line 79
    .line 80
    invoke-virtual {p1, p2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    const v0, 0x7f080492

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, v0}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p1, p2}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    new-instance p2, LI5/a;

    .line 100
    .line 101
    invoke-direct {p2}, LI5/a;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p2}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 109
    .line 110
    return-void
.end method

.method public static getAudioInfoInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    move-object v1, p0

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 38
    .line 39
    if-nez p0, :cond_2

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :cond_3
    :goto_0
    return-object v1
.end method

.method private getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getAudioInfoInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->cacheDatas:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->cacheDatas:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 34
    .line 35
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    const/4 p1, 0x0

    .line 40
    return-object p1

    .line 41
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->cacheDatas:Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    new-instance p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 51
    .line 52
    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 53
    .line 54
    .line 55
    return-object p1
.end method

.method private getLastSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->lastSize:I

    .line 2
    .line 3
    return v0
.end method

.method private isOnlineMmq(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const-string v2, "[tidal]"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    if-ne p1, v1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    :cond_0
    return v0
.end method


# virtual methods
.method public getDefaultCover()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f080492

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public getItemCount()I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->data_source:I

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    if-ne v0, v2, :cond_4

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-lez v0, :cond_3

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v2, "[]"

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_3

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->lastSize:I

    .line 52
    .line 53
    const/4 v0, 0x0

    .line 54
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-ge v1, v2, :cond_2

    .line 61
    .line 62
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 63
    .line 64
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2, v1}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    if-nez v2, :cond_0

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v2, v1}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 86
    .line 87
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    const-string v3, "unknown"

    .line 96
    .line 97
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_1

    .line 102
    .line 103
    add-int/lit8 v0, v0, 0x1

    .line 104
    .line 105
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    iget v1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->lastSize:I

    .line 109
    .line 110
    sub-int/2addr v1, v0

    .line 111
    iput v1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->lastSize:I

    .line 112
    .line 113
    :cond_3
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getLastSize()I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    return v0

    .line 118
    :cond_4
    iget v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->data_source:I

    .line 119
    .line 120
    const/4 v2, 0x5

    .line 121
    if-ne v0, v2, :cond_6

    .line 122
    .line 123
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 124
    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    const/16 v1, 0x64

    .line 132
    .line 133
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    return v0

    .line 138
    :cond_5
    return v1

    .line 139
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 140
    .line 141
    if-eqz v0, :cond_7

    .line 142
    .line 143
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    :cond_7
    return v1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getPositionForSection(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-boolean v2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mIsSlidingWindowEnabled:Z

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->getPositionForSection(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getSections()[Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-ltz p1, :cond_1

    .line 20
    .line 21
    array-length v2, v0

    .line 22
    if-ge p1, v2, :cond_1

    .line 23
    .line 24
    aget-object p1, v0, p1

    .line 25
    .line 26
    check-cast p1, Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/fragment/L0;->getPositionForSection(ILcom/auraudio/music/smartplayer/medialist/MediaList;Z)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    :cond_1
    :goto_0
    return v1
.end method

.method public getSectionForPosition(I)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getSections()[Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSectionsInSpecialSort()[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 8

    .line 10
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    move-result-object v0

    if-nez v0, :cond_0

    .line 11
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mIsSlidingWindowEnabled:Z

    if-nez v1, :cond_0

    return-void

    .line 12
    :cond_0
    check-cast p1, LH4/u;

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-nez v0, :cond_1

    .line 13
    iget-object p2, p1, LH4/u;->n:Landroid/widget/LinearLayout;

    invoke-virtual {p2, v2}, Landroid/view/View;->setVisibility(I)V

    .line 14
    iget-object p2, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    const-string v0, ""

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    iget-object p2, p1, LH4/u;->c:Landroid/widget/TextView;

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    iget-object p2, p1, LH4/u;->f:Landroid/widget/ImageView;

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 17
    iget-object p2, p1, LH4/u;->h:Landroid/widget/CheckBox;

    invoke-virtual {p2, v2}, Landroid/view/View;->setVisibility(I)V

    .line 18
    iget-object p2, p1, LH4/u;->g:Landroid/widget/ImageView;

    invoke-virtual {p2, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 19
    iget-object p2, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v0

    const v1, 0x7f080492

    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 20
    iget-object p2, p1, LH4/u;->l:Landroid/widget/ImageView;

    invoke-virtual {p2, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 21
    iget-object p1, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    return-void

    .line 22
    :cond_1
    iget-boolean v3, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->isCurrentStatistics:Z

    if-eqz v3, :cond_2

    .line 23
    iget-object v2, p1, LH4/u;->o:Landroid/widget/TextView;

    iget v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPlayCount:I

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    iget-object v2, p1, LH4/u;->n:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    .line 25
    :cond_2
    iget-object v3, p1, LH4/u;->n:Landroid/widget/LinearLayout;

    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    :goto_0
    iget-boolean v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mIsMmq:Z

    if-nez v2, :cond_3

    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->isOnlineMmq(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    move-result v2

    if-eqz v2, :cond_4

    :cond_3
    const/4 v1, 0x1

    .line 27
    :cond_4
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    move-result-object v2

    .line 28
    iget-object v3, p1, LH4/u;->a:Landroid/view/View;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 29
    iget-object v3, p1, LH4/u;->h:Landroid/widget/CheckBox;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 30
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "show mllPlayCountContainer isCurrentStatistics:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v4, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->isCurrentStatistics:Z

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "lwp"

    invoke-static {v4, v3}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mContext:Landroid/content/Context;

    iget-object v4, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    iget-object v5, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    invoke-static {v3, v4, v5}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 32
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mContext:Landroid/content/Context;

    iget-object v4, p1, LH4/u;->c:Landroid/widget/TextView;

    iget-object v5, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    invoke-static {v3, v4, v5}, LH4/u;->c(Landroid/content/Context;Landroid/widget/TextView;Ljava/lang/String;)V

    .line 33
    iget-object v3, p1, LH4/u;->f:Landroid/widget/ImageView;

    iget v4, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    iget v5, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    iget-wide v6, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    long-to-int v7, v6

    invoke-static {v3, v4, v5, v7, v1}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 34
    iget-object v3, p1, LH4/u;->h:Landroid/widget/CheckBox;

    iget-object v4, p1, LH4/u;->g:Landroid/widget/ImageView;

    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    invoke-static {p2, v3, v4, v5}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 35
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mContext:Landroid/content/Context;

    iget-object v4, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-static {v5, p2}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getAudioInfoInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p2

    invoke-static {v3, v4, p2}, LH4/u;->g(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 36
    iget-object p2, p1, LH4/u;->l:Landroid/widget/ImageView;

    invoke-static {v1, p2}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 37
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    if-eqz p2, :cond_6

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->unknowName:Ljava/lang/String;

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_6

    .line 38
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    if-eqz p2, :cond_5

    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_5

    .line 39
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    invoke-virtual {v2, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFetchId(Ljava/lang/String;)V

    .line 40
    :cond_5
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->requestBuilder:LI2/f;

    invoke-virtual {p2, v2}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    move-result-object p2

    iget-object p1, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    :cond_6
    return-void
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;ILjava/util/List;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$E;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$E;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    if-eqz p3, :cond_2

    .line 1
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    .line 2
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    move-result-object p2

    .line 3
    check-cast p1, LH4/u;

    if-eqz p2, :cond_1

    .line 4
    iget-object p3, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    if-eqz p3, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->unknowName:Ljava/lang/String;

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_1

    .line 5
    invoke-static {p2}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    move-result-object p3

    .line 6
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    invoke-virtual {p3, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFetchId(Ljava/lang/String;)V

    .line 8
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->requestBuilder:LI2/f;

    invoke-virtual {p2, p3}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    move-result-object p2

    iget-object p1, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    :cond_1
    return-void

    .line 9
    :cond_2
    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$g;->onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;ILjava/util/List;)V

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerItemClickListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerItemClickListener;->onItemClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const v1, 0x7f0d01a5

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v1, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 25
    .line 26
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const v1, 0x7f0d01a2

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, v1, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_0
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 41
    .line 42
    .line 43
    new-instance p2, LH4/u;

    .line 44
    .line 45
    invoke-direct {p2, p1}, LH4/u;-><init>(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    return-object p2
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;->onItemLongClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public setDataSource(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->data_source:I

    .line 2
    .line 3
    return-void
.end method

.method public setIsCurrentStatisticsFragment(Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "setIsCurrentStatisticsFragment isStatistics:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "lwp"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->isCurrentStatistics:Z

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public setMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerItemClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setSlidingWindowMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->mIsSlidingWindowEnabled:Z

    .line 2
    .line 3
    return-void
.end method
