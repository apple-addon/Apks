.class public abstract LM0/g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM0/g$a;
    }
.end annotation


# instance fields
.field public a:LM0/l;

.field public b:J

.field public c:Z

.field public d:I


# direct methods
.method public constructor <init>(JLM0/l;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LM0/g;->a:LM0/l;

    .line 5
    .line 6
    iput-wide p1, p0, LM0/g;->b:J

    .line 7
    .line 8
    sget-object p3, LM0/n;->a:LCk/J;

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    cmp-long p3, p1, v0

    .line 13
    .line 14
    if-eqz p3, :cond_3

    .line 15
    .line 16
    invoke-virtual {p0}, LM0/g;->d()LM0/l;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    iget-object v2, p3, LM0/l;->d:[J

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    aget-wide p1, v2, p1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget-wide v2, p3, LM0/l;->b:J

    .line 29
    .line 30
    cmp-long v4, v2, v0

    .line 31
    .line 32
    iget-wide v5, p3, LM0/l;->c:J

    .line 33
    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    invoke-static {v2, v3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    :goto_0
    int-to-long p1, p1

    .line 41
    add-long/2addr p1, v5

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    iget-wide v2, p3, LM0/l;->a:J

    .line 44
    .line 45
    cmp-long p3, v2, v0

    .line 46
    .line 47
    if-eqz p3, :cond_2

    .line 48
    .line 49
    const/16 p1, 0x40

    .line 50
    .line 51
    int-to-long p1, p1

    .line 52
    add-long/2addr v5, p1

    .line 53
    invoke-static {v2, v3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    :goto_1
    sget-object p3, LM0/n;->c:Ljava/lang/Object;

    .line 59
    .line 60
    monitor-enter p3

    .line 61
    :try_start_0
    sget-object v0, LM0/n;->f:LM0/j;

    .line 62
    .line 63
    invoke-virtual {v0, p1, p2}, LM0/j;->a(J)I

    .line 64
    .line 65
    .line 66
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    monitor-exit p3

    .line 68
    goto :goto_2

    .line 69
    :catchall_0
    move-exception p0

    .line 70
    monitor-exit p3

    .line 71
    throw p0

    .line 72
    :cond_3
    const/4 p1, -0x1

    .line 73
    :goto_2
    iput p1, p0, LM0/g;->d:I

    .line 74
    .line 75
    return-void
.end method

.method public static q(LM0/g;)V
    .locals 1

    .line 1
    sget-object v0, LM0/n;->b:LH0/p;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, LH0/p;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    sget-object v0, LM0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, LM0/g;->b()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LM0/g;->p()V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0

    .line 16
    throw p0
.end method

.method public b()V
    .locals 3

    .line 1
    sget-object v0, LM0/n;->d:LM0/l;

    .line 2
    .line 3
    invoke-virtual {p0}, LM0/g;->g()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    invoke-virtual {v0, v1, v2}, LM0/l;->e(J)LM0/l;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sput-object p0, LM0/n;->d:LM0/l;

    .line 12
    .line 13
    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LM0/g;->c:Z

    .line 3
    .line 4
    sget-object v0, LM0/n;->c:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    invoke-virtual {p0}, LM0/g;->o()V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0

    .line 16
    throw p0
.end method

.method public d()LM0/l;
    .locals 0

    .line 1
    iget-object p0, p0, LM0/g;->a:LM0/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract e()Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end method

.method public abstract f()Z
.end method

.method public g()J
    .locals 2

    .line 1
    iget-wide v0, p0, LM0/g;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public h()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract i()Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end method

.method public final j()LM0/g;
    .locals 2

    .line 1
    sget-object v0, LM0/n;->b:LH0/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LH0/p;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LM0/g;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, LH0/p;->b(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object v1
.end method

.method public abstract k()V
.end method

.method public abstract l()V
.end method

.method public abstract m()V
.end method

.method public abstract n(LM0/w;)V
.end method

.method public final o()V
    .locals 1

    .line 1
    iget v0, p0, LM0/g;->d:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, LM0/n;->u(I)V

    .line 6
    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, LM0/g;->d:I

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public p()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/g;->o()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public r(LM0/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM0/g;->a:LM0/l;

    .line 2
    .line 3
    return-void
.end method

.method public s(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LM0/g;->b:J

    .line 2
    .line 3
    return-void
.end method

.method public t(I)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string p1, "Updating write count is not supported for this snapshot"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public abstract u(Loi/l;)LM0/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)",
            "LM0/g;"
        }
    .end annotation
.end method
