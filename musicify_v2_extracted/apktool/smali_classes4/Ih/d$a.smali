.class public final LIh/d$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "MusicApp"

# interfaces
.implements Lzh/f;
.implements Lzk/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lzh/f<",
        "TT;>;",
        "Lzk/c;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x3b0ddc635a9c154fL


# instance fields
.field public final a:Lzh/f;

.field public final b:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+",
            "Lzk/a<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final c:I

.field public final d:I

.field public final e:LRh/e;

.field public final f:LRh/c;

.field public final g:Ljava/util/concurrent/atomic/AtomicLong;

.field public final h:LTh/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/i<",
            "LPh/c<",
            "TR;>;>;"
        }
    .end annotation
.end field

.field public j:Lzk/c;

.field public volatile k:Z

.field public volatile l:Z

.field public volatile x:LPh/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPh/c<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzh/f;LDh/g;IILRh/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/d$a;->a:Lzh/f;

    .line 5
    .line 6
    iput-object p2, p0, LIh/d$a;->b:LDh/g;

    .line 7
    .line 8
    iput p3, p0, LIh/d$a;->c:I

    .line 9
    .line 10
    iput p4, p0, LIh/d$a;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LIh/d$a;->e:LRh/e;

    .line 13
    .line 14
    new-instance p1, LTh/i;

    .line 15
    .line 16
    invoke-static {p4, p3}, Ljava/lang/Math;->min(II)I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-direct {p1, p2}, LTh/i;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LIh/d$a;->h:LTh/i;

    .line 24
    .line 25
    new-instance p1, LRh/c;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LIh/d$a;->f:LRh/c;

    .line 31
    .line 32
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LIh/d$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LIh/d$a;->x:LPh/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, LIh/d$a;->x:LPh/c;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    :goto_0
    iget-object v0, p0, LIh/d$a;->h:LTh/i;

    .line 12
    .line 13
    invoke-virtual {v0}, LTh/i;->poll()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LPh/c;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {v0}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LIh/d$a;->l:Z

    .line 3
    .line 4
    invoke-virtual {p0}, LIh/d$a;->e()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LIh/d$a;->b:LDh/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "The mapper returned a null Publisher"

    .line 8
    .line 9
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    check-cast p1, Lzk/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    new-instance v0, LPh/c;

    .line 15
    .line 16
    iget v1, p0, LIh/d$a;->d:I

    .line 17
    .line 18
    invoke-direct {v0, p0, v1}, LPh/c;-><init>(LIh/d$a;I)V

    .line 19
    .line 20
    .line 21
    iget-boolean v1, p0, LIh/d$a;->k:Z

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v1, p0, LIh/d$a;->h:LTh/i;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, LTh/i;->offer(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    invoke-interface {p1, v0}, Lzk/a;->a(Lzh/f;)V

    .line 32
    .line 33
    .line 34
    iget-boolean p1, p0, LIh/d$a;->k:Z

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-static {v0}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    :cond_1
    invoke-virtual {p0}, LIh/d$a;->a()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_1

    .line 55
    .line 56
    :cond_2
    :goto_0
    return-void

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, LIh/d$a;->j:Lzk/c;

    .line 62
    .line 63
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p1}, LIh/d$a;->onError(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LIh/d$a;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LIh/d$a;->k:Z

    .line 8
    .line 9
    iget-object v0, p0, LIh/d$a;->j:Lzk/c;

    .line 10
    .line 11
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LIh/d$a;->f:LRh/c;

    .line 15
    .line 16
    invoke-virtual {v0}, LRh/c;->d()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, LIh/d$a;->a()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    :cond_2
    :goto_0
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LIh/d$a;->j:Lzk/c;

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
    iput-object p1, p0, LIh/d$a;->j:Lzk/c;

    .line 10
    .line 11
    iget-object v0, p0, LIh/d$a;->a:Lzh/f;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lzk/b;->d(Lzk/c;)V

    .line 14
    .line 15
    .line 16
    const v0, 0x7fffffff

    .line 17
    .line 18
    .line 19
    iget p0, p0, LIh/d$a;->c:I

    .line 20
    .line 21
    if-ne p0, v0, :cond_0

    .line 22
    .line 23
    const-wide v0, 0x7fffffffffffffffL

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    int-to-long v0, p0

    .line 30
    :goto_0
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final e()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_7

    .line 10
    .line 11
    :cond_0
    iget-object v0, v1, LIh/d$a;->x:LPh/c;

    .line 12
    .line 13
    iget-object v2, v1, LIh/d$a;->a:Lzh/f;

    .line 14
    .line 15
    iget-object v3, v1, LIh/d$a;->e:LRh/e;

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    :goto_0
    iget-object v6, v1, LIh/d$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    .line 20
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 21
    .line 22
    .line 23
    move-result-wide v6

    .line 24
    if-nez v0, :cond_3

    .line 25
    .line 26
    sget-object v0, LRh/e;->END:LRh/e;

    .line 27
    .line 28
    if-eq v3, v0, :cond_1

    .line 29
    .line 30
    iget-object v0, v1, LIh/d$a;->f:LRh/c;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/Throwable;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1}, LIh/d$a;->a()V

    .line 41
    .line 42
    .line 43
    iget-object v0, v1, LIh/d$a;->f:LRh/c;

    .line 44
    .line 45
    iget-object v1, v1, LIh/d$a;->a:Lzh/f;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, LRh/c;->f(Lzk/b;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    iget-boolean v0, v1, LIh/d$a;->l:Z

    .line 52
    .line 53
    iget-object v8, v1, LIh/d$a;->h:LTh/i;

    .line 54
    .line 55
    invoke-virtual {v8}, LTh/i;->poll()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    check-cast v8, LPh/c;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    if-nez v8, :cond_2

    .line 64
    .line 65
    iget-object v0, v1, LIh/d$a;->f:LRh/c;

    .line 66
    .line 67
    iget-object v1, v1, LIh/d$a;->a:Lzh/f;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, LRh/c;->f(Lzk/b;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    if-eqz v8, :cond_4

    .line 74
    .line 75
    iput-object v8, v1, LIh/d$a;->x:LPh/c;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    move-object v8, v0

    .line 79
    :cond_4
    :goto_1
    if-eqz v8, :cond_d

    .line 80
    .line 81
    iget-object v11, v8, LPh/c;->d:LTh/g;

    .line 82
    .line 83
    if-eqz v11, :cond_d

    .line 84
    .line 85
    const-wide/16 v12, 0x0

    .line 86
    .line 87
    :goto_2
    cmp-long v14, v12, v6

    .line 88
    .line 89
    const-wide/16 v15, 0x0

    .line 90
    .line 91
    const-wide/16 v9, 0x1

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    if-eqz v14, :cond_a

    .line 95
    .line 96
    iget-boolean v0, v1, LIh/d$a;->k:Z

    .line 97
    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    invoke-virtual {v1}, LIh/d$a;->a()V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_5
    sget-object v0, LRh/e;->IMMEDIATE:LRh/e;

    .line 105
    .line 106
    if-ne v3, v0, :cond_6

    .line 107
    .line 108
    iget-object v0, v1, LIh/d$a;->f:LRh/c;

    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Ljava/lang/Throwable;

    .line 115
    .line 116
    if-eqz v0, :cond_6

    .line 117
    .line 118
    iput-object v4, v1, LIh/d$a;->x:LPh/c;

    .line 119
    .line 120
    invoke-static {v8}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, LIh/d$a;->a()V

    .line 124
    .line 125
    .line 126
    iget-object v0, v1, LIh/d$a;->f:LRh/c;

    .line 127
    .line 128
    iget-object v1, v1, LIh/d$a;->a:Lzh/f;

    .line 129
    .line 130
    invoke-virtual {v0, v1}, LRh/c;->f(Lzk/b;)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_6
    iget-boolean v0, v8, LPh/c;->e:Z

    .line 135
    .line 136
    move-wide/from16 v17, v15

    .line 137
    .line 138
    :try_start_0
    invoke-interface {v11}, LTh/g;->poll()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 142
    if-nez v15, :cond_7

    .line 143
    .line 144
    const/16 v16, 0x1

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_7
    const/16 v16, 0x0

    .line 148
    .line 149
    :goto_3
    if-eqz v0, :cond_8

    .line 150
    .line 151
    if-eqz v16, :cond_8

    .line 152
    .line 153
    iput-object v4, v1, LIh/d$a;->x:LPh/c;

    .line 154
    .line 155
    iget-object v0, v1, LIh/d$a;->j:Lzk/c;

    .line 156
    .line 157
    invoke-interface {v0, v9, v10}, Lzk/c;->s(J)V

    .line 158
    .line 159
    .line 160
    move-object v8, v4

    .line 161
    const/4 v0, 0x1

    .line 162
    goto :goto_5

    .line 163
    :cond_8
    if-eqz v16, :cond_9

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_9
    invoke-interface {v2, v15}, Lzk/b;->c(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    add-long/2addr v12, v9

    .line 170
    invoke-virtual {v8, v9, v10}, LPh/c;->s(J)V

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :catchall_0
    move-exception v0

    .line 175
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 176
    .line 177
    .line 178
    iput-object v4, v1, LIh/d$a;->x:LPh/c;

    .line 179
    .line 180
    invoke-static {v8}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, LIh/d$a;->a()V

    .line 184
    .line 185
    .line 186
    invoke-interface {v2, v0}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_a
    move-wide/from16 v17, v15

    .line 191
    .line 192
    :goto_4
    const/4 v0, 0x0

    .line 193
    :goto_5
    if-nez v14, :cond_e

    .line 194
    .line 195
    iget-boolean v14, v1, LIh/d$a;->k:Z

    .line 196
    .line 197
    if-eqz v14, :cond_b

    .line 198
    .line 199
    invoke-virtual {v1}, LIh/d$a;->a()V

    .line 200
    .line 201
    .line 202
    return-void

    .line 203
    :cond_b
    sget-object v14, LRh/e;->IMMEDIATE:LRh/e;

    .line 204
    .line 205
    if-ne v3, v14, :cond_c

    .line 206
    .line 207
    iget-object v14, v1, LIh/d$a;->f:LRh/c;

    .line 208
    .line 209
    invoke-virtual {v14}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v14

    .line 213
    check-cast v14, Ljava/lang/Throwable;

    .line 214
    .line 215
    if-eqz v14, :cond_c

    .line 216
    .line 217
    iput-object v4, v1, LIh/d$a;->x:LPh/c;

    .line 218
    .line 219
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 220
    .line 221
    .line 222
    invoke-static {v8}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1}, LIh/d$a;->a()V

    .line 226
    .line 227
    .line 228
    iget-object v0, v1, LIh/d$a;->f:LRh/c;

    .line 229
    .line 230
    iget-object v1, v1, LIh/d$a;->a:Lzh/f;

    .line 231
    .line 232
    invoke-virtual {v0, v1}, LRh/c;->f(Lzk/b;)V

    .line 233
    .line 234
    .line 235
    return-void

    .line 236
    :cond_c
    iget-boolean v14, v8, LPh/c;->e:Z

    .line 237
    .line 238
    invoke-interface {v11}, LTh/g;->isEmpty()Z

    .line 239
    .line 240
    .line 241
    move-result v11

    .line 242
    if-eqz v14, :cond_e

    .line 243
    .line 244
    if-eqz v11, :cond_e

    .line 245
    .line 246
    iput-object v4, v1, LIh/d$a;->x:LPh/c;

    .line 247
    .line 248
    iget-object v0, v1, LIh/d$a;->j:Lzk/c;

    .line 249
    .line 250
    invoke-interface {v0, v9, v10}, Lzk/c;->s(J)V

    .line 251
    .line 252
    .line 253
    move-object v8, v4

    .line 254
    const/4 v0, 0x1

    .line 255
    goto :goto_6

    .line 256
    :cond_d
    const-wide/16 v17, 0x0

    .line 257
    .line 258
    move-wide/from16 v12, v17

    .line 259
    .line 260
    const/4 v0, 0x0

    .line 261
    :cond_e
    :goto_6
    cmp-long v4, v12, v17

    .line 262
    .line 263
    if-eqz v4, :cond_f

    .line 264
    .line 265
    const-wide v9, 0x7fffffffffffffffL

    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    cmp-long v4, v6, v9

    .line 271
    .line 272
    if-eqz v4, :cond_f

    .line 273
    .line 274
    iget-object v4, v1, LIh/d$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 275
    .line 276
    neg-long v6, v12

    .line 277
    invoke-virtual {v4, v6, v7}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 278
    .line 279
    .line 280
    :cond_f
    if-eqz v0, :cond_11

    .line 281
    .line 282
    :cond_10
    move-object v0, v8

    .line 283
    goto/16 :goto_0

    .line 284
    .line 285
    :cond_11
    neg-int v0, v5

    .line 286
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 287
    .line 288
    .line 289
    move-result v5

    .line 290
    if-nez v5, :cond_10

    .line 291
    .line 292
    :goto_7
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LIh/d$a;->f:LRh/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, LIh/d$a;->l:Z

    .line 11
    .line 12
    invoke-virtual {p0}, LIh/d$a;->e()V

    .line 13
    .line 14
    .line 15
    :cond_0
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
    iget-object v0, p0, LIh/d$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-static {v0, p1, p2}, Lcom/apple/android/music/library3/librarypin/q;->d(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LIh/d$a;->e()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
