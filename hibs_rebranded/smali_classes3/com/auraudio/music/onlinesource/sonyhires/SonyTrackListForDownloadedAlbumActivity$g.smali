.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:I

.field public d:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

.field public final synthetic e:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, -0x1

    .line 14
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->b:I

    .line 15
    .line 16
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->c:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->c(Ljava/util/List;)V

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
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->b:I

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
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->a:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->a:Ljava/util/List;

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
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->a:Ljava/util/List;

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
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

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
    const v0, 0x7f0d029b

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;)V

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
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->c:Landroid/widget/ImageView;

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
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->b:Landroid/widget/TextView;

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
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->a:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f0a04b9

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Landroid/widget/ImageView;

    .line 67
    .line 68
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->f:Landroid/widget/ImageView;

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
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->d:Landroid/widget/ImageView;

    .line 80
    .line 81
    const v1, 0x7f0a01fb

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/widget/LinearLayout;

    .line 89
    .line 90
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->e:Landroid/widget/LinearLayout;

    .line 91
    .line 92
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->d:Landroid/widget/ImageView;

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
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;

    .line 106
    .line 107
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->a:Ljava/util/List;

    .line 108
    .line 109
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 114
    .line 115
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    iget-object v4, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->c:Landroid/widget/ImageView;

    .line 122
    .line 123
    invoke-static {v2, v3, v4}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 124
    .line 125
    .line 126
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->d:Landroid/widget/ImageView;

    .line 127
    .line 128
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->b:Landroid/widget/TextView;

    .line 136
    .line 137
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->a:Landroid/widget/TextView;

    .line 145
    .line 146
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 154
    .line 155
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getFormat()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    const-string v3, "MQA"

    .line 164
    .line 165
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-eqz v2, :cond_1

    .line 170
    .line 171
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->f:Landroid/widget/ImageView;

    .line 172
    .line 173
    const/4 v3, 0x0

    .line 174
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 175
    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_1
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->f:Landroid/widget/ImageView;

    .line 179
    .line 180
    const/16 v3, 0x8

    .line 181
    .line 182
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 183
    .line 184
    .line 185
    :goto_1
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->b:I

    .line 186
    .line 187
    if-eq v2, p1, :cond_2

    .line 188
    .line 189
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 190
    .line 191
    if-eqz v2, :cond_3

    .line 192
    .line 193
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->id:Ljava/lang/String;

    .line 194
    .line 195
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    if-eqz v2, :cond_3

    .line 204
    .line 205
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 206
    .line 207
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->b:Landroid/widget/TextView;

    .line 208
    .line 209
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 210
    .line 211
    .line 212
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 213
    .line 214
    if-eqz v2, :cond_4

    .line 215
    .line 216
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->id:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-nez v1, :cond_5

    .line 227
    .line 228
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->c:I

    .line 229
    .line 230
    if-eq v1, p1, :cond_5

    .line 231
    .line 232
    :cond_4
    iget-object p1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g$a;->b:Landroid/widget/TextView;

    .line 233
    .line 234
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 235
    .line 236
    .line 237
    :cond_5
    return-object p2
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$g;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 12
    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/d;->K(Landroid/content/Context;ILcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
