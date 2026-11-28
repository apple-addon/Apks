.class public final Landroidx/glance/session/SessionWorker;
.super Landroidx/work/CoroutineWorker;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rB\u0019\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000c\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/glance/session/SessionWorker;",
        "Landroidx/work/CoroutineWorker;",
        "Landroid/content/Context;",
        "appContext",
        "Landroidx/work/WorkerParameters;",
        "params",
        "Lj3/k;",
        "sessionManager",
        "Lj3/F;",
        "timeouts",
        "LNj/C;",
        "coroutineContext",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lj3/k;Lj3/F;LNj/C;)V",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "glance"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Landroidx/work/WorkerParameters;

.field public final b:Lj3/k;

.field public final c:Lj3/F;

.field public final d:LNj/C;

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 8

    .line 10
    sget-object v3, Lj3/s;->a:Lj3/r;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x18

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 11
    invoke-direct/range {v0 .. v7}, Landroidx/glance/session/SessionWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lj3/k;Lj3/F;LNj/C;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lj3/k;Lj3/F;LNj/C;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    iput-object p2, p0, Landroidx/glance/session/SessionWorker;->a:Landroidx/work/WorkerParameters;

    .line 3
    iput-object p3, p0, Landroidx/glance/session/SessionWorker;->b:Lj3/k;

    .line 4
    iput-object p4, p0, Landroidx/glance/session/SessionWorker;->c:Lj3/F;

    .line 5
    iput-object p5, p0, Landroidx/glance/session/SessionWorker;->d:LNj/C;

    .line 6
    invoke-virtual {p0}, Landroidx/work/c;->getInputData()Landroidx/work/b;

    move-result-object p1

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iget-object p1, p1, Landroidx/work/b;->a:Ljava/util/HashMap;

    const-string p2, "KEY"

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    .line 8
    iput-object p1, p0, Landroidx/glance/session/SessionWorker;->e:Ljava/lang/String;

    return-void

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 9
    const-string p1, "SessionWorker must be started with a key"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lj3/k;Lj3/F;LNj/C;ILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 12
    sget-object p3, Lj3/s;->a:Lj3/r;

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    .line 13
    new-instance p4, Lj3/F;

    invoke-direct {p4}, Lj3/F;-><init>()V

    :cond_1
    move-object v4, p4

    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_2

    .line 14
    sget-object p3, LNj/Y;->a:LXj/c;

    .line 15
    sget-object p5, LUj/q;->a:LOj/e;

    :cond_2
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    .line 16
    invoke-direct/range {v0 .. v5}, Landroidx/glance/session/SessionWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lj3/k;Lj3/F;LNj/C;)V

    return-void
.end method


