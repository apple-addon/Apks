.class public Lcom/maxmpz/widget/player/LinearKnob;
.super Lcom/maxmpz/widget/player/KnobLabelAndValue;
.source "_"

# interfaces
.implements Lׅ/hi0;
.implements Lׅ/t62;


# static fields
.field public static final s0:Z

.field public static final t0:Lׅ/у;


# instance fields
.field public final F:Landroid/graphics/drawable/Drawable;

.field public final G:Landroid/graphics/drawable/Drawable;

.field public final I:Lׅ/pz;

.field public J:F

.field public L:F

.field public M:I

.field public N:F

.field public Q:F

.field public R:F

.field public S:I

.field public T:Z

.field public final U:I

.field public final V:I

.field public final W:I

.field public a0:F

.field public b0:F

.field public c0:F

.field public d0:F

.field public e0:Ljava/lang/String;

.field public final f0:Landroid/graphics/Paint;

.field public g0:I

.field public final h0:F

.field public final i0:Lׅ/rm;

.field public final j0:I

.field public final k0:Lׅ/rm;

.field public final l0:I

.field public final m0:Lׅ/g31;

.field public final n0:I

.field public o0:I

.field public p0:Lׅ/К;

.field public q0:Lׅ/u62;

.field public final r0:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/maxmpz/widget/player/RoundKnob;->g0:Z

    .line 2
    .line 3
    sput-boolean v0, Lcom/maxmpz/widget/player/LinearKnob;->s0:Z

    .line 4
    .line 5
    new-instance v0, Lׅ/у;

    .line 6
    .line 7
    const/4 v1, 0x5

    .line 8
    invoke-direct {v0, v1}, Lׅ/у;-><init>(I)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/maxmpz/widget/player/LinearKnob;->t0:Lׅ/у;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/widget/player/LinearKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 8

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    iput v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->S:I

    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->m0:Lׅ/g31;

    const/high16 v2, -0x80000000

    .line 5
    iput v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->o0:I

    .line 6
    sget-object v2, Lׅ/m91;->M:[I

    invoke-virtual {p1, p2, v2, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    .line 7
    invoke-virtual {v2, v0, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    const/4 v4, 0x1

    .line 8
    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v5

    .line 9
    iget-object v6, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    if-eq v6, v5, :cond_7

    if-eqz v6, :cond_1

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v7

    if-eqz v7, :cond_0

    .line 11
    invoke-virtual {v6, v0, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 12
    :cond_0
    invoke-virtual {v6, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 13
    invoke-virtual {p0, v6}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 14
    :cond_1
    iput-object v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    if-eqz v5, :cond_6

    .line 15
    instance-of v6, v5, Landroid/graphics/drawable/RippleDrawable;

    if-eqz v6, :cond_2

    .line 16
    move-object v6, v5

    check-cast v6, Landroid/graphics/drawable/RippleDrawable;

    invoke-static {v6}, Lcom/maxmpz/utils/AUtils;->В(Landroid/graphics/drawable/RippleDrawable;)V

    .line 17
    :cond_2
    invoke-virtual {v5, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 18
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 19
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v6

    if-eqz v6, :cond_3

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 21
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v6

    if-eqz v6, :cond_5

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    move-result v6

    if-nez v6, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    move-result v6

    if-eqz v6, :cond_4

    const/4 v6, 0x1

    goto :goto_0

    :cond_4
    const/4 v6, 0x0

    :goto_0
    invoke-virtual {v5, v6, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 23
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    move-result v5

    if-eqz v5, :cond_6

    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->f()I

    move-result v5

    invoke-virtual {p0, v5}, Lcom/maxmpz/widget/player/LinearKnob;->h(I)V

    .line 25
    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_7
    const/4 v5, 0x4

    .line 26
    invoke-virtual {v2, v5}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v5

    .line 27
    iget-object v6, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    if-eq v5, v6, :cond_d

    if-eqz v6, :cond_9

    .line 28
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v7

    if-eqz v7, :cond_8

    .line 29
    invoke-virtual {v6, v0, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 30
    :cond_8
    invoke-virtual {v6, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 31
    invoke-virtual {p0, v6}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 32
    :cond_9
    iput-object v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    if-eqz v5, :cond_c

    .line 33
    invoke-virtual {v5, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 34
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 35
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v6

    if-eqz v6, :cond_a

    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 37
    :cond_a
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v6

    if-eqz v6, :cond_c

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    move-result v6

    if-nez v6, :cond_b

    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    move-result v6

    if-eqz v6, :cond_b

    const/4 v6, 0x1

    goto :goto_1

    :cond_b
    const/4 v6, 0x0

    :goto_1
    invoke-virtual {v5, v6, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 39
    :cond_c
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_d
    const/4 v5, 0x6

    const/4 v6, 0x0

    .line 40
    invoke-virtual {v2, v5, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    .line 41
    invoke-virtual {p0, v5, v0, v0, v0}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    const/4 v5, 0x7

    .line 42
    invoke-virtual {v2, v5, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->U:I

    const/4 v5, 0x2

    .line 43
    invoke-virtual {v2, v5, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->V:I

    const/4 v5, 0x3

    .line 44
    invoke-virtual {v2, v5, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->W:I

    const/16 v5, 0x8

    .line 45
    invoke-virtual {v2, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->e0:Ljava/lang/String;

    .line 46
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_e

    .line 47
    iput-object v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->e0:Ljava/lang/String;

    .line 48
    iput-boolean v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    :cond_e
    const/16 v1, 0x9

    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 49
    invoke-virtual {v2, v1, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->a0:F

    const/16 v1, 0xa

    .line 50
    invoke-virtual {v2, v1, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->b0:F

    const/16 v1, 0xc

    .line 51
    invoke-virtual {v2, v1, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->d0:F

    const/16 v1, 0xb

    .line 52
    invoke-virtual {v2, v1, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->c0:F

    if-eqz v3, :cond_f

    .line 53
    new-instance v1, Lׅ/pz;

    iget v3, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    invoke-direct {v1, p1, p2, p3, v3}, Lׅ/pz;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    iput-object v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->I:Lׅ/pz;

    .line 54
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/base/NonOverlappingView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 55
    :cond_f
    iget-object p2, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    if-eqz p2, :cond_10

    const/16 p2, 0xd

    .line 56
    invoke-static {p2, p1, v2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object p2

    const/16 p3, 0x13

    .line 57
    invoke-virtual {v2, p3, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/maxmpz/widget/player/LinearKnob;->n0:I

    if-eqz p2, :cond_10

    if-lez p3, :cond_10

    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    invoke-static {p3}, Lׅ/g31;->B(Landroid/content/Context;)Lׅ/g31;

    move-result-object p3

    iput-object p3, p0, Lcom/maxmpz/widget/player/LinearKnob;->m0:Lׅ/g31;

    const/16 p3, 0xe

    .line 59
    invoke-static {p3, p1, v2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object p3

    const/16 v1, 0xf

    .line 60
    invoke-static {v1, p1, v2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v1

    const/16 v3, 0x16

    .line 61
    invoke-virtual {v2, v3, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    iput v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->h0:F

    .line 62
    new-instance v3, Lׅ/rm;

    invoke-direct {v3, p0, p2, p3, v1}, Lׅ/rm;-><init>(Lׅ/n82;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    iput-object v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->i0:Lׅ/rm;

    .line 63
    new-instance p2, Landroid/graphics/Paint;

    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    iput-object p2, p0, Lcom/maxmpz/widget/player/LinearKnob;->f0:Landroid/graphics/Paint;

    .line 64
    invoke-virtual {p2, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    const/high16 p3, -0x10000

    .line 65
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 66
    sget-object p3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const/16 p2, 0x14

    .line 67
    invoke-virtual {v2, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/player/LinearKnob;->l0:I

    .line 68
    sget-boolean p2, Lcom/maxmpz/widget/player/LinearKnob;->s0:Z

    if-eqz p2, :cond_10

    const/16 p2, 0x10

    .line 69
    invoke-static {p2, p1, v2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object p2

    if-eqz p2, :cond_10

    const/16 p3, 0x15

    .line 70
    invoke-virtual {v2, p3, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/maxmpz/widget/player/LinearKnob;->j0:I

    if-lez p3, :cond_10

    const/16 p3, 0x12

    .line 71
    invoke-static {p3, p1, v2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object p3

    const/16 v1, 0x11

    .line 72
    invoke-static {v1, p1, v2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object p1

    .line 73
    new-instance v1, Lׅ/rm;

    invoke-direct {v1, p0, p2, p1, p3}, Lׅ/rm;-><init>(Lׅ/n82;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    iput-object v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->k0:Lׅ/rm;

    :cond_10
    const/16 p1, 0x17

    const/4 p2, -0x1

    .line 74
    invoke-virtual {v2, p1, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->r0:I

    if-ne p1, p2, :cond_11

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 p2, 0x41c00000    # 24.0f

    mul-float p1, p1, p2

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->r0:I

    .line 76
    :cond_11
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 77
    invoke-virtual {p0, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 78
    sget-object p1, Lcom/maxmpz/widget/player/LinearKnob;->t0:Lׅ/у;

    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 79
    invoke-virtual {p0}, Landroid/view/View;->getImportantForAccessibility()I

    move-result p1

    if-nez p1, :cond_12

    .line 80
    invoke-virtual {p0, v4}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 81
    :cond_12
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->m:Z

    .line 82
    iput-object p0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->s:Lׅ/hi0;

    return-void
.end method


# virtual methods
.method public final M0()Lׅ/u62;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->q0:Lׅ/u62;

    .line 2
    .line 3
    return-object v0
.end method

.method public final a(Lׅ/u62;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->q0:Lׅ/u62;

    .line 2
    .line 3
    return-void
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 5

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->k:Z

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->hasWindowFocus()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :goto_0
    iget-object v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    invoke-virtual {v3, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    :cond_1
    iget-object v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    invoke-virtual {v3, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    or-int/2addr v2, v3

    .line 51
    :cond_2
    iget-object v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->i0:Lׅ/rm;

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    iget v4, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 56
    .line 57
    invoke-virtual {v3, v0, v4, v1}, Lׅ/rm;->p([IFZ)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    or-int/2addr v2, v3

    .line 62
    :cond_3
    iget-object v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->k0:Lׅ/rm;

    .line 63
    .line 64
    if-eqz v3, :cond_4

    .line 65
    .line 66
    iget v4, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 67
    .line 68
    invoke-virtual {v3, v0, v4, v1}, Lׅ/rm;->p([IFZ)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    or-int/2addr v2, v0

    .line 73
    :cond_4
    if-eqz v2, :cond_5

    .line 74
    .line 75
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 76
    .line 77
    .line 78
    :cond_5
    return-void
.end method

.method public final f()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->U:I

    .line 5
    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    sub-int/2addr v0, v1

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    sub-int/2addr v0, v1

    .line 22
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->z:I

    .line 23
    .line 24
    sub-int/2addr v0, v1

    .line 25
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->Р:I

    .line 26
    .line 27
    sub-int/2addr v0, v1

    .line 28
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->H:I

    .line 29
    .line 30
    sub-int/2addr v0, v1

    .line 31
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    .line 32
    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    sub-int/2addr v0, v2

    .line 36
    :cond_0
    return v0

    .line 37
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    sub-int/2addr v0, v1

    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    sub-int/2addr v0, v1

    .line 51
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->D:I

    .line 52
    .line 53
    sub-int/2addr v0, v1

    .line 54
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->y:I

    .line 55
    .line 56
    sub-int/2addr v0, v1

    .line 57
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->K:I

    .line 58
    .line 59
    sub-int/2addr v0, v1

    .line 60
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->v:Z

    .line 61
    .line 62
    if-nez v1, :cond_2

    .line 63
    .line 64
    sub-int/2addr v0, v2

    .line 65
    :cond_2
    return v0
.end method

.method public final g(I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/high16 v2, 0x3f800000    # 1.0f

    .line 5
    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 9
    .line 10
    sub-float/2addr v2, v0

    .line 11
    int-to-float p1, p1

    .line 12
    mul-float v2, v2, p1

    .line 13
    .line 14
    float-to-int p1, v2

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    add-int/2addr v0, p1

    .line 20
    iput v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->g0:I

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 28
    .line 29
    sub-float/2addr v2, v1

    .line 30
    int-to-float p1, p1

    .line 31
    mul-float v2, v2, p1

    .line 32
    .line 33
    float-to-int p1, v2

    .line 34
    sub-int/2addr v0, p1

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    sub-int/2addr v0, p1

    .line 40
    iput v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->g0:I

    .line 41
    .line 42
    return-void
.end method

.method public final getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-class v0, Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getValueForDialog(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object p1, v0

    .line 9
    :goto_0
    const-string v1, "%"

    .line 10
    .line 11
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final h(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->V:I

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    :cond_0
    iget v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->W:I

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    :cond_1
    iget v3, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    if-ne v3, v4, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    sub-int/2addr p1, v2

    .line 31
    const/high16 v4, 0x3f800000    # 1.0f

    .line 32
    .line 33
    iget v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 34
    .line 35
    sub-float/2addr v4, v5

    .line 36
    int-to-float p1, p1

    .line 37
    mul-float v4, v4, p1

    .line 38
    .line 39
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    add-int/2addr v4, p1

    .line 48
    sub-int/2addr v3, v1

    .line 49
    div-int/lit8 v3, v3, 0x2

    .line 50
    .line 51
    add-int/2addr v1, v3

    .line 52
    add-int/2addr v2, v4

    .line 53
    invoke-virtual {v0, v3, v4, v1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    sub-int/2addr v3, p1

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    sub-int/2addr v3, v4

    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    iget v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 72
    .line 73
    sub-int/2addr p1, v1

    .line 74
    int-to-float p1, p1

    .line 75
    mul-float v5, v5, p1

    .line 76
    .line 77
    const/high16 p1, 0x3f000000    # 0.5f

    .line 78
    .line 79
    add-float/2addr v5, p1

    .line 80
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    add-int/2addr p1, v3

    .line 85
    sub-int/2addr v4, v2

    .line 86
    div-int/lit8 v4, v4, 0x2

    .line 87
    .line 88
    add-int/2addr v1, p1

    .line 89
    add-int/2addr v2, v4

    .line 90
    invoke-virtual {v0, p1, v4, v1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 91
    .line 92
    .line 93
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    .line 94
    .line 95
    .line 96
    :cond_3
    return-void
.end method

.method public i(FZ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAccessibilityFocused()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x4

    .line 8
    invoke-virtual {p0, p1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final isPressed()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->S:I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-super {p0}, Landroid/view/View;->isPressed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public final j(FFZ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const v1, 0x101009d

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    const v3, 0x101009e

    .line 10
    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    const/4 v5, 0x0

    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    const/4 v6, 0x3

    .line 17
    new-array v6, v6, [I

    .line 18
    .line 19
    const v7, 0x10100a7

    .line 20
    .line 21
    .line 22
    aput v7, v6, v5

    .line 23
    .line 24
    aput v3, v6, v4

    .line 25
    .line 26
    aput v1, v6, v2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-array v6, v2, [I

    .line 30
    .line 31
    aput v3, v6, v5

    .line 32
    .line 33
    aput v1, v6, v4

    .line 34
    .line 35
    :goto_0
    invoke-virtual {v0, v6}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz p3, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 42
    .line 43
    .line 44
    :cond_1
    if-eqz v1, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void
.end method

.method public final jumpDrawablesToCurrentState()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    const/4 v0, 0x1

    .line 19
    iget-object v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->i0:Lׅ/rm;

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {v1, v0, v0}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 24
    .line 25
    .line 26
    :cond_2
    iget-object v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->k0:Lׅ/rm;

    .line 27
    .line 28
    if-eqz v1, :cond_3

    .line 29
    .line 30
    invoke-virtual {v1, v0, v0}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 31
    .line 32
    .line 33
    :cond_3
    return-void
.end method

.method public final k(FIZZ)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    iget-object v5, v0, Lcom/maxmpz/widget/player/LinearKnob;->p0:Lׅ/К;

    .line 12
    .line 13
    iget v6, v0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 14
    .line 15
    cmpl-float v6, v6, v1

    .line 16
    .line 17
    if-nez v6, :cond_0

    .line 18
    .line 19
    iget-object v1, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 20
    .line 21
    if-nez v1, :cond_5

    .line 22
    .line 23
    iget-object v1, v0, Lcom/maxmpz/widget/player/LinearKnob;->e0:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v1, :cond_5

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/LinearKnob;->v()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    const/4 v6, 0x0

    .line 32
    invoke-static {v6, v1}, Ljava/lang/Math;->max(FF)F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/high16 v6, 0x3f800000    # 1.0f

    .line 37
    .line 38
    invoke-static {v6, v1}, Ljava/lang/Math;->min(FF)F

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v6, 0x2

    .line 43
    if-eq v2, v6, :cond_1

    .line 44
    .line 45
    const/4 v6, 0x1

    .line 46
    if-ne v2, v6, :cond_6

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_6

    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_6

    .line 59
    .line 60
    :cond_1
    iget v2, v0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 61
    .line 62
    sub-float/2addr v2, v1

    .line 63
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    float-to-double v6, v2

    .line 68
    const-wide v8, 0x3f50624de0000000L    # 0.0010000000474974513

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    cmpl-double v2, v6, v8

    .line 74
    .line 75
    if-lez v2, :cond_6

    .line 76
    .line 77
    if-nez v5, :cond_3

    .line 78
    .line 79
    new-instance v5, Lׅ/К;

    .line 80
    .line 81
    const/4 v2, 0x5

    .line 82
    invoke-direct {v5, v2, v0}, Lׅ/К;-><init>(ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iput-object v5, v0, Lcom/maxmpz/widget/player/LinearKnob;->p0:Lׅ/К;

    .line 86
    .line 87
    :cond_2
    :goto_0
    move-object v6, v5

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    invoke-virtual {v5}, Lׅ/e5;->A()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_2

    .line 94
    .line 95
    iget-wide v6, v5, Lׅ/e5;->X:D

    .line 96
    .line 97
    float-to-double v10, v1

    .line 98
    sub-double/2addr v6, v10

    .line 99
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(D)D

    .line 100
    .line 101
    .line 102
    move-result-wide v6

    .line 103
    cmpg-double v2, v6, v8

    .line 104
    .line 105
    if-gez v2, :cond_4

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_4
    invoke-virtual {v5}, Lׅ/e5;->B()Lׅ/e5;

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :goto_1
    iput v1, v0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/LinearKnob;->v()V

    .line 115
    .line 116
    .line 117
    iget v2, v0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 118
    .line 119
    float-to-double v11, v2

    .line 120
    float-to-double v13, v1

    .line 121
    const/4 v15, 0x1

    .line 122
    const-wide/16 v16, 0x64

    .line 123
    .line 124
    const-wide/16 v7, 0x1f4

    .line 125
    .line 126
    const/4 v9, 0x1

    .line 127
    const/4 v10, 0x0

    .line 128
    invoke-virtual/range {v6 .. v17}, Lׅ/e5;->Х(JZZDDZJ)Lׅ/e5;

    .line 129
    .line 130
    .line 131
    if-eqz v4, :cond_5

    .line 132
    .line 133
    invoke-virtual {v0, v1, v3}, Lcom/maxmpz/widget/player/LinearKnob;->i(FZ)V

    .line 134
    .line 135
    .line 136
    :cond_5
    :goto_2
    return-void

    .line 137
    :cond_6
    if-eqz v5, :cond_7

    .line 138
    .line 139
    invoke-virtual {v5}, Lׅ/e5;->B()Lׅ/e5;

    .line 140
    .line 141
    .line 142
    :cond_7
    iput v1, v0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 143
    .line 144
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/LinearKnob;->v()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v1, v3, v4}, Lcom/maxmpz/widget/player/LinearKnob;->t(FZZ)V

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public final l(Ljava/lang/String;FFFF)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->e0:Ljava/lang/String;

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iput-object p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->e0:Ljava/lang/String;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    .line 18
    .line 19
    :goto_0
    iput p2, p0, Lcom/maxmpz/widget/player/LinearKnob;->a0:F

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->c0:F

    .line 23
    .line 24
    iput p4, p0, Lcom/maxmpz/widget/player/LinearKnob;->b0:F

    .line 25
    .line 26
    iput p5, p0, Lcom/maxmpz/widget/player/LinearKnob;->d0:F

    .line 27
    .line 28
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->i0:Lׅ/rm;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget v0, v0, Lׅ/rm;->d:I

    .line 17
    .line 18
    iget-object v9, p0, Lcom/maxmpz/widget/player/LinearKnob;->f0:Landroid/graphics/Paint;

    .line 19
    .line 20
    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->k0:Lׅ/rm;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->j0:I

    .line 28
    .line 29
    int-to-float v2, v2

    .line 30
    iget v0, v0, Lׅ/rm;->d:I

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-virtual {v9, v2, v3, v3, v0}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    iget v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->l0:I

    .line 40
    .line 41
    const/high16 v4, 0x40000000    # 2.0f

    .line 42
    .line 43
    iget v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->n0:I

    .line 44
    .line 45
    iget v6, p0, Lcom/maxmpz/widget/player/LinearKnob;->h0:F

    .line 46
    .line 47
    if-ne v0, v2, :cond_1

    .line 48
    .line 49
    iget v0, v1, Landroid/graphics/Rect;->bottom:I

    .line 50
    .line 51
    int-to-float v2, v0

    .line 52
    iget v7, v1, Landroid/graphics/Rect;->top:I

    .line 53
    .line 54
    sub-int/2addr v0, v7

    .line 55
    int-to-float v0, v0

    .line 56
    mul-float v6, v6, v0

    .line 57
    .line 58
    sub-float v6, v2, v6

    .line 59
    .line 60
    iget v0, v1, Landroid/graphics/Rect;->left:I

    .line 61
    .line 62
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 63
    .line 64
    add-int/2addr v0, v1

    .line 65
    sub-int/2addr v0, v5

    .line 66
    int-to-float v0, v0

    .line 67
    div-float/2addr v0, v4

    .line 68
    iget v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->g0:I

    .line 69
    .line 70
    int-to-float v4, v1

    .line 71
    int-to-float v1, v5

    .line 72
    add-float v5, v0, v1

    .line 73
    .line 74
    int-to-float v7, v3

    .line 75
    move v8, v7

    .line 76
    move-object v2, p1

    .line 77
    move v3, v0

    .line 78
    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    move-object v2, p1

    .line 83
    iget p1, v1, Landroid/graphics/Rect;->left:I

    .line 84
    .line 85
    int-to-float v0, p1

    .line 86
    iget v7, v1, Landroid/graphics/Rect;->right:I

    .line 87
    .line 88
    sub-int/2addr v7, p1

    .line 89
    int-to-float p1, v7

    .line 90
    mul-float v6, v6, p1

    .line 91
    .line 92
    add-float/2addr v6, v0

    .line 93
    iget p1, v1, Landroid/graphics/Rect;->top:I

    .line 94
    .line 95
    iget v0, v1, Landroid/graphics/Rect;->bottom:I

    .line 96
    .line 97
    add-int/2addr p1, v0

    .line 98
    sub-int/2addr p1, v5

    .line 99
    int-to-float p1, p1

    .line 100
    div-float v4, p1, v4

    .line 101
    .line 102
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->g0:I

    .line 103
    .line 104
    int-to-float p1, p1

    .line 105
    int-to-float v0, v5

    .line 106
    add-float/2addr v0, v4

    .line 107
    int-to-float v7, v3

    .line 108
    move v8, v7

    .line 109
    move v5, p1

    .line 110
    move v3, v6

    .line 111
    move v6, v0

    .line 112
    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_2
    move-object v2, p1

    .line 117
    :goto_0
    invoke-super {p0, v2}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->onDraw(Landroid/graphics/Canvas;)V

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 121
    .line 122
    if-eqz p1, :cond_3

    .line 123
    .line 124
    invoke-virtual {p1, v2}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 125
    .line 126
    .line 127
    :cond_3
    return-void
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x17

    .line 7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    const-class v0, Landroid/widget/SeekBar;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/16 v0, 0x64

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 22
    .line 23
    .line 24
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 25
    .line 26
    const/high16 v1, 0x42c80000    # 100.0f

    .line 27
    .line 28
    mul-float v0, v0, v1

    .line 29
    .line 30
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setCurrentItemIndex(I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x17

    .line 7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    const-class v1, Landroid/widget/SeekBar;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 20
    .line 21
    const/high16 v2, 0x42c80000    # 100.0f

    .line 22
    .line 23
    mul-float v1, v1, v2

    .line 24
    .line 25
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    int-to-float v1, v1

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-static {v3, v4, v2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;->obtain(IFFF)Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setRangeInfo(Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    iget v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 46
    .line 47
    cmpl-float v2, v1, v4

    .line 48
    .line 49
    if-lez v2, :cond_1

    .line 50
    .line 51
    sget-object v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_FORWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 52
    .line 53
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    const/high16 v2, 0x3f800000    # 1.0f

    .line 57
    .line 58
    cmpg-float v1, v1, v2

    .line 59
    .line 60
    if-gez v1, :cond_2

    .line 61
    .line 62
    sget-object v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_BACKWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 63
    .line 64
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    const/16 v1, 0x18

    .line 68
    .line 69
    if-lt v0, v1, :cond_3

    .line 70
    .line 71
    invoke-static {}, Lׅ/l;->х()Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    return-void
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/n82;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    const/16 v0, 0x3e

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/16 v0, 0x42

    .line 13
    .line 14
    if-eq p1, v0, :cond_2

    .line 15
    .line 16
    const/16 v0, 0xa0

    .line 17
    .line 18
    if-eq p1, v0, :cond_2

    .line 19
    .line 20
    const v0, 0x3ccccccd    # 0.025f

    .line 21
    .line 22
    .line 23
    iget v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 24
    .line 25
    packed-switch p1, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_0
    if-nez v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->isPressed()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 38
    .line 39
    add-float/2addr p1, v0

    .line 40
    invoke-virtual {p0, p1, v1, v1, v1}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 41
    .line 42
    .line 43
    return v1

    .line 44
    :pswitch_1
    if-nez v2, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->isPressed()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 53
    .line 54
    sub-float/2addr p1, v0

    .line 55
    invoke-virtual {p0, p1, v1, v1, v1}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 56
    .line 57
    .line 58
    return v1

    .line 59
    :pswitch_2
    if-ne v2, v1, :cond_1

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->isPressed()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 68
    .line 69
    sub-float/2addr p1, v0

    .line 70
    invoke-virtual {p0, p1, v1, v1, v1}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 71
    .line 72
    .line 73
    return v1

    .line 74
    :pswitch_3
    if-ne v2, v1, :cond_1

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->isPressed()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_1

    .line 81
    .line 82
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 83
    .line 84
    add-float/2addr p1, v0

    .line 85
    invoke-virtual {p0, p1, v1, v1, v1}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 86
    .line 87
    .line 88
    return v1

    .line 89
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    return p1

    .line 94
    :cond_2
    :pswitch_4
    return v1

    .line 95
    :pswitch_data_0
    .packed-switch 0x13
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
    .end packed-switch
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/n82;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    const/16 v0, 0x3e

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/16 v0, 0x42

    .line 13
    .line 14
    if-eq p1, v0, :cond_2

    .line 15
    .line 16
    const/16 v0, 0xa0

    .line 17
    .line 18
    if-eq p1, v0, :cond_2

    .line 19
    .line 20
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 21
    .line 22
    packed-switch p1, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_0
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->isPressed()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :pswitch_1
    if-ne v0, v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->isPressed()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    return p1

    .line 49
    :cond_2
    :pswitch_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->isPressed()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    xor-int/2addr p1, v1

    .line 54
    invoke-super {p0, p1}, Landroid/view/View;->setPressed(Z)V

    .line 55
    .line 56
    .line 57
    iget-object p2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 58
    .line 59
    if-eqz p2, :cond_3

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->o(Z)V

    .line 62
    .line 63
    .line 64
    :cond_3
    :goto_1
    return v1

    .line 65
    :pswitch_data_0
    .packed-switch 0x13
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method

.method public final onMeasure(II)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->D:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->с()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    sget-object v3, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 18
    .line 19
    .line 20
    iget v2, v3, Landroid/graphics/Rect;->left:I

    .line 21
    .line 22
    iget v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->y:I

    .line 23
    .line 24
    add-int/2addr v2, v4

    .line 25
    add-int/2addr v2, v0

    .line 26
    iget v0, v3, Landroid/graphics/Rect;->right:I

    .line 27
    .line 28
    iget v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->K:I

    .line 29
    .line 30
    add-int/2addr v0, v4

    .line 31
    add-int/2addr v0, v2

    .line 32
    iget v2, v3, Landroid/graphics/Rect;->top:I

    .line 33
    .line 34
    iget v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->H:I

    .line 35
    .line 36
    add-int/2addr v2, v4

    .line 37
    add-int/2addr v2, v1

    .line 38
    iget v1, v3, Landroid/graphics/Rect;->bottom:I

    .line 39
    .line 40
    iget v3, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->Р:I

    .line 41
    .line 42
    add-int/2addr v1, v3

    .line 43
    add-int/2addr v1, v2

    .line 44
    :cond_0
    const/4 v2, 0x0

    .line 45
    iget-object v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    sget-object v4, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    iget v6, v4, Landroid/graphics/Rect;->top:I

    .line 59
    .line 60
    add-int/2addr v5, v6

    .line 61
    iget v6, v4, Landroid/graphics/Rect;->bottom:I

    .line 62
    .line 63
    add-int/2addr v5, v6

    .line 64
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    iget v6, v4, Landroid/graphics/Rect;->left:I

    .line 69
    .line 70
    add-int/2addr v3, v6

    .line 71
    iget v4, v4, Landroid/graphics/Rect;->right:I

    .line 72
    .line 73
    add-int/2addr v3, v4

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    const/4 v3, 0x0

    .line 76
    const/4 v5, 0x0

    .line 77
    :goto_0
    iget-object v4, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 78
    .line 79
    if-eqz v4, :cond_4

    .line 80
    .line 81
    sget-object v2, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 82
    .line 83
    invoke-virtual {v4, v2}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 84
    .line 85
    .line 86
    iget v6, p0, Lcom/maxmpz/widget/player/LinearKnob;->V:I

    .line 87
    .line 88
    if-nez v6, :cond_2

    .line 89
    .line 90
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    :cond_2
    iget v7, p0, Lcom/maxmpz/widget/player/LinearKnob;->W:I

    .line 95
    .line 96
    if-nez v7, :cond_3

    .line 97
    .line 98
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    :cond_3
    iget v4, v2, Landroid/graphics/Rect;->left:I

    .line 103
    .line 104
    add-int/2addr v6, v4

    .line 105
    iget v4, v2, Landroid/graphics/Rect;->right:I

    .line 106
    .line 107
    add-int/2addr v4, v6

    .line 108
    iget v6, v2, Landroid/graphics/Rect;->top:I

    .line 109
    .line 110
    add-int/2addr v7, v6

    .line 111
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 112
    .line 113
    add-int/2addr v2, v7

    .line 114
    move v8, v4

    .line 115
    move v4, v2

    .line 116
    move v2, v8

    .line 117
    goto :goto_1

    .line 118
    :cond_4
    const/4 v4, 0x0

    .line 119
    :goto_1
    iget v6, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 120
    .line 121
    const/4 v7, 0x1

    .line 122
    if-ne v6, v7, :cond_6

    .line 123
    .line 124
    if-le v5, v4, :cond_5

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_5
    move v5, v4

    .line 128
    :goto_2
    add-int/2addr v1, v5

    .line 129
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    goto :goto_4

    .line 134
    :cond_6
    if-le v3, v2, :cond_7

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_7
    move v3, v2

    .line 138
    :goto_3
    add-int/2addr v0, v3

    .line 139
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    :goto_4
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    add-int/2addr v3, v2

    .line 152
    add-int/2addr v3, v0

    .line 153
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    add-int/2addr v2, v0

    .line 162
    add-int/2addr v2, v1

    .line 163
    invoke-static {v3, p1}, Landroid/view/View;->resolveSize(II)I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    invoke-static {v2, p2}, Landroid/view/View;->resolveSize(II)I

    .line 168
    .line 169
    .line 170
    move-result p2

    .line 171
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 172
    .line 173
    .line 174
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 8

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->f()I

    .line 5
    .line 6
    .line 7
    move-result p3

    .line 8
    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/LinearKnob;->g(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/LinearKnob;->h(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 15
    .line 16
    .line 17
    move-result p4

    .line 18
    const/4 v0, 0x1

    .line 19
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 20
    .line 21
    iget-object v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    sget-object v3, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 28
    .line 29
    .line 30
    const/high16 v4, 0x3f000000    # 0.5f

    .line 31
    .line 32
    if-ne v1, v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    sub-int/2addr p1, p2

    .line 39
    iget v5, v3, Landroid/graphics/Rect;->left:I

    .line 40
    .line 41
    sub-int/2addr p1, v5

    .line 42
    iget v6, v3, Landroid/graphics/Rect;->right:I

    .line 43
    .line 44
    sub-int/2addr p1, v6

    .line 45
    div-int/lit8 p1, p1, 0x2

    .line 46
    .line 47
    add-int/2addr p1, v5

    .line 48
    iget v5, v3, Landroid/graphics/Rect;->top:I

    .line 49
    .line 50
    add-int/2addr v5, p4

    .line 51
    add-int/2addr p2, p1

    .line 52
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 53
    .line 54
    sub-int v3, p3, v3

    .line 55
    .line 56
    int-to-float v3, v3

    .line 57
    add-float/2addr v3, v4

    .line 58
    float-to-int v3, v3

    .line 59
    invoke-virtual {v2, p1, v5, p2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    sub-int/2addr p2, v5

    .line 68
    iget v6, v3, Landroid/graphics/Rect;->top:I

    .line 69
    .line 70
    sub-int/2addr p2, v6

    .line 71
    iget v7, v3, Landroid/graphics/Rect;->bottom:I

    .line 72
    .line 73
    sub-int/2addr p2, v7

    .line 74
    div-int/lit8 p2, p2, 0x2

    .line 75
    .line 76
    add-int/2addr p2, v6

    .line 77
    int-to-float v6, p3

    .line 78
    add-float/2addr v6, v4

    .line 79
    float-to-int v4, v6

    .line 80
    sub-int v4, p1, v4

    .line 81
    .line 82
    iget v6, v3, Landroid/graphics/Rect;->left:I

    .line 83
    .line 84
    add-int/2addr v4, v6

    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    sub-int/2addr p1, v6

    .line 90
    iget v3, v3, Landroid/graphics/Rect;->right:I

    .line 91
    .line 92
    sub-int/2addr p1, v3

    .line 93
    add-int/2addr v5, p2

    .line 94
    invoke-virtual {v2, v4, p2, p1, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 95
    .line 96
    .line 97
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->I:Lׅ/pz;

    .line 98
    .line 99
    if-eqz p1, :cond_3

    .line 100
    .line 101
    if-ne v1, v0, :cond_2

    .line 102
    .line 103
    iget p2, p0, Lcom/maxmpz/widget/player/LinearKnob;->W:I

    .line 104
    .line 105
    div-int/lit8 p2, p2, 0x2

    .line 106
    .line 107
    add-int/2addr p4, p2

    .line 108
    int-to-float p4, p4

    .line 109
    div-int/lit8 v0, p3, 0x2

    .line 110
    .line 111
    int-to-float v0, v0

    .line 112
    sub-int/2addr p3, p2

    .line 113
    int-to-float p2, p3

    .line 114
    iput p4, p1, Lׅ/pz;->х:F

    .line 115
    .line 116
    iput v0, p1, Lׅ/pz;->Х:F

    .line 117
    .line 118
    iput p2, p1, Lׅ/pz;->X:F

    .line 119
    .line 120
    return-void

    .line 121
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    sub-int/2addr p2, p3

    .line 126
    iget p4, p0, Lcom/maxmpz/widget/player/LinearKnob;->V:I

    .line 127
    .line 128
    div-int/lit8 p4, p4, 0x2

    .line 129
    .line 130
    add-int/2addr p2, p4

    .line 131
    int-to-float p2, p2

    .line 132
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    div-int/lit8 p3, p3, 0x2

    .line 137
    .line 138
    sub-int/2addr v0, p3

    .line 139
    int-to-float p3, v0

    .line 140
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    sub-int/2addr v0, p4

    .line 145
    int-to-float p4, v0

    .line 146
    iput p2, p1, Lׅ/pz;->х:F

    .line 147
    .line 148
    iput p3, p1, Lׅ/pz;->Х:F

    .line 149
    .line 150
    iput p4, p1, Lׅ/pz;->X:F

    .line 151
    .line 152
    :cond_3
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_26

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_d

    .line 13
    .line 14
    :cond_0
    iget-boolean v0, p0, Lׅ/n82;->A:Z

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-ne v0, v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->performClick()Z

    .line 26
    .line 27
    .line 28
    return v1

    .line 29
    :cond_1
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1

    .line 34
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->p0:Lׅ/К;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {v0}, Lׅ/e5;->A()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 45
    .line 46
    .line 47
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 48
    .line 49
    iput v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->v()V

    .line 52
    .line 53
    .line 54
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget-object v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->m0:Lׅ/g31;

    .line 59
    .line 60
    const/4 v4, 0x3

    .line 61
    const/4 v5, 0x2

    .line 62
    iget v6, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 63
    .line 64
    if-eqz v0, :cond_19

    .line 65
    .line 66
    const/4 v7, 0x0

    .line 67
    if-eq v0, v2, :cond_d

    .line 68
    .line 69
    if-eq v0, v5, :cond_5

    .line 70
    .line 71
    if-eq v0, v4, :cond_4

    .line 72
    .line 73
    goto/16 :goto_c

    .line 74
    .line 75
    :cond_4
    const/4 v8, 0x1

    .line 76
    goto :goto_3

    .line 77
    :cond_5
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->S:I

    .line 78
    .line 79
    if-ne v0, v2, :cond_25

    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    invoke-virtual {p0, v0, v3}, Lcom/maxmpz/widget/player/LinearKnob;->drawableHotspotChanged(FF)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 93
    .line 94
    if-nez v0, :cond_6

    .line 95
    .line 96
    goto/16 :goto_c

    .line 97
    .line 98
    :cond_6
    if-ne v6, v2, :cond_8

    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    iget v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->N:F

    .line 105
    .line 106
    sub-float/2addr p1, v3

    .line 107
    iget v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->W:I

    .line 108
    .line 109
    if-nez v3, :cond_7

    .line 110
    .line 111
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    :cond_7
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->f()I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    sub-int/2addr v0, v3

    .line 120
    int-to-float v0, v0

    .line 121
    neg-float p1, p1

    .line 122
    div-float/2addr p1, v0

    .line 123
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->R:F

    .line 124
    .line 125
    add-float/2addr v0, p1

    .line 126
    goto :goto_0

    .line 127
    :cond_8
    iget v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->Q:F

    .line 128
    .line 129
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    sub-float/2addr v3, p1

    .line 134
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->V:I

    .line 135
    .line 136
    if-nez p1, :cond_9

    .line 137
    .line 138
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    :cond_9
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->f()I

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    sub-int/2addr v0, p1

    .line 147
    int-to-float p1, v0

    .line 148
    neg-float v0, v3

    .line 149
    div-float/2addr v0, p1

    .line 150
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->R:F

    .line 151
    .line 152
    add-float/2addr v0, p1

    .line 153
    :goto_0
    cmpg-float p1, v0, v7

    .line 154
    .line 155
    if-lez p1, :cond_b

    .line 156
    .line 157
    const/high16 p1, 0x3f800000    # 1.0f

    .line 158
    .line 159
    cmpl-float p1, v0, p1

    .line 160
    .line 161
    if-ltz p1, :cond_a

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_a
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->T:Z

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_b
    :goto_1
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->T:Z

    .line 168
    .line 169
    if-nez p1, :cond_c

    .line 170
    .line 171
    invoke-static {p0, v2}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 172
    .line 173
    .line 174
    iput-boolean v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->T:Z

    .line 175
    .line 176
    :cond_c
    :goto_2
    invoke-virtual {p0, v0, v1, v2, v2}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 177
    .line 178
    .line 179
    return v2

    .line 180
    :cond_d
    const/4 v8, 0x0

    .line 181
    :goto_3
    iget v9, p0, Lcom/maxmpz/widget/player/LinearKnob;->S:I

    .line 182
    .line 183
    if-ne v9, v2, :cond_f

    .line 184
    .line 185
    invoke-super {p0, v1}, Landroid/view/View;->setPressed(Z)V

    .line 186
    .line 187
    .line 188
    iget-object p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 189
    .line 190
    if-eqz p1, :cond_e

    .line 191
    .line 192
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->o(Z)V

    .line 193
    .line 194
    .line 195
    :cond_e
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 196
    .line 197
    .line 198
    if-eqz v3, :cond_17

    .line 199
    .line 200
    invoke-virtual {v3}, Lׅ/g31;->В()V

    .line 201
    .line 202
    .line 203
    goto/16 :goto_7

    .line 204
    .line 205
    :cond_f
    if-ne v9, v4, :cond_10

    .line 206
    .line 207
    invoke-virtual {p0, v7, v7, v1}, Lcom/maxmpz/widget/player/LinearKnob;->j(FFZ)V

    .line 208
    .line 209
    .line 210
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 211
    .line 212
    .line 213
    goto/16 :goto_7

    .line 214
    .line 215
    :cond_10
    if-ne v9, v5, :cond_17

    .line 216
    .line 217
    if-nez v8, :cond_16

    .line 218
    .line 219
    iget-object v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 220
    .line 221
    if-nez v3, :cond_11

    .line 222
    .line 223
    goto :goto_6

    .line 224
    :cond_11
    invoke-static {p0, v2}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    const v4, 0x3d4ccccd    # 0.05f

    .line 232
    .line 233
    .line 234
    const/high16 v5, 0x41a00000    # 20.0f

    .line 235
    .line 236
    if-ne v6, v2, :cond_13

    .line 237
    .line 238
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    iget v8, v3, Landroid/graphics/Rect;->top:I

    .line 243
    .line 244
    int-to-float v8, v8

    .line 245
    cmpg-float v8, p1, v8

    .line 246
    .line 247
    if-gez v8, :cond_12

    .line 248
    .line 249
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 250
    .line 251
    add-float/2addr p1, v4

    .line 252
    mul-float p1, p1, v5

    .line 253
    .line 254
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    goto :goto_4

    .line 259
    :cond_12
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 260
    .line 261
    int-to-float v3, v3

    .line 262
    cmpl-float p1, p1, v3

    .line 263
    .line 264
    if-lez p1, :cond_15

    .line 265
    .line 266
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 267
    .line 268
    sub-float/2addr p1, v4

    .line 269
    mul-float p1, p1, v5

    .line 270
    .line 271
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 272
    .line 273
    .line 274
    move-result p1

    .line 275
    goto :goto_4

    .line 276
    :cond_13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 277
    .line 278
    .line 279
    move-result p1

    .line 280
    iget v8, v3, Landroid/graphics/Rect;->left:I

    .line 281
    .line 282
    int-to-float v8, v8

    .line 283
    cmpg-float v8, p1, v8

    .line 284
    .line 285
    if-gez v8, :cond_14

    .line 286
    .line 287
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 288
    .line 289
    sub-float/2addr p1, v4

    .line 290
    mul-float p1, p1, v5

    .line 291
    .line 292
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 293
    .line 294
    .line 295
    move-result p1

    .line 296
    :goto_4
    int-to-float p1, p1

    .line 297
    div-float/2addr p1, v5

    .line 298
    goto :goto_5

    .line 299
    :cond_14
    iget v3, v3, Landroid/graphics/Rect;->right:I

    .line 300
    .line 301
    int-to-float v3, v3

    .line 302
    cmpl-float p1, p1, v3

    .line 303
    .line 304
    if-lez p1, :cond_15

    .line 305
    .line 306
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 307
    .line 308
    add-float/2addr p1, v4

    .line 309
    mul-float p1, p1, v5

    .line 310
    .line 311
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 312
    .line 313
    .line 314
    move-result p1

    .line 315
    goto :goto_4

    .line 316
    :cond_15
    const/4 p1, 0x0

    .line 317
    :goto_5
    cmpl-float v3, p1, v7

    .line 318
    .line 319
    if-eqz v3, :cond_16

    .line 320
    .line 321
    invoke-virtual {p0, p1, v2, v2, v2}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 322
    .line 323
    .line 324
    :cond_16
    :goto_6
    iget-object p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 325
    .line 326
    if-eqz p1, :cond_17

    .line 327
    .line 328
    sget-object v3, Landroid/view/View;->ENABLED_STATE_SET:[I

    .line 329
    .line 330
    invoke-virtual {p1, v3}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 331
    .line 332
    .line 333
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 334
    .line 335
    .line 336
    :cond_17
    :goto_7
    iput v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->S:I

    .line 337
    .line 338
    if-ne v0, v2, :cond_25

    .line 339
    .line 340
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    if-ne v6, v2, :cond_18

    .line 345
    .line 346
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 347
    .line 348
    .line 349
    :cond_18
    invoke-interface {p1, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 350
    .line 351
    .line 352
    return v2

    .line 353
    :cond_19
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->u()Z

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    if-eqz v0, :cond_1a

    .line 358
    .line 359
    goto/16 :goto_c

    .line 360
    .line 361
    :cond_1a
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 362
    .line 363
    if-nez v0, :cond_1b

    .line 364
    .line 365
    goto/16 :goto_9

    .line 366
    .line 367
    :cond_1b
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    iget v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->r0:I

    .line 372
    .line 373
    if-ne v6, v2, :cond_1d

    .line 374
    .line 375
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 376
    .line 377
    .line 378
    move-result v7

    .line 379
    float-to-int v7, v7

    .line 380
    iget v8, v0, Landroid/graphics/Rect;->top:I

    .line 381
    .line 382
    if-lt v7, v8, :cond_1c

    .line 383
    .line 384
    iget v8, v0, Landroid/graphics/Rect;->bottom:I

    .line 385
    .line 386
    if-gt v7, v8, :cond_1c

    .line 387
    .line 388
    goto :goto_8

    .line 389
    :cond_1c
    invoke-virtual {v0}, Landroid/graphics/Rect;->centerY()I

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    div-int/2addr v1, v5

    .line 394
    sub-int v8, v0, v1

    .line 395
    .line 396
    if-lt v7, v8, :cond_21

    .line 397
    .line 398
    add-int/2addr v1, v0

    .line 399
    if-gt v7, v1, :cond_21

    .line 400
    .line 401
    goto :goto_8

    .line 402
    :cond_1d
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 403
    .line 404
    .line 405
    move-result v7

    .line 406
    float-to-int v7, v7

    .line 407
    iget v8, v0, Landroid/graphics/Rect;->left:I

    .line 408
    .line 409
    if-gt v8, v7, :cond_1e

    .line 410
    .line 411
    iget v8, v0, Landroid/graphics/Rect;->right:I

    .line 412
    .line 413
    if-lt v8, v7, :cond_1e

    .line 414
    .line 415
    goto :goto_8

    .line 416
    :cond_1e
    invoke-virtual {v0}, Landroid/graphics/Rect;->centerX()I

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    div-int/2addr v1, v5

    .line 421
    sub-int v8, v0, v1

    .line 422
    .line 423
    if-lt v7, v8, :cond_21

    .line 424
    .line 425
    add-int/2addr v1, v0

    .line 426
    if-gt v7, v1, :cond_21

    .line 427
    .line 428
    :goto_8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 433
    .line 434
    .line 435
    move-result v1

    .line 436
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/player/LinearKnob;->drawableHotspotChanged(FF)V

    .line 437
    .line 438
    .line 439
    invoke-super {p0, v2}, Landroid/view/View;->setPressed(Z)V

    .line 440
    .line 441
    .line 442
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 443
    .line 444
    if-eqz v0, :cond_1f

    .line 445
    .line 446
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->o(Z)V

    .line 447
    .line 448
    .line 449
    :cond_1f
    iput v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->S:I

    .line 450
    .line 451
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 452
    .line 453
    .line 454
    move-result v0

    .line 455
    iput v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->N:F

    .line 456
    .line 457
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 458
    .line 459
    .line 460
    move-result p1

    .line 461
    iput p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->Q:F

    .line 462
    .line 463
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 464
    .line 465
    iput p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->R:F

    .line 466
    .line 467
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 468
    .line 469
    .line 470
    if-nez v6, :cond_20

    .line 471
    .line 472
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 473
    .line 474
    .line 475
    move-result-object p1

    .line 476
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 477
    .line 478
    .line 479
    :cond_20
    if-eqz v3, :cond_25

    .line 480
    .line 481
    invoke-virtual {v3}, Lׅ/g31;->А()V

    .line 482
    .line 483
    .line 484
    return v2

    .line 485
    :cond_21
    :goto_9
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 486
    .line 487
    if-nez v0, :cond_22

    .line 488
    .line 489
    goto :goto_b

    .line 490
    :cond_22
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    if-ne v6, v2, :cond_23

    .line 495
    .line 496
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    float-to-int v1, v1

    .line 501
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 502
    .line 503
    if-le v1, v0, :cond_24

    .line 504
    .line 505
    goto :goto_a

    .line 506
    :cond_23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 507
    .line 508
    .line 509
    move-result v1

    .line 510
    float-to-int v1, v1

    .line 511
    iget v0, v0, Landroid/graphics/Rect;->left:I

    .line 512
    .line 513
    if-ge v1, v0, :cond_24

    .line 514
    .line 515
    :goto_a
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 516
    .line 517
    .line 518
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 519
    .line 520
    .line 521
    move-result v0

    .line 522
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 523
    .line 524
    .line 525
    move-result p1

    .line 526
    invoke-virtual {p0, v0, p1, v2}, Lcom/maxmpz/widget/player/LinearKnob;->j(FFZ)V

    .line 527
    .line 528
    .line 529
    iput v4, p0, Lcom/maxmpz/widget/player/LinearKnob;->S:I

    .line 530
    .line 531
    return v2

    .line 532
    :cond_24
    :goto_b
    iput v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->S:I

    .line 533
    .line 534
    iget-object p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 535
    .line 536
    if-eqz p1, :cond_25

    .line 537
    .line 538
    sget-object v0, Landroid/view/View;->PRESSED_ENABLED_STATE_SET:[I

    .line 539
    .line 540
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 541
    .line 542
    .line 543
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 544
    .line 545
    .line 546
    :cond_25
    :goto_c
    return v2

    .line 547
    :cond_26
    :goto_d
    return v1
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    iget-object v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v2, v1, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 18
    .line 19
    .line 20
    :cond_1
    iget-object v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    invoke-virtual {v2, v1, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 25
    .line 26
    .line 27
    :cond_2
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->onVisibilityChanged(Landroid/view/View;I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final performAccessibilityAction(ILandroid/os/Bundle;)Z
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p2, :cond_4

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->u()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/16 p2, 0x1000

    .line 23
    .line 24
    const v1, 0x3d4ccccd    # 0.05f

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    if-eq p1, p2, :cond_3

    .line 29
    .line 30
    const/16 p2, 0x2000

    .line 31
    .line 32
    if-eq p1, p2, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 36
    .line 37
    sub-float/2addr p1, v1

    .line 38
    invoke-virtual {p0, p1, v0, v2, v2}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 39
    .line 40
    .line 41
    return v2

    .line 42
    :cond_3
    iget p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 43
    .line 44
    add-float/2addr p1, v1

    .line 45
    invoke-virtual {p0, p1, v0, v2, v2}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 46
    .line 47
    .line 48
    return v2

    .line 49
    :cond_4
    :goto_0
    return v0
.end method

.method public final q(FFI)V
    .locals 12

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->o0:I

    .line 2
    .line 3
    if-eq v0, p3, :cond_2

    .line 4
    .line 5
    iput p3, p0, Lcom/maxmpz/widget/player/LinearKnob;->o0:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p3, v0, :cond_1

    .line 9
    .line 10
    const/4 p1, 0x2

    .line 11
    if-eq p3, p1, :cond_0

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v0, p0

    .line 19
    invoke-virtual/range {v0 .. v5}, Lcom/maxmpz/widget/player/LinearKnob;->l(Ljava/lang/String;FFFF)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const p2, 0x7f080264

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    const/high16 v10, 0x42c80000    # 100.0f

    .line 35
    .line 36
    const/high16 v11, 0x3f000000    # 0.5f

    .line 37
    .line 38
    const/high16 v8, -0x3d380000    # -100.0f

    .line 39
    .line 40
    const/4 v9, 0x0

    .line 41
    move-object v6, p0

    .line 42
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/widget/player/LinearKnob;->l(Ljava/lang/String;FFFF)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    const/4 v9, 0x0

    .line 47
    const/high16 v11, 0x3f000000    # 0.5f

    .line 48
    .line 49
    const-string v7, "%.1f"

    .line 50
    .line 51
    move-object v6, p0

    .line 52
    move v8, p1

    .line 53
    move v10, p2

    .line 54
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/widget/player/LinearKnob;->l(Ljava/lang/String;FFFF)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void
.end method

.method public final setPressed(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setValueFromDialog(Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    const/16 v0, 0x2c

    .line 8
    .line 9
    const/16 v1, 0x2e

    .line 10
    .line 11
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :try_start_0
    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->a0:F

    .line 20
    .line 21
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 22
    .line 23
    .line 24
    cmpl-float v2, v0, v1

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    iget v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->b0:F

    .line 29
    .line 30
    cmpl-float v3, v2, v1

    .line 31
    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    invoke-static {p1, v0, v2}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->a0:F

    .line 39
    .line 40
    iget v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->b0:F

    .line 41
    .line 42
    iget v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->c0:F

    .line 43
    .line 44
    iget v4, p0, Lcom/maxmpz/widget/player/LinearKnob;->d0:F

    .line 45
    .line 46
    invoke-static {p1, v0, v2, v3, v4}, Lcom/maxmpz/utils/Utils;->Р(FFFFF)F

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    :cond_0
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    const/4 v2, 0x1

    .line 61
    cmpg-float v0, v0, v1

    .line 62
    .line 63
    if-gtz v0, :cond_1

    .line 64
    .line 65
    const/4 v0, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const/4 v0, 0x0

    .line 68
    :goto_0
    if-eqz v0, :cond_2

    .line 69
    .line 70
    invoke-virtual {p0, p1, v2, v2, v2}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    :catch_0
    :cond_2
    return-void
.end method

.method public final t(FZZ)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput p1, p0, Lcom/maxmpz/widget/player/LinearKnob;->J:F

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->f()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/LinearKnob;->g(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/LinearKnob;->h(I)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iget-object v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->i0:Lׅ/rm;

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1, p1, v0}, Lׅ/rm;->р(FZ)V

    .line 36
    .line 37
    .line 38
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->k0:Lׅ/rm;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1, p1, v0}, Lׅ/rm;->р(FZ)V

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 46
    .line 47
    .line 48
    if-eqz p3, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/player/LinearKnob;->i(FZ)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "LinearKnob ix="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->M:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-super {p0}, Landroid/view/View;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public u()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final v()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->e0:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget v1, p0, Lcom/maxmpz/widget/player/LinearKnob;->L:F

    .line 6
    .line 7
    iget v2, p0, Lcom/maxmpz/widget/player/LinearKnob;->b0:F

    .line 8
    .line 9
    const v3, 0x7f7fffff    # Float.MAX_VALUE

    .line 10
    .line 11
    .line 12
    cmpl-float v4, v2, v3

    .line 13
    .line 14
    if-eqz v4, :cond_2

    .line 15
    .line 16
    iget v4, p0, Lcom/maxmpz/widget/player/LinearKnob;->a0:F

    .line 17
    .line 18
    cmpl-float v3, v4, v3

    .line 19
    .line 20
    if-eqz v3, :cond_2

    .line 21
    .line 22
    iget v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->d0:F

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    cmpl-float v5, v3, v5

    .line 26
    .line 27
    if-eqz v5, :cond_1

    .line 28
    .line 29
    iget v5, p0, Lcom/maxmpz/widget/player/LinearKnob;->c0:F

    .line 30
    .line 31
    cmpg-float v6, v5, v2

    .line 32
    .line 33
    if-gez v6, :cond_1

    .line 34
    .line 35
    cmpl-float v6, v5, v4

    .line 36
    .line 37
    if-lez v6, :cond_1

    .line 38
    .line 39
    cmpl-float v6, v1, v3

    .line 40
    .line 41
    if-ltz v6, :cond_0

    .line 42
    .line 43
    sub-float/2addr v1, v3

    .line 44
    div-float/2addr v1, v3

    .line 45
    invoke-static {v2, v5, v1, v5}, Lׅ/hw1;->X(FFFF)F

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    div-float/2addr v1, v3

    .line 51
    invoke-static {v5, v4, v1, v4}, Lׅ/hw1;->X(FFFF)F

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-static {v2, v4, v1, v4}, Lׅ/hw1;->X(FFFF)F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    :cond_2
    :goto_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1, v0}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iput-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/player/LinearKnob;->G:Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    :cond_1
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_2
    const/4 p1, 0x0

    .line 20
    return p1
.end method
