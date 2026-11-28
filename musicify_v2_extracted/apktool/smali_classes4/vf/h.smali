.class public abstract Lvf/h;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvf/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lvf/c;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:Lvf/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TS;"
        }
    .end annotation
.end field


# virtual methods
.method public final a(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V
    .locals 9

    .line 1
    iget-object v0, p0, Lvf/h;->a:Lvf/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lvf/c;->a()V

    .line 4
    .line 5
    .line 6
    check-cast p0, Lvf/k;

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    int-to-float v0, v0

    .line 13
    iput v0, p0, Lvf/k;->b:F

    .line 14
    .line 15
    iget-object v0, p0, Lvf/h;->a:Lvf/c;

    .line 16
    .line 17
    check-cast v0, Lvf/q;

    .line 18
    .line 19
    iget v1, v0, Lvf/c;->a:I

    .line 20
    .line 21
    int-to-float v1, v1

    .line 22
    iget v2, p2, Landroid/graphics/Rect;->left:I

    .line 23
    .line 24
    int-to-float v2, v2

    .line 25
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    int-to-float v3, v3

    .line 30
    const/high16 v4, 0x40000000    # 2.0f

    .line 31
    .line 32
    div-float/2addr v3, v4

    .line 33
    add-float/2addr v3, v2

    .line 34
    iget v2, p2, Landroid/graphics/Rect;->top:I

    .line 35
    .line 36
    int-to-float v2, v2

    .line 37
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    int-to-float v5, v5

    .line 42
    div-float/2addr v5, v4

    .line 43
    add-float/2addr v5, v2

    .line 44
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    int-to-float p2, p2

    .line 49
    sub-float/2addr p2, v1

    .line 50
    div-float/2addr p2, v4

    .line 51
    const/4 v2, 0x0

    .line 52
    invoke-static {v2, p2}, Ljava/lang/Math;->max(FF)F

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    add-float/2addr p2, v5

    .line 57
    invoke-virtual {p1, v3, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 58
    .line 59
    .line 60
    iget-boolean p2, v0, Lvf/q;->j:Z

    .line 61
    .line 62
    const/high16 v3, -0x40800000    # -1.0f

    .line 63
    .line 64
    const/high16 v5, 0x3f800000    # 1.0f

    .line 65
    .line 66
    if-eqz p2, :cond_0

    .line 67
    .line 68
    invoke-virtual {p1, v3, v5}, Landroid/graphics/Canvas;->scale(FF)V

    .line 69
    .line 70
    .line 71
    :cond_0
    iget p2, p0, Lvf/k;->b:F

    .line 72
    .line 73
    div-float/2addr p2, v4

    .line 74
    div-float/2addr v1, v4

    .line 75
    neg-float v6, p2

    .line 76
    neg-float v7, v1

    .line 77
    invoke-virtual {p1, v6, v7, p2, v1}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 78
    .line 79
    .line 80
    iget p2, v0, Lvf/c;->a:I

    .line 81
    .line 82
    div-int/lit8 v1, p2, 0x2

    .line 83
    .line 84
    iget v6, v0, Lvf/c;->b:I

    .line 85
    .line 86
    const/4 v7, 0x1

    .line 87
    if-ne v1, v6, :cond_1

    .line 88
    .line 89
    move v8, v7

    .line 90
    goto :goto_0

    .line 91
    :cond_1
    const/4 v8, 0x0

    .line 92
    :goto_0
    iput-boolean v8, p0, Lvf/k;->e:Z

    .line 93
    .line 94
    int-to-float p2, p2

    .line 95
    mul-float/2addr p2, p3

    .line 96
    iput p2, p0, Lvf/k;->c:F

    .line 97
    .line 98
    invoke-static {v1, v6}, Ljava/lang/Math;->min(II)I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    int-to-float p2, p2

    .line 103
    mul-float/2addr p2, p3

    .line 104
    iput p2, p0, Lvf/k;->d:F

    .line 105
    .line 106
    const/4 p2, 0x3

    .line 107
    if-nez p4, :cond_2

    .line 108
    .line 109
    if-eqz p5, :cond_7

    .line 110
    .line 111
    :cond_2
    if-eqz p4, :cond_3

    .line 112
    .line 113
    iget v1, v0, Lvf/c;->e:I

    .line 114
    .line 115
    const/4 v6, 0x2

    .line 116
    if-eq v1, v6, :cond_4

    .line 117
    .line 118
    :cond_3
    if-eqz p5, :cond_5

    .line 119
    .line 120
    iget v1, v0, Lvf/c;->f:I

    .line 121
    .line 122
    if-ne v1, v7, :cond_5

    .line 123
    .line 124
    :cond_4
    invoke-virtual {p1, v5, v3}, Landroid/graphics/Canvas;->scale(FF)V

    .line 125
    .line 126
    .line 127
    :cond_5
    if-nez p4, :cond_6

    .line 128
    .line 129
    if-eqz p5, :cond_7

    .line 130
    .line 131
    iget p4, v0, Lvf/c;->f:I

    .line 132
    .line 133
    if-eq p4, p2, :cond_7

    .line 134
    .line 135
    :cond_6
    iget p4, v0, Lvf/c;->a:I

    .line 136
    .line 137
    int-to-float p4, p4

    .line 138
    sub-float v1, v5, p3

    .line 139
    .line 140
    mul-float/2addr v1, p4

    .line 141
    div-float/2addr v1, v4

    .line 142
    invoke-virtual {p1, v2, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 143
    .line 144
    .line 145
    :cond_7
    if-eqz p5, :cond_8

    .line 146
    .line 147
    iget p1, v0, Lvf/c;->f:I

    .line 148
    .line 149
    if-ne p1, p2, :cond_8

    .line 150
    .line 151
    iput p3, p0, Lvf/k;->f:F

    .line 152
    .line 153
    return-void

    .line 154
    :cond_8
    iput v5, p0, Lvf/k;->f:F

    .line 155
    .line 156
    return-void
.end method
