.class public final synthetic LX3/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LX3/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX3/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LX3/l;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LX3/l;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, LX3/l;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 11
    .line 12
    iget-object v2, v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    goto/16 :goto_6

    .line 17
    .line 18
    :cond_0
    invoke-interface {v1}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    goto/16 :goto_6

    .line 25
    .line 26
    :cond_1
    invoke-virtual {v3}, LJ4/B;->g()Landroid/os/Bundle;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    const-string v5, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_EDIT_QUEUE"

    .line 31
    .line 32
    const/4 v6, 0x1

    .line 33
    invoke-virtual {v4, v5, v6}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    iget-boolean v5, v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->v0:Z

    .line 38
    .line 39
    if-eqz v5, :cond_e

    .line 40
    .line 41
    iput-boolean v6, v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->m0:Z

    .line 42
    .line 43
    iget-object v5, v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 44
    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    iget-boolean v5, v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->n0:Z

    .line 48
    .line 49
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    iput-object v5, v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 54
    .line 55
    :cond_2
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    iget-object v8, v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 64
    .line 65
    const/4 v9, 0x0

    .line 66
    const-string v10, "adapter"

    .line 67
    .line 68
    if-eqz v8, :cond_d

    .line 69
    .line 70
    iget v8, v8, Lea/a;->n:I

    .line 71
    .line 72
    if-gt v5, v8, :cond_3

    .line 73
    .line 74
    if-gt v8, v7, :cond_3

    .line 75
    .line 76
    invoke-virtual {v2, v8}, Landroidx/recyclerview/widget/LinearLayoutManager;->E(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 83
    .line 84
    .line 85
    :cond_3
    new-instance v12, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 88
    .line 89
    .line 90
    iget-object v0, v0, LX3/l;->c:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, Lz3/M;

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-nez v5, :cond_6

    .line 102
    .line 103
    new-instance v5, Lz3/M$d;

    .line 104
    .line 105
    invoke-direct {v5}, Lz3/M$d;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3}, LJ4/B;->Z()I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    invoke-virtual {v0}, Lz3/M;->o()I

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    :goto_0
    if-ge v3, v7, :cond_6

    .line 117
    .line 118
    const-wide/16 v13, 0x0

    .line 119
    .line 120
    invoke-virtual {v0, v3, v5, v13, v14}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    iget-object v8, v8, Lz3/M$d;->c:Lz3/w;

    .line 125
    .line 126
    const-string v11, "mediaItem"

    .line 127
    .line 128
    invoke-static {v8, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    iget-object v11, v8, Lz3/w;->d:Lz3/y;

    .line 132
    .line 133
    iget-object v13, v11, Lz3/y;->J:Landroid/os/Bundle;

    .line 134
    .line 135
    if-eqz v13, :cond_4

    .line 136
    .line 137
    const-string v14, "com.apple.android.music.playback.metadata.METADATA_KEY_IS_IN_QUEUE_SECTION"

    .line 138
    .line 139
    invoke-virtual {v13, v14, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 140
    .line 141
    .line 142
    move-result v13

    .line 143
    if-ne v13, v6, :cond_4

    .line 144
    .line 145
    new-instance v11, Lfa/e;

    .line 146
    .line 147
    const/4 v13, 0x4

    .line 148
    invoke-direct {v11, v8, v13}, Lfa/e;-><init>(Lz3/w;I)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_4
    iget-object v11, v11, Lz3/y;->J:Landroid/os/Bundle;

    .line 156
    .line 157
    if-eqz v11, :cond_5

    .line 158
    .line 159
    const-string v13, "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"

    .line 160
    .line 161
    invoke-virtual {v11, v13, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 162
    .line 163
    .line 164
    move-result v11

    .line 165
    if-ne v11, v6, :cond_5

    .line 166
    .line 167
    new-instance v11, Lfa/e;

    .line 168
    .line 169
    const/16 v13, 0x9

    .line 170
    .line 171
    invoke-direct {v11, v8, v13}, Lfa/e;-><init>(Lz3/w;I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_5
    new-instance v11, Lfa/e;

    .line 179
    .line 180
    const/4 v13, 0x7

    .line 181
    invoke-direct {v11, v8, v13}, Lfa/e;-><init>(Lz3/w;I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_6
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-nez v0, :cond_e

    .line 195
    .line 196
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 197
    .line 198
    iget v0, v0, Lcom/apple/android/music/player/Y0;->H:I

    .line 199
    .line 200
    const/4 v3, 0x2

    .line 201
    if-ne v0, v3, :cond_7

    .line 202
    .line 203
    move v14, v6

    .line 204
    goto :goto_2

    .line 205
    :cond_7
    move v14, v2

    .line 206
    :goto_2
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 207
    .line 208
    .line 209
    move-result-object v11

    .line 210
    iget-object v13, v1, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 211
    .line 212
    const-string v0, "viewController"

    .line 213
    .line 214
    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    if-eqz v0, :cond_9

    .line 222
    .line 223
    invoke-interface {v1}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    if-eqz v0, :cond_8

    .line 228
    .line 229
    invoke-virtual {v0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    goto :goto_3

    .line 234
    :cond_8
    move-object v0, v9

    .line 235
    :goto_3
    if-eqz v0, :cond_9

    .line 236
    .line 237
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"

    .line 238
    .line 239
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    move v15, v0

    .line 244
    goto :goto_4

    .line 245
    :cond_9
    move v15, v2

    .line 246
    :goto_4
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    if-eqz v0, :cond_b

    .line 251
    .line 252
    invoke-interface {v1}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    if-eqz v0, :cond_a

    .line 257
    .line 258
    invoke-virtual {v0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    goto :goto_5

    .line 263
    :cond_a
    move-object v0, v9

    .line 264
    :goto_5
    if-eqz v0, :cond_b

    .line 265
    .line 266
    const-string v2, "com.apple.android.music.playback.playbackstate.EXTRA_HAS_MULTIPLE_CONTAINERS"

    .line 267
    .line 268
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    :cond_b
    move/from16 v16, v2

    .line 273
    .line 274
    invoke-virtual/range {v11 .. v16}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->updateQueue(Ljava/util/List;Lcom/apple/android/music/player/e1;ZZZ)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->e2()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-virtual {v0, v2}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->updateContinuePlayingSubtitle(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 289
    .line 290
    if-eqz v0, :cond_c

    .line 291
    .line 292
    iput-boolean v4, v0, Lea/a;->k:Z

    .line 293
    .line 294
    goto :goto_6

    .line 295
    :cond_c
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    throw v9

    .line 299
    :cond_d
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    throw v9

    .line 303
    :cond_e
    :goto_6
    return-void

    .line 304
    :pswitch_0
    iget-object v1, v0, LX3/l;->b:Ljava/lang/Object;

    .line 305
    .line 306
    check-cast v1, LX3/J$a;

    .line 307
    .line 308
    iget-object v0, v0, LX3/l;->c:Ljava/lang/Object;

    .line 309
    .line 310
    check-cast v0, Lz3/W;

    .line 311
    .line 312
    invoke-interface {v1, v0}, LX3/J$a;->onVideoSizeChanged(Lz3/W;)V

    .line 313
    .line 314
    .line 315
    return-void

    .line 316
    nop

    .line 317
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
