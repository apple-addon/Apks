.class public Lcom/auraudio/music/ui/view/BackgroundView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public a:Landroid/content/Context;

.field public b:I

.field public c:Landroid/graphics/Paint;

.field public d:I

.field public e:I

.field public f:I

.field public final g:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/view/BackgroundView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/view/BackgroundView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 10

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    const-string v8, "6k"

    const-string v9, "10k(Hz)"

    const-string v0, "30"

    const-string v1, "50"

    const-string v2, "100"

    const-string v3, "200"

    const-string v4, "500"

    const-string v5, "1k"

    const-string v6, "2k"

    const-string v7, "4k"

    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/ui/view/BackgroundView;->g:[Ljava/lang/String;

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->a:Landroid/content/Context;

    .line 6
    const-string p2, "window"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/WindowManager;

    .line 7
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/view/Display;->getWidth()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->b:I

    mul-int/lit8 p1, p1, 0x2

    .line 9
    div-int/lit8 p1, p1, 0x3

    iput p1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 10
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    const/4 p2, 0x1

    .line 11
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    const/16 p2, 0x58

    const/16 p3, 0xff

    invoke-virtual {p1, p2, p3, p3, p3}, Landroid/graphics/Paint;->setARGB(IIII)V

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    const/high16 p2, 0x40000000    # 2.0f

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    return-void
.end method


# virtual methods
.method public getBackgroundHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public getShowDbY()[I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/BackgroundView;->f:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->e:I

    .line 4
    .line 5
    filled-new-array {v0, v1}, [I

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "#408998"

    .line 5
    .line 6
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 11
    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 14
    .line 15
    div-int/lit8 v0, v0, 0x3

    .line 16
    .line 17
    iget v1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->b:I

    .line 18
    .line 19
    const/16 v2, 0x18

    .line 20
    .line 21
    div-int/2addr v1, v2

    .line 22
    iget-object v3, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 23
    .line 24
    const/16 v4, 0xff

    .line 25
    .line 26
    const/16 v5, 0x1e

    .line 27
    .line 28
    invoke-virtual {v3, v5, v4, v4, v4}, Landroid/graphics/Paint;->setARGB(IIII)V

    .line 29
    .line 30
    .line 31
    iget-object v3, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 32
    .line 33
    const/high16 v4, 0x40400000    # 3.0f

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 36
    .line 37
    .line 38
    iget v3, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 39
    .line 40
    div-int/lit8 v4, v3, 0x2

    .line 41
    .line 42
    sub-int/2addr v4, v0

    .line 43
    int-to-float v8, v4

    .line 44
    iget v4, p0, Lcom/auraudio/music/ui/view/BackgroundView;->b:I

    .line 45
    .line 46
    int-to-float v9, v4

    .line 47
    div-int/lit8 v3, v3, 0x2

    .line 48
    .line 49
    sub-int/2addr v3, v0

    .line 50
    int-to-float v10, v3

    .line 51
    iget-object v11, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 52
    .line 53
    const/4 v7, 0x0

    .line 54
    move-object v6, p1

    .line 55
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 56
    .line 57
    .line 58
    iget v3, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 59
    .line 60
    div-int/lit8 v4, v3, 0x2

    .line 61
    .line 62
    add-int/2addr v4, v0

    .line 63
    int-to-float v8, v4

    .line 64
    iget v4, p0, Lcom/auraudio/music/ui/view/BackgroundView;->b:I

    .line 65
    .line 66
    int-to-float v9, v4

    .line 67
    div-int/lit8 v3, v3, 0x2

    .line 68
    .line 69
    add-int/2addr v3, v0

    .line 70
    int-to-float v10, v3

    .line 71
    iget-object v11, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 72
    .line 73
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 74
    .line 75
    .line 76
    iget v0, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 77
    .line 78
    div-int/lit8 v3, v0, 0x2

    .line 79
    .line 80
    int-to-float v8, v3

    .line 81
    iget v3, p0, Lcom/auraudio/music/ui/view/BackgroundView;->b:I

    .line 82
    .line 83
    int-to-float v9, v3

    .line 84
    div-int/lit8 v0, v0, 0x2

    .line 85
    .line 86
    int-to-float v10, v0

    .line 87
    iget-object v11, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 88
    .line 89
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 90
    .line 91
    .line 92
    const/4 v0, 0x0

    .line 93
    const/4 v3, 0x0

    .line 94
    :goto_0
    if-ge v3, v2, :cond_0

    .line 95
    .line 96
    mul-int v4, v1, v3

    .line 97
    .line 98
    int-to-float v9, v4

    .line 99
    iget v4, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 100
    .line 101
    int-to-float v10, v4

    .line 102
    iget-object v11, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 103
    .line 104
    const/4 v8, 0x0

    .line 105
    move-object v6, p1

    .line 106
    move v7, v9

    .line 107
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 108
    .line 109
    .line 110
    add-int/lit8 v3, v3, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 114
    .line 115
    const-string v3, "#ffffff"

    .line 116
    .line 117
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 122
    .line 123
    .line 124
    iget-object v2, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 125
    .line 126
    const/high16 v3, 0x41f00000    # 30.0f

    .line 127
    .line 128
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 129
    .line 130
    .line 131
    iget-object v2, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 132
    .line 133
    sget-object v3, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 134
    .line 135
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 136
    .line 137
    .line 138
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/ui/view/BackgroundView;->g:[Ljava/lang/String;

    .line 139
    .line 140
    array-length v3, v2

    .line 141
    if-ge v0, v3, :cond_2

    .line 142
    .line 143
    array-length v2, v2

    .line 144
    add-int/lit8 v2, v2, -0x1

    .line 145
    .line 146
    if-ne v0, v2, :cond_1

    .line 147
    .line 148
    iget-object v2, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 149
    .line 150
    sget-object v3, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 151
    .line 152
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 153
    .line 154
    .line 155
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/ui/view/BackgroundView;->g:[Ljava/lang/String;

    .line 156
    .line 157
    aget-object v2, v2, v0

    .line 158
    .line 159
    mul-int/lit8 v3, v1, 0x2

    .line 160
    .line 161
    add-int/lit8 v0, v0, 0x1

    .line 162
    .line 163
    mul-int v3, v3, v0

    .line 164
    .line 165
    int-to-float v3, v3

    .line 166
    iget v4, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 167
    .line 168
    sub-int/2addr v4, v5

    .line 169
    int-to-float v4, v4

    .line 170
    iget-object v6, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 171
    .line 172
    invoke-virtual {p1, v2, v3, v4, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 173
    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_2
    iget v0, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 177
    .line 178
    div-int/lit8 v0, v0, 0x6

    .line 179
    .line 180
    int-to-float v0, v0

    .line 181
    iget-object v1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 182
    .line 183
    const-string v2, "+10dB"

    .line 184
    .line 185
    const/high16 v3, 0x41200000    # 10.0f

    .line 186
    .line 187
    invoke-virtual {p1, v2, v3, v0, v1}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 188
    .line 189
    .line 190
    iget v0, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 191
    .line 192
    mul-int/lit8 v0, v0, 0x5

    .line 193
    .line 194
    div-int/lit8 v0, v0, 0x6

    .line 195
    .line 196
    int-to-float v0, v0

    .line 197
    iget-object v1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->c:Landroid/graphics/Paint;

    .line 198
    .line 199
    const-string v2, "-10dB"

    .line 200
    .line 201
    invoke-virtual {p1, v2, v3, v0, v1}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 202
    .line 203
    .line 204
    iget p1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 205
    .line 206
    div-int/lit8 v0, p1, 0x6

    .line 207
    .line 208
    iput v0, p0, Lcom/auraudio/music/ui/view/BackgroundView;->f:I

    .line 209
    .line 210
    mul-int/lit8 p1, p1, 0x5

    .line 211
    .line 212
    div-int/lit8 p1, p1, 0x6

    .line 213
    .line 214
    iput p1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->e:I

    .line 215
    .line 216
    return-void
.end method

.method public onMeasure(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    iget p1, p0, Lcom/auraudio/music/ui/view/BackgroundView;->b:I

    .line 5
    .line 6
    iget p2, p0, Lcom/auraudio/music/ui/view/BackgroundView;->d:I

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
