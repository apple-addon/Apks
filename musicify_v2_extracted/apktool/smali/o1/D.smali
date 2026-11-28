.class public final synthetic Lo1/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 2

    .line 1
    check-cast p1, Lo1/E;

    .line 2
    .line 3
    check-cast p2, Lo1/E;

    .line 4
    .line 5
    iget-object p0, p1, Lo1/E;->j0:Lo1/J;

    .line 6
    .line 7
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 8
    .line 9
    iget p0, p0, Lo1/T;->h0:F

    .line 10
    .line 11
    iget-object v0, p2, Lo1/E;->j0:Lo1/J;

    .line 12
    .line 13
    iget-object v0, v0, Lo1/J;->p:Lo1/T;

    .line 14
    .line 15
    iget v0, v0, Lo1/T;->h0:F

    .line 16
    .line 17
    cmpg-float v1, p0, v0

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Lo1/E;->I()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-virtual {p2}, Lo1/E;->I()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->h(II)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0

    .line 34
    :cond_0
    invoke-static {p0, v0}, Ljava/lang/Float;->compare(FF)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
.end method
