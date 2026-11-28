.class public final Landroidx/paging/C$b;
.super Landroidx/paging/C;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/C;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/C<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final g:Landroidx/paging/C$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/C$b<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LT4/D;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/paging/n0<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final c:I

.field public final d:I

.field public final e:Landroidx/paging/y;

.field public final f:Landroidx/paging/y;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    sget-object v0, Landroidx/paging/n0;->e:Landroidx/paging/n0;

    .line 2
    .line 3
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    new-instance v6, Landroidx/paging/y;

    .line 8
    .line 9
    sget-object v0, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 10
    .line 11
    sget-object v1, Landroidx/paging/x$c;->b:Landroidx/paging/x$c;

    .line 12
    .line 13
    invoke-direct {v6, v0, v1, v1}, Landroidx/paging/y;-><init>(Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Landroidx/paging/C$b;

    .line 17
    .line 18
    sget-object v2, LT4/D;->REFRESH:LT4/D;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    invoke-direct/range {v1 .. v7}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 24
    .line 25
    .line 26
    sput-object v1, Landroidx/paging/C$b;->g:Landroidx/paging/C$b;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/D;",
            "Ljava/util/List<",
            "Landroidx/paging/n0<",
            "TT;>;>;II",
            "Landroidx/paging/y;",
            "Landroidx/paging/y;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/paging/C;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/paging/C$b;->a:LT4/D;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Landroidx/paging/C$b;->c:I

    .line 9
    .line 10
    iput p4, p0, Landroidx/paging/C$b;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 13
    .line 14
    iput-object p6, p0, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 15
    .line 16
    sget-object p0, LT4/D;->APPEND:LT4/D;

    .line 17
    .line 18
    if-eq p1, p0, :cond_1

    .line 19
    .line 20
    if-ltz p3, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string p0, "Prepend insert defining placeholdersBefore must be > 0, but was "

    .line 24
    .line 25
    invoke-static {p3, p0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    :goto_0
    sget-object p0, LT4/D;->PREPEND:LT4/D;

    .line 40
    .line 41
    if-eq p1, p0, :cond_3

    .line 42
    .line 43
    if-ltz p4, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const-string p0, "Append insert defining placeholdersAfter must be > 0, but was "

    .line 47
    .line 48
    invoke-static {p4, p0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p1

    .line 62
    :cond_3
    :goto_1
    sget-object p0, LT4/D;->REFRESH:LT4/D;

    .line 63
    .line 64
    if-ne p1, p0, :cond_5

    .line 65
    .line 66
    check-cast p2, Ljava/util/Collection;

    .line 67
    .line 68
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-nez p0, :cond_4

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 76
    .line 77
    const-string p1, "Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself."

    .line 78
    .line 79
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p0

    .line 83
    :cond_5
    :goto_2
    return-void
.end method


# virtual methods
.method public final a(LE7/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Landroidx/paging/D;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Landroidx/paging/D;

    .line 11
    .line 12
    iget v3, v2, Landroidx/paging/D;->H:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Landroidx/paging/D;->H:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Landroidx/paging/D;

    .line 25
    .line 26
    check-cast v1, Lgi/c;

    .line 27
    .line 28
    invoke-direct {v2, v0, v1}, Landroidx/paging/D;-><init>(Landroidx/paging/C$b;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v1, v2, Landroidx/paging/D;->x:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v4, v2, Landroidx/paging/D;->H:I

    .line 36
    .line 37
    const/16 v5, 0xa

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    if-ne v4, v6, :cond_1

    .line 43
    .line 44
    iget-object v0, v2, Landroidx/paging/D;->l:Ljava/util/Collection;

    .line 45
    .line 46
    check-cast v0, Ljava/util/Collection;

    .line 47
    .line 48
    iget-object v4, v2, Landroidx/paging/D;->k:Ljava/util/Collection;

    .line 49
    .line 50
    check-cast v4, Ljava/util/Collection;

    .line 51
    .line 52
    iget-object v7, v2, Landroidx/paging/D;->j:Ljava/util/Iterator;

    .line 53
    .line 54
    iget-object v8, v2, Landroidx/paging/D;->h:Ljava/util/Collection;

    .line 55
    .line 56
    check-cast v8, Ljava/util/Collection;

    .line 57
    .line 58
    iget-object v9, v2, Landroidx/paging/D;->g:[I

    .line 59
    .line 60
    iget-object v10, v2, Landroidx/paging/D;->f:Landroidx/paging/n0;

    .line 61
    .line 62
    iget-object v11, v2, Landroidx/paging/D;->e:Ljava/util/Iterator;

    .line 63
    .line 64
    iget-object v12, v2, Landroidx/paging/D;->d:Ljava/util/Collection;

    .line 65
    .line 66
    check-cast v12, Ljava/util/Collection;

    .line 67
    .line 68
    iget-object v13, v2, Landroidx/paging/D;->c:LT4/D;

    .line 69
    .line 70
    iget-object v14, v2, Landroidx/paging/D;->b:Landroidx/paging/C$b;

    .line 71
    .line 72
    iget-object v15, v2, Landroidx/paging/D;->a:Loi/p;

    .line 73
    .line 74
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    move-object/from16 v16, v7

    .line 78
    .line 79
    move-object v7, v2

    .line 80
    move-object v2, v15

    .line 81
    move-object v15, v10

    .line 82
    move-object v10, v13

    .line 83
    move-object v13, v8

    .line 84
    move-object v8, v12

    .line 85
    move-object/from16 v12, v16

    .line 86
    .line 87
    goto/16 :goto_3

    .line 88
    .line 89
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 92
    .line 93
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v0

    .line 97
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, v0, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 101
    .line 102
    check-cast v1, Ljava/lang/Iterable;

    .line 103
    .line 104
    new-instance v4, Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-static {v1, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    invoke-direct {v4, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    iget-object v7, v0, Landroidx/paging/C$b;->a:LT4/D;

    .line 118
    .line 119
    move-object v9, v7

    .line 120
    move-object v7, v4

    .line 121
    move-object v4, v2

    .line 122
    move-object v2, v1

    .line 123
    move-object/from16 v1, p1

    .line 124
    .line 125
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    if-eqz v8, :cond_5

    .line 130
    .line 131
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    check-cast v8, Landroidx/paging/n0;

    .line 136
    .line 137
    iget-object v10, v8, Landroidx/paging/n0;->a:[I

    .line 138
    .line 139
    iget-object v11, v8, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 140
    .line 141
    check-cast v11, Ljava/lang/Iterable;

    .line 142
    .line 143
    new-instance v12, Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-static {v11, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 146
    .line 147
    .line 148
    move-result v13

    .line 149
    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 153
    .line 154
    .line 155
    move-result-object v11

    .line 156
    move-object v13, v10

    .line 157
    move-object v10, v9

    .line 158
    move-object v9, v13

    .line 159
    move-object v13, v8

    .line 160
    move-object v8, v7

    .line 161
    move-object v7, v4

    .line 162
    move-object v4, v2

    .line 163
    move-object v2, v1

    .line 164
    move-object v1, v0

    .line 165
    move-object v0, v8

    .line 166
    :goto_2
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 167
    .line 168
    .line 169
    move-result v14

    .line 170
    if-eqz v14, :cond_4

    .line 171
    .line 172
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v14

    .line 176
    iput-object v2, v7, Landroidx/paging/D;->a:Loi/p;

    .line 177
    .line 178
    iput-object v1, v7, Landroidx/paging/D;->b:Landroidx/paging/C$b;

    .line 179
    .line 180
    iput-object v10, v7, Landroidx/paging/D;->c:LT4/D;

    .line 181
    .line 182
    move-object v15, v8

    .line 183
    check-cast v15, Ljava/util/Collection;

    .line 184
    .line 185
    iput-object v15, v7, Landroidx/paging/D;->d:Ljava/util/Collection;

    .line 186
    .line 187
    iput-object v4, v7, Landroidx/paging/D;->e:Ljava/util/Iterator;

    .line 188
    .line 189
    iput-object v13, v7, Landroidx/paging/D;->f:Landroidx/paging/n0;

    .line 190
    .line 191
    iput-object v9, v7, Landroidx/paging/D;->g:[I

    .line 192
    .line 193
    move-object v15, v12

    .line 194
    check-cast v15, Ljava/util/Collection;

    .line 195
    .line 196
    iput-object v15, v7, Landroidx/paging/D;->h:Ljava/util/Collection;

    .line 197
    .line 198
    iput-object v11, v7, Landroidx/paging/D;->j:Ljava/util/Iterator;

    .line 199
    .line 200
    iput-object v15, v7, Landroidx/paging/D;->k:Ljava/util/Collection;

    .line 201
    .line 202
    move-object v15, v0

    .line 203
    check-cast v15, Ljava/util/Collection;

    .line 204
    .line 205
    iput-object v15, v7, Landroidx/paging/D;->l:Ljava/util/Collection;

    .line 206
    .line 207
    iput v6, v7, Landroidx/paging/D;->H:I

    .line 208
    .line 209
    invoke-interface {v2, v14, v7}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v14

    .line 213
    if-ne v14, v3, :cond_3

    .line 214
    .line 215
    return-object v3

    .line 216
    :cond_3
    move-object v15, v14

    .line 217
    move-object v14, v1

    .line 218
    move-object v1, v15

    .line 219
    move-object v15, v13

    .line 220
    move-object v13, v12

    .line 221
    move-object v12, v11

    .line 222
    move-object v11, v4

    .line 223
    move-object v4, v13

    .line 224
    :goto_3
    invoke-interface {v4, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-object v4, v11

    .line 228
    move-object v11, v12

    .line 229
    move-object v12, v13

    .line 230
    move-object v1, v14

    .line 231
    move-object v13, v15

    .line 232
    goto :goto_2

    .line 233
    :cond_4
    check-cast v12, Ljava/util/List;

    .line 234
    .line 235
    iget v11, v13, Landroidx/paging/n0;->c:I

    .line 236
    .line 237
    new-instance v14, Landroidx/paging/n0;

    .line 238
    .line 239
    iget-object v13, v13, Landroidx/paging/n0;->d:Ljava/util/List;

    .line 240
    .line 241
    invoke-direct {v14, v9, v12, v11, v13}, Landroidx/paging/n0;-><init>([ILjava/util/List;ILjava/util/List;)V

    .line 242
    .line 243
    .line 244
    invoke-interface {v0, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-object v0, v1

    .line 248
    move-object v1, v2

    .line 249
    move-object v2, v4

    .line 250
    move-object v4, v7

    .line 251
    move-object v7, v8

    .line 252
    move-object v9, v10

    .line 253
    goto/16 :goto_1

    .line 254
    .line 255
    :cond_5
    move-object v10, v7

    .line 256
    check-cast v10, Ljava/util/List;

    .line 257
    .line 258
    iget v11, v0, Landroidx/paging/C$b;->c:I

    .line 259
    .line 260
    new-instance v8, Landroidx/paging/C$b;

    .line 261
    .line 262
    iget-object v13, v0, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 263
    .line 264
    iget-object v14, v0, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 265
    .line 266
    iget v12, v0, Landroidx/paging/C$b;->d:I

    .line 267
    .line 268
    invoke-direct/range {v8 .. v14}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 269
    .line 270
    .line 271
    return-object v8
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/paging/C$b;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/paging/C$b;

    .line 12
    .line 13
    iget-object v1, p1, Landroidx/paging/C$b;->a:LT4/D;

    .line 14
    .line 15
    iget-object v3, p0, Landroidx/paging/C$b;->a:LT4/D;

    .line 16
    .line 17
    if-eq v3, v1, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 21
    .line 22
    iget-object v3, p1, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget v1, p0, Landroidx/paging/C$b;->c:I

    .line 32
    .line 33
    iget v3, p1, Landroidx/paging/C$b;->c:I

    .line 34
    .line 35
    if-eq v1, v3, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iget v1, p0, Landroidx/paging/C$b;->d:I

    .line 39
    .line 40
    iget v3, p1, Landroidx/paging/C$b;->d:I

    .line 41
    .line 42
    if-eq v1, v3, :cond_5

    .line 43
    .line 44
    return v2

    .line 45
    :cond_5
    iget-object v1, p0, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 46
    .line 47
    iget-object v3, p1, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 48
    .line 49
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_6

    .line 54
    .line 55
    return v2

    .line 56
    :cond_6
    iget-object p0, p0, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 57
    .line 58
    iget-object p1, p1, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 59
    .line 60
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-nez p0, :cond_7

    .line 65
    .line 66
    return v2

    .line 67
    :cond_7
    return v0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/paging/C$b;->a:LT4/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/i;->d(IILjava/util/List;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, Landroidx/paging/C$b;->c:I

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget v2, p0, Landroidx/paging/C$b;->d:I

    .line 23
    .line 24
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v2, p0, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 29
    .line 30
    invoke-virtual {v2}, Landroidx/paging/y;->hashCode()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    add-int/2addr v2, v0

    .line 35
    mul-int/2addr v2, v1

    .line 36
    iget-object p0, p0, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 37
    .line 38
    if-nez p0, :cond_0

    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p0}, Landroidx/paging/y;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    :goto_0
    add-int/2addr v2, p0

    .line 47
    return v2
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Ljava/lang/Iterable;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Landroidx/paging/n0;

    .line 22
    .line 23
    iget-object v3, v3, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    add-int/2addr v2, v3

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string v1, "none"

    .line 32
    .line 33
    const/4 v3, -0x1

    .line 34
    iget v4, p0, Landroidx/paging/C$b;->c:I

    .line 35
    .line 36
    if-eq v4, v3, :cond_1

    .line 37
    .line 38
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move-object v4, v1

    .line 44
    :goto_1
    iget v5, p0, Landroidx/paging/C$b;->d:I

    .line 45
    .line 46
    if-eq v5, v3, :cond_2

    .line 47
    .line 48
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :cond_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v5, "PageEvent.Insert for "

    .line 55
    .line 56
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v5, p0, Landroidx/paging/C$b;->a:LT4/D;

    .line 60
    .line 61
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v5, ", with "

    .line 65
    .line 66
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v2, " items (\n                    |   first item: "

    .line 73
    .line 74
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Landroidx/paging/n0;

    .line 82
    .line 83
    const/4 v5, 0x0

    .line 84
    if-eqz v2, :cond_3

    .line 85
    .line 86
    iget-object v2, v2, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 87
    .line 88
    if-eqz v2, :cond_3

    .line 89
    .line 90
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    move-object v2, v5

    .line 96
    :goto_2
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v2, "\n                    |   last item: "

    .line 100
    .line 101
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-static {v0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Landroidx/paging/n0;

    .line 109
    .line 110
    if-eqz v0, :cond_4

    .line 111
    .line 112
    iget-object v0, v0, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 113
    .line 114
    if-eqz v0, :cond_4

    .line 115
    .line 116
    invoke-static {v0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    :cond_4
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v0, "\n                    |   placeholdersBefore: "

    .line 124
    .line 125
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v0, "\n                    |   placeholdersAfter: "

    .line 132
    .line 133
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v0, "\n                    |   sourceLoadStates: "

    .line 140
    .line 141
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    iget-object v0, p0, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 145
    .line 146
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v0, "\n                    "

    .line 150
    .line 151
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    iget-object p0, p0, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 159
    .line 160
    if-eqz p0, :cond_5

    .line 161
    .line 162
    new-instance v1, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v0, "|   mediatorLoadStates: "

    .line 171
    .line 172
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const/16 p0, 0xa

    .line 179
    .line 180
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 188
    .line 189
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    const-string v0, "|)"

    .line 196
    .line 197
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    invoke-static {p0}, LGj/s;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    return-object p0
.end method
