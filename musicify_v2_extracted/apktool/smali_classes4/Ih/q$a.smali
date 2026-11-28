.class public final LIh/q$a;
.super LQh/f;
.source "MusicApp"

# interfaces
.implements Lzh/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LQh/f;",
        "Lzh/f<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x3865630f1b3455e1L


# instance fields
.field public final h:Lzh/f;

.field public final j:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lzk/a<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field public k:Z

.field public l:Z

.field public x:J


# direct methods
.method public constructor <init>(Lzh/f;LDh/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQh/f;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/q$a;->h:Lzh/f;

    .line 5
    .line 6
    iput-object p2, p0, LIh/q$a;->j:LDh/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LIh/q$a;->l:Z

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
    iput-boolean v0, p0, LIh/q$a;->l:Z

    .line 8
    .line 9
    iput-boolean v0, p0, LIh/q$a;->k:Z

    .line 10
    .line 11
    iget-object p0, p0, LIh/q$a;->h:Lzh/f;

    .line 12
    .line 13
    invoke-interface {p0}, Lzk/b;->b()V

    .line 14
    .line 15
    .line 16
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
    iget-boolean v0, p0, LIh/q$a;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, LIh/q$a;->k:Z

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget-wide v0, p0, LIh/q$a;->x:J

    .line 11
    .line 12
    const-wide/16 v2, 0x1

    .line 13
    .line 14
    add-long/2addr v0, v2

    .line 15
    iput-wide v0, p0, LIh/q$a;->x:J

    .line 16
    .line 17
    :cond_1
    iget-object p0, p0, LIh/q$a;->h:Lzh/f;

    .line 18
    .line 19
    invoke-interface {p0, p1}, Lzk/b;->c(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LQh/f;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lzk/c;->cancel()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const-string v0, "s is null"

    .line 10
    .line 11
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_3

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    iput-object p1, p0, LQh/f;->a:Lzk/c;

    .line 29
    .line 30
    iget-wide v0, p0, LQh/f;->b:J

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, LQh/f;->e()V

    .line 39
    .line 40
    .line 41
    :cond_1
    const-wide/16 v2, 0x0

    .line 42
    .line 43
    cmp-long p0, v0, v2

    .line 44
    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void

    .line 51
    :cond_3
    iget-object v0, p0, LQh/f;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lzk/c;

    .line 58
    .line 59
    invoke-virtual {p0}, LQh/f;->a()V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 9

    .line 1
    iget-boolean v0, p0, LIh/q$a;->k:Z

    .line 2
    .line 3
    iget-object v1, p0, LIh/q$a;->h:Lzh/f;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-boolean p0, p0, LIh/q$a;->l:Z

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-interface {v1, p1}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, LIh/q$a;->k:Z

    .line 21
    .line 22
    :try_start_0
    iget-object v2, p0, LIh/q$a;->j:LDh/g;

    .line 23
    .line 24
    invoke-interface {v2, p1}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const-string v3, "The nextSupplier returned a null Publisher"

    .line 29
    .line 30
    invoke-static {v2, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    check-cast v2, Lzk/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    iget-wide v3, p0, LIh/q$a;->x:J

    .line 36
    .line 37
    const-wide/16 v5, 0x0

    .line 38
    .line 39
    cmp-long p1, v3, v5

    .line 40
    .line 41
    if-eqz p1, :cond_7

    .line 42
    .line 43
    iget-boolean p1, p0, LQh/f;->g:Z

    .line 44
    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_6

    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    invoke-virtual {p0, p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_6

    .line 60
    .line 61
    iget-wide v0, p0, LQh/f;->b:J

    .line 62
    .line 63
    const-wide v7, 0x7fffffffffffffffL

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    cmp-long p1, v0, v7

    .line 69
    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    sub-long/2addr v0, v3

    .line 73
    cmp-long p1, v0, v5

    .line 74
    .line 75
    if-gez p1, :cond_3

    .line 76
    .line 77
    new-instance p1, LBh/e;

    .line 78
    .line 79
    const-string v3, "More produced than requested: "

    .line 80
    .line 81
    invoke-static {v0, v1, v3}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    move-wide v5, v0

    .line 93
    :goto_0
    iput-wide v5, p0, LQh/f;->b:J

    .line 94
    .line 95
    :cond_4
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_5

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_5
    invoke-virtual {p0}, LQh/f;->e()V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_6
    iget-object p1, p0, LQh/f;->e:Ljava/util/concurrent/atomic/AtomicLong;

    .line 107
    .line 108
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/library3/librarypin/q;->d(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, LQh/f;->a()V

    .line 112
    .line 113
    .line 114
    :cond_7
    :goto_1
    invoke-interface {v2, p0}, Lzk/a;->a(Lzh/f;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :catchall_0
    move-exception p0

    .line 119
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    new-instance v0, LBh/a;

    .line 123
    .line 124
    filled-new-array {p1, p0}, [Ljava/lang/Throwable;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-direct {v0, p0}, LBh/a;-><init>([Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    invoke-interface {v1, v0}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    return-void
.end method
