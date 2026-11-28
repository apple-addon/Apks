.class public Lcom/maxmpz/widget/player/RoundKnob;
.super Lׅ/n82;
.source "_"

# interfaces
.implements Lׅ/vq;
.implements Lׅ/hi0;


# static fields
.field public static final g0:Z

.field public static final h0:Lׅ/gj1;


# instance fields
.field public C:D

.field public final D:Landroid/view/animation/DecelerateInterpolator;

.field public final E:Landroid/graphics/Path;

.field public final F:Landroid/graphics/Paint;

.field public G:F

.field public H:F

.field public final I:I

.field public final J:F

.field public final K:Landroid/graphics/drawable/Drawable;

.field public final L:I

.field public M:F

.field public final N:Lׅ/rm;

.field public O:D

.field public final P:F

.field public final Q:Lׅ/rm;

.field public R:Z

.field public S:F

.field public T:F

.field public U:F

.field public V:Z

.field public W:Lׅ/vq;

.field public final a:I

.field public a0:Ljava/text/DecimalFormat;

.field public final b:I

.field public b0:I

.field public final c:I

.field public final c0:F

.field public d:Landroid/view/View;

.field public final d0:I

.field public e:Landroid/view/View;

.field public e0:F

.field public f:Landroid/view/View;

.field public f0:F

.field public g:Landroid/view/View;

.field public h:Lcom/maxmpz/widget/base/FastTextView;

.field public i:Ljava/lang/String;

.field public j:D

.field public k:D

.field public l:D

.field public m:D

.field public n:D

.field public o:Z

.field public p:F

.field public q:F

.field public final r:Landroid/graphics/PointF;

.field public final s:Landroid/graphics/PointF;

.field public t:F

.field public final u:I

.field public final v:F

.field public w:Z

.field public x:Lׅ/hj1;

.field public final y:Landroid/graphics/drawable/Drawable;

.field public z:Lׅ/ij1;

.field public О:F

.field public Р:F

.field public final С:Z

.field public о:D

.field public р:I

