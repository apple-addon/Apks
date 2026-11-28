.class public final Luc/M$b;
.super Lmc/k;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Luc/M;->h()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lmc/k;",
        "Lyc/p<",
        "LKc/o<",
        "-",
        "Ljava/nio/file/Path;",
        ">;",
        "Ljc/d<",
        "-",
        "Lac/T0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,177:1\n45#2,15:178\n45#2,15:193\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n*L\n67#1:178,15\n78#1:193,15\n*E\n"
.end annotation

.annotation runtime Lmc/f;
    c = "kotlin.io.path.PathTreeWalk$dfsIterator$1"
    f = "PathTreeWalk.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x3,
        0x3,
        0x3
    }
    l = {
        0xb8,
        0xbe,
        0xc7,
        0xcd
    }
    m = "invokeSuspend"
    n = {
        "$this$iterator",
        "stack",
        "entriesReader",
        "startNode",
        "this_$iv",
        "path$iv",
        "$this$iterator",
        "stack",
        "entriesReader",
        "$this$iterator",
        "stack",
        "entriesReader",
        "pathNode",
        "this_$iv",
        "path$iv",
        "$this$iterator",
        "stack",
        "entriesReader"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$0",
        "L$1",
        "L$2",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$0",
        "L$1",
        "L$2"
    }
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,177:1\n45#2,15:178\n45#2,15:193\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n*L\n67#1:178,15\n78#1:193,15\n*E\n"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Luc/M;


