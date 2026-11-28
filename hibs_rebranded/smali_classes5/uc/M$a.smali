.class public final Luc/M$a;
.super Lmc/k;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Luc/M;->g()Ljava/util/Iterator;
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
    value = "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,177:1\n45#2,15:178\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n98#1:178,15\n*E\n"
.end annotation

.annotation runtime Lmc/f;
    c = "kotlin.io.path.PathTreeWalk$bfsIterator$1"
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
        0x1
    }
    l = {
        0xb8,
        0xbe
    }
    m = "invokeSuspend"
    n = {
        "$this$iterator",
        "queue",
        "entriesReader",
        "pathNode",
        "this_$iv",
        "path$iv",
        "$this$iterator",
        "queue",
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
        "L$2"
    }
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,177:1\n45#2,15:178\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n98#1:178,15\n*E\n"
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
            "Luc/M$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Luc/M$a;->h:Luc/M;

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
    new-instance v0, Luc/M$a;

    .line 2
    .line 3
    iget-object v1, p0, Luc/M$a;->h:Luc/M;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Luc/M$a;-><init>(Luc/M;Ljc/d;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Luc/M$a;->g:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Luc/M$a;->create(Ljava/lang/Object;Ljc/d;)Ljc/d;

    move-result-object p1

    check-cast p1, Luc/M$a;

    sget-object p2, Lac/T0;->a:Lac/T0;

    invoke-virtual {p1, p2}, Luc/M$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LKc/o;

    check-cast p2, Ljc/d;

    invoke-virtual {p0, p1, p2}, Luc/M$a;->invoke(LKc/o;Ljc/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget v2, p0, Luc/M$a;->f:I

    .line 7
    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    if-eq v2, v0, :cond_1

    .line 13
    .line 14
    if-ne v2, v3, :cond_0

    .line 15
    .line 16
    iget-object v2, p0, Luc/M$a;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v2, Luc/j;

    .line 19
    .line 20
    iget-object v5, p0, Luc/M$a;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v5, Lcc/k;

    .line 23
    .line 24
    iget-object v6, p0, Luc/M$a;->g:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v6, LKc/o;

    .line 27
    .line 28
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 35
    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_1
    iget-object v2, p0, Luc/M$a;->e:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-static {v2}, LN3/j;->a(Ljava/lang/Object;)Ljava/nio/file/Path;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iget-object v5, p0, Luc/M$a;->d:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v5, Luc/M;

    .line 49
    .line 50
    iget-object v6, p0, Luc/M$a;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v6, Luc/A;

    .line 53
    .line 54
    iget-object v7, p0, Luc/M$a;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v7, Luc/j;

    .line 57
    .line 58
    iget-object v8, p0, Luc/M$a;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v8, Lcc/k;

    .line 61
    .line 62
    iget-object v9, p0, Luc/M$a;->g:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v9, LKc/o;

    .line 65
    .line 66
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Luc/M$a;->g:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, LKc/o;

    .line 77
    .line 78
    new-instance v2, Lcc/k;

    .line 79
    .line 80
    invoke-direct {v2}, Lcc/k;-><init>()V

    .line 81
    .line 82
    .line 83
    new-instance v5, Luc/j;

    .line 84
    .line 85
    iget-object v6, p0, Luc/M$a;->h:Luc/M;

    .line 86
    .line 87
    invoke-static {v6}, Luc/M;->c(Luc/M;)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    invoke-direct {v5, v6}, Luc/j;-><init>(Z)V

    .line 92
    .line 93
    .line 94
    new-instance v6, Luc/A;

    .line 95
    .line 96
    iget-object v7, p0, Luc/M$a;->h:Luc/M;

    .line 97
    .line 98
    invoke-static {v7}, Luc/M;->f(Luc/M;)Ljava/nio/file/Path;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    iget-object v8, p0, Luc/M$a;->h:Luc/M;

    .line 103
    .line 104
    invoke-static {v8}, Luc/M;->f(Luc/M;)Ljava/nio/file/Path;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    iget-object v9, p0, Luc/M$a;->h:Luc/M;

    .line 109
    .line 110
    invoke-static {v9}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    invoke-static {v8, v9}, Luc/Q;->b(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    invoke-direct {v6, v7, v8, v4}, Luc/A;-><init>(Ljava/nio/file/Path;Ljava/lang/Object;Luc/A;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v6}, Lcc/k;->addLast(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    move-object v6, p1

    .line 125
    move-object v11, v5

    .line 126
    move-object v5, v2

    .line 127
    move-object v2, v11

    .line 128
    :cond_3
    :goto_0
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    xor-int/2addr p1, v0

    .line 133
    if-eqz p1, :cond_8

    .line 134
    .line 135
    invoke-virtual {v5}, Lcc/k;->removeFirst()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    check-cast p1, Luc/A;

    .line 140
    .line 141
    iget-object v7, p0, Luc/M$a;->h:Luc/M;

    .line 142
    .line 143
    invoke-virtual {p1}, Luc/A;->d()Ljava/nio/file/Path;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    invoke-static {v7}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    array-length v10, v9

    .line 152
    invoke-static {v9, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    check-cast v9, [Ljava/nio/file/LinkOption;

    .line 157
    .line 158
    array-length v10, v9

    .line 159
    invoke-static {v9, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    check-cast v9, [Ljava/nio/file/LinkOption;

    .line 164
    .line 165
    invoke-static {v8, v9}, Luc/c;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    if-eqz v9, :cond_7

    .line 170
    .line 171
    invoke-static {p1}, Luc/Q;->a(Luc/A;)Z

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    if-nez v9, :cond_6

    .line 176
    .line 177
    invoke-static {v7}, Luc/M;->d(Luc/M;)Z

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    if-eqz v9, :cond_5

    .line 182
    .line 183
    iput-object v6, p0, Luc/M$a;->g:Ljava/lang/Object;

    .line 184
    .line 185
    iput-object v5, p0, Luc/M$a;->a:Ljava/lang/Object;

    .line 186
    .line 187
    iput-object v2, p0, Luc/M$a;->b:Ljava/lang/Object;

    .line 188
    .line 189
    iput-object p1, p0, Luc/M$a;->c:Ljava/lang/Object;

    .line 190
    .line 191
    iput-object v7, p0, Luc/M$a;->d:Ljava/lang/Object;

    .line 192
    .line 193
    iput-object v8, p0, Luc/M$a;->e:Ljava/lang/Object;

    .line 194
    .line 195
    iput v0, p0, Luc/M$a;->f:I

    .line 196
    .line 197
    invoke-virtual {v6, v8, p0}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    if-ne v9, v1, :cond_4

    .line 202
    .line 203
    return-object v1

    .line 204
    :cond_4
    move-object v9, v6

    .line 205
    move-object v6, p1

    .line 206
    move-object v11, v7

    .line 207
    move-object v7, v2

    .line 208
    move-object v2, v8

    .line 209
    move-object v8, v5

    .line 210
    move-object v5, v11

    .line 211
    :goto_1
    move-object p1, v6

    .line 212
    move-object v6, v9

    .line 213
    move-object v11, v8

    .line 214
    move-object v8, v2

    .line 215
    move-object v2, v7

    .line 216
    move-object v7, v5

    .line 217
    move-object v5, v11

    .line 218
    :cond_5
    invoke-static {v7}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    array-length v9, v7

    .line 223
    invoke-static {v7, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v7

    .line 227
    check-cast v7, [Ljava/nio/file/LinkOption;

    .line 228
    .line 229
    array-length v9, v7

    .line 230
    invoke-static {v7, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    check-cast v7, [Ljava/nio/file/LinkOption;

    .line 235
    .line 236
    invoke-static {v8, v7}, Luc/c;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    if-eqz v7, :cond_3

    .line 241
    .line 242
    invoke-virtual {v2, p1}, Luc/j;->c(Luc/A;)Ljava/util/List;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {v5, p1}, Lcc/k;->addAll(Ljava/util/Collection;)Z

    .line 247
    .line 248
    .line 249
    goto :goto_0

    .line 250
    :cond_6
    invoke-static {}, Luc/L;->a()V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-static {p1}, Luc/K;->a(Ljava/lang/String;)Ljava/nio/file/FileSystemLoopException;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    throw p1

    .line 262
    :cond_7
    invoke-static {}, Luc/d;->a()Ljava/nio/file/LinkOption;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    new-array v7, v0, [Ljava/nio/file/LinkOption;

    .line 267
    .line 268
    const/4 v9, 0x0

    .line 269
    aput-object p1, v7, v9

    .line 270
    .line 271
    invoke-static {v7, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    check-cast p1, [Ljava/nio/file/LinkOption;

    .line 276
    .line 277
    invoke-static {v8, p1}, Luc/J;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 278
    .line 279
    .line 280
    move-result p1

    .line 281
    if-eqz p1, :cond_3

    .line 282
    .line 283
    iput-object v6, p0, Luc/M$a;->g:Ljava/lang/Object;

    .line 284
    .line 285
    iput-object v5, p0, Luc/M$a;->a:Ljava/lang/Object;

    .line 286
    .line 287
    iput-object v2, p0, Luc/M$a;->b:Ljava/lang/Object;

    .line 288
    .line 289
    iput-object v4, p0, Luc/M$a;->c:Ljava/lang/Object;

    .line 290
    .line 291
    iput-object v4, p0, Luc/M$a;->d:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v4, p0, Luc/M$a;->e:Ljava/lang/Object;

    .line 294
    .line 295
    iput v3, p0, Luc/M$a;->f:I

    .line 296
    .line 297
    invoke-virtual {v6, v8, p0}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object p1

    .line 301
    if-ne p1, v1, :cond_3

    .line 302
    .line 303
    return-object v1

    .line 304
    :cond_8
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 305
    .line 306
    return-object p1
.end method
