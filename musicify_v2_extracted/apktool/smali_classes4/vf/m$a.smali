.class public final Lvf/m$a;
.super Landroid/util/Property;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvf/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Lvf/m;",
        "Ljava/lang/Float;",
        ">;"
    }
.end annotation


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lvf/m;

    .line 2
    .line 3
    iget p0, p1, Lvf/m;->h:F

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
    .locals 6

    .line 1
    check-cast p1, Lvf/m;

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
    iput p0, p1, Lvf/m;->h:F

    .line 10
    .line 11
    const p2, 0x43a68000    # 333.0f

    .line 12
    .line 13
    .line 14
    mul-float/2addr p0, p2

    .line 15
    float-to-int p0, p0

    .line 16
    iget-object p2, p1, Lvf/i;->b:Ljava/util/ArrayList;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lvf/h$a;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    iput v2, v1, Lvf/h$a;->a:F

    .line 27
    .line 28
    int-to-float p0, p0

    .line 29
    const/16 v1, 0x29b

    .line 30
    .line 31
    int-to-float v1, v1

    .line 32
    div-float/2addr p0, v1

    .line 33
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lvf/h$a;

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Lvf/h$a;

    .line 45
    .line 46
    iget-object v4, p1, Lvf/m;->d:Lo3/b;

    .line 47
    .line 48
    invoke-virtual {v4, p0}, Lo3/d;->getInterpolation(F)F

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    iput v5, v3, Lvf/h$a;->a:F

    .line 53
    .line 54
    iput v5, v1, Lvf/h$a;->b:F

    .line 55
    .line 56
    const v1, 0x3eff9dbf

    .line 57
    .line 58
    .line 59
    add-float/2addr p0, v1

    .line 60
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Lvf/h$a;

    .line 65
    .line 66
    const/4 v3, 0x2

    .line 67
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    check-cast v5, Lvf/h$a;

    .line 72
    .line 73
    invoke-virtual {v4, p0}, Lo3/d;->getInterpolation(F)F

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    iput p0, v5, Lvf/h$a;->a:F

    .line 78
    .line 79
    iput p0, v1, Lvf/h$a;->b:F

    .line 80
    .line 81
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Lvf/h$a;

    .line 86
    .line 87
    const/high16 v1, 0x3f800000    # 1.0f

    .line 88
    .line 89
    iput v1, p0, Lvf/h$a;->b:F

    .line 90
    .line 91
    iget-boolean p0, p1, Lvf/m;->g:Z

    .line 92
    .line 93
    if-eqz p0, :cond_0

    .line 94
    .line 95
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, Lvf/h$a;

    .line 100
    .line 101
    iget p0, p0, Lvf/h$a;->b:F

    .line 102
    .line 103
    cmpg-float p0, p0, v1

    .line 104
    .line 105
    if-gez p0, :cond_0

    .line 106
    .line 107
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    check-cast p0, Lvf/h$a;

    .line 112
    .line 113
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    check-cast v1, Lvf/h$a;

    .line 118
    .line 119
    iget v1, v1, Lvf/h$a;->c:I

    .line 120
    .line 121
    iput v1, p0, Lvf/h$a;->c:I

    .line 122
    .line 123
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    check-cast p0, Lvf/h$a;

    .line 128
    .line 129
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    check-cast v1, Lvf/h$a;

    .line 134
    .line 135
    iget v1, v1, Lvf/h$a;->c:I

    .line 136
    .line 137
    iput v1, p0, Lvf/h$a;->c:I

    .line 138
    .line 139
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    check-cast p0, Lvf/h$a;

    .line 144
    .line 145
    iget-object p2, p1, Lvf/m;->e:Lvf/q;

    .line 146
    .line 147
    iget-object p2, p2, Lvf/c;->c:[I

    .line 148
    .line 149
    iget v1, p1, Lvf/m;->f:I

    .line 150
    .line 151
    aget p2, p2, v1

    .line 152
    .line 153
    iput p2, p0, Lvf/h$a;->c:I

    .line 154
    .line 155
    iput-boolean v0, p1, Lvf/m;->g:Z

    .line 156
    .line 157
    :cond_0
    iget-object p0, p1, Lvf/i;->a:Lvf/j;

    .line 158
    .line 159
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 160
    .line 161
    .line 162
    return-void
.end method
