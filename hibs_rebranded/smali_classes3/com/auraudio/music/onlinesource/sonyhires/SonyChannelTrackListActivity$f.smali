.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;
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

.field public final synthetic e:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, -0x1

    .line 14
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->b:I

    .line 15
    .line 16
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->c:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->c(Ljava/util/List;)V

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
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->b:I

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->a:Ljava/util/List;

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

.method public d(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->c:I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->a:Ljava/util/List;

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
    .locals 6

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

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
    const v0, 0x7f0d028f

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;)V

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
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->c:Landroid/widget/ImageView;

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
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->b:Landroid/widget/TextView;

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
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->a:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f0a06cc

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
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->d:Landroid/widget/ImageView;

    .line 69
    .line 70
    const v1, 0x7f0a01fb

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Landroid/widget/LinearLayout;

    .line 78
    .line 79
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->e:Landroid/widget/LinearLayout;

    .line 80
    .line 81
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->d:Landroid/widget/ImageView;

    .line 82
    .line 83
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;

    .line 95
    .line 96
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->a:Ljava/util/List;

    .line 97
    .line 98
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 103
    .line 104
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 105
    .line 106
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    iget-object v4, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->c:Landroid/widget/ImageView;

    .line 111
    .line 112
    invoke-static {v2, v3, v4}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 113
    .line 114
    .line 115
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->d:Landroid/widget/ImageView;

    .line 116
    .line 117
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->b:Landroid/widget/TextView;

    .line 125
    .line 126
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->a:Landroid/widget/TextView;

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 140
    .line 141
    .line 142
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->e:Landroid/widget/LinearLayout;

    .line 143
    .line 144
    invoke-virtual {v2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLabelList()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    if-nez v3, :cond_1

    .line 156
    .line 157
    const-class v3, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 158
    .line 159
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    if-eqz v2, :cond_1

    .line 164
    .line 165
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    if-lez v3, :cond_1

    .line 170
    .line 171
    const/4 v3, 0x0

    .line 172
    :goto_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    if-ge v3, v4, :cond_1

    .line 177
    .line 178
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 179
    .line 180
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    check-cast v5, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 185
    .line 186
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;->getUrl()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    invoke-static {v4, v5}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;Ljava/lang/String;)Landroid/widget/ImageView;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    iget-object v5, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->e:Landroid/widget/LinearLayout;

    .line 195
    .line 196
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 197
    .line 198
    .line 199
    add-int/lit8 v3, v3, 0x1

    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_1
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->c:I

    .line 203
    .line 204
    if-ne v2, p1, :cond_2

    .line 205
    .line 206
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 207
    .line 208
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->b:Landroid/widget/TextView;

    .line 209
    .line 210
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 211
    .line 212
    .line 213
    :cond_2
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->b:I

    .line 214
    .line 215
    if-eq v2, p1, :cond_3

    .line 216
    .line 217
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 218
    .line 219
    if-eqz v2, :cond_4

    .line 220
    .line 221
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    if-eqz v2, :cond_4

    .line 232
    .line 233
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 234
    .line 235
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->b:Landroid/widget/TextView;

    .line 236
    .line 237
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 238
    .line 239
    .line 240
    :cond_4
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 241
    .line 242
    if-eqz v2, :cond_5

    .line 243
    .line 244
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-nez v1, :cond_6

    .line 255
    .line 256
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->c:I

    .line 257
    .line 258
    if-eq v1, p1, :cond_6

    .line 259
    .line 260
    :cond_5
    iget-object p1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f$a;->b:Landroid/widget/TextView;

    .line 261
    .line 262
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 263
    .line 264
    .line 265
    :cond_6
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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->e:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
