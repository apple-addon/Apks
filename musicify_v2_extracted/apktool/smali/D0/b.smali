.class public final synthetic LD0/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LD0/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LD0/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, LD0/b;->a:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lz0/U0;

    .line 11
    .line 12
    check-cast p1, Ljava/lang/Throwable;

    .line 13
    .line 14
    const-string v0, "Recomposer effect job completed"

    .line 15
    .line 16
    invoke-static {v0, p1}, LL0/a;->c(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v2, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 21
    .line 22
    monitor-enter v2

    .line 23
    :try_start_0
    iget-object v3, p0, Lz0/U0;->e:LNj/r0;

    .line 24
    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    iget-object v4, p0, Lz0/U0;->v:LQj/y0;

    .line 28
    .line 29
    sget-object v5, Lz0/U0$d;->ShuttingDown:Lz0/U0$d;

    .line 30
    .line 31
    invoke-virtual {v4, v5}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v3, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lz0/U0;->s:LNj/l;

    .line 38
    .line 39
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/r;

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    invoke-direct {v0, p0, v1, p1}, Lcom/apple/android/music/social/fragments/onboarding/r;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v3, v0}, LNj/r0;->G(Loi/l;)LNj/a0;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    iput-object v0, p0, Lz0/U0;->f:Ljava/lang/Throwable;

    .line 52
    .line 53
    iget-object p0, p0, Lz0/U0;->v:LQj/y0;

    .line 54
    .line 55
    sget-object p1, Lz0/U0$d;->ShutDown:Lz0/U0$d;

    .line 56
    .line 57
    invoke-virtual {p0, p1}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    :goto_0
    monitor-exit v2

    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :goto_1
    monitor-exit v2

    .line 67
    throw p0

    .line 68
    :pswitch_0
    check-cast p1, Lm1/A;

    .line 69
    .line 70
    const-string v0, "coordinates"

    .line 71
    .line 72
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-wide/16 v0, 0x0

    .line 76
    .line 77
    invoke-interface {p1, v0, v1}, Lm1/A;->I(J)J

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    const-wide v2, 0xffffffffL

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    and-long/2addr v0, v2

    .line 87
    long-to-int p1, v0

    .line 88
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast p0, Lz0/q0;

    .line 95
    .line 96
    invoke-interface {p0, p1}, Lz0/q0;->o(F)V

    .line 97
    .line 98
    .line 99
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0

    .line 102
    :pswitch_1
    check-cast p1, LR0/d;

    .line 103
    .line 104
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p0, Ll0/b1;

    .line 107
    .line 108
    invoke-virtual {p0}, Ll0/b1;->v2()V

    .line 109
    .line 110
    .line 111
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    new-instance v0, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast p0, Ldk/f;

    .line 128
    .line 129
    iget-object v1, p0, Ldk/f;->f:[Ljava/lang/String;

    .line 130
    .line 131
    aget-object v1, v1, p1

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v1, ": "

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    iget-object p0, p0, Ldk/f;->g:[Ldk/e;

    .line 142
    .line 143
    aget-object p0, p0, p1

    .line 144
    .line 145
    invoke-interface {p0}, Ldk/e;->h()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    return-object p0

    .line 157
    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    .line 158
    .line 159
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    sget v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 164
    .line 165
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 168
    .line 169
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->setDiscoverableByContact(Z)V

    .line 174
    .line 175
    .line 176
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0

    .line 179
    :pswitch_4
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast p0, LY7/d;

    .line 182
    .line 183
    check-cast p1, Landroid/view/View;

    .line 184
    .line 185
    invoke-static {p0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->a(LY7/d;Landroid/view/View;)Lkotlin/Unit;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    return-object p0

    .line 190
    :pswitch_5
    check-cast p1, Ljava/lang/String;

    .line 191
    .line 192
    const-string v2, "cip_code_engagementCheckInProgress"

    .line 193
    .line 194
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 201
    .line 202
    if-eqz v2, :cond_1

    .line 203
    .line 204
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 205
    .line 206
    if-eqz p0, :cond_4

    .line 207
    .line 208
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_1
    if-nez p1, :cond_2

    .line 213
    .line 214
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 215
    .line 216
    if-eqz p0, :cond_4

    .line 217
    .line 218
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 219
    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->k:Landroidx/lifecycle/d0;

    .line 223
    .line 224
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Lcom/apple/android/music/commerce/WebViewModel;

    .line 229
    .line 230
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getPageType()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    const-string v2, "subscribe"

    .line 235
    .line 236
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    if-nez v0, :cond_3

    .line 241
    .line 242
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    check-cast p1, Lcom/apple/android/music/commerce/WebViewModel;

    .line 247
    .line 248
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getPageType()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    const-string v0, "contextualUpsell"

    .line 253
    .line 254
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    if-eqz p1, :cond_4

    .line 259
    .line 260
    :cond_3
    const/4 p1, 0x1

    .line 261
    invoke-virtual {p0, v1, v1, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->n1(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 262
    .line 263
    .line 264
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 265
    .line 266
    return-object p0

    .line 267
    :pswitch_6
    check-cast p1, Ljava/lang/Throwable;

    .line 268
    .line 269
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast p0, LAh/b;

    .line 272
    .line 273
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 274
    .line 275
    .line 276
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 277
    .line 278
    return-object p0

    .line 279
    :pswitch_7
    check-cast p1, Ljava/lang/Integer;

    .line 280
    .line 281
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 282
    .line 283
    .line 284
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 285
    .line 286
    return-object p0

    .line 287
    :pswitch_8
    check-cast p1, LU0/c;

    .line 288
    .line 289
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 290
    .line 291
    check-cast p0, LK/Z;

    .line 292
    .line 293
    iget-object p1, p0, LK/Z;->o0:Loi/a;

    .line 294
    .line 295
    if-eqz p1, :cond_5

    .line 296
    .line 297
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    :cond_5
    iget-boolean p1, p0, LK/Z;->p0:Z

    .line 301
    .line 302
    if-eqz p1, :cond_6

    .line 303
    .line 304
    sget-object p1, Lp1/o0;->l:Lz0/E1;

    .line 305
    .line 306
    invoke-static {p0, p1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    check-cast p0, Ld1/a;

    .line 311
    .line 312
    invoke-interface {p0, v0}, Ld1/a;->a(I)V

    .line 313
    .line 314
    .line 315
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 316
    .line 317
    return-object p0

    .line 318
    :pswitch_9
    iget-object p0, p0, LD0/b;->b:Ljava/lang/Object;

    .line 319
    .line 320
    check-cast p0, Ljava/util/Collection;

    .line 321
    .line 322
    invoke-interface {p0, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result p0

    .line 326
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 327
    .line 328
    .line 329
    move-result-object p0

    .line 330
    return-object p0

    .line 331
    :pswitch_data_0
    .packed-switch 0x0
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
