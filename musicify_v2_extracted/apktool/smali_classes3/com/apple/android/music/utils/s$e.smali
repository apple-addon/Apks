.class public final Lcom/apple/android/music/utils/s$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/utils/s;->e(Lcom/apple/android/music/utils/s$a;JZ)V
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
    c = "com.apple.android.music.utils.AuditLibraryTool$performAuditInternal$1"
    f = "AuditLibraryTool.kt"
    l = {
        0x89,
        0x8b,
        0xb1
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/medialibrary/results/l;

.field public b:LI8/c;

.field public c:Z

.field public d:Z

.field public e:I

.field public final synthetic f:Lcom/apple/android/music/utils/s$a;

.field public final synthetic g:J

.field public final synthetic h:Lcom/apple/android/music/utils/s;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/s$a;JLcom/apple/android/music/utils/s;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/utils/s$a;",
            "J",
            "Lcom/apple/android/music/utils/s;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/utils/s$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/s$e;->f:Lcom/apple/android/music/utils/s$a;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/apple/android/music/utils/s$e;->g:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 6
    .line 7
    iput-boolean p5, p0, Lcom/apple/android/music/utils/s$e;->j:Z

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/utils/s$e;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 4
    .line 5
    iget-boolean v5, p0, Lcom/apple/android/music/utils/s$e;->j:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/utils/s$e;->f:Lcom/apple/android/music/utils/s$a;

    .line 8
    .line 9
    iget-wide v2, p0, Lcom/apple/android/music/utils/s$e;->g:J

    .line 10
    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/utils/s$e;-><init>(Lcom/apple/android/music/utils/s$a;JLcom/apple/android/music/utils/s;ZLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/utils/s$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/utils/s$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/s$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const-string v0, "Cannot repair the downloads, pending execution enabled isAppConnectedToWifi "

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/utils/s$e;->e:I

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    const/4 v6, 0x0

    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    if-eq v2, v5, :cond_2

    .line 14
    .line 15
    if-eq v2, v4, :cond_1

    .line 16
    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    iget-boolean v1, p0, Lcom/apple/android/music/utils/s$e;->d:Z

    .line 20
    .line 21
    iget-boolean v2, p0, Lcom/apple/android/music/utils/s$e;->c:Z

    .line 22
    .line 23
    iget-object v3, p0, Lcom/apple/android/music/utils/s$e;->b:LI8/c;

    .line 24
    .line 25
    iget-object v6, p0, Lcom/apple/android/music/utils/s$e;->a:Lcom/apple/android/medialibrary/results/l;

    .line 26
    .line 27
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :catchall_0
    move-exception p0

    .line 33
    goto/16 :goto_7

    .line 34
    .line 35
    :catch_0
    move-exception p0

    .line 36
    goto/16 :goto_6

    .line 37
    .line 38
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :cond_1
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :try_start_2
    iget-object p1, p0, Lcom/apple/android/music/utils/s$e;->f:Lcom/apple/android/music/utils/s$a;

    .line 58
    .line 59
    sget-object v2, Lcom/apple/android/music/utils/s$a;->PLAYLIST:Lcom/apple/android/music/utils/s$a;

    .line 60
    .line 61
    if-ne p1, v2, :cond_5

    .line 62
    .line 63
    iget-wide v7, p0, Lcom/apple/android/music/utils/s$e;->g:J

    .line 64
    .line 65
    const-wide/16 v9, -0x1

    .line 66
    .line 67
    cmp-long p1, v7, v9

    .line 68
    .line 69
    if-eqz p1, :cond_5

    .line 70
    .line 71
    sget-object p1, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 72
    .line 73
    iget-object p1, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 74
    .line 75
    iput v5, p0, Lcom/apple/android/music/utils/s$e;->e:I

    .line 76
    .line 77
    invoke-static {p1, v7, v8, p0}, Lcom/apple/android/music/utils/s;->b(Lcom/apple/android/music/utils/s;JLgi/c;)Ljava/io/Serializable;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-ne p1, v1, :cond_4

    .line 82
    .line 83
    goto/16 :goto_3

    .line 84
    .line 85
    :cond_4
    :goto_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 89
    .line 90
    iput v4, p0, Lcom/apple/android/music/utils/s$e;->e:I

    .line 91
    .line 92
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/s;->a(Lcom/apple/android/music/utils/s;Lgi/c;)Ljava/io/Serializable;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v1, :cond_6

    .line 97
    .line 98
    goto/16 :goto_3

    .line 99
    .line 100
    :cond_6
    :goto_1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 101
    .line 102
    :goto_2
    if-nez p1, :cond_7

    .line 103
    .line 104
    :try_start_3
    sget-object p0, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 105
    .line 106
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0

    .line 109
    :catchall_1
    move-exception p0

    .line 110
    move-object v6, p1

    .line 111
    goto/16 :goto_7

    .line 112
    .line 113
    :catch_1
    move-exception p0

    .line 114
    move-object v6, p1

    .line 115
    goto/16 :goto_6

    .line 116
    .line 117
    :cond_7
    sget-object v2, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 118
    .line 119
    sget-object v2, Lcom/apple/android/music/utils/s;->f:Ljava/util/List;

    .line 120
    .line 121
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 125
    .line 126
    .line 127
    move-result v2
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 128
    const-string v4, "s"

    .line 129
    .line 130
    if-lez v2, :cond_d

    .line 131
    .line 132
    :try_start_4
    invoke-static {p1}, LI8/b$a;->a(Lcom/apple/android/medialibrary/results/l;)LI8/c;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    iget-object v5, v2, LI8/c;->f:Ljava/util/List;

    .line 137
    .line 138
    const-string v7, "<set-?>"

    .line 139
    .line 140
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    sput-object v5, Lcom/apple/android/music/utils/s;->f:Ljava/util/List;

    .line 144
    .line 145
    iget-object v5, v2, LI8/c;->f:Ljava/util/List;

    .line 146
    .line 147
    check-cast v5, Ljava/util/Collection;

    .line 148
    .line 149
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    if-eqz v5, :cond_8

    .line 154
    .line 155
    iget v5, v2, LI8/c;->d:I

    .line 156
    .line 157
    if-gtz v5, :cond_8

    .line 158
    .line 159
    iget v5, v2, LI8/c;->e:I

    .line 160
    .line 161
    if-lez v5, :cond_e

    .line 162
    .line 163
    :cond_8
    iget-object v5, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 164
    .line 165
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    sget-object v7, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 173
    .line 174
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    check-cast v5, Lmb/b;

    .line 186
    .line 187
    invoke-virtual {v5, v7}, Lmb/b;->a(Landroid/content/Context;)Z

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    iget-object v7, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 192
    .line 193
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    sget-object v7, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 197
    .line 198
    iget-object v7, v7, Landroidx/lifecycle/N;->f:Landroidx/lifecycle/D;

    .line 199
    .line 200
    iget-object v7, v7, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 201
    .line 202
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    sget-object v8, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 206
    .line 207
    invoke-virtual {v7, v8}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 208
    .line 209
    .line 210
    move-result v7

    .line 211
    iget-boolean v8, p0, Lcom/apple/android/music/utils/s$e;->j:Z

    .line 212
    .line 213
    if-eqz v8, :cond_e

    .line 214
    .line 215
    iget-object v8, v2, LI8/c;->f:Ljava/util/List;

    .line 216
    .line 217
    check-cast v8, Ljava/util/Collection;

    .line 218
    .line 219
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 220
    .line 221
    .line 222
    move-result v8

    .line 223
    if-nez v8, :cond_c

    .line 224
    .line 225
    if-eqz v5, :cond_9

    .line 226
    .line 227
    if-eqz v7, :cond_9

    .line 228
    .line 229
    iget-object v0, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 230
    .line 231
    iget-object v1, p0, Lcom/apple/android/music/utils/s$e;->f:Lcom/apple/android/music/utils/s$a;

    .line 232
    .line 233
    const-string v3, ""

    .line 234
    .line 235
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    invoke-static {v1, v2, v3}, Lcom/apple/android/music/utils/s;->d(Lcom/apple/android/music/utils/s$a;LI8/c;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    iget-object v0, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 242
    .line 243
    sget-object v1, Lcom/apple/android/music/utils/s$c;->WAITING_TO_DOWNLOAD:Lcom/apple/android/music/utils/s$c;

    .line 244
    .line 245
    iput-object v1, v0, Lcom/apple/android/music/utils/s;->b:Lcom/apple/android/music/utils/s$c;

    .line 246
    .line 247
    iget-object v0, v2, LI8/c;->f:Ljava/util/List;

    .line 248
    .line 249
    invoke-static {v0}, Lcom/apple/android/music/utils/s;->c(Ljava/util/List;)V

    .line 250
    .line 251
    .line 252
    goto/16 :goto_5

    .line 253
    .line 254
    :cond_9
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 255
    .line 256
    sget-object v4, LUj/q;->a:LOj/e;

    .line 257
    .line 258
    new-instance v8, Lcom/apple/android/music/utils/s$e$a;

    .line 259
    .line 260
    iget-object v9, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 261
    .line 262
    invoke-direct {v8, v9, v6}, Lcom/apple/android/music/utils/s$e$a;-><init>(Lcom/apple/android/music/utils/s;Lkotlin/coroutines/Continuation;)V

    .line 263
    .line 264
    .line 265
    iput-object p1, p0, Lcom/apple/android/music/utils/s$e;->a:Lcom/apple/android/medialibrary/results/l;

    .line 266
    .line 267
    iput-object v2, p0, Lcom/apple/android/music/utils/s$e;->b:LI8/c;

    .line 268
    .line 269
    iput-boolean v5, p0, Lcom/apple/android/music/utils/s$e;->c:Z

    .line 270
    .line 271
    iput-boolean v7, p0, Lcom/apple/android/music/utils/s$e;->d:Z

    .line 272
    .line 273
    iput v3, p0, Lcom/apple/android/music/utils/s$e;->e:I

    .line 274
    .line 275
    invoke-static {v4, v8, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v3
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 279
    if-ne v3, v1, :cond_a

    .line 280
    .line 281
    :goto_3
    return-object v1

    .line 282
    :cond_a
    move-object v6, p1

    .line 283
    move-object v3, v2

    .line 284
    move v2, v5

    .line 285
    move v1, v7

    .line 286
    :goto_4
    :try_start_5
    iget-object p1, v3, LI8/c;->f:Ljava/util/List;

    .line 287
    .line 288
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 289
    .line 290
    .line 291
    move-result p1

    .line 292
    new-instance v4, Ljava/lang/StringBuilder;

    .line 293
    .line 294
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    const-string v0, " isAppInTheForeground "

    .line 301
    .line 302
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    const-string v0, " ItemsToRepairSize: "

    .line 309
    .line 310
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 321
    .line 322
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 323
    .line 324
    .line 325
    iget-object v0, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 326
    .line 327
    sget-object v1, Lcom/apple/android/music/utils/s$a;->INVALID_STATE:Lcom/apple/android/music/utils/s$a;

    .line 328
    .line 329
    sget-object v2, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 330
    .line 331
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 332
    .line 333
    .line 334
    invoke-static {v1, v3, p1}, Lcom/apple/android/music/utils/s;->d(Lcom/apple/android/music/utils/s$a;LI8/c;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    iget-object p0, p0, Lcom/apple/android/music/utils/s$e;->h:Lcom/apple/android/music/utils/s;

    .line 338
    .line 339
    sget-object p1, Lcom/apple/android/music/utils/s$c;->PENDING_TO_FIX:Lcom/apple/android/music/utils/s$c;

    .line 340
    .line 341
    iput-object p1, p0, Lcom/apple/android/music/utils/s;->b:Lcom/apple/android/music/utils/s$c;

    .line 342
    .line 343
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 344
    .line 345
    if-eqz v6, :cond_b

    .line 346
    .line 347
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 348
    .line 349
    .line 350
    :cond_b
    return-object p0

    .line 351
    :cond_c
    :try_start_6
    const-string v0, "Nothing to repair"

    .line 352
    .line 353
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    invoke-static {v0}, LNj/K;->c(I)V

    .line 358
    .line 359
    .line 360
    goto :goto_5

    .line 361
    :cond_d
    const-string v0, "No downloaded items found in the DB"

    .line 362
    .line 363
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 364
    .line 365
    .line 366
    move-result v0

    .line 367
    invoke-static {v0}, LNj/K;->c(I)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 368
    .line 369
    .line 370
    :cond_e
    :goto_5
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 371
    .line 372
    .line 373
    iget-object p0, p0, Lcom/apple/android/music/utils/s$e;->f:Lcom/apple/android/music/utils/s$a;

    .line 374
    .line 375
    sget-object p1, Lcom/apple/android/music/utils/s$a;->ON_CREATE_APP:Lcom/apple/android/music/utils/s$a;

    .line 376
    .line 377
    if-ne p0, p1, :cond_f

    .line 378
    .line 379
    sget-object p0, Lja/Y;->a:Lja/Y;

    .line 380
    .line 381
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 382
    .line 383
    .line 384
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 385
    .line 386
    .line 387
    move-result-object p0

    .line 388
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 389
    .line 390
    sget-object v0, Lja/Y;->r:LO2/e$a;

    .line 391
    .line 392
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    :cond_f
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 396
    .line 397
    return-object p0

    .line 398
    :goto_6
    :try_start_7
    sget-object p1, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 399
    .line 400
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 404
    .line 405
    if-eqz v6, :cond_10

    .line 406
    .line 407
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 408
    .line 409
    .line 410
    :cond_10
    return-object p0

    .line 411
    :goto_7
    if-eqz v6, :cond_11

    .line 412
    .line 413
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 414
    .line 415
    .line 416
    :cond_11
    throw p0
.end method
