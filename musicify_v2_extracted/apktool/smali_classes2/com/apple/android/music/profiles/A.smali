.class public final synthetic Lcom/apple/android/music/profiles/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/profiles/A;->a:I

    iput-object p3, p0, Lcom/apple/android/music/profiles/A;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/CuratorLabelFragment;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/profiles/A;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/profiles/A;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, Lcom/apple/android/music/profiles/A;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget v0, v0, Lcom/apple/android/music/profiles/A;->a:I

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    move-object/from16 v0, p1

    .line 12
    .line 13
    check-cast v0, Lz0/n;

    .line 14
    .line 15
    move-object/from16 v3, p2

    .line 16
    .line 17
    check-cast v3, Ljava/lang/Integer;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    check-cast v2, Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v2, v0, v1}, Lpc/d0;->a(Ljava/lang/String;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object v0

    .line 34
    :pswitch_0
    move-object/from16 v0, p1

    .line 35
    .line 36
    check-cast v0, Lz0/n;

    .line 37
    .line 38
    move-object/from16 v1, p2

    .line 39
    .line 40
    check-cast v1, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    const/4 v1, 0x7

    .line 46
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    check-cast v2, Loi/a;

    .line 51
    .line 52
    invoke-static {v2, v0, v1}, Lk8/l1;->a(Loi/a;Lz0/n;I)V

    .line 53
    .line 54
    .line 55
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object v0

    .line 58
    :pswitch_1
    move-object/from16 v0, p1

    .line 59
    .line 60
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 61
    .line 62
    move-object/from16 v3, p2

    .line 63
    .line 64
    check-cast v3, Lcom/apple/android/music/profiles/o0;

    .line 65
    .line 66
    const-string v4, "entity"

    .line 67
    .line 68
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string v4, "shelf"

    .line 72
    .line 73
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    sget v4, Lcom/apple/android/music/profiles/CuratorLabelFragment;->c:I

    .line 77
    .line 78
    check-cast v2, Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 79
    .line 80
    iget-object v4, v3, Lcom/apple/android/music/profiles/o0;->f:Ljava/lang/String;

    .line 81
    .line 82
    const/4 v5, 0x0

    .line 83
    iget-object v6, v3, Lcom/apple/android/music/profiles/o0;->a:Ljava/lang/String;

    .line 84
    .line 85
    if-nez v4, :cond_6

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    if-eqz v4, :cond_0

    .line 92
    .line 93
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 98
    .line 99
    if-nez v4, :cond_2

    .line 100
    .line 101
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    if-eqz v0, :cond_1

    .line 106
    .line 107
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    move-object v4, v0

    .line 112
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_1
    move-object v4, v5

    .line 116
    :cond_2
    :goto_0
    if-eqz v4, :cond_3

    .line 117
    .line 118
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-eqz v0, :cond_3

    .line 123
    .line 124
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_3
    move-object v0, v5

    .line 132
    :goto_1
    if-eqz v4, :cond_4

    .line 133
    .line 134
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getHref()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    if-nez v4, :cond_6

    .line 139
    .line 140
    :cond_4
    if-eqz v0, :cond_5

    .line 141
    .line 142
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    move-object v4, v0

    .line 147
    goto :goto_2

    .line 148
    :cond_5
    move-object v4, v5

    .line 149
    :cond_6
    :goto_2
    move-object v11, v4

    .line 150
    iget-object v0, v3, Lcom/apple/android/music/profiles/o0;->g:Ljava/lang/String;

    .line 151
    .line 152
    if-eqz v0, :cond_7

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_7
    const/4 v1, 0x0

    .line 156
    :goto_3
    const-string v0, "playlists"

    .line 157
    .line 158
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_8

    .line 163
    .line 164
    const v0, 0x7f14080c

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    goto :goto_4

    .line 172
    :cond_8
    iget-object v0, v3, Lcom/apple/android/music/profiles/o0;->b:Ljava/lang/String;

    .line 173
    .line 174
    :goto_4
    iget-object v4, v3, Lcom/apple/android/music/profiles/o0;->c:Ljava/util/List;

    .line 175
    .line 176
    invoke-static {v4}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 181
    .line 182
    if-eqz v7, :cond_9

    .line 183
    .line 184
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 185
    .line 186
    .line 187
    move-result v7

    .line 188
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    goto :goto_5

    .line 193
    :cond_9
    move-object v7, v5

    .line 194
    :goto_5
    if-eqz v11, :cond_f

    .line 195
    .line 196
    const-string v8, "intent_key_path"

    .line 197
    .line 198
    invoke-static {v8, v11}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 199
    .line 200
    .line 201
    move-result-object v14

    .line 202
    const-string v8, "top-songs"

    .line 203
    .line 204
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    const-string v8, "intent_key_is_from_top_songs"

    .line 209
    .line 210
    invoke-virtual {v14, v8, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 211
    .line 212
    .line 213
    const-string v6, "url"

    .line 214
    .line 215
    invoke-virtual {v14, v6, v11}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    const-string v6, "titleOfPage"

    .line 219
    .line 220
    invoke-virtual {v14, v6, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    const-string v0, "KEY_INCLUDE_RELATIONSHIPS"

    .line 224
    .line 225
    iget-boolean v6, v3, Lcom/apple/android/music/profiles/o0;->j:Z

    .line 226
    .line 227
    invoke-virtual {v14, v0, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 228
    .line 229
    .line 230
    if-eqz v7, :cond_a

    .line 231
    .line 232
    const-string v0, "intent_key_content_type"

    .line 233
    .line 234
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    invoke-virtual {v14, v0, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 239
    .line 240
    .line 241
    :cond_a
    iget-object v0, v3, Lcom/apple/android/music/profiles/o0;->h:Ljava/lang/String;

    .line 242
    .line 243
    if-eqz v0, :cond_b

    .line 244
    .line 245
    const-string v6, "KEY_RECOMMENDATION_ID"

    .line 246
    .line 247
    invoke-virtual {v14, v6, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    :cond_b
    iget-object v0, v3, Lcom/apple/android/music/profiles/o0;->i:Ljava/lang/Integer;

    .line 251
    .line 252
    if-eqz v0, :cond_c

    .line 253
    .line 254
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    const-string v3, "KEY_PAGINATION_OFFSET"

    .line 259
    .line 260
    invoke-virtual {v14, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 261
    .line 262
    .line 263
    :cond_c
    if-eqz v1, :cond_d

    .line 264
    .line 265
    const v0, 0x7f0a0083

    .line 266
    .line 267
    .line 268
    :goto_6
    move v13, v0

    .line 269
    goto :goto_7

    .line 270
    :cond_d
    const v0, 0x7f0a0064

    .line 271
    .line 272
    .line 273
    goto :goto_6

    .line 274
    :goto_7
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 275
    .line 276
    .line 277
    move-result-object v12

    .line 278
    const/4 v15, 0x0

    .line 279
    const/16 v16, 0x0

    .line 280
    .line 281
    const/16 v17, 0xc

    .line 282
    .line 283
    invoke-static/range {v12 .. v17}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 284
    .line 285
    .line 286
    invoke-static {v4}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 291
    .line 292
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    sget-object v8, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 297
    .line 298
    sget-object v9, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 299
    .line 300
    invoke-virtual {v2}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 301
    .line 302
    .line 303
    move-result-object v12

    .line 304
    if-eqz v0, :cond_e

    .line 305
    .line 306
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    :cond_e
    move-object v13, v5

    .line 311
    const-string v16, "seeAll"

    .line 312
    .line 313
    const/16 v17, 0x0

    .line 314
    .line 315
    const-string v15, "button"

    .line 316
    .line 317
    const/4 v14, 0x0

    .line 318
    invoke-virtual/range {v12 .. v17}, Lcom/apple/android/music/common/t0;->y0(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    .line 319
    .line 320
    .line 321
    move-result-object v12

    .line 322
    const/4 v13, 0x0

    .line 323
    const-string v10, "seeAll"

    .line 324
    .line 325
    invoke-static/range {v7 .. v13}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 326
    .line 327
    .line 328
    :cond_f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 329
    .line 330
    return-object v0

    .line 331
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
