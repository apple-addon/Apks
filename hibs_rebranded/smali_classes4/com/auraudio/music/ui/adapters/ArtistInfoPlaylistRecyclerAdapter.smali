.class public Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$OnRecyclerItemClickListener;,
        Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;,
        Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$GridViewHolder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# static fields
.field public static final STATE_ALBUMLIST:I = 0x2

.field public static final STATE_AUDIOLIST:I = 0x1


# instance fields
.field isDriveMode:Z

.field private mArtistPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field private mContext:Landroid/content/Context;

.field mCurrentShowState:I

.field private mDisplayImageOptions:LS7/c;

.field private mListener:Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$OnRecyclerItemClickListener;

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

.field private mOpenItemModelCache:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;LS7/c;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mOpenItemModelCache:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mCurrentShowState:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->isDriveMode:Z

    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mArtistPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mDisplayImageOptions:LS7/c;

    .line 24
    .line 25
    return-void
.end method

.method private adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-boolean v2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->isDriveMode:Z

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x3

    .line 22
    :goto_0
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 23
    .line 24
    new-instance v4, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v5, "########  para.height:"

    .line 30
    .line 31
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget v6, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 35
    .line 36
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v4, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v6, "########  para.width:"

    .line 52
    .line 53
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget v7, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 57
    .line 58
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 69
    .line 70
    const/high16 v7, 0x42280000    # 42.0f

    .line 71
    .line 72
    invoke-static {v4, v7}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    sub-int/2addr v0, v4

    .line 77
    div-int/2addr v0, v2

    .line 78
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 79
    .line 80
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 81
    .line 82
    new-instance v0, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    iget v2, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 91
    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v3, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    new-instance v0, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    iget v2, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 111
    .line 112
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v3, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget p2, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 123
    .line 124
    iput p2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 125
    .line 126
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method private getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mArtistPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 35
    .line 36
    .line 37
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mOpenItemModelCache:Z

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 42
    .line 43
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    :cond_1
    move-object p1, v0

    .line 51
    :goto_0
    return-object p1
.end method

.method private initCurrentPlayViewIv(Lcom/auraudio/music/ui/widgets/BlockingImageView;Landroid/widget/TextView;Ljava/lang/String;ILcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initQualityIv(Landroid/widget/ImageView;I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x2

    .line 10
    if-ne p2, v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x3

    .line 17
    if-ne p2, v0, :cond_2

    .line 18
    .line 19
    const p2, 0x7f08030a

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method private initSongNameTv(Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const-string v0, ""

    .line 15
    .line 16
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    const v0, 0x7f130737

    .line 25
    .line 26
    .line 27
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    sget-object p2, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 37
    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mArtistPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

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
    iget p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mCurrentShowState:I

    .line 2
    .line 3
    return p1
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 8

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    if-nez v6, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, v6, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, v6, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 11
    .line 12
    iget v2, v6, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 13
    .line 14
    iget v3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mCurrentShowState:I

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    const-string v7, "audio-meta-file://"

    .line 18
    .line 19
    if-ne v3, v4, :cond_1

    .line 20
    .line 21
    check-cast p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;

    .line 22
    .line 23
    iget-object v3, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->mItemView:Landroid/view/View;

    .line 24
    .line 25
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mArtistPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 33
    .line 34
    invoke-virtual {v3, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 35
    .line 36
    .line 37
    iget-object v3, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->artrsitView:Landroid/widget/TextView;

    .line 38
    .line 39
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->songName:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 43
    .line 44
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->initSongNameTv(Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->quality:Landroid/widget/ImageView;

    .line 48
    .line 49
    invoke-direct {p0, v0, v2}, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->initQualityIv(Landroid/widget/ImageView;I)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->imageViewAnimation:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 53
    .line 54
    iget-object v2, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->songName:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mArtistPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    move-object v0, p0

    .line 63
    move v4, p2

    .line 64
    move-object v5, v6

    .line 65
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->initCurrentPlayViewIv(Lcom/auraudio/music/ui/widgets/BlockingImageView;Landroid/widget/TextView;Ljava/lang/String;ILcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    new-instance v0, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget-object v1, v6, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 90
    .line 91
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mDisplayImageOptions:LS7/c;

    .line 92
    .line 93
    invoke-virtual {p2, v0, p1, v1}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    const/4 p2, 0x2

    .line 98
    if-ne v3, p2, :cond_2

    .line 99
    .line 100
    check-cast p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$GridViewHolder;

    .line 101
    .line 102
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 103
    .line 104
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$GridViewHolder;->artrsitView:Landroid/widget/TextView;

    .line 108
    .line 109
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 110
    .line 111
    .line 112
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    new-instance v0, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    iget-object v1, v6, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 134
    .line 135
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mDisplayImageOptions:LS7/c;

    .line 136
    .line 137
    invoke-virtual {p2, v0, v1, v2}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 138
    .line 139
    .line 140
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$GridViewHolder;->containerView:Landroid/widget/RelativeLayout;

    .line 141
    .line 142
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 143
    .line 144
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 145
    .line 146
    .line 147
    :cond_2
    :goto_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$OnRecyclerItemClickListener;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$OnRecyclerItemClickListener;->onItemClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    const/4 p1, 0x1

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ne p2, p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const p2, 0x7f0d01a2

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    new-instance p2, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;

    .line 31
    .line 32
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    return-object p2

    .line 36
    :cond_1
    const/4 p1, 0x2

    .line 37
    if-ne p2, p1, :cond_3

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 40
    .line 41
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const p2, 0x7f0d0199

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-eqz p2, :cond_2

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    new-instance p2, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$GridViewHolder;

    .line 65
    .line 66
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$GridViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    return-object p2

    .line 70
    :cond_3
    return-object v0
.end method

.method public setDatas(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mCurrentShowState:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mArtistPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$OnRecyclerItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$OnRecyclerItemClickListener;

    .line 2
    .line 3
    return-void
.end method
