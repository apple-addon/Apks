.class public final LJ1/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/text/style/LeadingMarginSpan;


# instance fields
.field public final a:Lz1/l;

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:LX0/f;

.field public final f:LO1/c;

.field public final g:I

.field public final h:I


# direct methods
.method public constructor <init>(Lz1/l;FFFFLX0/f;LO1/c;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ1/b;->a:Lz1/l;

    .line 5
    .line 6
    iput p2, p0, LJ1/b;->b:F

    .line 7
    .line 8
    iput p3, p0, LJ1/b;->c:F

    .line 9
    .line 10
    iput p5, p0, LJ1/b;->d:F

    .line 11
    .line 12
    iput-object p6, p0, LJ1/b;->e:LX0/f;

    .line 13
    .line 14
    iput-object p7, p0, LJ1/b;->f:LO1/c;

    .line 15
    .line 16
    add-float/2addr p2, p4

    .line 17
    invoke-static {p2}, Lqi/a;->b(F)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, LJ1/b;->g:I

    .line 22
    .line 23
    invoke-static {p8}, Lqi/a;->b(F)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    sub-int/2addr p2, p1

    .line 28
    iput p2, p0, LJ1/b;->h:I

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final drawLeadingMargin(Landroid/graphics/Canvas;Landroid/graphics/Paint;IIIIILjava/lang/CharSequence;IIZLandroid/text/Layout;)V
    .locals 13

    .line 1
    move-object/from16 v0, p8

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_3

    .line 6
    .line 7
    :cond_0
    add-int v1, p5, p7

    .line 8
    .line 9
    int-to-float v1, v1

    .line 10
    const/high16 v2, 0x40000000    # 2.0f

    .line 11
    .line 12
    div-float v11, v1, v2

    .line 13
    .line 14
    iget v1, p0, LJ1/b;->g:I

    .line 15
    .line 16
    sub-int v1, p3, v1

    .line 17
    .line 18
    if-gez v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    :cond_1
    move v10, v1

    .line 22
    const-string v1, "null cannot be cast to non-null type android.text.Spanned"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast v0, Landroid/text/Spanned;

    .line 28
    .line 29
    invoke-interface {v0, p0}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    move/from16 v1, p9

    .line 34
    .line 35
    if-ne v0, v1, :cond_c

    .line 36
    .line 37
    if-eqz p2, :cond_c

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/graphics/Paint;->getStyle()Landroid/graphics/Paint$Style;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, LX0/i;->a:LX0/i;

    .line 44
    .line 45
    iget-object v2, p0, LJ1/b;->e:LX0/f;

    .line 46
    .line 47
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    const/4 v12, 0x0

    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 55
    .line 56
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    instance-of v1, v2, LX0/j;

    .line 61
    .line 62
    if-eqz v1, :cond_b

    .line 63
    .line 64
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 65
    .line 66
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 67
    .line 68
    .line 69
    check-cast v2, LX0/j;

    .line 70
    .line 71
    iget v1, v2, LX0/j;->a:F

    .line 72
    .line 73
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 74
    .line 75
    .line 76
    iget v1, v2, LX0/j;->b:F

    .line 77
    .line 78
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    .line 79
    .line 80
    .line 81
    const/4 v1, 0x2

    .line 82
    const/4 v3, 0x1

    .line 83
    iget v4, v2, LX0/j;->c:I

    .line 84
    .line 85
    if-nez v4, :cond_3

    .line 86
    .line 87
    sget-object v4, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    if-ne v4, v3, :cond_4

    .line 91
    .line 92
    sget-object v4, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    if-ne v4, v1, :cond_5

    .line 96
    .line 97
    sget-object v4, Landroid/graphics/Paint$Cap;->SQUARE:Landroid/graphics/Paint$Cap;

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    sget-object v4, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    .line 101
    .line 102
    :goto_0
    invoke-virtual {p2, v4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 103
    .line 104
    .line 105
    iget v2, v2, LX0/j;->d:I

    .line 106
    .line 107
    if-nez v2, :cond_6

    .line 108
    .line 109
    sget-object v1, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_6
    if-ne v2, v3, :cond_7

    .line 113
    .line 114
    sget-object v1, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_7
    if-ne v2, v1, :cond_8

    .line 118
    .line 119
    sget-object v1, Landroid/graphics/Paint$Join;->BEVEL:Landroid/graphics/Paint$Join;

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_8
    sget-object v1, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    .line 123
    .line 124
    :goto_1
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2, v12}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 128
    .line 129
    .line 130
    :goto_2
    iget v1, p0, LJ1/b;->b:F

    .line 131
    .line 132
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    int-to-long v1, v1

    .line 137
    iget v3, p0, LJ1/b;->c:F

    .line 138
    .line 139
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    int-to-long v3, v3

    .line 144
    const/16 v5, 0x20

    .line 145
    .line 146
    shl-long/2addr v1, v5

    .line 147
    const-wide v5, 0xffffffffL

    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    and-long/2addr v3, v5

    .line 153
    or-long v5, v1, v3

    .line 154
    .line 155
    new-instance v3, LJ1/a;

    .line 156
    .line 157
    move-object v4, p0

    .line 158
    move-object v8, p1

    .line 159
    move-object v9, p2

    .line 160
    move/from16 v7, p4

    .line 161
    .line 162
    invoke-direct/range {v3 .. v11}, LJ1/a;-><init>(LJ1/b;JILandroid/graphics/Canvas;Landroid/graphics/Paint;IF)V

    .line 163
    .line 164
    .line 165
    iget p0, p0, LJ1/b;->d:F

    .line 166
    .line 167
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-nez p1, :cond_9

    .line 172
    .line 173
    invoke-virtual {p2}, Landroid/graphics/Paint;->getAlpha()I

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v12

    .line 181
    const/high16 p1, 0x437f0000    # 255.0f

    .line 182
    .line 183
    mul-float/2addr p0, p1

    .line 184
    float-to-double p0, p0

    .line 185
    invoke-static {p0, p1}, Ljava/lang/Math;->rint(D)D

    .line 186
    .line 187
    .line 188
    move-result-wide p0

    .line 189
    double-to-float p0, p0

    .line 190
    float-to-int p0, p0

    .line 191
    invoke-virtual {p2, p0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 192
    .line 193
    .line 194
    :cond_9
    invoke-virtual {v3}, LJ1/a;->invoke()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    if-eqz v12, :cond_a

    .line 198
    .line 199
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    invoke-virtual {p2, p0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 204
    .line 205
    .line 206
    :cond_a
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :cond_b
    new-instance p0, Lai/n;

    .line 211
    .line 212
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 213
    .line 214
    .line 215
    throw p0

    .line 216
    :cond_c
    :goto_3
    return-void
.end method

.method public final getLeadingMargin(Z)I
    .locals 0

    .line 1
    iget p0, p0, LJ1/b;->h:I

    .line 2
    .line 3
    if-ltz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-static {p0}, Ljava/lang/Math;->abs(I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
