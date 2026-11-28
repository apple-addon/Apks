.class public abstract Lvb/d;
.super Lvb/b;
.source "SourceFile"

# interfaces
.implements Llb/d;


# instance fields
.field public I1:Z

.field public T1:Z

.field public V1:Ljava/lang/Long;

.field public b2:Z

.field public g2:Ljava/lang/Exception;

.field public h2:Z


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lvb/b;-><init>(Ldb/i;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lvb/b;-><init>(Ldb/i;I)V

    return-void
.end method


# virtual methods
.method public final D()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lvb/d;->T1:Z

    .line 2
    .line 3
    return v0
.end method

.method public I0([BII)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lvb/b;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-array v0, p3, [B

    .line 9
    .line 10
    invoke-static {p1, p2, v0, v1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lvb/b;->I([B)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lvb/d;->y([BII)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lvb/d;->a1(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lvb/d;->w()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    new-instance p1, Llb/h;

    .line 30
    .line 31
    new-instance p2, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string p3, "Signature verification failed for "

    .line 37
    .line 38
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1
.end method

.method public O()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/b;->u0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final U()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/b;->G0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public V(Llb/c;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/d;->e()Llb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Llb/d;->V(Llb/c;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public Y0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lvb/d;->h2:Z

    .line 2
    .line 3
    return v0
.end method

.method public Z0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/b;->z0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v0, v0, 0x8

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public final a()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lvb/d;->T1:Z

    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 6
    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw v0
.end method

.method public a1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lvb/d;->h2:Z

    .line 2
    .line 3
    return-void
.end method

.method public bridge synthetic e()LOb/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/d;->e()Llb/d;

    move-result-object v0

    return-object v0
.end method

.method public e()Llb/d;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lvb/b;->C0()Lvb/b;

    move-result-object v0

    check-cast v0, Llb/d;

    return-object v0
.end method

.method public final e0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lvb/d;->I1:Z

    .line 3
    .line 4
    return-void
.end method

.method public f0(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lvb/d;->V1:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public getException()Ljava/lang/Exception;
    .locals 1

    .line 1
    iget-object v0, p0, Lvb/d;->g2:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Lvb/d;->V1:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lvb/d;->T1:Z

    .line 3
    .line 4
    iput-object p1, p0, Lvb/d;->g2:Ljava/lang/Exception;

    .line 5
    .line 6
    iput-boolean v0, p0, Lvb/d;->I1:Z

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p1
.end method

.method public final n0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lvb/d;->I1:Z

    .line 2
    .line 3
    return v0
.end method

.method public reset()V
    .locals 1

    .line 1
    invoke-super {p0}, Lvb/b;->reset()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lvb/d;->I1:Z

    .line 6
    .line 7
    return-void
.end method

.method public final w()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lvb/b;->j0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lvb/b;->G0()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/16 v1, 0x103

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    monitor-enter p0

    .line 16
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 17
    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v0

    .line 24
    :cond_0
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Lvb/d;->I1:Z

    .line 26
    .line 27
    monitor-enter p0

    .line 28
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 29
    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :catchall_1
    move-exception v0

    .line 34
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    throw v0
.end method

.method public final x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lvb/d;->b2:Z

    .line 2
    .line 3
    return v0
.end method

.method public y([BII)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Lvb/b;->w0()Lvb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v6, 0x1

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lvb/b;->j0()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Ldb/i;->M()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lvb/d;->U()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    :cond_0
    const/4 v4, 0x0

    .line 31
    move-object v1, p1

    .line 32
    move v2, p2

    .line 33
    move v3, p3

    .line 34
    move-object v5, p0

    .line 35
    invoke-virtual/range {v0 .. v5}, Lvb/i;->a([BIIILlb/b;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput-boolean p1, p0, Lvb/d;->b2:Z

    .line 40
    .line 41
    xor-int/2addr p1, v6

    .line 42
    return p1

    .line 43
    :cond_1
    return v6
.end method