.field public final с:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lׅ/p31;->B()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    sput-boolean v0, Lcom/maxmpz/widget/player/RoundKnob;->g0:Z

    .line 17
    .line 18
    new-instance v0, Lׅ/gj1;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/maxmpz/widget/player/RoundKnob;->h0:Lׅ/gj1;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/RoundKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 2
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/RoundKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 9

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/n82;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/high16 v0, 0x41f00000    # 30.0f

    .line 4
    iput v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->p:F

    const/high16 v1, 0x43a50000    # 330.0f

    .line 5
    iput v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->О:F

    .line 6
    new-instance v2, Landroid/graphics/PointF;

    invoke-direct {v2}, Landroid/graphics/PointF;-><init>()V

    iput-object v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->r:Landroid/graphics/PointF;

    .line 7
    new-instance v2, Landroid/graphics/PointF;

    invoke-direct {v2}, Landroid/graphics/PointF;-><init>()V

    iput-object v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->s:Landroid/graphics/PointF;

    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 8
    iput v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->t:F

    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 9
    iput v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->M:F

    .line 10
    iput-object p0, p0, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 11
    sget-object v3, Lׅ/m91;->t0:[I

    invoke-virtual {p1, p2, v3, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 p3, 0x1

    .line 12
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p4

    .line 13
    iget-object v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-eq p4, v3, :cond_7

    if-eqz v3, :cond_1

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v6

    if-eqz v6, :cond_0

    .line 15
    invoke-virtual {v3, v5, v5}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 16
    :cond_0
    invoke-virtual {v3, v4}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 17
    invoke-virtual {p0, v3}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 18
    :cond_1
    iput-object p4, p0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    if-eqz p4, :cond_6

    .line 19
    instance-of v3, p4, Landroid/graphics/drawable/RippleDrawable;

    if-eqz v3, :cond_2

    .line 20
    move-object v3, p4

    check-cast v3, Landroid/graphics/drawable/RippleDrawable;

    invoke-static {v3}, Lcom/maxmpz/utils/AUtils;->В(Landroid/graphics/drawable/RippleDrawable;)V

    .line 21
    :cond_2
    invoke-virtual {p4, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 22
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v3

    if-eqz v3, :cond_3

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v3

    invoke-virtual {p4, v3}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/RoundKnob;->jumpDrawablesToCurrentState()V

    .line 25
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v3

    if-eqz v3, :cond_5

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    move-result v3

    if-nez v3, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    move-result v3

    if-eqz v3, :cond_4

    const/4 v3, 0x1

    goto :goto_0

    :cond_4
    const/4 v3, 0x0

    :goto_0
    invoke-virtual {p4, v3, v5}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 27
    :cond_5
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p4

    iput-object p4, p0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    .line 28
    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_7
    const/4 p4, 0x2

    .line 29
    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p4

    .line 30
    iget-object v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

    if-eq p4, v3, :cond_d

    if-eqz v3, :cond_9

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v6

    if-eqz v6, :cond_8

    .line 32
    invoke-virtual {v3, v5, v5}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 33
    :cond_8
    invoke-virtual {v3, v4}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 34
    invoke-virtual {p0, v3}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 35
    :cond_9
    iput-object p4, p0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

    if-eqz p4, :cond_c

    .line 36
    invoke-virtual {p4, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 37
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v3

    if-eqz v3, :cond_a

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v3

    invoke-virtual {p4, v3}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 39
    :cond_a
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v3

    if-eqz v3, :cond_c

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    move-result v3

    if-nez v3, :cond_b

    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    move-result v3

    if-eqz v3, :cond_b

    const/4 v3, 0x1

    goto :goto_1

    :cond_b
    const/4 v3, 0x0

    :goto_1
    invoke-virtual {p4, v3, v5}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 41
    :cond_c
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_d
    const/4 p4, 0x3

    const/high16 v3, 0x3f800000    # 1.0f

    .line 42
    invoke-virtual {p2, p4, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/player/RoundKnob;->P:F

    const/4 p4, 0x5

    .line 43
    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v4

    const/4 v6, 0x0

    if-eqz v4, :cond_e

    .line 44
    iput-boolean p3, p0, Lcom/maxmpz/widget/player/RoundKnob;->o:Z

    .line 45
    invoke-virtual {p2, p4, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p4

    float-to-double v7, p4

    iput-wide v7, p0, Lcom/maxmpz/widget/player/RoundKnob;->о:D

    :cond_e
    const/16 p4, 0x11

    .line 46
    invoke-virtual {p2, v5, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v4

    iput v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->d0:I

    const/4 v4, 0x4

    .line 47
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    iput-boolean v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->С:Z

    const/4 v4, 0x6

    .line 48
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    iput v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->c:I

    const/4 v4, 0x7

    .line 49
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    iput v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->a:I

    const/16 v4, 0x8

    .line 50
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    iput v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->b:I

    const/16 v4, 0xe

    .line 51
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    iput v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->с:I

    const/16 v4, 0x9

    .line 52
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    const/16 v4, 0xf

    .line 53
    invoke-virtual {p2, v4, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v4

    float-to-double v7, v4

    iput-wide v7, p0, Lcom/maxmpz/widget/player/RoundKnob;->n:D

    const/16 v4, 0xa

    .line 54
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v4

    float-to-double v7, v4

    iput-wide v7, p0, Lcom/maxmpz/widget/player/RoundKnob;->j:D

    const/16 v4, 0xb

    .line 55
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v4

    float-to-double v7, v4

    iput-wide v7, p0, Lcom/maxmpz/widget/player/RoundKnob;->k:D

    const/16 v4, 0xc

    .line 56
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v4

    float-to-double v7, v4

    iput-wide v7, p0, Lcom/maxmpz/widget/player/RoundKnob;->l:D

    const/16 v4, 0xd

    .line 57
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    float-to-double v7, v2

    iput-wide v7, p0, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    const/16 v2, 0x1f

    .line 58
    invoke-virtual {p2, v2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->p:F

    const/16 v0, 0x1e

    .line 59
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->О:F

    const/16 v0, 0x1d

    .line 60
    invoke-virtual {p2, v0, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    iput v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->u:I

    const/16 v0, 0x1c

    .line 61
    invoke-virtual {p2, v0, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->v:F

    const/16 v0, 0x10

    .line 62
    invoke-static {v0, p1, p2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v0

    if-eqz v0, :cond_f

    const/16 v1, 0x13

    .line 63
    invoke-virtual {p2, v1, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v1

    if-lez v1, :cond_10

    const/16 v2, 0x12

    .line 64
    invoke-static {v2, p1, p2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v2

    .line 65
    invoke-static {p4, p1, p2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object p4

    const/16 v3, 0x19

    .line 66
    invoke-virtual {p2, v3, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    iput v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->J:F

    .line 67
    new-instance v3, Lׅ/rm;

    invoke-direct {v3, p0, v0, p4, v2}, Lׅ/rm;-><init>(Lׅ/n82;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    .line 68
    iput-object v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->N:Lׅ/rm;

    .line 69
    new-instance p4, Landroid/graphics/Path;

    invoke-direct {p4}, Landroid/graphics/Path;-><init>()V

    iput-object p4, p0, Lcom/maxmpz/widget/player/RoundKnob;->E:Landroid/graphics/Path;

    .line 70
    new-instance p4, Landroid/graphics/Paint;

    invoke-direct {p4}, Landroid/graphics/Paint;-><init>()V

    .line 71
    iput-object p4, p0, Lcom/maxmpz/widget/player/RoundKnob;->F:Landroid/graphics/Paint;

    .line 72
    invoke-virtual {p4, p3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 73
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p4, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    int-to-float v0, v1

    .line 74
    invoke-virtual {p4, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 75
    sget-object v0, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p4, v0}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    const/16 p4, 0x14

    .line 76
    invoke-virtual {p2, p4, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/player/RoundKnob;->I:I

    .line 77
    sget-boolean p4, Lcom/maxmpz/widget/player/RoundKnob;->g0:Z

    if-eqz p4, :cond_10

    const/16 p4, 0x15

    .line 78
    invoke-static {p4, p1, p2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object p4

    if-eqz p4, :cond_10

    const/16 v0, 0x18

    .line 79
    invoke-virtual {p2, v0, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v0

    iput v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->L:I

    if-lez v0, :cond_10

    const/16 v0, 0x17

    .line 80
    invoke-static {v0, p1, p2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v0

    const/16 v1, 0x16

    .line 81
    invoke-static {v1, p1, p2}, Lׅ/iy1;->Х(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object p1

    .line 82
    new-instance v1, Lׅ/rm;

    invoke-direct {v1, p0, p4, p1, v0}, Lׅ/rm;-><init>(Lׅ/n82;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    iput-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->Q:Lׅ/rm;

    goto :goto_2

    :cond_f
    const/16 p1, 0x1a

    .line 83
    invoke-virtual {p2, p1, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->c0:F

    :cond_10
    :goto_2
    const/16 p1, 0x1b

    const/4 p4, -0x1

    .line 84
    invoke-virtual {p2, p1, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->b0:I

    .line 85
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 86
    invoke-virtual {p0, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 87
    sget-object p1, Lcom/maxmpz/widget/player/RoundKnob;->h0:Lׅ/gj1;

    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 88
    new-instance p1, Landroid/view/animation/DecelerateInterpolator;

    const/high16 p2, 0x40000000    # 2.0f

    invoke-direct {p1, p2}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    iput-object p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->D:Landroid/view/animation/DecelerateInterpolator;

    .line 89
    invoke-virtual {p0}, Landroid/view/View;->getImportantForAccessibility()I

    move-result p1

    if-nez p1, :cond_11

    .line 90
    invoke-virtual {p0, p3}, Landroid/view/View;->setImportantForAccessibility(I)V

    :cond_11
    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    .line 91
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/RoundKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final H(Landroid/content/res/Resources;D)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/maxmpz/widget/player/RoundKnob;->P(D)D

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    iget-object p3, p0, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1, p3}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final P(D)D
    .locals 10

    .line 1
    iget-wide v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->k:D

    .line 2
    .line 3
    const-wide v0, 0x47efffffe0000000L    # 3.4028234663852886E38

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmpg-double v2, v4, v0

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    return-wide p1

    .line 13
    :cond_0
    iget-wide v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->j:D

    .line 14
    .line 15
    cmpg-double v6, v2, v0

    .line 16
    .line 17
    if-nez v6, :cond_1

    .line 18
    .line 19
    return-wide p1

    .line 20
    :cond_1
    iget-wide v6, p0, Lcom/maxmpz/widget/player/RoundKnob;->l:D

    .line 21
    .line 22
    iget-wide v8, p0, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    .line 23
    .line 24
    move-wide v0, p1

    .line 25
    invoke-static/range {v0 .. v9}, Lcom/maxmpz/utils/Utils;->р(DDDDD)D

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    return-wide p1
.end method

.method public final b(DZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->z:Lׅ/ij1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v8, 0x1

    .line 9
    const/4 v9, 0x0

    .line 10
    const/4 v7, 0x1

    .line 11
    move-wide v4, p1

    .line 12
    move-object v1, p0

    .line 13
    move-wide v2, p1

    .line 14
    move v6, p3

    .line 15
    invoke-virtual/range {v1 .. v9}, Lcom/maxmpz/widget/player/RoundKnob;->e(DDZZZZ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final c(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->d:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->f:Landroid/view/View;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->g:Landroid/view/View;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 20
    .line 21
    .line 22
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 27
    .line 28
    .line 29
    :cond_3
    return-void
.end method

.method public final d(DIZZ)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    iget-object v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->z:Lׅ/ij1;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    if-eq v1, v3, :cond_2

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v2}, Lׅ/e5;->B()Lׅ/e5;

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 v7, 0x1

    .line 32
    const/4 v8, 0x0

    .line 33
    move-wide/from16 v3, p1

    .line 34
    .line 35
    move-wide/from16 v1, p1

    .line 36
    .line 37
    move/from16 v5, p4

    .line 38
    .line 39
    move/from16 v6, p5

    .line 40
    .line 41
    invoke-virtual/range {v0 .. v8}, Lcom/maxmpz/widget/player/RoundKnob;->e(DDZZZZ)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    :goto_0
    iget-wide v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->n:D

    .line 46
    .line 47
    const-wide/16 v5, 0x0

    .line 48
    .line 49
    cmpg-double v1, v3, v5

    .line 50
    .line 51
    if-nez v1, :cond_3

    .line 52
    .line 53
    move-wide/from16 v3, p1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    mul-double v3, v3, p1

    .line 57
    .line 58
    invoke-static {v3, v4}, Lkotlin/math/MathKt;->B(D)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    int-to-double v3, v1

    .line 63
    iget-wide v7, v0, Lcom/maxmpz/widget/player/RoundKnob;->n:D

    .line 64
    .line 65
    div-double/2addr v3, v7

    .line 66
    :goto_1
    cmpg-double v1, v3, v5

    .line 67
    .line 68
    if-gez v1, :cond_4

    .line 69
    .line 70
    move-wide/from16 v16, v5

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 74
    .line 75
    cmpl-double v1, v3, v7

    .line 76
    .line 77
    if-lez v1, :cond_5

    .line 78
    .line 79
    move-wide/from16 v16, v7

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    move-wide/from16 v16, v3

    .line 83
    .line 84
    :goto_2
    if-eqz v2, :cond_6

    .line 85
    .line 86
    invoke-virtual {v2}, Lׅ/e5;->A()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_6

    .line 91
    .line 92
    iget-wide v3, v2, Lׅ/e5;->X:D

    .line 93
    .line 94
    cmpg-double v1, v16, v3

    .line 95
    .line 96
    if-nez v1, :cond_6

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_6
    iget-wide v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 100
    .line 101
    sub-double v3, v3, v16

    .line 102
    .line 103
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(D)D

    .line 104
    .line 105
    .line 106
    move-result-wide v3

    .line 107
    cmpg-double v1, v3, v5

    .line 108
    .line 109
    if-nez v1, :cond_7

    .line 110
    .line 111
    :goto_3
    return-void

    .line 112
    :cond_7
    if-eqz v2, :cond_8

    .line 113
    .line 114
    invoke-virtual {v2}, Lׅ/e5;->A()Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_8

    .line 119
    .line 120
    invoke-virtual {v2}, Lׅ/e5;->B()Lׅ/e5;

    .line 121
    .line 122
    .line 123
    :cond_8
    const-wide v5, 0x3f50624dd2f1a9fcL    # 0.001

    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    cmpg-double v1, v3, v5

    .line 129
    .line 130
    if-gtz v1, :cond_a

    .line 131
    .line 132
    if-eqz v2, :cond_9

    .line 133
    .line 134
    invoke-virtual {v2}, Lׅ/e5;->B()Lׅ/e5;

    .line 135
    .line 136
    .line 137
    :cond_9
    const/4 v7, 0x0

    .line 138
    const/4 v8, 0x0

    .line 139
    move-wide/from16 v3, v16

    .line 140
    .line 141
    move/from16 v5, p4

    .line 142
    .line 143
    move/from16 v6, p5

    .line 144
    .line 145
    move-wide/from16 v1, v16

    .line 146
    .line 147
    invoke-virtual/range {v0 .. v8}, Lcom/maxmpz/widget/player/RoundKnob;->e(DDZZZZ)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_a
    move/from16 v5, p4

    .line 152
    .line 153
    move-wide/from16 v7, v16

    .line 154
    .line 155
    const-wide v9, 0x3fa999999999999aL    # 0.05

    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    cmpg-double v1, v3, v9

    .line 161
    .line 162
    if-gtz v1, :cond_b

    .line 163
    .line 164
    const-wide/16 v3, 0x78

    .line 165
    .line 166
    :goto_4
    move-wide v10, v3

    .line 167
    goto :goto_5

    .line 168
    :cond_b
    const-wide/16 v3, 0x190

    .line 169
    .line 170
    goto :goto_4

    .line 171
    :goto_5
    iget-object v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->D:Landroid/view/animation/DecelerateInterpolator;

    .line 172
    .line 173
    if-nez v2, :cond_c

    .line 174
    .line 175
    new-instance v2, Lׅ/ij1;

    .line 176
    .line 177
    invoke-direct {v2, v0}, Lׅ/ij1;-><init>(Lcom/maxmpz/widget/player/RoundKnob;)V

    .line 178
    .line 179
    .line 180
    iput-object v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->z:Lׅ/ij1;

    .line 181
    .line 182
    iput-object v1, v2, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 183
    .line 184
    :goto_6
    move-object v9, v2

    .line 185
    goto :goto_7

    .line 186
    :cond_c
    invoke-virtual {v2}, Lׅ/e5;->A()Z

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    if-eqz v3, :cond_d

    .line 191
    .line 192
    invoke-virtual {v2}, Lׅ/e5;->B()Lׅ/e5;

    .line 193
    .line 194
    .line 195
    goto :goto_6

    .line 196
    :cond_d
    iput-object v1, v2, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 197
    .line 198
    goto :goto_6

    .line 199
    :goto_7
    iget-wide v14, v0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 200
    .line 201
    if-eqz p5, :cond_e

    .line 202
    .line 203
    iput-wide v7, v0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 204
    .line 205
    iput-wide v7, v0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 206
    .line 207
    invoke-virtual {v0, v7, v8, v5}, Lcom/maxmpz/widget/player/RoundKnob;->o(DZ)V

    .line 208
    .line 209
    .line 210
    :cond_e
    iput-boolean v5, v9, Lׅ/ij1;->P:Z

    .line 211
    .line 212
    const/16 v18, 0x0

    .line 213
    .line 214
    const-wide/16 v19, 0x0

    .line 215
    .line 216
    const/4 v12, 0x1

    .line 217
    const/4 v13, 0x0

    .line 218
    move-wide/from16 v16, v7

    .line 219
    .line 220
    invoke-virtual/range {v9 .. v20}, Lׅ/e5;->Х(JZZDDZJ)Lׅ/e5;

    .line 221
    .line 222
    .line 223
    return-void
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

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
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/view/View;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    iget-object v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    iget-object v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {v3, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    or-int/2addr v2, v3

    .line 34
    :cond_1
    iget-boolean v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->V:Z

    .line 35
    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->hasWindowFocus()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    :cond_2
    iget-object v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->N:Lׅ/rm;

    .line 46
    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    iget-wide v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 50
    .line 51
    double-to-float v4, v4

    .line 52
    invoke-virtual {v3, v0, v4, v1}, Lׅ/rm;->p([IFZ)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    or-int/2addr v2, v3

    .line 57
    :cond_3
    iget-object v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->Q:Lׅ/rm;

    .line 58
    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    iget-wide v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 62
    .line 63
    double-to-float v4, v4

    .line 64
    invoke-virtual {v3, v0, v4, v1}, Lׅ/rm;->p([IFZ)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    or-int/2addr v2, v0

    .line 69
    :cond_4
    if-eqz v2, :cond_5

    .line 70
    .line 71
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 72
    .line 73
    .line 74
    :cond_5
    return-void
.end method

.method public final e(DDZZZZ)V
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-eqz p7, :cond_1

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->n:D

    .line 6
    .line 7
    cmpg-double p7, v2, v0

    .line 8
    .line 9
    if-nez p7, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    mul-double p1, p1, v2

    .line 13
    .line 14
    invoke-static {p1, p2}, Lkotlin/math/MathKt;->B(D)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    int-to-double p1, p1

    .line 19
    iget-wide v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->n:D

    .line 20
    .line 21
    div-double/2addr p1, v2

    .line 22
    :cond_1
    :goto_0
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 23
    .line 24
    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->min(DD)D

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(DD)D

    .line 29
    .line 30
    .line 31
    move-result-wide p1

    .line 32
    invoke-static {v2, v3, p3, p4}, Ljava/lang/Math;->min(DD)D

    .line 33
    .line 34
    .line 35
    move-result-wide p3

    .line 36
    invoke-static {v0, v1, p3, p4}, Ljava/lang/Math;->max(DD)D

    .line 37
    .line 38
    .line 39
    move-result-wide p3

    .line 40
    iget-wide v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 41
    .line 42
    cmpg-double p7, v0, p1

    .line 43
    .line 44
    if-nez p7, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    iput-wide p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 48
    .line 49
    iput-wide p3, p0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 50
    .line 51
    invoke-virtual {p0, p8}, Lcom/maxmpz/widget/player/RoundKnob;->h(Z)V

    .line 52
    .line 53
    .line 54
    const/4 p7, 0x0

    .line 55
    iget-object p8, p0, Lcom/maxmpz/widget/player/RoundKnob;->N:Lׅ/rm;

    .line 56
    .line 57
    if-eqz p8, :cond_3

    .line 58
    .line 59
    double-to-float v0, p3

    .line 60
    invoke-virtual {p8, v0, p7}, Lׅ/rm;->р(FZ)V

    .line 61
    .line 62
    .line 63
    :cond_3
    iget-object p8, p0, Lcom/maxmpz/widget/player/RoundKnob;->Q:Lׅ/rm;

    .line 64
    .line 65
    if-eqz p8, :cond_4

    .line 66
    .line 67
    double-to-float p3, p3

    .line 68
    invoke-virtual {p8, p3, p7}, Lׅ/rm;->р(FZ)V

    .line 69
    .line 70
    .line 71
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 72
    .line 73
    .line 74
    if-eqz p6, :cond_5

    .line 75
    .line 76
    invoke-virtual {p0, p1, p2, p5}, Lcom/maxmpz/widget/player/RoundKnob;->o(DZ)V

    .line 77
    .line 78
    .line 79
    :cond_5
    :goto_1
    return-void
.end method

.method public f()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final g(ZZ)V
    .locals 5

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    .line 4
    .line 5
    const-wide v2, 0x47efffffe0000000L    # 3.4028234663852886E38

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    cmpg-double v4, v0, v2

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1, p2, p1}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0, v0, v1, p2, p1}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-object p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->h:Lcom/maxmpz/widget/base/FastTextView;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->h:Lcom/maxmpz/widget/base/FastTextView;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    const/16 p2, 0x8

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public final getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-string v0, "android.widget.SeekBar"

    .line 2
    .line 3
    return-object v0
.end method

.method public final getValueForDialog(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 4
    .line 5
    invoke-interface {p1, v0, v1}, Lׅ/vq;->P(D)D

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-object p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 10
    .line 11
    invoke-interface {p1}, Lׅ/vq;->А()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/math/MathKt;->B(D)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->a0:Ljava/text/DecimalFormat;

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    new-instance p1, Ljava/text/DecimalFormat;

    .line 31
    .line 32
    const-string v2, "#.####"

    .line 33
    .line 34
    invoke-direct {p1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->a0:Ljava/text/DecimalFormat;

    .line 38
    .line 39
    :cond_1
    iget v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->b0:I

    .line 40
    .line 41
    const/4 v3, -0x1

    .line 42
    if-eq v2, v3, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const/4 v2, 0x4

    .line 46
    :goto_0
    invoke-virtual {p1, v2}, Ljava/text/DecimalFormat;->setMaximumFractionDigits(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0, v1}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method

.method public final h(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 4
    .line 5
    invoke-interface {v0, v1, v2, p1}, Lׅ/vq;->Р(DZ)D

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-object p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {p1, v2, v0, v1}, Lׅ/vq;->H(Landroid/content/res/Resources;D)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    instance-of v1, v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v1, p1}, Lcom/maxmpz/widget/base/FastTextView;->J(ILjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    instance-of v1, v0, Landroid/widget/TextView;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    check-cast v0, Landroid/widget/TextView;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    instance-of v1, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    check-cast v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 49
    .line 50
    iput-object p1, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 53
    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method public final i0(IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/v10;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.ExtraStatesView"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lׅ/v10;

    .line 13
    .line 14
    invoke-interface {v0, p1, p2}, Lׅ/v10;->z(IZ)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final jumpDrawablesToCurrentState()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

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
    iget-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->N:Lׅ/rm;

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
    iget-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->Q:Lׅ/rm;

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

.method public o(DZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->x:Lׅ/hj1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0, p1, p2, p3}, Lׅ/hj1;->onValueChanged(Lcom/maxmpz/widget/player/RoundKnob;DZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isAccessibilityFocused()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    const/4 p1, 0x4

    .line 15
    invoke-virtual {p0, p1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    check-cast v0, Landroid/view/ViewGroup;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->d:Landroid/view/View;

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    iget v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->c:I

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iput-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->d:Landroid/view/View;

    .line 28
    .line 29
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->f:Landroid/view/View;

    .line 30
    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    iget v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->a:I

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->f:Landroid/view/View;

    .line 42
    .line 43
    :cond_1
    iget-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->g:Landroid/view/View;

    .line 44
    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    iget v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->b:I

    .line 48
    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iput-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->g:Landroid/view/View;

    .line 56
    .line 57
    :cond_2
    iget-object v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 58
    .line 59
    if-nez v1, :cond_3

    .line 60
    .line 61
    iget v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->с:I

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 70
    .line 71
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/RoundKnob;->c(Z)V

    .line 76
    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/RoundKnob;->h(Z)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 83
    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->V:Z

    .line 87
    .line 88
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->V:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    int-to-float v2, v2

    .line 17
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->G:F

    .line 18
    .line 19
    add-float/2addr v2, v4

    .line 20
    float-to-int v2, v2

    .line 21
    int-to-float v3, v3

    .line 22
    add-float/2addr v3, v4

    .line 23
    float-to-int v3, v3

    .line 24
    int-to-float v2, v2

    .line 25
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 26
    .line 27
    add-float/2addr v2, v4

    .line 28
    int-to-float v3, v3

    .line 29
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->f0:F

    .line 30
    .line 31
    add-float/2addr v3, v4

    .line 32
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 33
    .line 34
    .line 35
    iget-wide v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 36
    .line 37
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->О:F

    .line 38
    .line 39
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->p:F

    .line 40
    .line 41
    sub-float/2addr v4, v5

    .line 42
    float-to-double v6, v4

    .line 43
    mul-double v2, v2, v6

    .line 44
    .line 45
    float-to-double v4, v5

    .line 46
    add-double/2addr v2, v4

    .line 47
    double-to-float v2, v2

    .line 48
    iget-object v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    iget-object v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->E:Landroid/graphics/Path;

    .line 51
    .line 52
    if-eqz v4, :cond_7

    .line 53
    .line 54
    if-eqz v3, :cond_7

    .line 55
    .line 56
    iget-object v11, v0, Lcom/maxmpz/widget/player/RoundKnob;->F:Landroid/graphics/Paint;

    .line 57
    .line 58
    if-eqz v11, :cond_7

    .line 59
    .line 60
    iget-object v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->N:Lׅ/rm;

    .line 61
    .line 62
    if-eqz v5, :cond_7

    .line 63
    .line 64
    iget v5, v5, Lׅ/rm;->d:I

    .line 65
    .line 66
    invoke-virtual {v11, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 67
    .line 68
    .line 69
    const/4 v12, 0x0

    .line 70
    iget-object v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->Q:Lׅ/rm;

    .line 71
    .line 72
    if-eqz v5, :cond_0

    .line 73
    .line 74
    iget v6, v0, Lcom/maxmpz/widget/player/RoundKnob;->L:I

    .line 75
    .line 76
    int-to-float v6, v6

    .line 77
    iget v5, v5, Lׅ/rm;->d:I

    .line 78
    .line 79
    invoke-virtual {v11, v6, v12, v12, v5}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 80
    .line 81
    .line 82
    :cond_0
    iget-wide v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 83
    .line 84
    iget v13, v0, Lcom/maxmpz/widget/player/RoundKnob;->J:F

    .line 85
    .line 86
    float-to-double v7, v13

    .line 87
    sub-double/2addr v5, v7

    .line 88
    double-to-float v5, v5

    .line 89
    iget v6, v0, Lcom/maxmpz/widget/player/RoundKnob;->О:F

    .line 90
    .line 91
    iget v7, v0, Lcom/maxmpz/widget/player/RoundKnob;->p:F

    .line 92
    .line 93
    sub-float/2addr v6, v7

    .line 94
    mul-float v14, v6, v5

    .line 95
    .line 96
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->M:F

    .line 97
    .line 98
    cmpg-float v5, v5, v14

    .line 99
    .line 100
    if-nez v5, :cond_1

    .line 101
    .line 102
    goto/16 :goto_4

    .line 103
    .line 104
    :cond_1
    iput v14, v0, Lcom/maxmpz/widget/player/RoundKnob;->M:F

    .line 105
    .line 106
    invoke-virtual {v4}, Landroid/graphics/Path;->rewind()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 110
    .line 111
    .line 112
    move-result-object v15

    .line 113
    invoke-virtual {v11}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    const/4 v6, 0x2

    .line 118
    int-to-float v6, v6

    .line 119
    div-float v16, v5, v6

    .line 120
    .line 121
    invoke-static {v14}, Ljava/lang/Math;->abs(F)F

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    const/high16 v17, 0x43b40000    # 360.0f

    .line 126
    .line 127
    div-float v5, v5, v17

    .line 128
    .line 129
    float-to-double v5, v5

    .line 130
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 131
    .line 132
    .line 133
    move-result-wide v5

    .line 134
    double-to-float v5, v5

    .line 135
    float-to-int v5, v5

    .line 136
    const/4 v6, 0x0

    .line 137
    const/16 v18, 0x0

    .line 138
    .line 139
    :goto_0
    if-ge v6, v5, :cond_6

    .line 140
    .line 141
    iget v7, v0, Lcom/maxmpz/widget/player/RoundKnob;->p:F

    .line 142
    .line 143
    const/16 v8, 0x5a

    .line 144
    .line 145
    int-to-float v8, v8

    .line 146
    add-float/2addr v8, v7

    .line 147
    iget v9, v0, Lcom/maxmpz/widget/player/RoundKnob;->О:F

    .line 148
    .line 149
    invoke-static {v9, v7, v13, v8}, Lׅ/hw1;->X(FFFF)F

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    int-to-float v8, v6

    .line 154
    mul-float v8, v8, v17

    .line 155
    .line 156
    sub-float v8, v14, v8

    .line 157
    .line 158
    const v9, 0x43b3ffdf    # 359.999f

    .line 159
    .line 160
    .line 161
    invoke-static {v9, v8}, Ljava/lang/Math;->min(FF)F

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    iget v10, v0, Lcom/maxmpz/widget/player/RoundKnob;->I:I

    .line 166
    .line 167
    cmpg-float v9, v8, v9

    .line 168
    .line 169
    if-gez v9, :cond_5

    .line 170
    .line 171
    iget v9, v15, Landroid/graphics/Rect;->right:I

    .line 172
    .line 173
    const/16 v19, 0x0

    .line 174
    .line 175
    iget v12, v15, Landroid/graphics/Rect;->left:I

    .line 176
    .line 177
    sub-int/2addr v9, v12

    .line 178
    int-to-float v9, v9

    .line 179
    const/high16 v12, 0x40000000    # 2.0f

    .line 180
    .line 181
    div-float/2addr v9, v12

    .line 182
    add-float v9, v9, v16

    .line 183
    .line 184
    const/high16 v20, 0x40000000    # 2.0f

    .line 185
    .line 186
    int-to-float v12, v10

    .line 187
    add-float/2addr v9, v12

    .line 188
    const/high16 v12, 0x43340000    # 180.0f

    .line 189
    .line 190
    mul-float v12, v12, v16

    .line 191
    .line 192
    const v21, 0x40490fdb    # (float)Math.PI

    .line 193
    .line 194
    .line 195
    mul-float v9, v9, v21

    .line 196
    .line 197
    div-float/2addr v12, v9

    .line 198
    cmpl-float v9, v8, v19

    .line 199
    .line 200
    if-lez v9, :cond_3

    .line 201
    .line 202
    add-float/2addr v7, v12

    .line 203
    const/high16 v9, 0x41700000    # 15.0f

    .line 204
    .line 205
    cmpg-float v21, v8, v9

    .line 206
    .line 207
    if-gez v21, :cond_2

    .line 208
    .line 209
    mul-float v12, v12, v20

    .line 210
    .line 211
    mul-float v12, v12, v8

    .line 212
    .line 213
    div-float/2addr v12, v9

    .line 214
    :goto_1
    sub-float/2addr v8, v12

    .line 215
    :goto_2
    move v9, v7

    .line 216
    goto :goto_3

    .line 217
    :cond_2
    mul-float v12, v12, v20

    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_3
    sub-float/2addr v7, v12

    .line 221
    const/high16 v9, -0x3e900000    # -15.0f

    .line 222
    .line 223
    cmpl-float v21, v8, v9

    .line 224
    .line 225
    if-lez v21, :cond_4

    .line 226
    .line 227
    mul-float v12, v12, v20

    .line 228
    .line 229
    div-float v9, v8, v9

    .line 230
    .line 231
    mul-float v9, v9, v12

    .line 232
    .line 233
    add-float/2addr v8, v9

    .line 234
    goto :goto_2

    .line 235
    :cond_4
    mul-float v12, v12, v20

    .line 236
    .line 237
    add-float/2addr v8, v12

    .line 238
    goto :goto_2

    .line 239
    :cond_5
    const/16 v19, 0x0

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :goto_3
    iget v7, v15, Landroid/graphics/Rect;->left:I

    .line 243
    .line 244
    int-to-float v7, v7

    .line 245
    sub-float v7, v7, v16

    .line 246
    .line 247
    int-to-float v12, v10

    .line 248
    sub-float/2addr v7, v12

    .line 249
    sub-float v7, v7, v18

    .line 250
    .line 251
    iget v12, v15, Landroid/graphics/Rect;->top:I

    .line 252
    .line 253
    int-to-float v12, v12

    .line 254
    sub-float v12, v12, v16

    .line 255
    .line 256
    move-object/from16 v20, v4

    .line 257
    .line 258
    int-to-float v4, v10

    .line 259
    sub-float/2addr v12, v4

    .line 260
    sub-float v12, v12, v18

    .line 261
    .line 262
    iget v4, v15, Landroid/graphics/Rect;->right:I

    .line 263
    .line 264
    int-to-float v4, v4

    .line 265
    add-float v4, v4, v16

    .line 266
    .line 267
    move/from16 v21, v4

    .line 268
    .line 269
    int-to-float v4, v10

    .line 270
    add-float v4, v21, v4

    .line 271
    .line 272
    add-float v4, v4, v18

    .line 273
    .line 274
    move/from16 v21, v4

    .line 275
    .line 276
    iget v4, v15, Landroid/graphics/Rect;->bottom:I

    .line 277
    .line 278
    int-to-float v4, v4

    .line 279
    add-float v4, v4, v16

    .line 280
    .line 281
    move/from16 v22, v4

    .line 282
    .line 283
    int-to-float v4, v10

    .line 284
    add-float v4, v22, v4

    .line 285
    .line 286
    add-float v4, v4, v18

    .line 287
    .line 288
    move/from16 v23, v8

    .line 289
    .line 290
    move v8, v4

    .line 291
    move-object/from16 v4, v20

    .line 292
    .line 293
    move/from16 v20, v6

    .line 294
    .line 295
    move v6, v12

    .line 296
    move v12, v10

    .line 297
    move/from16 v10, v23

    .line 298
    .line 299
    move/from16 v23, v21

    .line 300
    .line 301
    move/from16 v21, v5

    .line 302
    .line 303
    move v5, v7

    .line 304
    move/from16 v7, v23

    .line 305
    .line 306
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->addArc(FFFFFF)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v11}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 310
    .line 311
    .line 312
    move-result v5

    .line 313
    int-to-float v6, v12

    .line 314
    add-float/2addr v5, v6

    .line 315
    add-float v18, v5, v18

    .line 316
    .line 317
    add-int/lit8 v6, v20, 0x1

    .line 318
    .line 319
    move/from16 v5, v21

    .line 320
    .line 321
    const/4 v12, 0x0

    .line 322
    goto/16 :goto_0

    .line 323
    .line 324
    :cond_6
    :goto_4
    invoke-virtual {v1, v4, v11}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 325
    .line 326
    .line 327
    :cond_7
    if-eqz v3, :cond_9

    .line 328
    .line 329
    iget-boolean v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->С:Z

    .line 330
    .line 331
    if-eqz v4, :cond_8

    .line 332
    .line 333
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 334
    .line 335
    .line 336
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->p:F

    .line 337
    .line 338
    sub-float v4, v2, v4

    .line 339
    .line 340
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->H:F

    .line 341
    .line 342
    iget v6, v0, Lcom/maxmpz/widget/player/RoundKnob;->Р:F

    .line 343
    .line 344
    invoke-virtual {v1, v4, v5, v6}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v3, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 351
    .line 352
    .line 353
    goto :goto_5

    .line 354
    :cond_8
    invoke-virtual {v3, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 355
    .line 356
    .line 357
    :cond_9
    :goto_5
    iget-object v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

    .line 358
    .line 359
    if-eqz v3, :cond_a

    .line 360
    .line 361
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->H:F

    .line 362
    .line 363
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->Р:F

    .line 364
    .line 365
    invoke-virtual {v1, v2, v4, v5}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v3, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 369
    .line 370
    .line 371
    :cond_a
    return-void
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 4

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
    const-string v0, "android.widget.SeekBar"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/16 v0, 0x64

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 18
    .line 19
    .line 20
    iget-wide v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 21
    .line 22
    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    .line 23
    .line 24
    mul-double v0, v0, v2

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/math/MathKt;->B(D)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setCurrentItemIndex(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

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
    const-string v1, "android.widget.SeekBar"

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/16 v1, 0x1e

    .line 16
    .line 17
    const/high16 v2, 0x42c80000    # 100.0f

    .line 18
    .line 19
    if-lt v0, v1, :cond_1

    .line 20
    .line 21
    new-instance v1, Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    .line 22
    .line 23
    iget-wide v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 24
    .line 25
    float-to-double v1, v2

    .line 26
    mul-double v3, v3, v1

    .line 27
    .line 28
    invoke-static {v3, v4}, Lkotlin/math/MathKt;->B(D)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    int-to-float v1, v1

    .line 33
    invoke-static {v1}, Lׅ/fj1;->В(F)Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-wide v3, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 39
    .line 40
    float-to-double v5, v2

    .line 41
    mul-double v3, v3, v5

    .line 42
    .line 43
    invoke-static {v3, v4}, Lkotlin/math/MathKt;->B(D)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    int-to-float v1, v1

    .line 48
    const/4 v3, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-static {v3, v4, v2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;->obtain(IFFF)Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :goto_0
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setRangeInfo(Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    iget-wide v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 64
    .line 65
    const-wide/16 v3, 0x0

    .line 66
    .line 67
    cmpl-double v5, v1, v3

    .line 68
    .line 69
    if-lez v5, :cond_2

    .line 70
    .line 71
    sget-object v3, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_FORWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 72
    .line 73
    invoke-virtual {p1, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 77
    .line 78
    cmpg-double v5, v1, v3

    .line 79
    .line 80
    if-gez v5, :cond_3

    .line 81
    .line 82
    sget-object v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_BACKWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 83
    .line 84
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    const/16 v1, 0x18

    .line 88
    .line 89
    if-lt v0, v1, :cond_4

    .line 90
    .line 91
    invoke-static {}, Lׅ/l;->х()Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    return-void
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/n82;->A:Z

    .line 2
    .line 3
    if-nez v0, :cond_5

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/16 v0, 0x13

    .line 13
    .line 14
    const-wide v1, 0x3f847ae147ae147bL    # 0.01

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    if-eq p1, v0, :cond_3

    .line 21
    .line 22
    const/16 v0, 0x14

    .line 23
    .line 24
    if-eq p1, v0, :cond_2

    .line 25
    .line 26
    const/16 v0, 0x17

    .line 27
    .line 28
    if-eq p1, v0, :cond_1

    .line 29
    .line 30
    const/16 v0, 0x3e

    .line 31
    .line 32
    if-eq p1, v0, :cond_1

    .line 33
    .line 34
    const/16 v0, 0x42

    .line 35
    .line 36
    if-eq p1, v0, :cond_1

    .line 37
    .line 38
    const/16 v0, 0xa0

    .line 39
    .line 40
    if-eq p1, v0, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return v3

    .line 44
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    iget-wide p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 51
    .line 52
    sub-double/2addr p1, v1

    .line 53
    invoke-virtual {p0, p1, p2, v3}, Lcom/maxmpz/widget/player/RoundKnob;->b(DZ)V

    .line 54
    .line 55
    .line 56
    return v3

    .line 57
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    iget-wide p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 64
    .line 65
    add-double/2addr p1, v1

    .line 66
    invoke-virtual {p0, p1, p2, v3}, Lcom/maxmpz/widget/player/RoundKnob;->b(DZ)V

    .line 67
    .line 68
    .line 69
    return v3

    .line 70
    :cond_4
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    return p1

    .line 75
    :cond_5
    :goto_1
    const/4 p1, 0x0

    .line 76
    return p1
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/n82;->A:Z

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/16 v0, 0x13

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/16 v0, 0x14

    .line 18
    .line 19
    if-eq p1, v0, :cond_2

    .line 20
    .line 21
    const/16 v0, 0x17

    .line 22
    .line 23
    if-eq p1, v0, :cond_1

    .line 24
    .line 25
    const/16 v0, 0x3e

    .line 26
    .line 27
    if-eq p1, v0, :cond_1

    .line 28
    .line 29
    const/16 v0, 0x42

    .line 30
    .line 31
    if-eq p1, v0, :cond_1

    .line 32
    .line 33
    const/16 v0, 0xa0

    .line 34
    .line 35
    if-eq p1, v0, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    xor-int/2addr p1, v1

    .line 43
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/RoundKnob;->setPressed(Z)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    return v1

    .line 57
    :cond_3
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    return p1

    .line 62
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 63
    return p1
.end method

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    int-to-double v1, v1

    .line 10
    int-to-double v3, v0

    .line 11
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(DD)D

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    double-to-int v0, v0

    .line 16
    invoke-static {v0, p1}, Landroid/view/View;->resolveSize(II)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-static {v0, p2}, Landroid/view/View;->resolveSize(II)I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    add-int/2addr v3, v1

    .line 19
    sub-int v3, p1, v3

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    add-int/2addr v4, v2

    .line 26
    sub-int v4, p2, v4

    .line 27
    .line 28
    iget-object v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->F:Landroid/graphics/Paint;

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    iget v6, v0, Lcom/maxmpz/widget/player/RoundKnob;->О:F

    .line 33
    .line 34
    iget v7, v0, Lcom/maxmpz/widget/player/RoundKnob;->p:F

    .line 35
    .line 36
    sub-float/2addr v6, v7

    .line 37
    const/high16 v7, 0x43b40000    # 360.0f

    .line 38
    .line 39
    div-float/2addr v6, v7

    .line 40
    float-to-double v6, v6

    .line 41
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide v6

    .line 45
    double-to-float v6, v6

    .line 46
    invoke-virtual {v5}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    iget v7, v0, Lcom/maxmpz/widget/player/RoundKnob;->I:I

    .line 51
    .line 52
    int-to-float v7, v7

    .line 53
    add-float/2addr v5, v7

    .line 54
    mul-float v5, v5, v6

    .line 55
    .line 56
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->G:F

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->c0:F

    .line 60
    .line 61
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->G:F

    .line 62
    .line 63
    :goto_0
    int-to-float v3, v3

    .line 64
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->G:F

    .line 65
    .line 66
    const/4 v6, 0x2

    .line 67
    int-to-float v7, v6

    .line 68
    mul-float v8, v5, v7

    .line 69
    .line 70
    sub-float/2addr v3, v8

    .line 71
    float-to-int v3, v3

    .line 72
    int-to-float v4, v4

    .line 73
    mul-float v5, v5, v7

    .line 74
    .line 75
    sub-float/2addr v4, v5

    .line 76
    float-to-int v4, v4

    .line 77
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 78
    .line 79
    .line 80
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->M:F

    .line 81
    .line 82
    int-to-float v5, v3

    .line 83
    const/high16 v7, 0x40000000    # 2.0f

    .line 84
    .line 85
    div-float v8, v5, v7

    .line 86
    .line 87
    iput v8, v0, Lcom/maxmpz/widget/player/RoundKnob;->H:F

    .line 88
    .line 89
    int-to-float v9, v4

    .line 90
    div-float v10, v9, v7

    .line 91
    .line 92
    iput v10, v0, Lcom/maxmpz/widget/player/RoundKnob;->Р:F

    .line 93
    .line 94
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object v11

    .line 98
    invoke-virtual {v11}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 99
    .line 100
    .line 101
    move-result-object v11

    .line 102
    iget v11, v11, Landroid/util/DisplayMetrics;->density:F

    .line 103
    .line 104
    const-wide v12, 0x3f847ae147ae147bL    # 0.01

    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    int-to-double v14, v3

    .line 110
    mul-double v14, v14, v12

    .line 111
    .line 112
    float-to-double v11, v11

    .line 113
    mul-double v14, v14, v11

    .line 114
    .line 115
    const/high16 v11, 0x3f000000    # 0.5f

    .line 116
    .line 117
    float-to-double v11, v11

    .line 118
    add-double/2addr v14, v11

    .line 119
    double-to-int v11, v14

    .line 120
    iput v11, v0, Lcom/maxmpz/widget/player/RoundKnob;->р:I

    .line 121
    .line 122
    const-wide/high16 v11, 0x3ff0000000000000L    # 1.0

    .line 123
    .line 124
    iget-object v13, v0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    .line 125
    .line 126
    if-eqz v13, :cond_2

    .line 127
    .line 128
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    int-to-float v8, v8

    .line 133
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    int-to-float v10, v10

    .line 138
    div-float/2addr v8, v10

    .line 139
    const/4 v10, 0x0

    .line 140
    if-le v3, v4, :cond_1

    .line 141
    .line 142
    mul-float v9, v9, v8

    .line 143
    .line 144
    float-to-int v5, v9

    .line 145
    sub-int v8, v3, v5

    .line 146
    .line 147
    div-int/2addr v8, v6

    .line 148
    move v10, v8

    .line 149
    const/4 v9, 0x0

    .line 150
    move v8, v4

    .line 151
    goto :goto_1

    .line 152
    :cond_1
    div-float/2addr v5, v8

    .line 153
    float-to-int v5, v5

    .line 154
    sub-int v8, v4, v5

    .line 155
    .line 156
    div-int/2addr v8, v6

    .line 157
    move v9, v8

    .line 158
    move v8, v5

    .line 159
    move v5, v3

    .line 160
    :goto_1
    sget-object v14, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 161
    .line 162
    add-int/2addr v5, v10

    .line 163
    add-int/2addr v8, v9

    .line 164
    invoke-virtual {v14, v10, v9, v5, v8}, Landroid/graphics/Rect;->set(IIII)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v13, v14}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v14}, Landroid/graphics/Rect;->exactCenterX()F

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 175
    .line 176
    invoke-virtual {v14}, Landroid/graphics/Rect;->exactCenterY()F

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 181
    .line 182
    invoke-virtual {v14}, Landroid/graphics/Rect;->width()I

    .line 183
    .line 184
    .line 185
    move-result v5

    .line 186
    int-to-double v8, v5

    .line 187
    invoke-virtual {v14}, Landroid/graphics/Rect;->height()I

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    const/16 p1, 0x2

    .line 192
    .line 193
    const/high16 p2, 0x40000000    # 2.0f

    .line 194
    .line 195
    int-to-double v6, v5

    .line 196
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->max(DD)D

    .line 197
    .line 198
    .line 199
    move-result-wide v5

    .line 200
    double-to-float v5, v5

    .line 201
    div-float v5, v5, p2

    .line 202
    .line 203
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->U:F

    .line 204
    .line 205
    float-to-double v5, v5

    .line 206
    invoke-static {v11, v12, v5, v6}, Ljava/lang/Math;->max(DD)D

    .line 207
    .line 208
    .line 209
    move-result-wide v5

    .line 210
    double-to-float v5, v5

    .line 211
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->U:F

    .line 212
    .line 213
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 214
    .line 215
    int-to-float v1, v1

    .line 216
    iget v6, v0, Lcom/maxmpz/widget/player/RoundKnob;->G:F

    .line 217
    .line 218
    add-float/2addr v1, v6

    .line 219
    add-float/2addr v1, v5

    .line 220
    iput v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 221
    .line 222
    iget v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 223
    .line 224
    int-to-float v2, v2

    .line 225
    add-float/2addr v2, v6

    .line 226
    add-float/2addr v2, v1

    .line 227
    iput v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 228
    .line 229
    iget-object v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

    .line 230
    .line 231
    if-eqz v1, :cond_3

    .line 232
    .line 233
    sget-object v2, Lׅ/kx1;->B:Landroid/graphics/Rect;

    .line 234
    .line 235
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    int-to-float v5, v5

    .line 243
    iget v6, v0, Lcom/maxmpz/widget/player/RoundKnob;->P:F

    .line 244
    .line 245
    mul-float v5, v5, v6

    .line 246
    .line 247
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 248
    .line 249
    .line 250
    move-result v7

    .line 251
    int-to-float v7, v7

    .line 252
    mul-float v7, v7, v6

    .line 253
    .line 254
    iget v2, v2, Landroid/graphics/Rect;->top:I

    .line 255
    .line 256
    int-to-float v2, v2

    .line 257
    mul-float v2, v2, v6

    .line 258
    .line 259
    invoke-virtual {v14}, Landroid/graphics/Rect;->centerX()I

    .line 260
    .line 261
    .line 262
    move-result v6

    .line 263
    int-to-float v6, v6

    .line 264
    div-float v8, v5, p2

    .line 265
    .line 266
    sub-float/2addr v6, v8

    .line 267
    invoke-static {v6}, Lkotlin/math/MathKt;->А(F)I

    .line 268
    .line 269
    .line 270
    move-result v6

    .line 271
    iget v8, v14, Landroid/graphics/Rect;->bottom:I

    .line 272
    .line 273
    int-to-float v8, v8

    .line 274
    sub-float/2addr v8, v7

    .line 275
    sub-float/2addr v8, v2

    .line 276
    invoke-static {v8}, Lkotlin/math/MathKt;->А(F)I

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    int-to-float v8, v6

    .line 281
    add-float/2addr v8, v5

    .line 282
    invoke-static {v8}, Lkotlin/math/MathKt;->А(F)I

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    int-to-float v8, v2

    .line 287
    add-float/2addr v8, v7

    .line 288
    invoke-static {v8}, Lkotlin/math/MathKt;->А(F)I

    .line 289
    .line 290
    .line 291
    move-result v7

    .line 292
    invoke-virtual {v1, v6, v2, v5, v7}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 293
    .line 294
    .line 295
    goto :goto_2

    .line 296
    :cond_2
    const/16 p1, 0x2

    .line 297
    .line 298
    iput v8, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 299
    .line 300
    iput v10, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 301
    .line 302
    float-to-double v5, v8

    .line 303
    float-to-double v7, v10

    .line 304
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->min(DD)D

    .line 305
    .line 306
    .line 307
    move-result-wide v5

    .line 308
    double-to-float v5, v5

    .line 309
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->U:F

    .line 310
    .line 311
    float-to-double v5, v5

    .line 312
    invoke-static {v11, v12, v5, v6}, Ljava/lang/Math;->max(DD)D

    .line 313
    .line 314
    .line 315
    move-result-wide v5

    .line 316
    double-to-float v5, v5

    .line 317
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->U:F

    .line 318
    .line 319
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 320
    .line 321
    int-to-float v1, v1

    .line 322
    add-float/2addr v5, v1

    .line 323
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 324
    .line 325
    iget v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 326
    .line 327
    int-to-float v2, v2

    .line 328
    add-float/2addr v1, v2

    .line 329
    iput v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 330
    .line 331
    :cond_3
    :goto_2
    const/16 v1, 0x11

    .line 332
    .line 333
    const/4 v2, 0x0

    .line 334
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->d0:I

    .line 335
    .line 336
    if-ne v5, v1, :cond_4

    .line 337
    .line 338
    iput v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 339
    .line 340
    iput v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->f0:F

    .line 341
    .line 342
    return-void

    .line 343
    :cond_4
    if-eq v3, v4, :cond_a

    .line 344
    .line 345
    if-le v3, v4, :cond_7

    .line 346
    .line 347
    iput v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->f0:F

    .line 348
    .line 349
    and-int/lit8 v1, v5, 0x7

    .line 350
    .line 351
    const/4 v5, 0x3

    .line 352
    if-eq v1, v5, :cond_6

    .line 353
    .line 354
    const/4 v5, 0x5

    .line 355
    if-eq v1, v5, :cond_5

    .line 356
    .line 357
    iput v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 358
    .line 359
    return-void

    .line 360
    :cond_5
    sub-int/2addr v3, v4

    .line 361
    div-int/lit8 v3, v3, 0x2

    .line 362
    .line 363
    int-to-float v1, v3

    .line 364
    neg-float v1, v1

    .line 365
    iput v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 366
    .line 367
    return-void

    .line 368
    :cond_6
    sub-int/2addr v3, v4

    .line 369
    div-int/lit8 v3, v3, 0x2

    .line 370
    .line 371
    int-to-float v1, v3

    .line 372
    iput v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 373
    .line 374
    return-void

    .line 375
    :cond_7
    iput v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 376
    .line 377
    and-int/lit8 v1, v5, 0x70

    .line 378
    .line 379
    const/16 v5, 0x30

    .line 380
    .line 381
    if-eq v1, v5, :cond_9

    .line 382
    .line 383
    const/16 v5, 0x50

    .line 384
    .line 385
    if-eq v1, v5, :cond_8

    .line 386
    .line 387
    iput v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 388
    .line 389
    return-void

    .line 390
    :cond_8
    sub-int/2addr v3, v4

    .line 391
    div-int/lit8 v3, v3, 0x2

    .line 392
    .line 393
    int-to-float v1, v3

    .line 394
    neg-float v1, v1

    .line 395
    iput v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->f0:F

    .line 396
    .line 397
    return-void

    .line 398
    :cond_9
    sub-int/2addr v3, v4

    .line 399
    div-int/lit8 v3, v3, 0x2

    .line 400
    .line 401
    int-to-float v1, v3

    .line 402
    iput v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->f0:F

    .line 403
    .line 404
    :cond_a
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_10

    .line 7
    .line 8
    iget-object v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    if-eqz v1, :cond_10

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    goto/16 :goto_5

    .line 19
    .line 20
    :cond_0
    iget-boolean v1, v0, Lׅ/n82;->A:Z

    .line 21
    .line 22
    const/4 v9, 0x1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_10

    .line 30
    .line 31
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-ne v1, v9, :cond_10

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/RoundKnob;->performClick()Z

    .line 38
    .line 39
    .line 40
    return v2

    .line 41
    :cond_1
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    iget-object v10, v0, Lcom/maxmpz/widget/player/RoundKnob;->r:Landroid/graphics/PointF;

    .line 54
    .line 55
    if-eqz v4, :cond_e

    .line 56
    .line 57
    if-eq v4, v9, :cond_c

    .line 58
    .line 59
    const/4 v5, 0x2

    .line 60
    const/4 v6, 0x3

    .line 61
    if-eq v4, v5, :cond_2

    .line 62
    .line 63
    if-eq v4, v6, :cond_c

    .line 64
    .line 65
    goto/16 :goto_4

    .line 66
    .line 67
    :cond_2
    iget-boolean v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->w:Z

    .line 68
    .line 69
    if-eqz v2, :cond_b

    .line 70
    .line 71
    iget v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 72
    .line 73
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 74
    .line 75
    add-float/2addr v2, v4

    .line 76
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 77
    .line 78
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->f0:F

    .line 79
    .line 80
    add-float/2addr v4, v5

    .line 81
    sub-float v2, v1, v2

    .line 82
    .line 83
    sub-float v4, v3, v4

    .line 84
    .line 85
    mul-float v2, v2, v2

    .line 86
    .line 87
    mul-float v4, v4, v4

    .line 88
    .line 89
    add-float/2addr v4, v2

    .line 90
    float-to-double v4, v4

    .line 91
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 92
    .line 93
    .line 94
    move-result-wide v4

    .line 95
    double-to-float v2, v4

    .line 96
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->р:I

    .line 97
    .line 98
    int-to-float v4, v4

    .line 99
    cmpl-float v2, v2, v4

    .line 100
    .line 101
    if-ltz v2, :cond_b

    .line 102
    .line 103
    invoke-virtual {v0, v1, v3}, Lcom/maxmpz/widget/player/RoundKnob;->drawableHotspotChanged(FF)V

    .line 104
    .line 105
    .line 106
    iget v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 107
    .line 108
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 109
    .line 110
    add-float/2addr v2, v4

    .line 111
    sub-float/2addr v1, v2

    .line 112
    iget-object v11, v0, Lcom/maxmpz/widget/player/RoundKnob;->s:Landroid/graphics/PointF;

    .line 113
    .line 114
    iput v1, v11, Landroid/graphics/PointF;->x:F

    .line 115
    .line 116
    iget v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 117
    .line 118
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->f0:F

    .line 119
    .line 120
    add-float/2addr v2, v4

    .line 121
    sub-float/2addr v3, v2

    .line 122
    iput v3, v11, Landroid/graphics/PointF;->y:F

    .line 123
    .line 124
    iget v2, v10, Landroid/graphics/PointF;->x:F

    .line 125
    .line 126
    mul-float v4, v2, v3

    .line 127
    .line 128
    iget v5, v10, Landroid/graphics/PointF;->y:F

    .line 129
    .line 130
    mul-float v7, v5, v1

    .line 131
    .line 132
    sub-float/2addr v4, v7

    .line 133
    float-to-double v7, v4

    .line 134
    mul-float v2, v2, v1

    .line 135
    .line 136
    mul-float v5, v5, v3

    .line 137
    .line 138
    add-float/2addr v5, v2

    .line 139
    float-to-double v1, v5

    .line 140
    invoke-static {v7, v8, v1, v2}, Ljava/lang/Math;->atan2(DD)D

    .line 141
    .line 142
    .line 143
    move-result-wide v1

    .line 144
    const-wide v3, 0x404ca5dc1a63c1f8L    # 57.29577951308232

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    mul-double v1, v1, v3

    .line 150
    .line 151
    const-wide/high16 v3, -0x3fc2000000000000L    # -30.0

    .line 152
    .line 153
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(DD)D

    .line 154
    .line 155
    .line 156
    move-result-wide v1

    .line 157
    const-wide/high16 v3, 0x403e000000000000L    # 30.0

    .line 158
    .line 159
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(DD)D

    .line 160
    .line 161
    .line 162
    move-result-wide v1

    .line 163
    iget v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->О:F

    .line 164
    .line 165
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->p:F

    .line 166
    .line 167
    sub-float/2addr v3, v4

    .line 168
    float-to-double v3, v3

    .line 169
    div-double/2addr v1, v3

    .line 170
    iget-wide v7, v0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 171
    .line 172
    add-double/2addr v1, v7

    .line 173
    const-wide/16 v7, 0x0

    .line 174
    .line 175
    cmpg-double v5, v1, v7

    .line 176
    .line 177
    if-lez v5, :cond_9

    .line 178
    .line 179
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 180
    .line 181
    cmpl-double v5, v1, v7

    .line 182
    .line 183
    if-ltz v5, :cond_3

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_3
    iget-boolean v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->o:Z

    .line 187
    .line 188
    if-eqz v5, :cond_5

    .line 189
    .line 190
    iget-wide v12, v0, Lcom/maxmpz/widget/player/RoundKnob;->о:D

    .line 191
    .line 192
    const-wide v14, 0x3f847ae147ae147bL    # 0.01

    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    sub-double v16, v12, v14

    .line 198
    .line 199
    cmpl-double v5, v1, v16

    .line 200
    .line 201
    if-ltz v5, :cond_5

    .line 202
    .line 203
    add-double/2addr v14, v12

    .line 204
    cmpg-double v5, v1, v14

    .line 205
    .line 206
    if-gtz v5, :cond_5

    .line 207
    .line 208
    iget v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->t:F

    .line 209
    .line 210
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_4

    .line 215
    .line 216
    double-to-float v3, v1

    .line 217
    iput v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->t:F

    .line 218
    .line 219
    invoke-static {v0, v6}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 220
    .line 221
    .line 222
    :cond_4
    move-wide v3, v12

    .line 223
    goto :goto_3

    .line 224
    :cond_5
    const/high16 v5, 0x7fc00000    # Float.NaN

    .line 225
    .line 226
    iget v12, v0, Lcom/maxmpz/widget/player/RoundKnob;->u:I

    .line 227
    .line 228
    if-lez v12, :cond_8

    .line 229
    .line 230
    const-wide v13, 0x4076800000000000L    # 360.0

    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    div-double/2addr v3, v13

    .line 236
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 237
    .line 238
    .line 239
    move-result-wide v3

    .line 240
    move-wide v15, v7

    .line 241
    int-to-double v7, v12

    .line 242
    mul-double v7, v7, v3

    .line 243
    .line 244
    div-double v7, v15, v7

    .line 245
    .line 246
    iget v12, v0, Lcom/maxmpz/widget/player/RoundKnob;->v:F

    .line 247
    .line 248
    move-wide v15, v13

    .line 249
    float-to-double v13, v12

    .line 250
    mul-double v3, v3, v15

    .line 251
    .line 252
    div-double/2addr v13, v3

    .line 253
    rem-double v3, v1, v7

    .line 254
    .line 255
    cmpg-double v12, v3, v13

    .line 256
    .line 257
    if-lez v12, :cond_7

    .line 258
    .line 259
    sub-double/2addr v7, v3

    .line 260
    cmpg-double v3, v7, v13

    .line 261
    .line 262
    if-gtz v3, :cond_6

    .line 263
    .line 264
    goto :goto_0

    .line 265
    :cond_6
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->t:F

    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_7
    :goto_0
    iget v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->t:F

    .line 269
    .line 270
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    if-eqz v3, :cond_a

    .line 275
    .line 276
    double-to-float v3, v1

    .line 277
    iput v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->t:F

    .line 278
    .line 279
    invoke-static {v0, v6}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 280
    .line 281
    .line 282
    goto :goto_2

    .line 283
    :cond_8
    iput v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->t:F

    .line 284
    .line 285
    goto :goto_2

    .line 286
    :cond_9
    :goto_1
    iget v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->t:F

    .line 287
    .line 288
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    if-eqz v3, :cond_a

    .line 293
    .line 294
    double-to-float v3, v1

    .line 295
    iput v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->t:F

    .line 296
    .line 297
    invoke-static {v0, v6}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 298
    .line 299
    .line 300
    :cond_a
    :goto_2
    move-wide v3, v1

    .line 301
    :goto_3
    const/4 v7, 0x0

    .line 302
    const/4 v8, 0x1

    .line 303
    const/4 v5, 0x1

    .line 304
    const/4 v6, 0x1

    .line 305
    invoke-virtual/range {v0 .. v8}, Lcom/maxmpz/widget/player/RoundKnob;->e(DDZZZZ)V

    .line 306
    .line 307
    .line 308
    iget v1, v11, Landroid/graphics/PointF;->x:F

    .line 309
    .line 310
    iput v1, v10, Landroid/graphics/PointF;->x:F

    .line 311
    .line 312
    iget v1, v11, Landroid/graphics/PointF;->y:F

    .line 313
    .line 314
    iput v1, v10, Landroid/graphics/PointF;->y:F

    .line 315
    .line 316
    :cond_b
    :goto_4
    return v9

    .line 317
    :cond_c
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-interface {v1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 322
    .line 323
    .line 324
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->w:Z

    .line 325
    .line 326
    if-eqz v1, :cond_d

    .line 327
    .line 328
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/player/RoundKnob;->setPressed(Z)V

    .line 329
    .line 330
    .line 331
    iput-boolean v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->w:Z

    .line 332
    .line 333
    iget-object v1, v0, Lcom/maxmpz/widget/player/RoundKnob;->x:Lׅ/hj1;

    .line 334
    .line 335
    if-eqz v1, :cond_d

    .line 336
    .line 337
    invoke-interface {v1, v0}, Lׅ/hj1;->onChangesEnded(Lcom/maxmpz/widget/player/RoundKnob;)V

    .line 338
    .line 339
    .line 340
    :cond_d
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 341
    .line 342
    .line 343
    return v9

    .line 344
    :cond_e
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/RoundKnob;->f()Z

    .line 345
    .line 346
    .line 347
    move-result v4

    .line 348
    if-eqz v4, :cond_f

    .line 349
    .line 350
    goto :goto_5

    .line 351
    :cond_f
    iget v4, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 352
    .line 353
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 354
    .line 355
    add-float/2addr v4, v5

    .line 356
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 357
    .line 358
    iget v6, v0, Lcom/maxmpz/widget/player/RoundKnob;->f0:F

    .line 359
    .line 360
    add-float/2addr v5, v6

    .line 361
    sub-float v4, v1, v4

    .line 362
    .line 363
    sub-float v5, v3, v5

    .line 364
    .line 365
    mul-float v4, v4, v4

    .line 366
    .line 367
    mul-float v5, v5, v5

    .line 368
    .line 369
    add-float/2addr v5, v4

    .line 370
    float-to-double v4, v5

    .line 371
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 372
    .line 373
    .line 374
    move-result-wide v4

    .line 375
    double-to-float v4, v4

    .line 376
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->р:I

    .line 377
    .line 378
    int-to-float v5, v5

    .line 379
    cmpl-float v5, v4, v5

    .line 380
    .line 381
    if-ltz v5, :cond_10

    .line 382
    .line 383
    iget v5, v0, Lcom/maxmpz/widget/player/RoundKnob;->U:F

    .line 384
    .line 385
    cmpg-float v4, v4, v5

    .line 386
    .line 387
    if-gtz v4, :cond_10

    .line 388
    .line 389
    invoke-virtual {v0, v1, v3}, Lcom/maxmpz/widget/player/RoundKnob;->drawableHotspotChanged(FF)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    invoke-interface {v1, v9}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v0, v9}, Lcom/maxmpz/widget/player/RoundKnob;->setPressed(Z)V

    .line 400
    .line 401
    .line 402
    iput-boolean v9, v0, Lcom/maxmpz/widget/player/RoundKnob;->w:Z

    .line 403
    .line 404
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    iget v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->S:F

    .line 409
    .line 410
    iget v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->e0:F

    .line 411
    .line 412
    add-float/2addr v2, v3

    .line 413
    sub-float/2addr v1, v2

    .line 414
    iput v1, v10, Landroid/graphics/PointF;->x:F

    .line 415
    .line 416
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    iget v2, v0, Lcom/maxmpz/widget/player/RoundKnob;->T:F

    .line 421
    .line 422
    iget v3, v0, Lcom/maxmpz/widget/player/RoundKnob;->f0:F

    .line 423
    .line 424
    add-float/2addr v2, v3

    .line 425
    sub-float/2addr v1, v2

    .line 426
    iput v1, v10, Landroid/graphics/PointF;->y:F

    .line 427
    .line 428
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 429
    .line 430
    .line 431
    return v9

    .line 432
    :cond_10
    :goto_5
    return v2
.end method

.method public final onTrackballEvent(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    iget-boolean v0, p0, Lׅ/n82;->A:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x2

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->q:F

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    add-float/2addr v1, v0

    .line 41
    iput v1, p0, Lcom/maxmpz/widget/player/RoundKnob;->q:F

    .line 42
    .line 43
    float-to-double v0, v1

    .line 44
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 49
    .line 50
    cmpg-double v4, v0, v2

    .line 51
    .line 52
    if-gez v4, :cond_2

    .line 53
    .line 54
    iget-wide v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    float-to-double v2, p1

    .line 61
    const-wide/high16 v4, 0x4030000000000000L    # 16.0

    .line 62
    .line 63
    div-double/2addr v2, v4

    .line 64
    sub-double/2addr v0, v2

    .line 65
    const/4 p1, 0x1

    .line 66
    invoke-virtual {p0, v0, v1, p1}, Lcom/maxmpz/widget/player/RoundKnob;->b(DZ)V

    .line 67
    .line 68
    .line 69
    return p1

    .line 70
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 71
    iput v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->q:F

    .line 72
    .line 73
    invoke-super {p0, p1}, Landroid/view/View;->onTrackballEvent(Landroid/view/MotionEvent;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    return p1

    .line 78
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 79
    return p1
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 28
    .line 29
    .line 30
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/RoundKnob;->jumpDrawablesToCurrentState()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->R:Z

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->R:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/RoundKnob;->jumpDrawablesToCurrentState()V

    .line 12
    .line 13
    .line 14
    :cond_0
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
    if-nez p2, :cond_4

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/RoundKnob;->f()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/16 p2, 0x1000

    .line 22
    .line 23
    const-wide v0, 0x3fa999999999999aL    # 0.05

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    if-eq p1, p2, :cond_3

    .line 30
    .line 31
    const/16 p2, 0x2000

    .line 32
    .line 33
    if-eq p1, p2, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    iget-wide p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 37
    .line 38
    sub-double/2addr p1, v0

    .line 39
    invoke-virtual {p0, p1, p2, v2}, Lcom/maxmpz/widget/player/RoundKnob;->b(DZ)V

    .line 40
    .line 41
    .line 42
    return v2

    .line 43
    :cond_3
    iget-wide p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 44
    .line 45
    add-double/2addr p1, v0

    .line 46
    invoke-virtual {p0, p1, p2, v2}, Lcom/maxmpz/widget/player/RoundKnob;->b(DZ)V

    .line 47
    .line 48
    .line 49
    return v2

    .line 50
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 51
    return p1
.end method

.method public final performClick()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/n82;->A:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->hasOnClickListeners()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->playSoundEffect(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-super {p0}, Landroid/view/View;->performClick()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {p0}, Lׅ/ww0;->b(Landroid/view/View;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    return v0

    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    return v0
.end method

.method public final setEnabled(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/RoundKnob;->c(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final setPressed(Z)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setPressed(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    instance-of v1, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    move-object v1, v0

    .line 13
    check-cast v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->o(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-static {p0}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    sget-object v2, Lׅ/kx1;->A:[I

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    const p1, 0x7f0d008d

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    :goto_0
    aput p1, v2, v3

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    check-cast v1, Lׅ/rm1;

    .line 38
    .line 39
    invoke-virtual {v1, v0, v2, p1}, Lׅ/rm1;->К(Landroid/view/View;[IF)Z

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public final setValueFromDialog(Ljava/lang/String;)V
    .locals 9

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v0, 0x2c

    .line 11
    .line 12
    const/16 v1, 0x2e

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 19
    .line 20
    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    invoke-interface {v0, v1, v2}, Lׅ/vq;->В(D)D

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    const-wide v2, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    cmpg-double p1, v0, v2

    .line 38
    .line 39
    if-gtz p1, :cond_1

    .line 40
    .line 41
    const/4 v7, 0x1

    .line 42
    const/4 v8, 0x1

    .line 43
    const/4 v6, 0x1

    .line 44
    move-object v3, p0

    .line 45
    invoke-virtual/range {v3 .. v8}, Lcom/maxmpz/widget/player/RoundKnob;->d(DIZZ)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->K:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->y:Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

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

.method public final x(D)D
    .locals 0

    .line 1
    return-wide p1
.end method

.method public final А()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final В(D)D
    .locals 10

    .line 1
    iget-wide v4, p0, Lcom/maxmpz/widget/player/RoundKnob;->k:D

    .line 2
    .line 3
    const-wide v0, 0x47efffffe0000000L    # 3.4028234663852886E38

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmpg-double v2, v4, v0

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    return-wide p1

    .line 13
    :cond_0
    iget-wide v2, p0, Lcom/maxmpz/widget/player/RoundKnob;->j:D

    .line 14
    .line 15
    cmpg-double v6, v2, v0

    .line 16
    .line 17
    if-nez v6, :cond_1

    .line 18
    .line 19
    return-wide p1

    .line 20
    :cond_1
    iget-wide v6, p0, Lcom/maxmpz/widget/player/RoundKnob;->l:D

    .line 21
    .line 22
    iget-wide v8, p0, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    .line 23
    .line 24
    move-wide v0, p1

    .line 25
    invoke-static/range {v0 .. v9}, Lcom/maxmpz/utils/Utils;->Н(DDDDD)D

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    return-wide p1
.end method

.method public final Р(DZ)D
    .locals 0

    .line 1
    return-wide p1
.end method

.method public final о(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lׅ/n82;->о(Z)V

    .line 14
    .line 15
    .line 16
    :cond_1
    invoke-super {p0, p1}, Lׅ/n82;->о(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final с(DIZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lׅ/vq;->x(D)D

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v1, p0

    .line 9
    move v4, p3

    .line 10
    move v6, p4

    .line 11
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/widget/player/RoundKnob;->d(DIZZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
