.class public Lcom/auraudio/music/ui/adapters3/h;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters3/h$a;,
        Lcom/auraudio/music/ui/adapters3/h$b;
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
.field public a:Landroid/content/Context;

.field public b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public c:Lcom/auraudio/music/ui/adapters3/h$a;

.field public d:Lcom/auraudio/music/ui/adapters3/h$b;

.field public e:Landroid/view/View$OnClickListener;

.field public f:LS7/c;

.field public g:I


# direct methods
.method public constructor <init>(Landroid/content/Context;LS7/c;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/adapters3/h;->g:I

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/h;->a:Landroid/content/Context;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters3/h;->f:LS7/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public c(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/adapters3/h;->g:I

    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/h;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public d(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/adapters3/h;->g:I

    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/h;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/h;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 13

    .line 1
    check-cast p1, LH4/u;

    .line 2
    .line 3
    iget-object v0, p1, LH4/u;->a:Landroid/view/View;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 13
    .line 14
    iget-object v1, p1, LH4/u;->c:Landroid/widget/TextView;

    .line 15
    .line 16
    iget-object v2, p1, LH4/u;->f:Landroid/widget/ImageView;

    .line 17
    .line 18
    iget-object v3, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 19
    .line 20
    iget-object v4, p1, LH4/u;->h:Landroid/widget/CheckBox;

    .line 21
    .line 22
    iget-object v5, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 23
    .line 24
    iget-object v6, p1, LH4/u;->k:Landroid/widget/ProgressBar;

    .line 25
    .line 26
    iget-object v7, p0, Lcom/auraudio/music/ui/adapters3/h;->e:Landroid/view/View$OnClickListener;

    .line 27
    .line 28
    invoke-static {p2, v4, v3, v7}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget v3, p0, Lcom/auraudio/music/ui/adapters3/h;->g:I

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v7, 0x1

    .line 35
    if-ne v3, v7, :cond_1

    .line 36
    .line 37
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters3/h;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 38
    .line 39
    invoke-virtual {v3, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 44
    .line 45
    new-instance v3, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 46
    .line 47
    invoke-direct {v3, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->isMmqMusic()Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    iget-object v9, p0, Lcom/auraudio/music/ui/adapters3/h;->a:Landroid/content/Context;

    .line 55
    .line 56
    iget-object v10, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v9, v0, v10}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object v9, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 62
    .line 63
    iget-boolean v10, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->isDir:Z

    .line 64
    .line 65
    iget v11, p0, Lcom/auraudio/music/ui/adapters3/h;->g:I

    .line 66
    .line 67
    invoke-static {v1, v9, v10, v11}, LH4/u;->d(Landroid/widget/TextView;Ljava/lang/String;ZI)V

    .line 68
    .line 69
    .line 70
    iget v1, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 71
    .line 72
    iget v9, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 73
    .line 74
    iget-wide v10, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 75
    .line 76
    long-to-int v11, v10

    .line 77
    invoke-static {v2, v1, v9, v11, v8}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters3/h;->a:Landroid/content/Context;

    .line 81
    .line 82
    invoke-static {v1, v0, p2}, LH4/u;->h(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    iget-object v1, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v0, v6, v1, v2}, LH4/u;->i(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-boolean v0, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->isDir:Z

    .line 94
    .line 95
    invoke-static {v5, v0}, LH4/u;->e(Landroid/widget/ImageView;Z)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p1, LH4/u;->l:Landroid/widget/ImageView;

    .line 99
    .line 100
    invoke-static {v8, v0}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 104
    .line 105
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    if-eqz p2, :cond_0

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_0
    const/4 v4, 0x1

    .line 113
    :goto_0
    invoke-virtual {p1, v4}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_1
    if-ne v3, v4, :cond_2

    .line 118
    .line 119
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters3/h;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 120
    .line 121
    invoke-virtual {v3, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 126
    .line 127
    new-instance v3, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 128
    .line 129
    invoke-direct {v3, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->isMmqMusic()Z

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    iget-object v8, p0, Lcom/auraudio/music/ui/adapters3/h;->a:Landroid/content/Context;

    .line 137
    .line 138
    iget-object v9, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v8, v0, v9}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    iget-object v8, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 144
    .line 145
    iget v9, p0, Lcom/auraudio/music/ui/adapters3/h;->g:I

    .line 146
    .line 147
    const/4 v10, 0x0

    .line 148
    invoke-static {v1, v8, v10, v9}, LH4/u;->d(Landroid/widget/TextView;Ljava/lang/String;ZI)V

    .line 149
    .line 150
    .line 151
    iget v1, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 152
    .line 153
    iget v8, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 154
    .line 155
    iget-wide v11, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 156
    .line 157
    long-to-int v9, v11

    .line 158
    invoke-static {v2, v1, v8, v9, v4}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 159
    .line 160
    .line 161
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters3/h;->a:Landroid/content/Context;

    .line 162
    .line 163
    invoke-static {v1, v0, p2}, LH4/u;->g(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 164
    .line 165
    .line 166
    move-result p2

    .line 167
    iget-object v0, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 168
    .line 169
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 170
    .line 171
    invoke-static {p2, v6, v0, v1}, LH4/u;->i(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-static {v5, v10}, LH4/u;->e(Landroid/widget/ImageView;Z)V

    .line 175
    .line 176
    .line 177
    iget-object p2, p1, LH4/u;->l:Landroid/widget/ImageView;

    .line 178
    .line 179
    invoke-static {v4, p2}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 180
    .line 181
    .line 182
    iget-object p1, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 183
    .line 184
    invoke-virtual {p1, v7}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 185
    .line 186
    .line 187
    :cond_2
    :goto_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/h;->c:Lcom/auraudio/music/ui/adapters3/h$a;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters3/h$a;->onItemClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/h;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const p2, 0x7f0d01a2

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f0a06cc

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x2

    .line 23
    invoke-virtual {p2, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    const/4 p2, 0x1

    .line 39
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    new-instance p2, LH4/u;

    .line 46
    .line 47
    invoke-direct {p2, p1}, LH4/u;-><init>(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    return-object p2
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/h;->d:Lcom/auraudio/music/ui/adapters3/h$b;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters3/h$b;->onItemLongClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/h$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/h;->c:Lcom/auraudio/music/ui/adapters3/h$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters3/h$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/h;->d:Lcom/auraudio/music/ui/adapters3/h$b;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/h;->e:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method
