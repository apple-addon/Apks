.class public Lcom/auraudio/music/ui/adapters3/j;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters3/j$e;,
        Lcom/auraudio/music/ui/adapters3/j$f;,
        Lcom/auraudio/music/ui/adapters3/j$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "Landroid/view/View$OnLongClickListener;"
    }
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public b:Lcom/auraudio/music/ui/adapters3/j$e;

.field public c:Lcom/auraudio/music/ui/adapters3/j$f;

.field public d:Landroid/view/View$OnClickListener;

.field public e:Landroid/os/Handler;

.field public f:I

.field public final g:LI2/f;

.field public h:Ljava/util/concurrent/ScheduledExecutorService;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters3/j;->e:Landroid/os/Handler;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/adapters3/j;->f:I

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/j;->h:Ljava/util/concurrent/ScheduledExecutorService;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x5

    .line 27
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(I)Ljava/util/concurrent/ScheduledExecutorService;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters3/j;->h:Ljava/util/concurrent/ScheduledExecutorService;

    .line 32
    .line 33
    :cond_0
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-class v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object v0, LO2/c;->e:LO2/c;

    .line 44
    .line 45
    invoke-virtual {p1, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance v0, LI5/a;

    .line 50
    .line 51
    invoke-direct {v0}, LI5/a;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/j;->g:LI2/f;

    .line 59
    .line 60
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/adapters3/j;Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters3/j;->g(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/adapters3/j;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/adapters3/j;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public final f(Landroid/widget/ImageView;ZLcom/auraudio/music/smartplayer/model/ItemModel;I)V
    .locals 8

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string p2, "folder"

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const p3, 0x7f0802f9

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result p4

    .line 30
    if-nez p4, :cond_1

    .line 31
    .line 32
    iget-object p4, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-nez p2, :cond_2

    .line 39
    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters3/j;->getDefaultCover()Landroid/graphics/drawable/Drawable;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object p2, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p2, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 53
    .line 54
    if-eqz p2, :cond_5

    .line 55
    .line 56
    const-string p4, "[common]"

    .line 57
    .line 58
    invoke-virtual {p2, p4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-eqz p2, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    iget p2, p0, Lcom/auraudio/music/ui/adapters3/j;->f:I

    .line 66
    .line 67
    const/4 p4, 0x2

    .line 68
    const/16 v0, 0x12c

    .line 69
    .line 70
    if-ne p2, p4, :cond_4

    .line 71
    .line 72
    invoke-static {p3}, LO5/f;->e(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters3/j;->g:LI2/f;

    .line 77
    .line 78
    invoke-virtual {p4, p2}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p2, v0, v0}, LI2/f;->w0(II)LI2/f;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    new-instance p4, Lcom/auraudio/music/ui/adapters3/j$a;

    .line 87
    .line 88
    invoke-direct {p4, p0, p1, p3}, Lcom/auraudio/music/ui/adapters3/j$a;-><init>(Lcom/auraudio/music/ui/adapters3/j;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, p4}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    iget-object v1, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 96
    .line 97
    iget-object v2, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 98
    .line 99
    iget-object v4, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 100
    .line 101
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 102
    .line 103
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    const/4 v6, 0x0

    .line 108
    iget-object v7, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 109
    .line 110
    move-object v3, v4

    .line 111
    invoke-static/range {v1 .. v7}, LO5/f;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters3/j;->g:LI2/f;

    .line 116
    .line 117
    invoke-virtual {p4, p2}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p2, v0, v0}, LI2/f;->w0(II)LI2/f;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    new-instance p4, Lcom/auraudio/music/ui/adapters3/j$b;

    .line 126
    .line 127
    invoke-direct {p4, p0, p1, p3}, Lcom/auraudio/music/ui/adapters3/j$b;-><init>(Lcom/auraudio/music/ui/adapters3/j;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, p4}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_5
    :goto_0
    const/4 p2, 0x0

    .line 135
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters3/j;->g(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 136
    .line 137
    .line 138
    :goto_1
    return-void
.end method

.method public final g(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/String;

    .line 6
    .line 7
    const-string v1, "folder"

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const p3, 0x7f0802f9

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    if-eqz p3, :cond_2

    .line 33
    .line 34
    if-nez p2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters3/j;->getDefaultCover()Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/j;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public h(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/adapters3/j;->f:I

    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/j;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public i(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/adapters3/j;->f:I

    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/j;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public initPlayStateListener()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/ui/fragment/R1;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    new-instance v2, Lcom/auraudio/music/ui/adapters3/j$c;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/adapters3/j$c;-><init>(Lcom/auraudio/music/ui/adapters3/j;)V

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-direct {v0, v1, p0, v2, v3}, Lcom/auraudio/music/ui/fragment/R1;-><init>(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$g;Lcom/auraudio/music/ui/fragment/R1$c;Z)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public j()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;ILjava/util/List;)V
    .locals 11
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

    .line 1
    move-object p3, p1

    .line 2
    check-cast p3, LH4/u;

    .line 3
    .line 4
    iget-object v0, p3, LH4/u;->a:Landroid/view/View;

    .line 5
    .line 6
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p3, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 14
    .line 15
    iget-object v1, p3, LH4/u;->c:Landroid/widget/TextView;

    .line 16
    .line 17
    iget-object v2, p3, LH4/u;->f:Landroid/widget/ImageView;

    .line 18
    .line 19
    iget-object v3, p3, LH4/u;->g:Landroid/widget/ImageView;

    .line 20
    .line 21
    iget-object v4, p3, LH4/u;->h:Landroid/widget/CheckBox;

    .line 22
    .line 23
    iget-object v5, p3, LH4/u;->n:Landroid/widget/LinearLayout;

    .line 24
    .line 25
    const/16 v6, 0x8

    .line 26
    .line 27
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget-object v5, p3, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 31
    .line 32
    iget-object v7, p3, LH4/u;->l:Landroid/widget/ImageView;

    .line 33
    .line 34
    iget-object v8, p0, Lcom/auraudio/music/ui/adapters3/j;->d:Landroid/view/View$OnClickListener;

    .line 35
    .line 36
    invoke-static {p2, v4, v3, v8}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 40
    .line 41
    invoke-static {v3}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getAllDataAsListByFolder()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget v4, p0, Lcom/auraudio/music/ui/adapters3/j;->f:I

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    const/4 v9, 0x1

    .line 53
    if-ne v4, v9, :cond_6

    .line 54
    .line 55
    iget-object v2, p3, LH4/u;->f:Landroid/widget/ImageView;

    .line 56
    .line 57
    invoke-virtual {v2, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters3/j;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 61
    .line 62
    invoke-virtual {v2, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 67
    .line 68
    if-nez v2, :cond_0

    .line 69
    .line 70
    new-instance p2, Landroid/view/ViewGroup$LayoutParams;

    .line 71
    .line 72
    invoke-direct {p2, v8, v8}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 73
    .line 74
    .line 75
    iget-object p3, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 76
    .line 77
    invoke-virtual {p3, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 81
    .line 82
    invoke-virtual {p1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_0
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_4

    .line 95
    .line 96
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    check-cast v4, LH4/m;

    .line 101
    .line 102
    iget-object v7, v4, LH4/m;->a:Ljava/lang/String;

    .line 103
    .line 104
    sget-object v10, Ljava/io/File;->separator:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    xor-int/2addr v7, v9

    .line 111
    if-eqz v7, :cond_2

    .line 112
    .line 113
    iget-object v7, v4, LH4/m;->a:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    if-nez v7, :cond_3

    .line 124
    .line 125
    :cond_2
    iget-object v4, v4, LH4/m;->a:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-eqz v4, :cond_1

    .line 136
    .line 137
    :cond_3
    new-instance p2, Landroid/view/ViewGroup$LayoutParams;

    .line 138
    .line 139
    invoke-direct {p2, v8, v8}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 140
    .line 141
    .line 142
    iget-object p3, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 143
    .line 144
    invoke-virtual {p3, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 148
    .line 149
    invoke-virtual {p1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_4
    new-instance v3, Landroid/view/ViewGroup$LayoutParams;

    .line 154
    .line 155
    const/4 v4, -0x1

    .line 156
    const/4 v6, -0x2

    .line 157
    invoke-direct {v3, v4, v6}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 158
    .line 159
    .line 160
    iget-object v4, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 161
    .line 162
    invoke-virtual {v4, v8}, Landroid/view/View;->setVisibility(I)V

    .line 163
    .line 164
    .line 165
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 166
    .line 167
    invoke-virtual {p1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 168
    .line 169
    .line 170
    new-instance p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 171
    .line 172
    invoke-direct {p1, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 173
    .line 174
    .line 175
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    if-eqz v3, :cond_5

    .line 180
    .line 181
    new-instance v3, Lcom/auraudio/music/ui/adapters3/j$d;

    .line 182
    .line 183
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    invoke-direct {v3, p0, v4, p3, p1}, Lcom/auraudio/music/ui/adapters3/j$d;-><init>(Lcom/auraudio/music/ui/adapters3/j;Ljava/lang/String;LH4/u;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 188
    .line 189
    .line 190
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters3/j;->h:Ljava/util/concurrent/ScheduledExecutorService;

    .line 191
    .line 192
    if-eqz p3, :cond_5

    .line 193
    .line 194
    invoke-interface {p3, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 195
    .line 196
    .line 197
    :cond_5
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 198
    .line 199
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 200
    .line 201
    invoke-static {p3, v0, v3}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    iget-object p3, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 205
    .line 206
    iget-boolean v3, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->isDir:Z

    .line 207
    .line 208
    iget v4, p0, Lcom/auraudio/music/ui/adapters3/j;->f:I

    .line 209
    .line 210
    invoke-static {v1, p3, v3, v4}, LH4/u;->d(Landroid/widget/TextView;Ljava/lang/String;ZI)V

    .line 211
    .line 212
    .line 213
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 214
    .line 215
    invoke-static {p3, v0, v2}, LH4/u;->h(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 216
    .line 217
    .line 218
    iget-boolean p3, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->isDir:Z

    .line 219
    .line 220
    invoke-virtual {p0, v5, p3, p1, p2}, Lcom/auraudio/music/ui/adapters3/j;->f(Landroid/widget/ImageView;ZLcom/auraudio/music/smartplayer/model/ItemModel;I)V

    .line 221
    .line 222
    .line 223
    goto :goto_0

    .line 224
    :cond_6
    const/4 p1, 0x2

    .line 225
    if-ne v4, p1, :cond_7

    .line 226
    .line 227
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/j;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 228
    .line 229
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 234
    .line 235
    new-instance p3, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 236
    .line 237
    invoke-direct {p3, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->isMmqMusic()Z

    .line 241
    .line 242
    .line 243
    move-result v3

    .line 244
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 245
    .line 246
    iget-object v6, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 247
    .line 248
    invoke-static {v4, v0, v6}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    iget-object v4, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 252
    .line 253
    iget v6, p0, Lcom/auraudio/music/ui/adapters3/j;->f:I

    .line 254
    .line 255
    invoke-static {v1, v4, v8, v6}, LH4/u;->d(Landroid/widget/TextView;Ljava/lang/String;ZI)V

    .line 256
    .line 257
    .line 258
    iget v1, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 259
    .line 260
    iget v4, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 261
    .line 262
    iget-wide v9, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 263
    .line 264
    long-to-int v6, v9

    .line 265
    invoke-static {v2, v1, v4, v6, v3}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 266
    .line 267
    .line 268
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 269
    .line 270
    invoke-static {v1, v0, p1}, LH4/u;->g(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0, v5, v8, p3, p2}, Lcom/auraudio/music/ui/adapters3/j;->f(Landroid/widget/ImageView;ZLcom/auraudio/music/smartplayer/model/ItemModel;I)V

    .line 274
    .line 275
    .line 276
    invoke-static {v3, v7}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 277
    .line 278
    .line 279
    :cond_7
    :goto_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/j;->b:Lcom/auraudio/music/ui/adapters3/j$e;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters3/j$e;->onItemClick(Landroid/view/View;I)V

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/j;->c:Lcom/auraudio/music/ui/adapters3/j$f;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters3/j$f;->onItemLongClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/j$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/j;->b:Lcom/auraudio/music/ui/adapters3/j$e;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters3/j$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/j;->c:Lcom/auraudio/music/ui/adapters3/j$f;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/j;->d:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method
