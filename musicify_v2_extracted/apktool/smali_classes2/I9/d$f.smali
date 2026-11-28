.class public final LI9/d$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI9/d;->x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/medialibrary/results/c;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$save$2"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x2a8,
        0x2aa,
        0x2ac,
        0x2ae,
        0x2c1,
        0x2ce
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/medialibrary/results/c;

.field public b:Ljava/util/ArrayList;

.field public c:I

.field public final synthetic d:LI9/d;


# direct methods
.method public constructor <init>(LI9/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/d$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/d$f;->d:LI9/d;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, LI9/d$f;

    .line 2
    .line 3
    iget-object p0, p0, LI9/d$f;->d:LI9/d;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LI9/d$f;-><init>(LI9/d;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LI9/d$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LI9/d$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI9/d$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const-string v0, "exception while saving playlist "

    .line 2
    .line 3
    const-string v1, "save() Save current thread "

    .line 4
    .line 5
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 6
    .line 7
    iget v3, p0, LI9/d$f;->c:I

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    iget-object v6, p0, LI9/d$f;->d:LI9/d;

    .line 12
    .line 13
    packed-switch v3, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :pswitch_0
    iget-object v2, p0, LI9/d$f;->b:Ljava/util/ArrayList;

    .line 25
    .line 26
    iget-object p0, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 27
    .line 28
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    goto/16 :goto_b

    .line 32
    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto/16 :goto_c

    .line 35
    .line 36
    :pswitch_1
    iget-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 37
    .line 38
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 39
    .line 40
    .line 41
    goto/16 :goto_5

    .line 42
    .line 43
    :catch_1
    move-exception p1

    .line 44
    :goto_0
    move-object p0, v3

    .line 45
    goto/16 :goto_c

    .line 46
    .line 47
    :pswitch_2
    iget-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 48
    .line 49
    :try_start_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 50
    .line 51
    .line 52
    goto/16 :goto_4

    .line 53
    .line 54
    :catch_2
    move-exception p0

    .line 55
    goto/16 :goto_12

    .line 56
    .line 57
    :pswitch_3
    iget-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 58
    .line 59
    :try_start_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 60
    .line 61
    .line 62
    goto/16 :goto_3

    .line 63
    .line 64
    :pswitch_4
    iget-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 65
    .line 66
    :try_start_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :pswitch_5
    iget-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 71
    .line 72
    :try_start_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :pswitch_6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    new-instance v3, Lcom/apple/android/medialibrary/results/c;

    .line 80
    .line 81
    new-instance p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 82
    .line 83
    sget-object v7, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 84
    .line 85
    invoke-direct {p1, v7}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 86
    .line 87
    .line 88
    invoke-direct {v3, p1}, Lcom/apple/android/medialibrary/results/c;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, v6, LI9/d;->g:Ljava/lang/String;

    .line 92
    .line 93
    iget-object p1, v6, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 94
    .line 95
    invoke-virtual {v6}, LI9/d;->d()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    iget-object p1, v6, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    sget-object v7, LJ9/a$c;->IDLE:LJ9/a$c;

    .line 108
    .line 109
    if-ne p1, v7, :cond_f

    .line 110
    .line 111
    iget-object p1, v6, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 112
    .line 113
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_f

    .line 118
    .line 119
    iget-object p1, v6, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 120
    .line 121
    sget-object v7, LJ9/a$c;->SAVING:LJ9/a$c;

    .line 122
    .line 123
    invoke-virtual {p1, v7}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :try_start_6
    iget-object p1, v6, LI9/d;->r:LNj/J0;

    .line 127
    .line 128
    if-eqz p1, :cond_0

    .line 129
    .line 130
    iput-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 131
    .line 132
    iput v4, p0, LI9/d$f;->c:I

    .line 133
    .line 134
    invoke-virtual {p1, p0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-ne p1, v2, :cond_0

    .line 139
    .line 140
    goto/16 :goto_a

    .line 141
    .line 142
    :cond_0
    :goto_1
    iget-object p1, v6, LI9/d;->g:Ljava/lang/String;

    .line 143
    .line 144
    iget-object p1, v6, LI9/d;->t:LNj/a;

    .line 145
    .line 146
    if-eqz p1, :cond_1

    .line 147
    .line 148
    iput-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 149
    .line 150
    const/4 v7, 0x2

    .line 151
    iput v7, p0, LI9/d$f;->c:I

    .line 152
    .line 153
    invoke-virtual {p1, p0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    if-ne p1, v2, :cond_1

    .line 158
    .line 159
    goto/16 :goto_a

    .line 160
    .line 161
    :cond_1
    :goto_2
    iget-object p1, v6, LI9/d;->g:Ljava/lang/String;

    .line 162
    .line 163
    iget-object p1, v6, LI9/d;->u:LNj/r0;

    .line 164
    .line 165
    if-eqz p1, :cond_2

    .line 166
    .line 167
    iput-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 168
    .line 169
    const/4 v7, 0x3

    .line 170
    iput v7, p0, LI9/d$f;->c:I

    .line 171
    .line 172
    invoke-interface {p1, p0}, LNj/r0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    if-ne p1, v2, :cond_2

    .line 177
    .line 178
    goto/16 :goto_a

    .line 179
    .line 180
    :cond_2
    :goto_3
    iget-object p1, v6, LI9/d;->g:Ljava/lang/String;

    .line 181
    .line 182
    iget-object p1, v6, LI9/d;->s:LNj/J0;

    .line 183
    .line 184
    if-eqz p1, :cond_3

    .line 185
    .line 186
    iput-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 187
    .line 188
    const/4 v7, 0x4

    .line 189
    iput v7, p0, LI9/d$f;->c:I

    .line 190
    .line 191
    invoke-virtual {p1, p0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    if-ne p1, v2, :cond_3

    .line 196
    .line 197
    goto/16 :goto_a

    .line 198
    .line 199
    :cond_3
    :goto_4
    iget-object p1, v6, LI9/d;->g:Ljava/lang/String;

    .line 200
    .line 201
    iget-object p1, v6, LI9/d;->a:LNj/G;

    .line 202
    .line 203
    invoke-static {p1}, LNj/H;->g(LNj/G;)Z

    .line 204
    .line 205
    .line 206
    iget-object p1, v6, LI9/d;->k:LXj/b;

    .line 207
    .line 208
    invoke-static {p1}, LNj/u0;->m(Lei/e;)Z

    .line 209
    .line 210
    .line 211
    iget-object p1, v6, LI9/d;->l:LNj/j0;

    .line 212
    .line 213
    invoke-static {p1}, LNj/u0;->m(Lei/e;)Z

    .line 214
    .line 215
    .line 216
    iget-object p1, v6, LI9/d;->j:LNj/j0;

    .line 217
    .line 218
    invoke-static {p1}, LNj/u0;->m(Lei/e;)Z
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 219
    .line 220
    .line 221
    :try_start_7
    invoke-virtual {v6}, LI9/d;->d()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    if-eqz p1, :cond_4

    .line 226
    .line 227
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    if-lez v7, :cond_4

    .line 232
    .line 233
    sget-object v7, LJ6/f$a;->PLAYLIST_INTELLIGENCE_SESSION_ID:LJ6/f$a;

    .line 234
    .line 235
    invoke-virtual {v6, v7, p1}, LI9/d;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 236
    .line 237
    .line 238
    :cond_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    iget-boolean p1, v6, LI9/d;->d:Z

    .line 246
    .line 247
    if-eqz p1, :cond_6

    .line 248
    .line 249
    iput-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 250
    .line 251
    const/4 p1, 0x5

    .line 252
    iput p1, p0, LI9/d$f;->c:I

    .line 253
    .line 254
    invoke-static {v6, p0}, LI9/d;->N(LI9/d;Lgi/c;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    if-ne p1, v2, :cond_5

    .line 259
    .line 260
    goto/16 :goto_a

    .line 261
    .line 262
    :cond_5
    :goto_5
    check-cast p1, Ljava/lang/String;

    .line 263
    .line 264
    goto :goto_6

    .line 265
    :cond_6
    move-object p1, v5

    .line 266
    :goto_6
    iget-boolean v7, v6, LI9/d;->d:Z

    .line 267
    .line 268
    if-eqz v7, :cond_7

    .line 269
    .line 270
    if-nez p1, :cond_7

    .line 271
    .line 272
    const-string p0, "save() collaborative playlist NOT saved: the signed-in user has no social profile id"

    .line 273
    .line 274
    invoke-static {p0}, LI9/d;->U(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    iget-object p1, v6, LI9/d;->f:LEe/f;

    .line 278
    .line 279
    sget-object v1, LK6/a;->SESSION:LK6/a;

    .line 280
    .line 281
    const/16 v2, 0xc

    .line 282
    .line 283
    invoke-static {p1, p0, v1, v2}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 284
    .line 285
    .line 286
    new-instance p0, Lcom/apple/android/medialibrary/results/c;

    .line 287
    .line 288
    new-instance p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 289
    .line 290
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 291
    .line 292
    invoke-direct {p1, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 293
    .line 294
    .line 295
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/c;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 296
    .line 297
    .line 298
    :goto_7
    move-object v3, p0

    .line 299
    goto/16 :goto_d

    .line 300
    .line 301
    :cond_7
    new-instance v7, Ljava/util/ArrayList;

    .line 302
    .line 303
    iget-object v8, v6, LI9/d;->h:LI9/y;

    .line 304
    .line 305
    invoke-virtual {v8}, LI9/y;->c()Ljava/util/ArrayList;

    .line 306
    .line 307
    .line 308
    move-result-object v8

    .line 309
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 310
    .line 311
    .line 312
    if-eqz p1, :cond_8

    .line 313
    .line 314
    invoke-static {v6, v7}, LI9/d;->O(LI9/d;Ljava/util/ArrayList;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 315
    .line 316
    .line 317
    :try_start_8
    invoke-virtual {v6}, LI9/d;->T()Z

    .line 318
    .line 319
    .line 320
    move-result v8

    .line 321
    if-eqz v8, :cond_8

    .line 322
    .line 323
    iget-object v8, v6, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 324
    .line 325
    invoke-virtual {v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 326
    .line 327
    .line 328
    move-result-object v8

    .line 329
    invoke-virtual {v8, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->setSocialProfileID(Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3

    .line 330
    .line 331
    .line 332
    goto :goto_9

    .line 333
    :goto_8
    move-object p1, p0

    .line 334
    goto/16 :goto_0

    .line 335
    .line 336
    :catch_3
    move-exception p0

    .line 337
    goto :goto_8

    .line 338
    :cond_8
    :goto_9
    :try_start_9
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 339
    .line 340
    .line 341
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    if-eqz p1, :cond_a

    .line 346
    .line 347
    iget-object v8, v6, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    .line 348
    .line 349
    :try_start_a
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 350
    .line 351
    invoke-virtual {p1, v8, v7}, Lcom/apple/android/medialibrary/library/a;->r0(Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;Ljava/util/ArrayList;)LMh/g;

    .line 352
    .line 353
    .line 354
    move-result-object p1
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_5

    .line 355
    :try_start_b
    iput-object v3, p0, LI9/d$f;->a:Lcom/apple/android/medialibrary/results/c;

    .line 356
    .line 357
    iput-object v7, p0, LI9/d$f;->b:Ljava/util/ArrayList;

    .line 358
    .line 359
    const/4 v8, 0x6

    .line 360
    iput v8, p0, LI9/d$f;->c:I

    .line 361
    .line 362
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object p1
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_1

    .line 366
    if-ne p1, v2, :cond_9

    .line 367
    .line 368
    :goto_a
    return-object v2

    .line 369
    :cond_9
    move-object p0, v3

    .line 370
    move-object v2, v7

    .line 371
    :goto_b
    :try_start_c
    check-cast p1, Lcom/apple/android/medialibrary/results/c;
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0

    .line 372
    .line 373
    :try_start_d
    iget-object p0, v6, LI9/d;->g:Ljava/lang/String;

    .line 374
    .line 375
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v3

    .line 383
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 384
    .line 385
    .line 386
    move-result v2

    .line 387
    new-instance v7, Ljava/lang/StringBuilder;

    .line 388
    .line 389
    invoke-direct {v7, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    const-string v1, " number of persistent ids to save "

    .line 396
    .line 397
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    invoke-static {p0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 408
    .line 409
    .line 410
    move-result p0

    .line 411
    invoke-static {p0}, LNj/K;->c(I)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_4

    .line 412
    .line 413
    .line 414
    move-object v3, p1

    .line 415
    goto :goto_d

    .line 416
    :catch_4
    move-exception p0

    .line 417
    move-object v9, p1

    .line 418
    move-object p1, p0

    .line 419
    move-object p0, v9

    .line 420
    goto :goto_c

    .line 421
    :catch_5
    move-exception p0

    .line 422
    goto :goto_8

    .line 423
    :cond_a
    :try_start_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 424
    .line 425
    iget-object p1, v6, LI9/d;->g:Ljava/lang/String;

    .line 426
    .line 427
    new-instance v1, Ljava/lang/StringBuilder;

    .line 428
    .line 429
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    const-string p1, " : save: MediaLibrary is null"

    .line 436
    .line 437
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 438
    .line 439
    .line 440
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object p1

    .line 444
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object p1

    .line 448
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    throw p0
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1

    .line 452
    :goto_c
    :try_start_f
    iget-object v1, v6, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 453
    .line 454
    sget-object v2, LJ9/a$c;->IDLE:LJ9/a$c;

    .line 455
    .line 456
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    new-instance v1, Ljava/lang/StringBuilder;

    .line 463
    .line 464
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 468
    .line 469
    .line 470
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object p1

    .line 474
    invoke-static {p1}, LI9/d;->U(Ljava/lang/String;)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_6

    .line 475
    .line 476
    .line 477
    goto/16 :goto_7

    .line 478
    .line 479
    :goto_d
    :try_start_10
    iget-object p0, v6, LI9/d;->g:Ljava/lang/String;

    .line 480
    .line 481
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 482
    .line 483
    .line 484
    move-result-object p0

    .line 485
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    iget-object p0, v6, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 489
    .line 490
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object p0

    .line 494
    sget-object p1, LJ9/a$c;->SAVING:LJ9/a$c;

    .line 495
    .line 496
    if-ne p0, p1, :cond_e

    .line 497
    .line 498
    iget-object p0, v3, Lcom/apple/android/medialibrary/results/c;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 499
    .line 500
    if-eqz p0, :cond_b

    .line 501
    .line 502
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 503
    .line 504
    .line 505
    move-result-object p0

    .line 506
    goto :goto_e

    .line 507
    :cond_b
    move-object p0, v5

    .line 508
    :goto_e
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 509
    .line 510
    if-ne p0, p1, :cond_c

    .line 511
    .line 512
    goto :goto_f

    .line 513
    :cond_c
    const/4 v4, 0x0

    .line 514
    :goto_f
    iget-object p0, v6, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 515
    .line 516
    if-eqz v4, :cond_d

    .line 517
    .line 518
    sget-object p1, LJ9/a$c;->SAVED:LJ9/a$c;

    .line 519
    .line 520
    goto :goto_10

    .line 521
    :cond_d
    sget-object p1, LJ9/a$c;->IDLE:LJ9/a$c;

    .line 522
    .line 523
    :goto_10
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    :cond_e
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_2

    .line 527
    .line 528
    goto :goto_13

    .line 529
    :goto_11
    move-object v3, p0

    .line 530
    move-object p0, p1

    .line 531
    goto :goto_12

    .line 532
    :catch_6
    move-exception p1

    .line 533
    goto :goto_11

    .line 534
    :goto_12
    iget-object p1, v6, LI9/d;->g:Ljava/lang/String;

    .line 535
    .line 536
    new-instance v0, Ljava/lang/StringBuilder;

    .line 537
    .line 538
    const-string v1, "exception in with context while saving playlist "

    .line 539
    .line 540
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 544
    .line 545
    .line 546
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object p0

    .line 550
    invoke-static {p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 551
    .line 552
    .line 553
    move-result p0

    .line 554
    invoke-static {p0}, LNj/K;->c(I)V

    .line 555
    .line 556
    .line 557
    goto :goto_13

    .line 558
    :cond_f
    iget-object p0, v6, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 559
    .line 560
    new-instance p1, Ljava/lang/StringBuilder;

    .line 561
    .line 562
    const-string v0, "save error, state = "

    .line 563
    .line 564
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 568
    .line 569
    .line 570
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object p0

    .line 574
    iget-object p1, v6, LI9/d;->w:Ljava/util/concurrent/atomic/AtomicReference;

    .line 575
    .line 576
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move-result-object p1

    .line 580
    sget-object v0, LJ9/a$c;->SAVING:LJ9/a$c;

    .line 581
    .line 582
    if-ne p1, v0, :cond_10

    .line 583
    .line 584
    new-instance v3, Lcom/apple/android/medialibrary/results/c;

    .line 585
    .line 586
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 587
    .line 588
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->SavingPlaylistBusy:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 589
    .line 590
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 591
    .line 592
    .line 593
    invoke-direct {v3, p0}, Lcom/apple/android/medialibrary/results/c;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 594
    .line 595
    .line 596
    const-string p0, "save error because there is already a saving playlist task in progress"

    .line 597
    .line 598
    :cond_10
    iget-object p1, v6, LI9/d;->g:Ljava/lang/String;

    .line 599
    .line 600
    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 601
    .line 602
    .line 603
    move-result p0

    .line 604
    invoke-static {p0}, LNj/K;->c(I)V

    .line 605
    .line 606
    .line 607
    :goto_13
    iget-object p0, v6, LI9/d;->g:Ljava/lang/String;

    .line 608
    .line 609
    iget-object p0, v3, Lcom/apple/android/medialibrary/results/c;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 610
    .line 611
    if-eqz p0, :cond_11

    .line 612
    .line 613
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 614
    .line 615
    .line 616
    move-result-object v5

    .line 617
    :cond_11
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    return-object v3

    .line 621
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
