.class public Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Landroid/widget/SectionIndexer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;,
        Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemLongClickListener;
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
.field public static final STATE_AUDIOLIST:I = 0x1


# instance fields
.field private mContext:Landroid/content/Context;

.field mCurrentShowState:I

.field private mDisplayImageOptions:LS7/c;

.field private mListener:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;

.field private mLongClickListener:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemLongClickListener;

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

.field private mOpenItemModelCache:Z

.field private mOptionListener:Landroid/view/View$OnClickListener;

.field private mSections:Ljava/lang/String;

.field private requestBuilder:LI2/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mOpenItemModelCache:Z

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 16
    .line 17
    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mDisplayImageOptions:LS7/c;

    .line 26
    .line 27
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-class p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, LI2/f;->g0()LI2/f;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    sget-object p2, LO2/c;->e:LO2/c;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const p2, 0x7f080492

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, LI2/f;->x0(I)LI2/f;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance p2, LI5/a;

    .line 55
    .line 56
    invoke-direct {p2}, LI5/a;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 64
    .line 65
    return-void
.end method

.method private getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 33
    .line 34
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 35
    .line 36
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)V

    .line 37
    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mOpenItemModelCache:Z

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 46
    .line 47
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    :cond_1
    move-object p1, v1

    .line 55
    :goto_0
    return-object p1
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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f080492

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public getItemViewType(I)I
    .locals 0

    .line 1
    iget p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 2
    .line 3
    return p1
.end method

.method public getPositionForSection(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->getPositionForSection(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I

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

.method public getSections()[Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v0, v0, [Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    aput-object v2, v0, v1

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object v0
.end method

.method public getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 7

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->isMmqMusic()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_2

    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->isOnlineMmq(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    :goto_0
    const/4 v1, 0x1

    .line 24
    :goto_1
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 27
    .line 28
    check-cast p1, LH4/u;

    .line 29
    .line 30
    iget-object v4, p1, LH4/u;->a:Landroid/view/View;

    .line 31
    .line 32
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v4, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v4, p1, LH4/u;->c:Landroid/widget/TextView;

    .line 40
    .line 41
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 45
    .line 46
    iget-object v4, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 47
    .line 48
    invoke-static {v3, v4, v2}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v3, p1, LH4/u;->m:Landroid/widget/ImageView;

    .line 54
    .line 55
    invoke-static {v2, v3}, LH4/u;->l(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p1, LH4/u;->f:Landroid/widget/ImageView;

    .line 59
    .line 60
    iget v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 61
    .line 62
    iget v4, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 63
    .line 64
    iget-wide v5, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 65
    .line 66
    long-to-int v6, v5

    .line 67
    invoke-static {v2, v3, v4, v6, v1}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 68
    .line 69
    .line 70
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 71
    .line 72
    iget-object v3, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 73
    .line 74
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 75
    .line 76
    invoke-virtual {v4, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 81
    .line 82
    invoke-static {v2, v3, v4}, LH4/u;->f(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    iget-object v3, p1, LH4/u;->k:Landroid/widget/ProgressBar;

    .line 87
    .line 88
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 91
    .line 92
    invoke-static {v2, v3, v4, v5}, LH4/u;->i(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object v2, p1, LH4/u;->h:Landroid/widget/CheckBox;

    .line 96
    .line 97
    iget-object v3, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 98
    .line 99
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 100
    .line 101
    invoke-static {p2, v2, v3, v4}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    iget-object p2, p1, LH4/u;->l:Landroid/widget/ImageView;

    .line 105
    .line 106
    invoke-static {v1, p2}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 107
    .line 108
    .line 109
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 110
    .line 111
    if-eqz p2, :cond_5

    .line 112
    .line 113
    const-string v1, ""

    .line 114
    .line 115
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    if-nez p2, :cond_5

    .line 120
    .line 121
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 122
    .line 123
    const-string v1, "[common]"

    .line 124
    .line 125
    invoke-virtual {p2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    if-eqz p2, :cond_3

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    if-eqz p2, :cond_4

    .line 137
    .line 138
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 143
    .line 144
    iget-object v2, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 145
    .line 146
    invoke-virtual {p2, v1, v0, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadOnlineImageCover(Landroid/content/Context;Lcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;)V

    .line 147
    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_4
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-nez v1, :cond_6

    .line 163
    .line 164
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 165
    .line 166
    invoke-virtual {v1, p2}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    iget-object v1, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 171
    .line 172
    invoke-virtual {p2, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_5
    :goto_2
    iget-object p2, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->getDefaultCover()Landroid/graphics/drawable/Drawable;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {p2, v1}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 183
    .line 184
    .line 185
    :cond_6
    :goto_3
    iget-boolean p2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    .line 186
    .line 187
    if-nez p2, :cond_7

    .line 188
    .line 189
    iget-object p1, p1, LH4/u;->b:Landroid/widget/RelativeLayout;

    .line 190
    .line 191
    const-string p2, "#11000000"

    .line 192
    .line 193
    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 194
    .line 195
    .line 196
    move-result p2

    .line 197
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 198
    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_7
    iget-object p1, p1, LH4/u;->b:Landroid/widget/RelativeLayout;

    .line 202
    .line 203
    const-string p2, "#00000000"

    .line 204
    .line 205
    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 206
    .line 207
    .line 208
    move-result p2

    .line 209
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 210
    .line 211
    .line 212
    :goto_4
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;->onItemClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const v0, 0x7f0d01b6

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const v0, 0x7f0d01a2

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    :goto_0
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-eqz p2, :cond_1

    .line 46
    .line 47
    const/4 p2, 0x1

    .line 48
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    new-instance p2, LH4/u;

    .line 55
    .line 56
    invoke-direct {p2, p1}, LH4/u;-><init>(Landroid/view/View;)V

    .line 57
    .line 58
    .line 59
    return-object p2
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemLongClickListener;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemLongClickListener;->onItemLongClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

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

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemLongClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemLongClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method
