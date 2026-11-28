.class public Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;
.super Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SectionIndexer;
.implements Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter$ICoverFetch;
    }
.end annotation


# static fields
.field private static sections:[Ljava/lang/String;


# instance fields
.field public DBNAME:Ljava/lang/String;

.field private coverFetchImpl:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter$ICoverFetch;

.field private curNum:I

.field private mContext:Landroid/content/Context;

.field private mInflater:Landroid/view/LayoutInflater;

.field private mIsLoadImage:Z

.field private mItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Artist;",
            ">;"
        }
    .end annotation
.end field

.field private mOptionClickListener:Landroid/view/View$OnClickListener;

.field private numMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/widget/ListView;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;-><init>(Landroid/content/Context;)V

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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->numMap:Ljava/util/HashMap;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mIsLoadImage:Z

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->mListView:Landroid/widget/ListView;

    .line 24
    .line 25
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 26
    .line 27
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->DBNAME:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 38
    .line 39
    return-void
.end method

.method private changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v2, 0x7f0804c4

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p2, v2}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/16 v0, 0x8

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->checkIsSelected(I)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    invoke-virtual {p2, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 47
    .line 48
    .line 49
    :goto_1
    return-void
.end method

.method private checkIsCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/Artist;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private getArtistNameList(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Artist;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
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
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/subsonicapi/entity/Artist;

    .line 21
    .line 22
    iget-object v1, v1, Lcom/auraudio/subsonicapi/entity/Artist;->name:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-object v0
.end method

.method private getCoverUrl(Lcom/auraudio/subsonicapi/entity/Artist;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->coverFetchImpl:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter$ICoverFetch;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter$ICoverFetch;->getCoverUrl(Lcom/auraudio/subsonicapi/entity/Artist;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private static getName(Ljava/util/List;I)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Artist;",
            ">;I)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/auraudio/subsonicapi/entity/Artist;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/auraudio/subsonicapi/entity/Artist;->name:Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method private static getPositionForSectionInNormal(ILjava/util/List;)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Artist;",
            ">;)I"
        }
    .end annotation

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/16 p0, 0x32

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    add-int/lit8 p0, p0, 0xa

    .line 9
    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    const/16 v2, -0x3e8

    .line 19
    .line 20
    const/16 v3, -0x3e8

    .line 21
    .line 22
    :goto_1
    if-eq v3, p0, :cond_4

    .line 23
    .line 24
    add-int/lit8 v4, v0, -0x1

    .line 25
    .line 26
    if-eq v1, v4, :cond_4

    .line 27
    .line 28
    if-eq v3, v2, :cond_3

    .line 29
    .line 30
    if-le v3, p0, :cond_2

    .line 31
    .line 32
    add-int/2addr v0, v1

    .line 33
    div-int/lit8 v0, v0, 0x2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    add-int/2addr v1, v0

    .line 37
    div-int/lit8 v1, v1, 0x2

    .line 38
    .line 39
    :cond_3
    :goto_2
    add-int v3, v1, v0

    .line 40
    .line 41
    div-int/lit8 v3, v3, 0x2

    .line 42
    .line 43
    invoke-static {p1, v3}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->getName(Ljava/util/List;I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4, v3}, Lcom/hiby/music/sdk/util/PinyinUtil;->getPinyinRealFirstchar(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    goto :goto_1

    .line 56
    :cond_4
    add-int/2addr v1, v0

    .line 57
    div-int/lit8 v1, v1, 0x2

    .line 58
    .line 59
    const/4 p0, -0x1

    .line 60
    if-nez v1, :cond_5

    .line 61
    .line 62
    goto :goto_5

    .line 63
    :cond_5
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    add-int/lit8 v2, v1, -0x1

    .line 68
    .line 69
    invoke-static {p1, v2}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->getName(Ljava/util/List;I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/util/PinyinUtil;->getPinyinRealFirstchar(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    :goto_3
    if-ne v3, v0, :cond_8

    .line 78
    .line 79
    if-eqz v1, :cond_8

    .line 80
    .line 81
    add-int/lit8 v0, v1, -0x1

    .line 82
    .line 83
    const-string v2, "!@#$%null"

    .line 84
    .line 85
    if-nez v0, :cond_6

    .line 86
    .line 87
    move-object v1, v2

    .line 88
    goto :goto_4

    .line 89
    :cond_6
    add-int/lit8 v1, v1, -0x2

    .line 90
    .line 91
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->getName(Ljava/util/List;I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    :goto_4
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_7

    .line 100
    .line 101
    move v1, v0

    .line 102
    :goto_5
    const/4 v0, -0x1

    .line 103
    goto :goto_3

    .line 104
    :cond_7
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v2, v1}, Lcom/hiby/music/sdk/util/PinyinUtil;->getPinyinRealFirstchar(Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    move v5, v1

    .line 113
    move v1, v0

    .line 114
    move v0, v5

    .line 115
    goto :goto_3

    .line 116
    :cond_8
    return v1
.end method

.method private updateCover(Landroid/widget/ImageView;Lcom/auraudio/subsonicapi/entity/Artist;)V
    .locals 2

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
    const v1, 0x7f080491

    .line 10
    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->getCoverUrl(Lcom/auraudio/subsonicapi/entity/Artist;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {v0, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p2, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    :goto_0
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 48
    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public getArtrist()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCount()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->getArtistNameList(Ljava/util/List;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    return v0

    .line 42
    :cond_1
    const/4 v0, 0x0

    .line 43
    return v0
.end method

.method public getCurNum()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->curNum:I

    .line 2
    .line 3
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, "Unknown"

    .line 11
    .line 12
    :goto_0
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getPositionForSection(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->getPositionForSectionInNormal(ILjava/util/List;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public getSectionForPosition(I)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic getSections()[Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->getSections()[Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getSections()[Ljava/lang/String;
    .locals 4

    .line 2
    sget-object v0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->sections:[Ljava/lang/String;

    if-nez v0, :cond_0

    const/16 v0, 0x1b

    .line 3
    new-array v0, v0, [Ljava/lang/String;

    sput-object v0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->sections:[Ljava/lang/String;

    const/4 v1, 0x0

    .line 4
    const-string v2, "#"

    aput-object v2, v0, v1

    const/16 v0, 0x41

    :goto_0
    const/16 v1, 0x5a

    if-gt v0, v1, :cond_0

    .line 5
    sget-object v1, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->sections:[Ljava/lang/String;

    add-int/lit8 v2, v0, -0x40

    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    int-to-char v0, v0

    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->sections:[Ljava/lang/String;

    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 5

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_1

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 13
    .line 14
    const v0, 0x7f0d01aa

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 23
    .line 24
    const v0, 0x7f0d01a9

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    return-object p2

    .line 49
    :cond_2
    const v0, 0x7f0a0222

    .line 50
    .line 51
    .line 52
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    const v0, 0x7f0a04b4

    .line 62
    .line 63
    .line 64
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 69
    .line 70
    const v1, 0x7f0a04b5

    .line 71
    .line 72
    .line 73
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Landroid/widget/TextView;

    .line 78
    .line 79
    const v2, 0x7f0a04b7

    .line 80
    .line 81
    .line 82
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Landroid/widget/TextView;

    .line 87
    .line 88
    const v3, 0x7f0a06cc

    .line 89
    .line 90
    .line 91
    invoke-static {p2, v3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    check-cast v3, Landroid/widget/ImageView;

    .line 96
    .line 97
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mOptionClickListener:Landroid/view/View$OnClickListener;

    .line 105
    .line 106
    if-eqz v4, :cond_3

    .line 107
    .line 108
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 109
    .line 110
    .line 111
    :cond_3
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 112
    .line 113
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-le v3, p1, :cond_4

    .line 118
    .line 119
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 120
    .line 121
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    check-cast p3, Lcom/auraudio/subsonicapi/entity/Artist;

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_4
    new-instance v3, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v4, "MediaList size is "

    .line 134
    .line 135
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 139
    .line 140
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v4, " - get view position is "

    .line 148
    .line 149
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string v4, " , ignore."

    .line 156
    .line 157
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    const-string v4, "ArtistMediaListAdapter"

    .line 165
    .line 166
    invoke-static {v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    :goto_1
    if-nez p3, :cond_5

    .line 170
    .line 171
    return-object p2

    .line 172
    :cond_5
    const v3, 0x7f0a04b3

    .line 173
    .line 174
    .line 175
    invoke-static {p2, v3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    check-cast v3, Landroid/widget/CheckBox;

    .line 180
    .line 181
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;)V

    .line 182
    .line 183
    .line 184
    invoke-direct {p0, v1, p3}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->checkIsCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/Artist;)V

    .line 185
    .line 186
    .line 187
    invoke-direct {p0, v0, p3}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->updateCover(Landroid/widget/ImageView;Lcom/auraudio/subsonicapi/entity/Artist;)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p3, Lcom/auraudio/subsonicapi/entity/Artist;->name:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 193
    .line 194
    .line 195
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->numMap:Ljava/util/HashMap;

    .line 196
    .line 197
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    iget v1, p3, Lcom/auraudio/subsonicapi/entity/Artist;->albumCount:I

    .line 202
    .line 203
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mContext:Landroid/content/Context;

    .line 211
    .line 212
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    iget p3, p3, Lcom/auraudio/subsonicapi/entity/Artist;->albumCount:I

    .line 217
    .line 218
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    .line 220
    .line 221
    move-result-object p3

    .line 222
    const/4 v0, 0x1

    .line 223
    new-array v0, v0, [Ljava/lang/Object;

    .line 224
    .line 225
    const/4 v1, 0x0

    .line 226
    aput-object p3, v0, v1

    .line 227
    .line 228
    const p3, 0x7f1306e6

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1, p3, v0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 236
    .line 237
    .line 238
    return-object p2
.end method

.method public pauseRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public resumeRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public setCoverFetchImpl(Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter$ICoverFetch;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->coverFetchImpl:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter$ICoverFetch;

    .line 2
    .line 3
    return-void
.end method

.method public setCurNum(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->numMap:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->numMap:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Integer;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->curNum:I

    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public setDatas(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Artist;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->getArtistNameList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public setOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->mOptionClickListener:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public updateItemCover(ILandroid/view/View;)V
    .locals 0

    return-void
.end method
