.class public final LRj/n$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LRj/n;->a(LQj/h;Lkotlin/coroutines/Continuation;Loi/a;Loi/q;[LQj/g;)Ljava/lang/Object;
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
    c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2"
    f = "Combine.kt"
    l = {
        0x33,
        0x49,
        0x4c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LPj/h;

.field public b:[B

.field public c:I

.field public d:I

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:[LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LQj/g<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "[",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lgi/i;

.field public final synthetic k:LQj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/h<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQj/h;Lkotlin/coroutines/Continuation;Loi/a;Loi/q;[LQj/g;)V
    .locals 0

    .line 1
    iput-object p5, p0, LRj/n$a;->g:[LQj/g;

    .line 2
    .line 3
    iput-object p3, p0, LRj/n$a;->h:Loi/a;

    .line 4
    .line 5
    check-cast p4, Lgi/i;

    .line 6
    .line 7
    iput-object p4, p0, LRj/n$a;->j:Lgi/i;

    .line 8
    .line 9
    iput-object p1, p0, LRj/n$a;->k:LQj/h;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LRj/n$a;

    .line 2
    .line 3
    iget-object v4, p0, LRj/n$a;->j:Lgi/i;

    .line 4
    .line 5
    iget-object v3, p0, LRj/n$a;->h:Loi/a;

    .line 6
    .line 7
    iget-object v5, p0, LRj/n$a;->g:[LQj/g;

    .line 8
    .line 9
    iget-object v1, p0, LRj/n$a;->k:LQj/h;

    .line 10
    .line 11
    move-object v2, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LRj/n$a;-><init>(LQj/h;Lkotlin/coroutines/Continuation;Loi/a;Loi/q;[LQj/g;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LRj/n$a;->f:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, LRj/n$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LRj/n$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LRj/n$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LRj/n$a;->e:I

    .line 6
    .line 7
    sget-object v3, LRj/u;->b:LUj/y;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x2

    .line 13
    if-eqz v2, :cond_3

    .line 14
    .line 15
    if-eq v2, v4, :cond_2

    .line 16
    .line 17
    if-eq v2, v7, :cond_1

    .line 18
    .line 19
    if-ne v2, v5, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :cond_1
    :goto_0
    iget v2, v0, LRj/n$a;->d:I

    .line 31
    .line 32
    iget v8, v0, LRj/n$a;->c:I

    .line 33
    .line 34
    iget-object v9, v0, LRj/n$a;->b:[B

    .line 35
    .line 36
    iget-object v10, v0, LRj/n$a;->a:LPj/h;

    .line 37
    .line 38
    iget-object v11, v0, LRj/n$a;->f:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v11, [Ljava/lang/Object;

    .line 41
    .line 42
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object/from16 v18, v11

    .line 46
    .line 47
    move v11, v2

    .line 48
    move-object v2, v9

    .line 49
    move-object/from16 v9, v18

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    iget v2, v0, LRj/n$a;->d:I

    .line 53
    .line 54
    iget v8, v0, LRj/n$a;->c:I

    .line 55
    .line 56
    iget-object v9, v0, LRj/n$a;->b:[B

    .line 57
    .line 58
    iget-object v10, v0, LRj/n$a;->a:LPj/h;

    .line 59
    .line 60
    iget-object v11, v0, LRj/n$a;->f:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v11, [Ljava/lang/Object;

    .line 63
    .line 64
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object/from16 v12, p1

    .line 68
    .line 69
    check-cast v12, LPj/l;

    .line 70
    .line 71
    iget-object v12, v12, LPj/l;->a:Ljava/lang/Object;

    .line 72
    .line 73
    move-object/from16 v18, v11

    .line 74
    .line 75
    move v11, v2

    .line 76
    move-object v2, v9

    .line 77
    move-object/from16 v9, v18

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object v2, v0, LRj/n$a;->f:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v2, LNj/G;

    .line 86
    .line 87
    iget-object v8, v0, LRj/n$a;->g:[LQj/g;

    .line 88
    .line 89
    array-length v8, v8

    .line 90
    if-nez v8, :cond_4

    .line 91
    .line 92
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_4
    new-array v9, v8, [Ljava/lang/Object;

    .line 96
    .line 97
    invoke-static {v9, v3, v6, v8}, Lla/f0;->v([Ljava/lang/Object;LUj/y;II)V

    .line 98
    .line 99
    .line 100
    const/4 v10, 0x6

    .line 101
    const/4 v11, 0x0

    .line 102
    invoke-static {v8, v10, v11}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 103
    .line 104
    .line 105
    move-result-object v16

    .line 106
    new-instance v15, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 107
    .line 108
    invoke-direct {v15, v8}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 109
    .line 110
    .line 111
    move v14, v6

    .line 112
    :goto_1
    if-ge v14, v8, :cond_5

    .line 113
    .line 114
    new-instance v12, LRj/n$a$a;

    .line 115
    .line 116
    iget-object v13, v0, LRj/n$a;->g:[LQj/g;

    .line 117
    .line 118
    const/16 v17, 0x0

    .line 119
    .line 120
    invoke-direct/range {v12 .. v17}, LRj/n$a$a;-><init>([LQj/g;ILjava/util/concurrent/atomic/AtomicInteger;LPj/c;Lkotlin/coroutines/Continuation;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v2, v11, v11, v12, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 124
    .line 125
    .line 126
    add-int/lit8 v14, v14, 0x1

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_5
    new-array v2, v8, [B

    .line 130
    .line 131
    move v11, v6

    .line 132
    move-object/from16 v10, v16

    .line 133
    .line 134
    :cond_6
    :goto_2
    add-int/2addr v11, v4

    .line 135
    int-to-byte v11, v11

    .line 136
    iput-object v9, v0, LRj/n$a;->f:Ljava/lang/Object;

    .line 137
    .line 138
    iput-object v10, v0, LRj/n$a;->a:LPj/h;

    .line 139
    .line 140
    iput-object v2, v0, LRj/n$a;->b:[B

    .line 141
    .line 142
    iput v8, v0, LRj/n$a;->c:I

    .line 143
    .line 144
    iput v11, v0, LRj/n$a;->d:I

    .line 145
    .line 146
    iput v4, v0, LRj/n$a;->e:I

    .line 147
    .line 148
    invoke-interface {v10, v0}, LPj/v;->s(LRj/n$a;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v12

    .line 152
    if-ne v12, v1, :cond_7

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_7
    :goto_3
    invoke-static {v12}, LPj/l;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v12

    .line 159
    check-cast v12, Lbi/A;

    .line 160
    .line 161
    if-nez v12, :cond_8

    .line 162
    .line 163
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object v0

    .line 166
    :cond_8
    iget v13, v12, Lbi/A;->a:I

    .line 167
    .line 168
    aget-object v14, v9, v13

    .line 169
    .line 170
    iget-object v12, v12, Lbi/A;->b:Ljava/lang/Object;

    .line 171
    .line 172
    aput-object v12, v9, v13

    .line 173
    .line 174
    if-ne v14, v3, :cond_9

    .line 175
    .line 176
    add-int/lit8 v8, v8, -0x1

    .line 177
    .line 178
    :cond_9
    aget-byte v12, v2, v13

    .line 179
    .line 180
    if-eq v12, v11, :cond_a

    .line 181
    .line 182
    int-to-byte v12, v11

    .line 183
    aput-byte v12, v2, v13

    .line 184
    .line 185
    invoke-interface {v10}, LPj/v;->B()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v12

    .line 189
    invoke-static {v12}, LPj/l;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v12

    .line 193
    check-cast v12, Lbi/A;

    .line 194
    .line 195
    if-nez v12, :cond_8

    .line 196
    .line 197
    :cond_a
    if-nez v8, :cond_6

    .line 198
    .line 199
    iget-object v12, v0, LRj/n$a;->h:Loi/a;

    .line 200
    .line 201
    invoke-interface {v12}, Loi/a;->invoke()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v12

    .line 205
    check-cast v12, [Ljava/lang/Object;

    .line 206
    .line 207
    iget-object v13, v0, LRj/n$a;->j:Lgi/i;

    .line 208
    .line 209
    iget-object v14, v0, LRj/n$a;->k:LQj/h;

    .line 210
    .line 211
    if-nez v12, :cond_b

    .line 212
    .line 213
    iput-object v9, v0, LRj/n$a;->f:Ljava/lang/Object;

    .line 214
    .line 215
    iput-object v10, v0, LRj/n$a;->a:LPj/h;

    .line 216
    .line 217
    iput-object v2, v0, LRj/n$a;->b:[B

    .line 218
    .line 219
    iput v8, v0, LRj/n$a;->c:I

    .line 220
    .line 221
    iput v11, v0, LRj/n$a;->d:I

    .line 222
    .line 223
    iput v7, v0, LRj/n$a;->e:I

    .line 224
    .line 225
    invoke-interface {v13, v14, v9, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v12

    .line 229
    if-ne v12, v1, :cond_6

    .line 230
    .line 231
    goto :goto_4

    .line 232
    :cond_b
    const/16 v15, 0xe

    .line 233
    .line 234
    invoke-static {v6, v6, v15, v9, v12}, Lla/f0;->l(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    iput-object v9, v0, LRj/n$a;->f:Ljava/lang/Object;

    .line 238
    .line 239
    iput-object v10, v0, LRj/n$a;->a:LPj/h;

    .line 240
    .line 241
    iput-object v2, v0, LRj/n$a;->b:[B

    .line 242
    .line 243
    iput v8, v0, LRj/n$a;->c:I

    .line 244
    .line 245
    iput v11, v0, LRj/n$a;->d:I

    .line 246
    .line 247
    iput v5, v0, LRj/n$a;->e:I

    .line 248
    .line 249
    invoke-interface {v13, v14, v12, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v12

    .line 253
    if-ne v12, v1, :cond_6

    .line 254
    .line 255
    :goto_4
    return-object v1
.end method
