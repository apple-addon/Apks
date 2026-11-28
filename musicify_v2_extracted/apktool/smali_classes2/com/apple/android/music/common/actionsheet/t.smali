.class public Lcom/apple/android/music/common/actionsheet/t;
.super LZ6/c;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lcom/apple/android/music/model/CollectionItemView;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/actionsheet/C;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/actionsheet/C;",
            ">;"
        }
    .end annotation
.end field

.field public e:[Lcom/apple/android/music/common/actionsheet/A;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/actionsheet/C;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/actionsheet/C;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/t;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/t;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/t;->d:Ljava/util/List;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/C;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/CommonHeaderCollectionItem;
    .locals 8

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/common/actionsheet/A;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_f

    .line 6
    .line 7
    check-cast p2, Lcom/apple/android/music/common/actionsheet/A;

    .line 8
    .line 9
    iget v0, p2, Lcom/apple/android/music/common/actionsheet/A;->titleResourceId:I

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/t;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v4, Lcom/apple/android/music/common/actionsheet/A;->SLEEP_TIMER:Lcom/apple/android/music/common/actionsheet/A;

    .line 18
    .line 19
    if-ne p2, v4, :cond_1

    .line 20
    .line 21
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 22
    .line 23
    invoke-static {v4}, Lcom/apple/android/music/playback/SleepTimer;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4}, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet()Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    sget-object v4, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 34
    .line 35
    invoke-virtual {v4}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getOnTickLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v5}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    check-cast v5, Ljava/lang/Long;

    .line 44
    .line 45
    if-eqz v5, :cond_0

    .line 46
    .line 47
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v4

    .line 51
    const-wide/16 v6, 0x3e8

    .line 52
    .line 53
    div-long/2addr v4, v6

    .line 54
    long-to-int v0, v4

    .line 55
    invoke-static {v3, v0}, LBj/a;->e(Landroid/content/Context;I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {v4}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getOnPlayerQueueLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v4}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    check-cast v4, Lkotlin/Pair;

    .line 69
    .line 70
    if-eqz v4, :cond_1

    .line 71
    .line 72
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Ljava/lang/Integer;

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const v5, 0x7f12002d

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v5, v4, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    :cond_1
    :goto_0
    new-instance v3, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 98
    .line 99
    iget v4, p2, Lcom/apple/android/music/common/actionsheet/A;->iconResourceId:I

    .line 100
    .line 101
    invoke-virtual {p1, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-direct {v3, v0, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V

    .line 106
    .line 107
    .line 108
    instance-of p1, p3, Lcom/apple/android/music/model/PlaybackItem;

    .line 109
    .line 110
    if-eqz p1, :cond_3

    .line 111
    .line 112
    move-object p1, p3

    .line 113
    check-cast p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 114
    .line 115
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getRadioLikeState()I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-ne p1, v2, :cond_2

    .line 120
    .line 121
    sget-object v0, Lcom/apple/android/music/common/actionsheet/A;->PLAY_MORE_LIKE_THIS:Lcom/apple/android/music/common/actionsheet/A;

    .line 122
    .line 123
    if-ne p2, v0, :cond_2

    .line 124
    .line 125
    :goto_1
    move p1, v2

    .line 126
    goto :goto_2

    .line 127
    :cond_2
    const/4 v0, 0x2

    .line 128
    if-ne p1, v0, :cond_3

    .line 129
    .line 130
    sget-object p1, Lcom/apple/android/music/common/actionsheet/A;->PLAY_LESS_LIKE_THIS:Lcom/apple/android/music/common/actionsheet/A;

    .line 131
    .line 132
    if-ne p2, p1, :cond_3

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_3
    move p1, v1

    .line 136
    :goto_2
    invoke-virtual {v3, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setShowCheckmark(Z)V

    .line 137
    .line 138
    .line 139
    sget-object p1, Lcom/apple/android/music/common/actionsheet/A;->GET_TICKETS_CONCERT_TITLE:Lcom/apple/android/music/common/actionsheet/A;

    .line 140
    .line 141
    if-ne p2, p1, :cond_4

    .line 142
    .line 143
    invoke-virtual {v3, v2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setSubmenuExpanded(Z)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3, v2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setShowChevronIcon(Z)V

    .line 147
    .line 148
    .line 149
    :cond_4
    sget-object p1, Lcom/apple/android/music/common/actionsheet/A;->GET_TICKETS_CONCERT:Lcom/apple/android/music/common/actionsheet/A;

    .line 150
    .line 151
    if-eq p2, p1, :cond_5

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_5
    instance-of p1, p3, Lcom/apple/android/music/model/Concert;

    .line 155
    .line 156
    if-eqz p1, :cond_8

    .line 157
    .line 158
    move-object p1, p3

    .line 159
    check-cast p1, Lcom/apple/android/music/model/Concert;

    .line 160
    .line 161
    invoke-virtual {p1}, Lcom/apple/android/music/model/Concert;->getTickets()[Lcom/apple/android/music/model/Ticket;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    if-eqz p1, :cond_8

    .line 166
    .line 167
    array-length v0, p1

    .line 168
    if-nez v0, :cond_6

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_6
    array-length v0, p1

    .line 172
    if-ne v0, v2, :cond_7

    .line 173
    .line 174
    invoke-virtual {v3, v2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setShowArrowUpForward(Z)V

    .line 175
    .line 176
    .line 177
    aget-object p1, p1, v1

    .line 178
    .line 179
    invoke-virtual {p1}, Lcom/apple/android/music/model/Ticket;->getVendor()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {v3, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setSubmenuItemSubTitle(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_7
    invoke-virtual {v3, v2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setShowChevronIcon(Z)V

    .line 188
    .line 189
    .line 190
    :cond_8
    :goto_3
    sget-object p1, Lcom/apple/android/music/common/actionsheet/A;->GO_TO_ARTIST_CONCERT:Lcom/apple/android/music/common/actionsheet/A;

    .line 191
    .line 192
    if-eq p2, p1, :cond_9

    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_9
    instance-of p1, p3, Lcom/apple/android/music/model/Concert;

    .line 196
    .line 197
    if-eqz p1, :cond_a

    .line 198
    .line 199
    move-object p1, p3

    .line 200
    check-cast p1, Lcom/apple/android/music/model/Concert;

    .line 201
    .line 202
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistName()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {v3, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setSubmenuItemSubTitle(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_a
    :goto_4
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/t;->e:[Lcom/apple/android/music/common/actionsheet/A;

    .line 210
    .line 211
    if-nez p1, :cond_b

    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_b
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    if-nez p1, :cond_e

    .line 219
    .line 220
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getShortUrl()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    if-eqz p1, :cond_c

    .line 225
    .line 226
    goto :goto_6

    .line 227
    :cond_c
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/t;->e:[Lcom/apple/android/music/common/actionsheet/A;

    .line 228
    .line 229
    array-length p1, p0

    .line 230
    move p3, v1

    .line 231
    :goto_5
    if-ge p3, p1, :cond_e

    .line 232
    .line 233
    aget-object v0, p0, p3

    .line 234
    .line 235
    if-ne v0, p2, :cond_d

    .line 236
    .line 237
    invoke-virtual {v3, v1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setEnabled(Z)V

    .line 238
    .line 239
    .line 240
    return-object v3

    .line 241
    :cond_d
    add-int/lit8 p3, p3, 0x1

    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_e
    :goto_6
    return-object v3

    .line 245
    :cond_f
    instance-of p0, p2, Lcom/apple/android/music/common/actionsheet/D;

    .line 246
    .line 247
    const/4 p1, 0x0

    .line 248
    if-eqz p0, :cond_12

    .line 249
    .line 250
    check-cast p2, Lcom/apple/android/music/common/actionsheet/D;

    .line 251
    .line 252
    new-instance p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 253
    .line 254
    iget-object p3, p2, Lcom/apple/android/music/common/actionsheet/D;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 255
    .line 256
    instance-of v0, p3, Lcom/apple/android/music/model/Concert;

    .line 257
    .line 258
    if-eqz v0, :cond_10

    .line 259
    .line 260
    check-cast p3, Lcom/apple/android/music/model/Concert;

    .line 261
    .line 262
    invoke-virtual {p3}, Lcom/apple/android/music/model/Concert;->getTickets()[Lcom/apple/android/music/model/Ticket;

    .line 263
    .line 264
    .line 265
    move-result-object p3

    .line 266
    if-eqz p3, :cond_10

    .line 267
    .line 268
    iget p2, p2, Lcom/apple/android/music/common/actionsheet/D;->b:I

    .line 269
    .line 270
    invoke-static {p2, p3}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object p2

    .line 274
    check-cast p2, Lcom/apple/android/music/model/Ticket;

    .line 275
    .line 276
    goto :goto_7

    .line 277
    :cond_10
    move-object p2, p1

    .line 278
    :goto_7
    if-eqz p2, :cond_11

    .line 279
    .line 280
    invoke-virtual {p2}, Lcom/apple/android/music/model/Ticket;->getVendor()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p2

    .line 284
    goto :goto_8

    .line 285
    :cond_11
    move-object p2, p1

    .line 286
    :goto_8
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p0, v1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setShowCheckmark(Z)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0, v2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setShowArrowUpForward(Z)V

    .line 293
    .line 294
    .line 295
    return-object p0

    .line 296
    :cond_12
    return-object p1
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/t;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x37

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eq v1, v2, :cond_0

    .line 11
    .line 12
    const/16 v2, 0x38

    .line 13
    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    const/16 v2, 0x39

    .line 17
    .line 18
    if-eq v1, v2, :cond_0

    .line 19
    .line 20
    const/16 v2, 0x3a

    .line 21
    .line 22
    if-eq v1, v2, :cond_0

    .line 23
    .line 24
    move v1, v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 28
    .line 29
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/t;->a:Landroid/content/Context;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_1
    sub-int/2addr p1, v3

    .line 37
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/apple/android/music/common/actionsheet/C;

    .line 42
    .line 43
    invoke-virtual {p0, v4, p1, v0}, Lcom/apple/android/music/common/actionsheet/t;->a(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/C;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lcom/apple/android/music/common/actionsheet/C;

    .line 53
    .line 54
    invoke-virtual {p0, v4, p1, v0}, Lcom/apple/android/music/common/actionsheet/t;->a(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/C;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
.end method

.method public getItemCount()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/t;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x37

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/16 v1, 0x38

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    const/16 v1, 0x39

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    const/16 v1, 0x3a

    .line 21
    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    move v0, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0

    .line 36
    :cond_1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    add-int/2addr p0, v2

    .line 41
    return p0
.end method
