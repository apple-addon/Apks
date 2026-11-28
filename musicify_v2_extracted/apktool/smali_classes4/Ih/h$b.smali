.class public final LIh/h$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "MusicApp"

# interfaces
.implements Lzh/f;
.implements Lzk/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lzh/f<",
        "TT;>;",
        "Lzk/c;"
    }
.end annotation


# static fields
.field public static final Q:[LIh/h$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LIh/h$a<",
            "**>;"
        }
    .end annotation
.end field

.field public static final T:[LIh/h$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LIh/h$a<",
            "**>;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = -0x1d634c9cafb5cc5aL


# instance fields
.field public H:I

.field public L:I

.field public final M:I

.field public final a:Lzh/f;

.field public final b:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+",
            "Lzk/a<",
            "+TU;>;>;"
        }
    .end annotation
.end field

.field public final c:I

.field public final d:I

.field public volatile e:LTh/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/f<",
            "TU;>;"
        }
    .end annotation
.end field

.field public volatile f:Z

.field public final g:LRh/c;

.field public volatile h:Z

.field public final j:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "[",
            "LIh/h$a<",
            "**>;>;"
        }
    .end annotation
.end field

.field public final k:Ljava/util/concurrent/atomic/AtomicLong;

.field public l:Lzk/c;

.field public x:J

