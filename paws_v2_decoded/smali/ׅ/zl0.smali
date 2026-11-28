.class public final Lׅ/zl0;
.super Lׅ/bx;
.source "_"


# instance fields
.field public y:Z


# virtual methods
.method public final X(Ljava/lang/Object;Z)Z
    .locals 5

    .line 1
    iget-object p2, p0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 2
    .line 3
    iget v0, p0, Lׅ/bx;->A:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    const/4 v3, -0x1

    .line 8
    if-ge v2, v0, :cond_1

    .line 9
    .line 10
    aget-object v4, p2, v2

    .line 11
    .line 12
    if-ne v4, p1, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v2, -0x1

    .line 19
    :goto_1
    if-eq v2, v3, :cond_2

    .line 20
    .line 21
    iget-object p1, p0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    aput-object p2, p1, v2

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lׅ/zl0;->y:Z

    .line 28
    .line 29
    return p1

    .line 30
    :cond_2
    return v1
.end method

.method public final clear()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/zl0;->y:Z

    .line 3
    .line 4
    invoke-super {p0}, Lׅ/bx;->clear()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/zl0;->y()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public final y()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lׅ/zl0;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, -0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    iget v4, p0, Lׅ/bx;->A:I

    .line 10
    .line 11
    if-ge v2, v4, :cond_3

    .line 12
    .line 13
    iget-object v4, p0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 14
    .line 15
    aget-object v4, v4, v2

    .line 16
    .line 17
    if-nez v4, :cond_2

    .line 18
    .line 19
    if-gt v1, v2, :cond_0

    .line 20
    .line 21
    add-int/lit8 v1, v2, 0x1

    .line 22
    .line 23
    :cond_0
    :goto_1
    iget v4, p0, Lׅ/bx;->A:I

    .line 24
    .line 25
    if-ge v1, v4, :cond_3

    .line 26
    .line 27
    iget-object v4, p0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 28
    .line 29
    aget-object v5, v4, v1

    .line 30
    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    add-int/lit8 v6, v1, 0x1

    .line 34
    .line 35
    aput-object v5, v4, v2

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    aput-object v5, v4, v1

    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    move v1, v6

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 48
    .line 49
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    iput v3, p0, Lׅ/bx;->A:I

    .line 53
    .line 54
    iput-boolean v0, p0, Lׅ/zl0;->y:Z

    .line 55
    .line 56
    :cond_4
    return-void
.end method
