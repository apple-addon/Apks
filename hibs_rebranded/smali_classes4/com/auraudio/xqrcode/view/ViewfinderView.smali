.class public final Lcom/auraudio/xqrcode/view/ViewfinderView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final p:I = 0x19

.field public static final q:I = 0xff


# instance fields
.field public final a:Landroid/graphics/Paint;

.field public b:Landroid/graphics/Bitmap;

.field public c:I

.field public d:I

.field public e:I

.field public f:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Lcom/google/zxing/ResultPoint;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Lcom/google/zxing/ResultPoint;",
            ">;"
        }
    .end annotation
.end field

.field public h:I

.field public i:I

.field public j:Landroid/graphics/Bitmap;

.field public k:J

.field public l:Z

.field public m:I

.field public n:I

.field public o:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/xqrcode/view/ViewfinderView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 2
    sget v0, Lcom/auraudio/xqrcode/R$attr;->ViewfinderViewStyle:I

    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/xqrcode/view/ViewfinderView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 5
    new-instance v0, Ljava/util/HashSet;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->f:Ljava/util/Collection;

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/xqrcode/view/ViewfinderView;->h(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static f(Landroid/content/Context;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 10
    .line 11
    return p0
.end method

.method public static g(Landroid/content/Context;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 10
    .line 11
    return p0
.end method


# virtual methods
.method public a(Lcom/google/zxing/ResultPoint;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->f:Ljava/util/Collection;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->m:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 9
    .line 10
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 13
    .line 14
    .line 15
    iget v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->o:I

    .line 16
    .line 17
    iget v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->n:I

    .line 18
    .line 19
    iget v2, p2, Landroid/graphics/Rect;->left:I

    .line 20
    .line 21
    int-to-float v4, v2

    .line 22
    iget v3, p2, Landroid/graphics/Rect;->top:I

    .line 23
    .line 24
    int-to-float v5, v3

    .line 25
    add-int/2addr v2, v0

    .line 26
    int-to-float v6, v2

    .line 27
    add-int/2addr v3, v1

    .line 28
    int-to-float v7, v3

    .line 29
    iget-object v8, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 30
    .line 31
    move-object v3, p1

    .line 32
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 33
    .line 34
    .line 35
    iget v2, p2, Landroid/graphics/Rect;->left:I

    .line 36
    .line 37
    int-to-float v4, v2

    .line 38
    iget v3, p2, Landroid/graphics/Rect;->top:I

    .line 39
    .line 40
    int-to-float v5, v3

    .line 41
    add-int/2addr v2, v1

    .line 42
    int-to-float v6, v2

    .line 43
    add-int/2addr v3, v0

    .line 44
    int-to-float v7, v3

    .line 45
    iget-object v8, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 46
    .line 47
    move-object v3, p1

    .line 48
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 49
    .line 50
    .line 51
    iget v2, p2, Landroid/graphics/Rect;->right:I

    .line 52
    .line 53
    sub-int v3, v2, v0

    .line 54
    .line 55
    int-to-float v5, v3

    .line 56
    iget v3, p2, Landroid/graphics/Rect;->top:I

    .line 57
    .line 58
    int-to-float v6, v3

    .line 59
    int-to-float v7, v2

    .line 60
    add-int/2addr v3, v1

    .line 61
    int-to-float v8, v3

    .line 62
    iget-object v9, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 63
    .line 64
    move-object v4, p1

    .line 65
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 66
    .line 67
    .line 68
    iget v2, p2, Landroid/graphics/Rect;->right:I

    .line 69
    .line 70
    sub-int v3, v2, v1

    .line 71
    .line 72
    int-to-float v5, v3

    .line 73
    iget v3, p2, Landroid/graphics/Rect;->top:I

    .line 74
    .line 75
    int-to-float v6, v3

    .line 76
    int-to-float v7, v2

    .line 77
    add-int/2addr v3, v0

    .line 78
    int-to-float v8, v3

    .line 79
    iget-object v9, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 80
    .line 81
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 82
    .line 83
    .line 84
    iget v2, p2, Landroid/graphics/Rect;->left:I

    .line 85
    .line 86
    int-to-float v4, v2

    .line 87
    iget v3, p2, Landroid/graphics/Rect;->bottom:I

    .line 88
    .line 89
    sub-int v5, v3, v1

    .line 90
    .line 91
    int-to-float v5, v5

    .line 92
    add-int/2addr v2, v0

    .line 93
    int-to-float v6, v2

    .line 94
    int-to-float v7, v3

    .line 95
    iget-object v8, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 96
    .line 97
    move-object v3, p1

    .line 98
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 99
    .line 100
    .line 101
    iget v2, p2, Landroid/graphics/Rect;->left:I

    .line 102
    .line 103
    int-to-float v4, v2

    .line 104
    iget v3, p2, Landroid/graphics/Rect;->bottom:I

    .line 105
    .line 106
    sub-int v5, v3, v0

    .line 107
    .line 108
    int-to-float v5, v5

    .line 109
    add-int/2addr v2, v1

    .line 110
    int-to-float v6, v2

    .line 111
    int-to-float v7, v3

    .line 112
    iget-object v8, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 113
    .line 114
    move-object v3, p1

    .line 115
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 116
    .line 117
    .line 118
    iget v2, p2, Landroid/graphics/Rect;->right:I

    .line 119
    .line 120
    sub-int v3, v2, v0

    .line 121
    .line 122
    int-to-float v5, v3

    .line 123
    iget v3, p2, Landroid/graphics/Rect;->bottom:I

    .line 124
    .line 125
    sub-int v4, v3, v1

    .line 126
    .line 127
    int-to-float v6, v4

    .line 128
    int-to-float v7, v2

    .line 129
    int-to-float v8, v3

    .line 130
    iget-object v9, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 131
    .line 132
    move-object v4, p1

    .line 133
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 134
    .line 135
    .line 136
    iget v2, p2, Landroid/graphics/Rect;->right:I

    .line 137
    .line 138
    sub-int v1, v2, v1

    .line 139
    .line 140
    int-to-float v4, v1

    .line 141
    iget p2, p2, Landroid/graphics/Rect;->bottom:I

    .line 142
    .line 143
    sub-int v0, p2, v0

    .line 144
    .line 145
    int-to-float v5, v0

    .line 146
    int-to-float v6, v2

    .line 147
    int-to-float v7, p2

    .line 148
    iget-object v8, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 149
    .line 150
    move-object v3, p1

    .line 151
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final c(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->h:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p2, Landroid/graphics/Rect;->top:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->h:I

    .line 8
    .line 9
    :cond_0
    iget v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->h:I

    .line 10
    .line 11
    iget v1, p2, Landroid/graphics/Rect;->bottom:I

    .line 12
    .line 13
    add-int/lit8 v1, v1, -0x1e

    .line 14
    .line 15
    if-lt v0, v1, :cond_1

    .line 16
    .line 17
    iget v0, p2, Landroid/graphics/Rect;->top:I

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->h:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->i:I

    .line 23
    .line 24
    add-int/2addr v0, v1

    .line 25
    iput v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->h:I

    .line 26
    .line 27
    :goto_0
    new-instance v0, Landroid/graphics/Rect;

    .line 28
    .line 29
    iget v1, p2, Landroid/graphics/Rect;->left:I

    .line 30
    .line 31
    iget v2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->h:I

    .line 32
    .line 33
    iget p2, p2, Landroid/graphics/Rect;->right:I

    .line 34
    .line 35
    add-int/lit8 v3, v2, 0x1e

    .line 36
    .line 37
    invoke-direct {v0, v1, v2, p2, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->j:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    iget-object v2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 44
    .line 45
    invoke-virtual {p1, p2, v1, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->b:Landroid/graphics/Bitmap;

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public e(Landroid/content/Context;)I
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/auraudio/xqrcode/view/ViewfinderView;->g(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Lcom/auraudio/xqrcode/view/ViewfinderView;->f(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    mul-int/lit8 p1, p1, 0x3

    .line 14
    .line 15
    div-int/lit8 p1, p1, 0x4

    .line 16
    .line 17
    return p1
.end method

.method public final h(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView:[I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {p1, p2, v1, p3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_marginTop:I

    .line 13
    .line 14
    const/4 p3, -0x1

    .line 15
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eq p2, p3, :cond_0

    .line 20
    .line 21
    sput p2, Li7/d;->m:I

    .line 22
    .line 23
    :cond_0
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_width:I

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p0, v1}, Lcom/auraudio/xqrcode/view/ViewfinderView;->e(Landroid/content/Context;)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    sput p2, Li7/d;->k:I

    .line 38
    .line 39
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_height:I

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p0, v1}, Lcom/auraudio/xqrcode/view/ViewfinderView;->e(Landroid/content/Context;)I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    sput p2, Li7/d;->l:I

    .line 54
    .line 55
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_corner_color:I

    .line 56
    .line 57
    sget v1, Lcom/auraudio/xqrcode/R$color;->default_inner_corner_color:I

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    iput p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->m:I

    .line 68
    .line 69
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_corner_length:I

    .line 70
    .line 71
    sget v1, Lcom/auraudio/xqrcode/R$dimen;->default_inner_corner_length:I

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    iput p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->n:I

    .line 82
    .line 83
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_corner_width:I

    .line 84
    .line 85
    sget v1, Lcom/auraudio/xqrcode/R$dimen;->default_inner_corner_width:I

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    iput p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->o:I

    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    sget v1, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_scan_bitmap:I

    .line 102
    .line 103
    sget v2, Lcom/auraudio/xqrcode/R$drawable;->xqrcode_ic_scan_light:I

    .line 104
    .line 105
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    invoke-static {p2, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    iput-object p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->j:Landroid/graphics/Bitmap;

    .line 114
    .line 115
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_scan_bitmap_tint:I

    .line 116
    .line 117
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    const/4 v1, 0x1

    .line 122
    if-eq p2, p3, :cond_1

    .line 123
    .line 124
    iget-object p3, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->j:Landroid/graphics/Bitmap;

    .line 125
    .line 126
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 127
    .line 128
    invoke-virtual {p3, v2, v1}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 129
    .line 130
    .line 131
    move-result-object p3

    .line 132
    iget-object v2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->j:Landroid/graphics/Bitmap;

    .line 133
    .line 134
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    .line 135
    .line 136
    .line 137
    new-instance v2, Landroid/graphics/Canvas;

    .line 138
    .line 139
    invoke-direct {v2, p3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 140
    .line 141
    .line 142
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 143
    .line 144
    invoke-virtual {v2, p2, v3}, Landroid/graphics/Canvas;->drawColor(ILandroid/graphics/PorterDuff$Mode;)V

    .line 145
    .line 146
    .line 147
    iput-object p3, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->j:Landroid/graphics/Bitmap;

    .line 148
    .line 149
    :cond_1
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_scan_speed:I

    .line 150
    .line 151
    sget p3, Lcom/auraudio/xqrcode/R$dimen;->default_inner_scan_speed:I

    .line 152
    .line 153
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 154
    .line 155
    .line 156
    move-result p3

    .line 157
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 158
    .line 159
    .line 160
    move-result p2

    .line 161
    iput p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->i:I

    .line 162
    .line 163
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_scan_animation_interval:I

    .line 164
    .line 165
    const/16 p3, 0x19

    .line 166
    .line 167
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 168
    .line 169
    .line 170
    move-result p2

    .line 171
    int-to-long p2, p2

    .line 172
    iput-wide p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->k:J

    .line 173
    .line 174
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_scan_isCircle:I

    .line 175
    .line 176
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 177
    .line 178
    .line 179
    move-result p2

    .line 180
    iput-boolean p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->l:Z

    .line 181
    .line 182
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_mask_color:I

    .line 183
    .line 184
    sget p3, Lcom/auraudio/xqrcode/R$color;->default_mask_color:I

    .line 185
    .line 186
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getColor(I)I

    .line 187
    .line 188
    .line 189
    move-result p3

    .line 190
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 191
    .line 192
    .line 193
    move-result p2

    .line 194
    iput p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->c:I

    .line 195
    .line 196
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_result_color:I

    .line 197
    .line 198
    sget p3, Lcom/auraudio/xqrcode/R$color;->default_result_color:I

    .line 199
    .line 200
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getColor(I)I

    .line 201
    .line 202
    .line 203
    move-result p3

    .line 204
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 205
    .line 206
    .line 207
    move-result p2

    .line 208
    iput p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->d:I

    .line 209
    .line 210
    sget p2, Lcom/auraudio/xqrcode/R$styleable;->ViewfinderView_inner_result_point_color:I

    .line 211
    .line 212
    sget p3, Lcom/auraudio/xqrcode/R$color;->default_result_point_color:I

    .line 213
    .line 214
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getColor(I)I

    .line 215
    .line 216
    .line 217
    move-result p3

    .line 218
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 219
    .line 220
    .line 221
    move-result p2

    .line 222
    iput p2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->e:I

    .line 223
    .line 224
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 225
    .line 226
    .line 227
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 13

    .line 1
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Li7/d;->h()Landroid/graphics/Rect;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    iget-object v3, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 21
    .line 22
    iget-object v4, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->b:Landroid/graphics/Bitmap;

    .line 23
    .line 24
    if-eqz v4, :cond_1

    .line 25
    .line 26
    iget v4, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->d:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget v4, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->c:I

    .line 30
    .line 31
    :goto_0
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 32
    .line 33
    .line 34
    int-to-float v1, v1

    .line 35
    iget v3, v0, Landroid/graphics/Rect;->top:I

    .line 36
    .line 37
    int-to-float v9, v3

    .line 38
    iget-object v10, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    move-object v5, p1

    .line 43
    move v8, v1

    .line 44
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 45
    .line 46
    .line 47
    iget v3, v0, Landroid/graphics/Rect;->top:I

    .line 48
    .line 49
    int-to-float v6, v3

    .line 50
    iget v3, v0, Landroid/graphics/Rect;->left:I

    .line 51
    .line 52
    int-to-float v7, v3

    .line 53
    iget v3, v0, Landroid/graphics/Rect;->bottom:I

    .line 54
    .line 55
    int-to-float v8, v3

    .line 56
    iget-object v9, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 57
    .line 58
    const/4 v5, 0x0

    .line 59
    move-object v4, p1

    .line 60
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 61
    .line 62
    .line 63
    iget v3, v0, Landroid/graphics/Rect;->right:I

    .line 64
    .line 65
    int-to-float v6, v3

    .line 66
    iget v3, v0, Landroid/graphics/Rect;->top:I

    .line 67
    .line 68
    int-to-float v7, v3

    .line 69
    iget v3, v0, Landroid/graphics/Rect;->bottom:I

    .line 70
    .line 71
    int-to-float v9, v3

    .line 72
    iget-object v10, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 73
    .line 74
    move-object v5, p1

    .line 75
    move v8, v1

    .line 76
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 77
    .line 78
    .line 79
    iget v3, v0, Landroid/graphics/Rect;->bottom:I

    .line 80
    .line 81
    int-to-float v7, v3

    .line 82
    int-to-float v9, v2

    .line 83
    iget-object v10, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 84
    .line 85
    const/4 v6, 0x0

    .line 86
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->b:Landroid/graphics/Bitmap;

    .line 90
    .line 91
    const/16 v2, 0xff

    .line 92
    .line 93
    if-eqz v1, :cond_2

    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->b:Landroid/graphics/Bitmap;

    .line 101
    .line 102
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 103
    .line 104
    int-to-float v2, v2

    .line 105
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 106
    .line 107
    int-to-float v0, v0

    .line 108
    iget-object v3, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 109
    .line 110
    invoke-virtual {p1, v1, v2, v0, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 111
    .line 112
    .line 113
    goto/16 :goto_4

    .line 114
    .line 115
    :cond_2
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/xqrcode/view/ViewfinderView;->b(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/xqrcode/view/ViewfinderView;->c(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V

    .line 119
    .line 120
    .line 121
    iget-object v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->f:Ljava/util/Collection;

    .line 122
    .line 123
    iget-object v3, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->g:Ljava/util/Collection;

    .line 124
    .line 125
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-eqz v4, :cond_3

    .line 130
    .line 131
    const/4 v1, 0x0

    .line 132
    iput-object v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->g:Ljava/util/Collection;

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_3
    new-instance v4, Ljava/util/HashSet;

    .line 136
    .line 137
    const/4 v5, 0x5

    .line 138
    invoke-direct {v4, v5}, Ljava/util/HashSet;-><init>(I)V

    .line 139
    .line 140
    .line 141
    iput-object v4, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->f:Ljava/util/Collection;

    .line 142
    .line 143
    iput-object v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->g:Ljava/util/Collection;

    .line 144
    .line 145
    iget-object v4, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 146
    .line 147
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 148
    .line 149
    .line 150
    iget-object v2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 151
    .line 152
    iget v4, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->e:I

    .line 153
    .line 154
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 155
    .line 156
    .line 157
    iget-boolean v2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->l:Z

    .line 158
    .line 159
    if-eqz v2, :cond_4

    .line 160
    .line 161
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-eqz v2, :cond_4

    .line 170
    .line 171
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    check-cast v2, Lcom/google/zxing/ResultPoint;

    .line 176
    .line 177
    iget v4, v0, Landroid/graphics/Rect;->left:I

    .line 178
    .line 179
    int-to-float v4, v4

    .line 180
    invoke-virtual {v2}, Lcom/google/zxing/ResultPoint;->getX()F

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    add-float/2addr v4, v5

    .line 185
    iget v5, v0, Landroid/graphics/Rect;->top:I

    .line 186
    .line 187
    int-to-float v5, v5

    .line 188
    invoke-virtual {v2}, Lcom/google/zxing/ResultPoint;->getY()F

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    add-float/2addr v5, v2

    .line 193
    const/high16 v2, 0x40c00000    # 6.0f

    .line 194
    .line 195
    iget-object v6, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 196
    .line 197
    invoke-virtual {p1, v4, v5, v2, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 198
    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_4
    :goto_2
    if-eqz v3, :cond_5

    .line 202
    .line 203
    iget-object v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 204
    .line 205
    const/16 v2, 0x7f

    .line 206
    .line 207
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 208
    .line 209
    .line 210
    iget-object v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 211
    .line 212
    iget v2, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->e:I

    .line 213
    .line 214
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 215
    .line 216
    .line 217
    iget-boolean v1, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->l:Z

    .line 218
    .line 219
    if-eqz v1, :cond_5

    .line 220
    .line 221
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    if-eqz v2, :cond_5

    .line 230
    .line 231
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    check-cast v2, Lcom/google/zxing/ResultPoint;

    .line 236
    .line 237
    iget v3, v0, Landroid/graphics/Rect;->left:I

    .line 238
    .line 239
    int-to-float v3, v3

    .line 240
    invoke-virtual {v2}, Lcom/google/zxing/ResultPoint;->getX()F

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    add-float/2addr v3, v4

    .line 245
    iget v4, v0, Landroid/graphics/Rect;->top:I

    .line 246
    .line 247
    int-to-float v4, v4

    .line 248
    invoke-virtual {v2}, Lcom/google/zxing/ResultPoint;->getY()F

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    add-float/2addr v4, v2

    .line 253
    const/high16 v2, 0x40400000    # 3.0f

    .line 254
    .line 255
    iget-object v5, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->a:Landroid/graphics/Paint;

    .line 256
    .line 257
    invoke-virtual {p1, v3, v4, v2, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 258
    .line 259
    .line 260
    goto :goto_3

    .line 261
    :cond_5
    iget-wide v7, p0, Lcom/auraudio/xqrcode/view/ViewfinderView;->k:J

    .line 262
    .line 263
    iget v9, v0, Landroid/graphics/Rect;->left:I

    .line 264
    .line 265
    iget v10, v0, Landroid/graphics/Rect;->top:I

    .line 266
    .line 267
    iget v11, v0, Landroid/graphics/Rect;->right:I

    .line 268
    .line 269
    iget v12, v0, Landroid/graphics/Rect;->bottom:I

    .line 270
    .line 271
    move-object v6, p0

    .line 272
    invoke-virtual/range {v6 .. v12}, Landroid/view/View;->postInvalidateDelayed(JIIII)V

    .line 273
    .line 274
    .line 275
    :goto_4
    return-void
.end method
