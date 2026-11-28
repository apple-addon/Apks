.class public final synthetic LU5/V;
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
    iput p2, p0, LU5/V;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/V;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LU5/V;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LU5/V;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LV0/M;

    .line 10
    .line 11
    const-string p0, "$this$graphicsLayer"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v1, Loi/a;

    .line 17
    .line 18
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lt7/b;

    .line 23
    .line 24
    iget p0, p0, Lt7/b;->a:F

    .line 25
    .line 26
    invoke-interface {p1, p0}, LV0/M;->F(F)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    sget p0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 35
    .line 36
    const-string p0, "it"

    .line 37
    .line 38
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    check-cast v1, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-nez p0, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v2}, Lcom/apple/android/music/profiles2/ArtistViewModel;->toggleArtistFavorite()Lcom/apple/android/music/profiles2/c;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    sget-object v3, Lcom/apple/android/music/profiles2/c$b;->a:Lcom/apple/android/music/profiles2/c$b;

    .line 66
    .line 67
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    invoke-static {}, LA/b;->g()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    sget-object v0, LQb/a;->a:LQb/a;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-static {}, LQb/a;->h()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    invoke-virtual {v1, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->showContextualUpsell(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    sget-object v1, Lcom/apple/android/music/profiles2/c$c;->a:Lcom/apple/android/music/profiles2/c$c;

    .line 99
    .line 100
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_4

    .line 105
    .line 106
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/metrics/b;->A(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_4
    sget-object v1, Lcom/apple/android/music/profiles2/c$d;->a:Lcom/apple/android/music/profiles2/c$d;

    .line 111
    .line 112
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_5

    .line 117
    .line 118
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/metrics/b;->S(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_5
    sget-object p0, Lcom/apple/android/music/profiles2/c$a;->a:Lcom/apple/android/music/profiles2/c$a;

    .line 123
    .line 124
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p0

    .line 128
    if-eqz p0, :cond_6

    .line 129
    .line 130
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0

    .line 133
    :cond_6
    new-instance p0, Lai/n;

    .line 134
    .line 135
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 136
    .line 137
    .line 138
    throw p0

    .line 139
    :pswitch_1
    check-cast p1, LOa/d;

    .line 140
    .line 141
    const-string p0, "selectedSort"

    .line 142
    .line 143
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1}, LOa/d;->getPosition()I

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 151
    .line 152
    invoke-virtual {v1, p0}, Lcom/apple/android/music/library/fragments/g0;->y1(I)Z

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    if-eqz p0, :cond_7

    .line 160
    .line 161
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-virtual {p0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 166
    .line 167
    .line 168
    :cond_7
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->x1()V

    .line 169
    .line 170
    .line 171
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object p0

    .line 174
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 175
    .line 176
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 177
    .line 178
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->S()V

    .line 179
    .line 180
    .line 181
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0

    .line 184
    :pswitch_3
    check-cast p1, Lr9/j;

    .line 185
    .line 186
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;->h:Ljava/lang/String;

    .line 187
    .line 188
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    iget-object p0, p1, Lr9/j;->b:Ljava/lang/String;

    .line 192
    .line 193
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;

    .line 194
    .line 195
    if-eqz p0, :cond_8

    .line 196
    .line 197
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 198
    .line 199
    .line 200
    move-result p0

    .line 201
    if-lez p0, :cond_8

    .line 202
    .line 203
    sget-object p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->Companion:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;

    .line 204
    .line 205
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getKEY_UPSELL_API_RESULT$cp()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    const-string v2, "collab_url"

    .line 220
    .line 221
    iget-object v3, p1, Lr9/j;->b:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    iget-object p1, p1, Lr9/j;->e:Ljava/lang/Long;

    .line 227
    .line 228
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 232
    .line 233
    .line 234
    move-result-wide v2

    .line 235
    const-string p1, "collab_new_PID"

    .line 236
    .line 237
    invoke-virtual {v0, p1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 238
    .line 239
    .line 240
    const-string p1, "query_collaboration_data"

    .line 241
    .line 242
    const/4 v2, 0x0

    .line 243
    invoke-virtual {v0, p1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 244
    .line 245
    .line 246
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 247
    .line 248
    invoke-static {v0, v1, p0}, Lk8/V;->d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    :cond_8
    invoke-static {v1}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 252
    .line 253
    .line 254
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 255
    .line 256
    return-object p0

    .line 257
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 258
    .line 259
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 260
    .line 261
    .line 262
    move-result p0

    .line 263
    check-cast v1, Lz0/r0;

    .line 264
    .line 265
    invoke-interface {v1, p0}, Lz0/r0;->f(I)V

    .line 266
    .line 267
    .line 268
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 269
    .line 270
    return-object p0

    .line 271
    :pswitch_5
    check-cast p1, LE1/L;

    .line 272
    .line 273
    iget-object p0, p1, LE1/L;->a:Lz1/c;

    .line 274
    .line 275
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 276
    .line 277
    check-cast v1, Lb0/U0;

    .line 278
    .line 279
    iget-object v2, v1, Lb0/U0;->j:Lz1/c;

    .line 280
    .line 281
    if-eqz v2, :cond_9

    .line 282
    .line 283
    iget-object v0, v2, Lz1/c;->b:Ljava/lang/String;

    .line 284
    .line 285
    :cond_9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result p0

    .line 289
    if-nez p0, :cond_b

    .line 290
    .line 291
    sget-object p0, Lb0/G0;->None:Lb0/G0;

    .line 292
    .line 293
    iget-object v0, v1, Lb0/U0;->k:Lz0/C0;

    .line 294
    .line 295
    invoke-virtual {v0, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 296
    .line 297
    .line 298
    iget-object p0, v1, Lb0/U0;->t:Lz0/C0;

    .line 299
    .line 300
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    check-cast v0, Ljava/lang/Boolean;

    .line 305
    .line 306
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    if-eqz v0, :cond_a

    .line 311
    .line 312
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 313
    .line 314
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    goto :goto_1

    .line 318
    :cond_a
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 319
    .line 320
    iget-object v0, v1, Lb0/U0;->s:Lz0/C0;

    .line 321
    .line 322
    invoke-virtual {v0, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    :cond_b
    :goto_1
    sget-wide v2, Lz1/W;->b:J

    .line 326
    .line 327
    invoke-virtual {v1, v2, v3}, Lb0/U0;->f(J)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v1, v2, v3}, Lb0/U0;->e(J)V

    .line 331
    .line 332
    .line 333
    iget-object p0, v1, Lb0/U0;->u:Loi/l;

    .line 334
    .line 335
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    iget-object p0, v1, Lb0/U0;->b:Lz0/Q0;

    .line 339
    .line 340
    invoke-interface {p0}, Lz0/Q0;->invalidate()V

    .line 341
    .line 342
    .line 343
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 344
    .line 345
    return-object p0

    .line 346
    :pswitch_6
    check-cast p1, Lw1/L;

    .line 347
    .line 348
    const-string p0, "$this$clearAndSetSemantics"

    .line 349
    .line 350
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    sget-object p0, Lw1/H;->a:[Lvi/l;

    .line 354
    .line 355
    sget-object p0, Lw1/D;->B:Lw1/K;

    .line 356
    .line 357
    check-cast v1, Lz1/c;

    .line 358
    .line 359
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 364
    .line 365
    .line 366
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 367
    .line 368
    return-object p0

    .line 369
    :pswitch_7
    check-cast v1, Ljava/lang/String;

    .line 370
    .line 371
    check-cast p1, Lo5/a;

    .line 372
    .line 373
    const-string p0, "_connection"

    .line 374
    .line 375
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    const-string p0, "DELETE FROM worktag WHERE work_spec_id=?"

    .line 379
    .line 380
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 381
    .line 382
    .line 383
    move-result-object p0

    .line 384
    const/4 p1, 0x1

    .line 385
    :try_start_0
    invoke-interface {p0, p1, v1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 386
    .line 387
    .line 388
    invoke-interface {p0}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 389
    .line 390
    .line 391
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 392
    .line 393
    .line 394
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 395
    .line 396
    return-object p0

    .line 397
    :catchall_0
    move-exception p1

    .line 398
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 399
    .line 400
    .line 401
    throw p1

    .line 402
    nop

    .line 403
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
