.class public interface abstract LK1/k;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK1/k$a;
    }
.end annotation


# virtual methods
.method public abstract a()J
.end method

.method public b(Loi/a;)LK1/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+",
            "LK1/k;",
            ">;)",
            "LK1/k;"
        }
    .end annotation

    .line 1
    sget-object v0, LK1/k$a;->a:LK1/k$a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, LK1/k;

    .line 15
    .line 16
    return-object p0
.end method

.method public c(LK1/k;)LK1/k;
    .locals 3

    .line 1
    instance-of v0, p1, LK1/b;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    instance-of v1, p0, LK1/b;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    new-instance v0, LK1/b;

    .line 10
    .line 11
    check-cast p1, LK1/b;

    .line 12
    .line 13
    iget v1, p1, LK1/b;->b:F

    .line 14
    .line 15
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    check-cast p0, LK1/b;

    .line 22
    .line 23
    iget v1, p0, LK1/b;->b:F

    .line 24
    .line 25
    :cond_0
    iget-object p0, p1, LK1/b;->a:LV0/d0;

    .line 26
    .line 27
    invoke-direct {v0, p0, v1}, LK1/b;-><init>(LV0/d0;F)V

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_1
    if-eqz v0, :cond_2

    .line 32
    .line 33
    instance-of v1, p0, LK1/b;

    .line 34
    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_2
    if-nez v0, :cond_3

    .line 39
    .line 40
    instance-of v0, p0, LK1/b;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_3
    new-instance v0, LBa/N;

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-direct {v0, p0, v1}, LBa/N;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, v0}, LK1/k;->b(Loi/a;)LK1/k;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public abstract d()LV0/v;
.end method

.method public abstract getAlpha()F
.end method
