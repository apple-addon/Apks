.class public Lz0/r1;
.super LM0/x;
.source "MusicApp"

# interfaces
.implements Lz0/s0;
.implements LM0/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz0/r1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LM0/x;",
        "Lz0/s0;",
        "LM0/o<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field public b:Lz0/r1$a;


# virtual methods
.method public final L()LM0/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/r1;->b:Lz0/r1$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lz0/t1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t1<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lz0/G1;->a:Lz0/G1;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d(LM0/y;)V
    .locals 0

    .line 1
    check-cast p1, Lz0/r1$a;

    .line 2
    .line 3
    iput-object p1, p0, Lz0/r1;->b:Lz0/r1$a;

    .line 4
    .line 5
    return-void
.end method

.method public final m()J
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/r1;->b:Lz0/r1$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, LM0/n;->t(LM0/y;LM0/w;)LM0/y;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lz0/r1$a;

    .line 8
    .line 9
    iget-wide v0, p0, Lz0/r1$a;->c:J

    .line 10
    .line 11
    return-wide v0
.end method

.method public final r(J)V
    .locals 4

    .line 1
    iget-object v0, p0, Lz0/r1;->b:Lz0/r1$a;

    .line 2
    .line 3
    invoke-static {v0}, LM0/n;->h(LM0/y;)LM0/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lz0/r1$a;

    .line 8
    .line 9
    iget-wide v1, v0, Lz0/r1$a;->c:J

    .line 10
    .line 11
    cmp-long v1, v1, p1

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lz0/r1;->b:Lz0/r1$a;

    .line 16
    .line 17
    sget-object v2, LM0/n;->c:Ljava/lang/Object;

    .line 18
    .line 19
    monitor-enter v2

    .line 20
    :try_start_0
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-static {v1, p0, v3, v0}, LM0/n;->o(LM0/y;LM0/x;LM0/g;LM0/y;)LM0/y;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lz0/r1$a;

    .line 29
    .line 30
    iput-wide p1, v0, Lz0/r1$a;->c:J

    .line 31
    .line 32
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    monitor-exit v2

    .line 35
    invoke-static {v3, p0}, LM0/n;->n(LM0/g;LM0/w;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception p0

    .line 40
    monitor-exit v2

    .line 41
    throw p0

    .line 42
    :cond_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lz0/r1;->b:Lz0/r1$a;

    .line 2
    .line 3
    invoke-static {v0}, LM0/n;->h(LM0/y;)LM0/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lz0/r1$a;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "MutableLongState(value="

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-wide v2, v0, Lz0/r1$a;->c:J

    .line 17
    .line 18
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, ")@"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public final u(LM0/y;LM0/y;LM0/y;)LM0/y;
    .locals 2

    .line 1
    move-object p0, p2

    .line 2
    check-cast p0, Lz0/r1$a;

    .line 3
    .line 4
    check-cast p3, Lz0/r1$a;

    .line 5
    .line 6
    iget-wide p0, p0, Lz0/r1$a;->c:J

    .line 7
    .line 8
    iget-wide v0, p3, Lz0/r1$a;->c:J

    .line 9
    .line 10
    cmp-long p0, p0, v0

    .line 11
    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    return-object p2

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method
