.class public abstract Lׅ/j01;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public A:Lׅ/j01;

.field public B:Lׅ/j01;

.field public X:Lׅ/l20;

.field public x:I

.field public volatile y:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, Lׅ/k20;->B:Lׅ/k20;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/high16 v1, -0x80000000

    .line 7
    .line 8
    iput v1, p0, Lׅ/j01;->y:I

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/j01;->X:Lׅ/l20;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lׅ/j01;->B:Lׅ/j01;

    .line 14
    .line 15
    iput-object p0, p0, Lׅ/j01;->A:Lׅ/j01;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public abstract A(Ljava/lang/Object;)Z
.end method

.method public final B(I)V
    .locals 1

    .line 1
    iput p1, p0, Lׅ/j01;->y:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/j01;->B:Lׅ/j01;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lׅ/j01;->B(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final X(ILjava/lang/Object;)V
    .locals 4

    .line 1
    const-string v0, "no executor for op="

    .line 2
    .line 3
    iget v1, p0, Lׅ/j01;->y:I

    .line 4
    .line 5
    if-gt p1, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    invoke-virtual {p0, p2}, Lׅ/j01;->A(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget-object v1, p0, Lׅ/j01;->B:Lׅ/j01;

    .line 16
    .line 17
    if-eqz v1, :cond_4

    .line 18
    .line 19
    iget-object v2, v1, Lׅ/j01;->X:Lׅ/l20;

    .line 20
    .line 21
    iget-object v3, p0, Lׅ/j01;->X:Lׅ/l20;

    .line 22
    .line 23
    if-eq v2, v3, :cond_3

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v2, v1, p1, p2}, Lׅ/l20;->A(Lׅ/j01;ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    new-instance v3, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, " me="

    .line 44
    .line 45
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v1

    .line 59
    :cond_3
    invoke-virtual {v1, p1, p2}, Lׅ/j01;->X(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    :cond_4
    :goto_0
    return-void

    .line 63
    :goto_1
    const-string v1, "OperationChain"

    .line 64
    .line 65
    const-string v2, ""

    .line 66
    .line 67
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 68
    .line 69
    .line 70
    instance-of v1, p2, Lׅ/em0;

    .line 71
    .line 72
    if-eqz v1, :cond_5

    .line 73
    .line 74
    move-object v1, p2

    .line 75
    check-cast v1, Lׅ/em0;

    .line 76
    .line 77
    iput-object v0, v1, Lׅ/em0;->В:Ljava/lang/Throwable;

    .line 78
    .line 79
    :cond_5
    invoke-virtual {p0, p1, p2}, Lׅ/j01;->Х(ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final run()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public x(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final y(Lׅ/l20;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lׅ/k20;->B:Lׅ/k20;

    .line 4
    .line 5
    iput-object p1, p0, Lׅ/j01;->X:Lׅ/l20;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-object p1, p0, Lׅ/j01;->X:Lׅ/l20;

    .line 9
    .line 10
    return-void
.end method

.method public final А(Lׅ/j01;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lׅ/j01;->A:Lׅ/j01;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p1, Lׅ/j01;->B:Lׅ/j01;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/j01;->B:Lׅ/j01;

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/j01;->A:Lׅ/j01;

    .line 12
    .line 13
    iput-object v0, p1, Lׅ/j01;->A:Lׅ/j01;

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v2, "next="

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p1, " already chained"

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public final В()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/j01;->A:Lׅ/j01;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/j01;->A:Lׅ/j01;

    .line 5
    .line 6
    iget v2, v1, Lׅ/j01;->x:I

    .line 7
    .line 8
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    const/4 v0, 0x1

    .line 10
    if-ge v2, v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sub-int/2addr v2, v0

    .line 14
    invoke-virtual {v1, v2}, Lׅ/j01;->B(I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    throw v1
.end method

.method public final Х(ILjava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/j01;->y:I

    .line 2
    .line 3
    if-gt p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, p2}, Lׅ/j01;->x(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/j01;->B:Lׅ/j01;

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    iget-object v1, v0, Lׅ/j01;->X:Lׅ/l20;

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/j01;->X:Lׅ/l20;

    .line 19
    .line 20
    if-eq v1, v2, :cond_2

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v1, v0, p1, p2}, Lׅ/l20;->А(Lׅ/j01;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    new-instance p2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v0, "no executor for op="

    .line 33
    .line 34
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v0, " me="

    .line 41
    .line 42
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_2
    invoke-virtual {v0, p1, p2}, Lׅ/j01;->Х(ILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
.end method

.method public final х(Ljava/lang/Object;)Lׅ/j01;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/j01;->A:Lׅ/j01;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, v0, Lׅ/j01;->x:I

    .line 5
    .line 6
    add-int/lit8 v2, v1, 0x1

    .line 7
    .line 8
    iput v2, v0, Lׅ/j01;->x:I

    .line 9
    .line 10
    if-gez v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v2, v0, Lׅ/j01;->A:Lׅ/j01;

    .line 15
    .line 16
    iget-object v3, v2, Lׅ/j01;->X:Lׅ/l20;

    .line 17
    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v3, v2, v1, p1}, Lׅ/l20;->A(Lׅ/j01;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v2, "no executor me="

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw p1
.end method
