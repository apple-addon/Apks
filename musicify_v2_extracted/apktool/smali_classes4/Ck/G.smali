.class public final synthetic LCk/G;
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
    iput p2, p0, LCk/G;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/G;->b:Ljava/lang/Object;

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
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LCk/G;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LCk/G;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v3, Lx0/v;

    .line 12
    .line 13
    invoke-virtual {v3}, Lx0/v;->e()Lx0/V;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    iget-object v0, v3, Lx0/v;->h:Lz0/M;

    .line 18
    .line 19
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lkotlin/Pair;

    .line 24
    .line 25
    invoke-direct {v1, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object v1

    .line 29
    :pswitch_0
    check-cast v3, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 30
    .line 31
    invoke-static {v3}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->B1(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;)Landroidx/lifecycle/e0$c;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_1
    check-cast v3, Lp0/r;

    .line 37
    .line 38
    invoke-interface {v3}, Lp0/r;->a()J

    .line 39
    .line 40
    .line 41
    move-result-wide v3

    .line 42
    const-wide v5, 0x7fffffff7fffffffL

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    and-long/2addr v3, v5

    .line 48
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    cmp-long p0, v3, v5

    .line 54
    .line 55
    if-eqz p0, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    move v1, v2

    .line 59
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :pswitch_2
    check-cast v3, Ll0/t;

    .line 65
    .line 66
    iget-object p0, v3, Ll0/t;->U:Lb0/U0;

    .line 67
    .line 68
    iget-object v0, v3, Ll0/t;->a0:LT0/A;

    .line 69
    .line 70
    invoke-virtual {p0}, Lb0/U0;->b()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_1

    .line 75
    .line 76
    invoke-static {v0}, LT0/A;->a(LT0/A;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    iget-object p0, p0, Lb0/U0;->c:Lp1/a1;

    .line 81
    .line 82
    if-eqz p0, :cond_2

    .line 83
    .line 84
    invoke-interface {p0}, Lp1/a1;->a()V

    .line 85
    .line 86
    .line 87
    :cond_2
    :goto_1
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 88
    .line 89
    return-object p0

    .line 90
    :pswitch_3
    check-cast v3, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 91
    .line 92
    invoke-static {v3}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->k(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Ljava/net/URL;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :pswitch_4
    check-cast v3, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 98
    .line 99
    invoke-static {v3}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->a(Lcom/apple/mediaservices/amsfacade/internal/AccountManager;)Lcom/apple/mediaservices/amskit/accounts/AccountProvider;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :pswitch_5
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 105
    .line 106
    check-cast v3, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 107
    .line 108
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    sget-object v0, LSa/w;->IDMS_ENV:LSa/w;

    .line 113
    .line 114
    sget-object v1, Lja/B;->a:Lja/B;

    .line 115
    .line 116
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    sget-object v2, Lja/B;->u:LO2/e$a;

    .line 121
    .line 122
    sget-object v3, Lja/B;->v:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v1, v2, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->showSelectionDialog(LSa/w;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    return-object p0

    .line 136
    :pswitch_6
    sget p0, Lcom/apple/android/music/room/MultiRoomFragment;->f:I

    .line 137
    .line 138
    check-cast v3, Lcom/apple/android/music/room/MultiRoomFragment;

    .line 139
    .line 140
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {p0, v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3}, Lcom/apple/android/music/room/MultiRoomFragment;->r1()Lcom/apple/android/music/room/MultiRoomVM;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-virtual {p0}, Lcom/apple/android/music/room/MultiRoomVM;->getGroupingsLiveData()Landroidx/lifecycle/H;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 160
    .line 161
    if-eqz p0, :cond_3

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    if-eqz p0, :cond_3

    .line 168
    .line 169
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_3
    const/4 p0, 0x0

    .line 177
    :goto_2
    invoke-virtual {v3, p0}, Lcom/apple/android/music/room/MultiRoomFragment;->s1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 178
    .line 179
    .line 180
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0

    .line 183
    :pswitch_7
    new-instance p0, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    const-string v0, "readFollowState(): unknown followState \'"

    .line 186
    .line 187
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    check-cast v3, Ljava/lang/String;

    .line 191
    .line 192
    const-string v0, "\'"

    .line 193
    .line 194
    invoke-static {p0, v3, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    return-object p0

    .line 199
    :pswitch_8
    check-cast v3, LWb/A;

    .line 200
    .line 201
    iget-object p0, v3, LWb/A;->e:Lz0/z0;

    .line 202
    .line 203
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 204
    .line 205
    .line 206
    move-result p0

    .line 207
    iget-object v1, v3, LWb/A;->b:Lz0/A0;

    .line 208
    .line 209
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-virtual {v3}, LWb/A;->e()F

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    cmpg-float v0, v4, v0

    .line 218
    .line 219
    if-nez v0, :cond_4

    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_4
    invoke-virtual {v3}, LWb/A;->e()F

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    div-float/2addr p0, v0

    .line 227
    float-to-int p0, p0

    .line 228
    invoke-static {p0, v2, v1}, Lui/j;->h(III)I

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    :goto_3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    return-object p0

    .line 237
    :pswitch_9
    check-cast v3, Lz0/t0;

    .line 238
    .line 239
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    check-cast p0, Ljava/lang/String;

    .line 244
    .line 245
    return-object p0

    .line 246
    :pswitch_a
    check-cast v3, LCk/K;

    .line 247
    .line 248
    invoke-virtual {v3}, LCk/K;->d()LCk/l;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    if-eqz p0, :cond_7

    .line 253
    .line 254
    invoke-interface {p0}, LCk/l;->d()J

    .line 255
    .line 256
    .line 257
    move-result-wide v4

    .line 258
    const/16 v0, 0x20

    .line 259
    .line 260
    shr-long v6, v4, v0

    .line 261
    .line 262
    long-to-int v2, v6

    .line 263
    int-to-float v2, v2

    .line 264
    const-wide v6, 0xffffffffL

    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    and-long/2addr v4, v6

    .line 270
    long-to-int v4, v4

    .line 271
    int-to-float v4, v4

    .line 272
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    int-to-long v8, v2

    .line 277
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    int-to-long v4, v2

    .line 282
    shl-long/2addr v8, v0

    .line 283
    and-long/2addr v4, v6

    .line 284
    or-long/2addr v4, v8

    .line 285
    invoke-virtual {v3}, LCk/K;->f()LO/D0;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    invoke-static {v4, v5, v2}, LCk/A0;->b(JLO/D0;)F

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    invoke-interface {p0}, LCk/l;->a()J

    .line 294
    .line 295
    .line 296
    move-result-wide v4

    .line 297
    invoke-virtual {v3}, LCk/K;->f()LO/D0;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    const-string v3, "orientation"

    .line 302
    .line 303
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    sget-object v3, LCk/A0$a;->a:[I

    .line 307
    .line 308
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 309
    .line 310
    .line 311
    move-result p0

    .line 312
    aget p0, v3, p0

    .line 313
    .line 314
    if-eq p0, v1, :cond_6

    .line 315
    .line 316
    const/4 v1, 0x2

    .line 317
    if-ne p0, v1, :cond_5

    .line 318
    .line 319
    shr-long v0, v4, v0

    .line 320
    .line 321
    :goto_4
    long-to-int p0, v0

    .line 322
    goto :goto_5

    .line 323
    :cond_5
    new-instance p0, Lai/n;

    .line 324
    .line 325
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 326
    .line 327
    .line 328
    throw p0

    .line 329
    :cond_6
    and-long v0, v4, v6

    .line 330
    .line 331
    goto :goto_4

    .line 332
    :goto_5
    int-to-float p0, p0

    .line 333
    add-float/2addr v2, p0

    .line 334
    const/high16 p0, 0x3f800000    # 1.0f

    .line 335
    .line 336
    sub-float v0, v2, p0

    .line 337
    .line 338
    :cond_7
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 339
    .line 340
    .line 341
    move-result-object p0

    .line 342
    return-object p0

    .line 343
    :pswitch_data_0
    .packed-switch 0x0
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
