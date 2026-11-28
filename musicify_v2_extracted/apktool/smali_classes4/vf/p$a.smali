.class public final Lvf/p$a;
.super Landroid/util/Property;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvf/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Lvf/p;",
        "Ljava/lang/Float;",
        ">;"
    }
.end annotation


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lvf/p;

    .line 2
    .line 3
    iget p0, p1, Lvf/p;->i:F

    .line 4
    .line 5
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final set(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 9

    .line 1
    check-cast p1, Lvf/p;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Float;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    iput p0, p1, Lvf/p;->i:F

    .line 10
    .line 11
    const/high16 p2, 0x44e10000    # 1800.0f

    .line 12
    .line 13
    mul-float/2addr p0, p2

    .line 14
    float-to-int p0, p0

    .line 15
    const/4 p2, 0x0

    .line 16
    move v0, p2

    .line 17
    :goto_0
    iget-object v1, p1, Lvf/i;->b:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-ge v0, v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lvf/h$a;

    .line 30
    .line 31
    sget-object v2, Lvf/p;->l:[I

    .line 32
    .line 33
    mul-int/lit8 v3, v0, 0x2

    .line 34
    .line 35
    aget v4, v2, v3

    .line 36
    .line 37
    sget-object v5, Lvf/p;->k:[I

    .line 38
    .line 39
    aget v6, v5, v3

    .line 40
    .line 41
    sub-int v4, p0, v4

    .line 42
    .line 43
    int-to-float v4, v4

    .line 44
    int-to-float v6, v6

    .line 45
    div-float/2addr v4, v6

    .line 46
    iget-object v6, p1, Lvf/p;->e:[Landroid/view/animation/Interpolator;

    .line 47
    .line 48
    aget-object v7, v6, v3

    .line 49
    .line 50
    invoke-interface {v7, v4}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    const/4 v7, 0x0

    .line 55
    const/high16 v8, 0x3f800000    # 1.0f

    .line 56
    .line 57
    invoke-static {v4, v7, v8}, LBd/c;->e(FFF)F

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    iput v4, v1, Lvf/h$a;->a:F

    .line 62
    .line 63
    add-int/lit8 v3, v3, 0x1

    .line 64
    .line 65
    aget v2, v2, v3

    .line 66
    .line 67
    aget v4, v5, v3

    .line 68
    .line 69
    sub-int v2, p0, v2

    .line 70
    .line 71
    int-to-float v2, v2

    .line 72
    int-to-float v4, v4

    .line 73
    div-float/2addr v2, v4

    .line 74
    aget-object v3, v6, v3

    .line 75
    .line 76
    invoke-interface {v3, v2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    invoke-static {v2, v7, v8}, LBd/c;->e(FFF)F

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    iput v2, v1, Lvf/h$a;->b:F

    .line 85
    .line 86
    add-int/lit8 v0, v0, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_0
    iget-boolean p0, p1, Lvf/p;->h:Z

    .line 90
    .line 91
    if-eqz p0, :cond_2

    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_1

    .line 102
    .line 103
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Lvf/h$a;

    .line 108
    .line 109
    iget-object v1, p1, Lvf/p;->f:Lvf/q;

    .line 110
    .line 111
    iget-object v1, v1, Lvf/c;->c:[I

    .line 112
    .line 113
    iget v2, p1, Lvf/p;->g:I

    .line 114
    .line 115
    aget v1, v1, v2

    .line 116
    .line 117
    iput v1, v0, Lvf/h$a;->c:I

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_1
    iput-boolean p2, p1, Lvf/p;->h:Z

    .line 121
    .line 122
    :cond_2
    iget-object p0, p1, Lvf/i;->a:Lvf/j;

    .line 123
    .line 124
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 125
    .line 126
    .line 127
    return-void
.end method
