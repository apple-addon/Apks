.class public final synthetic Lu0/i;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Ljava/lang/Float;",
        "Ljava/lang/Float;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lu0/m;

    .line 10
    .line 11
    invoke-virtual {p0}, Lu0/m;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    iget-object v0, p0, Lu0/m;->f:Lz0/z0;

    .line 20
    .line 21
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    add-float/2addr v2, p1

    .line 26
    cmpg-float p1, v2, v1

    .line 27
    .line 28
    if-gez p1, :cond_1

    .line 29
    .line 30
    move v2, v1

    .line 31
    :cond_1
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    sub-float p1, v2, p1

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lz0/p1;->o(F)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lu0/m;->a()F

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-object v2, p0, Lu0/m;->g:Lz0/z0;

    .line 45
    .line 46
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    cmpg-float v0, v0, v3

    .line 51
    .line 52
    if-gtz v0, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, Lu0/m;->a()F

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    invoke-virtual {p0}, Lu0/m;->a()F

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    div-float/2addr v0, v3

    .line 68
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    const/high16 v3, 0x3f800000    # 1.0f

    .line 73
    .line 74
    sub-float/2addr v0, v3

    .line 75
    cmpg-float v3, v0, v1

    .line 76
    .line 77
    if-gez v3, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    move v1, v0

    .line 81
    :goto_0
    const/high16 v0, 0x40000000    # 2.0f

    .line 82
    .line 83
    cmpl-float v3, v1, v0

    .line 84
    .line 85
    if-lez v3, :cond_4

    .line 86
    .line 87
    move v1, v0

    .line 88
    :cond_4
    float-to-double v3, v1

    .line 89
    const/4 v0, 0x2

    .line 90
    int-to-double v5, v0

    .line 91
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->pow(DD)D

    .line 92
    .line 93
    .line 94
    move-result-wide v3

    .line 95
    double-to-float v0, v3

    .line 96
    const/4 v3, 0x4

    .line 97
    int-to-float v3, v3

    .line 98
    div-float/2addr v0, v3

    .line 99
    sub-float/2addr v1, v0

    .line 100
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    mul-float/2addr v0, v1

    .line 105
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    add-float/2addr v0, v1

    .line 110
    :goto_1
    iget-object p0, p0, Lu0/m;->e:Lz0/z0;

    .line 111
    .line 112
    invoke-virtual {p0, v0}, Lz0/p1;->o(F)V

    .line 113
    .line 114
    .line 115
    move v1, p1

    .line 116
    :goto_2
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0
.end method
