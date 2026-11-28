.class public Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# instance fields
.field public a:Landroid/graphics/Paint;

.field public b:Landroid/graphics/Paint;

.field public c:Landroid/graphics/Paint;

.field public d:Landroid/graphics/Paint;

.field public e:Z

.field public f:Landroid/graphics/Bitmap;

.field public g:Landroid/graphics/Rect;

.field public h:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->e:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget v0, Lca/laplanete/mobile/pageddragdropgrid/R$layout;->delete_zone:I

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroid/widget/LinearLayout;

    .line 23
    .line 24
    sget v0, Lca/laplanete/mobile/pageddragdropgrid/R$id;->delete_:I

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/ImageView;

    .line 31
    .line 32
    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->h:Landroid/widget/ImageView;

    .line 33
    .line 34
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 49
    .line 50
    const/4 v2, -0x2

    .line 51
    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method private setSelect(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->h:Landroid/widget/ImageView;

    .line 4
    .line 5
    sget v0, Lca/laplanete/mobile/pageddragdropgrid/R$drawable;->recycle_close:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->h:Landroid/widget/ImageView;

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->h:Landroid/widget/ImageView;

    .line 18
    .line 19
    sget v0, Lca/laplanete/mobile/pageddragdropgrid/R$drawable;->recycle_open:I

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->h:Landroid/widget/ImageView;

    .line 25
    .line 26
    sget v0, Lca/laplanete/mobile/pageddragdropgrid/R$drawable;->delete_background:I

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundResource(I)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method


# virtual methods
.method public final a()Landroid/graphics/Paint;
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final b()Landroid/graphics/Paint;
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 15
    .line 16
    .line 17
    sget-object v1, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public final c(III)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {p1, p2, p3, v0}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    if-nez p3, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 26
    .line 27
    .line 28
    return-object p2
.end method

.method public d()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->e:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->e:Z

    .line 8
    .line 9
    invoke-direct {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->setSelect(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget v0, Lca/laplanete/mobile/pageddragdropgrid/R$drawable;->content_discard:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {p0, v0, v1, v2}, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->c(III)Landroid/graphics/Bitmap;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public f()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->e:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->e:Z

    .line 8
    .line 9
    invoke-direct {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->setSelect(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget v3, Lca/laplanete/mobile/pageddragdropgrid/R$string;->removeItem:I

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->e()V

    .line 23
    .line 24
    .line 25
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->a:Landroid/graphics/Paint;

    .line 26
    .line 27
    const/4 v4, 0x6

    .line 28
    iget-object v5, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->g:Landroid/graphics/Rect;

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    invoke-virtual {v3, v2, v6, v4, v5}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 32
    .line 33
    .line 34
    mul-int/lit8 v3, v0, 0x3

    .line 35
    .line 36
    div-int/lit8 v3, v3, 0x4

    .line 37
    .line 38
    iget-boolean v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->e:Z

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->a:Landroid/graphics/Paint;

    .line 44
    .line 45
    int-to-float v3, v3

    .line 46
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 47
    .line 48
    .line 49
    div-int/lit8 v1, v1, 0x2

    .line 50
    .line 51
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f:Landroid/graphics/Bitmap;

    .line 52
    .line 53
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    div-int/lit8 v3, v3, 0x2

    .line 58
    .line 59
    add-int/2addr v3, v1

    .line 60
    add-int/lit8 v3, v3, 0x5

    .line 61
    .line 62
    int-to-float v3, v3

    .line 63
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->g:Landroid/graphics/Rect;

    .line 64
    .line 65
    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    sub-int v4, v0, v4

    .line 70
    .line 71
    div-int/lit8 v4, v4, 0x2

    .line 72
    .line 73
    sub-int/2addr v0, v4

    .line 74
    int-to-float v0, v0

    .line 75
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->a:Landroid/graphics/Paint;

    .line 76
    .line 77
    invoke-virtual {p1, v2, v3, v0, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f:Landroid/graphics/Bitmap;

    .line 81
    .line 82
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->g:Landroid/graphics/Rect;

    .line 83
    .line 84
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    div-int/lit8 v2, v2, 0x2

    .line 89
    .line 90
    sub-int/2addr v1, v2

    .line 91
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f:Landroid/graphics/Bitmap;

    .line 92
    .line 93
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    div-int/lit8 v2, v2, 0x2

    .line 98
    .line 99
    sub-int/2addr v1, v2

    .line 100
    add-int/lit8 v1, v1, -0xa

    .line 101
    .line 102
    int-to-float v1, v1

    .line 103
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->c:Landroid/graphics/Paint;

    .line 104
    .line 105
    invoke-virtual {p1, v0, v1, v5, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_0
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->b:Landroid/graphics/Paint;

    .line 110
    .line 111
    int-to-float v3, v3

    .line 112
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 113
    .line 114
    .line 115
    div-int/lit8 v1, v1, 0x2

    .line 116
    .line 117
    iget-object v3, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f:Landroid/graphics/Bitmap;

    .line 118
    .line 119
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    div-int/lit8 v3, v3, 0x2

    .line 124
    .line 125
    add-int/2addr v3, v1

    .line 126
    add-int/lit8 v3, v3, 0x5

    .line 127
    .line 128
    int-to-float v3, v3

    .line 129
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->g:Landroid/graphics/Rect;

    .line 130
    .line 131
    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    sub-int v4, v0, v4

    .line 136
    .line 137
    div-int/lit8 v4, v4, 0x2

    .line 138
    .line 139
    sub-int/2addr v0, v4

    .line 140
    int-to-float v0, v0

    .line 141
    iget-object v4, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->b:Landroid/graphics/Paint;

    .line 142
    .line 143
    invoke-virtual {p1, v2, v3, v0, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 144
    .line 145
    .line 146
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f:Landroid/graphics/Bitmap;

    .line 147
    .line 148
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->g:Landroid/graphics/Rect;

    .line 149
    .line 150
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    div-int/lit8 v2, v2, 0x2

    .line 155
    .line 156
    sub-int/2addr v1, v2

    .line 157
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->f:Landroid/graphics/Bitmap;

    .line 158
    .line 159
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    div-int/lit8 v2, v2, 0x2

    .line 164
    .line 165
    sub-int/2addr v1, v2

    .line 166
    add-int/lit8 v1, v1, -0xa

    .line 167
    .line 168
    int-to-float v1, v1

    .line 169
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/DeleteDropZoneView;->d:Landroid/graphics/Paint;

    .line 170
    .line 171
    invoke-virtual {p1, v0, v1, v5, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 172
    .line 173
    .line 174
    :goto_0
    return-void
.end method
