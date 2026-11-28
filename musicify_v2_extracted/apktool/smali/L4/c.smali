.class public final synthetic LL4/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/function/Function;


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LB3/a;

    .line 2
    .line 3
    iget p0, p1, LB3/a;->f:I

    .line 4
    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    iget v1, p1, LB3/a;->e:F

    .line 10
    .line 11
    const v2, 0x3f4ccccd    # 0.8f

    .line 12
    .line 13
    .line 14
    cmpl-float v1, v1, v2

    .line 15
    .line 16
    if-ltz v1, :cond_0

    .line 17
    .line 18
    iget v1, p1, LB3/a;->g:I

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, LB3/a;->a()LB3/a$a;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iput v0, p0, LB3/a$a;->e:F

    .line 27
    .line 28
    iget p1, p1, LB3/a;->f:I

    .line 29
    .line 30
    iput p1, p0, LB3/a$a;->f:I

    .line 31
    .line 32
    const/4 p1, 0x2

    .line 33
    iput p1, p0, LB3/a$a;->g:I

    .line 34
    .line 35
    invoke-virtual {p0}, LB3/a$a;->a()LB3/a;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_0
    const/4 v1, 0x1

    .line 41
    if-ne p0, v1, :cond_1

    .line 42
    .line 43
    const p0, 0x3e4ccccd    # 0.2f

    .line 44
    .line 45
    .line 46
    iget v1, p1, LB3/a;->h:F

    .line 47
    .line 48
    cmpg-float p0, v1, p0

    .line 49
    .line 50
    if-gtz p0, :cond_1

    .line 51
    .line 52
    iget p0, p1, LB3/a;->j:F

    .line 53
    .line 54
    const v2, -0x800001

    .line 55
    .line 56
    .line 57
    cmpl-float p0, p0, v2

    .line 58
    .line 59
    if-nez p0, :cond_1

    .line 60
    .line 61
    invoke-virtual {p1}, LB3/a;->a()LB3/a$a;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    sub-float/2addr v0, v1

    .line 66
    const p1, 0x3dcccccd    # 0.1f

    .line 67
    .line 68
    .line 69
    sub-float/2addr v0, p1

    .line 70
    iput v0, p0, LB3/a$a;->l:F

    .line 71
    .line 72
    invoke-virtual {p0}, LB3/a$a;->a()LB3/a;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :cond_1
    return-object p1
.end method
