.class public final Lׅ/op0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final О:D


# instance fields
.field public final A:Lׅ/sp0;

.field public final B:Landroid/graphics/Rect;

.field public H:Landroid/graphics/drawable/RippleDrawable;

.field public K:Lׅ/at1;

.field public P:Lׅ/sp0;

.field public X:I

.field public p:Z

.field public x:Landroid/graphics/drawable/Drawable;

.field public y:Landroid/graphics/drawable/Drawable;

.field public final А:Lׅ/sp0;

.field public final В:Lcom/google/android/material/card/MaterialCardView;

.field public К:Landroid/content/res/ColorStateList;

.field public Н:Landroid/content/res/ColorStateList;

.field public Р:Landroid/graphics/drawable/LayerDrawable;

.field public Х:I

.field public р:Z

.field public у:Landroid/content/res/ColorStateList;

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide v0, 0x4046800000000000L    # 45.0

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    sput-wide v0, Lׅ/op0;->О:D

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/card/MaterialCardView;Landroid/util/AttributeSet;I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/op0;->B:Landroid/graphics/Rect;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lׅ/op0;->р:Z

    .line 13
    .line 14
    iput-object p1, p0, Lׅ/op0;->В:Lcom/google/android/material/card/MaterialCardView;

    .line 15
    .line 16
    new-instance v0, Lׅ/sp0;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const v2, 0x7f0e0a63

    .line 23
    .line 24
    .line 25
    invoke-static {v1, p2, p3, v2}, Lׅ/at1;->B(Landroid/content/Context;Landroid/util/AttributeSet;II)Lׅ/at1;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lׅ/at1;->В()Lׅ/at1;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-direct {v0, v1}, Lׅ/sp0;-><init>(Lׅ/at1;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lׅ/op0;->А:Lׅ/sp0;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Lׅ/sp0;->x(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/sp0;->К()V

    .line 46
    .line 47
    .line 48
    iget-object v0, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 49
    .line 50
    iget-object v0, v0, Lׅ/rp0;->В:Lׅ/at1;

    .line 51
    .line 52
    invoke-virtual {v0}, Lׅ/at1;->х()Lׅ/at1;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    sget-object v1, Lׅ/l91;->А:[I

    .line 61
    .line 62
    const v2, 0x7f0e074c

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p2, v1, p3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const/4 p2, 0x3

    .line 70
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    if-eqz p3, :cond_0

    .line 75
    .line 76
    const/4 p3, 0x0

    .line 77
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    new-instance p3, Lׅ/x0;

    .line 82
    .line 83
    invoke-direct {p3, p2}, Lׅ/x0;-><init>(F)V

    .line 84
    .line 85
    .line 86
    iput-object p3, v0, Lׅ/at1;->х:Lׅ/yo;

    .line 87
    .line 88
    new-instance p3, Lׅ/x0;

    .line 89
    .line 90
    invoke-direct {p3, p2}, Lׅ/x0;-><init>(F)V

    .line 91
    .line 92
    .line 93
    iput-object p3, v0, Lׅ/at1;->Х:Lׅ/yo;

    .line 94
    .line 95
    new-instance p3, Lׅ/x0;

    .line 96
    .line 97
    invoke-direct {p3, p2}, Lׅ/x0;-><init>(F)V

    .line 98
    .line 99
    .line 100
    iput-object p3, v0, Lׅ/at1;->X:Lׅ/yo;

    .line 101
    .line 102
    new-instance p3, Lׅ/x0;

    .line 103
    .line 104
    invoke-direct {p3, p2}, Lׅ/x0;-><init>(F)V

    .line 105
    .line 106
    .line 107
    iput-object p3, v0, Lׅ/at1;->x:Lׅ/yo;

    .line 108
    .line 109
    :cond_0
    new-instance p2, Lׅ/sp0;

    .line 110
    .line 111
    invoke-direct {p2}, Lׅ/sp0;-><init>()V

    .line 112
    .line 113
    .line 114
    iput-object p2, p0, Lׅ/op0;->A:Lׅ/sp0;

    .line 115
    .line 116
    invoke-virtual {v0}, Lׅ/at1;->В()Lׅ/at1;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p0, p2}, Lׅ/op0;->х(Lׅ/at1;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public static B(Lׅ/th;F)F
    .locals 4

    .line 1
    instance-of v0, p0, Lׅ/pj1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 6
    .line 7
    sget-wide v2, Lׅ/op0;->О:D

    .line 8
    .line 9
    sub-double/2addr v0, v2

    .line 10
    float-to-double p0, p1

    .line 11
    mul-double v0, v0, p0

    .line 12
    .line 13
    double-to-float p0, v0

    .line 14
    return p0

    .line 15
    :cond_0
    instance-of p0, p0, Lׅ/dq;

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    const/high16 p0, 0x40000000    # 2.0f

    .line 20
    .line 21
    div-float/2addr p1, p0

    .line 22
    return p1

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return p0
.end method


# virtual methods
.method public final A(Landroid/graphics/drawable/Drawable;)Lׅ/np0;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/op0;->В:Lcom/google/android/material/card/MaterialCardView;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/lj;->B:Z

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/lj;->K:Lׅ/g7;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    check-cast v1, Lׅ/lj1;

    .line 14
    .line 15
    iget v1, v1, Lׅ/lj1;->х:F

    .line 16
    .line 17
    const/high16 v2, 0x3fc00000    # 1.5f

    .line 18
    .line 19
    mul-float v1, v1, v2

    .line 20
    .line 21
    invoke-virtual {p0}, Lׅ/op0;->Х()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x0

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lׅ/op0;->В()F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    :goto_0
    add-float/2addr v1, v2

    .line 35
    float-to-double v1, v1

    .line 36
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    double-to-int v1, v1

    .line 41
    iget-object v0, v0, Lׅ/lj;->K:Lׅ/g7;

    .line 42
    .line 43
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    check-cast v0, Lׅ/lj1;

    .line 48
    .line 49
    iget v0, v0, Lׅ/lj1;->х:F

    .line 50
    .line 51
    invoke-virtual {p0}, Lׅ/op0;->Х()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0}, Lׅ/op0;->В()F

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    :cond_1
    add-float/2addr v0, v3

    .line 62
    float-to-double v2, v0

    .line 63
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    double-to-int v0, v2

    .line 68
    move v4, v0

    .line 69
    move v5, v1

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    const/4 v1, 0x0

    .line 72
    const/4 v4, 0x0

    .line 73
    const/4 v5, 0x0

    .line 74
    :goto_1
    new-instance v2, Lׅ/np0;

    .line 75
    .line 76
    move v6, v4

    .line 77
    move v7, v5

    .line 78
    move-object v3, p1

    .line 79
    invoke-direct/range {v2 .. v7}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 80
    .line 81
    .line 82
    return-object v2
.end method

.method public final X()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/op0;->x:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/op0;->В:Lcom/google/android/material/card/MaterialCardView;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->isClickable()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/op0;->А()Landroid/graphics/drawable/LayerDrawable;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v2, p0, Lׅ/op0;->A:Lׅ/sp0;

    .line 17
    .line 18
    :goto_0
    iput-object v2, p0, Lׅ/op0;->x:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    if-eq v0, v2, :cond_2

    .line 21
    .line 22
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v3, 0x17

    .line 25
    .line 26
    if-lt v0, v3, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getForeground()Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    instance-of v0, v0, Landroid/graphics/drawable/InsetDrawable;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getForeground()Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/graphics/drawable/InsetDrawable;

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/InsetDrawable;->setDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-virtual {p0, v2}, Lׅ/op0;->A(Landroid/graphics/drawable/Drawable;)Lׅ/np0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method public final А()Landroid/graphics/drawable/LayerDrawable;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/op0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lׅ/dj1;->В:[I

    .line 6
    .line 7
    new-instance v0, Lׅ/sp0;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/op0;->K:Lׅ/at1;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lׅ/sp0;-><init>(Lׅ/at1;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/op0;->P:Lׅ/sp0;

    .line 15
    .line 16
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/op0;->у:Landroid/content/res/ColorStateList;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iget-object v3, p0, Lׅ/op0;->P:Lׅ/sp0;

    .line 22
    .line 23
    invoke-direct {v0, v1, v2, v3}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lׅ/op0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, Lׅ/op0;->Р:Landroid/graphics/drawable/LayerDrawable;

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    new-instance v0, Landroid/graphics/drawable/LayerDrawable;

    .line 33
    .line 34
    iget-object v1, p0, Lׅ/op0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 35
    .line 36
    iget-object v2, p0, Lׅ/op0;->y:Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    const/4 v3, 0x3

    .line 39
    new-array v3, v3, [Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    aput-object v1, v3, v4

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    iget-object v4, p0, Lׅ/op0;->A:Lׅ/sp0;

    .line 46
    .line 47
    aput-object v4, v3, v1

    .line 48
    .line 49
    const/4 v1, 0x2

    .line 50
    aput-object v2, v3, v1

    .line 51
    .line 52
    invoke-direct {v0, v3}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lׅ/op0;->Р:Landroid/graphics/drawable/LayerDrawable;

    .line 56
    .line 57
    const v2, 0x7f0d063d

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget-object v0, p0, Lׅ/op0;->Р:Landroid/graphics/drawable/LayerDrawable;

    .line 64
    .line 65
    return-object v0
.end method

.method public final В()F
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/op0;->K:Lׅ/at1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/at1;->В:Lׅ/th;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/op0;->А:Lׅ/sp0;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/sp0;->B:Lׅ/rp0;

    .line 8
    .line 9
    iget-object v2, v2, Lׅ/rp0;->В:Lׅ/at1;

    .line 10
    .line 11
    iget-object v2, v2, Lׅ/at1;->х:Lׅ/yo;

    .line 12
    .line 13
    invoke-virtual {v1}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-interface {v2, v3}, Lׅ/yo;->В(Landroid/graphics/RectF;)F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-static {v0, v2}, Lׅ/op0;->B(Lׅ/th;F)F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v2, p0, Lׅ/op0;->K:Lׅ/at1;

    .line 26
    .line 27
    iget-object v2, v2, Lׅ/at1;->B:Lׅ/th;

    .line 28
    .line 29
    iget-object v3, v1, Lׅ/sp0;->B:Lׅ/rp0;

    .line 30
    .line 31
    iget-object v3, v3, Lׅ/rp0;->В:Lׅ/at1;

    .line 32
    .line 33
    iget-object v3, v3, Lׅ/at1;->Х:Lׅ/yo;

    .line 34
    .line 35
    invoke-virtual {v1}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-interface {v3, v4}, Lׅ/yo;->В(Landroid/graphics/RectF;)F

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-static {v2, v3}, Lׅ/op0;->B(Lׅ/th;F)F

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget-object v2, p0, Lׅ/op0;->K:Lׅ/at1;

    .line 52
    .line 53
    iget-object v2, v2, Lׅ/at1;->А:Lׅ/th;

    .line 54
    .line 55
    iget-object v3, v1, Lׅ/sp0;->B:Lׅ/rp0;

    .line 56
    .line 57
    iget-object v3, v3, Lׅ/rp0;->В:Lׅ/at1;

    .line 58
    .line 59
    iget-object v3, v3, Lׅ/at1;->X:Lׅ/yo;

    .line 60
    .line 61
    invoke-virtual {v1}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-interface {v3, v4}, Lׅ/yo;->В(Landroid/graphics/RectF;)F

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    invoke-static {v2, v3}, Lׅ/op0;->B(Lׅ/th;F)F

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    iget-object v3, p0, Lׅ/op0;->K:Lׅ/at1;

    .line 74
    .line 75
    iget-object v3, v3, Lׅ/at1;->A:Lׅ/th;

    .line 76
    .line 77
    iget-object v4, v1, Lׅ/sp0;->B:Lׅ/rp0;

    .line 78
    .line 79
    iget-object v4, v4, Lׅ/rp0;->В:Lׅ/at1;

    .line 80
    .line 81
    iget-object v4, v4, Lׅ/at1;->x:Lׅ/yo;

    .line 82
    .line 83
    invoke-virtual {v1}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-interface {v4, v1}, Lׅ/yo;->В(Landroid/graphics/RectF;)F

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-static {v3, v1}, Lׅ/op0;->B(Lׅ/th;F)F

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    return v0
.end method

.method public final Х()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/op0;->В:Lcom/google/android/material/card/MaterialCardView;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/lj;->A:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/op0;->А:Lׅ/sp0;

    .line 8
    .line 9
    iget-object v2, v1, Lׅ/sp0;->B:Lׅ/rp0;

    .line 10
    .line 11
    iget-object v2, v2, Lׅ/rp0;->В:Lׅ/at1;

    .line 12
    .line 13
    invoke-virtual {v1}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v2, v1}, Lׅ/at1;->A(Landroid/graphics/RectF;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-boolean v0, v0, Lׅ/lj;->B:Z

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public final х(Lׅ/at1;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lׅ/op0;->K:Lׅ/at1;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/op0;->А:Lׅ/sp0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/sp0;->В(Lׅ/at1;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lׅ/sp0;->B:Lׅ/rp0;

    .line 9
    .line 10
    iget-object v1, v1, Lׅ/rp0;->В:Lׅ/at1;

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Lׅ/at1;->A(Landroid/graphics/RectF;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    xor-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    iput-boolean v1, v0, Lׅ/sp0;->d:Z

    .line 23
    .line 24
    iget-object v0, p0, Lׅ/op0;->A:Lׅ/sp0;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lׅ/sp0;->В(Lׅ/at1;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, Lׅ/op0;->P:Lׅ/sp0;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lׅ/sp0;->В(Lׅ/at1;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method
