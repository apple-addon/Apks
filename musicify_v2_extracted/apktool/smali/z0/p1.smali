.class public Lz0/p1;
.super LM0/x;
.source "MusicApp"

# interfaces
.implements Lz0/q0;
.implements LM0/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz0/p1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LM0/x;",
        "Lz0/q0;",
        "LM0/o<",
        "Ljava/lang/Float;",
        ">;"
    }
.end annotation


# instance fields
.field public b:Lz0/p1$a;


# virtual methods
.method public final L()LM0/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/p1;->b:Lz0/p1$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final a()F
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/p1;->b:Lz0/p1$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, LM0/n;->t(LM0/y;LM0/w;)LM0/y;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lz0/p1$a;

    .line 8
    .line 9
    iget p0, p0, Lz0/p1$a;->c:F

    .line 10
    .line 11
    return p0
.end method

.method public final b()Lz0/t1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t1<",
            "Ljava/lang/Float;",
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
    check-cast p1, Lz0/p1$a;

    .line 2
    .line 3
    iput-object p1, p0, Lz0/p1;->b:Lz0/p1$a;

    .line 4
    .line 5
    return-void
.end method

.method public final o(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lz0/p1;->b:Lz0/p1$a;

    .line 2
    .line 3
    invoke-static {v0}, LM0/n;->h(LM0/y;)LM0/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lz0/p1$a;

    .line 8
    .line 9
    iget v1, v0, Lz0/p1$a;->c:F

    .line 10
    .line 11
    cmpg-float v1, v1, p1

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v1, p0, Lz0/p1;->b:Lz0/p1$a;

    .line 17
    .line 18
    sget-object v2, LM0/n;->c:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter v2

    .line 21
    :try_start_0
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v1, p0, v3, v0}, LM0/n;->o(LM0/y;LM0/x;LM0/g;LM0/y;)LM0/y;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lz0/p1$a;

    .line 30
    .line 31
    iput p1, v0, Lz0/p1$a;->c:F

    .line 32
    .line 33
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    monitor-exit v2

    .line 36
    invoke-static {v3, p0}, LM0/n;->n(LM0/g;LM0/w;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    monitor-exit v2

    .line 42
    throw p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/p1;->b:Lz0/p1$a;

    .line 2
    .line 3
    invoke-static {v0}, LM0/n;->h(LM0/y;)LM0/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lz0/p1$a;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "MutableFloatState(value="

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget v0, v0, Lz0/p1$a;->c:F

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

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
    .locals 0

    .line 1
    move-object p0, p2

    .line 2
    check-cast p0, Lz0/p1$a;

    .line 3
    .line 4
    check-cast p3, Lz0/p1$a;

    .line 5
    .line 6
    iget p0, p0, Lz0/p1$a;->c:F

    .line 7
    .line 8
    iget p1, p3, Lz0/p1$a;->c:F

    .line 9
    .line 10
    cmpg-float p0, p0, p1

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
