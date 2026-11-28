.class public abstract LUf/g0$c;
.super LUf/v0$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LUf/v0$c<",
        "LUf/f0$a<",
        "TE;>;>;"
    }
.end annotation


# virtual methods
.method public final clear()V
    .locals 0

    .line 1
    check-cast p0, LUf/k$b;

    .line 2
    .line 3
    iget-object p0, p0, LUf/k$b;->a:LUf/k;

    .line 4
    .line 5
    check-cast p0, LUf/h;

    .line 6
    .line 7
    invoke-virtual {p0}, LUf/h;->clear()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LUf/f0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, LUf/f0$a;

    .line 6
    .line 7
    invoke-interface {p1}, LUf/f0$a;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    check-cast p0, LUf/k$b;

    .line 15
    .line 16
    invoke-interface {p1}, LUf/f0$a;->a()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object p0, p0, LUf/k$b;->a:LUf/k;

    .line 21
    .line 22
    check-cast p0, LUf/h;

    .line 23
    .line 24
    iget-object p0, p0, LUf/h;->c:LUf/i0;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LUf/i0;->b(Ljava/lang/Object;)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    invoke-interface {p1}, LUf/f0$a;->getCount()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-ne p0, p1, :cond_1

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    instance-of v0, p1, LUf/f0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    check-cast p1, LUf/f0$a;

    .line 7
    .line 8
    invoke-interface {p1}, LUf/f0$a;->a()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1}, LUf/f0$a;->getCount()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_3

    .line 17
    .line 18
    check-cast p0, LUf/k$b;

    .line 19
    .line 20
    iget-object p0, p0, LUf/k$b;->a:LUf/k;

    .line 21
    .line 22
    check-cast p0, LUf/h;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    const-string v2, "oldCount"

    .line 28
    .line 29
    invoke-static {p1, v2}, LFi/i;->d(ILjava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v2, "newCount"

    .line 33
    .line 34
    invoke-static {v1, v2}, LFi/i;->d(ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, p0, LUf/h;->c:LUf/i0;

    .line 38
    .line 39
    invoke-virtual {v2, v0}, LUf/i0;->d(Ljava/lang/Object;)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/4 v2, -0x1

    .line 44
    const/4 v3, 0x1

    .line 45
    if-ne v0, v2, :cond_1

    .line 46
    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return v3

    .line 51
    :cond_1
    iget-object v2, p0, LUf/h;->c:LUf/i0;

    .line 52
    .line 53
    invoke-virtual {v2, v0}, LUf/i0;->c(I)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eq v2, p1, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    iget-object v1, p0, LUf/h;->c:LUf/i0;

    .line 61
    .line 62
    invoke-virtual {v1, v0}, LUf/i0;->g(I)I

    .line 63
    .line 64
    .line 65
    iget-wide v0, p0, LUf/h;->d:J

    .line 66
    .line 67
    int-to-long v4, p1

    .line 68
    sub-long/2addr v0, v4

    .line 69
    iput-wide v0, p0, LUf/h;->d:J

    .line 70
    .line 71
    return v3

    .line 72
    :cond_3
    :goto_0
    return v1
.end method
