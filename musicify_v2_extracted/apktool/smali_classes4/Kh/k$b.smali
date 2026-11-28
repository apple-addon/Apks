.class public final LKh/k$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "MusicApp"

# interfaces
.implements LAh/b;
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/k;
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
        "LAh/b;",
        "Lzh/k<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final L:[LKh/k$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LKh/k$a<",
            "**>;"
        }
    .end annotation
.end field

.field public static final M:[LKh/k$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LKh/k$a<",
            "**>;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = -0x1d634c9cafb5cc5aL


# instance fields
.field public H:I

.field public final a:Lzh/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/k<",
            "-TU;>;"
        }
    .end annotation
.end field

.field public final b:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+",
            "Lzh/j<",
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
            "LKh/k$a<",
            "**>;>;"
        }
    .end annotation
.end field

.field public k:LAh/b;

.field public l:J

.field public x:I

.field public final y:Ljava/util/ArrayDeque;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [LKh/k$a;

    .line 3
    .line 4
    sput-object v1, LKh/k$b;->L:[LKh/k$a;

    .line 5
    .line 6
    new-array v0, v0, [LKh/k$a;

    .line 7
    .line 8
    sput-object v0, LKh/k$b;->M:[LKh/k$a;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Lzh/k;LDh/g;II)V
    .locals 1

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
    iput-object v0, p0, LKh/k$b;->g:LRh/c;

    .line 10
    .line 11
    iput-object p1, p0, LKh/k$b;->a:Lzh/k;

    .line 12
    .line 13
    iput-object p2, p0, LKh/k$b;->b:LDh/g;

    .line 14
    .line 15
    iput p3, p0, LKh/k$b;->c:I

    .line 16
    .line 17
    iput p4, p0, LKh/k$b;->d:I

    .line 18
    .line 19
    const p1, 0x7fffffff

    .line 20
    .line 21
    .line 22
    if-eq p3, p1, :cond_0

    .line 23
    .line 24
    new-instance p1, Ljava/util/ArrayDeque;

    .line 25
    .line 26
    invoke-direct {p1, p3}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LKh/k$b;->y:Ljava/util/ArrayDeque;

    .line 30
    .line 31
    :cond_0
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 32
    .line 33
    sget-object p2, LKh/k$b;->L:[LKh/k$a;

    .line 34
    .line 35
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LKh/k$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/k$b;->k:LAh/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LEh/b;->p(LAh/b;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LKh/k$b;->k:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LKh/k$b;->a:Lzh/k;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LKh/k$b;->f:Z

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
    iput-boolean v0, p0, LKh/k$b;->f:Z

    .line 8
    .line 9
    invoke-virtual {p0}, LKh/k$b;->g()V

    .line 10
    .line 11
    .line 12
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
    iget-boolean v0, p0, LKh/k$b;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, LKh/k$b;->b:LDh/g;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v0, "The mapper returned a null ObservableSource"

    .line 13
    .line 14
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    check-cast p1, Lzh/j;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    .line 19
    iget v0, p0, LKh/k$b;->c:I

    .line 20
    .line 21
    const v1, 0x7fffffff

    .line 22
    .line 23
    .line 24
    if-eq v0, v1, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget v0, p0, LKh/k$b;->H:I

    .line 28
    .line 29
    iget v1, p0, LKh/k$b;->c:I

    .line 30
    .line 31
    if-ne v0, v1, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, LKh/k$b;->y:Ljava/util/ArrayDeque;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    iput v0, p0, LKh/k$b;->H:I

    .line 45
    .line 46
    monitor-exit p0

    .line 47
    goto :goto_1

    .line 48
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw p1

    .line 50
    :cond_2
    :goto_1
    invoke-virtual {p0, p1}, LKh/k$b;->j(Lzh/j;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :catchall_1
    move-exception p1

    .line 55
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, LKh/k$b;->k:LAh/b;

    .line 59
    .line 60
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, LKh/k$b;->onError(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final d()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LKh/k$b;->h:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, LKh/k$b;->g:LRh/c;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Throwable;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, LKh/k$b;->f()Z

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LKh/k$b;->g:LRh/c;

    .line 21
    .line 22
    iget-object p0, p0, LKh/k$b;->a:Lzh/k;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, LRh/c;->e(Lzh/k;)V

    .line 25
    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LKh/k$b;->h:Z

    .line 3
    .line 4
    invoke-virtual {p0}, LKh/k$b;->f()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, LKh/k$b;->g:LRh/c;

    .line 11
    .line 12
    invoke-virtual {p0}, LRh/c;->d()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LKh/k$b;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public final f()Z
    .locals 3

    .line 1
    iget-object v0, p0, LKh/k$b;->k:LAh/b;

    .line 2
    .line 3
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LKh/k$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    sget-object v0, LKh/k$b;->M:[LKh/k$a;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, [LKh/k$a;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eq p0, v0, :cond_1

    .line 18
    .line 19
    array-length v0, p0

    .line 20
    :goto_0
    if-ge v1, v0, :cond_0

    .line 21
    .line 22
    aget-object v2, p0, v1

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {v2}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_1
    return v1
.end method

.method public final g()V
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
    invoke-virtual {p0}, LKh/k$b;->h()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final h()V
    .locals 12

    .line 1
    iget-object v0, p0, LKh/k$b;->a:Lzh/k;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    :cond_0
    :goto_0
    invoke-virtual {p0}, LKh/k$b;->d()Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    goto/16 :goto_7

    .line 11
    .line 12
    :cond_1
    iget-object v2, p0, LKh/k$b;->e:LTh/f;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v3

    .line 16
    if-eqz v2, :cond_4

    .line 17
    .line 18
    :goto_1
    invoke-virtual {p0}, LKh/k$b;->d()Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-eqz v5, :cond_2

    .line 23
    .line 24
    goto/16 :goto_7

    .line 25
    .line 26
    :cond_2
    invoke-interface {v2}, LTh/g;->poll()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    if-nez v5, :cond_3

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_3
    invoke-interface {v0, v5}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 v4, v4, 0x1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_4
    :goto_2
    const v2, 0x7fffffff

    .line 40
    .line 41
    .line 42
    if-eqz v4, :cond_5

    .line 43
    .line 44
    iget v3, p0, LKh/k$b;->c:I

    .line 45
    .line 46
    if-eq v3, v2, :cond_0

    .line 47
    .line 48
    invoke-virtual {p0, v4}, LKh/k$b;->k(I)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_5
    iget-boolean v5, p0, LKh/k$b;->f:Z

    .line 53
    .line 54
    iget-object v6, p0, LKh/k$b;->e:LTh/f;

    .line 55
    .line 56
    iget-object v7, p0, LKh/k$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 57
    .line 58
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    check-cast v7, [LKh/k$a;

    .line 63
    .line 64
    array-length v8, v7

    .line 65
    iget v9, p0, LKh/k$b;->c:I

    .line 66
    .line 67
    if-eq v9, v2, :cond_6

    .line 68
    .line 69
    monitor-enter p0

    .line 70
    :try_start_0
    iget-object v9, p0, LKh/k$b;->y:Ljava/util/ArrayDeque;

    .line 71
    .line 72
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->size()I

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    monitor-exit p0

    .line 77
    goto :goto_3

    .line 78
    :catchall_0
    move-exception v0

    .line 79
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    throw v0

    .line 81
    :cond_6
    move v9, v3

    .line 82
    :goto_3
    if-eqz v5, :cond_8

    .line 83
    .line 84
    if-eqz v6, :cond_7

    .line 85
    .line 86
    invoke-interface {v6}, LTh/g;->isEmpty()Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_8

    .line 91
    .line 92
    :cond_7
    if-nez v8, :cond_8

    .line 93
    .line 94
    if-nez v9, :cond_8

    .line 95
    .line 96
    iget-object v0, p0, LKh/k$b;->g:LRh/c;

    .line 97
    .line 98
    iget-object p0, p0, LKh/k$b;->a:Lzh/k;

    .line 99
    .line 100
    invoke-virtual {v0, p0}, LRh/c;->e(Lzh/k;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_8
    if-eqz v8, :cond_12

    .line 105
    .line 106
    add-int/lit8 v5, v8, -0x1

    .line 107
    .line 108
    iget v6, p0, LKh/k$b;->x:I

    .line 109
    .line 110
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    move v6, v3

    .line 115
    :goto_4
    if-ge v6, v8, :cond_11

    .line 116
    .line 117
    invoke-virtual {p0}, LKh/k$b;->d()Z

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    if-eqz v9, :cond_9

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_9
    aget-object v9, v7, v5

    .line 125
    .line 126
    iget-object v10, v9, LKh/k$a;->c:LTh/g;

    .line 127
    .line 128
    if-eqz v10, :cond_d

    .line 129
    .line 130
    :cond_a
    :try_start_1
    invoke-interface {v10}, LTh/g;->poll()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 134
    if-nez v11, :cond_b

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_b
    invoke-interface {v0, v11}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, LKh/k$b;->d()Z

    .line 141
    .line 142
    .line 143
    move-result v11

    .line 144
    if-eqz v11, :cond_a

    .line 145
    .line 146
    goto :goto_7

    .line 147
    :catchall_1
    move-exception v10

    .line 148
    invoke-static {v10}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v9}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 152
    .line 153
    .line 154
    iget-object v11, p0, LKh/k$b;->g:LRh/c;

    .line 155
    .line 156
    invoke-virtual {v11, v10}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, LKh/k$b;->d()Z

    .line 160
    .line 161
    .line 162
    move-result v10

    .line 163
    if-eqz v10, :cond_c

    .line 164
    .line 165
    goto :goto_7

    .line 166
    :cond_c
    invoke-virtual {p0, v9}, LKh/k$b;->i(LKh/k$a;)V

    .line 167
    .line 168
    .line 169
    add-int/lit8 v4, v4, 0x1

    .line 170
    .line 171
    add-int/lit8 v5, v5, 0x1

    .line 172
    .line 173
    if-ne v5, v8, :cond_10

    .line 174
    .line 175
    goto :goto_6

    .line 176
    :cond_d
    :goto_5
    iget-boolean v10, v9, LKh/k$a;->b:Z

    .line 177
    .line 178
    iget-object v11, v9, LKh/k$a;->c:LTh/g;

    .line 179
    .line 180
    if-eqz v10, :cond_f

    .line 181
    .line 182
    if-eqz v11, :cond_e

    .line 183
    .line 184
    invoke-interface {v11}, LTh/g;->isEmpty()Z

    .line 185
    .line 186
    .line 187
    move-result v10

    .line 188
    if-eqz v10, :cond_f

    .line 189
    .line 190
    :cond_e
    invoke-virtual {p0, v9}, LKh/k$b;->i(LKh/k$a;)V

    .line 191
    .line 192
    .line 193
    add-int/lit8 v4, v4, 0x1

    .line 194
    .line 195
    :cond_f
    add-int/lit8 v5, v5, 0x1

    .line 196
    .line 197
    if-ne v5, v8, :cond_10

    .line 198
    .line 199
    :goto_6
    move v5, v3

    .line 200
    :cond_10
    add-int/lit8 v6, v6, 0x1

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_11
    iput v5, p0, LKh/k$b;->x:I

    .line 204
    .line 205
    :cond_12
    if-eqz v4, :cond_13

    .line 206
    .line 207
    iget v3, p0, LKh/k$b;->c:I

    .line 208
    .line 209
    if-eq v3, v2, :cond_0

    .line 210
    .line 211
    invoke-virtual {p0, v4}, LKh/k$b;->k(I)V

    .line 212
    .line 213
    .line 214
    goto/16 :goto_0

    .line 215
    .line 216
    :cond_13
    neg-int v1, v1

    .line 217
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    if-nez v1, :cond_0

    .line 222
    .line 223
    :goto_7
    return-void
.end method

.method public final i(LKh/k$a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKh/k$a<",
            "TT;TU;>;)V"
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, LKh/k$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, [LKh/k$a;

    .line 8
    .line 9
    array-length v2, v1

    .line 10
    const/4 v3, 0x0

    .line 11
    move v4, v3

    .line 12
    :goto_1
    if-ge v4, v2, :cond_1

    .line 13
    .line 14
    aget-object v5, v1, v4

    .line 15
    .line 16
    if-ne v5, p1, :cond_0

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v4, -0x1

    .line 23
    :goto_2
    if-gez v4, :cond_2

    .line 24
    .line 25
    goto :goto_4

    .line 26
    :cond_2
    const/4 v5, 0x1

    .line 27
    if-ne v2, v5, :cond_3

    .line 28
    .line 29
    sget-object v2, LKh/k$b;->L:[LKh/k$a;

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_3
    add-int/lit8 v6, v2, -0x1

    .line 33
    .line 34
    new-array v6, v6, [LKh/k$a;

    .line 35
    .line 36
    invoke-static {v1, v3, v6, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v3, v4, 0x1

    .line 40
    .line 41
    sub-int/2addr v2, v4

    .line 42
    sub-int/2addr v2, v5

    .line 43
    invoke-static {v1, v3, v6, v4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 44
    .line 45
    .line 46
    move-object v2, v6

    .line 47
    :cond_4
    :goto_3
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_5

    .line 52
    .line 53
    :goto_4
    return-void

    .line 54
    :cond_5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eq v3, v1, :cond_4

    .line 59
    .line 60
    goto :goto_0
.end method

.method public final j(Lzh/j;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/j<",
            "+TU;>;)V"
        }
    .end annotation

    .line 1
    :cond_0
    instance-of v0, p1, LDh/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_7

    .line 5
    .line 6
    check-cast p1, LDh/i;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    const v2, 0x7fffffff

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-interface {p1}, LDh/i;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0, v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    iget-object v3, p0, LKh/k$b;->a:Lzh/k;

    .line 32
    .line 33
    invoke-interface {v3, p1}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_5

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    iget-object v3, p0, LKh/k$b;->e:LTh/f;

    .line 44
    .line 45
    if-nez v3, :cond_4

    .line 46
    .line 47
    iget v3, p0, LKh/k$b;->c:I

    .line 48
    .line 49
    if-ne v3, v2, :cond_3

    .line 50
    .line 51
    new-instance v3, LTh/i;

    .line 52
    .line 53
    iget v4, p0, LKh/k$b;->d:I

    .line 54
    .line 55
    invoke-direct {v3, v4}, LTh/i;-><init>(I)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    new-instance v3, LTh/h;

    .line 60
    .line 61
    iget v4, p0, LKh/k$b;->c:I

    .line 62
    .line 63
    invoke-direct {v3, v4}, LTh/h;-><init>(I)V

    .line 64
    .line 65
    .line 66
    :goto_0
    iput-object v3, p0, LKh/k$b;->e:LTh/f;

    .line 67
    .line 68
    :cond_4
    invoke-interface {v3, p1}, LTh/g;->offer(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_5

    .line 76
    .line 77
    goto :goto_5

    .line 78
    :cond_5
    invoke-virtual {p0}, LKh/k$b;->h()V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    iget-object v3, p0, LKh/k$b;->g:LRh/c;

    .line 87
    .line 88
    invoke-virtual {v3, p1}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, LKh/k$b;->g()V

    .line 92
    .line 93
    .line 94
    :goto_1
    iget p1, p0, LKh/k$b;->c:I

    .line 95
    .line 96
    if-eq p1, v2, :cond_a

    .line 97
    .line 98
    monitor-enter p0

    .line 99
    :try_start_1
    iget-object p1, p0, LKh/k$b;->y:Ljava/util/ArrayDeque;

    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    check-cast p1, Lzh/j;

    .line 106
    .line 107
    if-nez p1, :cond_6

    .line 108
    .line 109
    iget v1, p0, LKh/k$b;->H:I

    .line 110
    .line 111
    sub-int/2addr v1, v0

    .line 112
    iput v1, p0, LKh/k$b;->H:I

    .line 113
    .line 114
    move v1, v0

    .line 115
    goto :goto_2

    .line 116
    :catchall_1
    move-exception p1

    .line 117
    goto :goto_3

    .line 118
    :cond_6
    :goto_2
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 119
    if-eqz v1, :cond_0

    .line 120
    .line 121
    invoke-virtual {p0}, LKh/k$b;->g()V

    .line 122
    .line 123
    .line 124
    goto :goto_5

    .line 125
    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 126
    throw p1

    .line 127
    :cond_7
    new-instance v0, LKh/k$a;

    .line 128
    .line 129
    iget-wide v2, p0, LKh/k$b;->l:J

    .line 130
    .line 131
    const-wide/16 v4, 0x1

    .line 132
    .line 133
    add-long/2addr v2, v4

    .line 134
    iput-wide v2, p0, LKh/k$b;->l:J

    .line 135
    .line 136
    invoke-direct {v0, p0}, LKh/k$a;-><init>(LKh/k$b;)V

    .line 137
    .line 138
    .line 139
    :goto_4
    iget-object v2, p0, LKh/k$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 140
    .line 141
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    check-cast v3, [LKh/k$a;

    .line 146
    .line 147
    sget-object v4, LKh/k$b;->M:[LKh/k$a;

    .line 148
    .line 149
    if-ne v3, v4, :cond_8

    .line 150
    .line 151
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 152
    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_8
    array-length v4, v3

    .line 156
    add-int/lit8 v5, v4, 0x1

    .line 157
    .line 158
    new-array v5, v5, [LKh/k$a;

    .line 159
    .line 160
    invoke-static {v3, v1, v5, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 161
    .line 162
    .line 163
    aput-object v0, v5, v4

    .line 164
    .line 165
    :cond_9
    invoke-virtual {v2, v3, v5}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-eqz v4, :cond_b

    .line 170
    .line 171
    invoke-interface {p1, v0}, Lzh/j;->d(Lzh/k;)V

    .line 172
    .line 173
    .line 174
    :cond_a
    :goto_5
    return-void

    .line 175
    :cond_b
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    if-eq v4, v3, :cond_9

    .line 180
    .line 181
    goto :goto_4
.end method

.method public final k(I)V
    .locals 1

    .line 1
    :goto_0
    add-int/lit8 v0, p1, -0x1

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object p1, p0, LKh/k$b;->y:Ljava/util/ArrayDeque;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lzh/j;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget p1, p0, LKh/k$b;->H:I

    .line 17
    .line 18
    add-int/lit8 p1, p1, -0x1

    .line 19
    .line 20
    iput p1, p0, LKh/k$b;->H:I

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    goto :goto_1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-virtual {p0, p1}, LKh/k$b;->j(Lzh/j;)V

    .line 28
    .line 29
    .line 30
    :goto_1
    move p1, v0

    .line 31
    goto :goto_0

    .line 32
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p1

    .line 34
    :cond_1
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LKh/k$b;->f:Z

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
    iget-object v0, p0, LKh/k$b;->g:LRh/c;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, LKh/k$b;->f:Z

    .line 19
    .line 20
    invoke-virtual {p0}, LKh/k$b;->g()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method
