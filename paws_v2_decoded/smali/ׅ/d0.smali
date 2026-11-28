.class public final Lׅ/d0;
.super Lׅ/m0;
.source "_"


# instance fields
.field public c:I


# virtual methods
.method public final К()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 2
    .line 3
    check-cast v0, Lׅ/w;

    .line 4
    .line 5
    iget v1, v0, Lׅ/w;->K:I

    .line 6
    .line 7
    const/4 v2, 0x4

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eq v1, v2, :cond_3

    .line 11
    .line 12
    if-eq v1, v4, :cond_3

    .line 13
    .line 14
    const/4 v2, 0x5

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    iput v3, v0, Lׅ/w;->K:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v2, 0x6

    .line 21
    if-eq v1, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/w;->Р()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-static {v0, v1}, Lׅ/w;->К(Lׅ/w;F)V

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    iget-object v0, v0, Lׅ/w;->Р:Lׅ/p51;

    .line 34
    .line 35
    instance-of v1, v0, Lׅ/n61;

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    check-cast v0, Lׅ/n61;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const/4 v0, 0x0

    .line 43
    :goto_1
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-interface {v0}, Lׅ/n61;->о()V

    .line 46
    .line 47
    .line 48
    :cond_3
    iget-object v0, p0, Lׅ/m0;->H:Lׅ/b22;

    .line 49
    .line 50
    check-cast v0, Lׅ/p51;

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    invoke-interface {v0}, Lׅ/p51;->X()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    iget v2, p0, Lׅ/d0;->c:I

    .line 59
    .line 60
    if-eq v1, v2, :cond_4

    .line 61
    .line 62
    invoke-interface {v0, v3, v4}, Lׅ/p51;->Y0(IZ)Z

    .line 63
    .line 64
    .line 65
    :cond_4
    return-void
.end method

.method public final у(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/m0;->H:Lׅ/b22;

    .line 2
    .line 3
    check-cast p1, Lׅ/p51;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Lׅ/p51;->X()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lׅ/d0;->c:I

    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 14
    .line 15
    check-cast p1, Lׅ/w;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/w;->A:Lׅ/v;

    .line 18
    .line 19
    instance-of v0, p1, Lׅ/P;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    check-cast p1, Lׅ/P;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    :goto_0
    if-eqz p1, :cond_2

    .line 28
    .line 29
    iget v0, p1, Lׅ/P;->E:I

    .line 30
    .line 31
    iget v1, p1, Lׅ/P;->r:I

    .line 32
    .line 33
    if-eq v0, v1, :cond_2

    .line 34
    .line 35
    iput v1, p1, Lׅ/P;->E:I

    .line 36
    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    return p1
.end method
