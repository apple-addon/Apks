.class public final LIh/h$a;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "MusicApp"

# interfaces
.implements Lzh/f;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Lzk/c;",
        ">;",
        "Lzh/f<",
        "TU;>;",
        "LAh/b;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x3fec6c572fe7d027L


# instance fields
.field public final a:J

.field public final b:LIh/h$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIh/h$b<",
            "TT;TU;>;"
        }
    .end annotation
.end field

.field public final c:I

.field public final d:I

.field public volatile e:Z

.field public volatile f:LTh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/g<",
            "TU;>;"
        }
    .end annotation
.end field

.field public g:J

.field public h:I


# direct methods
.method public constructor <init>(LIh/h$b;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIh/h$b<",
            "TT;TU;>;IJ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p3, p0, LIh/h$a;->a:J

    .line 5
    .line 6
    iput-object p1, p0, LIh/h$a;->b:LIh/h$b;

    .line 7
    .line 8
    iput p2, p0, LIh/h$a;->d:I

    .line 9
    .line 10
    shr-int/lit8 p1, p2, 0x2

    .line 11
    .line 12
    iput p1, p0, LIh/h$a;->c:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 2

    .line 1
    iget v0, p0, LIh/h$a;->h:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    iget-wide v0, p0, LIh/h$a;->g:J

    .line 7
    .line 8
    add-long/2addr v0, p1

    .line 9
    iget p1, p0, LIh/h$a;->c:I

    .line 10
    .line 11
    int-to-long p1, p1

    .line 12
    cmp-long p1, v0, p1

    .line 13
    .line 14
    if-ltz p1, :cond_0

    .line 15
    .line 16
    const-wide/16 p1, 0x0

    .line 17
    .line 18
    iput-wide p1, p0, LIh/h$a;->g:J

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lzk/c;

    .line 25
    .line 26
    invoke-interface {p0, v0, v1}, Lzk/c;->s(J)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iput-wide v0, p0, LIh/h$a;->g:J

    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LIh/h$a;->e:Z

    .line 3
    .line 4
    iget-object p0, p0, LIh/h$a;->b:LIh/h$b;

    .line 5
    .line 6
    invoke-virtual {p0}, LIh/h$b;->e()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, LIh/h$a;->h:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_9

    .line 5
    .line 6
    iget-object v0, p0, LIh/h$a;->b:LIh/h$b;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_5

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_5

    .line 21
    .line 22
    iget-object v1, v0, LIh/h$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    iget-object v3, p0, LIh/h$a;->f:LTh/g;

    .line 29
    .line 30
    const-wide/16 v4, 0x0

    .line 31
    .line 32
    cmp-long v4, v1, v4

    .line 33
    .line 34
    if-eqz v4, :cond_2

    .line 35
    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-interface {v3}, LTh/g;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    :cond_0
    iget-object v3, v0, LIh/h$b;->a:Lzh/f;

    .line 45
    .line 46
    invoke-interface {v3, p1}, Lzk/b;->c(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const-wide v3, 0x7fffffffffffffffL

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    cmp-long p1, v1, v3

    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object p1, v0, LIh/h$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 61
    .line 62
    .line 63
    :cond_1
    const-wide/16 v1, 0x1

    .line 64
    .line 65
    invoke-virtual {p0, v1, v2}, LIh/h$a;->a(J)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    if-nez v3, :cond_3

    .line 70
    .line 71
    new-instance v3, LTh/h;

    .line 72
    .line 73
    iget v1, v0, LIh/h$b;->d:I

    .line 74
    .line 75
    invoke-direct {v3, v1}, LTh/h;-><init>(I)V

    .line 76
    .line 77
    .line 78
    iput-object v3, p0, LIh/h$a;->f:LTh/g;

    .line 79
    .line 80
    :cond_3
    invoke-interface {v3, p1}, LTh/g;->offer(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-nez p0, :cond_4

    .line 85
    .line 86
    new-instance p0, LBh/f;

    .line 87
    .line 88
    invoke-direct {p0}, LBh/f;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, p0}, LIh/h$b;->onError(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    :goto_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-nez p0, :cond_8

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    iget-object v1, p0, LIh/h$a;->f:LTh/g;

    .line 102
    .line 103
    if-nez v1, :cond_6

    .line 104
    .line 105
    new-instance v1, LTh/h;

    .line 106
    .line 107
    iget v2, v0, LIh/h$b;->d:I

    .line 108
    .line 109
    invoke-direct {v1, v2}, LTh/h;-><init>(I)V

    .line 110
    .line 111
    .line 112
    iput-object v1, p0, LIh/h$a;->f:LTh/g;

    .line 113
    .line 114
    :cond_6
    invoke-interface {v1, p1}, LTh/g;->offer(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-nez p0, :cond_7

    .line 119
    .line 120
    new-instance p0, LBh/f;

    .line 121
    .line 122
    invoke-direct {p0}, LBh/f;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, p0}, LIh/h$b;->onError(Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-eqz p0, :cond_8

    .line 134
    .line 135
    :goto_1
    return-void

    .line 136
    :cond_8
    invoke-virtual {v0}, LIh/h$b;->g()V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_9
    iget-object p0, p0, LIh/h$a;->b:LIh/h$b;

    .line 141
    .line 142
    invoke-virtual {p0}, LIh/h$b;->e()V

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 3

    .line 1
    invoke-static {p0, p1}, LQh/g;->e(Ljava/util/concurrent/atomic/AtomicReference;Lzk/c;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    instance-of v0, p1, LTh/d;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, LTh/d;

    .line 13
    .line 14
    const/4 v1, 0x7

    .line 15
    invoke-interface {v0, v1}, LTh/c;->g(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x1

    .line 20
    if-ne v1, v2, :cond_0

    .line 21
    .line 22
    iput v1, p0, LIh/h$a;->h:I

    .line 23
    .line 24
    iput-object v0, p0, LIh/h$a;->f:LTh/g;

    .line 25
    .line 26
    iput-boolean v2, p0, LIh/h$a;->e:Z

    .line 27
    .line 28
    iget-object p0, p0, LIh/h$a;->b:LIh/h$b;

    .line 29
    .line 30
    invoke-virtual {p0}, LIh/h$b;->e()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    const/4 v2, 0x2

    .line 35
    if-ne v1, v2, :cond_1

    .line 36
    .line 37
    iput v1, p0, LIh/h$a;->h:I

    .line 38
    .line 39
    iput-object v0, p0, LIh/h$a;->f:LTh/g;

    .line 40
    .line 41
    :cond_1
    iget p0, p0, LIh/h$a;->d:I

    .line 42
    .line 43
    int-to-long v0, p0

    .line 44
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
.end method

.method public final dispose()V
    .locals 0

    .line 1
    invoke-static {p0}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final e()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, LQh/g;->CANCELLED:LQh/g;

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    sget-object v0, LQh/g;->CANCELLED:LQh/g;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LIh/h$a;->b:LIh/h$b;

    .line 7
    .line 8
    iget-object v1, v0, LIh/h$b;->g:LRh/c;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, LIh/h$a;->e:Z

    .line 18
    .line 19
    iget-object p0, v0, LIh/h$b;->l:Lzk/c;

    .line 20
    .line 21
    invoke-interface {p0}, Lzk/c;->cancel()V

    .line 22
    .line 23
    .line 24
    iget-object p0, v0, LIh/h$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    .line 26
    sget-object p1, LIh/h$b;->T:[LIh/h$a;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, [LIh/h$a;

    .line 33
    .line 34
    array-length p1, p0

    .line 35
    const/4 v1, 0x0

    .line 36
    :goto_0
    if-ge v1, p1, :cond_0

    .line 37
    .line 38
    aget-object v2, p0, v1

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {v2}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-virtual {v0}, LIh/h$b;->e()V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method
