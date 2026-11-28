.class public final Lׅ/uz;
.super Lׅ/l51;
.source "_"

# interfaces
.implements Lׅ/km;


# virtual methods
.method public final D(Lcom/maxmpz/widget/player/ColorCircleSelector;II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->J:Lׅ/yd;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/yd;->В:Landroid/view/ViewGroup;

    .line 6
    .line 7
    instance-of v1, v0, Lׅ/km;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lׅ/km;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2, p3}, Lׅ/km;->D(Lcom/maxmpz/widget/player/ColorCircleSelector;II)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final synthetic Z0()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final q()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->J:Lׅ/yd;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/yd;->В:Landroid/view/ViewGroup;

    .line 6
    .line 7
    instance-of v1, v0, Lׅ/km;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lׅ/km;

    .line 12
    .line 13
    invoke-interface {v0}, Lׅ/km;->q()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method
