.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;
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

.field public d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

.field public final synthetic e:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, -0x1

    .line 14
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->b:I

    .line 15
    .line 16
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->c:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->d(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 9
    .line 10
    invoke-static {v1}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object v1, LO2/c;->f:LO2/c;

    .line 23
    .line 24
    invoke-virtual {p1, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$a;

    .line 29
    .line 30
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;Landroid/widget/ImageView;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public c(I)V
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
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->b:I

    .line 18
    .line 19
    return-void
.end method

.method public final d(Ljava/util/List;)V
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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->a:Ljava/util/List;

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

.method public e(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->c:I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->a:Ljava/util/List;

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
    .locals 7

    .line 1
    const/4 p3, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const v2, 0x7f0d02c2

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;)V

    .line 26
    .line 27
    .line 28
    const v3, 0x7f0a04b4

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroid/widget/ImageView;

    .line 36
    .line 37
    iput-object v3, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->c:Landroid/widget/ImageView;

    .line 38
    .line 39
    const v3, 0x7f0a04b5

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Landroid/widget/TextView;

    .line 47
    .line 48
    iput-object v3, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->b:Landroid/widget/TextView;

    .line 49
    .line 50
    const v3, 0x7f0a04b7

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Landroid/widget/TextView;

    .line 58
    .line 59
    iput-object v3, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->a:Landroid/widget/TextView;

    .line 60
    .line 61
    const v3, 0x7f0a01fb

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Landroid/widget/LinearLayout;

    .line 69
    .line 70
    iput-object v3, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->d:Landroid/widget/LinearLayout;

    .line 71
    .line 72
    const v3, 0x7f0a06cc

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Landroid/widget/ImageView;

    .line 80
    .line 81
    iput-object v3, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->e:Landroid/widget/ImageView;

    .line 82
    .line 83
    const v3, 0x7f0a08b8

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    check-cast v3, Landroid/widget/TextView;

    .line 91
    .line 92
    iput-object v3, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->f:Landroid/widget/TextView;

    .line 93
    .line 94
    iget-object v3, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->e:Landroid/widget/ImageView;

    .line 95
    .line 96
    invoke-virtual {v3, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;

    .line 108
    .line 109
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->a:Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 116
    .line 117
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 118
    .line 119
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    iget-object v6, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->c:Landroid/widget/ImageView;

    .line 124
    .line 125
    invoke-static {v4, v5, v6}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 126
    .line 127
    .line 128
    iget-object v4, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->b:Landroid/widget/TextView;

    .line 129
    .line 130
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    iget-object v4, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->b:Landroid/widget/TextView;

    .line 138
    .line 139
    const/16 v5, 0x19

    .line 140
    .line 141
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setMaxEms(I)V

    .line 142
    .line 143
    .line 144
    iget-object v4, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->a:Landroid/widget/TextView;

    .line 145
    .line 146
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    iget-object v4, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->a:Landroid/widget/TextView;

    .line 154
    .line 155
    const/16 v5, 0x24

    .line 156
    .line 157
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setMaxEms(I)V

    .line 158
    .line 159
    .line 160
    iget-object v4, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->f:Landroid/widget/TextView;

    .line 161
    .line 162
    add-int/lit8 v5, p1, 0x1

    .line 163
    .line 164
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    new-array v6, v0, [Ljava/lang/Object;

    .line 169
    .line 170
    aput-object v5, v6, p3

    .line 171
    .line 172
    const-string v5, "%02d"

    .line 173
    .line 174
    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 179
    .line 180
    .line 181
    iget-object v4, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->e:Landroid/widget/ImageView;

    .line 182
    .line 183
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    invoke-virtual {v4, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    iget-object v4, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->d:Landroid/widget/LinearLayout;

    .line 191
    .line 192
    invoke-virtual {v4}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLabelList()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    if-nez v5, :cond_2

    .line 204
    .line 205
    const-class v5, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 206
    .line 207
    invoke-static {v4, v5}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    if-eqz v4, :cond_2

    .line 212
    .line 213
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    if-lez v5, :cond_2

    .line 218
    .line 219
    :goto_1
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    if-ge p3, v5, :cond_2

    .line 224
    .line 225
    invoke-interface {v4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    check-cast v5, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 230
    .line 231
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;->getUrl()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    if-eqz v5, :cond_1

    .line 236
    .line 237
    invoke-virtual {p0, v5}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->b(Ljava/lang/String;)Landroid/widget/ImageView;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    iget-object v6, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->d:Landroid/widget/LinearLayout;

    .line 242
    .line 243
    invoke-virtual {v6, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 244
    .line 245
    .line 246
    :cond_1
    add-int/2addr p3, v0

    .line 247
    goto :goto_1

    .line 248
    :cond_2
    iget p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->c:I

    .line 249
    .line 250
    if-ne p3, p1, :cond_3

    .line 251
    .line 252
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 253
    .line 254
    iget-object v0, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->b:Landroid/widget/TextView;

    .line 255
    .line 256
    invoke-static {p3, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 257
    .line 258
    .line 259
    :cond_3
    iget p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->b:I

    .line 260
    .line 261
    if-eq p3, p1, :cond_4

    .line 262
    .line 263
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 264
    .line 265
    if-eqz p3, :cond_5

    .line 266
    .line 267
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result p3

    .line 277
    if-eqz p3, :cond_5

    .line 278
    .line 279
    :cond_4
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 280
    .line 281
    iget-object v0, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->b:Landroid/widget/TextView;

    .line 282
    .line 283
    invoke-static {p3, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 284
    .line 285
    .line 286
    :cond_5
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 287
    .line 288
    if-eqz p3, :cond_6

    .line 289
    .line 290
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 291
    .line 292
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result p3

    .line 300
    if-nez p3, :cond_7

    .line 301
    .line 302
    iget p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->c:I

    .line 303
    .line 304
    if-eq p3, p1, :cond_7

    .line 305
    .line 306
    :cond_6
    iget-object p1, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->b:Landroid/widget/TextView;

    .line 307
    .line 308
    invoke-virtual {p1, v1, v1, v1, v1}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 309
    .line 310
    .line 311
    :cond_7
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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/onlinesource/sonyhires/d;->L(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
