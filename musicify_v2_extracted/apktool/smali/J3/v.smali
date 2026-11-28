.class public final synthetic LJ3/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LC3/o;
.implements LDh/e;
.implements LDh/g;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LJ3/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LJ3/b$a;LR3/q;LR3/t;I)V
    .locals 0

    .line 2
    const/4 p1, 0x0

    iput p1, p0, LJ3/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget p0, p0, LJ3/v;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/model/social/SocialBadgeResponse;

    .line 7
    .line 8
    sget-boolean p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1:Z

    .line 9
    .line 10
    return-void

    .line 11
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/model/AccountNotificationsStateResponse;

    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    sget-object p0, Lja/t0;->a:Lja/t0;

    .line 18
    .line 19
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 24
    .line 25
    sget-object v0, Lja/t0;->c:LO2/e$a;

    .line 26
    .line 27
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void

    .line 31
    :pswitch_1
    check-cast p1, LJ4/n4;

    .line 32
    .line 33
    invoke-virtual {p1}, LJ4/n4;->w()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lcom/apple/android/music/common/O;

    .line 2
    .line 3
    iget-boolean p0, p1, Lcom/apple/android/music/common/O;->h:Z

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    const/4 p0, 0x1

    .line 9
    iput-boolean p0, p1, Lcom/apple/android/music/common/O;->h:Z

    .line 10
    .line 11
    iget-object v0, p1, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-object v1, p1, Lcom/apple/android/music/common/O;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-static {v2, v0}, Lq8/G0;->h(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LF9/o;->j(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-static {}, LF9/o;->t()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    sget-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$c;->Unknown:Lcom/apple/android/medialibrary/library/MediaLibrary$c;

    .line 64
    .line 65
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 66
    .line 67
    invoke-virtual {v4, v0, v5, v3}, Lcom/apple/android/medialibrary/library/a;->w(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;Z)Lzh/m;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    new-instance v4, LF9/n;

    .line 72
    .line 73
    invoke-direct {v4, v0, v2}, LF9/n;-><init>(Ljava/util/List;Ljava/util/LinkedHashMap;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v4}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    :goto_0
    invoke-static {v2}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    :goto_1
    new-instance v2, LJ4/X0;

    .line 86
    .line 87
    const/4 v3, 0x2

    .line 88
    invoke-direct {v2, p1, v3, v1}, LJ4/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget-object v3, LFh/a;->e:LFh/a$j;

    .line 92
    .line 93
    invoke-virtual {v0, v2, v3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 94
    .line 95
    .line 96
    :try_start_0
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->await()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, LM6/d;->d()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 100
    .line 101
    .line 102
    return-object p1

    .line 103
    :catch_0
    move-exception p0

    .line 104
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 105
    .line 106
    .line 107
    :goto_2
    return-object p1

    .line 108
    :cond_3
    new-instance v2, Lcom/apple/android/music/common/K;

    .line 109
    .line 110
    invoke-direct {v2}, Lcom/apple/android/music/common/K;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    iput-object v1, v2, Lcom/apple/android/music/common/K;->h:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 117
    .line 118
    const/4 v1, 0x4

    .line 119
    invoke-static {v0, v1}, Lcom/apple/android/music/model/Album;->isRepresentingMediaType(Lcom/apple/android/music/model/CollectionItemView;I)Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-static {v0, p0}, Lcom/apple/android/music/model/Album;->isRepresentingMediaType(Lcom/apple/android/music/model/CollectionItemView;I)Z

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    if-nez v4, :cond_4

    .line 128
    .line 129
    if-eqz v1, :cond_5

    .line 130
    .line 131
    :cond_4
    move v3, p0

    .line 132
    :cond_5
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    if-eq v4, p0, :cond_b

    .line 137
    .line 138
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    const/16 v5, 0x24

    .line 143
    .line 144
    if-ne v4, v5, :cond_6

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_6
    if-eqz v3, :cond_a

    .line 148
    .line 149
    instance-of v4, v0, Lcom/apple/android/music/model/extensions/Delegator;

    .line 150
    .line 151
    if-eqz v4, :cond_7

    .line 152
    .line 153
    move-object v4, v0

    .line 154
    check-cast v4, Lcom/apple/android/music/model/extensions/Delegator;

    .line 155
    .line 156
    invoke-interface {v4}, Lcom/apple/android/music/model/extensions/Delegator;->getDelegate()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    goto :goto_3

    .line 161
    :cond_7
    move-object v4, v0

    .line 162
    :goto_3
    instance-of v5, v4, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 163
    .line 164
    if-eqz v5, :cond_8

    .line 165
    .line 166
    check-cast v4, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 167
    .line 168
    invoke-virtual {v4}, Lcom/apple/android/music/model/AlbumCollectionItem;->getRepresentativeItemPersistentID()J

    .line 169
    .line 170
    .line 171
    move-result-wide v4

    .line 172
    iput-wide v4, v2, Lcom/apple/android/music/common/K;->a:J

    .line 173
    .line 174
    :cond_8
    if-eqz v1, :cond_9

    .line 175
    .line 176
    const/16 v1, 0x1e

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_9
    const/4 v1, 0x2

    .line 180
    :goto_4
    iput v1, v2, Lcom/apple/android/music/common/K;->c:I

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_a
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 184
    .line 185
    .line 186
    move-result-wide v4

    .line 187
    iput-wide v4, v2, Lcom/apple/android/music/common/K;->a:J

    .line 188
    .line 189
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    iput v1, v2, Lcom/apple/android/music/common/K;->c:I

    .line 194
    .line 195
    goto :goto_6

    .line 196
    :cond_b
    :goto_5
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 197
    .line 198
    .line 199
    move-result-wide v4

    .line 200
    iput-wide v4, v2, Lcom/apple/android/music/common/K;->a:J

    .line 201
    .line 202
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 203
    .line 204
    .line 205
    move-result-wide v4

    .line 206
    iput-wide v4, v2, Lcom/apple/android/music/common/K;->b:J

    .line 207
    .line 208
    const/4 v1, 0x3

    .line 209
    iput v1, v2, Lcom/apple/android/music/common/K;->c:I

    .line 210
    .line 211
    :goto_6
    iget v1, v2, Lcom/apple/android/music/common/K;->c:I

    .line 212
    .line 213
    iget-object v4, p1, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 214
    .line 215
    const/16 v5, 0x1b

    .line 216
    .line 217
    if-ne v1, v5, :cond_c

    .line 218
    .line 219
    iput-boolean p0, v2, Lcom/apple/android/music/common/K;->e:Z

    .line 220
    .line 221
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    return-object p1

    .line 225
    :cond_c
    const/16 p0, 0x21

    .line 226
    .line 227
    if-eq v1, p0, :cond_11

    .line 228
    .line 229
    const/16 p0, 0x1a

    .line 230
    .line 231
    if-ne v1, p0, :cond_d

    .line 232
    .line 233
    goto :goto_8

    .line 234
    :cond_d
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    if-nez p0, :cond_10

    .line 239
    .line 240
    if-eqz v3, :cond_e

    .line 241
    .line 242
    iget-wide v5, v2, Lcom/apple/android/music/common/K;->a:J

    .line 243
    .line 244
    const-wide/16 v7, 0x0

    .line 245
    .line 246
    cmp-long p0, v5, v7

    .line 247
    .line 248
    if-eqz p0, :cond_e

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_e
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 252
    .line 253
    .line 254
    move-result p0

    .line 255
    const/4 v1, 0x6

    .line 256
    if-ne p0, v1, :cond_f

    .line 257
    .line 258
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    return-object p1

    .line 262
    :cond_f
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 266
    .line 267
    .line 268
    const-string p0, "error url"

    .line 269
    .line 270
    iget-object v1, v2, Lcom/apple/android/music/common/K;->h:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 271
    .line 272
    invoke-interface {v0, p0, v1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 273
    .line 274
    .line 275
    return-object p1

    .line 276
    :cond_10
    :goto_7
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 280
    .line 281
    .line 282
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    return-object p1

    .line 289
    :cond_11
    :goto_8
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    return-object p1
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
