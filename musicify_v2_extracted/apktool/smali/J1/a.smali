.class public final synthetic LJ1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LJ1/b;

.field public final synthetic b:J

.field public final synthetic c:I

.field public final synthetic d:Landroid/graphics/Canvas;

.field public final synthetic e:Landroid/graphics/Paint;

.field public final synthetic f:I

.field public final synthetic g:F


# direct methods
.method public synthetic constructor <init>(LJ1/b;JILandroid/graphics/Canvas;Landroid/graphics/Paint;IF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ1/a;->a:LJ1/b;

    .line 5
    .line 6
    iput-wide p2, p0, LJ1/a;->b:J

    .line 7
    .line 8
    iput p4, p0, LJ1/a;->c:I

    .line 9
    .line 10
    iput-object p5, p0, LJ1/a;->d:Landroid/graphics/Canvas;

    .line 11
    .line 12
    iput-object p6, p0, LJ1/a;->e:Landroid/graphics/Paint;

    .line 13
    .line 14
    iput p7, p0, LJ1/a;->f:I

    .line 15
    .line 16
    iput p8, p0, LJ1/a;->g:F

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, LJ1/a;->a:LJ1/b;

    .line 2
    .line 3
    iget v1, p0, LJ1/a;->c:I

    .line 4
    .line 5
    if-lez v1, :cond_0

    .line 6
    .line 7
    sget-object v2, LO1/n;->Ltr:LO1/n;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v2, LO1/n;->Rtl:LO1/n;

    .line 11
    .line 12
    :goto_0
    iget-object v3, v0, LJ1/b;->f:LO1/c;

    .line 13
    .line 14
    iget-wide v4, p0, LJ1/a;->b:J

    .line 15
    .line 16
    iget-object v0, v0, LJ1/b;->a:Lz1/l;

    .line 17
    .line 18
    invoke-virtual {v0, v4, v5, v2, v3}, Lz1/l;->a(JLO1/n;LO1/c;)LV0/U;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget v2, p0, LJ1/a;->f:I

    .line 23
    .line 24
    int-to-float v4, v2

    .line 25
    instance-of v2, v0, LV0/U$a;

    .line 26
    .line 27
    iget-object v3, p0, LJ1/a;->d:Landroid/graphics/Canvas;

    .line 28
    .line 29
    iget-object v10, p0, LJ1/a;->e:Landroid/graphics/Paint;

    .line 30
    .line 31
    iget p0, p0, LJ1/a;->g:F

    .line 32
    .line 33
    const/high16 v5, 0x40000000    # 2.0f

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 38
    .line 39
    .line 40
    check-cast v0, LV0/U$a;

    .line 41
    .line 42
    iget-object v0, v0, LV0/U$a;->a:LV0/k;

    .line 43
    .line 44
    invoke-virtual {v0}, LV0/k;->a()LU0/d;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget v2, v1, LU0/d;->b:F

    .line 49
    .line 50
    iget v1, v1, LU0/d;->d:F

    .line 51
    .line 52
    sub-float/2addr v1, v2

    .line 53
    div-float/2addr v1, v5

    .line 54
    sub-float/2addr p0, v1

    .line 55
    invoke-virtual {v3, v4, p0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 56
    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    iget-object p0, v0, LV0/k;->a:Landroid/graphics/Path;

    .line 61
    .line 62
    invoke-virtual {v3, p0, v10}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 70
    .line 71
    const-string v0, "Unable to obtain android.graphics.Path"

    .line 72
    .line 73
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p0

    .line 77
    :cond_2
    check-cast v0, LV0/U$c;

    .line 78
    .line 79
    iget-object v0, v0, LV0/U$c;->a:LU0/e;

    .line 80
    .line 81
    invoke-static {v0}, LEi/N;->f(LU0/e;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_3

    .line 86
    .line 87
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v1, v0}, LV0/X;->F(LV0/X;LU0/e;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, LU0/e;->a()F

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    div-float/2addr v0, v5

    .line 102
    sub-float/2addr p0, v0

    .line 103
    invoke-virtual {v3, v4, p0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 104
    .line 105
    .line 106
    iget-object p0, v1, LV0/k;->a:Landroid/graphics/Path;

    .line 107
    .line 108
    invoke-virtual {v3, p0, v10}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_3
    iget-wide v6, v0, LU0/e;->e:J

    .line 116
    .line 117
    const/16 v2, 0x20

    .line 118
    .line 119
    shr-long/2addr v6, v2

    .line 120
    long-to-int v2, v6

    .line 121
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    invoke-virtual {v0}, LU0/e;->a()F

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    div-float/2addr v2, v5

    .line 130
    sub-float v2, p0, v2

    .line 131
    .line 132
    int-to-float v1, v1

    .line 133
    invoke-virtual {v0}, LU0/e;->b()F

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    mul-float/2addr v6, v1

    .line 138
    add-float/2addr v6, v4

    .line 139
    invoke-virtual {v0}, LU0/e;->a()F

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    div-float/2addr v0, v5

    .line 144
    add-float v7, v0, p0

    .line 145
    .line 146
    move v9, v8

    .line 147
    move v5, v2

    .line 148
    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 149
    .line 150
    .line 151
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0
.end method