.field public y:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [LIh/h$a;

    .line 3
    .line 4
    sput-object v1, LIh/h$b;->Q:[LIh/h$a;

    .line 5
    .line 6
    new-array v0, v0, [LIh/h$a;

    .line 7
    .line 8
    sput-object v0, LIh/h$b;->T:[LIh/h$a;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Lzh/f;LDh/g;II)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LRh/c;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LIh/h$b;->g:LRh/c;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LIh/h$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    new-instance v1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, LIh/h$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 24
    .line 25
    iput-object p1, p0, LIh/h$b;->a:Lzh/f;

    .line 26
    .line 27
    iput-object p2, p0, LIh/h$b;->b:LDh/g;

    .line 28
    .line 29
    iput p3, p0, LIh/h$b;->c:I

    .line 30
    .line 31
    iput p4, p0, LIh/h$b;->d:I

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    shr-int/lit8 p2, p3, 0x1

    .line 35
    .line 36
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iput p1, p0, LIh/h$b;->M:I

    .line 41
    .line 42
    sget-object p0, LIh/h$b;->Q:[LIh/h$a;

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LIh/h$b;->h:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object p0, p0, LIh/h$b;->e:LTh/f;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, LTh/g;->clear()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return v1

    .line 14
    :cond_1
    iget-object v0, p0, LIh/h$b;->g:LRh/c;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    iget-object v0, p0, LIh/h$b;->e:LTh/f;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-interface {v0}, LTh/g;->clear()V

    .line 27
    .line 28
    .line 29
    :cond_2
    iget-object v0, p0, LIh/h$b;->g:LRh/c;

    .line 30
    .line 31
    iget-object p0, p0, LIh/h$b;->a:Lzh/f;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, LRh/c;->f(Lzk/b;)V

    .line 34
    .line 35
    .line 36
    return v1

    .line 37
    :cond_3
    const/4 p0, 0x0

    .line 38
    return p0
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LIh/h$b;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LIh/h$b;->f:Z

    .line 8
    .line 9
    invoke-virtual {p0}, LIh/h$b;->e()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LIh/h$b;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    :try_start_0
    iget-object v0, p0, LIh/h$b;->b:LDh/g;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "The mapper returned a null Publisher"

    .line 14
    .line 15
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    check-cast p1, Lzk/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    .line 20
    instance-of v0, p1, LDh/i;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz v0, :cond_b

    .line 24
    .line 25
    :try_start_1
    check-cast p1, LDh/i;

    .line 26
    .line 27
    invoke-interface {p1}, LDh/i;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    const/4 v0, 0x1

    .line 32
    const v2, 0x7fffffff

    .line 33
    .line 34
    .line 35
    if-eqz p1, :cond_9

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_6

    .line 42
    .line 43
    invoke-virtual {p0, v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_6

    .line 48
    .line 49
    iget-object v3, p0, LIh/h$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    iget-object v5, p0, LIh/h$b;->e:LTh/f;

    .line 56
    .line 57
    const-wide/16 v6, 0x0

    .line 58
    .line 59
    cmp-long v6, v3, v6

    .line 60
    .line 61
    if-eqz v6, :cond_3

    .line 62
    .line 63
    if-eqz v5, :cond_1

    .line 64
    .line 65
    invoke-interface {v5}, LTh/g;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    :cond_1
    iget-object v5, p0, LIh/h$b;->a:Lzh/f;

    .line 72
    .line 73
    invoke-interface {v5, p1}, Lzk/b;->c(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const-wide v5, 0x7fffffffffffffffL

    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    cmp-long p1, v3, v5

    .line 82
    .line 83
    if-eqz p1, :cond_2

    .line 84
    .line 85
    iget-object p1, p0, LIh/h$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 88
    .line 89
    .line 90
    :cond_2
    iget p1, p0, LIh/h$b;->c:I

    .line 91
    .line 92
    if-eq p1, v2, :cond_5

    .line 93
    .line 94
    iget-boolean p1, p0, LIh/h$b;->h:Z

    .line 95
    .line 96
    if-nez p1, :cond_5

    .line 97
    .line 98
    iget p1, p0, LIh/h$b;->L:I

    .line 99
    .line 100
    add-int/2addr p1, v0

    .line 101
    iput p1, p0, LIh/h$b;->L:I

    .line 102
    .line 103
    iget v0, p0, LIh/h$b;->M:I

    .line 104
    .line 105
    if-ne p1, v0, :cond_5

    .line 106
    .line 107
    iput v1, p0, LIh/h$b;->L:I

    .line 108
    .line 109
    iget-object p1, p0, LIh/h$b;->l:Lzk/c;

    .line 110
    .line 111
    int-to-long v0, v0

    .line 112
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_3
    if-nez v5, :cond_4

    .line 117
    .line 118
    invoke-virtual {p0}, LIh/h$b;->h()LTh/f;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    :cond_4
    invoke-interface {v5, p1}, LTh/g;->offer(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_5

    .line 127
    .line 128
    new-instance p1, LBh/f;

    .line 129
    .line 130
    invoke-direct {p1}, LBh/f;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, p1}, LIh/h$b;->onError(Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    :goto_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-nez p1, :cond_8

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_6
    invoke-virtual {p0}, LIh/h$b;->h()LTh/f;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-interface {v0, p1}, LTh/g;->offer(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-nez p1, :cond_7

    .line 152
    .line 153
    new-instance p1, LBh/f;

    .line 154
    .line 155
    invoke-direct {p1}, LBh/f;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, p1}, LIh/h$b;->onError(Ljava/lang/Throwable;)V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_7
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_8

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_8
    invoke-virtual {p0}, LIh/h$b;->g()V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_9
    iget p1, p0, LIh/h$b;->c:I

    .line 174
    .line 175
    if-eq p1, v2, :cond_a

    .line 176
    .line 177
    iget-boolean p1, p0, LIh/h$b;->h:Z

    .line 178
    .line 179
    if-nez p1, :cond_a

    .line 180
    .line 181
    iget p1, p0, LIh/h$b;->L:I

    .line 182
    .line 183
    add-int/2addr p1, v0

    .line 184
    iput p1, p0, LIh/h$b;->L:I

    .line 185
    .line 186
    iget v0, p0, LIh/h$b;->M:I

    .line 187
    .line 188
    if-ne p1, v0, :cond_a

    .line 189
    .line 190
    iput v1, p0, LIh/h$b;->L:I

    .line 191
    .line 192
    iget-object p0, p0, LIh/h$b;->l:Lzk/c;

    .line 193
    .line 194
    int-to-long v0, v0

    .line 195
    invoke-interface {p0, v0, v1}, Lzk/c;->s(J)V

    .line 196
    .line 197
    .line 198
    :cond_a
    :goto_1
    return-void

    .line 199
    :catchall_0
    move-exception p1

    .line 200
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, LIh/h$b;->g:LRh/c;

    .line 204
    .line 205
    invoke-virtual {v0, p1}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0}, LIh/h$b;->e()V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :cond_b
    new-instance v0, LIh/h$a;

    .line 213
    .line 214
    iget v2, p0, LIh/h$b;->d:I

    .line 215
    .line 216
    iget-wide v3, p0, LIh/h$b;->x:J

    .line 217
    .line 218
    const-wide/16 v5, 0x1

    .line 219
    .line 220
    add-long/2addr v5, v3

    .line 221
    iput-wide v5, p0, LIh/h$b;->x:J

    .line 222
    .line 223
    invoke-direct {v0, p0, v2, v3, v4}, LIh/h$a;-><init>(LIh/h$b;IJ)V

    .line 224
    .line 225
    .line 226
    :goto_2
    iget-object v2, p0, LIh/h$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 227
    .line 228
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    check-cast v3, [LIh/h$a;

    .line 233
    .line 234
    sget-object v4, LIh/h$b;->T:[LIh/h$a;

    .line 235
    .line 236
    if-ne v3, v4, :cond_c

    .line 237
    .line 238
    invoke-static {v0}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :cond_c
    array-length v4, v3

    .line 243
    add-int/lit8 v5, v4, 0x1

    .line 244
    .line 245
    new-array v5, v5, [LIh/h$a;

    .line 246
    .line 247
    invoke-static {v3, v1, v5, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 248
    .line 249
    .line 250
    aput-object v0, v5, v4

    .line 251
    .line 252
    :cond_d
    invoke-virtual {v2, v3, v5}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    if-eqz v4, :cond_e

    .line 257
    .line 258
    invoke-interface {p1, v0}, Lzk/a;->a(Lzh/f;)V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_e
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    if-eq v4, v3, :cond_d

    .line 267
    .line 268
    goto :goto_2

    .line 269
    :catchall_1
    move-exception p1

    .line 270
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 271
    .line 272
    .line 273
    iget-object v0, p0, LIh/h$b;->l:Lzk/c;

    .line 274
    .line 275
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p0, p1}, LIh/h$b;->onError(Ljava/lang/Throwable;)V

    .line 279
    .line 280
    .line 281
    return-void
.end method

.method public final cancel()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LIh/h$b;->h:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LIh/h$b;->h:Z

    .line 7
    .line 8
    iget-object v0, p0, LIh/h$b;->l:Lzk/c;

    .line 9
    .line 10
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LIh/h$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    sget-object v1, LIh/h$b;->T:[LIh/h$a;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, [LIh/h$a;

    .line 22
    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    array-length v1, v0

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    aget-object v3, v0, v2

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {v3}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v0, p0, LIh/h$b;->g:LRh/c;

    .line 41
    .line 42
    invoke-virtual {v0}, LRh/c;->d()V

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    iget-object p0, p0, LIh/h$b;->e:LTh/f;

    .line 52
    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    invoke-interface {p0}, LTh/g;->clear()V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LIh/h$b;->l:Lzk/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, LQh/g;->n(Lzk/c;Lzk/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iput-object p1, p0, LIh/h$b;->l:Lzk/c;

    .line 10
    .line 11
    iget-object v0, p0, LIh/h$b;->a:Lzh/f;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lzk/b;->d(Lzk/c;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p0, LIh/h$b;->h:Z

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iget p0, p0, LIh/h$b;->c:I

    .line 21
    .line 22
    const v0, 0x7fffffff

    .line 23
    .line 24
    .line 25
    if-ne p0, v0, :cond_0

    .line 26
    .line 27
    const-wide v0, 0x7fffffffffffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    int-to-long v0, p0

    .line 37
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LIh/h$b;->g()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final g()V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, LIh/h$b;->a:Lzh/f;

    .line 4
    .line 5
    const/4 v4, 0x1

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {v1}, LIh/h$b;->a()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    goto/16 :goto_14

    .line 13
    .line 14
    :cond_1
    iget-object v0, v1, LIh/h$b;->e:LTh/f;

    .line 15
    .line 16
    iget-object v5, v1, LIh/h$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 17
    .line 18
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 19
    .line 20
    .line 21
    move-result-wide v5

    .line 22
    const-wide v7, 0x7fffffffffffffffL

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long v9, v5, v7

    .line 28
    .line 29
    if-nez v9, :cond_2

    .line 30
    .line 31
    const/4 v9, 0x1

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    const/4 v9, 0x0

    .line 34
    :goto_1
    const-wide/16 v11, 0x1

    .line 35
    .line 36
    const-wide/16 v13, 0x0

    .line 37
    .line 38
    if-eqz v0, :cond_7

    .line 39
    .line 40
    move-wide v7, v13

    .line 41
    move-wide v15, v7

    .line 42
    :goto_2
    cmp-long v17, v5, v13

    .line 43
    .line 44
    if-eqz v17, :cond_5

    .line 45
    .line 46
    const/16 v17, 0x1

    .line 47
    .line 48
    invoke-interface {v0}, LTh/g;->poll()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v1}, LIh/h$b;->a()Z

    .line 53
    .line 54
    .line 55
    move-result v18

    .line 56
    if-eqz v18, :cond_3

    .line 57
    .line 58
    goto/16 :goto_14

    .line 59
    .line 60
    :cond_3
    if-nez v3, :cond_4

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    invoke-interface {v2, v3}, Lzk/b;->c(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    add-long/2addr v15, v11

    .line 67
    add-long/2addr v7, v11

    .line 68
    sub-long/2addr v5, v11

    .line 69
    goto :goto_2

    .line 70
    :cond_5
    const/16 v17, 0x1

    .line 71
    .line 72
    :goto_3
    cmp-long v0, v7, v13

    .line 73
    .line 74
    if-eqz v0, :cond_8

    .line 75
    .line 76
    if-eqz v9, :cond_6

    .line 77
    .line 78
    const-wide v5, 0x7fffffffffffffffL

    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    iget-object v0, v1, LIh/h$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 85
    .line 86
    neg-long v5, v7

    .line 87
    invoke-virtual {v0, v5, v6}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 88
    .line 89
    .line 90
    move-result-wide v5

    .line 91
    goto :goto_4

    .line 92
    :cond_7
    const/16 v17, 0x1

    .line 93
    .line 94
    move-wide v15, v13

    .line 95
    :cond_8
    :goto_4
    iget-boolean v0, v1, LIh/h$b;->f:Z

    .line 96
    .line 97
    iget-object v3, v1, LIh/h$b;->e:LTh/f;

    .line 98
    .line 99
    iget-object v7, v1, LIh/h$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 100
    .line 101
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    check-cast v7, [LIh/h$a;

    .line 106
    .line 107
    array-length v8, v7

    .line 108
    if-eqz v0, :cond_a

    .line 109
    .line 110
    if-eqz v3, :cond_9

    .line 111
    .line 112
    invoke-interface {v3}, LTh/g;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_a

    .line 117
    .line 118
    :cond_9
    if-nez v8, :cond_a

    .line 119
    .line 120
    iget-object v0, v1, LIh/h$b;->g:LRh/c;

    .line 121
    .line 122
    iget-object v1, v1, LIh/h$b;->a:Lzh/f;

    .line 123
    .line 124
    invoke-virtual {v0, v1}, LRh/c;->f(Lzk/b;)V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_a
    if-eqz v8, :cond_21

    .line 129
    .line 130
    move-wide/from16 v18, v11

    .line 131
    .line 132
    iget-wide v10, v1, LIh/h$b;->y:J

    .line 133
    .line 134
    iget v0, v1, LIh/h$b;->H:I

    .line 135
    .line 136
    if-le v8, v0, :cond_b

    .line 137
    .line 138
    aget-object v12, v7, v0

    .line 139
    .line 140
    move-wide/from16 v20, v13

    .line 141
    .line 142
    iget-wide v13, v12, LIh/h$a;->a:J

    .line 143
    .line 144
    cmp-long v12, v13, v10

    .line 145
    .line 146
    if-eqz v12, :cond_10

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_b
    move-wide/from16 v20, v13

    .line 150
    .line 151
    :goto_5
    if-gt v8, v0, :cond_c

    .line 152
    .line 153
    const/4 v0, 0x0

    .line 154
    :cond_c
    const/4 v12, 0x0

    .line 155
    :goto_6
    if-ge v12, v8, :cond_f

    .line 156
    .line 157
    aget-object v13, v7, v0

    .line 158
    .line 159
    iget-wide v13, v13, LIh/h$a;->a:J

    .line 160
    .line 161
    cmp-long v13, v13, v10

    .line 162
    .line 163
    if-nez v13, :cond_d

    .line 164
    .line 165
    goto :goto_7

    .line 166
    :cond_d
    add-int/lit8 v0, v0, 0x1

    .line 167
    .line 168
    if-ne v0, v8, :cond_e

    .line 169
    .line 170
    const/4 v0, 0x0

    .line 171
    :cond_e
    add-int/lit8 v12, v12, 0x1

    .line 172
    .line 173
    goto :goto_6

    .line 174
    :cond_f
    :goto_7
    iput v0, v1, LIh/h$b;->H:I

    .line 175
    .line 176
    aget-object v10, v7, v0

    .line 177
    .line 178
    iget-wide v10, v10, LIh/h$a;->a:J

    .line 179
    .line 180
    iput-wide v10, v1, LIh/h$b;->y:J

    .line 181
    .line 182
    :cond_10
    move-wide v10, v5

    .line 183
    const/4 v6, 0x0

    .line 184
    move v5, v0

    .line 185
    const/4 v0, 0x0

    .line 186
    :goto_8
    if-ge v6, v8, :cond_20

    .line 187
    .line 188
    invoke-virtual {v1}, LIh/h$b;->a()Z

    .line 189
    .line 190
    .line 191
    move-result v12

    .line 192
    if-eqz v12, :cond_11

    .line 193
    .line 194
    goto/16 :goto_14

    .line 195
    .line 196
    :cond_11
    aget-object v12, v7, v5

    .line 197
    .line 198
    const/4 v13, 0x0

    .line 199
    :goto_9
    iget-object v14, v12, LIh/h$a;->f:LTh/g;

    .line 200
    .line 201
    if-nez v14, :cond_12

    .line 202
    .line 203
    move/from16 v22, v4

    .line 204
    .line 205
    move/from16 v23, v6

    .line 206
    .line 207
    move-object v14, v7

    .line 208
    goto/16 :goto_e

    .line 209
    .line 210
    :cond_12
    move/from16 v22, v4

    .line 211
    .line 212
    move-wide/from16 v3, v20

    .line 213
    .line 214
    :goto_a
    cmp-long v23, v10, v20

    .line 215
    .line 216
    if-eqz v23, :cond_16

    .line 217
    .line 218
    invoke-virtual {v1}, LIh/h$b;->a()Z

    .line 219
    .line 220
    .line 221
    move-result v13

    .line 222
    if-eqz v13, :cond_13

    .line 223
    .line 224
    goto/16 :goto_14

    .line 225
    .line 226
    :cond_13
    :try_start_0
    invoke-interface {v14}, LTh/g;->poll()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 230
    if-nez v13, :cond_14

    .line 231
    .line 232
    goto :goto_b

    .line 233
    :cond_14
    invoke-interface {v2, v13}, Lzk/b;->c(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    sub-long v10, v10, v18

    .line 237
    .line 238
    add-long v3, v3, v18

    .line 239
    .line 240
    goto :goto_a

    .line 241
    :catchall_0
    move-exception v0

    .line 242
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 243
    .line 244
    .line 245
    invoke-static {v12}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 246
    .line 247
    .line 248
    iget-object v3, v1, LIh/h$b;->g:LRh/c;

    .line 249
    .line 250
    invoke-virtual {v3, v0}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 251
    .line 252
    .line 253
    iget-object v0, v1, LIh/h$b;->l:Lzk/c;

    .line 254
    .line 255
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v1}, LIh/h$b;->a()Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_15

    .line 263
    .line 264
    goto/16 :goto_14

    .line 265
    .line 266
    :cond_15
    invoke-virtual {v1, v12}, LIh/h$b;->i(LIh/h$a;)V

    .line 267
    .line 268
    .line 269
    add-int/lit8 v6, v6, 0x1

    .line 270
    .line 271
    move-object v14, v7

    .line 272
    move/from16 v0, v17

    .line 273
    .line 274
    goto/16 :goto_10

    .line 275
    .line 276
    :cond_16
    :goto_b
    cmp-long v14, v3, v20

    .line 277
    .line 278
    if-eqz v14, :cond_18

    .line 279
    .line 280
    if-nez v9, :cond_17

    .line 281
    .line 282
    iget-object v10, v1, LIh/h$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 283
    .line 284
    move/from16 v23, v6

    .line 285
    .line 286
    move-object v14, v7

    .line 287
    neg-long v6, v3

    .line 288
    invoke-virtual {v10, v6, v7}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 289
    .line 290
    .line 291
    move-result-wide v6

    .line 292
    goto :goto_c

    .line 293
    :cond_17
    move/from16 v23, v6

    .line 294
    .line 295
    move-object v14, v7

    .line 296
    const-wide v6, 0x7fffffffffffffffL

    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    :goto_c
    invoke-virtual {v12, v3, v4}, LIh/h$a;->a(J)V

    .line 302
    .line 303
    .line 304
    move-wide v10, v6

    .line 305
    goto :goto_d

    .line 306
    :cond_18
    move/from16 v23, v6

    .line 307
    .line 308
    move-object v14, v7

    .line 309
    :goto_d
    cmp-long v3, v10, v20

    .line 310
    .line 311
    if-eqz v3, :cond_1a

    .line 312
    .line 313
    if-nez v13, :cond_19

    .line 314
    .line 315
    goto :goto_e

    .line 316
    :cond_19
    move-object v7, v14

    .line 317
    move/from16 v4, v22

    .line 318
    .line 319
    move/from16 v6, v23

    .line 320
    .line 321
    goto :goto_9

    .line 322
    :cond_1a
    :goto_e
    iget-boolean v3, v12, LIh/h$a;->e:Z

    .line 323
    .line 324
    iget-object v4, v12, LIh/h$a;->f:LTh/g;

    .line 325
    .line 326
    if-eqz v3, :cond_1d

    .line 327
    .line 328
    if-eqz v4, :cond_1b

    .line 329
    .line 330
    invoke-interface {v4}, LTh/g;->isEmpty()Z

    .line 331
    .line 332
    .line 333
    move-result v3

    .line 334
    if-eqz v3, :cond_1d

    .line 335
    .line 336
    :cond_1b
    invoke-virtual {v1, v12}, LIh/h$b;->i(LIh/h$a;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v1}, LIh/h$b;->a()Z

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    if-eqz v0, :cond_1c

    .line 344
    .line 345
    goto :goto_14

    .line 346
    :cond_1c
    add-long v15, v15, v18

    .line 347
    .line 348
    move/from16 v0, v17

    .line 349
    .line 350
    :cond_1d
    cmp-long v3, v10, v20

    .line 351
    .line 352
    if-nez v3, :cond_1e

    .line 353
    .line 354
    :goto_f
    move v10, v0

    .line 355
    goto :goto_11

    .line 356
    :cond_1e
    add-int/lit8 v5, v5, 0x1

    .line 357
    .line 358
    move/from16 v6, v23

    .line 359
    .line 360
    if-ne v5, v8, :cond_1f

    .line 361
    .line 362
    const/4 v5, 0x0

    .line 363
    :cond_1f
    :goto_10
    add-int/lit8 v6, v6, 0x1

    .line 364
    .line 365
    move-object v7, v14

    .line 366
    move/from16 v4, v22

    .line 367
    .line 368
    goto/16 :goto_8

    .line 369
    .line 370
    :cond_20
    move/from16 v22, v4

    .line 371
    .line 372
    move-object v14, v7

    .line 373
    goto :goto_f

    .line 374
    :goto_11
    iput v5, v1, LIh/h$b;->H:I

    .line 375
    .line 376
    aget-object v0, v14, v5

    .line 377
    .line 378
    iget-wide v3, v0, LIh/h$a;->a:J

    .line 379
    .line 380
    iput-wide v3, v1, LIh/h$b;->y:J

    .line 381
    .line 382
    :goto_12
    move-wide v3, v15

    .line 383
    goto :goto_13

    .line 384
    :cond_21
    move/from16 v22, v4

    .line 385
    .line 386
    move-wide/from16 v20, v13

    .line 387
    .line 388
    const/4 v10, 0x0

    .line 389
    goto :goto_12

    .line 390
    :goto_13
    cmp-long v0, v3, v20

    .line 391
    .line 392
    if-eqz v0, :cond_22

    .line 393
    .line 394
    iget-boolean v0, v1, LIh/h$b;->h:Z

    .line 395
    .line 396
    if-nez v0, :cond_22

    .line 397
    .line 398
    iget-object v0, v1, LIh/h$b;->l:Lzk/c;

    .line 399
    .line 400
    invoke-interface {v0, v3, v4}, Lzk/c;->s(J)V

    .line 401
    .line 402
    .line 403
    :cond_22
    if-eqz v10, :cond_23

    .line 404
    .line 405
    move/from16 v4, v22

    .line 406
    .line 407
    goto/16 :goto_0

    .line 408
    .line 409
    :cond_23
    move/from16 v3, v22

    .line 410
    .line 411
    neg-int v0, v3

    .line 412
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 413
    .line 414
    .line 415
    move-result v4

    .line 416
    if-nez v4, :cond_0

    .line 417
    .line 418
    :goto_14
    return-void
.end method

.method public final h()LTh/f;
    .locals 2

    .line 1
    iget-object v0, p0, LIh/h$b;->e:LTh/f;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, LIh/h$b;->c:I

    .line 6
    .line 7
    const v1, 0x7fffffff

    .line 8
    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    new-instance v0, LTh/i;

    .line 13
    .line 14
    iget v1, p0, LIh/h$b;->d:I

    .line 15
    .line 16
    invoke-direct {v0, v1}, LTh/i;-><init>(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTh/h;

    .line 21
    .line 22
    iget v1, p0, LIh/h$b;->c:I

    .line 23
    .line 24
    invoke-direct {v0, v1}, LTh/h;-><init>(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iput-object v0, p0, LIh/h$b;->e:LTh/f;

    .line 28
    .line 29
    :cond_1
    return-object v0
.end method

.method public final i(LIh/h$a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIh/h$a<",
            "TT;TU;>;)V"
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, LIh/h$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, [LIh/h$a;

    .line 8
    .line 9
    array-length v2, v1

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_4

    .line 13
    :cond_0
    const/4 v3, 0x0

    .line 14
    move v4, v3

    .line 15
    :goto_1
    if-ge v4, v2, :cond_2

    .line 16
    .line 17
    aget-object v5, v1, v4

    .line 18
    .line 19
    if-ne v5, p1, :cond_1

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    const/4 v4, -0x1

    .line 26
    :goto_2
    if-gez v4, :cond_3

    .line 27
    .line 28
    goto :goto_4

    .line 29
    :cond_3
    const/4 v5, 0x1

    .line 30
    if-ne v2, v5, :cond_4

    .line 31
    .line 32
    sget-object v2, LIh/h$b;->Q:[LIh/h$a;

    .line 33
    .line 34
    goto :goto_3

    .line 35
    :cond_4
    add-int/lit8 v6, v2, -0x1

    .line 36
    .line 37
    new-array v6, v6, [LIh/h$a;

    .line 38
    .line 39
    invoke-static {v1, v3, v6, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v3, v4, 0x1

    .line 43
    .line 44
    sub-int/2addr v2, v4

    .line 45
    sub-int/2addr v2, v5

    .line 46
    invoke-static {v1, v3, v6, v4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 47
    .line 48
    .line 49
    move-object v2, v6

    .line 50
    :cond_5
    :goto_3
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_6

    .line 55
    .line 56
    :goto_4
    return-void

    .line 57
    :cond_6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    if-eq v3, v1, :cond_5

    .line 62
    .line 63
    goto :goto_0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, LIh/h$b;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, LIh/h$b;->g:LRh/c;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, LIh/h$b;->f:Z

    .line 19
    .line 20
    iget-object p1, p0, LIh/h$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    sget-object v0, LIh/h$b;->T:[LIh/h$a;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, [LIh/h$a;

    .line 29
    .line 30
    array-length v0, p1

    .line 31
    const/4 v1, 0x0

    .line 32
    :goto_0
    if-ge v1, v0, :cond_1

    .line 33
    .line 34
    aget-object v2, p1, v1

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {v2}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p0}, LIh/h$b;->e()V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method public final s(J)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, LQh/g;->g(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LIh/h$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-static {v0, p1, p2}, Lcom/apple/android/music/library3/librarypin/q;->d(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LIh/h$b;->e()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
