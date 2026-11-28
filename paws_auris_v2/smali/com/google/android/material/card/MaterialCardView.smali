.class public Lcom/google/android/material/card/MaterialCardView;
.super Lׅ/lj;
.source "_"

# interfaces
.implements Landroid/widget/Checkable;
.implements Lׅ/lt1;


# static fields
.field public static final p:[I

.field public static final О:[I


# instance fields
.field public final P:Z

.field public final Р:Lׅ/op0;

.field public р:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const v0, 0x101009f

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/google/android/material/card/MaterialCardView;->p:[I

    .line 9
    .line 10
    const v0, 0x10100a0

    .line 11
    .line 12
    .line 13
    filled-new-array {v0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/google/android/material/card/MaterialCardView;->О:[I

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/card/MaterialCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x7f010b50

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/card/MaterialCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 11

    const v0, 0x7f0e0a63

    .line 3
    invoke-static {p1, p2, p3, v0}, Lׅ/s21;->b0(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Lׅ/lj;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->P:Z

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 7
    new-array v6, p1, [I

    const v5, 0x7f0e0a63

    .line 8
    invoke-static {v1, p2, p3, v5}, Lׅ/mr;->К(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 9
    sget-object v3, Lׅ/l91;->y:[I

    move-object v2, p2

    move v4, p3

    invoke-static/range {v1 .. v6}, Lׅ/mr;->K(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 10
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    .line 11
    new-instance p3, Lׅ/op0;

    invoke-direct {p3, p0, v2, v4}, Lׅ/op0;-><init>(Lcom/google/android/material/card/MaterialCardView;Landroid/util/AttributeSet;I)V

    iput-object p3, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/op0;

    .line 12
    iget-object v1, p0, Lׅ/lj;->K:Lׅ/g7;

    .line 13
    iget-object v1, v1, Lׅ/g7;->A:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/drawable/Drawable;

    .line 14
    check-cast v1, Lׅ/lj1;

    .line 15
    iget-object v1, v1, Lׅ/lj1;->x:Landroid/content/res/ColorStateList;

    .line 16
    iget-object v2, p3, Lׅ/op0;->А:Lׅ/sp0;

    invoke-virtual {v2, v1}, Lׅ/sp0;->у(Landroid/content/res/ColorStateList;)V

    .line 17
    iget-object v1, p0, Lׅ/lj;->x:Landroid/graphics/Rect;

    iget v3, v1, Landroid/graphics/Rect;->left:I

    .line 18
    iget v4, v1, Landroid/graphics/Rect;->top:I

    .line 19
    iget v5, v1, Landroid/graphics/Rect;->right:I

    .line 20
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 21
    iget-object v6, p3, Lׅ/op0;->B:Landroid/graphics/Rect;

    invoke-virtual {v6, v3, v4, v5, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 22
    iget-object v1, p3, Lׅ/op0;->В:Lcom/google/android/material/card/MaterialCardView;

    iget-boolean v3, v1, Lׅ/lj;->A:Z

    iget-object v4, v1, Lׅ/lj;->K:Lׅ/g7;

    const/4 v5, 0x0

    if-eqz v3, :cond_0

    .line 23
    iget-object v3, v2, Lׅ/sp0;->B:Lׅ/rp0;

    .line 24
    iget-object v3, v3, Lׅ/rp0;->В:Lׅ/at1;

    invoke-virtual {v2}, Lׅ/sp0;->Х()Landroid/graphics/RectF;

    move-result-object v7

    invoke-virtual {v3, v7}, Lׅ/at1;->A(Landroid/graphics/RectF;)Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p3}, Lׅ/op0;->Х()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 26
    :goto_0
    invoke-virtual {p3}, Lׅ/op0;->В()F

    move-result v3

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    .line 27
    :goto_1
    iget-boolean v7, v1, Lׅ/lj;->A:Z

    if-eqz v7, :cond_2

    .line 28
    iget-boolean v7, v1, Lׅ/lj;->B:Z

    if-eqz v7, :cond_2

    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 29
    sget-wide v9, Lׅ/op0;->О:D

    sub-double/2addr v7, v9

    .line 30
    iget-object v5, v4, Lׅ/g7;->A:Ljava/lang/Object;

    check-cast v5, Landroid/graphics/drawable/Drawable;

    .line 31
    check-cast v5, Lׅ/lj1;

    .line 32
    iget v5, v5, Lׅ/lj1;->В:F

    float-to-double v9, v5

    mul-double v7, v7, v9

    double-to-float v5, v7

    :cond_2
    sub-float/2addr v3, v5

    float-to-int v3, v3

    .line 33
    iget v5, v6, Landroid/graphics/Rect;->left:I

    add-int/2addr v5, v3

    iget v7, v6, Landroid/graphics/Rect;->top:I

    add-int/2addr v7, v3

    iget v8, v6, Landroid/graphics/Rect;->right:I

    add-int/2addr v8, v3

    iget v6, v6, Landroid/graphics/Rect;->bottom:I

    add-int/2addr v6, v3

    .line 34
    iget-object v3, v1, Lׅ/lj;->x:Landroid/graphics/Rect;

    .line 35
    invoke-virtual {v3, v5, v7, v8, v6}, Landroid/graphics/Rect;->set(IIII)V

    .line 36
    iget-object v3, v4, Lׅ/g7;->X:Ljava/lang/Object;

    check-cast v3, Lׅ/lj;

    .line 37
    iget-boolean v5, v3, Lׅ/lj;->B:Z

    if-nez v5, :cond_3

    .line 38
    invoke-virtual {v4, p1, p1, p1, p1}, Lׅ/g7;->h(IIII)V

    goto :goto_2

    .line 39
    :cond_3
    iget-object v5, v4, Lׅ/g7;->A:Ljava/lang/Object;

    check-cast v5, Landroid/graphics/drawable/Drawable;

    .line 40
    check-cast v5, Lׅ/lj1;

    .line 41
    iget v6, v5, Lׅ/lj1;->х:F

    .line 42
    iget v5, v5, Lׅ/lj1;->В:F

    .line 43
    iget-boolean v3, v3, Lׅ/lj;->A:Z

    .line 44
    invoke-static {v6, v5, v3}, Lׅ/mj1;->В(FFZ)F

    move-result v3

    float-to-double v7, v3

    .line 45
    invoke-static {v7, v8}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v7

    double-to-int v3, v7

    .line 46
    iget-object v7, v4, Lׅ/g7;->X:Ljava/lang/Object;

    check-cast v7, Lׅ/lj;

    .line 47
    iget-boolean v7, v7, Lׅ/lj;->A:Z

    .line 48
    invoke-static {v6, v5, v7}, Lׅ/mj1;->B(FFZ)F

    move-result v5

    float-to-double v5, v5

    .line 49
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v5

    double-to-int v5, v5

    .line 50
    invoke-virtual {v4, v3, v5, v3, v5}, Lׅ/g7;->h(IIII)V

    .line 51
    :goto_2
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const/4 v4, 0x2

    .line 52
    invoke-static {v4, v3, p2}, Lׅ/ww0;->H(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v3

    iput-object v3, p3, Lׅ/op0;->Н:Landroid/content/res/ColorStateList;

    if-nez v3, :cond_4

    const/4 v3, -0x1

    .line 53
    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    iput-object v3, p3, Lׅ/op0;->Н:Landroid/content/res/ColorStateList;

    .line 54
    :cond_4
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v0

    iput v0, p3, Lׅ/op0;->X:I

    .line 55
    invoke-virtual {p2, p1, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, p3, Lׅ/op0;->p:Z

    .line 56
    invoke-virtual {v1, v0}, Landroid/view/View;->setLongClickable(Z)V

    .line 57
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v3, 0x7

    .line 58
    invoke-static {v3, v0, p2}, Lׅ/ww0;->H(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v0

    iput-object v0, p3, Lׅ/op0;->К:Landroid/content/res/ColorStateList;

    .line 59
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v3, 0x4

    .line 60
    invoke-virtual {p2, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v4

    if-eqz v4, :cond_5

    .line 61
    invoke-virtual {p2, v3, p1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    if-eqz v4, :cond_5

    .line 62
    invoke-static {v0, v4}, Lׅ/s21;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_5

    goto :goto_3

    .line 63
    :cond_5
    invoke-virtual {p2, v3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 64
    :goto_3
    iput-object v0, p3, Lׅ/op0;->y:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_7

    .line 65
    invoke-static {v0}, Lׅ/pl2;->L(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p3, Lׅ/op0;->y:Landroid/graphics/drawable/Drawable;

    .line 66
    iget-object v3, p3, Lׅ/op0;->К:Landroid/content/res/ColorStateList;

    .line 67
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 68
    iget-boolean v0, v1, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 69
    iget-object v3, p3, Lׅ/op0;->y:Landroid/graphics/drawable/Drawable;

    if-eqz v3, :cond_7

    if-eqz v0, :cond_6

    const/16 v0, 0xff

    goto :goto_4

    :cond_6
    const/4 v0, 0x0

    .line 70
    :goto_4
    invoke-virtual {v3, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 71
    :cond_7
    iget-object v0, p3, Lׅ/op0;->Р:Landroid/graphics/drawable/LayerDrawable;

    if-eqz v0, :cond_8

    const v3, 0x7f0d063d

    .line 72
    iget-object v4, p3, Lׅ/op0;->y:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, v3, v4}, Landroid/graphics/drawable/LayerDrawable;->setDrawableByLayerId(ILandroid/graphics/drawable/Drawable;)Z

    :cond_8
    const/4 v0, 0x6

    .line 73
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v0

    .line 74
    iput v0, p3, Lׅ/op0;->Х:I

    const/4 v0, 0x5

    .line 75
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v0

    .line 76
    iput v0, p3, Lׅ/op0;->х:I

    .line 77
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/16 v3, 0x8

    .line 78
    invoke-static {v3, v0, p2}, Lׅ/ww0;->H(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v0

    iput-object v0, p3, Lׅ/op0;->у:Landroid/content/res/ColorStateList;

    if-nez v0, :cond_9

    const v0, 0x7f010058

    .line 79
    invoke-static {v1, v0}, Lׅ/tt0;->О(Landroid/view/View;I)I

    move-result v0

    .line 80
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    iput-object v0, p3, Lׅ/op0;->у:Landroid/content/res/ColorStateList;

    .line 81
    :cond_9
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v3, 0x3

    .line 82
    invoke-static {v3, v0, p2}, Lׅ/ww0;->H(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v0

    if-nez v0, :cond_a

    .line 83
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 84
    :cond_a
    iget-object p1, p3, Lׅ/op0;->A:Lׅ/sp0;

    invoke-virtual {p1, v0}, Lׅ/sp0;->у(Landroid/content/res/ColorStateList;)V

    .line 85
    sget-object v0, Lׅ/dj1;->В:[I

    iget-object v0, p3, Lׅ/op0;->H:Landroid/graphics/drawable/RippleDrawable;

    if-eqz v0, :cond_b

    .line 86
    iget-object v3, p3, Lׅ/op0;->у:Landroid/content/res/ColorStateList;

    invoke-virtual {v0, v3}, Landroid/graphics/drawable/RippleDrawable;->setColor(Landroid/content/res/ColorStateList;)V

    .line 87
    :cond_b
    iget-object v0, v1, Lׅ/lj;->K:Lׅ/g7;

    .line 88
    iget-object v0, v0, Lׅ/g7;->X:Ljava/lang/Object;

    check-cast v0, Lׅ/lj;

    .line 89
    invoke-virtual {v0}, Landroid/view/View;->getElevation()F

    move-result v0

    .line 90
    invoke-virtual {v2, v0}, Lׅ/sp0;->y(F)V

    .line 91
    iget v0, p3, Lׅ/op0;->X:I

    int-to-float v0, v0

    iget-object v3, p3, Lׅ/op0;->Н:Landroid/content/res/ColorStateList;

    .line 92
    iget-object v4, p1, Lׅ/sp0;->B:Lׅ/rp0;

    iput v0, v4, Lׅ/rp0;->у:F

    .line 93
    invoke-virtual {p1}, Lׅ/sp0;->invalidateSelf()V

    .line 94
    iget-object v0, p1, Lׅ/sp0;->B:Lׅ/rp0;

    iget-object v4, v0, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    if-eq v4, v3, :cond_c

    .line 95
    iput-object v3, v0, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 96
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object v0

    invoke-virtual {p1, v0}, Lׅ/sp0;->onStateChange([I)Z

    .line 97
    :cond_c
    invoke-virtual {p3, v2}, Lׅ/op0;->A(Landroid/graphics/drawable/Drawable;)Lׅ/np0;

    move-result-object v0

    .line 98
    invoke-super {v1, v0}, Landroid/widget/FrameLayout;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 99
    invoke-virtual {v1}, Landroid/view/View;->isClickable()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {p3}, Lׅ/op0;->А()Landroid/graphics/drawable/LayerDrawable;

    move-result-object p1

    :cond_d
    iput-object p1, p3, Lׅ/op0;->x:Landroid/graphics/drawable/Drawable;

    .line 100
    invoke-virtual {p3, p1}, Lׅ/op0;->A(Landroid/graphics/drawable/Drawable;)Lׅ/np0;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 101
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public final isChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 2
    .line 3
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/op0;

    .line 5
    .line 6
    iget-object v0, v0, Lׅ/op0;->А:Lׅ/sp0;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lׅ/s21;->T(Landroid/view/View;Lׅ/sp0;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/op0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, v0, Lׅ/op0;->p:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/google/android/material/card/MaterialCardView;->p:[I

    .line 16
    .line 17
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lcom/google/android/material/card/MaterialCardView;->О:[I

    .line 25
    .line 26
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 27
    .line 28
    .line 29
    :cond_1
    return-object p1
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.cardview.widget.CardView"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.cardview.widget.CardView"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/op0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, v0, Lׅ/op0;->p:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 28
    .line 29
    .line 30
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final onMeasure(II)V
    .locals 8

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/lj;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/op0;

    .line 13
    .line 14
    iget-object v1, v0, Lׅ/op0;->В:Lcom/google/android/material/card/MaterialCardView;

    .line 15
    .line 16
    iget-object v2, v0, Lׅ/op0;->Р:Landroid/graphics/drawable/LayerDrawable;

    .line 17
    .line 18
    if-eqz v2, :cond_4

    .line 19
    .line 20
    iget v2, v0, Lׅ/op0;->х:I

    .line 21
    .line 22
    sub-int/2addr p1, v2

    .line 23
    iget v3, v0, Lׅ/op0;->Х:I

    .line 24
    .line 25
    sub-int/2addr p1, v3

    .line 26
    sub-int/2addr p2, v2

    .line 27
    sub-int/2addr p2, v3

    .line 28
    iget-boolean v2, v1, Lׅ/lj;->B:Z

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget-object v2, v1, Lׅ/lj;->K:Lׅ/g7;

    .line 33
    .line 34
    iget-object v2, v2, Lׅ/g7;->A:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    check-cast v2, Lׅ/lj1;

    .line 39
    .line 40
    iget v2, v2, Lׅ/lj1;->х:F

    .line 41
    .line 42
    const/high16 v3, 0x3fc00000    # 1.5f

    .line 43
    .line 44
    mul-float v2, v2, v3

    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/op0;->Х()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const/4 v4, 0x0

    .line 51
    if-eqz v3, :cond_0

    .line 52
    .line 53
    invoke-virtual {v0}, Lׅ/op0;->В()F

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const/4 v3, 0x0

    .line 59
    :goto_0
    add-float/2addr v2, v3

    .line 60
    const/high16 v3, 0x40000000    # 2.0f

    .line 61
    .line 62
    mul-float v2, v2, v3

    .line 63
    .line 64
    float-to-double v5, v2

    .line 65
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 66
    .line 67
    .line 68
    move-result-wide v5

    .line 69
    double-to-int v2, v5

    .line 70
    sub-int/2addr p2, v2

    .line 71
    iget-object v2, v0, Lׅ/op0;->В:Lcom/google/android/material/card/MaterialCardView;

    .line 72
    .line 73
    iget-object v2, v2, Lׅ/lj;->K:Lׅ/g7;

    .line 74
    .line 75
    iget-object v2, v2, Lׅ/g7;->A:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 78
    .line 79
    check-cast v2, Lׅ/lj1;

    .line 80
    .line 81
    iget v2, v2, Lׅ/lj1;->х:F

    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/op0;->Х()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_1

    .line 88
    .line 89
    invoke-virtual {v0}, Lׅ/op0;->В()F

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    :cond_1
    add-float/2addr v2, v4

    .line 94
    mul-float v2, v2, v3

    .line 95
    .line 96
    float-to-double v2, v2

    .line 97
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 98
    .line 99
    .line 100
    move-result-wide v2

    .line 101
    double-to-int v2, v2

    .line 102
    sub-int/2addr p1, v2

    .line 103
    :cond_2
    move v7, p2

    .line 104
    iget p2, v0, Lׅ/op0;->х:I

    .line 105
    .line 106
    sget-object v2, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 107
    .line 108
    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    const/4 v2, 0x1

    .line 113
    if-ne v1, v2, :cond_3

    .line 114
    .line 115
    move v6, p1

    .line 116
    move v4, p2

    .line 117
    goto :goto_1

    .line 118
    :cond_3
    move v4, p1

    .line 119
    move v6, p2

    .line 120
    :goto_1
    iget-object v2, v0, Lׅ/op0;->Р:Landroid/graphics/drawable/LayerDrawable;

    .line 121
    .line 122
    const/4 v3, 0x2

    .line 123
    iget v5, v0, Lׅ/op0;->х:I

    .line 124
    .line 125
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/drawable/LayerDrawable;->setLayerInset(IIIII)V

    .line 126
    .line 127
    .line 128
    :cond_4
    return-void
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/card/MaterialCardView;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->P:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/op0;

    .line 6
    .line 7
    iget-boolean v1, v0, Lׅ/op0;->р:Z

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const-string v1, "MaterialCardView"

    .line 12
    .line 13
    const-string v2, "Setting a custom background is not supported."

    .line 14
    .line 15
    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput-boolean v1, v0, Lׅ/op0;->р:Z

    .line 20
    .line 21
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final setChecked(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/card/MaterialCardView;->toggle()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final setClickable(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/op0;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/op0;->X()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final toggle()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/op0;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v1, v0, Lׅ/op0;->p:Z

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    iget-boolean v1, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 16
    .line 17
    xor-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 22
    .line 23
    .line 24
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 25
    .line 26
    const/16 v2, 0x1a

    .line 27
    .line 28
    if-le v1, v2, :cond_0

    .line 29
    .line 30
    iget-object v1, v0, Lׅ/op0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget v2, v1, Landroid/graphics/Rect;->bottom:I

    .line 39
    .line 40
    iget-object v3, v0, Lׅ/op0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 41
    .line 42
    iget v4, v1, Landroid/graphics/Rect;->left:I

    .line 43
    .line 44
    iget v5, v1, Landroid/graphics/Rect;->top:I

    .line 45
    .line 46
    iget v6, v1, Landroid/graphics/Rect;->right:I

    .line 47
    .line 48
    add-int/lit8 v7, v2, -0x1

    .line 49
    .line 50
    invoke-virtual {v3, v4, v5, v6, v7}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 51
    .line 52
    .line 53
    iget-object v3, v0, Lׅ/op0;->H:Landroid/graphics/drawable/RippleDrawable;

    .line 54
    .line 55
    iget v4, v1, Landroid/graphics/Rect;->left:I

    .line 56
    .line 57
    iget v5, v1, Landroid/graphics/Rect;->top:I

    .line 58
    .line 59
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 60
    .line 61
    invoke-virtual {v3, v4, v5, v1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 62
    .line 63
    .line 64
    :cond_0
    iget-boolean v1, p0, Lcom/google/android/material/card/MaterialCardView;->р:Z

    .line 65
    .line 66
    iget-object v0, v0, Lׅ/op0;->y:Landroid/graphics/drawable/Drawable;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    const/16 v1, 0xff

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    const/4 v1, 0x0

    .line 76
    :goto_0
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method public final В(Lׅ/at1;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/android/material/card/MaterialCardView;->Р:Lׅ/op0;

    .line 7
    .line 8
    iget-object v2, v1, Lׅ/op0;->А:Lׅ/sp0;

    .line 9
    .line 10
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lׅ/at1;->A(Landroid/graphics/RectF;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p1}, Lׅ/op0;->х(Lׅ/at1;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
