.class public final synthetic LS/o1;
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
    iput p2, p0, LS/o1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/o1;->b:Ljava/lang/Object;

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
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LS/o1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LS/o1;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lw1/L;

    .line 11
    .line 12
    check-cast v2, Loi/a;

    .line 13
    .line 14
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    move-object v2, p0

    .line 19
    check-cast v2, Ljava/lang/Number;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    :goto_0
    check-cast p0, Ljava/lang/Float;

    .line 34
    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move p0, v0

    .line 43
    :goto_1
    new-instance v2, Lui/a;

    .line 44
    .line 45
    const/high16 v3, 0x3f800000    # 1.0f

    .line 46
    .line 47
    invoke-direct {v2, v0, v3}, Lui/a;-><init>(FF)V

    .line 48
    .line 49
    .line 50
    new-instance v0, Lw1/k;

    .line 51
    .line 52
    invoke-direct {v0, p0, v2, v1}, Lw1/k;-><init>(FLui/a;I)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1, v0}, Lw1/H;->m(Lw1/L;Lw1/k;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_0
    check-cast p1, LX0/e;

    .line 62
    .line 63
    const-string p0, "$this$record"

    .line 64
    .line 65
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    check-cast v2, Lo1/H;

    .line 69
    .line 70
    invoke-static {v2}, Lg1/c;->h(Lo1/H;)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :pswitch_1
    check-cast p1, LP0/p;

    .line 77
    .line 78
    check-cast v2, Ll0/t;

    .line 79
    .line 80
    iget-object p0, v2, Ll0/t;->U:Lb0/U0;

    .line 81
    .line 82
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 83
    .line 84
    iget-object p0, p0, Lb0/U0;->t:Lz0/C0;

    .line 85
    .line 86
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object p0, v2, Ll0/t;->U:Lb0/U0;

    .line 90
    .line 91
    iget-object p0, p0, Lb0/U0;->s:Lz0/C0;

    .line 92
    .line 93
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, v2, Ll0/t;->U:Lb0/U0;

    .line 97
    .line 98
    invoke-interface {p1}, LP0/p;->a()Ljava/lang/CharSequence;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const-string v1, "null cannot be cast to non-null type kotlin.String"

    .line 103
    .line 104
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    check-cast p1, Ljava/lang/String;

    .line 108
    .line 109
    iget-boolean v1, v2, Ll0/t;->V:Z

    .line 110
    .line 111
    invoke-static {p0, p1, v1}, Ll0/t;->u2(Lb0/U0;Ljava/lang/String;Z)V

    .line 112
    .line 113
    .line 114
    return-object v0

    .line 115
    :pswitch_2
    check-cast p1, Lce/b;

    .line 116
    .line 117
    check-cast v2, Lcom/apple/android/music/player/m0;

    .line 118
    .line 119
    iput-object p1, v2, Lcom/apple/android/music/player/m0;->e:Lce/b;

    .line 120
    .line 121
    new-instance p0, Lcom/apple/android/music/player/m0$a;

    .line 122
    .line 123
    invoke-direct {p0, v2}, Lcom/apple/android/music/player/m0$a;-><init>(Lcom/apple/android/music/player/m0;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Lce/b;->c()Lce/j;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    const-class v1, Lce/e;

    .line 131
    .line 132
    invoke-virtual {v0, p0, v1}, Lce/j;->a(Lce/k;Ljava/lang/Class;)V

    .line 133
    .line 134
    .line 135
    iput-object p0, v2, Lcom/apple/android/music/player/m0;->g:Lcom/apple/android/music/player/m0$a;

    .line 136
    .line 137
    new-instance p0, Lcom/apple/android/music/player/m0$b;

    .line 138
    .line 139
    invoke-direct {p0, v2}, Lcom/apple/android/music/player/m0$b;-><init>(Lcom/apple/android/music/player/m0;)V

    .line 140
    .line 141
    .line 142
    const-string v0, "Must be called from the main thread."

    .line 143
    .line 144
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p1, Lce/b;->h:Lcom/google/android/gms/internal/cast/Z;

    .line 148
    .line 149
    iget-object v0, p1, Lcom/google/android/gms/internal/cast/Z;->i:Lcom/google/android/gms/internal/cast/d0;

    .line 150
    .line 151
    if-eqz v0, :cond_2

    .line 152
    .line 153
    invoke-virtual {v0, p0}, Lcom/google/android/gms/internal/cast/d0;->a(Lce/m;)V

    .line 154
    .line 155
    .line 156
    new-instance v1, Lcom/google/android/gms/internal/cast/X;

    .line 157
    .line 158
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/cast/X;-><init>(Lcom/google/android/gms/internal/cast/d0;)V

    .line 159
    .line 160
    .line 161
    iget-object p1, p1, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    invoke-static {}, LN4/m;->b()V

    .line 167
    .line 168
    .line 169
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    iput-object v1, p1, LN4/a;->f:Lcom/google/android/gms/internal/cast/X;

    .line 174
    .line 175
    :cond_2
    iput-object p0, v2, Lcom/apple/android/music/player/m0;->f:Lcom/apple/android/music/player/m0$b;

    .line 176
    .line 177
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0

    .line 180
    :pswitch_3
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 181
    .line 182
    check-cast p1, Ljava/lang/Throwable;

    .line 183
    .line 184
    invoke-static {v2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->c(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    return-object p0

    .line 189
    :pswitch_4
    check-cast p1, Lr9/f;

    .line 190
    .line 191
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/JoinCollabUpsellFragment;->h:Ljava/lang/String;

    .line 192
    .line 193
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    iget-object p0, p1, Lr9/f;->a:Lcom/apple/android/music/mediaapi/models/Error;

    .line 197
    .line 198
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/JoinCollabUpsellFragment;

    .line 199
    .line 200
    if-eqz p0, :cond_3

    .line 201
    .line 202
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    sget-object p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->Companion:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;

    .line 206
    .line 207
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getKEY_UPSELL_API_RESULT$cp()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    invoke-static {p1, v2, p0}, Lk8/V;->d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_3
    sget-object p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->Companion:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;

    .line 226
    .line 227
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    .line 229
    .line 230
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getKEY_UPSELL_API_RESULT$cp()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    iget-object p1, p1, Lr9/f;->c:Ljava/lang/Long;

    .line 242
    .line 243
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 247
    .line 248
    .line 249
    move-result-wide v3

    .line 250
    const-string p1, "collab_new_PID"

    .line 251
    .line 252
    invoke-virtual {v0, p1, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 253
    .line 254
    .line 255
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 256
    .line 257
    invoke-static {v0, v2, p0}, Lk8/V;->d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    :goto_2
    invoke-static {v2}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 261
    .line 262
    .line 263
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 264
    .line 265
    return-object p0

    .line 266
    :pswitch_5
    check-cast p1, Ljava/lang/String;

    .line 267
    .line 268
    const-string p0, "it"

    .line 269
    .line 270
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    const/16 p0, 0x40

    .line 274
    .line 275
    invoke-static {p0, p1}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    check-cast v2, Lz0/t0;

    .line 280
    .line 281
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 285
    .line 286
    return-object p0

    .line 287
    :pswitch_6
    check-cast p1, LO4/s;

    .line 288
    .line 289
    const-string p0, "entry"

    .line 290
    .line 291
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    new-instance p0, Landroidx/navigation/fragment/d;

    .line 295
    .line 296
    check-cast v2, Landroidx/navigation/fragment/FragmentNavigator;

    .line 297
    .line 298
    invoke-direct {p0, v2, p1}, Landroidx/navigation/fragment/d;-><init>(Landroidx/navigation/fragment/FragmentNavigator;LO4/s;)V

    .line 299
    .line 300
    .line 301
    return-object p0

    .line 302
    :pswitch_7
    check-cast p1, Lw1/L;

    .line 303
    .line 304
    const-string p0, "$this$semantics"

    .line 305
    .line 306
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    invoke-static {p1, v1}, Lw1/H;->n(Lw1/L;I)V

    .line 310
    .line 311
    .line 312
    check-cast v2, Ljava/lang/String;

    .line 313
    .line 314
    invoke-static {v2, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 315
    .line 316
    .line 317
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 318
    .line 319
    return-object p0

    .line 320
    :pswitch_8
    check-cast p1, Lm1/y0$a;

    .line 321
    .line 322
    const-string p0, "$this$layout"

    .line 323
    .line 324
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    check-cast v2, Ljava/util/ArrayList;

    .line 328
    .line 329
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-eqz v2, :cond_4

    .line 338
    .line 339
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    check-cast v2, Lm1/y0;

    .line 344
    .line 345
    invoke-virtual {p1, v2, v1, v1, v0}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 346
    .line 347
    .line 348
    goto :goto_3

    .line 349
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 350
    .line 351
    return-object p0

    .line 352
    :pswitch_9
    check-cast p1, Lm1/y0$a;

    .line 353
    .line 354
    check-cast v2, Lm1/y0;

    .line 355
    .line 356
    invoke-static {p1, v2, v1, v1}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 357
    .line 358
    .line 359
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 360
    .line 361
    return-object p0

    .line 362
    nop

    .line 363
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