# virtual methods
.method public final doWork(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/c$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Landroidx/glance/session/SessionWorker$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/glance/session/SessionWorker$a;

    .line 7
    .line 8
    iget v1, v0, Landroidx/glance/session/SessionWorker$a;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/glance/session/SessionWorker$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/glance/session/SessionWorker$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/glance/session/SessionWorker$a;-><init>(Landroidx/glance/session/SessionWorker;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/glance/session/SessionWorker$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Landroidx/glance/session/SessionWorker$a;->e:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    iget-object v4, p0, Landroidx/glance/session/SessionWorker;->b:Lj3/k;

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    packed-switch v2, :pswitch_data_0

    .line 36
    .line 37
    .line 38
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
    :pswitch_0
    iget-object p0, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, Ljava/lang/Throwable;

    .line 49
    .line 50
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_7

    .line 54
    .line 55
    :pswitch_1
    iget v2, v0, Landroidx/glance/session/SessionWorker$a;->a:I

    .line 56
    .line 57
    iget-object v6, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v6, Lj3/j;

    .line 60
    .line 61
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :pswitch_2
    iget v2, v0, Landroidx/glance/session/SessionWorker$a;->a:I

    .line 66
    .line 67
    iget-object v6, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v6, Lj3/j;

    .line 70
    .line 71
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    goto/16 :goto_4

    .line 75
    .line 76
    :catchall_0
    move-exception p1

    .line 77
    goto/16 :goto_5

    .line 78
    .line 79
    :pswitch_3
    iget-object p0, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p0, Landroidx/work/c$a;

    .line 82
    .line 83
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_4
    iget v2, v0, Landroidx/glance/session/SessionWorker$a;->a:I

    .line 88
    .line 89
    iget-object v6, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v6, Lj3/j;

    .line 92
    .line 93
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :pswitch_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :pswitch_6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    new-instance p1, Landroidx/glance/session/SessionWorker$e;

    .line 105
    .line 106
    invoke-direct {p1, p0, v5}, Landroidx/glance/session/SessionWorker$e;-><init>(Landroidx/glance/session/SessionWorker;Lkotlin/coroutines/Continuation;)V

    .line 107
    .line 108
    .line 109
    const/4 v2, 0x1

    .line 110
    iput v2, v0, Landroidx/glance/session/SessionWorker$a;->e:I

    .line 111
    .line 112
    invoke-interface {v4, p1, v0}, Lj3/k;->a(Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-ne p1, v1, :cond_1

    .line 117
    .line 118
    goto/16 :goto_6

    .line 119
    .line 120
    :cond_1
    :goto_1
    check-cast p1, Lj3/j;

    .line 121
    .line 122
    if-nez p1, :cond_3

    .line 123
    .line 124
    iget-object p1, p0, Landroidx/glance/session/SessionWorker;->a:Landroidx/work/WorkerParameters;

    .line 125
    .line 126
    iget p1, p1, Landroidx/work/WorkerParameters;->e:I

    .line 127
    .line 128
    if-eqz p1, :cond_2

    .line 129
    .line 130
    new-instance p0, Landroidx/work/c$a$c;

    .line 131
    .line 132
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 133
    .line 134
    .line 135
    return-object p0

    .line 136
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 137
    .line 138
    new-instance v0, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    const-string v1, "No session available for key "

    .line 141
    .line 142
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    iget-object p0, p0, Landroidx/glance/session/SessionWorker;->e:Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    throw p1

    .line 162
    :cond_3
    const/4 v2, 0x0

    .line 163
    :cond_4
    move-object v6, p1

    .line 164
    :goto_2
    if-eqz v6, :cond_b

    .line 165
    .line 166
    if-ge v2, v3, :cond_b

    .line 167
    .line 168
    add-int/lit8 v2, v2, 0x1

    .line 169
    .line 170
    :try_start_2
    iget-object p1, p0, Landroidx/glance/session/SessionWorker;->c:Lj3/F;

    .line 171
    .line 172
    iget-object p1, p1, Lj3/F;->d:LF9/g;

    .line 173
    .line 174
    new-instance v7, Landroidx/glance/session/SessionWorker$d;

    .line 175
    .line 176
    invoke-direct {v7, p0, v6, v5}, Landroidx/glance/session/SessionWorker$d;-><init>(Landroidx/glance/session/SessionWorker;Lj3/j;Lkotlin/coroutines/Continuation;)V

    .line 177
    .line 178
    .line 179
    iput-object v6, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 180
    .line 181
    iput v2, v0, Landroidx/glance/session/SessionWorker$a;->a:I

    .line 182
    .line 183
    const/4 v8, 0x2

    .line 184
    iput v8, v0, Landroidx/glance/session/SessionWorker$a;->e:I

    .line 185
    .line 186
    invoke-static {p1, v7, v0}, LE/a;->r(LF9/g;Landroidx/glance/session/SessionWorker$d;Lgi/c;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    if-ne p1, v1, :cond_5

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_5
    :goto_3
    check-cast p1, Landroidx/work/c$a;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 194
    .line 195
    if-eqz p1, :cond_7

    .line 196
    .line 197
    iget-object v2, v6, Lj3/j;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 198
    .line 199
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    if-eqz v2, :cond_6

    .line 204
    .line 205
    sget-object v2, LNj/C0;->a:LNj/C0;

    .line 206
    .line 207
    new-instance v4, Landroidx/glance/session/SessionWorker$c;

    .line 208
    .line 209
    invoke-direct {v4, p0, v6, v5}, Landroidx/glance/session/SessionWorker$c;-><init>(Landroidx/glance/session/SessionWorker;Lj3/j;Lkotlin/coroutines/Continuation;)V

    .line 210
    .line 211
    .line 212
    iput-object p1, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 213
    .line 214
    iput v3, v0, Landroidx/glance/session/SessionWorker$a;->e:I

    .line 215
    .line 216
    invoke-static {v2, v4, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    if-ne p0, v1, :cond_6

    .line 221
    .line 222
    goto :goto_6

    .line 223
    :cond_6
    return-object p1

    .line 224
    :cond_7
    :try_start_3
    new-instance p1, Landroidx/glance/session/SessionWorker$b;

    .line 225
    .line 226
    invoke-direct {p1, v6, v5}, Landroidx/glance/session/SessionWorker$b;-><init>(Lj3/j;Lkotlin/coroutines/Continuation;)V

    .line 227
    .line 228
    .line 229
    iput-object v6, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 230
    .line 231
    iput v2, v0, Landroidx/glance/session/SessionWorker$a;->a:I

    .line 232
    .line 233
    const/4 v7, 0x4

    .line 234
    iput v7, v0, Landroidx/glance/session/SessionWorker$a;->e:I

    .line 235
    .line 236
    invoke-interface {v4, p1, v0}, Lj3/k;->a(Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    if-ne p1, v1, :cond_8

    .line 241
    .line 242
    goto :goto_6

    .line 243
    :cond_8
    :goto_4
    check-cast p1, Lj3/j;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 244
    .line 245
    iget-object v7, v6, Lj3/j;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 246
    .line 247
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 248
    .line 249
    .line 250
    move-result v7

    .line 251
    if-eqz v7, :cond_4

    .line 252
    .line 253
    sget-object v7, LNj/C0;->a:LNj/C0;

    .line 254
    .line 255
    new-instance v8, Landroidx/glance/session/SessionWorker$c;

    .line 256
    .line 257
    invoke-direct {v8, p0, v6, v5}, Landroidx/glance/session/SessionWorker$c;-><init>(Landroidx/glance/session/SessionWorker;Lj3/j;Lkotlin/coroutines/Continuation;)V

    .line 258
    .line 259
    .line 260
    iput-object p1, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 261
    .line 262
    iput v2, v0, Landroidx/glance/session/SessionWorker$a;->a:I

    .line 263
    .line 264
    const/4 v6, 0x5

    .line 265
    iput v6, v0, Landroidx/glance/session/SessionWorker$a;->e:I

    .line 266
    .line 267
    invoke-static {v7, v8, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    if-ne v6, v1, :cond_4

    .line 272
    .line 273
    goto :goto_6

    .line 274
    :goto_5
    iget-object v2, v6, Lj3/j;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 275
    .line 276
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    if-eqz v2, :cond_a

    .line 281
    .line 282
    sget-object v2, LNj/C0;->a:LNj/C0;

    .line 283
    .line 284
    new-instance v3, Landroidx/glance/session/SessionWorker$c;

    .line 285
    .line 286
    invoke-direct {v3, p0, v6, v5}, Landroidx/glance/session/SessionWorker$c;-><init>(Landroidx/glance/session/SessionWorker;Lj3/j;Lkotlin/coroutines/Continuation;)V

    .line 287
    .line 288
    .line 289
    iput-object p1, v0, Landroidx/glance/session/SessionWorker$a;->b:Ljava/lang/Object;

    .line 290
    .line 291
    const/4 p0, 0x6

    .line 292
    iput p0, v0, Landroidx/glance/session/SessionWorker$a;->e:I

    .line 293
    .line 294
    invoke-static {v2, v3, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object p0

    .line 298
    if-ne p0, v1, :cond_9

    .line 299
    .line 300
    :goto_6
    return-object v1

    .line 301
    :cond_9
    move-object p0, p1

    .line 302
    :goto_7
    move-object p1, p0

    .line 303
    :cond_a
    throw p1

    .line 304
    :cond_b
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 305
    .line 306
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 307
    .line 308
    .line 309
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 310
    .line 311
    const-string v0, "TIMEOUT_EXIT_REASON"

    .line 312
    .line 313
    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    new-instance p1, Landroidx/work/b;

    .line 317
    .line 318
    invoke-direct {p1, p0}, Landroidx/work/b;-><init>(Ljava/util/LinkedHashMap;)V

    .line 319
    .line 320
    .line 321
    invoke-static {p1}, Landroidx/work/b$b;->c(Landroidx/work/b;)[B

    .line 322
    .line 323
    .line 324
    new-instance p0, Landroidx/work/c$a$c;

    .line 325
    .line 326
    invoke-direct {p0, p1}, Landroidx/work/c$a$c;-><init>(Landroidx/work/b;)V

    .line 327
    .line 328
    .line 329
    return-object p0

    .line 330
    nop

    .line 331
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

.method public final getCoroutineContext()LNj/C;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/glance/session/SessionWorker;->d:LNj/C;

    .line 2
    .line 3
    return-object p0
.end method
