.class public final synthetic LSb/w1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LSb/w1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, LSb/w1;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    sget v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 8
    .line 9
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 12
    .line 13
    invoke-virtual {p0}, LYb/f;->dismissAlertDialog()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->b:Landroidx/lifecycle/d0;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->cancelDownloading()V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_0
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lmc/H;

    .line 33
    .line 34
    iget-object v1, p0, Lmc/H;->b:Ljava/lang/String;

    .line 35
    .line 36
    sget-object v1, Lmc/O;->a:Lmc/O;

    .line 37
    .line 38
    iget-object p0, p0, Lmc/H;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    const/4 v2, 0x6

    .line 41
    invoke-static {v1, p0, v0, v0, v2}, Lmc/O;->k(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;IZI)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_1
    sget-object v0, Lp0/X;->a:LI/p;

    .line 48
    .line 49
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Lz0/D1;

    .line 52
    .line 53
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, LU0/c;

    .line 58
    .line 59
    iget-wide v0, p0, LU0/c;->a:J

    .line 60
    .line 61
    new-instance p0, LU0/c;

    .line 62
    .line 63
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 64
    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_2
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_3
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 78
    .line 79
    move-object v3, p0

    .line 80
    check-cast v3, Lj3/h;

    .line 81
    .line 82
    iget-object p0, v3, Lj3/h;->e:LQa/b;

    .line 83
    .line 84
    invoke-virtual {p0}, LQa/b;->invoke()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Ljava/lang/Number;

    .line 89
    .line 90
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 91
    .line 92
    .line 93
    move-result-wide v4

    .line 94
    new-instance v1, Lkotlin/jvm/internal/E;

    .line 95
    .line 96
    invoke-direct {v1}, Lkotlin/jvm/internal/E;-><init>()V

    .line 97
    .line 98
    .line 99
    new-instance v2, Lkotlin/jvm/internal/E;

    .line 100
    .line 101
    invoke-direct {v2}, Lkotlin/jvm/internal/E;-><init>()V

    .line 102
    .line 103
    .line 104
    iget-object p0, v3, Lj3/h;->g:Ljava/lang/Object;

    .line 105
    .line 106
    monitor-enter p0

    .line 107
    :try_start_0
    iget-wide v6, v3, Lj3/h;->j:J

    .line 108
    .line 109
    sub-long v6, v4, v6

    .line 110
    .line 111
    iput-wide v6, v1, Lkotlin/jvm/internal/E;->a:J

    .line 112
    .line 113
    iget v0, v3, Lj3/h;->h:I

    .line 114
    .line 115
    int-to-long v6, v0

    .line 116
    const-wide/32 v8, 0x3b9aca00

    .line 117
    .line 118
    .line 119
    div-long/2addr v8, v6

    .line 120
    iput-wide v8, v2, Lkotlin/jvm/internal/E;->a:J

    .line 121
    .line 122
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    .line 124
    monitor-exit p0

    .line 125
    iget-object p0, v3, Lj3/h;->a:Lj3/G;

    .line 126
    .line 127
    new-instance v0, Lj3/f;

    .line 128
    .line 129
    const/4 v6, 0x0

    .line 130
    invoke-direct/range {v0 .. v6}, Lj3/f;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lj3/h;JLkotlin/coroutines/Continuation;)V

    .line 131
    .line 132
    .line 133
    const/4 v1, 0x3

    .line 134
    const/4 v2, 0x0

    .line 135
    invoke-static {p0, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 136
    .line 137
    .line 138
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :catchall_0
    move-exception v0

    .line 142
    monitor-exit p0

    .line 143
    throw v0

    .line 144
    :pswitch_4
    new-instance v0, Lcom/apple/android/music/common/views/b0;

    .line 145
    .line 146
    const v1, 0x7f0a0081

    .line 147
    .line 148
    .line 149
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 150
    .line 151
    .line 152
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 155
    .line 156
    invoke-virtual {p0, v0}, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 157
    .line 158
    .line 159
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 160
    .line 161
    return-object p0

    .line 162
    :pswitch_5
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast p0, Ljava/lang/Exception;

    .line 165
    .line 166
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    const-string v0, "loadUserProfileWithHandleSuggestion() - Error loading handle suggestions: "

    .line 171
    .line 172
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    return-object p0

    .line 177
    :pswitch_6
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast p0, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;

    .line 180
    .line 181
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    if-eqz p0, :cond_0

    .line 186
    .line 187
    invoke-virtual {p0}, Le/i;->m0()Le/y;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    if-eqz p0, :cond_0

    .line 192
    .line 193
    invoke-virtual {p0}, Le/y;->d()V

    .line 194
    .line 195
    .line 196
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    return-object p0

    .line 199
    :pswitch_7
    sget v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 200
    .line 201
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 202
    .line 203
    check-cast p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 204
    .line 205
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    iget-object v3, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->b:LO4/L;

    .line 210
    .line 211
    const/4 v4, 0x0

    .line 212
    const v1, 0x7f0a09c4

    .line 213
    .line 214
    .line 215
    const/4 v2, 0x0

    .line 216
    const/16 v5, 0xa

    .line 217
    .line 218
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 219
    .line 220
    .line 221
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 222
    .line 223
    return-object p0

    .line 224
    :pswitch_8
    sget-object v0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 225
    .line 226
    new-instance v0, LGa/c;

    .line 227
    .line 228
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 231
    .line 232
    invoke-direct {v0, p0}, LGa/c;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 233
    .line 234
    .line 235
    return-object v0

    .line 236
    :pswitch_9
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast p0, Ljava/lang/Float;

    .line 239
    .line 240
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    const/high16 v0, 0x42c80000    # 100.0f

    .line 245
    .line 246
    div-float/2addr p0, v0

    .line 247
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    return-object p0

    .line 252
    :pswitch_a
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 255
    .line 256
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->a(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Z

    .line 257
    .line 258
    .line 259
    move-result p0

    .line 260
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    return-object p0

    .line 265
    :pswitch_b
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 266
    .line 267
    check-cast p0, LV/Z;

    .line 268
    .line 269
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    invoke-interface {p0}, LV/E;->h()Ljava/util/List;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    invoke-static {p0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    check-cast p0, LV/n;

    .line 282
    .line 283
    if-eqz p0, :cond_1

    .line 284
    .line 285
    invoke-interface {p0}, LV/n;->getIndex()I

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    :cond_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    return-object p0

    .line 294
    :pswitch_c
    sget v0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->f:I

    .line 295
    .line 296
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 297
    .line 298
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;

    .line 299
    .line 300
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 301
    .line 302
    .line 303
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 304
    .line 305
    return-object p0

    .line 306
    :pswitch_d
    iget-object p0, p0, LSb/w1;->b:Ljava/lang/Object;

    .line 307
    .line 308
    check-cast p0, Lz0/t0;

    .line 309
    .line 310
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    check-cast v0, Ljava/lang/Boolean;

    .line 315
    .line 316
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    xor-int/lit8 v0, v0, 0x1

    .line 321
    .line 322
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 330
    .line 331
    return-object p0

    .line 332
    nop

    .line 333
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
