.class public Ls9/i;
.super Lr9/b;
.source "SourceFile"


# instance fields
.field public h:[F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lr9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    new-array v0, v0, [F

    .line 6
    .line 7
    iput-object v0, p0, Ls9/i;->h:[F

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public d(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    const/high16 v1, 0x41000000    # 8.0f

    .line 7
    .line 8
    sub-float/2addr v0, v1

    .line 9
    const/high16 v1, 0x40c00000    # 6.0f

    .line 10
    .line 11
    div-float/2addr v0, v1

    .line 12
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    div-int/lit8 v1, v1, 0x2

    .line 17
    .line 18
    int-to-float v1, v1

    .line 19
    const/high16 v2, 0x40000000    # 2.0f

    .line 20
    .line 21
    mul-float v2, v2, v0

    .line 22
    .line 23
    const/high16 v3, 0x40800000    # 4.0f

    .line 24
    .line 25
    add-float v4, v2, v3

    .line 26
    .line 27
    sub-float/2addr v1, v4

    .line 28
    const/4 v4, 0x0

    .line 29
    :goto_0
    const/4 v5, 0x3

    .line 30
    if-ge v4, v5, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 33
    .line 34
    .line 35
    int-to-float v5, v4

    .line 36
    mul-float v6, v2, v5

    .line 37
    .line 38
    add-float/2addr v6, v1

    .line 39
    mul-float v5, v5, v3

    .line 40
    .line 41
    add-float/2addr v6, v5

    .line 42
    iget-object v5, p0, Ls9/i;->h:[F

    .line 43
    .line 44
    aget v5, v5, v4

    .line 45
    .line 46
    invoke-virtual {p1, v6, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 47
    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    invoke-virtual {p1, v5, v5, v0, p2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v4, v4, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-void
.end method

.method public m()Ljava/util/ArrayList;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroid/animation/ValueAnimator;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x3

    .line 4
    new-instance v3, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    int-to-float v4, v4

    .line 14
    const/high16 v5, 0x41000000    # 8.0f

    .line 15
    .line 16
    sub-float/2addr v4, v5

    .line 17
    const/high16 v5, 0x40c00000    # 6.0f

    .line 18
    .line 19
    div-float/2addr v4, v5

    .line 20
    const/16 v5, 0x8c

    .line 21
    .line 22
    const/16 v6, 0xd2

    .line 23
    .line 24
    const/16 v7, 0x46

    .line 25
    .line 26
    filled-new-array {v7, v5, v6}, [I

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    :goto_0
    if-ge v7, v2, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    div-int/2addr v8, v1

    .line 39
    int-to-float v8, v8

    .line 40
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 41
    .line 42
    .line 43
    move-result v9

    .line 44
    div-int/2addr v9, v1

    .line 45
    int-to-float v9, v9

    .line 46
    const/high16 v10, 0x40000000    # 2.0f

    .line 47
    .line 48
    mul-float v10, v10, v4

    .line 49
    .line 50
    sub-float/2addr v9, v10

    .line 51
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 52
    .line 53
    .line 54
    move-result v10

    .line 55
    div-int/2addr v10, v1

    .line 56
    int-to-float v10, v10

    .line 57
    new-array v11, v2, [F

    .line 58
    .line 59
    aput v8, v11, v6

    .line 60
    .line 61
    aput v9, v11, v0

    .line 62
    .line 63
    aput v10, v11, v1

    .line 64
    .line 65
    invoke-static {v11}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    const-wide/16 v9, 0x258

    .line 70
    .line 71
    invoke-virtual {v8, v9, v10}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 72
    .line 73
    .line 74
    const/4 v9, -0x1

    .line 75
    invoke-virtual {v8, v9}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 76
    .line 77
    .line 78
    aget v9, v5, v7

    .line 79
    .line 80
    int-to-long v9, v9

    .line 81
    invoke-virtual {v8, v9, v10}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 82
    .line 83
    .line 84
    new-instance v9, Ls9/i$a;

    .line 85
    .line 86
    invoke-direct {v9, p0, v7}, Ls9/i$a;-><init>(Ls9/i;I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v8, v9}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    add-int/2addr v7, v0

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    return-object v3
.end method
