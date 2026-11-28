.class public final synthetic LL4/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/function/Predicate;


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    check-cast p1, LB3/a;

    .line 2
    .line 3
    iget p0, p1, LB3/a;->e:F

    .line 4
    .line 5
    const v0, -0x800001

    .line 6
    .line 7
    .line 8
    cmpl-float p0, p0, v0

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget p0, p1, LB3/a;->f:I

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method
