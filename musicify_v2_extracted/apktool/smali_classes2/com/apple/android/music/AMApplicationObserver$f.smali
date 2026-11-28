.class public final Lcom/apple/android/music/AMApplicationObserver$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/AMApplicationObserver;->e()V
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.AMApplicationObserver$onAppCreatedOrForegrounded$2"
    f = "AMApplicationObserver.kt"
    l = {
        0xd2,
        0xd5
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/AMApplicationObserver;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/AMApplicationObserver;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/AMApplicationObserver;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/AMApplicationObserver$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/AMApplicationObserver$f;->b:Lcom/apple/android/music/AMApplicationObserver;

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
    new-instance p1, Lcom/apple/android/music/AMApplicationObserver$f;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/AMApplicationObserver$f;->b:Lcom/apple/android/music/AMApplicationObserver;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/AMApplicationObserver$f;-><init>(Lcom/apple/android/music/AMApplicationObserver;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/AMApplicationObserver$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/AMApplicationObserver$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/AMApplicationObserver$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/AMApplicationObserver$f;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/AMApplicationObserver$f;->b:Lcom/apple/android/music/AMApplicationObserver;

    .line 33
    .line 34
    iput v3, p0, Lcom/apple/android/music/AMApplicationObserver$f;->a:I

    .line 35
    .line 36
    invoke-static {p1, p0}, Lcom/apple/android/music/AMApplicationObserver;->a(Lcom/apple/android/music/AMApplicationObserver;Lgi/c;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    :goto_0
    sget-object p1, LQb/a;->a:LQb/a;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {}, LQb/a;->h()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_5

    .line 53
    .line 54
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 55
    .line 56
    sget-object p1, LXj/b;->b:LXj/b;

    .line 57
    .line 58
    new-instance v1, Lcom/apple/android/music/AMApplicationObserver$f$c;

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-direct {v1, v2, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    iput v2, p0, Lcom/apple/android/music/AMApplicationObserver$f;->a:I

    .line 65
    .line 66
    invoke-static {p1, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v0, :cond_4

    .line 71
    .line 72
    :goto_1
    return-object v0

    .line 73
    :cond_4
    :goto_2
    check-cast p1, Ljava/lang/Number;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    const/4 v0, 0x3

    .line 80
    if-ge p1, v0, :cond_5

    .line 81
    .line 82
    add-int/2addr p1, v3

    .line 83
    sget-object v0, Lja/c;->a:Lja/c;

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    sget-object v1, Lja/c;->f:LO2/e$a;

    .line 97
    .line 98
    invoke-virtual {v0, v1, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_5
    new-instance p1, Landroid/os/Handler;

    .line 102
    .line 103
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 104
    .line 105
    .line 106
    new-instance v0, Lcom/apple/android/music/g;

    .line 107
    .line 108
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 109
    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/AMApplicationObserver$f;->b:Lcom/apple/android/music/AMApplicationObserver;

    .line 112
    .line 113
    iget-object v1, v1, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 114
    .line 115
    instance-of v1, v1, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 116
    .line 117
    const/4 v2, 0x0

    .line 118
    if-eqz v1, :cond_6

    .line 119
    .line 120
    move v1, v2

    .line 121
    goto :goto_3

    .line 122
    :cond_6
    const/16 v1, 0x3e8

    .line 123
    .line 124
    :goto_3
    int-to-long v3, v1

    .line 125
    invoke-virtual {p1, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 126
    .line 127
    .line 128
    sget p1, Lcom/apple/android/music/medialibrary/b;->a:I

    .line 129
    .line 130
    const-class p1, Lcom/apple/android/music/medialibrary/b;

    .line 131
    .line 132
    monitor-enter p1

    .line 133
    :try_start_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 134
    .line 135
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const-string v1, "context"

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Landroid/content/Context;->openFileInput(Ljava/lang/String;)Ljava/io/FileInputStream;

    .line 142
    .line 143
    .line 144
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 145
    :try_start_1
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v0}, LF3/m;->G(Ljava/io/InputStream;)[B

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-static {v1, v2}, Landroid/util/Base64;->decode([BI)[B

    .line 153
    .line 154
    .line 155
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 156
    :try_start_2
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 157
    .line 158
    .line 159
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 160
    .line 161
    .line 162
    goto :goto_4

    .line 163
    :catchall_0
    move-exception p0

    .line 164
    goto/16 :goto_6

    .line 165
    .line 166
    :catchall_1
    move-exception v1

    .line 167
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 168
    :catchall_2
    move-exception v3

    .line 169
    :try_start_4
    invoke-static {v0, v1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    throw v3
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 173
    :catch_0
    :try_start_5
    new-array v1, v2, [B
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 174
    .line 175
    :goto_4
    monitor-exit p1

    .line 176
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_8

    .line 181
    .line 182
    iget-object p0, p0, Lcom/apple/android/music/AMApplicationObserver$f;->b:Lcom/apple/android/music/AMApplicationObserver;

    .line 183
    .line 184
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    .line 186
    .line 187
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 188
    .line 189
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 190
    .line 191
    .line 192
    move-result p0

    .line 193
    if-eqz p0, :cond_7

    .line 194
    .line 195
    iget-object p0, p1, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 196
    .line 197
    new-instance v0, LI6/l;

    .line 198
    .line 199
    iget-object v2, p1, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 200
    .line 201
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 202
    .line 203
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 204
    .line 205
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    const-string v3, "l"

    .line 210
    .line 211
    invoke-direct {v0, v2, v3, p1}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 212
    .line 213
    .line 214
    iput-object p0, v0, LI6/l;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 215
    .line 216
    iput-object v1, v0, LI6/l;->g:[B

    .line 217
    .line 218
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 219
    .line 220
    sget-object v1, LWh/a;->a:LOh/o;

    .line 221
    .line 222
    new-instance v1, LOh/d;

    .line 223
    .line 224
    invoke-direct {v1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    new-instance v1, LG6/i;

    .line 232
    .line 233
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 234
    .line 235
    invoke-direct {v1, v0, p1}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 236
    .line 237
    .line 238
    new-instance v2, LMh/f;

    .line 239
    .line 240
    invoke-direct {v2, p0, v1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 241
    .line 242
    .line 243
    new-instance p0, LG6/h;

    .line 244
    .line 245
    invoke-direct {p0, v0, p1}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 246
    .line 247
    .line 248
    new-instance v1, LMh/d;

    .line 249
    .line 250
    invoke-direct {v1, v2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 251
    .line 252
    .line 253
    new-instance p0, LG6/j;

    .line 254
    .line 255
    invoke-direct {p0, v0, p1}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 256
    .line 257
    .line 258
    new-instance p1, LMh/g;

    .line 259
    .line 260
    invoke-direct {p1, v1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 261
    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_7
    new-instance p0, LA6/b;

    .line 265
    .line 266
    new-instance v0, Ljava/lang/StringBuilder;

    .line 267
    .line 268
    const-string v1, "checkContext error, state = "

    .line 269
    .line 270
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 274
    .line 275
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    :goto_5
    sget-object p0, Lcom/apple/android/music/AMApplicationObserver$f$a;->a:Lcom/apple/android/music/AMApplicationObserver$f$a;

    .line 290
    .line 291
    sget-object v0, Lcom/apple/android/music/AMApplicationObserver$f$b;->a:Lcom/apple/android/music/AMApplicationObserver$f$b;

    .line 292
    .line 293
    invoke-virtual {p1, p0, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 294
    .line 295
    .line 296
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 297
    .line 298
    return-object p0

    .line 299
    :goto_6
    :try_start_6
    monitor-exit p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 300
    throw p0
.end method
