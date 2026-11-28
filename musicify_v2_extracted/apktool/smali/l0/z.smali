.class public final Ll0/z;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Lz1/Q;LU0/d;)V
    .locals 6

    .line 1
    invoke-virtual {p2}, LU0/d;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p1, Lz1/Q;->b:Lz1/s;

    .line 8
    .line 9
    iget v1, v0, Lz1/s;->f:I

    .line 10
    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-gez v1, :cond_0

    .line 15
    .line 16
    move v1, v2

    .line 17
    :cond_0
    iget v3, p2, LU0/d;->b:F

    .line 18
    .line 19
    invoke-virtual {v0, v3}, Lz1/s;->e(F)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v0, v2, v1}, Lui/j;->h(III)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v3, p1, Lz1/Q;->b:Lz1/s;

    .line 28
    .line 29
    iget p2, p2, LU0/d;->d:F

    .line 30
    .line 31
    invoke-virtual {v3, p2}, Lz1/s;->e(F)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    invoke-static {p2, v2, v1}, Lui/j;->h(III)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-gt v0, p2, :cond_1

    .line 40
    .line 41
    :goto_0
    invoke-virtual {p1, v0}, Lz1/Q;->f(I)F

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual {v3, v0}, Lz1/s;->f(I)F

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-virtual {p1, v0}, Lz1/Q;->g(I)F

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    invoke-virtual {v3, v0}, Lz1/s;->b(I)F

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-static {p0, v1, v2, v4, v5}, LA1/b;->b(Landroid/view/inputmethod/CursorAnchorInfo$Builder;FFFF)V

    .line 58
    .line 59
    .line 60
    if-eq v0, p2, :cond_1

    .line 61
    .line 62
    add-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    return-void
.end method
