.class public abstract Lzd/G;
.super Lzd/U;
.source "MusicApp"

# interfaces
.implements Lxd/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzd/U<",
        "TT;>;",
        "Lxd/h;"
    }
.end annotation


# static fields
.field public static final l:Lhd/p$a;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final c:Lod/g;

.field public final d:Lod/c;

.field public final e:Lvd/d;

.field public final f:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final g:LBd/n;

.field public transient h:Lyd/l;

.field public final j:Ljava/lang/Object;

.field public final k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lhd/p$a;->NON_EMPTY:Lhd/p$a;

    .line 2
    .line 3
    sput-object v0, Lzd/G;->l:Lhd/p$a;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(LAd/i;Lvd/d;Lod/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lzd/U;-><init>(Lod/g;)V

    .line 2
    iget-object p1, p1, LAd/i;->l:Lod/g;

    iput-object p1, p0, Lzd/G;->c:Lod/g;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lzd/G;->d:Lod/c;

    .line 4
    iput-object p2, p0, Lzd/G;->e:Lvd/d;

    .line 5
    iput-object p3, p0, Lzd/G;->f:Lod/l;

    .line 6
    iput-object p1, p0, Lzd/G;->g:LBd/n;

    .line 7
    iput-object p1, p0, Lzd/G;->j:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Lzd/G;->k:Z

    .line 9
    sget-object p1, Lyd/l$b;->a:Lyd/l$b;

    iput-object p1, p0, Lzd/G;->h:Lyd/l;

    return-void
.end method

.method public constructor <init>(Lzd/c;Lod/c;Lvd/d;Lod/l;LBd/n;Ljava/lang/Object;Z)V
    .locals 0

    .line 10
    invoke-direct {p0, p1}, Lzd/U;-><init>(Lzd/U;)V

    .line 11
    iget-object p1, p1, Lzd/G;->c:Lod/g;

    iput-object p1, p0, Lzd/G;->c:Lod/g;

    .line 12
    sget-object p1, Lyd/l$b;->a:Lyd/l$b;

    iput-object p1, p0, Lzd/G;->h:Lyd/l;

    .line 13
    iput-object p2, p0, Lzd/G;->d:Lod/c;

    .line 14
    iput-object p3, p0, Lzd/G;->e:Lvd/d;

    .line 15
    iput-object p4, p0, Lzd/G;->f:Lod/l;

    .line 16
    iput-object p5, p0, Lzd/G;->g:LBd/n;

    .line 17
    iput-object p6, p0, Lzd/G;->j:Ljava/lang/Object;

    .line 18
    iput-boolean p7, p0, Lzd/G;->k:Z

    return-void
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Lod/c;",
            ")",
            "Lod/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    iget-object v1, p0, Lzd/G;->e:Lvd/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1, v3}, Lvd/d;->a(Lod/c;)Lvd/d;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    move-object v4, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v4, v1

    .line 14
    :goto_0
    iget-object v9, p1, Lod/w;->a:Lod/u;

    .line 15
    .line 16
    const/4 v10, 0x0

    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    invoke-interface {v3}, Lod/c;->a()Lud/g;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v9}, Lqd/f;->c()Lod/a;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v5, v2}, Lod/a;->c(Lde/f;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1, v2, v5}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object v2, v10

    .line 41
    :goto_1
    const/4 v11, 0x0

    .line 42
    iget-object v5, p0, Lzd/G;->f:Lod/l;

    .line 43
    .line 44
    iget-object v12, p0, Lzd/G;->c:Lod/g;

    .line 45
    .line 46
    const/4 v13, 0x1

    .line 47
    if-nez v2, :cond_9

    .line 48
    .line 49
    if-nez v5, :cond_8

    .line 50
    .line 51
    invoke-virtual {v12}, Lod/g;->y1()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    :goto_2
    move v2, v11

    .line 58
    goto :goto_4

    .line 59
    :cond_2
    iget-object v2, v12, Lod/g;->b:Ljava/lang/Class;

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Class;->getModifiers()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    :goto_3
    move v2, v13

    .line 72
    goto :goto_4

    .line 73
    :cond_3
    iget-boolean v2, v12, Lod/g;->f:Z

    .line 74
    .line 75
    if-eqz v2, :cond_4

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    invoke-virtual {v9}, Lqd/f;->c()Lod/a;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-eqz v3, :cond_6

    .line 83
    .line 84
    invoke-interface {v3}, Lod/c;->a()Lud/g;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    if-eqz v6, :cond_6

    .line 89
    .line 90
    invoke-interface {v3}, Lod/c;->a()Lud/g;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {v2, v6}, Lod/a;->H(Lde/f;)Lpd/e$b;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    sget-object v6, Lpd/e$b;->STATIC:Lpd/e$b;

    .line 99
    .line 100
    if-ne v2, v6, :cond_5

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_5
    sget-object v6, Lpd/e$b;->DYNAMIC:Lpd/e$b;

    .line 104
    .line 105
    if-ne v2, v6, :cond_6

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    sget-object v2, Lod/n;->USE_STATIC_TYPING:Lod/n;

    .line 109
    .line 110
    invoke-virtual {v9, v2}, Lqd/f;->g(Lod/n;)Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    :goto_4
    if-eqz v2, :cond_7

    .line 115
    .line 116
    invoke-virtual {p1, v12, v3}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    goto :goto_5

    .line 121
    :cond_7
    move-object v2, v5

    .line 122
    goto :goto_5

    .line 123
    :cond_8
    invoke-virtual {p1, v5, v3}, Lod/w;->q(Lod/l;Lod/c;)Lod/l;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    :cond_9
    :goto_5
    iget-object v6, p0, Lzd/G;->d:Lod/c;

    .line 128
    .line 129
    if-ne v6, v3, :cond_a

    .line 130
    .line 131
    if-ne v1, v4, :cond_a

    .line 132
    .line 133
    if-ne v5, v2, :cond_a

    .line 134
    .line 135
    move-object v1, p0

    .line 136
    goto :goto_6

    .line 137
    :cond_a
    move-object v5, v2

    .line 138
    move-object v2, p0

    .line 139
    check-cast v2, Lzd/c;

    .line 140
    .line 141
    new-instance v1, Lzd/c;

    .line 142
    .line 143
    iget-object v7, v2, Lzd/G;->j:Ljava/lang/Object;

    .line 144
    .line 145
    iget-boolean v8, v2, Lzd/G;->k:Z

    .line 146
    .line 147
    iget-object v6, p0, Lzd/G;->g:LBd/n;

    .line 148
    .line 149
    invoke-direct/range {v1 .. v8}, Lzd/G;-><init>(Lzd/c;Lod/c;Lvd/d;Lod/l;LBd/n;Ljava/lang/Object;Z)V

    .line 150
    .line 151
    .line 152
    :goto_6
    if-eqz v3, :cond_12

    .line 153
    .line 154
    iget-object v2, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 155
    .line 156
    invoke-interface {v3, v9, v2}, Lod/c;->c(Lqd/f;Ljava/lang/Class;)Lhd/p$b;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    if-eqz v2, :cond_12

    .line 161
    .line 162
    sget-object v3, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 163
    .line 164
    iget-object v4, v2, Lhd/p$b;->b:Lhd/p$a;

    .line 165
    .line 166
    if-eq v4, v3, :cond_12

    .line 167
    .line 168
    sget-object v3, Lzd/G$a;->a:[I

    .line 169
    .line 170
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    aget v3, v3, v4

    .line 175
    .line 176
    if-eq v3, v13, :cond_10

    .line 177
    .line 178
    const/4 v4, 0x2

    .line 179
    sget-object v5, Lzd/G;->l:Lhd/p$a;

    .line 180
    .line 181
    if-eq v3, v4, :cond_f

    .line 182
    .line 183
    const/4 v4, 0x3

    .line 184
    if-eq v3, v4, :cond_e

    .line 185
    .line 186
    const/4 v4, 0x4

    .line 187
    if-eq v3, v4, :cond_c

    .line 188
    .line 189
    const/4 v0, 0x5

    .line 190
    if-eq v3, v0, :cond_b

    .line 191
    .line 192
    :goto_7
    move-object v8, v10

    .line 193
    move v9, v11

    .line 194
    goto :goto_a

    .line 195
    :cond_b
    :goto_8
    move-object v8, v10

    .line 196
    :goto_9
    move v9, v13

    .line 197
    goto :goto_a

    .line 198
    :cond_c
    iget-object v2, v2, Lhd/p$b;->d:Ljava/lang/Class;

    .line 199
    .line 200
    invoke-virtual {p1, v2}, Lod/w;->s(Ljava/lang/Class;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v10

    .line 204
    if-nez v10, :cond_d

    .line 205
    .line 206
    goto :goto_8

    .line 207
    :cond_d
    invoke-virtual {p1, v10}, Lod/w;->t(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v11

    .line 211
    goto :goto_7

    .line 212
    :cond_e
    move-object v8, v5

    .line 213
    goto :goto_9

    .line 214
    :cond_f
    invoke-virtual {v12}, Lde/f;->Y0()Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_b

    .line 219
    .line 220
    move-object v10, v5

    .line 221
    goto :goto_8

    .line 222
    :cond_10
    invoke-static {v12}, LBd/e;->a(Lod/g;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v10

    .line 226
    if-eqz v10, :cond_b

    .line 227
    .line 228
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-eqz v0, :cond_b

    .line 237
    .line 238
    invoke-static {v10}, LBd/c;->j(Ljava/lang/Object;)LBd/b;

    .line 239
    .line 240
    .line 241
    move-result-object v10

    .line 242
    goto :goto_8

    .line 243
    :goto_a
    iget-object v0, p0, Lzd/G;->j:Ljava/lang/Object;

    .line 244
    .line 245
    if-ne v0, v8, :cond_11

    .line 246
    .line 247
    iget-boolean p0, p0, Lzd/G;->k:Z

    .line 248
    .line 249
    if-eq p0, v9, :cond_12

    .line 250
    .line 251
    :cond_11
    move-object v3, v1

    .line 252
    check-cast v3, Lzd/c;

    .line 253
    .line 254
    new-instance v2, Lzd/c;

    .line 255
    .line 256
    iget-object v4, v3, Lzd/G;->d:Lod/c;

    .line 257
    .line 258
    iget-object v5, v3, Lzd/G;->e:Lvd/d;

    .line 259
    .line 260
    iget-object v6, v3, Lzd/G;->f:Lod/l;

    .line 261
    .line 262
    iget-object v7, v3, Lzd/G;->g:LBd/n;

    .line 263
    .line 264
    invoke-direct/range {v2 .. v9}, Lzd/G;-><init>(Lzd/c;Lod/c;Lvd/d;Lod/l;LBd/n;Ljava/lang/Object;Z)V

    .line 265
    .line 266
    .line 267
    return-object v2

    .line 268
    :cond_12
    return-object v1
.end method

.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 2

    .line 1
    check-cast p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-boolean p0, p0, Lzd/G;->k:Z

    .line 16
    .line 17
    return p0

    .line 18
    :cond_0
    iget-object v0, p0, Lzd/G;->j:Ljava/lang/Object;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    iget-object v1, p0, Lzd/G;->f:Lod/l;

    .line 25
    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p0, p2, v1}, Lzd/G;->o(Lod/w;Ljava/lang/Class;)Lod/l;

    .line 33
    .line 34
    .line 35
    move-result-object v1
    :try_end_0
    .catch Lod/i; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception p0

    .line 38
    new-instance p1, Lod/t;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_2
    :goto_0
    sget-object p0, Lzd/G;->l:Lhd/p$a;

    .line 45
    .line 46
    if-ne v0, p0, :cond_3

    .line 47
    .line 48
    invoke-virtual {v1, p1, p2}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    return p0

    .line 53
    :cond_3
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    return p0

    .line 58
    :cond_4
    const/4 p0, 0x1

    .line 59
    return p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lzd/G;->g:LBd/n;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/fasterxml/jackson/core/f;",
            "Lod/w;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lzd/G;->g:LBd/n;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p3, p2}, Lod/w;->h(Lcom/fasterxml/jackson/core/f;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    iget-object v0, p0, Lzd/G;->f:Lod/l;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, p3, v0}, Lzd/G;->o(Lod/w;Ljava/lang/Class;)Lod/l;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_2
    iget-object p0, p0, Lzd/G;->e:Lvd/d;

    .line 30
    .line 31
    if-eqz p0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0, p1, p2, p3, p0}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_3
    invoke-virtual {v0, p1, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/fasterxml/jackson/core/f;",
            "Lod/w;",
            "Lvd/d;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lzd/G;->g:LBd/n;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p3, p2}, Lod/w;->h(Lcom/fasterxml/jackson/core/f;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    iget-object v0, p0, Lzd/G;->f:Lod/l;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, p3, v0}, Lzd/G;->o(Lod/w;Ljava/lang/Class;)Lod/l;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_2
    invoke-virtual {v0, p1, p2, p3, p4}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final h(LBd/n;)Lod/l;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LBd/n;",
            ")",
            "Lod/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/G;->f:Lod/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lod/l;->h(LBd/n;)Lod/l;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    move-object v6, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v6, v0

    .line 12
    :goto_0
    iget-object v1, p0, Lzd/G;->g:LBd/n;

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    move-object v7, p1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    new-instance v2, LBd/n$a;

    .line 19
    .line 20
    invoke-direct {v2, p1, v1}, LBd/n$a;-><init>(LBd/n;LBd/n;)V

    .line 21
    .line 22
    .line 23
    move-object v7, v2

    .line 24
    :goto_1
    if-ne v0, v6, :cond_2

    .line 25
    .line 26
    if-ne v1, v7, :cond_2

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_2
    move-object v3, p0

    .line 30
    check-cast v3, Lzd/c;

    .line 31
    .line 32
    new-instance v2, Lzd/c;

    .line 33
    .line 34
    iget-object v8, v3, Lzd/G;->j:Ljava/lang/Object;

    .line 35
    .line 36
    iget-boolean v9, v3, Lzd/G;->k:Z

    .line 37
    .line 38
    iget-object v4, p0, Lzd/G;->d:Lod/c;

    .line 39
    .line 40
    iget-object v5, p0, Lzd/G;->e:Lvd/d;

    .line 41
    .line 42
    invoke-direct/range {v2 .. v9}, Lzd/G;-><init>(Lzd/c;Lod/c;Lvd/d;Lod/l;LBd/n;Ljava/lang/Object;Z)V

    .line 43
    .line 44
    .line 45
    return-object v2
.end method

.method public final o(Lod/w;Ljava/lang/Class;)Lod/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/G;->h:Lyd/l;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Lyd/l;->c(Ljava/lang/Class;)Lod/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lzd/G;->c:Lod/g;

    .line 10
    .line 11
    invoke-virtual {v0}, Lod/g;->t1()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Lzd/G;->d:Lod/c;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, p2, v0}, Lod/d;->a(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, v0, v2}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p1, p2, v2}, Lod/w;->m(Ljava/lang/Class;Lod/c;)Lod/l;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_0
    iget-object v0, p0, Lzd/G;->g:LBd/n;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lod/l;->h(LBd/n;)Lod/l;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_1
    iget-object v0, p0, Lzd/G;->h:Lyd/l;

    .line 41
    .line 42
    invoke-virtual {v0, p2, p1}, Lyd/l;->b(Ljava/lang/Class;Lod/l;)Lyd/l;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    iput-object p2, p0, Lzd/G;->h:Lyd/l;

    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_2
    return-object v0
.end method
