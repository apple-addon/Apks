.class public final LKh/v$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "MusicApp"

# interfaces
.implements Lzh/k;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lzh/k<",
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# static fields
.field public static final k:LKh/v$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKh/v$a<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = -0x3072c973d405526bL


# instance fields
.field public final a:Lzh/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/k<",
            "-TR;>;"
        }
    .end annotation
.end field

.field public final b:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+",
            "Lzh/j<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final c:I

.field public final d:LRh/c;

.field public volatile e:Z

.field public volatile f:Z

.field public g:LAh/b;

.field public final h:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LKh/v$a<",
            "TT;TR;>;>;"
        }
    .end annotation
.end field

.field public volatile j:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LKh/v$a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-wide/16 v3, -0x1

    .line 6
    .line 7
    invoke-direct {v0, v2, v3, v4, v1}, LKh/v$a;-><init>(LKh/v$b;JI)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LKh/v$b;->k:LKh/v$a;

    .line 11
    .line 12
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Lzh/k;LDh/g;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LKh/v$b;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    iput-object p1, p0, LKh/v$b;->a:Lzh/k;

    .line 12
    .line 13
    iput-object p2, p0, LKh/v$b;->b:LDh/g;

    .line 14
    .line 15
    iput p3, p0, LKh/v$b;->c:I

    .line 16
    .line 17
    new-instance p1, LRh/c;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, LKh/v$b;->d:LRh/c;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/v$b;->g:LAh/b;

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
    iput-object p1, p0, LKh/v$b;->g:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LKh/v$b;->a:Lzh/k;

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
    iget-boolean v0, p0, LKh/v$b;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LKh/v$b;->e:Z

    .line 7
    .line 8
    invoke-virtual {p0}, LKh/v$b;->d()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LKh/v$b;->j:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    add-long/2addr v0, v2

    .line 6
    iput-wide v0, p0, LKh/v$b;->j:J

    .line 7
    .line 8
    iget-object v2, p0, LKh/v$b;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, LKh/v$a;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-static {v2}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    :try_start_0
    iget-object v2, p0, LKh/v$b;->b:LDh/g;

    .line 22
    .line 23
    invoke-interface {v2, p1}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v2, "The ObservableSource returned is null"

    .line 28
    .line 29
    invoke-static {p1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    check-cast p1, Lzh/j;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    new-instance v2, LKh/v$a;

    .line 35
    .line 36
    iget v3, p0, LKh/v$b;->c:I

    .line 37
    .line 38
    invoke-direct {v2, p0, v0, v1, v3}, LKh/v$a;-><init>(LKh/v$b;JI)V

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-object v0, p0, LKh/v$b;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, LKh/v$a;

    .line 48
    .line 49
    sget-object v1, LKh/v$b;->k:LKh/v$a;

    .line 50
    .line 51
    if-ne v0, v1, :cond_1

    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    iget-object v1, p0, LKh/v$b;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 55
    .line 56
    :cond_2
    invoke-virtual {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_3

    .line 61
    .line 62
    invoke-interface {p1, v2}, Lzh/j;->d(Lzh/k;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    if-eq v3, v0, :cond_2

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception p1

    .line 74
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, LKh/v$b;->g:LAh/b;

    .line 78
    .line 79
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, p1}, LKh/v$b;->onError(Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final d()V
    .locals 12

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_9

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, LKh/v$b;->a:Lzh/k;

    .line 10
    .line 11
    iget-object v1, p0, LKh/v$b;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    move v3, v2

    .line 15
    :cond_1
    :goto_0
    iget-boolean v4, p0, LKh/v$b;->f:Z

    .line 16
    .line 17
    if-eqz v4, :cond_2

    .line 18
    .line 19
    goto/16 :goto_9

    .line 20
    .line 21
    :cond_2
    iget-boolean v4, p0, LKh/v$b;->e:Z

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    if-eqz v4, :cond_5

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    if-nez v4, :cond_3

    .line 31
    .line 32
    move v4, v2

    .line 33
    goto :goto_1

    .line 34
    :cond_3
    move v4, v5

    .line 35
    :goto_1
    iget-object v6, p0, LKh/v$b;->d:LRh/c;

    .line 36
    .line 37
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    check-cast v6, Ljava/lang/Throwable;

    .line 42
    .line 43
    if-eqz v6, :cond_4

    .line 44
    .line 45
    iget-object p0, p0, LKh/v$b;->d:LRh/c;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, LRh/c;->e(Lzh/k;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_4
    if-eqz v4, :cond_5

    .line 52
    .line 53
    invoke-interface {v0}, Lzh/k;->b()V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_5
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    check-cast v4, LKh/v$a;

    .line 62
    .line 63
    if-eqz v4, :cond_11

    .line 64
    .line 65
    iget-object v6, v4, LKh/v$a;->d:LTh/g;

    .line 66
    .line 67
    if-eqz v6, :cond_11

    .line 68
    .line 69
    move v7, v5

    .line 70
    :goto_2
    iget-boolean v8, p0, LKh/v$b;->f:Z

    .line 71
    .line 72
    if-eqz v8, :cond_6

    .line 73
    .line 74
    goto/16 :goto_9

    .line 75
    .line 76
    :cond_6
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    if-eq v4, v8, :cond_7

    .line 81
    .line 82
    :goto_3
    move v7, v2

    .line 83
    goto :goto_8

    .line 84
    :cond_7
    iget-object v8, p0, LKh/v$b;->d:LRh/c;

    .line 85
    .line 86
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    check-cast v8, Ljava/lang/Throwable;

    .line 91
    .line 92
    if-eqz v8, :cond_8

    .line 93
    .line 94
    iget-object p0, p0, LKh/v$b;->d:LRh/c;

    .line 95
    .line 96
    invoke-virtual {p0, v0}, LRh/c;->e(Lzh/k;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_8
    iget-boolean v8, v4, LKh/v$a;->e:Z

    .line 101
    .line 102
    const/4 v9, 0x0

    .line 103
    :try_start_0
    invoke-interface {v6}, LTh/g;->poll()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    goto :goto_5

    .line 108
    :catchall_0
    move-exception v7

    .line 109
    invoke-static {v7}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    iget-object v10, p0, LKh/v$b;->d:LRh/c;

    .line 113
    .line 114
    invoke-virtual {v10, v7}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 115
    .line 116
    .line 117
    :cond_9
    invoke-virtual {v1, v4, v9}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-eqz v7, :cond_a

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_a
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    if-eq v7, v4, :cond_9

    .line 129
    .line 130
    :goto_4
    iget-object v7, p0, LKh/v$b;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 131
    .line 132
    sget-object v10, LKh/v$b;->k:LKh/v$a;

    .line 133
    .line 134
    invoke-virtual {v7, v10}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    check-cast v7, LKh/v$a;

    .line 139
    .line 140
    if-eqz v7, :cond_b

    .line 141
    .line 142
    invoke-static {v7}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 143
    .line 144
    .line 145
    :cond_b
    iget-object v7, p0, LKh/v$b;->g:LAh/b;

    .line 146
    .line 147
    invoke-interface {v7}, LAh/b;->dispose()V

    .line 148
    .line 149
    .line 150
    iput-boolean v2, p0, LKh/v$b;->e:Z

    .line 151
    .line 152
    move v7, v2

    .line 153
    move-object v10, v9

    .line 154
    :goto_5
    if-nez v10, :cond_c

    .line 155
    .line 156
    move v11, v2

    .line 157
    goto :goto_6

    .line 158
    :cond_c
    move v11, v5

    .line 159
    :goto_6
    if-eqz v8, :cond_f

    .line 160
    .line 161
    if-eqz v11, :cond_f

    .line 162
    .line 163
    :cond_d
    invoke-virtual {v1, v4, v9}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    if-eqz v5, :cond_e

    .line 168
    .line 169
    goto :goto_7

    .line 170
    :cond_e
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    if-eq v5, v4, :cond_d

    .line 175
    .line 176
    :goto_7
    goto :goto_3

    .line 177
    :cond_f
    if-eqz v11, :cond_10

    .line 178
    .line 179
    :goto_8
    if-eqz v7, :cond_11

    .line 180
    .line 181
    goto/16 :goto_0

    .line 182
    .line 183
    :cond_10
    invoke-interface {v0, v10}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_11
    neg-int v3, v3

    .line 188
    invoke-virtual {p0, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-nez v3, :cond_1

    .line 193
    .line 194
    :goto_9
    return-void
.end method

.method public final dispose()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LKh/v$b;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LKh/v$b;->f:Z

    .line 7
    .line 8
    iget-object v0, p0, LKh/v$b;->g:LAh/b;

    .line 9
    .line 10
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LKh/v$b;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    sget-object v1, LKh/v$b;->k:LKh/v$a;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, LKh/v$a;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p0, p0, LKh/v$b;->d:LRh/c;

    .line 29
    .line 30
    invoke-virtual {p0}, LRh/c;->d()V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LKh/v$b;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LKh/v$b;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LKh/v$b;->d:LRh/c;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LRh/c;->b(Ljava/lang/Throwable;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, LKh/v$b;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    sget-object v0, LKh/v$b;->k:LKh/v$a;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LKh/v$a;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-static {p1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 p1, 0x1

    .line 29
    iput-boolean p1, p0, LKh/v$b;->e:Z

    .line 30
    .line 31
    invoke-virtual {p0}, LKh/v$b;->d()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
