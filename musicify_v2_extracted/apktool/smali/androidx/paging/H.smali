.class public final Landroidx/paging/H;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/H$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TKey;"
        }
    .end annotation
.end field

.field public final b:Landroidx/paging/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/b0<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field

.field public final c:LT4/b0;

.field public final d:LT4/q;

.field public final e:Landroidx/paging/m;

.field public final f:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final g:LPj/c;

.field public final h:Landroidx/paging/N$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/N$a<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field

.field public final i:LNj/t0;

.field public final j:LQj/y;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Landroidx/paging/b0;LT4/b0;LT4/q;Landroidx/paging/d0;Landroidx/paging/G$b$a;)V
    .locals 0

    .line 1
    const-string p5, "pagingSource"

    .line 2
    .line 3
    invoke-static {p2, p5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p5, "retryFlow"

    .line 7
    .line 8
    invoke-static {p4, p5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Landroidx/paging/H;->a:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p2, p0, Landroidx/paging/H;->b:Landroidx/paging/b0;

    .line 17
    .line 18
    iput-object p3, p0, Landroidx/paging/H;->c:LT4/b0;

    .line 19
    .line 20
    iput-object p4, p0, Landroidx/paging/H;->d:LT4/q;

    .line 21
    .line 22
    new-instance p1, Landroidx/paging/m;

    .line 23
    .line 24
    invoke-direct {p1}, Landroidx/paging/m;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Landroidx/paging/H;->e:Landroidx/paging/m;

    .line 28
    .line 29
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 30
    .line 31
    const/4 p2, 0x0

    .line 32
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Landroidx/paging/H;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 36
    .line 37
    const/4 p1, -0x2

    .line 38
    const/4 p2, 0x6

    .line 39
    const/4 p4, 0x0

    .line 40
    invoke-static {p1, p2, p4}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Landroidx/paging/H;->g:LPj/c;

    .line 45
    .line 46
    new-instance p1, Landroidx/paging/N$a;

    .line 47
    .line 48
    invoke-direct {p1, p3}, Landroidx/paging/N$a;-><init>(LT4/b0;)V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 52
    .line 53
    invoke-static {}, LNj/u0;->c()LNj/t0;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Landroidx/paging/H;->i:LNj/t0;

    .line 58
    .line 59
    new-instance p2, Landroidx/paging/I;

    .line 60
    .line 61
    invoke-direct {p2, p0, p4}, Landroidx/paging/I;-><init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    new-instance p3, LT4/l;

    .line 65
    .line 66
    invoke-direct {p3, p1, p2, p4}, LT4/l;-><init>(LNj/t0;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p3}, LT4/o0;->a(Loi/p;)LQj/g;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance p2, Landroidx/paging/K;

    .line 74
    .line 75
    invoke-direct {p2, p0, p4}, Landroidx/paging/K;-><init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

    .line 76
    .line 77
    .line 78
    new-instance p3, LQj/y;

    .line 79
    .line 80
    invoke-direct {p3, p1, p2}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 81
    .line 82
    .line 83
    iput-object p3, p0, Landroidx/paging/H;->j:LQj/y;

    .line 84
    .line 85
    return-void
.end method

.method public static final a(Landroidx/paging/H;LQj/y;LT4/D;Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, LT4/L;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1, p0, p2}, LT4/L;-><init>(Lkotlin/coroutines/Continuation;Landroidx/paging/H;LT4/D;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, LT4/w;

    .line 11
    .line 12
    invoke-direct {v2, p1, v0, v1}, LT4/w;-><init>(LQj/g;Loi/q;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v2}, LT4/o0;->a(Loi/p;)LQj/g;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, LT4/M;

    .line 20
    .line 21
    invoke-direct {v0, p2, v1}, LT4/M;-><init>(LT4/D;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const-string v2, "<this>"

    .line 25
    .line 26
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v2, LT4/u;

    .line 30
    .line 31
    invoke-direct {v2, p1, v0, v1}, LT4/u;-><init>(LQj/g;Loi/q;Lkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, LQj/m0;

    .line 35
    .line 36
    invoke-direct {p1, v2}, LQj/m0;-><init>(Loi/p;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, -0x1

    .line 40
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->g(LQj/g;I)LQj/g;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v0, LT4/N;

    .line 45
    .line 46
    invoke-direct {v0, p0, p2}, LT4/N;-><init>(Landroidx/paging/H;LT4/D;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, v0, p3}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 54
    .line 55
    if-ne p0, p1, :cond_0

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0
.end method

.method public static final b(Landroidx/paging/H;LT4/D;LT4/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    instance-of v4, v2, LT4/S;

    .line 11
    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    move-object v4, v2

    .line 15
    check-cast v4, LT4/S;

    .line 16
    .line 17
    iget v5, v4, LT4/S;->H:I

    .line 18
    .line 19
    const/high16 v6, -0x80000000

    .line 20
    .line 21
    and-int v7, v5, v6

    .line 22
    .line 23
    if-eqz v7, :cond_0

    .line 24
    .line 25
    sub-int/2addr v5, v6

    .line 26
    iput v5, v4, LT4/S;->H:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance v4, LT4/S;

    .line 30
    .line 31
    invoke-direct {v4, v0, v2}, LT4/S;-><init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    iget-object v2, v4, LT4/S;->x:Ljava/lang/Object;

    .line 35
    .line 36
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 37
    .line 38
    iget v6, v4, LT4/S;->H:I

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    const-string v8, "Use doInitialLoad for LoadType == REFRESH"

    .line 42
    .line 43
    const-string v9, "message"

    .line 44
    .line 45
    const-string v10, "Paging"

    .line 46
    .line 47
    packed-switch v6, :pswitch_data_0

    .line 48
    .line 49
    .line 50
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    :pswitch_0
    iget-object v0, v4, LT4/S;->h:Ljava/lang/Object;

    .line 59
    .line 60
    move-object v1, v0

    .line 61
    check-cast v1, LZj/a;

    .line 62
    .line 63
    iget-object v0, v4, LT4/S;->g:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, Landroidx/paging/N$a;

    .line 66
    .line 67
    iget-object v6, v4, LT4/S;->f:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v6, Lkotlin/jvm/internal/B;

    .line 70
    .line 71
    iget-object v14, v4, LT4/S;->e:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v14, Lkotlin/jvm/internal/F;

    .line 74
    .line 75
    iget-object v15, v4, LT4/S;->d:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v15, Lkotlin/jvm/internal/D;

    .line 78
    .line 79
    iget-object v13, v4, LT4/S;->c:LT4/y;

    .line 80
    .line 81
    iget-object v11, v4, LT4/S;->b:LT4/D;

    .line 82
    .line 83
    iget-object v12, v4, LT4/S;->a:Landroidx/paging/H;

    .line 84
    .line 85
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :try_start_0
    iget-object v0, v0, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 89
    .line 90
    iget-object v2, v12, Landroidx/paging/H;->e:Landroidx/paging/m;

    .line 91
    .line 92
    iget-object v2, v2, Landroidx/paging/m;->a:Landroidx/paging/m$b;

    .line 93
    .line 94
    iget-object v2, v2, Landroidx/paging/m$b;->c:Landroidx/paging/o0$a;

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Landroidx/paging/N;->a(Landroidx/paging/o0$a;)Landroidx/paging/d0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    invoke-interface {v1, v7}, LZj/a;->b(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_f

    .line 103
    .line 104
    :catchall_0
    move-exception v0

    .line 105
    invoke-interface {v1, v7}, LZj/a;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    throw v0

    .line 109
    :pswitch_1
    iget-object v0, v4, LT4/S;->j:Ljava/lang/Object;

    .line 110
    .line 111
    move-object v1, v0

    .line 112
    check-cast v1, LZj/a;

    .line 113
    .line 114
    iget-object v0, v4, LT4/S;->h:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v0, Landroidx/paging/b0$b;

    .line 117
    .line 118
    iget-object v6, v4, LT4/S;->g:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v6, Landroidx/paging/b0$a;

    .line 121
    .line 122
    iget-object v11, v4, LT4/S;->f:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v11, Lkotlin/jvm/internal/B;

    .line 125
    .line 126
    iget-object v12, v4, LT4/S;->e:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v12, Lkotlin/jvm/internal/F;

    .line 129
    .line 130
    iget-object v13, v4, LT4/S;->d:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v13, Lkotlin/jvm/internal/D;

    .line 133
    .line 134
    iget-object v14, v4, LT4/S;->c:LT4/y;

    .line 135
    .line 136
    iget-object v15, v4, LT4/S;->b:LT4/D;

    .line 137
    .line 138
    iget-object v3, v4, LT4/S;->a:Landroidx/paging/H;

    .line 139
    .line 140
    :try_start_1
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 141
    .line 142
    .line 143
    move-object/from16 v18, v9

    .line 144
    .line 145
    move-object v2, v13

    .line 146
    move-object v13, v14

    .line 147
    move-object v14, v12

    .line 148
    move-object v12, v3

    .line 149
    goto/16 :goto_24

    .line 150
    .line 151
    :catchall_1
    move-exception v0

    .line 152
    move-object v3, v7

    .line 153
    goto/16 :goto_25

    .line 154
    .line 155
    :pswitch_2
    iget-object v0, v4, LT4/S;->k:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v0, Landroidx/paging/N;

    .line 158
    .line 159
    iget-object v1, v4, LT4/S;->j:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v1, LZj/a;

    .line 162
    .line 163
    iget-object v3, v4, LT4/S;->h:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v3, Landroidx/paging/b0$b;

    .line 166
    .line 167
    iget-object v6, v4, LT4/S;->g:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v6, Landroidx/paging/b0$a;

    .line 170
    .line 171
    iget-object v11, v4, LT4/S;->f:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v11, Lkotlin/jvm/internal/B;

    .line 174
    .line 175
    iget-object v12, v4, LT4/S;->e:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v12, Lkotlin/jvm/internal/F;

    .line 178
    .line 179
    iget-object v13, v4, LT4/S;->d:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v13, Lkotlin/jvm/internal/D;

    .line 182
    .line 183
    iget-object v14, v4, LT4/S;->c:LT4/y;

    .line 184
    .line 185
    iget-object v15, v4, LT4/S;->b:LT4/D;

    .line 186
    .line 187
    iget-object v7, v4, LT4/S;->a:Landroidx/paging/H;

    .line 188
    .line 189
    :try_start_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 190
    .line 191
    .line 192
    move-object/from16 v18, v9

    .line 193
    .line 194
    goto/16 :goto_20

    .line 195
    .line 196
    :catchall_2
    move-exception v0

    .line 197
    :goto_1
    const/4 v3, 0x0

    .line 198
    goto/16 :goto_25

    .line 199
    .line 200
    :pswitch_3
    iget-object v0, v4, LT4/S;->l:LZj/c;

    .line 201
    .line 202
    iget-object v1, v4, LT4/S;->k:Ljava/lang/Object;

    .line 203
    .line 204
    check-cast v1, Landroidx/paging/N$a;

    .line 205
    .line 206
    iget-object v3, v4, LT4/S;->j:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast v3, LT4/D;

    .line 209
    .line 210
    iget-object v6, v4, LT4/S;->h:Ljava/lang/Object;

    .line 211
    .line 212
    check-cast v6, Landroidx/paging/b0$b;

    .line 213
    .line 214
    iget-object v7, v4, LT4/S;->g:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v7, Landroidx/paging/b0$a;

    .line 217
    .line 218
    iget-object v11, v4, LT4/S;->f:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v11, Lkotlin/jvm/internal/B;

    .line 221
    .line 222
    iget-object v12, v4, LT4/S;->e:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v12, Lkotlin/jvm/internal/F;

    .line 225
    .line 226
    iget-object v13, v4, LT4/S;->d:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast v13, Lkotlin/jvm/internal/D;

    .line 229
    .line 230
    iget-object v14, v4, LT4/S;->c:LT4/y;

    .line 231
    .line 232
    iget-object v15, v4, LT4/S;->b:LT4/D;

    .line 233
    .line 234
    move-object/from16 p0, v0

    .line 235
    .line 236
    iget-object v0, v4, LT4/S;->a:Landroidx/paging/H;

    .line 237
    .line 238
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    move-object v2, v15

    .line 242
    move-object v15, v0

    .line 243
    move-object v0, v2

    .line 244
    move-object/from16 v2, p0

    .line 245
    .line 246
    goto/16 :goto_1f

    .line 247
    .line 248
    :pswitch_4
    iget-object v0, v4, LT4/S;->d:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v0, Landroidx/paging/N;

    .line 251
    .line 252
    iget-object v1, v4, LT4/S;->c:LT4/y;

    .line 253
    .line 254
    check-cast v1, LZj/a;

    .line 255
    .line 256
    iget-object v3, v4, LT4/S;->b:LT4/D;

    .line 257
    .line 258
    check-cast v3, LT4/y;

    .line 259
    .line 260
    iget-object v4, v4, LT4/S;->a:Landroidx/paging/H;

    .line 261
    .line 262
    check-cast v4, LT4/D;

    .line 263
    .line 264
    :try_start_3
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    iget-object v0, v0, Landroidx/paging/N;->k:Ljava/util/LinkedHashMap;

    .line 268
    .line 269
    iget-object v2, v3, LT4/y;->b:Landroidx/paging/o0;

    .line 270
    .line 271
    invoke-interface {v0, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 275
    .line 276
    const/4 v2, 0x0

    .line 277
    invoke-interface {v1, v2}, LZj/a;->b(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 281
    .line 282
    return-object v0

    .line 283
    :catchall_3
    move-exception v0

    .line 284
    :goto_2
    const/4 v3, 0x0

    .line 285
    goto/16 :goto_1c

    .line 286
    .line 287
    :pswitch_5
    iget-object v0, v4, LT4/S;->f:Ljava/lang/Object;

    .line 288
    .line 289
    check-cast v0, LZj/a;

    .line 290
    .line 291
    iget-object v1, v4, LT4/S;->e:Ljava/lang/Object;

    .line 292
    .line 293
    check-cast v1, Landroidx/paging/N$a;

    .line 294
    .line 295
    iget-object v3, v4, LT4/S;->d:Ljava/lang/Object;

    .line 296
    .line 297
    check-cast v3, Landroidx/paging/b0$b;

    .line 298
    .line 299
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    :cond_1
    move-object v2, v0

    .line 303
    goto/16 :goto_1a

    .line 304
    .line 305
    :pswitch_6
    iget-object v0, v4, LT4/S;->k:Ljava/lang/Object;

    .line 306
    .line 307
    check-cast v0, LZj/a;

    .line 308
    .line 309
    iget-object v1, v4, LT4/S;->j:Ljava/lang/Object;

    .line 310
    .line 311
    check-cast v1, Landroidx/paging/N$a;

    .line 312
    .line 313
    iget-object v3, v4, LT4/S;->h:Ljava/lang/Object;

    .line 314
    .line 315
    check-cast v3, Landroidx/paging/b0$b;

    .line 316
    .line 317
    iget-object v6, v4, LT4/S;->g:Ljava/lang/Object;

    .line 318
    .line 319
    check-cast v6, Landroidx/paging/b0$a;

    .line 320
    .line 321
    iget-object v7, v4, LT4/S;->f:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v7, Lkotlin/jvm/internal/B;

    .line 324
    .line 325
    iget-object v11, v4, LT4/S;->e:Ljava/lang/Object;

    .line 326
    .line 327
    check-cast v11, Lkotlin/jvm/internal/F;

    .line 328
    .line 329
    iget-object v12, v4, LT4/S;->d:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v12, Lkotlin/jvm/internal/D;

    .line 332
    .line 333
    iget-object v13, v4, LT4/S;->c:LT4/y;

    .line 334
    .line 335
    iget-object v14, v4, LT4/S;->b:LT4/D;

    .line 336
    .line 337
    iget-object v15, v4, LT4/S;->a:Landroidx/paging/H;

    .line 338
    .line 339
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    :cond_2
    move-object/from16 v19, v1

    .line 343
    .line 344
    move-object v1, v0

    .line 345
    move-object/from16 v0, v19

    .line 346
    .line 347
    goto/16 :goto_13

    .line 348
    .line 349
    :pswitch_7
    iget-object v0, v4, LT4/S;->g:Ljava/lang/Object;

    .line 350
    .line 351
    check-cast v0, Landroidx/paging/b0$a;

    .line 352
    .line 353
    iget-object v1, v4, LT4/S;->f:Ljava/lang/Object;

    .line 354
    .line 355
    check-cast v1, Lkotlin/jvm/internal/B;

    .line 356
    .line 357
    iget-object v3, v4, LT4/S;->e:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v3, Lkotlin/jvm/internal/F;

    .line 360
    .line 361
    iget-object v6, v4, LT4/S;->d:Ljava/lang/Object;

    .line 362
    .line 363
    check-cast v6, Lkotlin/jvm/internal/D;

    .line 364
    .line 365
    iget-object v7, v4, LT4/S;->c:LT4/y;

    .line 366
    .line 367
    iget-object v11, v4, LT4/S;->b:LT4/D;

    .line 368
    .line 369
    iget-object v12, v4, LT4/S;->a:Landroidx/paging/H;

    .line 370
    .line 371
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    move-object v13, v7

    .line 375
    move-object v14, v11

    .line 376
    move-object v15, v12

    .line 377
    move-object v7, v1

    .line 378
    move-object v11, v3

    .line 379
    move-object v12, v6

    .line 380
    :goto_3
    move-object v6, v0

    .line 381
    goto/16 :goto_11

    .line 382
    .line 383
    :pswitch_8
    iget-object v0, v4, LT4/S;->h:Ljava/lang/Object;

    .line 384
    .line 385
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 386
    .line 387
    iget-object v1, v4, LT4/S;->g:Ljava/lang/Object;

    .line 388
    .line 389
    iget-object v3, v4, LT4/S;->f:Ljava/lang/Object;

    .line 390
    .line 391
    check-cast v3, LZj/a;

    .line 392
    .line 393
    iget-object v6, v4, LT4/S;->e:Ljava/lang/Object;

    .line 394
    .line 395
    check-cast v6, Lkotlin/jvm/internal/F;

    .line 396
    .line 397
    iget-object v7, v4, LT4/S;->d:Ljava/lang/Object;

    .line 398
    .line 399
    check-cast v7, Lkotlin/jvm/internal/D;

    .line 400
    .line 401
    iget-object v11, v4, LT4/S;->c:LT4/y;

    .line 402
    .line 403
    iget-object v12, v4, LT4/S;->b:LT4/D;

    .line 404
    .line 405
    iget-object v13, v4, LT4/S;->a:Landroidx/paging/H;

    .line 406
    .line 407
    :try_start_4
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 408
    .line 409
    .line 410
    goto/16 :goto_b

    .line 411
    .line 412
    :catchall_4
    move-exception v0

    .line 413
    :goto_4
    const/4 v2, 0x0

    .line 414
    goto/16 :goto_27

    .line 415
    .line 416
    :pswitch_9
    iget-object v0, v4, LT4/S;->h:Ljava/lang/Object;

    .line 417
    .line 418
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 419
    .line 420
    iget-object v1, v4, LT4/S;->g:Ljava/lang/Object;

    .line 421
    .line 422
    check-cast v1, LZj/a;

    .line 423
    .line 424
    iget-object v3, v4, LT4/S;->f:Ljava/lang/Object;

    .line 425
    .line 426
    check-cast v3, Landroidx/paging/N$a;

    .line 427
    .line 428
    iget-object v6, v4, LT4/S;->e:Ljava/lang/Object;

    .line 429
    .line 430
    check-cast v6, Lkotlin/jvm/internal/F;

    .line 431
    .line 432
    iget-object v7, v4, LT4/S;->d:Ljava/lang/Object;

    .line 433
    .line 434
    check-cast v7, Lkotlin/jvm/internal/D;

    .line 435
    .line 436
    iget-object v11, v4, LT4/S;->c:LT4/y;

    .line 437
    .line 438
    iget-object v12, v4, LT4/S;->b:LT4/D;

    .line 439
    .line 440
    iget-object v13, v4, LT4/S;->a:Landroidx/paging/H;

    .line 441
    .line 442
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 443
    .line 444
    .line 445
    goto/16 :goto_a

    .line 446
    .line 447
    :pswitch_a
    iget-object v0, v4, LT4/S;->f:Ljava/lang/Object;

    .line 448
    .line 449
    check-cast v0, LZj/a;

    .line 450
    .line 451
    iget-object v1, v4, LT4/S;->e:Ljava/lang/Object;

    .line 452
    .line 453
    check-cast v1, Landroidx/paging/N$a;

    .line 454
    .line 455
    iget-object v3, v4, LT4/S;->d:Ljava/lang/Object;

    .line 456
    .line 457
    check-cast v3, Lkotlin/jvm/internal/D;

    .line 458
    .line 459
    iget-object v6, v4, LT4/S;->c:LT4/y;

    .line 460
    .line 461
    iget-object v7, v4, LT4/S;->b:LT4/D;

    .line 462
    .line 463
    iget-object v11, v4, LT4/S;->a:Landroidx/paging/H;

    .line 464
    .line 465
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 466
    .line 467
    .line 468
    move-object v2, v3

    .line 469
    move-object v3, v1

    .line 470
    move-object v1, v7

    .line 471
    move-object v7, v2

    .line 472
    move-object v2, v0

    .line 473
    move-object v0, v11

    .line 474
    goto :goto_5

    .line 475
    :pswitch_b
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 476
    .line 477
    .line 478
    sget-object v2, LT4/D;->REFRESH:LT4/D;

    .line 479
    .line 480
    if-eq v1, v2, :cond_27

    .line 481
    .line 482
    new-instance v3, Lkotlin/jvm/internal/D;

    .line 483
    .line 484
    invoke-direct {v3}, Lkotlin/jvm/internal/D;-><init>()V

    .line 485
    .line 486
    .line 487
    iget-object v2, v0, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 488
    .line 489
    iget-object v6, v2, Landroidx/paging/N$a;->a:LZj/c;

    .line 490
    .line 491
    iput-object v0, v4, LT4/S;->a:Landroidx/paging/H;

    .line 492
    .line 493
    iput-object v1, v4, LT4/S;->b:LT4/D;

    .line 494
    .line 495
    move-object/from16 v7, p2

    .line 496
    .line 497
    iput-object v7, v4, LT4/S;->c:LT4/y;

    .line 498
    .line 499
    iput-object v3, v4, LT4/S;->d:Ljava/lang/Object;

    .line 500
    .line 501
    iput-object v2, v4, LT4/S;->e:Ljava/lang/Object;

    .line 502
    .line 503
    iput-object v6, v4, LT4/S;->f:Ljava/lang/Object;

    .line 504
    .line 505
    const/4 v11, 0x1

    .line 506
    iput v11, v4, LT4/S;->H:I

    .line 507
    .line 508
    invoke-virtual {v6, v4}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v11

    .line 512
    if-ne v11, v5, :cond_3

    .line 513
    .line 514
    goto/16 :goto_23

    .line 515
    .line 516
    :cond_3
    move-object/from16 v19, v3

    .line 517
    .line 518
    move-object v3, v2

    .line 519
    move-object v2, v6

    .line 520
    move-object v6, v7

    .line 521
    move-object/from16 v7, v19

    .line 522
    .line 523
    :goto_5
    :try_start_5
    iget-object v3, v3, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 524
    .line 525
    sget-object v11, Landroidx/paging/H$a;->a:[I

    .line 526
    .line 527
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 528
    .line 529
    .line 530
    move-result v12

    .line 531
    aget v11, v11, v12

    .line 532
    .line 533
    const/4 v12, 0x1

    .line 534
    if-eq v11, v12, :cond_26

    .line 535
    .line 536
    const/4 v13, 0x2

    .line 537
    if-eq v11, v13, :cond_6

    .line 538
    .line 539
    const/4 v13, 0x3

    .line 540
    if-eq v11, v13, :cond_4

    .line 541
    .line 542
    goto/16 :goto_9

    .line 543
    .line 544
    :cond_4
    iget v11, v3, Landroidx/paging/N;->d:I

    .line 545
    .line 546
    iget-object v13, v6, LT4/y;->b:Landroidx/paging/o0;

    .line 547
    .line 548
    iget v13, v13, Landroidx/paging/o0;->d:I

    .line 549
    .line 550
    add-int/2addr v11, v13

    .line 551
    add-int/2addr v11, v12

    .line 552
    if-gez v11, :cond_5

    .line 553
    .line 554
    iget v12, v7, Lkotlin/jvm/internal/D;->a:I

    .line 555
    .line 556
    iget-object v13, v0, Landroidx/paging/H;->c:LT4/b0;

    .line 557
    .line 558
    iget v13, v13, LT4/b0;->a:I

    .line 559
    .line 560
    neg-int v11, v11

    .line 561
    mul-int/2addr v13, v11

    .line 562
    add-int/2addr v13, v12

    .line 563
    iput v13, v7, Lkotlin/jvm/internal/D;->a:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 564
    .line 565
    const/4 v11, 0x0

    .line 566
    goto :goto_6

    .line 567
    :catchall_5
    move-exception v0

    .line 568
    const/4 v3, 0x0

    .line 569
    goto/16 :goto_28

    .line 570
    .line 571
    :cond_5
    :goto_6
    iget-object v3, v3, Landroidx/paging/N;->c:Ljava/util/ArrayList;

    .line 572
    .line 573
    :try_start_6
    invoke-static {v3}, Lbi/o;->s(Ljava/util/List;)I

    .line 574
    .line 575
    .line 576
    move-result v12

    .line 577
    if-gt v11, v12, :cond_8

    .line 578
    .line 579
    :goto_7
    iget v13, v7, Lkotlin/jvm/internal/D;->a:I

    .line 580
    .line 581
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v14

    .line 585
    check-cast v14, Landroidx/paging/b0$b$b;

    .line 586
    .line 587
    iget-object v14, v14, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 588
    .line 589
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 590
    .line 591
    .line 592
    move-result v14

    .line 593
    add-int/2addr v13, v14

    .line 594
    iput v13, v7, Lkotlin/jvm/internal/D;->a:I

    .line 595
    .line 596
    if-eq v11, v12, :cond_8

    .line 597
    .line 598
    const/16 v17, 0x1

    .line 599
    .line 600
    add-int/lit8 v11, v11, 0x1

    .line 601
    .line 602
    goto :goto_7

    .line 603
    :cond_6
    iget v11, v3, Landroidx/paging/N;->d:I

    .line 604
    .line 605
    iget-object v12, v6, LT4/y;->b:Landroidx/paging/o0;

    .line 606
    .line 607
    iget v12, v12, Landroidx/paging/o0;->c:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 608
    .line 609
    add-int/2addr v11, v12

    .line 610
    const/16 v17, 0x1

    .line 611
    .line 612
    add-int/lit8 v11, v11, -0x1

    .line 613
    .line 614
    iget-object v3, v3, Landroidx/paging/N;->c:Ljava/util/ArrayList;

    .line 615
    .line 616
    :try_start_7
    invoke-static {v3}, Lbi/o;->s(Ljava/util/List;)I

    .line 617
    .line 618
    .line 619
    move-result v12

    .line 620
    if-le v11, v12, :cond_7

    .line 621
    .line 622
    iget v12, v7, Lkotlin/jvm/internal/D;->a:I

    .line 623
    .line 624
    iget-object v13, v0, Landroidx/paging/H;->c:LT4/b0;

    .line 625
    .line 626
    iget v13, v13, LT4/b0;->a:I

    .line 627
    .line 628
    invoke-static {v3}, Lbi/o;->s(Ljava/util/List;)I

    .line 629
    .line 630
    .line 631
    move-result v14

    .line 632
    sub-int/2addr v11, v14

    .line 633
    mul-int/2addr v11, v13

    .line 634
    add-int/2addr v11, v12

    .line 635
    iput v11, v7, Lkotlin/jvm/internal/D;->a:I

    .line 636
    .line 637
    invoke-static {v3}, Lbi/o;->s(Ljava/util/List;)I

    .line 638
    .line 639
    .line 640
    move-result v11

    .line 641
    :cond_7
    if-ltz v11, :cond_8

    .line 642
    .line 643
    const/4 v12, 0x0

    .line 644
    :goto_8
    iget v13, v7, Lkotlin/jvm/internal/D;->a:I

    .line 645
    .line 646
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v14

    .line 650
    check-cast v14, Landroidx/paging/b0$b$b;

    .line 651
    .line 652
    iget-object v14, v14, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 653
    .line 654
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 655
    .line 656
    .line 657
    move-result v14

    .line 658
    add-int/2addr v13, v14

    .line 659
    iput v13, v7, Lkotlin/jvm/internal/D;->a:I

    .line 660
    .line 661
    if-eq v12, v11, :cond_8

    .line 662
    .line 663
    const/16 v17, 0x1

    .line 664
    .line 665
    add-int/lit8 v12, v12, 0x1

    .line 666
    .line 667
    goto :goto_8

    .line 668
    :cond_8
    :goto_9
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 669
    .line 670
    const/4 v3, 0x0

    .line 671
    invoke-interface {v2, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 672
    .line 673
    .line 674
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 675
    .line 676
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 677
    .line 678
    .line 679
    iget-object v3, v0, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 680
    .line 681
    iget-object v11, v3, Landroidx/paging/N$a;->a:LZj/c;

    .line 682
    .line 683
    iput-object v0, v4, LT4/S;->a:Landroidx/paging/H;

    .line 684
    .line 685
    iput-object v1, v4, LT4/S;->b:LT4/D;

    .line 686
    .line 687
    iput-object v6, v4, LT4/S;->c:LT4/y;

    .line 688
    .line 689
    iput-object v7, v4, LT4/S;->d:Ljava/lang/Object;

    .line 690
    .line 691
    iput-object v2, v4, LT4/S;->e:Ljava/lang/Object;

    .line 692
    .line 693
    iput-object v3, v4, LT4/S;->f:Ljava/lang/Object;

    .line 694
    .line 695
    iput-object v11, v4, LT4/S;->g:Ljava/lang/Object;

    .line 696
    .line 697
    iput-object v2, v4, LT4/S;->h:Ljava/lang/Object;

    .line 698
    .line 699
    const/4 v13, 0x2

    .line 700
    iput v13, v4, LT4/S;->H:I

    .line 701
    .line 702
    invoke-virtual {v11, v4}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v12

    .line 706
    if-ne v12, v5, :cond_9

    .line 707
    .line 708
    goto/16 :goto_23

    .line 709
    .line 710
    :cond_9
    move-object v13, v0

    .line 711
    move-object v12, v1

    .line 712
    move-object v0, v2

    .line 713
    move-object v1, v11

    .line 714
    move-object v11, v6

    .line 715
    move-object v6, v0

    .line 716
    :goto_a
    :try_start_8
    iget-object v2, v3, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 717
    .line 718
    iget v3, v11, LT4/y;->a:I

    .line 719
    .line 720
    iget-object v14, v11, LT4/y;->b:Landroidx/paging/o0;

    .line 721
    .line 722
    invoke-virtual {v14, v12}, Landroidx/paging/o0;->a(LT4/D;)I

    .line 723
    .line 724
    .line 725
    move-result v14

    .line 726
    iget v15, v7, Lkotlin/jvm/internal/D;->a:I

    .line 727
    .line 728
    add-int/2addr v14, v15

    .line 729
    invoke-virtual {v13, v2, v12, v3, v14}, Landroidx/paging/H;->i(Landroidx/paging/N;LT4/D;II)Ljava/lang/Object;

    .line 730
    .line 731
    .line 732
    move-result-object v3

    .line 733
    if-eqz v3, :cond_b

    .line 734
    .line 735
    iput-object v13, v4, LT4/S;->a:Landroidx/paging/H;

    .line 736
    .line 737
    iput-object v12, v4, LT4/S;->b:LT4/D;

    .line 738
    .line 739
    iput-object v11, v4, LT4/S;->c:LT4/y;

    .line 740
    .line 741
    iput-object v7, v4, LT4/S;->d:Ljava/lang/Object;

    .line 742
    .line 743
    iput-object v6, v4, LT4/S;->e:Ljava/lang/Object;

    .line 744
    .line 745
    iput-object v1, v4, LT4/S;->f:Ljava/lang/Object;

    .line 746
    .line 747
    iput-object v3, v4, LT4/S;->g:Ljava/lang/Object;

    .line 748
    .line 749
    iput-object v0, v4, LT4/S;->h:Ljava/lang/Object;

    .line 750
    .line 751
    const/4 v14, 0x3

    .line 752
    iput v14, v4, LT4/S;->H:I

    .line 753
    .line 754
    invoke-virtual {v13, v2, v12, v4}, Landroidx/paging/H;->j(Landroidx/paging/N;LT4/D;Lgi/c;)Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    move-result-object v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 758
    if-ne v2, v5, :cond_a

    .line 759
    .line 760
    goto/16 :goto_23

    .line 761
    .line 762
    :cond_a
    move-object/from16 v19, v3

    .line 763
    .line 764
    move-object v3, v1

    .line 765
    move-object/from16 v1, v19

    .line 766
    .line 767
    :goto_b
    move-object v2, v13

    .line 768
    move-object v13, v11

    .line 769
    move-object v11, v12

    .line 770
    move-object v12, v2

    .line 771
    move-object v2, v1

    .line 772
    move-object v1, v3

    .line 773
    :goto_c
    move-object v14, v6

    .line 774
    move-object v15, v7

    .line 775
    const/4 v3, 0x0

    .line 776
    goto :goto_e

    .line 777
    :goto_d
    move-object v3, v1

    .line 778
    goto/16 :goto_4

    .line 779
    .line 780
    :catchall_6
    move-exception v0

    .line 781
    goto :goto_d

    .line 782
    :cond_b
    move-object v2, v13

    .line 783
    move-object v13, v11

    .line 784
    move-object v11, v12

    .line 785
    move-object v12, v2

    .line 786
    const/4 v2, 0x0

    .line 787
    goto :goto_c

    .line 788
    :goto_e
    invoke-interface {v1, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 789
    .line 790
    .line 791
    iput-object v2, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 792
    .line 793
    new-instance v6, Lkotlin/jvm/internal/B;

    .line 794
    .line 795
    invoke-direct {v6}, Lkotlin/jvm/internal/B;-><init>()V

    .line 796
    .line 797
    .line 798
    :goto_f
    iget-object v0, v14, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 799
    .line 800
    if-eqz v0, :cond_25

    .line 801
    .line 802
    invoke-virtual {v12, v11, v0}, Landroidx/paging/H;->g(LT4/D;Ljava/lang/Object;)Landroidx/paging/b0$a;

    .line 803
    .line 804
    .line 805
    move-result-object v0

    .line 806
    sget-object v1, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 807
    .line 808
    if-eqz v1, :cond_c

    .line 809
    .line 810
    const/4 v1, 0x3

    .line 811
    invoke-static {v10, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 812
    .line 813
    .line 814
    move-result v2

    .line 815
    if-eqz v2, :cond_c

    .line 816
    .line 817
    const/4 v1, 0x1

    .line 818
    goto :goto_10

    .line 819
    :cond_c
    const/4 v1, 0x0

    .line 820
    :goto_10
    iget-object v2, v12, Landroidx/paging/H;->b:Landroidx/paging/b0;

    .line 821
    .line 822
    if-eqz v1, :cond_d

    .line 823
    .line 824
    new-instance v1, Ljava/lang/StringBuilder;

    .line 825
    .line 826
    const-string v3, "Start "

    .line 827
    .line 828
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 829
    .line 830
    .line 831
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 832
    .line 833
    .line 834
    const-string v3, " with loadKey "

    .line 835
    .line 836
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 837
    .line 838
    .line 839
    iget-object v3, v14, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 840
    .line 841
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 842
    .line 843
    .line 844
    const-string v3, " on "

    .line 845
    .line 846
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 847
    .line 848
    .line 849
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 850
    .line 851
    .line 852
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 853
    .line 854
    .line 855
    move-result-object v1

    .line 856
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    :cond_d
    iput-object v12, v4, LT4/S;->a:Landroidx/paging/H;

    .line 860
    .line 861
    iput-object v11, v4, LT4/S;->b:LT4/D;

    .line 862
    .line 863
    iput-object v13, v4, LT4/S;->c:LT4/y;

    .line 864
    .line 865
    iput-object v15, v4, LT4/S;->d:Ljava/lang/Object;

    .line 866
    .line 867
    iput-object v14, v4, LT4/S;->e:Ljava/lang/Object;

    .line 868
    .line 869
    iput-object v6, v4, LT4/S;->f:Ljava/lang/Object;

    .line 870
    .line 871
    iput-object v0, v4, LT4/S;->g:Ljava/lang/Object;

    .line 872
    .line 873
    const/4 v3, 0x0

    .line 874
    iput-object v3, v4, LT4/S;->h:Ljava/lang/Object;

    .line 875
    .line 876
    iput-object v3, v4, LT4/S;->j:Ljava/lang/Object;

    .line 877
    .line 878
    const/4 v1, 0x4

    .line 879
    iput v1, v4, LT4/S;->H:I

    .line 880
    .line 881
    invoke-virtual {v2, v0, v4}, Landroidx/paging/b0;->d(Landroidx/paging/b0$a;Lgi/c;)Ljava/lang/Object;

    .line 882
    .line 883
    .line 884
    move-result-object v2

    .line 885
    if-ne v2, v5, :cond_e

    .line 886
    .line 887
    goto/16 :goto_23

    .line 888
    .line 889
    :cond_e
    move-object v7, v14

    .line 890
    move-object v14, v11

    .line 891
    move-object v11, v7

    .line 892
    move-object v7, v15

    .line 893
    move-object v15, v12

    .line 894
    move-object v12, v7

    .line 895
    move-object v7, v6

    .line 896
    goto/16 :goto_3

    .line 897
    .line 898
    :goto_11
    move-object v3, v2

    .line 899
    check-cast v3, Landroidx/paging/b0$b;

    .line 900
    .line 901
    instance-of v0, v3, Landroidx/paging/b0$b$b;

    .line 902
    .line 903
    if-eqz v0, :cond_19

    .line 904
    .line 905
    sget-object v0, Landroidx/paging/H$a;->a:[I

    .line 906
    .line 907
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 908
    .line 909
    .line 910
    move-result v1

    .line 911
    aget v0, v0, v1

    .line 912
    .line 913
    const/4 v1, 0x2

    .line 914
    if-eq v0, v1, :cond_10

    .line 915
    .line 916
    const/4 v1, 0x3

    .line 917
    if-ne v0, v1, :cond_f

    .line 918
    .line 919
    move-object v0, v3

    .line 920
    check-cast v0, Landroidx/paging/b0$b$b;

    .line 921
    .line 922
    iget-object v0, v0, Landroidx/paging/b0$b$b;->c:Ljava/lang/Object;

    .line 923
    .line 924
    goto :goto_12

    .line 925
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 926
    .line 927
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 928
    .line 929
    .line 930
    throw v0

    .line 931
    :cond_10
    move-object v0, v3

    .line 932
    check-cast v0, Landroidx/paging/b0$b$b;

    .line 933
    .line 934
    iget-object v0, v0, Landroidx/paging/b0$b$b;->b:Ljava/lang/Object;

    .line 935
    .line 936
    :goto_12
    iget-object v1, v15, Landroidx/paging/H;->b:Landroidx/paging/b0;

    .line 937
    .line 938
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 939
    .line 940
    .line 941
    iget-object v1, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 942
    .line 943
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 944
    .line 945
    .line 946
    move-result v0

    .line 947
    if-nez v0, :cond_17

    .line 948
    .line 949
    iget-object v1, v15, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 950
    .line 951
    iget-object v0, v1, Landroidx/paging/N$a;->a:LZj/c;

    .line 952
    .line 953
    iput-object v15, v4, LT4/S;->a:Landroidx/paging/H;

    .line 954
    .line 955
    iput-object v14, v4, LT4/S;->b:LT4/D;

    .line 956
    .line 957
    iput-object v13, v4, LT4/S;->c:LT4/y;

    .line 958
    .line 959
    iput-object v12, v4, LT4/S;->d:Ljava/lang/Object;

    .line 960
    .line 961
    iput-object v11, v4, LT4/S;->e:Ljava/lang/Object;

    .line 962
    .line 963
    iput-object v7, v4, LT4/S;->f:Ljava/lang/Object;

    .line 964
    .line 965
    iput-object v6, v4, LT4/S;->g:Ljava/lang/Object;

    .line 966
    .line 967
    iput-object v3, v4, LT4/S;->h:Ljava/lang/Object;

    .line 968
    .line 969
    iput-object v1, v4, LT4/S;->j:Ljava/lang/Object;

    .line 970
    .line 971
    iput-object v0, v4, LT4/S;->k:Ljava/lang/Object;

    .line 972
    .line 973
    const/4 v2, 0x5

    .line 974
    iput v2, v4, LT4/S;->H:I

    .line 975
    .line 976
    invoke-virtual {v0, v4}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 977
    .line 978
    .line 979
    move-result-object v2

    .line 980
    if-ne v2, v5, :cond_2

    .line 981
    .line 982
    goto/16 :goto_23

    .line 983
    .line 984
    :goto_13
    :try_start_9
    iget-object v0, v0, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 985
    .line 986
    iget v2, v13, LT4/y;->a:I

    .line 987
    .line 988
    move-object/from16 p0, v4

    .line 989
    .line 990
    move-object v4, v3

    .line 991
    check-cast v4, Landroidx/paging/b0$b$b;

    .line 992
    .line 993
    invoke-virtual {v0, v2, v14, v4}, Landroidx/paging/N;->e(ILT4/D;Landroidx/paging/b0$b$b;)Z

    .line 994
    .line 995
    .line 996
    move-result v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 997
    const/4 v2, 0x0

    .line 998
    invoke-interface {v1, v2}, LZj/a;->b(Ljava/lang/Object;)V

    .line 999
    .line 1000
    .line 1001
    if-nez v0, :cond_11

    .line 1002
    .line 1003
    sget-object v0, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 1004
    .line 1005
    if-eqz v0, :cond_25

    .line 1006
    .line 1007
    const/4 v13, 0x2

    .line 1008
    invoke-static {v10, v13}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1009
    .line 1010
    .line 1011
    move-result v0

    .line 1012
    if-eqz v0, :cond_25

    .line 1013
    .line 1014
    iget-object v0, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1015
    .line 1016
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1017
    .line 1018
    .line 1019
    invoke-static {v14, v0, v2}, Landroidx/paging/H;->h(LT4/D;Ljava/lang/Object;Landroidx/paging/b0$b;)Ljava/lang/String;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v0

    .line 1023
    invoke-static {v0, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1024
    .line 1025
    .line 1026
    goto/16 :goto_26

    .line 1027
    .line 1028
    :cond_11
    sget-object v0, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 1029
    .line 1030
    if-eqz v0, :cond_12

    .line 1031
    .line 1032
    const/4 v0, 0x3

    .line 1033
    invoke-static {v10, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1034
    .line 1035
    .line 1036
    move-result v1

    .line 1037
    if-eqz v1, :cond_13

    .line 1038
    .line 1039
    iget-object v1, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1040
    .line 1041
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1042
    .line 1043
    .line 1044
    invoke-static {v14, v1, v3}, Landroidx/paging/H;->h(LT4/D;Ljava/lang/Object;Landroidx/paging/b0$b;)Ljava/lang/String;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v1

    .line 1048
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1049
    .line 1050
    .line 1051
    goto :goto_14

    .line 1052
    :cond_12
    const/4 v0, 0x3

    .line 1053
    :cond_13
    :goto_14
    iget v1, v12, Lkotlin/jvm/internal/D;->a:I

    .line 1054
    .line 1055
    move-object v2, v3

    .line 1056
    check-cast v2, Landroidx/paging/b0$b$b;

    .line 1057
    .line 1058
    iget-object v4, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 1059
    .line 1060
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1061
    .line 1062
    .line 1063
    move-result v4

    .line 1064
    add-int/2addr v4, v1

    .line 1065
    iput v4, v12, Lkotlin/jvm/internal/D;->a:I

    .line 1066
    .line 1067
    sget-object v1, LT4/D;->PREPEND:LT4/D;

    .line 1068
    .line 1069
    if-ne v14, v1, :cond_15

    .line 1070
    .line 1071
    iget-object v1, v2, Landroidx/paging/b0$b$b;->b:Ljava/lang/Object;

    .line 1072
    .line 1073
    if-eqz v1, :cond_14

    .line 1074
    .line 1075
    goto :goto_16

    .line 1076
    :cond_14
    :goto_15
    const/4 v2, 0x1

    .line 1077
    goto :goto_17

    .line 1078
    :cond_15
    :goto_16
    sget-object v1, LT4/D;->APPEND:LT4/D;

    .line 1079
    .line 1080
    if-ne v14, v1, :cond_16

    .line 1081
    .line 1082
    iget-object v1, v2, Landroidx/paging/b0$b$b;->c:Ljava/lang/Object;

    .line 1083
    .line 1084
    if-nez v1, :cond_16

    .line 1085
    .line 1086
    goto :goto_15

    .line 1087
    :goto_17
    iput-boolean v2, v7, Lkotlin/jvm/internal/B;->a:Z

    .line 1088
    .line 1089
    goto :goto_18

    .line 1090
    :cond_16
    const/4 v2, 0x1

    .line 1091
    :goto_18
    move-object/from16 v4, p0

    .line 1092
    .line 1093
    goto/16 :goto_1d

    .line 1094
    .line 1095
    :catchall_7
    move-exception v0

    .line 1096
    const/4 v3, 0x0

    .line 1097
    invoke-interface {v1, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1098
    .line 1099
    .line 1100
    throw v0

    .line 1101
    :cond_17
    sget-object v0, LT4/D;->PREPEND:LT4/D;

    .line 1102
    .line 1103
    if-ne v14, v0, :cond_18

    .line 1104
    .line 1105
    const-string v0, "prevKey"

    .line 1106
    .line 1107
    goto :goto_19

    .line 1108
    :cond_18
    const-string v0, "nextKey"

    .line 1109
    .line 1110
    :goto_19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1111
    .line 1112
    const-string v2, "The same value, "

    .line 1113
    .line 1114
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1115
    .line 1116
    .line 1117
    iget-object v2, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1118
    .line 1119
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1120
    .line 1121
    .line 1122
    const-string v2, ", was passed as the "

    .line 1123
    .line 1124
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1125
    .line 1126
    .line 1127
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1128
    .line 1129
    .line 1130
    const-string v0, " in two\n                            | sequential Pages loaded from a PagingSource. Re-using load keys in\n                            | PagingSource is often an error, and must be explicitly enabled by\n                            | overriding PagingSource.keyReuseSupported.\n                            "

    .line 1131
    .line 1132
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1133
    .line 1134
    .line 1135
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v0

    .line 1139
    invoke-static {v0}, LGj/s;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v0

    .line 1143
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1144
    .line 1145
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v0

    .line 1149
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1150
    .line 1151
    .line 1152
    throw v1

    .line 1153
    :cond_19
    const/4 v0, 0x3

    .line 1154
    const/4 v2, 0x1

    .line 1155
    instance-of v1, v3, Landroidx/paging/b0$b$a;

    .line 1156
    .line 1157
    if-eqz v1, :cond_1b

    .line 1158
    .line 1159
    sget-object v0, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 1160
    .line 1161
    if-eqz v0, :cond_1a

    .line 1162
    .line 1163
    const/4 v1, 0x2

    .line 1164
    invoke-static {v10, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1165
    .line 1166
    .line 1167
    move-result v0

    .line 1168
    if-eqz v0, :cond_1a

    .line 1169
    .line 1170
    iget-object v0, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1171
    .line 1172
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1173
    .line 1174
    .line 1175
    invoke-static {v14, v0, v3}, Landroidx/paging/H;->h(LT4/D;Ljava/lang/Object;Landroidx/paging/b0$b;)Ljava/lang/String;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v0

    .line 1179
    invoke-static {v0, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1180
    .line 1181
    .line 1182
    :cond_1a
    iget-object v1, v15, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 1183
    .line 1184
    iget-object v0, v1, Landroidx/paging/N$a;->a:LZj/c;

    .line 1185
    .line 1186
    iput-object v15, v4, LT4/S;->a:Landroidx/paging/H;

    .line 1187
    .line 1188
    iput-object v14, v4, LT4/S;->b:LT4/D;

    .line 1189
    .line 1190
    iput-object v13, v4, LT4/S;->c:LT4/y;

    .line 1191
    .line 1192
    iput-object v3, v4, LT4/S;->d:Ljava/lang/Object;

    .line 1193
    .line 1194
    iput-object v1, v4, LT4/S;->e:Ljava/lang/Object;

    .line 1195
    .line 1196
    iput-object v0, v4, LT4/S;->f:Ljava/lang/Object;

    .line 1197
    .line 1198
    const/4 v2, 0x0

    .line 1199
    iput-object v2, v4, LT4/S;->g:Ljava/lang/Object;

    .line 1200
    .line 1201
    const/4 v2, 0x6

    .line 1202
    iput v2, v4, LT4/S;->H:I

    .line 1203
    .line 1204
    invoke-virtual {v0, v4}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v2

    .line 1208
    if-ne v2, v5, :cond_1

    .line 1209
    .line 1210
    goto/16 :goto_23

    .line 1211
    .line 1212
    :goto_1a
    :try_start_a
    iget-object v0, v1, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 1213
    .line 1214
    check-cast v3, Landroidx/paging/b0$b$a;

    .line 1215
    .line 1216
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1217
    .line 1218
    .line 1219
    const-string v0, "error"

    .line 1220
    .line 1221
    const/4 v3, 0x0

    .line 1222
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1223
    .line 1224
    .line 1225
    throw v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    .line 1226
    :goto_1b
    move-object v1, v2

    .line 1227
    goto/16 :goto_2

    .line 1228
    .line 1229
    :catchall_8
    move-exception v0

    .line 1230
    goto :goto_1b

    .line 1231
    :goto_1c
    invoke-interface {v1, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1232
    .line 1233
    .line 1234
    throw v0

    .line 1235
    :cond_1b
    :goto_1d
    sget-object v1, Landroidx/paging/H$a;->a:[I

    .line 1236
    .line 1237
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 1238
    .line 1239
    .line 1240
    move-result v16

    .line 1241
    aget v1, v1, v16

    .line 1242
    .line 1243
    const/4 v0, 0x2

    .line 1244
    if-ne v1, v0, :cond_1c

    .line 1245
    .line 1246
    sget-object v1, LT4/D;->APPEND:LT4/D;

    .line 1247
    .line 1248
    goto :goto_1e

    .line 1249
    :cond_1c
    sget-object v1, LT4/D;->PREPEND:LT4/D;

    .line 1250
    .line 1251
    :goto_1e
    iget-object v0, v15, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 1252
    .line 1253
    iget-object v2, v0, Landroidx/paging/N$a;->a:LZj/c;

    .line 1254
    .line 1255
    iput-object v15, v4, LT4/S;->a:Landroidx/paging/H;

    .line 1256
    .line 1257
    iput-object v14, v4, LT4/S;->b:LT4/D;

    .line 1258
    .line 1259
    iput-object v13, v4, LT4/S;->c:LT4/y;

    .line 1260
    .line 1261
    iput-object v12, v4, LT4/S;->d:Ljava/lang/Object;

    .line 1262
    .line 1263
    iput-object v11, v4, LT4/S;->e:Ljava/lang/Object;

    .line 1264
    .line 1265
    iput-object v7, v4, LT4/S;->f:Ljava/lang/Object;

    .line 1266
    .line 1267
    iput-object v6, v4, LT4/S;->g:Ljava/lang/Object;

    .line 1268
    .line 1269
    iput-object v3, v4, LT4/S;->h:Ljava/lang/Object;

    .line 1270
    .line 1271
    iput-object v1, v4, LT4/S;->j:Ljava/lang/Object;

    .line 1272
    .line 1273
    iput-object v0, v4, LT4/S;->k:Ljava/lang/Object;

    .line 1274
    .line 1275
    iput-object v2, v4, LT4/S;->l:LZj/c;

    .line 1276
    .line 1277
    move-object/from16 p0, v0

    .line 1278
    .line 1279
    const/16 v0, 0x8

    .line 1280
    .line 1281
    iput v0, v4, LT4/S;->H:I

    .line 1282
    .line 1283
    invoke-virtual {v2, v4}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v0

    .line 1287
    if-ne v0, v5, :cond_1d

    .line 1288
    .line 1289
    goto/16 :goto_23

    .line 1290
    .line 1291
    :cond_1d
    move-object v0, v14

    .line 1292
    move-object v14, v13

    .line 1293
    move-object v13, v12

    .line 1294
    move-object v12, v11

    .line 1295
    move-object v11, v7

    .line 1296
    move-object v7, v6

    .line 1297
    move-object v6, v3

    .line 1298
    move-object v3, v1

    .line 1299
    move-object/from16 v1, p0

    .line 1300
    .line 1301
    :goto_1f
    :try_start_b
    iget-object v1, v1, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 1302
    .line 1303
    move-object/from16 v18, v9

    .line 1304
    .line 1305
    iget-object v9, v14, LT4/y;->b:Landroidx/paging/o0;

    .line 1306
    .line 1307
    invoke-virtual {v1, v3, v9}, Landroidx/paging/N;->c(LT4/D;Landroidx/paging/o0;)Landroidx/paging/C$a;

    .line 1308
    .line 1309
    .line 1310
    move-result-object v3

    .line 1311
    if-eqz v3, :cond_1f

    .line 1312
    .line 1313
    invoke-virtual {v1, v3}, Landroidx/paging/N;->b(Landroidx/paging/C$a;)V

    .line 1314
    .line 1315
    .line 1316
    iget-object v9, v15, Landroidx/paging/H;->g:LPj/c;

    .line 1317
    .line 1318
    iput-object v15, v4, LT4/S;->a:Landroidx/paging/H;

    .line 1319
    .line 1320
    iput-object v0, v4, LT4/S;->b:LT4/D;

    .line 1321
    .line 1322
    iput-object v14, v4, LT4/S;->c:LT4/y;

    .line 1323
    .line 1324
    iput-object v13, v4, LT4/S;->d:Ljava/lang/Object;

    .line 1325
    .line 1326
    iput-object v12, v4, LT4/S;->e:Ljava/lang/Object;

    .line 1327
    .line 1328
    iput-object v11, v4, LT4/S;->f:Ljava/lang/Object;

    .line 1329
    .line 1330
    iput-object v7, v4, LT4/S;->g:Ljava/lang/Object;

    .line 1331
    .line 1332
    iput-object v6, v4, LT4/S;->h:Ljava/lang/Object;

    .line 1333
    .line 1334
    iput-object v2, v4, LT4/S;->j:Ljava/lang/Object;

    .line 1335
    .line 1336
    iput-object v1, v4, LT4/S;->k:Ljava/lang/Object;

    .line 1337
    .line 1338
    move-object/from16 p0, v1

    .line 1339
    .line 1340
    const/4 v1, 0x0

    .line 1341
    iput-object v1, v4, LT4/S;->l:LZj/c;

    .line 1342
    .line 1343
    const/16 v1, 0x9

    .line 1344
    .line 1345
    iput v1, v4, LT4/S;->H:I

    .line 1346
    .line 1347
    invoke-interface {v9, v3, v4}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_9

    .line 1351
    if-ne v1, v5, :cond_1e

    .line 1352
    .line 1353
    goto/16 :goto_23

    .line 1354
    .line 1355
    :cond_1e
    move-object v1, v2

    .line 1356
    move-object v3, v6

    .line 1357
    move-object v6, v7

    .line 1358
    move-object v7, v15

    .line 1359
    move-object v15, v0

    .line 1360
    move-object/from16 v0, p0

    .line 1361
    .line 1362
    :goto_20
    :try_start_c
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 1363
    .line 1364
    move-object v2, v1

    .line 1365
    move-object v1, v0

    .line 1366
    move-object v0, v15

    .line 1367
    move-object v15, v7

    .line 1368
    goto :goto_21

    .line 1369
    :catchall_9
    move-exception v0

    .line 1370
    move-object v1, v2

    .line 1371
    goto/16 :goto_1

    .line 1372
    .line 1373
    :cond_1f
    move-object/from16 p0, v1

    .line 1374
    .line 1375
    move-object v3, v6

    .line 1376
    move-object v6, v7

    .line 1377
    :goto_21
    :try_start_d
    iget v7, v14, LT4/y;->a:I

    .line 1378
    .line 1379
    iget-object v9, v14, LT4/y;->b:Landroidx/paging/o0;

    .line 1380
    .line 1381
    invoke-virtual {v9, v0}, Landroidx/paging/o0;->a(LT4/D;)I

    .line 1382
    .line 1383
    .line 1384
    move-result v9

    .line 1385
    move/from16 p0, v9

    .line 1386
    .line 1387
    iget v9, v13, Lkotlin/jvm/internal/D;->a:I

    .line 1388
    .line 1389
    add-int v9, p0, v9

    .line 1390
    .line 1391
    invoke-virtual {v15, v1, v0, v7, v9}, Landroidx/paging/H;->i(Landroidx/paging/N;LT4/D;II)Ljava/lang/Object;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v7
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    .line 1395
    iget-object v9, v1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 1396
    .line 1397
    :try_start_e
    iput-object v7, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1398
    .line 1399
    if-nez v7, :cond_21

    .line 1400
    .line 1401
    invoke-virtual {v9, v0}, Landroidx/paging/B;->a(LT4/D;)Landroidx/paging/x;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v7

    .line 1405
    instance-of v7, v7, Landroidx/paging/x$a;

    .line 1406
    .line 1407
    if-nez v7, :cond_21

    .line 1408
    .line 1409
    iget-boolean v7, v11, Lkotlin/jvm/internal/B;->a:Z

    .line 1410
    .line 1411
    if-eqz v7, :cond_20

    .line 1412
    .line 1413
    sget-object v7, Landroidx/paging/x$c;->b:Landroidx/paging/x$c;

    .line 1414
    .line 1415
    goto :goto_22

    .line 1416
    :cond_20
    sget-object v7, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 1417
    .line 1418
    :goto_22
    invoke-virtual {v9, v0, v7}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V

    .line 1419
    .line 1420
    .line 1421
    :cond_21
    move-object v7, v3

    .line 1422
    check-cast v7, Landroidx/paging/b0$b$b;

    .line 1423
    .line 1424
    invoke-virtual {v1, v0, v7}, Landroidx/paging/N;->f(LT4/D;Landroidx/paging/b0$b$b;)Landroidx/paging/C$b;

    .line 1425
    .line 1426
    .line 1427
    move-result-object v1

    .line 1428
    iget-object v7, v15, Landroidx/paging/H;->g:LPj/c;

    .line 1429
    .line 1430
    iput-object v15, v4, LT4/S;->a:Landroidx/paging/H;

    .line 1431
    .line 1432
    iput-object v0, v4, LT4/S;->b:LT4/D;

    .line 1433
    .line 1434
    iput-object v14, v4, LT4/S;->c:LT4/y;

    .line 1435
    .line 1436
    iput-object v13, v4, LT4/S;->d:Ljava/lang/Object;

    .line 1437
    .line 1438
    iput-object v12, v4, LT4/S;->e:Ljava/lang/Object;

    .line 1439
    .line 1440
    iput-object v11, v4, LT4/S;->f:Ljava/lang/Object;

    .line 1441
    .line 1442
    iput-object v6, v4, LT4/S;->g:Ljava/lang/Object;

    .line 1443
    .line 1444
    iput-object v3, v4, LT4/S;->h:Ljava/lang/Object;

    .line 1445
    .line 1446
    iput-object v2, v4, LT4/S;->j:Ljava/lang/Object;

    .line 1447
    .line 1448
    const/4 v9, 0x0

    .line 1449
    iput-object v9, v4, LT4/S;->k:Ljava/lang/Object;

    .line 1450
    .line 1451
    iput-object v9, v4, LT4/S;->l:LZj/c;

    .line 1452
    .line 1453
    const/16 v9, 0xa

    .line 1454
    .line 1455
    iput v9, v4, LT4/S;->H:I

    .line 1456
    .line 1457
    invoke-interface {v7, v1, v4}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1458
    .line 1459
    .line 1460
    move-result-object v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 1461
    if-ne v1, v5, :cond_22

    .line 1462
    .line 1463
    :goto_23
    return-object v5

    .line 1464
    :cond_22
    move-object v1, v2

    .line 1465
    move-object v2, v13

    .line 1466
    move-object v13, v14

    .line 1467
    move-object v14, v12

    .line 1468
    move-object v12, v15

    .line 1469
    move-object v15, v0

    .line 1470
    move-object v0, v3

    .line 1471
    :goto_24
    :try_start_f
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    .line 1472
    .line 1473
    const/4 v3, 0x0

    .line 1474
    invoke-interface {v1, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1475
    .line 1476
    .line 1477
    instance-of v1, v6, Landroidx/paging/b0$a$b;

    .line 1478
    .line 1479
    if-eqz v1, :cond_23

    .line 1480
    .line 1481
    move-object v1, v0

    .line 1482
    check-cast v1, Landroidx/paging/b0$b$b;

    .line 1483
    .line 1484
    iget-object v1, v1, Landroidx/paging/b0$b$b;->b:Ljava/lang/Object;

    .line 1485
    .line 1486
    :cond_23
    instance-of v1, v6, Landroidx/paging/b0$a$a;

    .line 1487
    .line 1488
    if-eqz v1, :cond_24

    .line 1489
    .line 1490
    check-cast v0, Landroidx/paging/b0$b$b;

    .line 1491
    .line 1492
    iget-object v0, v0, Landroidx/paging/b0$b$b;->c:Ljava/lang/Object;

    .line 1493
    .line 1494
    :cond_24
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1495
    .line 1496
    .line 1497
    move-object v6, v11

    .line 1498
    move-object v11, v15

    .line 1499
    move-object/from16 v9, v18

    .line 1500
    .line 1501
    move-object v15, v2

    .line 1502
    goto/16 :goto_f

    .line 1503
    .line 1504
    :goto_25
    invoke-interface {v1, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1505
    .line 1506
    .line 1507
    throw v0

    .line 1508
    :cond_25
    :goto_26
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1509
    .line 1510
    return-object v0

    .line 1511
    :goto_27
    invoke-interface {v3, v2}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1512
    .line 1513
    .line 1514
    throw v0

    .line 1515
    :cond_26
    :try_start_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1516
    .line 1517
    invoke-direct {v0, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1518
    .line 1519
    .line 1520
    throw v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    .line 1521
    :goto_28
    invoke-interface {v2, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 1522
    .line 1523
    .line 1524
    throw v0

    .line 1525
    :cond_27
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1526
    .line 1527
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1528
    .line 1529
    .line 1530
    throw v0

    .line 1531
    :pswitch_data_0
    .packed-switch 0x0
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

.method public static final c(Landroidx/paging/H;LT4/D;Landroidx/paging/o0;Landroidx/paging/J;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroidx/paging/H$a;->a:[I

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    aget v0, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, p3}, Landroidx/paging/H;->f(Lgi/c;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 20
    .line 21
    if-ne p0, p1, :cond_0

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    if-eqz p2, :cond_4

    .line 28
    .line 29
    iget-object p0, p0, Landroidx/paging/H;->e:Landroidx/paging/m;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    sget-object p3, LT4/D;->PREPEND:LT4/D;

    .line 35
    .line 36
    if-eq p1, p3, :cond_3

    .line 37
    .line 38
    sget-object p3, LT4/D;->APPEND:LT4/D;

    .line 39
    .line 40
    if-ne p1, p3, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    const-string p2, "invalid load type for reset: "

    .line 46
    .line 47
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1

    .line 67
    :cond_3
    :goto_0
    new-instance p3, Landroidx/paging/n;

    .line 68
    .line 69
    invoke-direct {p3, p1, p2}, Landroidx/paging/n;-><init>(LT4/D;Landroidx/paging/o0;)V

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, Landroidx/paging/m;->a:Landroidx/paging/m$b;

    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    invoke-virtual {p0, p1, p3}, Landroidx/paging/m$b;->a(Landroidx/paging/o0$a;Loi/p;)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 82
    .line 83
    const-string p1, "Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint"

    .line 84
    .line 85
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p0
.end method

.method public static final d(Landroidx/paging/H;LNj/G;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/paging/H;->c:LT4/b0;

    .line 2
    .line 3
    new-instance v0, Landroidx/paging/L;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, v1}, Landroidx/paging/L;-><init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    new-instance v0, Landroidx/paging/M;

    .line 14
    .line 15
    invoke-direct {v0, p0, v1}, Landroidx/paging/M;-><init>(Landroidx/paging/H;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static h(LT4/D;Ljava/lang/Object;Landroidx/paging/b0$b;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "End "

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    new-instance p2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p0, " with loadkey "

    .line 14
    .line 15
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, ". Load CANCELLED."

    .line 22
    .line 23
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p0, " with loadKey "

    .line 40
    .line 41
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p0, ". Returned "

    .line 48
    .line 49
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method


# virtual methods
.method public final e(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LT4/P;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LT4/P;

    .line 7
    .line 8
    iget v1, v0, LT4/P;->f:I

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
    iput v1, v0, LT4/P;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LT4/P;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LT4/P;-><init>(Landroidx/paging/H;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LT4/P;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LT4/P;->f:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LT4/P;->c:LZj/c;

    .line 37
    .line 38
    iget-object v1, v0, LT4/P;->b:Landroidx/paging/N$a;

    .line 39
    .line 40
    iget-object v0, v0, LT4/P;->a:Landroidx/paging/H;

    .line 41
    .line 42
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object v2, p0

    .line 46
    move-object p0, v0

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 60
    .line 61
    iget-object v2, p1, Landroidx/paging/N$a;->a:LZj/c;

    .line 62
    .line 63
    iput-object p0, v0, LT4/P;->a:Landroidx/paging/H;

    .line 64
    .line 65
    iput-object p1, v0, LT4/P;->b:Landroidx/paging/N$a;

    .line 66
    .line 67
    iput-object v2, v0, LT4/P;->c:LZj/c;

    .line 68
    .line 69
    iput v3, v0, LT4/P;->f:I

    .line 70
    .line 71
    invoke-virtual {v2, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-ne v0, v1, :cond_3

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_3
    move-object v1, p1

    .line 79
    :goto_1
    const/4 p1, 0x0

    .line 80
    :try_start_0
    iget-object v0, v1, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 81
    .line 82
    iget-object p0, p0, Landroidx/paging/H;->e:Landroidx/paging/m;

    .line 83
    .line 84
    iget-object p0, p0, Landroidx/paging/m;->a:Landroidx/paging/m$b;

    .line 85
    .line 86
    iget-object p0, p0, Landroidx/paging/m$b;->c:Landroidx/paging/o0$a;

    .line 87
    .line 88
    invoke-virtual {v0, p0}, Landroidx/paging/N;->a(Landroidx/paging/o0$a;)Landroidx/paging/d0;

    .line 89
    .line 90
    .line 91
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    invoke-interface {v2, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    return-object p0

    .line 96
    :catchall_0
    move-exception p0

    .line 97
    invoke-interface {v2, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    throw p0
.end method

.method public final f(Lgi/c;)Ljava/lang/Object;
    .locals 14

    .line 1
    instance-of v0, p1, LT4/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LT4/Q;

    .line 7
    .line 8
    iget v1, v0, LT4/Q;->g:I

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
    iput v1, v0, LT4/Q;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LT4/Q;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LT4/Q;-><init>(Landroidx/paging/H;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LT4/Q;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LT4/Q;->g:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const-string v5, "message"

    .line 34
    .line 35
    const-string v6, "Paging"

    .line 36
    .line 37
    const/4 v7, 0x1

    .line 38
    const/4 v8, 0x0

    .line 39
    const/4 v9, 0x0

    .line 40
    packed-switch v2, :pswitch_data_0

    .line 41
    .line 42
    .line 43
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :pswitch_0
    iget-object p0, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 52
    .line 53
    check-cast p0, LZj/a;

    .line 54
    .line 55
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    goto/16 :goto_e

    .line 68
    .line 69
    :pswitch_1
    iget-object p0, v0, LT4/Q;->d:LZj/c;

    .line 70
    .line 71
    iget-object v1, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Landroidx/paging/N$a;

    .line 74
    .line 75
    iget-object v0, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v0, Landroidx/paging/b0$b;

    .line 78
    .line 79
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_d

    .line 83
    .line 84
    :pswitch_2
    iget-object p0, v0, LT4/Q;->d:LZj/c;

    .line 85
    .line 86
    iget-object v1, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v1, Landroidx/paging/N$a;

    .line 89
    .line 90
    iget-object v2, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v2, Landroidx/paging/b0$b;

    .line 93
    .line 94
    iget-object v0, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 95
    .line 96
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :try_start_1
    iget-object p1, v1, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 100
    .line 101
    iget-object v0, v0, Landroidx/paging/H;->e:Landroidx/paging/m;

    .line 102
    .line 103
    iget-object v0, v0, Landroidx/paging/m;->a:Landroidx/paging/m$b;

    .line 104
    .line 105
    iget-object v0, v0, Landroidx/paging/m$b;->c:Landroidx/paging/o0$a;

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Landroidx/paging/N;->a(Landroidx/paging/o0$a;)Landroidx/paging/d0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 108
    .line 109
    .line 110
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    check-cast v2, Landroidx/paging/b0$b$b;

    .line 114
    .line 115
    iget-object p0, v2, Landroidx/paging/b0$b$b;->b:Ljava/lang/Object;

    .line 116
    .line 117
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    iget-object p0, v2, Landroidx/paging/b0$b$b;->c:Ljava/lang/Object;

    .line 121
    .line 122
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    goto/16 :goto_f

    .line 126
    .line 127
    :catchall_1
    move-exception p1

    .line 128
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    throw p1

    .line 132
    :pswitch_3
    iget-object p0, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast p0, LZj/a;

    .line 135
    .line 136
    iget-object v1, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v1, Landroidx/paging/b0$b;

    .line 139
    .line 140
    iget-object v0, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 141
    .line 142
    :try_start_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 143
    .line 144
    .line 145
    goto/16 :goto_8

    .line 146
    .line 147
    :catchall_2
    move-exception p1

    .line 148
    goto/16 :goto_9

    .line 149
    .line 150
    :pswitch_4
    iget-object p0, v0, LT4/Q;->d:LZj/c;

    .line 151
    .line 152
    iget-object v2, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v2, Landroidx/paging/N$a;

    .line 155
    .line 156
    iget-object v3, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v3, Landroidx/paging/b0$b;

    .line 159
    .line 160
    iget-object v4, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 161
    .line 162
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_7

    .line 166
    .line 167
    :pswitch_5
    iget-object p0, v0, LT4/Q;->d:LZj/c;

    .line 168
    .line 169
    iget-object v2, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v2, Landroidx/paging/N$a;

    .line 172
    .line 173
    iget-object v7, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast v7, Landroidx/paging/b0$b;

    .line 176
    .line 177
    iget-object v10, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 178
    .line 179
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_5

    .line 183
    .line 184
    :pswitch_6
    iget-object p0, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 185
    .line 186
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    move-object v10, p0

    .line 190
    goto/16 :goto_4

    .line 191
    .line 192
    :pswitch_7
    iget-object p0, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast p0, LZj/a;

    .line 195
    .line 196
    iget-object v2, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 197
    .line 198
    :try_start_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 199
    .line 200
    .line 201
    goto :goto_2

    .line 202
    :catchall_3
    move-exception p1

    .line 203
    goto/16 :goto_11

    .line 204
    .line 205
    :pswitch_8
    iget-object p0, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast p0, LZj/a;

    .line 208
    .line 209
    iget-object v2, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v2, Landroidx/paging/N$a;

    .line 212
    .line 213
    iget-object v10, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 214
    .line 215
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    move-object p1, p0

    .line 219
    move-object p0, v10

    .line 220
    goto :goto_1

    .line 221
    :pswitch_9
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    iget-object v2, p0, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 225
    .line 226
    iget-object p1, v2, Landroidx/paging/N$a;->a:LZj/c;

    .line 227
    .line 228
    iput-object p0, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 229
    .line 230
    iput-object v2, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 231
    .line 232
    iput-object p1, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 233
    .line 234
    iput v7, v0, LT4/Q;->g:I

    .line 235
    .line 236
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v10

    .line 240
    if-ne v10, v1, :cond_1

    .line 241
    .line 242
    goto/16 :goto_c

    .line 243
    .line 244
    :cond_1
    :goto_1
    :try_start_4
    iget-object v2, v2, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 245
    .line 246
    sget-object v10, LT4/D;->REFRESH:LT4/D;

    .line 247
    .line 248
    iput-object p0, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 249
    .line 250
    iput-object p1, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 251
    .line 252
    iput-object v9, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 253
    .line 254
    iput v4, v0, LT4/Q;->g:I

    .line 255
    .line 256
    invoke-virtual {p0, v2, v10, v0}, Landroidx/paging/H;->j(Landroidx/paging/N;LT4/D;Lgi/c;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 260
    if-ne v2, v1, :cond_2

    .line 261
    .line 262
    goto/16 :goto_c

    .line 263
    .line 264
    :cond_2
    move-object v2, p0

    .line 265
    move-object p0, p1

    .line 266
    :goto_2
    :try_start_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 267
    .line 268
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    sget-object p0, LT4/D;->REFRESH:LT4/D;

    .line 272
    .line 273
    iget-object p1, v2, Landroidx/paging/H;->a:Ljava/lang/Object;

    .line 274
    .line 275
    invoke-virtual {v2, p0, p1}, Landroidx/paging/H;->g(LT4/D;Ljava/lang/Object;)Landroidx/paging/b0$a;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    sget-object p1, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 280
    .line 281
    if-eqz p1, :cond_3

    .line 282
    .line 283
    invoke-static {v6, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    if-eqz p1, :cond_3

    .line 288
    .line 289
    goto :goto_3

    .line 290
    :cond_3
    move v7, v8

    .line 291
    :goto_3
    iget-object p1, v2, Landroidx/paging/H;->b:Landroidx/paging/b0;

    .line 292
    .line 293
    if-eqz v7, :cond_4

    .line 294
    .line 295
    new-instance v7, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    const-string v10, "Start REFRESH with loadKey "

    .line 298
    .line 299
    invoke-direct {v7, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    iget-object v10, v2, Landroidx/paging/H;->a:Ljava/lang/Object;

    .line 303
    .line 304
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    const-string v10, " on "

    .line 308
    .line 309
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    invoke-static {v7, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    :cond_4
    iput-object v2, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 323
    .line 324
    iput-object v9, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 325
    .line 326
    iput v3, v0, LT4/Q;->g:I

    .line 327
    .line 328
    invoke-virtual {p1, p0, v0}, Landroidx/paging/b0;->d(Landroidx/paging/b0$a;Lgi/c;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    if-ne p1, v1, :cond_5

    .line 333
    .line 334
    goto/16 :goto_c

    .line 335
    .line 336
    :cond_5
    move-object v10, v2

    .line 337
    :goto_4
    move-object p0, p1

    .line 338
    check-cast p0, Landroidx/paging/b0$b;

    .line 339
    .line 340
    instance-of p1, p0, Landroidx/paging/b0$b$b;

    .line 341
    .line 342
    if-eqz p1, :cond_e

    .line 343
    .line 344
    iget-object v2, v10, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 345
    .line 346
    iget-object p1, v2, Landroidx/paging/N$a;->a:LZj/c;

    .line 347
    .line 348
    iput-object v10, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 349
    .line 350
    iput-object p0, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 351
    .line 352
    iput-object v2, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 353
    .line 354
    iput-object p1, v0, LT4/Q;->d:LZj/c;

    .line 355
    .line 356
    const/4 v7, 0x4

    .line 357
    iput v7, v0, LT4/Q;->g:I

    .line 358
    .line 359
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v7

    .line 363
    if-ne v7, v1, :cond_6

    .line 364
    .line 365
    goto/16 :goto_c

    .line 366
    .line 367
    :cond_6
    move-object v7, p0

    .line 368
    move-object p0, p1

    .line 369
    :goto_5
    :try_start_6
    iget-object p1, v2, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 370
    .line 371
    sget-object v2, LT4/D;->REFRESH:LT4/D;

    .line 372
    .line 373
    move-object v11, v7

    .line 374
    check-cast v11, Landroidx/paging/b0$b$b;

    .line 375
    .line 376
    invoke-virtual {p1, v8, v2, v11}, Landroidx/paging/N;->e(ILT4/D;Landroidx/paging/b0$b$b;)Z

    .line 377
    .line 378
    .line 379
    move-result v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 380
    iget-object p1, p1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 381
    .line 382
    :try_start_7
    sget-object v11, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 383
    .line 384
    invoke-virtual {p1, v2, v11}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V

    .line 385
    .line 386
    .line 387
    move-object v11, v7

    .line 388
    check-cast v11, Landroidx/paging/b0$b$b;

    .line 389
    .line 390
    iget-object v11, v11, Landroidx/paging/b0$b$b;->b:Ljava/lang/Object;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 391
    .line 392
    sget-object v12, Landroidx/paging/x$c;->b:Landroidx/paging/x$c;

    .line 393
    .line 394
    if-nez v11, :cond_7

    .line 395
    .line 396
    :try_start_8
    sget-object v11, LT4/D;->PREPEND:LT4/D;

    .line 397
    .line 398
    invoke-virtual {p1, v11, v12}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V

    .line 399
    .line 400
    .line 401
    goto :goto_6

    .line 402
    :catchall_4
    move-exception p1

    .line 403
    goto/16 :goto_b

    .line 404
    .line 405
    :cond_7
    :goto_6
    move-object v11, v7

    .line 406
    check-cast v11, Landroidx/paging/b0$b$b;

    .line 407
    .line 408
    iget-object v11, v11, Landroidx/paging/b0$b$b;->c:Ljava/lang/Object;

    .line 409
    .line 410
    if-nez v11, :cond_8

    .line 411
    .line 412
    sget-object v11, LT4/D;->APPEND:LT4/D;

    .line 413
    .line 414
    invoke-virtual {p1, v11, v12}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 415
    .line 416
    .line 417
    :cond_8
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    if-eqz v8, :cond_c

    .line 421
    .line 422
    sget-object p0, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 423
    .line 424
    if-eqz p0, :cond_9

    .line 425
    .line 426
    invoke-static {v6, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 427
    .line 428
    .line 429
    move-result p0

    .line 430
    if-eqz p0, :cond_9

    .line 431
    .line 432
    iget-object p0, v10, Landroidx/paging/H;->a:Ljava/lang/Object;

    .line 433
    .line 434
    invoke-static {v2, p0, v7}, Landroidx/paging/H;->h(LT4/D;Ljava/lang/Object;Landroidx/paging/b0$b;)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object p0

    .line 438
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    :cond_9
    iget-object v2, v10, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 442
    .line 443
    iget-object p0, v2, Landroidx/paging/N$a;->a:LZj/c;

    .line 444
    .line 445
    iput-object v10, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 446
    .line 447
    iput-object v7, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 448
    .line 449
    iput-object v2, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 450
    .line 451
    iput-object p0, v0, LT4/Q;->d:LZj/c;

    .line 452
    .line 453
    const/4 p1, 0x5

    .line 454
    iput p1, v0, LT4/Q;->g:I

    .line 455
    .line 456
    invoke-virtual {p0, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object p1

    .line 460
    if-ne p1, v1, :cond_a

    .line 461
    .line 462
    goto/16 :goto_c

    .line 463
    .line 464
    :cond_a
    move-object v3, v7

    .line 465
    move-object v4, v10

    .line 466
    :goto_7
    :try_start_9
    iget-object p1, v2, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 467
    .line 468
    iget-object v2, v4, Landroidx/paging/H;->g:LPj/c;

    .line 469
    .line 470
    move-object v5, v3

    .line 471
    check-cast v5, Landroidx/paging/b0$b$b;

    .line 472
    .line 473
    sget-object v6, LT4/D;->REFRESH:LT4/D;

    .line 474
    .line 475
    invoke-virtual {p1, v6, v5}, Landroidx/paging/N;->f(LT4/D;Landroidx/paging/b0$b$b;)Landroidx/paging/C$b;

    .line 476
    .line 477
    .line 478
    move-result-object p1

    .line 479
    iput-object v4, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 480
    .line 481
    iput-object v3, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 482
    .line 483
    iput-object p0, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 484
    .line 485
    iput-object v9, v0, LT4/Q;->d:LZj/c;

    .line 486
    .line 487
    const/4 v3, 0x6

    .line 488
    iput v3, v0, LT4/Q;->g:I

    .line 489
    .line 490
    invoke-interface {v2, p1, v0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object p1

    .line 494
    if-ne p1, v1, :cond_b

    .line 495
    .line 496
    goto :goto_c

    .line 497
    :cond_b
    move-object v0, v4

    .line 498
    :goto_8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 499
    .line 500
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 501
    .line 502
    .line 503
    move-object v10, v0

    .line 504
    goto :goto_a

    .line 505
    :goto_9
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 506
    .line 507
    .line 508
    throw p1

    .line 509
    :cond_c
    sget-object p0, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 510
    .line 511
    if-eqz p0, :cond_d

    .line 512
    .line 513
    invoke-static {v6, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 514
    .line 515
    .line 516
    move-result p0

    .line 517
    if-eqz p0, :cond_d

    .line 518
    .line 519
    iget-object p0, v10, Landroidx/paging/H;->a:Ljava/lang/Object;

    .line 520
    .line 521
    invoke-static {v2, p0, v9}, Landroidx/paging/H;->h(LT4/D;Ljava/lang/Object;Landroidx/paging/b0$b;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object p0

    .line 525
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    :cond_d
    :goto_a
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 529
    .line 530
    .line 531
    goto :goto_f

    .line 532
    :goto_b
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 533
    .line 534
    .line 535
    throw p1

    .line 536
    :cond_e
    instance-of p1, p0, Landroidx/paging/b0$b$a;

    .line 537
    .line 538
    if-eqz p1, :cond_11

    .line 539
    .line 540
    sget-object p1, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 541
    .line 542
    if-eqz p1, :cond_f

    .line 543
    .line 544
    invoke-static {v6, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 545
    .line 546
    .line 547
    move-result p1

    .line 548
    if-eqz p1, :cond_f

    .line 549
    .line 550
    sget-object p1, LT4/D;->REFRESH:LT4/D;

    .line 551
    .line 552
    iget-object v2, v10, Landroidx/paging/H;->a:Ljava/lang/Object;

    .line 553
    .line 554
    invoke-static {p1, v2, p0}, Landroidx/paging/H;->h(LT4/D;Ljava/lang/Object;Landroidx/paging/b0$b;)Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object p1

    .line 558
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    :cond_f
    iget-object p1, v10, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 562
    .line 563
    iget-object v2, p1, Landroidx/paging/N$a;->a:LZj/c;

    .line 564
    .line 565
    iput-object v10, v0, LT4/Q;->a:Landroidx/paging/H;

    .line 566
    .line 567
    iput-object p0, v0, LT4/Q;->b:Ljava/lang/Object;

    .line 568
    .line 569
    iput-object p1, v0, LT4/Q;->c:Ljava/lang/Object;

    .line 570
    .line 571
    iput-object v2, v0, LT4/Q;->d:LZj/c;

    .line 572
    .line 573
    const/16 v3, 0x8

    .line 574
    .line 575
    iput v3, v0, LT4/Q;->g:I

    .line 576
    .line 577
    invoke-virtual {v2, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    if-ne v0, v1, :cond_10

    .line 582
    .line 583
    :goto_c
    return-object v1

    .line 584
    :cond_10
    move-object v0, p0

    .line 585
    move-object v1, p1

    .line 586
    move-object p0, v2

    .line 587
    :goto_d
    :try_start_a
    iget-object p1, v1, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 588
    .line 589
    check-cast v0, Landroidx/paging/b0$b$a;

    .line 590
    .line 591
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 592
    .line 593
    .line 594
    const-string p1, "error"

    .line 595
    .line 596
    invoke-static {v9, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    throw v9
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 600
    :goto_e
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 601
    .line 602
    .line 603
    throw p1

    .line 604
    :cond_11
    :goto_f
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 605
    .line 606
    return-object p0

    .line 607
    :goto_10
    move-object v13, p1

    .line 608
    move-object p1, p0

    .line 609
    move-object p0, v13

    .line 610
    goto :goto_11

    .line 611
    :catchall_5
    move-exception p0

    .line 612
    goto :goto_10

    .line 613
    :goto_11
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 614
    .line 615
    .line 616
    throw p1

    .line 617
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

.method public final g(LT4/D;Ljava/lang/Object;)Landroidx/paging/b0$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/D;",
            "TKey;)",
            "Landroidx/paging/b0$a<",
            "TKey;>;"
        }
    .end annotation

    .line 1
    sget-object v0, LT4/D;->REFRESH:LT4/D;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/paging/H;->c:LT4/b0;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, LT4/b0;->d:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, LT4/b0;->a:I

    .line 11
    .line 12
    :goto_0
    const-string v1, "loadType"

    .line 13
    .line 14
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object v1, Landroidx/paging/c0;->a:[I

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    aget p1, v1, p1

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    iget-boolean p0, p0, LT4/b0;->c:Z

    .line 27
    .line 28
    if-eq p1, v1, :cond_5

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    if-eq p1, v1, :cond_3

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    if-ne p1, v1, :cond_2

    .line 35
    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    new-instance p1, Landroidx/paging/b0$a$a;

    .line 39
    .line 40
    invoke-direct {p1, v0, p2, p0}, Landroidx/paging/b0$a$a;-><init>(ILjava/lang/Object;Z)V

    .line 41
    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    const-string p1, "key cannot be null for append"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    new-instance p0, Lai/n;

    .line 53
    .line 54
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_3
    if-eqz p2, :cond_4

    .line 59
    .line 60
    new-instance p1, Landroidx/paging/b0$a$b;

    .line 61
    .line 62
    invoke-direct {p1, v0, p2, p0}, Landroidx/paging/b0$a$b;-><init>(ILjava/lang/Object;Z)V

    .line 63
    .line 64
    .line 65
    return-object p1

    .line 66
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    const-string p1, "key cannot be null for prepend"

    .line 69
    .line 70
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p0

    .line 74
    :cond_5
    new-instance p1, Landroidx/paging/b0$a$c;

    .line 75
    .line 76
    invoke-direct {p1, v0, p2, p0}, Landroidx/paging/b0$a$c;-><init>(ILjava/lang/Object;Z)V

    .line 77
    .line 78
    .line 79
    return-object p1
.end method

.method public final i(Landroidx/paging/N;LT4/D;II)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/N<",
            "TKey;TValue;>;",
            "LT4/D;",
            "II)TKey;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroidx/paging/N$b;->a:[I

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    aget v0, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_6

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    iget v0, p1, Landroidx/paging/N;->h:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p0, Lai/n;

    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget v0, p1, Landroidx/paging/N;->g:I

    .line 31
    .line 32
    :goto_0
    if-eq p3, v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    iget-object p3, p1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 36
    .line 37
    invoke-virtual {p3, p2}, Landroidx/paging/B;->a(LT4/D;)Landroidx/paging/x;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    instance-of p3, p3, Landroidx/paging/x$a;

    .line 42
    .line 43
    if-eqz p3, :cond_3

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_3
    iget-object p0, p0, Landroidx/paging/H;->c:LT4/b0;

    .line 47
    .line 48
    iget p0, p0, LT4/b0;->b:I

    .line 49
    .line 50
    if-lt p4, p0, :cond_4

    .line 51
    .line 52
    :goto_1
    const/4 p0, 0x0

    .line 53
    return-object p0

    .line 54
    :cond_4
    sget-object p0, LT4/D;->PREPEND:LT4/D;

    .line 55
    .line 56
    iget-object p1, p1, Landroidx/paging/N;->c:Ljava/util/ArrayList;

    .line 57
    .line 58
    if-ne p2, p0, :cond_5

    .line 59
    .line 60
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Landroidx/paging/b0$b$b;

    .line 65
    .line 66
    iget-object p0, p0, Landroidx/paging/b0$b$b;->b:Ljava/lang/Object;

    .line 67
    .line 68
    return-object p0

    .line 69
    :cond_5
    invoke-static {p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Landroidx/paging/b0$b$b;

    .line 74
    .line 75
    iget-object p0, p0, Landroidx/paging/b0$b$b;->c:Ljava/lang/Object;

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 79
    .line 80
    const-string p1, "Cannot get loadId for loadType: REFRESH"

    .line 81
    .line 82
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p0
.end method

.method public final j(Landroidx/paging/N;LT4/D;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroidx/paging/B;->a(LT4/D;)Landroidx/paging/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/paging/x$b;->b:Landroidx/paging/x$b;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object p1, p1, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 16
    .line 17
    invoke-virtual {p1, p2, v1}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Landroidx/paging/H;->g:LPj/c;

    .line 21
    .line 22
    new-instance p2, Landroidx/paging/C$c;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroidx/paging/B;->d()Landroidx/paging/y;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-direct {p2, p1, v0}, Landroidx/paging/C$c;-><init>(Landroidx/paging/y;Landroidx/paging/y;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p0, p2, p3}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 37
    .line 38
    if-ne p0, p1, :cond_0

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
