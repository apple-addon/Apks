.class public abstract Lׅ/q00;
.super Lׅ/cp;
.source "_"


# instance fields
.field public A:J

.field public X:Z

.field public x:Lkotlin/collections/ArrayDeque;


# virtual methods
.method public final X()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lׅ/q00;->A:J

    .line 2
    .line 3
    const-wide v2, 0x100000000L

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    sub-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lׅ/q00;->A:J

    .line 10
    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-lez v4, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-boolean v0, p0, Lׅ/q00;->X:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/q00;->shutdown()V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public abstract shutdown()V
.end method

.method public abstract x()Ljava/lang/Thread;
.end method

.method public final y(Z)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lׅ/q00;->A:J

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-wide v2, 0x100000000L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-wide/16 v2, 0x1

    .line 12
    .line 13
    :goto_0
    add-long/2addr v2, v0

    .line 14
    iput-wide v2, p0, Lׅ/q00;->A:J

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, Lׅ/q00;->X:Z

    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public К(JLׅ/n00;)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/or;->Р:Lׅ/or;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lׅ/p00;->P(JLׅ/n00;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final у()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/q00;->x:Lkotlin/collections/ArrayDeque;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    check-cast v0, Lׅ/wu;

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    :goto_1
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :cond_2
    invoke-virtual {v0}, Lׅ/wu;->run()V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    return v0
.end method
