.class public final synthetic LCk/d0;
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
    iput p2, p0, LCk/d0;->a:I

    iput-object p1, p0, LCk/d0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Loi/a;)V
    .locals 0

    .line 2
    const/4 p1, 0x5

    iput p1, p0, LCk/d0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LCk/d0;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LCk/d0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LCk/d0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance p0, Lo9/c;

    .line 11
    .line 12
    check-cast v2, Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache_Impl;

    .line 13
    .line 14
    invoke-direct {p0, v2}, Lo9/c;-><init>(Landroidx/room/w;)V

    .line 15
    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_0
    check-cast v2, Lcom/apple/android/music/profiles2/ArtistInfoFragment;

    .line 19
    .line 20
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 31
    .line 32
    .line 33
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_1
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 37
    .line 38
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 39
    .line 40
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-eqz p0, :cond_1

    .line 45
    .line 46
    new-instance v0, Landroid/content/Intent;

    .line 47
    .line 48
    const-class v1, Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;

    .line 49
    .line 50
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_2
    check-cast v2, Loi/a;

    .line 60
    .line 61
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_3
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 68
    .line 69
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getClassicalHelper()Lk7/d;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-interface {p0}, Lk7/d;->d()Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_2

    .line 84
    .line 85
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-nez p0, :cond_2

    .line 104
    .line 105
    move v0, v1

    .line 106
    :cond_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :pswitch_4
    check-cast v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 112
    .line 113
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->e(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :pswitch_5
    check-cast v2, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;

    .line 119
    .line 120
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-eqz p0, :cond_3

    .line 125
    .line 126
    const-string v3, "debug_ui_mode"

    .line 127
    .line 128
    invoke-virtual {p0, v3, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    if-ne p0, v1, :cond_3

    .line 133
    .line 134
    move p0, v1

    .line 135
    goto :goto_0

    .line 136
    :cond_3
    move p0, v0

    .line 137
    :goto_0
    if-nez p0, :cond_4

    .line 138
    .line 139
    invoke-static {v1}, Lja/c;->j(Z)V

    .line 140
    .line 141
    .line 142
    :cond_4
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    if-eqz v3, :cond_5

    .line 147
    .line 148
    const-string v4, "needs_privacy_acceptance"

    .line 149
    .line 150
    invoke-virtual {v3, v4, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    :cond_5
    if-eqz v0, :cond_8

    .line 155
    .line 156
    if-eqz p0, :cond_6

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_6
    iget-boolean p0, v2, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;->a:Z

    .line 160
    .line 161
    if-eqz p0, :cond_7

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_7
    iput-boolean v1, v2, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;->a:Z

    .line 165
    .line 166
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    new-instance v0, LR9/a;

    .line 171
    .line 172
    const/4 v1, 0x0

    .line 173
    invoke-direct {v0, v2, v1}, LR9/a;-><init>(Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;Lkotlin/coroutines/Continuation;)V

    .line 174
    .line 175
    .line 176
    const/4 v2, 0x3

    .line 177
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 178
    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_8
    :goto_1
    invoke-virtual {v2}, Landroidx/fragment/app/DialogFragment;->dismissAllowingStateLoss()V

    .line 182
    .line 183
    .line 184
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    return-object p0

    .line 187
    :pswitch_6
    check-cast v2, LO/p;

    .line 188
    .line 189
    invoke-virtual {v2}, LO/p;->c()LO/Y;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    iget-object v0, v2, LO/p;->h:Lz0/C0;

    .line 194
    .line 195
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-interface {p0, v0}, LO/Y;->c(Ljava/lang/Object;)F

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    invoke-virtual {v2}, LO/p;->c()LO/Y;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    iget-object v1, v2, LO/p;->i:Lz0/M;

    .line 208
    .line 209
    invoke-virtual {v1}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-interface {v0, v1}, LO/Y;->c(Ljava/lang/Object;)F

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    sub-float/2addr v0, p0

    .line 218
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    if-nez v3, :cond_a

    .line 227
    .line 228
    const v3, 0x358637bd    # 1.0E-6f

    .line 229
    .line 230
    .line 231
    cmpl-float v1, v1, v3

    .line 232
    .line 233
    if-lez v1, :cond_a

    .line 234
    .line 235
    invoke-virtual {v2}, LO/p;->e()F

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    sub-float/2addr v1, p0

    .line 240
    div-float/2addr v1, v0

    .line 241
    cmpg-float p0, v1, v3

    .line 242
    .line 243
    if-gez p0, :cond_9

    .line 244
    .line 245
    const/4 v1, 0x0

    .line 246
    goto :goto_3

    .line 247
    :cond_9
    const p0, 0x3f7fffef    # 0.999999f

    .line 248
    .line 249
    .line 250
    cmpl-float p0, v1, p0

    .line 251
    .line 252
    if-lez p0, :cond_b

    .line 253
    .line 254
    :cond_a
    const/high16 v1, 0x3f800000    # 1.0f

    .line 255
    .line 256
    :cond_b
    :goto_3
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    return-object p0

    .line 261
    :pswitch_7
    check-cast v2, LU/L;

    .line 262
    .line 263
    invoke-virtual {v2}, LU/L;->j()LU/w;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    invoke-interface {p0}, LU/w;->a()LO/D0;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    sget-object v2, LCk/n0$a;->a:[I

    .line 272
    .line 273
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    aget v0, v2, v0

    .line 278
    .line 279
    if-eq v0, v1, :cond_d

    .line 280
    .line 281
    const/4 v1, 0x2

    .line 282
    if-ne v0, v1, :cond_c

    .line 283
    .line 284
    invoke-interface {p0}, LU/w;->c()J

    .line 285
    .line 286
    .line 287
    move-result-wide v0

    .line 288
    const/16 p0, 0x20

    .line 289
    .line 290
    shr-long/2addr v0, p0

    .line 291
    :goto_4
    long-to-int p0, v0

    .line 292
    goto :goto_5

    .line 293
    :cond_c
    new-instance p0, Lai/n;

    .line 294
    .line 295
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 296
    .line 297
    .line 298
    throw p0

    .line 299
    :cond_d
    invoke-interface {p0}, LU/w;->c()J

    .line 300
    .line 301
    .line 302
    move-result-wide v0

    .line 303
    const-wide v2, 0xffffffffL

    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    and-long/2addr v0, v2

    .line 309
    goto :goto_4

    .line 310
    :goto_5
    int-to-float p0, p0

    .line 311
    const v0, 0x3d4ccccd    # 0.05f

    .line 312
    .line 313
    .line 314
    mul-float/2addr p0, v0

    .line 315
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 316
    .line 317
    .line 318
    move-result-object p0

    .line 319
    return-object p0

    .line 320
    nop

    .line 321
    :pswitch_data_0
    .packed-switch 0x0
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
