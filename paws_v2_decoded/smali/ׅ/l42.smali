.class public final Lׅ/l42;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public X:I

.field public x:I

.field public y:I

.field public А:I

.field public В:I

.field public К:I

.field public Х:I

.field public у:I

.field public х:I


# virtual methods
.method public final A(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    iget v0, p1, Landroid/content/res/Configuration;->densityDpi:I

    .line 2
    .line 3
    iput v0, p0, Lׅ/l42;->X:I

    .line 4
    .line 5
    iget v0, p1, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 6
    .line 7
    iput v0, p0, Lׅ/l42;->x:I

    .line 8
    .line 9
    iget v0, p1, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 10
    .line 11
    iput v0, p0, Lׅ/l42;->y:I

    .line 12
    .line 13
    iget v0, p1, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 14
    .line 15
    iput v0, p0, Lׅ/l42;->у:I

    .line 16
    .line 17
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 18
    .line 19
    iput p1, p0, Lׅ/l42;->К:I

    .line 20
    .line 21
    return-void
.end method

.method public final B()Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/l42;->В:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 14

    .line 1
    iget v0, p0, Lׅ/l42;->В:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/l42;->B:I

    .line 4
    .line 5
    iget v2, p0, Lׅ/l42;->А:I

    .line 6
    .line 7
    iget v3, p0, Lׅ/l42;->A:I

    .line 8
    .line 9
    iget v4, p0, Lׅ/l42;->х:I

    .line 10
    .line 11
    iget v5, p0, Lׅ/l42;->Х:I

    .line 12
    .line 13
    iget v6, p0, Lׅ/l42;->X:I

    .line 14
    .line 15
    iget v7, p0, Lׅ/l42;->x:I

    .line 16
    .line 17
    iget v8, p0, Lׅ/l42;->y:I

    .line 18
    .line 19
    iget v9, p0, Lׅ/l42;->у:I

    .line 20
    .line 21
    iget v10, p0, Lׅ/l42;->К:I

    .line 22
    .line 23
    const-string v11, "UiScaleKey dpi="

    .line 24
    .line 25
    const-string v12, " w="

    .line 26
    .line 27
    const-string v13, " h="

    .line 28
    .line 29
    invoke-static {v0, v1, v11, v12, v13}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, " sw="

    .line 34
    .line 35
    const-string v11, " orie="

    .line 36
    .line 37
    invoke-static {v0, v2, v1, v3, v11}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v2, " eff="

    .line 41
    .line 42
    const-string v3, " src dpi="

    .line 43
    .line 44
    invoke-static {v0, v4, v2, v5, v3}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0, v6, v12, v7, v13}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v0, v8, v1, v9, v11}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    return-object v0
.end method

.method public final А(Lׅ/l42;Z)Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/l42;->В:I

    .line 2
    .line 3
    iget v1, p1, Lׅ/l42;->В:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lׅ/l42;->B:I

    .line 10
    .line 11
    iget v1, p1, Lׅ/l42;->B:I

    .line 12
    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    iget v0, p0, Lׅ/l42;->А:I

    .line 16
    .line 17
    iget v1, p1, Lׅ/l42;->А:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, Lׅ/l42;->A:I

    .line 22
    .line 23
    iget v1, p1, Lׅ/l42;->A:I

    .line 24
    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    iget p2, p0, Lׅ/l42;->х:I

    .line 30
    .line 31
    iget p1, p1, Lׅ/l42;->х:I

    .line 32
    .line 33
    if-ne p2, p1, :cond_1

    .line 34
    .line 35
    :cond_0
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    return p1
.end method

.method public final В(Landroid/content/res/Configuration;)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/l42;->В:I

    .line 2
    .line 3
    iput v0, p1, Landroid/content/res/Configuration;->densityDpi:I

    .line 4
    .line 5
    iget v0, p0, Lׅ/l42;->B:I

    .line 6
    .line 7
    iput v0, p1, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 8
    .line 9
    iget v1, p0, Lׅ/l42;->А:I

    .line 10
    .line 11
    iput v1, p1, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 12
    .line 13
    iget v2, p0, Lׅ/l42;->A:I

    .line 14
    .line 15
    iput v2, p1, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 16
    .line 17
    iget v2, p1, Landroid/content/res/Configuration;->screenLayout:I

    .line 18
    .line 19
    and-int/lit8 v2, v2, -0x40

    .line 20
    .line 21
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget v1, p0, Lׅ/l42;->B:I

    .line 26
    .line 27
    iget v3, p0, Lׅ/l42;->А:I

    .line 28
    .line 29
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/16 v3, 0x1d6

    .line 34
    .line 35
    if-ge v0, v3, :cond_0

    .line 36
    .line 37
    const/16 v0, 0x11

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_0
    const/16 v3, 0x3c0

    .line 41
    .line 42
    const/4 v4, 0x3

    .line 43
    if-lt v0, v3, :cond_1

    .line 44
    .line 45
    const/16 v3, 0x2d0

    .line 46
    .line 47
    if-lt v1, v3, :cond_1

    .line 48
    .line 49
    const/4 v3, 0x4

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/16 v3, 0x280

    .line 52
    .line 53
    if-lt v0, v3, :cond_2

    .line 54
    .line 55
    const/16 v3, 0x1e0

    .line 56
    .line 57
    if-lt v1, v3, :cond_2

    .line 58
    .line 59
    const/4 v3, 0x3

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const/4 v3, 0x2

    .line 62
    :goto_0
    mul-int/lit8 v0, v0, 0x3

    .line 63
    .line 64
    div-int/lit8 v0, v0, 0x5

    .line 65
    .line 66
    add-int/lit8 v1, v1, -0x1

    .line 67
    .line 68
    if-lt v0, v1, :cond_3

    .line 69
    .line 70
    const/16 v0, 0x20

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    const/16 v0, 0x10

    .line 74
    .line 75
    :goto_1
    or-int/2addr v0, v3

    .line 76
    :goto_2
    or-int/2addr v0, v2

    .line 77
    iput v0, p1, Landroid/content/res/Configuration;->screenLayout:I

    .line 78
    .line 79
    iget v0, p0, Lׅ/l42;->х:I

    .line 80
    .line 81
    iput v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 82
    .line 83
    return-void
.end method
