.class public Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:I

.field public d:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

.field public final synthetic e:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->e:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, -0x1

    .line 14
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->b:I

    .line 15
    .line 16
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->c:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->c(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->d:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->b:I

    .line 18
    .line 19
    return-void
.end method

.method public final c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public d(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->c:I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 5

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->e:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const v0, 0x7f0d02e2

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;)V

    .line 24
    .line 25
    .line 26
    const v1, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->c:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v1, 0x7f0a04b5

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->b:Landroid/widget/TextView;

    .line 47
    .line 48
    const v1, 0x7f0a04b7

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->a:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f0a01fb

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Landroid/widget/LinearLayout;

    .line 67
    .line 68
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->d:Landroid/widget/LinearLayout;

    .line 69
    .line 70
    const v1, 0x7f0a06cc

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Landroid/widget/ImageView;

    .line 78
    .line 79
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->e:Landroid/widget/ImageView;

    .line 80
    .line 81
    const v1, 0x7f0a056d

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/widget/ImageView;

    .line 89
    .line 90
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->f:Landroid/widget/ImageView;

    .line 91
    .line 92
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->e:Landroid/widget/ImageView;

    .line 93
    .line 94
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;

    .line 106
    .line 107
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->a:Ljava/util/List;

    .line 108
    .line 109
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean$ItemsBean;

    .line 114
    .line 115
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->e:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean$ItemsBean;->getCover()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    iget-object v4, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->c:Landroid/widget/ImageView;

    .line 126
    .line 127
    invoke-static {v2, v3, v4}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->L3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 128
    .line 129
    .line 130
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->b:Landroid/widget/TextView;

    .line 131
    .line 132
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean$ItemsBean;->getTitle()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 137
    .line 138
    .line 139
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->b:Landroid/widget/TextView;

    .line 140
    .line 141
    const/16 v3, 0x19

    .line 142
    .line 143
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setMaxEms(I)V

    .line 144
    .line 145
    .line 146
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->a:Landroid/widget/TextView;

    .line 147
    .line 148
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean$ItemsBean;->getAlbumName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 153
    .line 154
    .line 155
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->a:Landroid/widget/TextView;

    .line 156
    .line 157
    const/16 v3, 0x24

    .line 158
    .line 159
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setMaxEms(I)V

    .line 160
    .line 161
    .line 162
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->e:Landroid/widget/ImageView;

    .line 163
    .line 164
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean$ItemsBean;->getAudioQuality()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->f:Landroid/widget/ImageView;

    .line 176
    .line 177
    const-string v4, "MQA"

    .line 178
    .line 179
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-eqz v2, :cond_1

    .line 184
    .line 185
    const/4 v2, 0x0

    .line 186
    goto :goto_1

    .line 187
    :cond_1
    const/16 v2, 0x8

    .line 188
    .line 189
    :goto_1
    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 190
    .line 191
    .line 192
    iget v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->c:I

    .line 193
    .line 194
    if-ne v2, p1, :cond_2

    .line 195
    .line 196
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->e:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 197
    .line 198
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->b:Landroid/widget/TextView;

    .line 199
    .line 200
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 201
    .line 202
    .line 203
    :cond_2
    iget v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->b:I

    .line 204
    .line 205
    if-ne v2, p1, :cond_3

    .line 206
    .line 207
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->d:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 208
    .line 209
    if-eqz v2, :cond_3

    .line 210
    .line 211
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 212
    .line 213
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean$ItemsBean;->getId()Ljava/lang/Integer;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-eqz v2, :cond_3

    .line 222
    .line 223
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->e:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 224
    .line 225
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->b:Landroid/widget/TextView;

    .line 226
    .line 227
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 228
    .line 229
    .line 230
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->d:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 231
    .line 232
    if-eqz v2, :cond_4

    .line 233
    .line 234
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean$ItemsBean;->getId()Ljava/lang/Integer;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    if-nez v1, :cond_5

    .line 245
    .line 246
    iget v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->c:I

    .line 247
    .line 248
    if-eq v1, p1, :cond_5

    .line 249
    .line 250
    :cond_4
    iget-object p1, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->b:Landroid/widget/TextView;

    .line 251
    .line 252
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 253
    .line 254
    .line 255
    :cond_5
    return-object p2
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->e:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->M3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1, p1}, Lm6/C;->c0(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
