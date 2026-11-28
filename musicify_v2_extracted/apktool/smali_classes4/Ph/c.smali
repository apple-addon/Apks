.class public final LPh/c;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "MusicApp"

# interfaces
.implements Lzh/f;
.implements Lzk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Lzk/c;",
        ">;",
        "Lzh/f<",
        "TT;>;",
        "Lzk/c;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x51462814a312b8L


# instance fields
.field public final a:LIh/d$a;

.field public final b:I

.field public final c:I

.field public volatile d:LTh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/g<",
            "TT;>;"
        }
    .end annotation
.end field

.field public volatile e:Z

.field public f:J

.field public g:I


# direct methods
.method public constructor <init>(LIh/d$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LPh/c;->a:LIh/d$a;

    .line 5
    .line 6
    iput p2, p0, LPh/c;->b:I

    .line 7
    .line 8
    iput p2, p0, LPh/c;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, LPh/c;->a:LIh/d$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, p0, LPh/c;->e:Z

    .line 8
    .line 9
    invoke-virtual {v0}, LIh/d$a;->e()V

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
    iget v0, p0, LPh/c;->g:I

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, LPh/c;->a:LIh/d$a;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LPh/c;->d:LTh/g;

    .line 11
    .line 12
    invoke-interface {v1, p1}, LTh/g;->offer(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, LIh/d$a;->e()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {p0}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, LBh/c;

    .line 26
    .line 27
    const-string v1, "Could not emit value due to lack of requests"

    .line 28
    .line 29
    invoke-direct {p1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, LIh/d$a;->f:LRh/c;

    .line 33
    .line 34
    invoke-virtual {v1, p1}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    iput-boolean p1, p0, LPh/c;->e:Z

    .line 42
    .line 43
    iget-object p0, v0, LIh/d$a;->e:LRh/e;

    .line 44
    .line 45
    sget-object p1, LRh/e;->END:LRh/e;

    .line 46
    .line 47
    if-eq p0, p1, :cond_1

    .line 48
    .line 49
    iget-object p0, v0, LIh/d$a;->j:Lzk/c;

    .line 50
    .line 51
    invoke-interface {p0}, Lzk/c;->cancel()V

    .line 52
    .line 53
    .line 54
    :cond_1
    invoke-virtual {v0}, LIh/d$a;->e()V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void

    .line 58
    :cond_3
    iget-object p0, p0, LPh/c;->a:LIh/d$a;

    .line 59
    .line 60
    invoke-virtual {p0}, LIh/d$a;->e()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final cancel()V
    .locals 0

    .line 1
    invoke-static {p0}, LQh/g;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 5

    .line 1
    invoke-static {p0, p1}, LQh/g;->e(Ljava/util/concurrent/atomic/AtomicReference;Lzk/c;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    instance-of v0, p1, LTh/d;

    .line 8
    .line 9
    const-wide v1, 0x7fffffffffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    move-object v0, p1

    .line 17
    check-cast v0, LTh/d;

    .line 18
    .line 19
    const/4 v3, 0x3

    .line 20
    invoke-interface {v0, v3}, LTh/c;->g(I)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x1

    .line 25
    if-ne v3, v4, :cond_0

    .line 26
    .line 27
    iput v3, p0, LPh/c;->g:I

    .line 28
    .line 29
    iput-object v0, p0, LPh/c;->d:LTh/g;

    .line 30
    .line 31
    iput-boolean v4, p0, LPh/c;->e:Z

    .line 32
    .line 33
    iget-object p1, p0, LPh/c;->a:LIh/d$a;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    iput-boolean v4, p0, LPh/c;->e:Z

    .line 39
    .line 40
    invoke-virtual {p1}, LIh/d$a;->e()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    const/4 v4, 0x2

    .line 45
    if-ne v3, v4, :cond_2

    .line 46
    .line 47
    iput v3, p0, LPh/c;->g:I

    .line 48
    .line 49
    iput-object v0, p0, LPh/c;->d:LTh/g;

    .line 50
    .line 51
    iget p0, p0, LPh/c;->b:I

    .line 52
    .line 53
    if-gez p0, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    int-to-long v1, p0

    .line 57
    :goto_0
    invoke-interface {p1, v1, v2}, Lzk/c;->s(J)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    iget v0, p0, LPh/c;->b:I

    .line 62
    .line 63
    if-gez v0, :cond_3

    .line 64
    .line 65
    new-instance v3, LTh/i;

    .line 66
    .line 67
    neg-int v0, v0

    .line 68
    invoke-direct {v3, v0}, LTh/i;-><init>(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    new-instance v3, LTh/h;

    .line 73
    .line 74
    invoke-direct {v3, v0}, LTh/h;-><init>(I)V

    .line 75
    .line 76
    .line 77
    :goto_1
    iput-object v3, p0, LPh/c;->d:LTh/g;

    .line 78
    .line 79
    iget p0, p0, LPh/c;->b:I

    .line 80
    .line 81
    if-gez p0, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    int-to-long v1, p0

    .line 85
    :goto_2
    invoke-interface {p1, v1, v2}, Lzk/c;->s(J)V

    .line 86
    .line 87
    .line 88
    :cond_5
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, LPh/c;->a:LIh/d$a;

    .line 2
    .line 3
    iget-object v1, v0, LIh/d$a;->f:LRh/c;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LRh/c;->c(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, LPh/c;->e:Z

    .line 13
    .line 14
    iget-object p0, v0, LIh/d$a;->e:LRh/e;

    .line 15
    .line 16
    sget-object p1, LRh/e;->END:LRh/e;

    .line 17
    .line 18
    if-eq p0, p1, :cond_0

    .line 19
    .line 20
    iget-object p0, v0, LIh/d$a;->j:Lzk/c;

    .line 21
    .line 22
    invoke-interface {p0}, Lzk/c;->cancel()V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {v0}, LIh/d$a;->e()V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final s(J)V
    .locals 2

    .line 1
    iget v0, p0, LPh/c;->g:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    iget-wide v0, p0, LPh/c;->f:J

    .line 7
    .line 8
    add-long/2addr v0, p1

    .line 9
    iget p1, p0, LPh/c;->c:I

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
    iput-wide p1, p0, LPh/c;->f:J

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
    iput-wide v0, p0, LPh/c;->f:J

    .line 31
    .line 32
    :cond_1
    return-void
.end method