# direct methods
.method public constructor <init>(Luc/M;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Luc/M;",
            "Ljc/d<",
            "-",
            "Luc/M$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Luc/M$b;->h:Luc/M;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lmc/k;-><init>(ILjc/d;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Ljc/d;)Ljc/d;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljc/d<",
            "*>;)",
            "Ljc/d<",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, Luc/M$b;

    .line 2
    .line 3
    iget-object v1, p0, Luc/M$b;->h:Luc/M;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Luc/M$b;-><init>(Luc/M;Ljc/d;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Luc/M$b;->g:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(LKc/o;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .param p1    # LKc/o;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/o<",
            "-",
            "Ljava/nio/file/Path;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Luc/M$b;->create(Ljava/lang/Object;Ljc/d;)Ljc/d;

    move-result-object p1

    check-cast p1, Luc/M$b;

    sget-object p2, Lac/T0;->a:Lac/T0;

    invoke-virtual {p1, p2}, Luc/M$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LKc/o;

    check-cast p2, Ljc/d;

    invoke-virtual {p0, p1, p2}, Luc/M$b;->invoke(LKc/o;Ljc/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    iget v4, v0, Luc/M$b;->f:I

    .line 10
    .line 11
    const/4 v5, 0x4

    .line 12
    const/4 v6, 0x3

    .line 13
    const/4 v7, 0x2

    .line 14
    const/4 v8, 0x0

    .line 15
    if-eqz v4, :cond_4

    .line 16
    .line 17
    if-eq v4, v2, :cond_3

    .line 18
    .line 19
    if-eq v4, v7, :cond_2

    .line 20
    .line 21
    if-eq v4, v6, :cond_1

    .line 22
    .line 23
    if-ne v4, v5, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v1

    .line 34
    :cond_1
    iget-object v4, v0, Luc/M$b;->e:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-static {v4}, LN3/j;->a(Ljava/lang/Object;)Ljava/nio/file/Path;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    iget-object v7, v0, Luc/M$b;->d:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v7, Luc/M;

    .line 43
    .line 44
    iget-object v9, v0, Luc/M$b;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v9, Luc/A;

    .line 47
    .line 48
    iget-object v10, v0, Luc/M$b;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v10, Luc/j;

    .line 51
    .line 52
    iget-object v11, v0, Luc/M$b;->a:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v11, Lcc/k;

    .line 55
    .line 56
    iget-object v12, v0, Luc/M$b;->g:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v12, LKc/o;

    .line 59
    .line 60
    invoke-static/range {p1 .. p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_3

    .line 64
    .line 65
    :cond_2
    :goto_0
    iget-object v4, v0, Luc/M$b;->b:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v4, Luc/j;

    .line 68
    .line 69
    iget-object v7, v0, Luc/M$b;->a:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v7, Lcc/k;

    .line 72
    .line 73
    iget-object v9, v0, Luc/M$b;->g:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v9, LKc/o;

    .line 76
    .line 77
    invoke-static/range {p1 .. p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_2

    .line 81
    .line 82
    :cond_3
    iget-object v4, v0, Luc/M$b;->e:Ljava/lang/Object;

    .line 83
    .line 84
    invoke-static {v4}, LN3/j;->a(Ljava/lang/Object;)Ljava/nio/file/Path;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    iget-object v7, v0, Luc/M$b;->d:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v7, Luc/M;

    .line 91
    .line 92
    iget-object v9, v0, Luc/M$b;->c:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v9, Luc/A;

    .line 95
    .line 96
    iget-object v10, v0, Luc/M$b;->b:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v10, Luc/j;

    .line 99
    .line 100
    iget-object v11, v0, Luc/M$b;->a:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v11, Lcc/k;

    .line 103
    .line 104
    iget-object v12, v0, Luc/M$b;->g:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v12, LKc/o;

    .line 107
    .line 108
    invoke-static/range {p1 .. p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto/16 :goto_1

    .line 112
    .line 113
    :cond_4
    invoke-static/range {p1 .. p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object v4, v0, Luc/M$b;->g:Ljava/lang/Object;

    .line 117
    .line 118
    move-object v9, v4

    .line 119
    check-cast v9, LKc/o;

    .line 120
    .line 121
    new-instance v4, Lcc/k;

    .line 122
    .line 123
    invoke-direct {v4}, Lcc/k;-><init>()V

    .line 124
    .line 125
    .line 126
    new-instance v10, Luc/j;

    .line 127
    .line 128
    iget-object v11, v0, Luc/M$b;->h:Luc/M;

    .line 129
    .line 130
    invoke-static {v11}, Luc/M;->c(Luc/M;)Z

    .line 131
    .line 132
    .line 133
    move-result v11

    .line 134
    invoke-direct {v10, v11}, Luc/j;-><init>(Z)V

    .line 135
    .line 136
    .line 137
    new-instance v11, Luc/A;

    .line 138
    .line 139
    iget-object v12, v0, Luc/M$b;->h:Luc/M;

    .line 140
    .line 141
    invoke-static {v12}, Luc/M;->f(Luc/M;)Ljava/nio/file/Path;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    iget-object v13, v0, Luc/M$b;->h:Luc/M;

    .line 146
    .line 147
    invoke-static {v13}, Luc/M;->f(Luc/M;)Ljava/nio/file/Path;

    .line 148
    .line 149
    .line 150
    move-result-object v13

    .line 151
    iget-object v14, v0, Luc/M$b;->h:Luc/M;

    .line 152
    .line 153
    invoke-static {v14}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 154
    .line 155
    .line 156
    move-result-object v14

    .line 157
    invoke-static {v13, v14}, Luc/Q;->b(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v13

    .line 161
    invoke-direct {v11, v12, v13, v8}, Luc/A;-><init>(Ljava/nio/file/Path;Ljava/lang/Object;Luc/A;)V

    .line 162
    .line 163
    .line 164
    iget-object v12, v0, Luc/M$b;->h:Luc/M;

    .line 165
    .line 166
    invoke-virtual {v11}, Luc/A;->d()Ljava/nio/file/Path;

    .line 167
    .line 168
    .line 169
    move-result-object v13

    .line 170
    invoke-static {v12}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 171
    .line 172
    .line 173
    move-result-object v14

    .line 174
    array-length v15, v14

    .line 175
    invoke-static {v14, v15}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    check-cast v14, [Ljava/nio/file/LinkOption;

    .line 180
    .line 181
    array-length v15, v14

    .line 182
    invoke-static {v14, v15}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v14

    .line 186
    check-cast v14, [Ljava/nio/file/LinkOption;

    .line 187
    .line 188
    invoke-static {v13, v14}, Luc/c;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 189
    .line 190
    .line 191
    move-result v14

    .line 192
    if-eqz v14, :cond_9

    .line 193
    .line 194
    invoke-static {v11}, Luc/Q;->a(Luc/A;)Z

    .line 195
    .line 196
    .line 197
    move-result v7

    .line 198
    if-nez v7, :cond_8

    .line 199
    .line 200
    invoke-static {v12}, Luc/M;->d(Luc/M;)Z

    .line 201
    .line 202
    .line 203
    move-result v7

    .line 204
    if-eqz v7, :cond_6

    .line 205
    .line 206
    iput-object v9, v0, Luc/M$b;->g:Ljava/lang/Object;

    .line 207
    .line 208
    iput-object v4, v0, Luc/M$b;->a:Ljava/lang/Object;

    .line 209
    .line 210
    iput-object v10, v0, Luc/M$b;->b:Ljava/lang/Object;

    .line 211
    .line 212
    iput-object v11, v0, Luc/M$b;->c:Ljava/lang/Object;

    .line 213
    .line 214
    iput-object v12, v0, Luc/M$b;->d:Ljava/lang/Object;

    .line 215
    .line 216
    iput-object v13, v0, Luc/M$b;->e:Ljava/lang/Object;

    .line 217
    .line 218
    iput v2, v0, Luc/M$b;->f:I

    .line 219
    .line 220
    invoke-virtual {v9, v13, v0}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    if-ne v7, v3, :cond_5

    .line 225
    .line 226
    return-object v3

    .line 227
    :cond_5
    move-object v7, v12

    .line 228
    move-object v12, v9

    .line 229
    move-object v9, v11

    .line 230
    move-object v11, v4

    .line 231
    move-object v4, v13

    .line 232
    :goto_1
    move-object v13, v4

    .line 233
    move-object v4, v11

    .line 234
    move-object v11, v9

    .line 235
    move-object v9, v12

    .line 236
    move-object v12, v7

    .line 237
    :cond_6
    invoke-static {v12}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 238
    .line 239
    .line 240
    move-result-object v7

    .line 241
    array-length v12, v7

    .line 242
    invoke-static {v7, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    check-cast v7, [Ljava/nio/file/LinkOption;

    .line 247
    .line 248
    array-length v12, v7

    .line 249
    invoke-static {v7, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    check-cast v7, [Ljava/nio/file/LinkOption;

    .line 254
    .line 255
    invoke-static {v13, v7}, Luc/c;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    if-eqz v7, :cond_7

    .line 260
    .line 261
    invoke-virtual {v10, v11}, Luc/j;->c(Luc/A;)Ljava/util/List;

    .line 262
    .line 263
    .line 264
    move-result-object v7

    .line 265
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    invoke-virtual {v11, v7}, Luc/A;->e(Ljava/util/Iterator;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v4, v11}, Lcc/k;->addLast(Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    :cond_7
    move-object v7, v4

    .line 276
    move-object v4, v10

    .line 277
    goto :goto_2

    .line 278
    :cond_8
    invoke-static {}, Luc/L;->a()V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    invoke-static {v1}, Luc/K;->a(Ljava/lang/String;)Ljava/nio/file/FileSystemLoopException;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    throw v1

    .line 290
    :cond_9
    invoke-static {}, Luc/d;->a()Ljava/nio/file/LinkOption;

    .line 291
    .line 292
    .line 293
    move-result-object v11

    .line 294
    new-array v12, v2, [Ljava/nio/file/LinkOption;

    .line 295
    .line 296
    aput-object v11, v12, v1

    .line 297
    .line 298
    invoke-static {v12, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v11

    .line 302
    check-cast v11, [Ljava/nio/file/LinkOption;

    .line 303
    .line 304
    invoke-static {v13, v11}, Luc/J;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 305
    .line 306
    .line 307
    move-result v11

    .line 308
    if-eqz v11, :cond_7

    .line 309
    .line 310
    iput-object v9, v0, Luc/M$b;->g:Ljava/lang/Object;

    .line 311
    .line 312
    iput-object v4, v0, Luc/M$b;->a:Ljava/lang/Object;

    .line 313
    .line 314
    iput-object v10, v0, Luc/M$b;->b:Ljava/lang/Object;

    .line 315
    .line 316
    iput v7, v0, Luc/M$b;->f:I

    .line 317
    .line 318
    invoke-virtual {v9, v13, v0}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v7

    .line 322
    if-ne v7, v3, :cond_7

    .line 323
    .line 324
    return-object v3

    .line 325
    :cond_a
    :goto_2
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 326
    .line 327
    .line 328
    move-result v10

    .line 329
    xor-int/2addr v10, v2

    .line 330
    if-eqz v10, :cond_10

    .line 331
    .line 332
    invoke-virtual {v7}, Lcc/k;->last()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v10

    .line 336
    check-cast v10, Luc/A;

    .line 337
    .line 338
    invoke-virtual {v10}, Luc/A;->a()Ljava/util/Iterator;

    .line 339
    .line 340
    .line 341
    move-result-object v10

    .line 342
    invoke-static {v10}, Lzc/L;->m(Ljava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 346
    .line 347
    .line 348
    move-result v11

    .line 349
    if-eqz v11, :cond_f

    .line 350
    .line 351
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v10

    .line 355
    check-cast v10, Luc/A;

    .line 356
    .line 357
    iget-object v11, v0, Luc/M$b;->h:Luc/M;

    .line 358
    .line 359
    invoke-virtual {v10}, Luc/A;->d()Ljava/nio/file/Path;

    .line 360
    .line 361
    .line 362
    move-result-object v12

    .line 363
    invoke-static {v11}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 364
    .line 365
    .line 366
    move-result-object v13

    .line 367
    array-length v14, v13

    .line 368
    invoke-static {v13, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v13

    .line 372
    check-cast v13, [Ljava/nio/file/LinkOption;

    .line 373
    .line 374
    array-length v14, v13

    .line 375
    invoke-static {v13, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v13

    .line 379
    check-cast v13, [Ljava/nio/file/LinkOption;

    .line 380
    .line 381
    invoke-static {v12, v13}, Luc/c;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 382
    .line 383
    .line 384
    move-result v13

    .line 385
    if-eqz v13, :cond_e

    .line 386
    .line 387
    invoke-static {v10}, Luc/Q;->a(Luc/A;)Z

    .line 388
    .line 389
    .line 390
    move-result v13

    .line 391
    if-nez v13, :cond_d

    .line 392
    .line 393
    invoke-static {v11}, Luc/M;->d(Luc/M;)Z

    .line 394
    .line 395
    .line 396
    move-result v13

    .line 397
    if-eqz v13, :cond_c

    .line 398
    .line 399
    iput-object v9, v0, Luc/M$b;->g:Ljava/lang/Object;

    .line 400
    .line 401
    iput-object v7, v0, Luc/M$b;->a:Ljava/lang/Object;

    .line 402
    .line 403
    iput-object v4, v0, Luc/M$b;->b:Ljava/lang/Object;

    .line 404
    .line 405
    iput-object v10, v0, Luc/M$b;->c:Ljava/lang/Object;

    .line 406
    .line 407
    iput-object v11, v0, Luc/M$b;->d:Ljava/lang/Object;

    .line 408
    .line 409
    iput-object v12, v0, Luc/M$b;->e:Ljava/lang/Object;

    .line 410
    .line 411
    iput v6, v0, Luc/M$b;->f:I

    .line 412
    .line 413
    invoke-virtual {v9, v12, v0}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v13

    .line 417
    if-ne v13, v3, :cond_b

    .line 418
    .line 419
    return-object v3

    .line 420
    :cond_b
    move-object/from16 v16, v10

    .line 421
    .line 422
    move-object v10, v4

    .line 423
    move-object v4, v12

    .line 424
    move-object v12, v9

    .line 425
    move-object/from16 v9, v16

    .line 426
    .line 427
    move-object/from16 v17, v11

    .line 428
    .line 429
    move-object v11, v7

    .line 430
    move-object/from16 v7, v17

    .line 431
    .line 432
    :goto_3
    move-object/from16 v16, v12

    .line 433
    .line 434
    move-object v12, v4

    .line 435
    move-object v4, v10

    .line 436
    move-object v10, v9

    .line 437
    move-object/from16 v9, v16

    .line 438
    .line 439
    move-object/from16 v17, v11

    .line 440
    .line 441
    move-object v11, v7

    .line 442
    move-object/from16 v7, v17

    .line 443
    .line 444
    :cond_c
    invoke-static {v11}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 445
    .line 446
    .line 447
    move-result-object v11

    .line 448
    array-length v13, v11

    .line 449
    invoke-static {v11, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v11

    .line 453
    check-cast v11, [Ljava/nio/file/LinkOption;

    .line 454
    .line 455
    array-length v13, v11

    .line 456
    invoke-static {v11, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v11

    .line 460
    check-cast v11, [Ljava/nio/file/LinkOption;

    .line 461
    .line 462
    invoke-static {v12, v11}, Luc/c;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 463
    .line 464
    .line 465
    move-result v11

    .line 466
    if-eqz v11, :cond_a

    .line 467
    .line 468
    invoke-virtual {v4, v10}, Luc/j;->c(Luc/A;)Ljava/util/List;

    .line 469
    .line 470
    .line 471
    move-result-object v11

    .line 472
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 473
    .line 474
    .line 475
    move-result-object v11

    .line 476
    invoke-virtual {v10, v11}, Luc/A;->e(Ljava/util/Iterator;)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v7, v10}, Lcc/k;->addLast(Ljava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    goto/16 :goto_2

    .line 483
    .line 484
    :cond_d
    invoke-static {}, Luc/L;->a()V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v1

    .line 491
    invoke-static {v1}, Luc/K;->a(Ljava/lang/String;)Ljava/nio/file/FileSystemLoopException;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    throw v1

    .line 496
    :cond_e
    invoke-static {}, Luc/d;->a()Ljava/nio/file/LinkOption;

    .line 497
    .line 498
    .line 499
    move-result-object v10

    .line 500
    new-array v11, v2, [Ljava/nio/file/LinkOption;

    .line 501
    .line 502
    aput-object v10, v11, v1

    .line 503
    .line 504
    invoke-static {v11, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object v10

    .line 508
    check-cast v10, [Ljava/nio/file/LinkOption;

    .line 509
    .line 510
    invoke-static {v12, v10}, Luc/J;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 511
    .line 512
    .line 513
    move-result v10

    .line 514
    if-eqz v10, :cond_a

    .line 515
    .line 516
    iput-object v9, v0, Luc/M$b;->g:Ljava/lang/Object;

    .line 517
    .line 518
    iput-object v7, v0, Luc/M$b;->a:Ljava/lang/Object;

    .line 519
    .line 520
    iput-object v4, v0, Luc/M$b;->b:Ljava/lang/Object;

    .line 521
    .line 522
    iput-object v8, v0, Luc/M$b;->c:Ljava/lang/Object;

    .line 523
    .line 524
    iput-object v8, v0, Luc/M$b;->d:Ljava/lang/Object;

    .line 525
    .line 526
    iput-object v8, v0, Luc/M$b;->e:Ljava/lang/Object;

    .line 527
    .line 528
    iput v5, v0, Luc/M$b;->f:I

    .line 529
    .line 530
    invoke-virtual {v9, v12, v0}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v10

    .line 534
    if-ne v10, v3, :cond_a

    .line 535
    .line 536
    return-object v3

    .line 537
    :cond_f
    invoke-virtual {v7}, Lcc/k;->removeLast()Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    goto/16 :goto_2

    .line 541
    .line 542
    :cond_10
    sget-object v1, Lac/T0;->a:Lac/T0;

    .line 543
    .line 544
    return-object v1
.end method
