.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "m"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->a:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->b(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->a:Ljava/util/List;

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
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const p3, 0x7f0d0287

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;

    .line 22
    .line 23
    invoke-direct {p3, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->c:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v0, 0x7f0a04b5

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->b:Landroid/widget/TextView;

    .line 47
    .line 48
    const v0, 0x7f0a04b7

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->a:Landroid/widget/TextView;

    .line 58
    .line 59
    const v0, 0x7f0a06cc

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/ImageView;

    .line 67
    .line 68
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->d:Landroid/widget/ImageView;

    .line 69
    .line 70
    const v0, 0x7f0a01fb

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/LinearLayout;

    .line 78
    .line 79
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->e:Landroid/widget/LinearLayout;

    .line 80
    .line 81
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    check-cast p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;

    .line 90
    .line 91
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->a:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getSmall()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iget-object v2, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->c:Landroid/widget/ImageView;

    .line 106
    .line 107
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 111
    .line 112
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-nez v0, :cond_1

    .line 117
    .line 118
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getAccessType()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    const-string v1, "D"

    .line 123
    .line 124
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_1

    .line 129
    .line 130
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->b:Landroid/widget/TextView;

    .line 131
    .line 132
    new-instance v1, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    const-string v2, "[\u4e0b\u8f7d\u5546\u57ce]"

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getName()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_1
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->b:Landroid/widget/TextView;

    .line 158
    .line 159
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getName()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 164
    .line 165
    .line 166
    :goto_1
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->a:Landroid/widget/TextView;

    .line 167
    .line 168
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getArtist()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 173
    .line 174
    .line 175
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->e:Landroid/widget/LinearLayout;

    .line 176
    .line 177
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 178
    .line 179
    .line 180
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 181
    .line 182
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    const/4 v1, 0x0

    .line 187
    if-eqz v0, :cond_2

    .line 188
    .line 189
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getLabelList()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 194
    .line 195
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    if-eqz p1, :cond_3

    .line 200
    .line 201
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-lez v0, :cond_3

    .line 206
    .line 207
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-ge v1, v0, :cond_3

    .line 212
    .line 213
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 214
    .line 215
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 220
    .line 221
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;->getUrl()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-static {v0, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;)Landroid/widget/ImageView;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    iget-object v2, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->e:Landroid/widget/LinearLayout;

    .line 230
    .line 231
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 232
    .line 233
    .line 234
    add-int/lit8 v1, v1, 0x1

    .line 235
    .line 236
    goto :goto_2

    .line 237
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getLabelList4Download()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/DownloadAlbumLabel;

    .line 242
    .line 243
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    if-eqz p1, :cond_3

    .line 248
    .line 249
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-lez v0, :cond_3

    .line 254
    .line 255
    :goto_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-ge v1, v0, :cond_3

    .line 260
    .line 261
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 262
    .line 263
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/DownloadAlbumLabel;

    .line 268
    .line 269
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/DownloadAlbumLabel;->getIconUrl()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    invoke-static {v0, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;)Landroid/widget/ImageView;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    iget-object v2, p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m$a;->e:Landroid/widget/LinearLayout;

    .line 278
    .line 279
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 280
    .line 281
    .line 282
    add-int/lit8 v1, v1, 0x1

    .line 283
    .line 284
    goto :goto_3

    .line 285
    :cond_3
    return-object p2
.end method
