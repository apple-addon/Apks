.class public Lcom/maxmpz/widget/player/FrequencyResponseScroller;
.super Landroid/view/ViewGroup;
.source "_"

# interfaces
.implements Lׅ/yy0;
.implements Landroid/view/View$OnLayoutChangeListener;
.implements Lׅ/nl0;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static h0:Lׅ/iq;

.field public static i0:[I

.field public static j0:[F


# instance fields
.field public A:[F

.field public B:[F

.field public C:I

.field public D:Lcom/maxmpz/widget/MsgBus;

.field public E:Lcom/maxmpz/widget/StateBus;

.field public F:Lׅ/t70;

.field public final G:I

.field public final H:Landroid/graphics/Paint;

.field public final I:I

.field public final J:I

.field public final K:Landroid/graphics/Paint;

.field public final L:Lׅ/g31;

.field public M:Lׅ/yy0;

.field public final N:Landroid/graphics/Path;

.field public final O:Landroid/graphics/Rect;

.field public final P:Landroid/graphics/Path;

.field public final Q:I

.field public final R:I

.field public S:Z

.field public T:[Lcom/maxmpz/dsp/data/Band;

.field public final U:I

.field public final V:[F

.field public final W:Lׅ/u70;

.field public a:Lcom/maxmpz/widget/base/FastLayout;

.field public final a0:Lׅ/r70;

.field public b:Lׅ/fn1;

.field public final b0:I

.field public final c:Landroid/graphics/drawable/Drawable;

.field public final c0:I

.field public d:Z

.field public final d0:I

.field public e:Z

.field public final e0:I

.field public f:F

.field public f0:Landroid/graphics/LinearGradient;

.field public g:F

.field public final g0:Lׅ/К;

.field public h:I

.field public i:I

.field public j:I

.field public k:F

.field public final l:Z

.field public final m:I

.field public n:F

.field public o:I

.field public final p:Landroid/graphics/Paint;

.field public q:I

.field public final r:I

.field public final s:I

.field public t:Z

.field public u:Z

.field public final v:I

.field public final w:Z

.field public final x:Lׅ/bx;

.field public final y:Landroid/graphics/Paint;

.field public z:Z

.field public final О:Landroid/graphics/Paint;

.field public final Р:Landroid/graphics/Paint;

.field public С:I

.field public о:I

.field public final р:Landroid/graphics/Path;

.field public с:Lׅ/en1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 20

    move-object/from16 v0, p0

    .line 2
    invoke-direct/range {p0 .. p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v1, 0x0

    .line 3
    new-array v2, v1, [F

    iput-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A:[F

    .line 4
    new-instance v2, Lׅ/bx;

    const-class v3, Lׅ/s70;

    const/4 v4, 0x1

    const/16 v5, 0x10

    invoke-direct {v2, v4, v5, v3}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    iput-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->x:Lׅ/bx;

    .line 5
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    iput-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->y:Landroid/graphics/Paint;

    .line 6
    new-instance v3, Landroid/graphics/Paint;

    invoke-direct {v3}, Landroid/graphics/Paint;-><init>()V

    iput-object v3, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->K:Landroid/graphics/Paint;

    .line 7
    new-instance v6, Landroid/graphics/Paint;

    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    iput-object v6, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->H:Landroid/graphics/Paint;

    .line 8
    new-instance v7, Landroid/graphics/Paint;

    invoke-direct {v7}, Landroid/graphics/Paint;-><init>()V

    iput-object v7, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->Р:Landroid/graphics/Paint;

    .line 9
    new-instance v8, Landroid/graphics/Path;

    invoke-direct {v8}, Landroid/graphics/Path;-><init>()V

    iput-object v8, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->P:Landroid/graphics/Path;

    .line 10
    new-instance v8, Landroid/graphics/Path;

    invoke-direct {v8}, Landroid/graphics/Path;-><init>()V

    iput-object v8, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->р:Landroid/graphics/Path;

    .line 11
    new-instance v8, Landroid/graphics/Paint;

    invoke-direct {v8}, Landroid/graphics/Paint;-><init>()V

    iput-object v8, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->p:Landroid/graphics/Paint;

    .line 12
    new-instance v9, Landroid/graphics/Paint;

    invoke-direct {v9}, Landroid/graphics/Paint;-><init>()V

    iput-object v9, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->О:Landroid/graphics/Paint;

    .line 13
    new-instance v10, Landroid/graphics/Rect;

    invoke-direct {v10}, Landroid/graphics/Rect;-><init>()V

    iput-object v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 14
    iput-boolean v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 15
    iput-boolean v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e:Z

    .line 16
    sget-object v10, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->D:Lcom/maxmpz/widget/MsgBus;

    .line 17
    sget-object v10, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->E:Lcom/maxmpz/widget/StateBus;

    .line 18
    new-array v10, v1, [Lcom/maxmpz/dsp/data/Band;

    iput-object v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    const/4 v10, 0x4

    .line 19
    new-array v11, v10, [F

    iput-object v11, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->V:[F

    .line 20
    new-instance v11, Lׅ/К;

    invoke-direct {v11, v10, v0}, Lׅ/К;-><init>(ILjava/lang/Object;)V

    iput-object v11, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->g0:Lׅ/К;

    .line 21
    sget-object v11, Lׅ/m91;->v:[I

    move-object/from16 v12, p1

    move-object/from16 v13, p2

    move/from16 v14, p3

    invoke-virtual {v12, v13, v11, v14, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v11

    const/4 v12, 0x2

    .line 22
    invoke-virtual {v11, v12}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v13

    const/4 v14, 0x3

    const/high16 v15, -0x10000

    .line 23
    invoke-virtual {v11, v14, v15}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v14

    iput v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->R:I

    .line 24
    invoke-virtual {v11, v10, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v10

    iput v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->r:I

    const/4 v10, 0x5

    .line 25
    invoke-virtual {v11, v10, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v10

    iput v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->I:I

    const/16 v14, 0x11

    .line 26
    invoke-virtual {v11, v14, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v14

    invoke-static {v14, v4}, Ljava/lang/Math;->max(II)I

    move-result v14

    iput v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->J:I

    const/16 v14, 0xa

    .line 27
    invoke-virtual {v11, v14, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v14

    const/16 v12, 0xb

    const/4 v5, 0x0

    .line 28
    invoke-virtual {v11, v12, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v12

    const/16 p2, 0x0

    const/16 v5, 0xc

    const v15, -0x888889

    .line 29
    invoke-virtual {v11, v5, v15}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    const/4 v15, 0x7

    const/high16 v4, 0x20ff0000

    .line 30
    invoke-virtual {v11, v15, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v4

    iput v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->U:I

    const/16 v15, 0x12

    .line 31
    invoke-virtual {v11, v15, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v15

    const/high16 v16, -0x1000000

    const v17, 0xffffff

    if-eqz v15, :cond_0

    and-int v4, v4, v17

    and-int v15, v15, v16

    or-int/2addr v4, v15

    .line 32
    iput v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->U:I

    :cond_0
    const/16 v15, 0x8

    const/high16 v1, -0x77010000

    .line 33
    invoke-virtual {v11, v15, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    const/16 v15, 0x13

    move/from16 v19, v1

    const/4 v1, 0x0

    .line 34
    invoke-virtual {v11, v15, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v15

    if-eqz v15, :cond_1

    and-int v1, v19, v17

    and-int v15, v15, v16

    or-int/2addr v1, v15

    goto :goto_0

    :cond_1
    move/from16 v1, v19

    :goto_0
    const/4 v15, 0x6

    move/from16 v16, v5

    const/4 v5, 0x1

    .line 35
    invoke-virtual {v11, v15, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v15

    iput v15, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->G:I

    const/16 v5, 0x9

    move-object/from16 v17, v7

    const/high16 v7, -0x10000

    .line 36
    invoke-virtual {v11, v5, v7}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->s:I

    move/from16 p3, v14

    const/4 v5, 0x0

    const/4 v7, 0x1

    .line 37
    invoke-virtual {v11, v7, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v14

    if-lez v14, :cond_2

    .line 38
    new-instance v7, Landroid/graphics/Path;

    invoke-direct {v7}, Landroid/graphics/Path;-><init>()V

    iput-object v7, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->N:Landroid/graphics/Path;

    .line 39
    iput v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->Q:I

    :cond_2
    const/16 v7, 0xd

    .line 40
    invoke-virtual {v11, v7, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v7

    iput-boolean v7, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->l:Z

    .line 41
    invoke-virtual {v11, v5, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v14

    iput v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->m:I

    if-eqz v13, :cond_7

    .line 42
    iget-object v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    if-eq v13, v14, :cond_7

    if-eqz v14, :cond_4

    .line 43
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v18

    if-eqz v18, :cond_3

    .line 44
    invoke-virtual {v14, v5, v5}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    :cond_3
    const/4 v5, 0x0

    .line 45
    invoke-virtual {v14, v5}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 46
    invoke-virtual {v0, v14}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 47
    :cond_4
    iput-object v13, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 48
    invoke-virtual {v13, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 49
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 50
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v5

    if-eqz v5, :cond_5

    .line 51
    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v5

    invoke-virtual {v13, v5}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 52
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v5

    if-eqz v5, :cond_7

    .line 53
    invoke-virtual {v0}, Landroid/view/View;->getWindowVisibility()I

    move-result v5

    if-nez v5, :cond_6

    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v5

    if-eqz v5, :cond_6

    const/4 v5, 0x1

    :goto_1
    const/4 v14, 0x0

    goto :goto_2

    :cond_6
    const/4 v5, 0x0

    goto :goto_1

    :goto_2
    invoke-virtual {v13, v5, v14}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    :cond_7
    const/4 v5, 0x1

    .line 54
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 55
    sget-object v13, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    int-to-float v10, v10

    .line 56
    invoke-virtual {v2, v10}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 57
    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 58
    invoke-virtual {v9, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 59
    invoke-virtual {v9, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 60
    invoke-virtual {v8, v5}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 61
    invoke-virtual {v8, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    int-to-float v2, v15

    .line 62
    invoke-virtual {v8, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 63
    invoke-virtual {v8, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 64
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 65
    invoke-virtual {v6, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    cmpl-float v1, v12, p2

    if-eqz v1, :cond_8

    .line 66
    new-instance v1, Landroid/graphics/BlurMaskFilter;

    sget-object v2, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    invoke-direct {v1, v12, v2}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    :cond_8
    move/from16 v1, p3

    int-to-float v1, v1

    .line 67
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    move-object/from16 v1, v17

    .line 68
    invoke-virtual {v1, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const/high16 v2, 0x3f800000    # 1.0f

    .line 69
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    move/from16 v2, v16

    .line 70
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    const/16 v1, 0xf

    const/4 v14, 0x0

    .line 71
    invoke-virtual {v11, v1, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->v:I

    const/16 v1, 0x10

    .line 72
    invoke-virtual {v11, v1, v14}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->w:Z

    .line 73
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lׅ/g31;->B(Landroid/content/Context;)Lׅ/g31;

    move-result-object v1

    iput-object v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->L:Lׅ/g31;

    const/16 v1, 0x16

    .line 74
    invoke-virtual {v11, v1, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->b0:I

    if-eqz v1, :cond_9

    const/16 v1, 0x15

    .line 75
    invoke-virtual {v11, v1, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c0:I

    const/16 v1, 0x14

    .line 76
    invoke-virtual {v11, v1, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d0:I

    const/16 v1, 0x17

    .line 77
    invoke-virtual {v11, v1, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e0:I

    goto :goto_3

    .line 78
    :cond_9
    iput v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e0:I

    iput v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d0:I

    iput v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c0:I

    .line 79
    :goto_3
    invoke-virtual {v11}, Landroid/content/res/TypedArray;->recycle()V

    const/4 v5, 0x1

    .line 80
    invoke-virtual {v0, v5}, Landroid/view/View;->setFocusable(Z)V

    if-nez v7, :cond_a

    .line 81
    iget-object v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_a

    .line 82
    new-instance v1, Lׅ/u70;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    .line 83
    invoke-direct {v1, v2}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;)V

    .line 84
    iput-object v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->W:Lׅ/u70;

    .line 85
    iget-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/NonOverlappingView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 86
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_a
    if-nez v7, :cond_b

    const/4 v5, 0x1

    .line 87
    invoke-virtual {v0, v5}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 88
    new-instance v1, Lׅ/r70;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Lׅ/r70;-><init>(Lcom/maxmpz/widget/player/FrequencyResponseScroller;Landroid/content/Context;)V

    iput-object v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->a0:Lׅ/r70;

    const/4 v2, 0x0

    .line 89
    invoke-virtual {v1, v5, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 90
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void

    :cond_b
    const/4 v2, 0x0

    const/4 v14, 0x0

    .line 91
    invoke-virtual {v0, v14}, Landroid/view/View;->setWillNotDraw(Z)V

    const/4 v1, 0x2

    .line 92
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    return-void
.end method

.method public static X(Ljava/lang/String;)[[F
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_6

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_3

    .line 11
    :cond_0
    const-string v1, ";"

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    array-length v1, p0

    .line 18
    const/4 v2, 0x4

    .line 19
    if-ge v1, v2, :cond_1

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_1
    new-array v0, v1, [F

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    new-array v3, v2, [F

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    :goto_0
    const/4 v7, 0x1

    .line 31
    if-ge v5, v1, :cond_5

    .line 32
    .line 33
    aget-object v8, p0, v5

    .line 34
    .line 35
    const-string v9, "="

    .line 36
    .line 37
    invoke-virtual {v8, v9, v2}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    array-length v9, v8

    .line 42
    if-ne v9, v2, :cond_4

    .line 43
    .line 44
    :try_start_0
    aget-object v9, v8, v7

    .line 45
    .line 46
    invoke-static {v9}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 47
    .line 48
    .line 49
    move-result v9
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    goto :goto_1

    .line 51
    :catch_0
    move-exception v9

    .line 52
    const-string v10, "FrequencyResponseScroller"

    .line 53
    .line 54
    const-string v11, ""

    .line 55
    .line 56
    invoke-static {v10, v11, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 57
    .line 58
    .line 59
    const/4 v9, 0x0

    .line 60
    :goto_1
    aget-object v8, v8, v4

    .line 61
    .line 62
    const-string v10, "bass"

    .line 63
    .line 64
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-eqz v10, :cond_2

    .line 69
    .line 70
    aput v9, v3, v4

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    const-string v10, "treble"

    .line 74
    .line 75
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v10

    .line 79
    if-eqz v10, :cond_3

    .line 80
    .line 81
    aput v9, v3, v7

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    const-string v7, "preamp"

    .line 85
    .line 86
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-nez v7, :cond_4

    .line 91
    .line 92
    add-int/lit8 v7, v6, 0x1

    .line 93
    .line 94
    aput v9, v0, v6

    .line 95
    .line 96
    move v6, v7

    .line 97
    :cond_4
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    new-array p0, v6, [F

    .line 101
    .line 102
    invoke-static {v0, v4, p0, v4, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 103
    .line 104
    .line 105
    new-array v0, v2, [[F

    .line 106
    .line 107
    aput-object p0, v0, v4

    .line 108
    .line 109
    aput-object v3, v0, v7

    .line 110
    .line 111
    :cond_6
    :goto_3
    return-object v0
.end method


# virtual methods
.method public final A()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->a0:Lׅ/r70;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->invalidate()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final B(I)V
    .locals 3

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i:I

    .line 6
    .line 7
    iget v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j:I

    .line 8
    .line 9
    sub-int/2addr v0, v1

    .line 10
    if-le p1, v0, :cond_1

    .line 11
    .line 12
    move p1, v0

    .line 13
    :cond_1
    :goto_0
    iget v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 14
    .line 15
    sub-int/2addr v0, p1

    .line 16
    iput p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 17
    .line 18
    iget-object v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->a:Lcom/maxmpz/widget/base/FastLayout;

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {v1, p1, v0}, Landroid/view/View;->scrollTo(II)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->с:Lׅ/en1;

    .line 31
    .line 32
    if-eqz p1, :cond_3

    .line 33
    .line 34
    int-to-float v0, v0

    .line 35
    const/4 v1, 0x0

    .line 36
    const/4 v2, 0x1

    .line 37
    invoke-interface {p1, v0, v1, v2}, Lׅ/en1;->В(FFZ)V

    .line 38
    .line 39
    .line 40
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->В()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final C(FZ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    .line 4
    invoke-static {p1, v0, v1}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iput p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f:F

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->g:F

    .line 14
    .line 15
    :goto_0
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e:Z

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final H(I)I
    .locals 3

    .line 1
    const v0, 0xffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->R:I

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->V:[F

    .line 11
    .line 12
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    aget v1, v0, p1

    .line 17
    .line 18
    const/high16 v2, 0x40000000    # 2.0f

    .line 19
    .line 20
    mul-float v1, v1, v2

    .line 21
    .line 22
    aput v1, v0, p1

    .line 23
    .line 24
    const/4 p1, 0x2

    .line 25
    aget v1, v0, p1

    .line 26
    .line 27
    mul-float v1, v1, v2

    .line 28
    .line 29
    aput v1, v0, p1

    .line 30
    .line 31
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->j([F)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1
.end method

.method public final K(I)I
    .locals 3

    .line 1
    const v0, 0xffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->U:I

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->V:[F

    .line 11
    .line 12
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    aget v1, v0, p1

    .line 17
    .line 18
    const/high16 v2, 0x40000000    # 2.0f

    .line 19
    .line 20
    mul-float v1, v1, v2

    .line 21
    .line 22
    aput v1, v0, p1

    .line 23
    .line 24
    const/4 p1, 0x2

    .line 25
    aget v1, v0, p1

    .line 26
    .line 27
    mul-float v1, v1, v2

    .line 28
    .line 29
    aput v1, v0, p1

    .line 30
    .line 31
    const/4 p1, 0x3

    .line 32
    const/high16 v1, 0x3f000000    # 0.5f

    .line 33
    .line 34
    aput v1, v0, p1

    .line 35
    .line 36
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->j([F)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1
.end method

.method public final O()J
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final P([Lcom/maxmpz/dsp/data/Band;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_9

    .line 4
    .line 5
    array-length v2, p1

    .line 6
    const/4 v3, 0x2

    .line 7
    if-lt v2, v3, :cond_9

    .line 8
    .line 9
    aget-object v2, p1, v0

    .line 10
    .line 11
    iget v2, v2, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 12
    .line 13
    invoke-virtual {p0, v2, v1}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->C(FZ)V

    .line 14
    .line 15
    .line 16
    aget-object v2, p1, v1

    .line 17
    .line 18
    iget v2, v2, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 19
    .line 20
    invoke-virtual {p0, v2, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->C(FZ)V

    .line 21
    .line 22
    .line 23
    iget v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f:F

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    cmpl-float v2, v2, v4

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    iget v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->g:F

    .line 31
    .line 32
    cmpl-float v2, v2, v4

    .line 33
    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v2, 0x0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 40
    :goto_1
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 41
    .line 42
    .line 43
    iget-boolean v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->u:Z

    .line 44
    .line 45
    if-eq v2, v1, :cond_2

    .line 46
    .line 47
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->u:Z

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 50
    .line 51
    .line 52
    :cond_2
    iget-boolean v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->l:Z

    .line 53
    .line 54
    if-eqz v2, :cond_8

    .line 55
    .line 56
    array-length v2, p1

    .line 57
    sub-int/2addr v2, v3

    .line 58
    const/16 v4, 0x20

    .line 59
    .line 60
    if-le v2, v4, :cond_8

    .line 61
    .line 62
    array-length v2, p1

    .line 63
    sub-int/2addr v2, v3

    .line 64
    if-le v2, v4, :cond_8

    .line 65
    .line 66
    sget-object v2, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h0:Lׅ/iq;

    .line 67
    .line 68
    if-nez v2, :cond_3

    .line 69
    .line 70
    new-instance v2, Lׅ/iq;

    .line 71
    .line 72
    const/4 v5, -0x1

    .line 73
    invoke-direct {v2, v4, v5, v5}, Lׅ/iq;-><init>(III)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v4, v5, v5, v1}, Lׅ/iq;->А(IIIZ)[Lcom/maxmpz/dsp/data/Band;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput-object v1, v2, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 81
    .line 82
    sput-object v2, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h0:Lׅ/iq;

    .line 83
    .line 84
    :cond_3
    sget-object v1, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i0:[I

    .line 85
    .line 86
    if-nez v1, :cond_4

    .line 87
    .line 88
    new-array v1, v4, [I

    .line 89
    .line 90
    sput-object v1, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i0:[I

    .line 91
    .line 92
    :cond_4
    sget-object v1, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j0:[F

    .line 93
    .line 94
    if-nez v1, :cond_5

    .line 95
    .line 96
    new-array v1, v4, [F

    .line 97
    .line 98
    sput-object v1, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j0:[F

    .line 99
    .line 100
    :cond_5
    array-length v1, p1

    .line 101
    sub-int/2addr v1, v3

    .line 102
    sget-object v2, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j0:[F

    .line 103
    .line 104
    array-length v2, v2

    .line 105
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    const/4 v2, 0x0

    .line 110
    :goto_2
    if-ge v2, v1, :cond_7

    .line 111
    .line 112
    add-int/lit8 v4, v2, 0x2

    .line 113
    .line 114
    aget-object v4, p1, v4

    .line 115
    .line 116
    if-eqz v4, :cond_6

    .line 117
    .line 118
    sget-object v5, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i0:[I

    .line 119
    .line 120
    invoke-virtual {v4}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    aput v6, v5, v2

    .line 125
    .line 126
    sget-object v5, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j0:[F

    .line 127
    .line 128
    iget v4, v4, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 129
    .line 130
    aput v4, v5, v2

    .line 131
    .line 132
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_7
    sget-object v2, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h0:Lׅ/iq;

    .line 136
    .line 137
    iget-object v2, v2, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 138
    .line 139
    sget-object v4, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i0:[I

    .line 140
    .line 141
    sget-object v5, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j0:[F

    .line 142
    .line 143
    invoke-static {v4, v5, v1, v2}, Lׅ/vp0;->v([I[FI[Lcom/maxmpz/dsp/data/Band;)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-eqz v1, :cond_8

    .line 148
    .line 149
    array-length p1, v2

    .line 150
    sub-int/2addr p1, v3

    .line 151
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 152
    .line 153
    .line 154
    move-object p1, v2

    .line 155
    :cond_8
    invoke-virtual {p0, p1, v3}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->р([Lcom/maxmpz/dsp/data/Band;I)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_9
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->С(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->В()V

    .line 166
    .line 167
    .line 168
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 171
    .line 172
    .line 173
    return-void
.end method

.method public final awakenScrollBars()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->с:Lׅ/en1;

    .line 2
    iget-object v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->b:Lׅ/fn1;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    if-eqz v0, :cond_3

    .line 3
    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget v3, v1, Lׅ/fn1;->A:I

    if-gez v0, :cond_0

    const/4 v0, 0x0

    :cond_0
    if-gez v3, :cond_1

    const/4 v3, 0x0

    .line 4
    :cond_1
    iput v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j:I

    .line 5
    iput v3, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i:I

    .line 6
    iget v0, v1, Lׅ/fn1;->Х:I

    .line 7
    iget v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    if-eq v1, v0, :cond_3

    .line 8
    iget-object v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->F:Lׅ/t70;

    if-eqz v1, :cond_2

    .line 9
    invoke-virtual {v1}, Lׅ/e5;->B()Lׅ/e5;

    .line 10
    :cond_2
    iput v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 12
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->В()V

    :cond_3
    return v2
.end method

.method public final awakenScrollBars(IZ)Z
    .locals 0

    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->awakenScrollBars()Z

    const/4 p1, 0x0

    return p1
.end method

.method public final c(Lcom/maxmpz/widget/StateBus;)V
    .locals 2

    .line 1
    const v0, 0x7f0d0106

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const v1, 0x7f0d0107

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, v1}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f:F

    .line 16
    .line 17
    iput v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->g:F

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e:Z

    .line 21
    .line 22
    const v0, 0x7f0d0108

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->u:Z

    .line 30
    .line 31
    const v0, 0x7f0d0109

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->t:Z

    .line 39
    .line 40
    const v0, 0x7f0d047a

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, [Lcom/maxmpz/dsp/data/Band;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->р([Lcom/maxmpz/dsp/data/Band;I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->drawableHotspotChanged(FF)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-class v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;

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

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final jumpDrawablesToCurrentState()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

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
    return-void
.end method

.method public final o(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->t:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->t:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->v:I

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v1, v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 22
    .line 23
    iget-object v1, v0, Lcom/maxmpz/widget/base/FastLayout;->i:Ljava/lang/Object;

    .line 24
    .line 25
    iput-object v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->M:Lׅ/yy0;

    .line 26
    .line 27
    if-ne v1, p0, :cond_0

    .line 28
    .line 29
    iput-object v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->M:Lׅ/yy0;

    .line 30
    .line 31
    :cond_0
    iput-object p0, v0, Lcom/maxmpz/widget/base/FastLayout;->i:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->a:Lcom/maxmpz/widget/base/FastLayout;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iput-object v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->a:Lcom/maxmpz/widget/base/FastLayout;

    .line 40
    .line 41
    :cond_2
    :goto_0
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->w:Z

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const v1, 0x7f0d0035

    .line 50
    .line 51
    .line 52
    invoke-static {v0, v1, p0}, Lcom/maxmpz/widget/MsgBusHelper;->B(Landroid/content/Context;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iput-object v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->D:Lcom/maxmpz/widget/MsgBus;

    .line 57
    .line 58
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->E:Lcom/maxmpz/widget/StateBus;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c(Lcom/maxmpz/widget/StateBus;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 2

    .line 1
    const p1, 0x7f0d00f1

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_d

    .line 5
    .line 6
    const p1, 0x7f0d00f3

    .line 7
    .line 8
    .line 9
    if-ne p2, p1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    const p1, 0x7f0d00f8

    .line 14
    .line 15
    .line 16
    const/4 p5, 0x0

    .line 17
    const/high16 v0, 0x3f800000    # 1.0f

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-ne p2, p1, :cond_3

    .line 21
    .line 22
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->S:Z

    .line 27
    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    if-ltz p3, :cond_2

    .line 31
    .line 32
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 33
    .line 34
    array-length p1, p1

    .line 35
    if-ge p3, p1, :cond_2

    .line 36
    .line 37
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A:[F

    .line 41
    .line 42
    if-ltz p3, :cond_2

    .line 43
    .line 44
    array-length p4, p2

    .line 45
    if-ge p3, p4, :cond_2

    .line 46
    .line 47
    invoke-static {p1, p5, v0}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    sub-float/2addr v0, p1

    .line 52
    aput v0, p2, p3

    .line 53
    .line 54
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 55
    .line 56
    :cond_2
    :goto_0
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 57
    .line 58
    if-eqz p1, :cond_c

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    const p1, 0x7f0d046d

    .line 65
    .line 66
    .line 67
    if-ne p2, p1, :cond_4

    .line 68
    .line 69
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->S:Z

    .line 70
    .line 71
    if-eqz p1, :cond_c

    .line 72
    .line 73
    if-ltz p3, :cond_c

    .line 74
    .line 75
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 76
    .line 77
    array-length p1, p1

    .line 78
    if-ge p3, p1, :cond_c

    .line 79
    .line 80
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->x:Lׅ/bx;

    .line 81
    .line 82
    iget-object p2, p1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p2, [Lׅ/s70;

    .line 85
    .line 86
    aget-object p2, p2, p3

    .line 87
    .line 88
    invoke-virtual {p0, p4}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->H(I)I

    .line 89
    .line 90
    .line 91
    move-result p5

    .line 92
    iput p5, p2, Lׅ/s70;->А:I

    .line 93
    .line 94
    iget-object p1, p1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p1, [Lׅ/s70;

    .line 97
    .line 98
    aget-object p1, p1, p3

    .line 99
    .line 100
    invoke-virtual {p0, p4}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->K(I)I

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    iput p2, p1, Lׅ/s70;->A:I

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_4
    const p1, 0x7f0d046e

    .line 111
    .line 112
    .line 113
    if-eq p2, p1, :cond_b

    .line 114
    .line 115
    const p1, 0x7f0d046c

    .line 116
    .line 117
    .line 118
    if-eq p2, p1, :cond_b

    .line 119
    .line 120
    const p1, 0x7f0d046b

    .line 121
    .line 122
    .line 123
    if-ne p2, p1, :cond_5

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_5
    const p1, 0x7f0d00f6

    .line 127
    .line 128
    .line 129
    if-ne p2, p1, :cond_7

    .line 130
    .line 131
    const p1, 0x7f0d0106

    .line 132
    .line 133
    .line 134
    if-ne p3, p1, :cond_6

    .line 135
    .line 136
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    invoke-static {p1, p5, v0}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    iput p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f:F

    .line 145
    .line 146
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e:Z

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_6
    const p1, 0x7f0d0107

    .line 153
    .line 154
    .line 155
    if-ne p3, p1, :cond_c

    .line 156
    .line 157
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    invoke-static {p1, p5, v0}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    iput p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->g:F

    .line 166
    .line 167
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e:Z

    .line 168
    .line 169
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_7
    const p1, 0x7f0d00f7

    .line 174
    .line 175
    .line 176
    if-ne p2, p1, :cond_c

    .line 177
    .line 178
    const p1, 0x7f0d0108

    .line 179
    .line 180
    .line 181
    const/4 p2, 0x0

    .line 182
    if-ne p3, p1, :cond_9

    .line 183
    .line 184
    if-ne p4, v1, :cond_8

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_8
    const/4 v1, 0x0

    .line 188
    :goto_1
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->u:Z

    .line 189
    .line 190
    if-eq p1, v1, :cond_c

    .line 191
    .line 192
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->u:Z

    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_9
    const p1, 0x7f0d0109

    .line 199
    .line 200
    .line 201
    if-ne p3, p1, :cond_c

    .line 202
    .line 203
    if-ne p4, v1, :cond_a

    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_a
    const/4 v1, 0x0

    .line 207
    :goto_2
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :cond_b
    :goto_3
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->S:Z

    .line 212
    .line 213
    if-eqz p1, :cond_c

    .line 214
    .line 215
    if-ltz p3, :cond_c

    .line 216
    .line 217
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 218
    .line 219
    array-length p1, p1

    .line 220
    if-ge p3, p1, :cond_c

    .line 221
    .line 222
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 225
    .line 226
    .line 227
    :cond_c
    return-void

    .line 228
    :cond_d
    :goto_4
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->E:Lcom/maxmpz/widget/StateBus;

    .line 229
    .line 230
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c(Lcom/maxmpz/widget/StateBus;)V

    .line 231
    .line 232
    .line 233
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->w:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->D:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->D:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->E:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->a0:Lׅ/r70;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->А(Landroid/graphics/Canvas;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->l:Z

    .line 5
    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x17

    .line 11
    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    const-class v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i:I

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    if-lez v0, :cond_1

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v2, 0x0

    .line 31
    :goto_0
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setScrollable(Z)V

    .line 32
    .line 33
    .line 34
    iget v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setScrollX(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setScrollY(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollX(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollY(I)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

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
    const-class v2, Lcom/maxmpz/widget/player/FrequencyResponseScroller;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i:I

    .line 20
    .line 21
    iget-boolean v3, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->l:Z

    .line 22
    .line 23
    if-nez v3, :cond_2

    .line 24
    .line 25
    if-lez v2, :cond_2

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-virtual {p1, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    iget v4, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 38
    .line 39
    if-lez v4, :cond_1

    .line 40
    .line 41
    sget-object v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_BACKWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 42
    .line 43
    invoke-virtual {p1, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 44
    .line 45
    .line 46
    if-lt v0, v1, :cond_1

    .line 47
    .line 48
    invoke-static {}, Lׅ/l;->X()Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {p1, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    if-eqz v3, :cond_2

    .line 56
    .line 57
    iget v3, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 58
    .line 59
    if-ge v3, v2, :cond_2

    .line 60
    .line 61
    sget-object v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_FORWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 62
    .line 63
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 64
    .line 65
    .line 66
    if-lt v0, v1, :cond_2

    .line 67
    .line 68
    invoke-static {}, Lׅ/l;->x()Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->a0:Lׅ/r70;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sub-int/2addr p4, p2

    .line 6
    sub-int/2addr p5, p3

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2, p2, p4, p5}, Landroid/view/View;->layout(IIII)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->a:Lcom/maxmpz/widget/base/FastLayout;

    .line 2
    .line 3
    if-eqz p2, :cond_5

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    if-ne p1, p2, :cond_2

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-lez p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    iget p2, p2, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 17
    .line 18
    if-lez p2, :cond_1

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    :goto_1
    const/4 p2, 0x0

    .line 22
    goto :goto_2

    .line 23
    :cond_2
    const/4 p1, 0x0

    .line 24
    goto :goto_1

    .line 25
    :goto_2
    if-gez p1, :cond_3

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    :cond_3
    if-gez p2, :cond_4

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_4
    move p3, p2

    .line 32
    :goto_3
    iput p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j:I

    .line 33
    .line 34
    iput p3, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i:I

    .line 35
    .line 36
    :cond_5
    return-void
.end method

.method public final onMeasure(II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    add-int/2addr v2, v0

    .line 19
    invoke-static {v1, p1}, Landroid/view/View;->resolveSize(II)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-static {v2, p2}, Landroid/view/View;->resolveSize(II)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 8

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->N:Landroid/graphics/Path;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 9
    .line 10
    .line 11
    int-to-float v3, p1

    .line 12
    int-to-float v4, p2

    .line 13
    iget p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->Q:I

    .line 14
    .line 15
    int-to-float v5, p1

    .line 16
    sget-object v7, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    move v6, v5

    .line 21
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Path;->addRoundRect(FFFFFFLandroid/graphics/Path$Direction;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    iput-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->В()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->l:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    return v1

    .line 12
    :cond_0
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->z:Z

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    return v1

    .line 21
    :cond_1
    iget-object v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->F:Lׅ/t70;

    .line 22
    .line 23
    iget-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->с:Lׅ/en1;

    .line 24
    .line 25
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    iget-object v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->L:Lׅ/g31;

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v6, 0x1

    .line 33
    if-eqz v3, :cond_9

    .line 34
    .line 35
    if-eq v3, v6, :cond_6

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    if-eq v3, v2, :cond_2

    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    if-eq v3, v1, :cond_6

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->isPressed()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_5

    .line 49
    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    invoke-virtual {v1}, Lׅ/e5;->A()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_4

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 67
    .line 68
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    iget v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->n:F

    .line 73
    .line 74
    sub-float/2addr v3, v4

    .line 75
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    const/high16 v4, 0x40800000    # 4.0f

    .line 80
    .line 81
    mul-float v2, v2, v4

    .line 82
    .line 83
    cmpg-float v2, v3, v2

    .line 84
    .line 85
    if-gez v2, :cond_3

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    invoke-virtual {v1, v6, v6}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 89
    .line 90
    .line 91
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->n:F

    .line 96
    .line 97
    iget v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 98
    .line 99
    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->q:I

    .line 100
    .line 101
    return v6

    .line 102
    :cond_4
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->drawableHotspotChanged(FF)V

    .line 111
    .line 112
    .line 113
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    iget v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->n:F

    .line 118
    .line 119
    sub-float/2addr v1, v2

    .line 120
    iget v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->q:I

    .line 121
    .line 122
    iget v3, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->k:F

    .line 123
    .line 124
    div-float/2addr v1, v3

    .line 125
    float-to-int v1, v1

    .line 126
    add-int/2addr v2, v1

    .line 127
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->B(I)V

    .line 128
    .line 129
    .line 130
    :cond_5
    :goto_0
    return v6

    .line 131
    :cond_6
    invoke-virtual {v0}, Landroid/view/View;->isPressed()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_7

    .line 136
    .line 137
    invoke-virtual {v0, v5}, Landroid/view/View;->setPressed(Z)V

    .line 138
    .line 139
    .line 140
    :cond_7
    if-eqz v4, :cond_8

    .line 141
    .line 142
    invoke-virtual {v4}, Lׅ/g31;->В()V

    .line 143
    .line 144
    .line 145
    :cond_8
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v1, v5}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 150
    .line 151
    .line 152
    return v6

    .line 153
    :cond_9
    if-eqz v1, :cond_a

    .line 154
    .line 155
    invoke-virtual {v1}, Lׅ/e5;->B()Lׅ/e5;

    .line 156
    .line 157
    .line 158
    :cond_a
    if-eqz v4, :cond_b

    .line 159
    .line 160
    invoke-virtual {v4}, Lׅ/g31;->А()V

    .line 161
    .line 162
    .line 163
    :cond_b
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-interface {v1, v6}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 168
    .line 169
    .line 170
    if-eqz v2, :cond_c

    .line 171
    .line 172
    invoke-interface {v2}, Lׅ/en1;->E0()Lׅ/r61;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    instance-of v2, v1, Lׅ/fc;

    .line 177
    .line 178
    if-eqz v2, :cond_c

    .line 179
    .line 180
    check-cast v1, Lׅ/fc;

    .line 181
    .line 182
    invoke-virtual {v1}, Lׅ/fc;->x()V

    .line 183
    .line 184
    .line 185
    :cond_c
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->z:Z

    .line 186
    .line 187
    if-eqz v1, :cond_d

    .line 188
    .line 189
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    float-to-int v1, v1

    .line 194
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    float-to-int v2, v2

    .line 199
    iget-object v3, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 200
    .line 201
    invoke-virtual {v3, v1, v2}, Landroid/graphics/Rect;->contains(II)Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    goto :goto_1

    .line 206
    :cond_d
    const/4 v1, 0x0

    .line 207
    :goto_1
    if-eqz v1, :cond_e

    .line 208
    .line 209
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->drawableHotspotChanged(FF)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0, v6}, Landroid/view/View;->setPressed(Z)V

    .line 221
    .line 222
    .line 223
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->n:F

    .line 228
    .line 229
    iget v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 230
    .line 231
    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->q:I

    .line 232
    .line 233
    return v6

    .line 234
    :cond_e
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->z:Z

    .line 235
    .line 236
    if-eqz v1, :cond_13

    .line 237
    .line 238
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    int-to-float v2, v2

    .line 247
    const/4 v3, 0x0

    .line 248
    invoke-static {v1, v3, v2}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    const/high16 v2, 0x3f800000    # 1.0f

    .line 253
    .line 254
    invoke-static {v1, v3, v2}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    const v4, 0x3dcccccd    # 0.1f

    .line 259
    .line 260
    .line 261
    cmpg-float v4, v1, v4

    .line 262
    .line 263
    if-gez v4, :cond_f

    .line 264
    .line 265
    const/4 v2, 0x0

    .line 266
    goto :goto_2

    .line 267
    :cond_f
    const v4, 0x3f666666    # 0.9f

    .line 268
    .line 269
    .line 270
    cmpl-float v4, v1, v4

    .line 271
    .line 272
    if-lez v4, :cond_10

    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_10
    move v2, v1

    .line 276
    :goto_2
    iget v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i:I

    .line 277
    .line 278
    iget v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j:I

    .line 279
    .line 280
    sub-int/2addr v1, v4

    .line 281
    int-to-float v1, v1

    .line 282
    invoke-static {v2, v3, v1}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    iget-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->F:Lׅ/t70;

    .line 291
    .line 292
    if-nez v2, :cond_11

    .line 293
    .line 294
    new-instance v2, Lׅ/t70;

    .line 295
    .line 296
    invoke-direct {v2, v0}, Lׅ/t70;-><init>(Lcom/maxmpz/widget/player/FrequencyResponseScroller;)V

    .line 297
    .line 298
    .line 299
    iput-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->F:Lׅ/t70;

    .line 300
    .line 301
    new-instance v3, Landroid/view/animation/DecelerateInterpolator;

    .line 302
    .line 303
    const/high16 v4, 0x40000000    # 2.0f

    .line 304
    .line 305
    invoke-direct {v3, v4}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 306
    .line 307
    .line 308
    iput-object v3, v2, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 309
    .line 310
    :cond_11
    move-object v7, v2

    .line 311
    iput-boolean v5, v7, Lׅ/t70;->p:Z

    .line 312
    .line 313
    invoke-virtual {v7}, Lׅ/e5;->A()Z

    .line 314
    .line 315
    .line 316
    move-result v2

    .line 317
    if-eqz v2, :cond_12

    .line 318
    .line 319
    invoke-virtual {v7}, Lׅ/e5;->B()Lׅ/e5;

    .line 320
    .line 321
    .line 322
    :cond_12
    iput-boolean v6, v7, Lׅ/t70;->p:Z

    .line 323
    .line 324
    iget v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 325
    .line 326
    int-to-float v3, v2

    .line 327
    iput v3, v7, Lׅ/t70;->P:F

    .line 328
    .line 329
    sub-int/2addr v1, v2

    .line 330
    int-to-float v1, v1

    .line 331
    iput v1, v7, Lׅ/t70;->р:F

    .line 332
    .line 333
    const/16 v16, 0x0

    .line 334
    .line 335
    const-wide/16 v17, 0x0

    .line 336
    .line 337
    const-wide/16 v8, 0x15e

    .line 338
    .line 339
    const/4 v10, 0x1

    .line 340
    const/4 v11, 0x1

    .line 341
    const-wide/16 v12, 0x0

    .line 342
    .line 343
    const-wide/high16 v14, 0x3ff0000000000000L    # 1.0

    .line 344
    .line 345
    invoke-virtual/range {v7 .. v18}, Lׅ/e5;->Х(JZZDDZJ)Lׅ/e5;

    .line 346
    .line 347
    .line 348
    :cond_13
    invoke-virtual {v0, v6}, Landroid/view/View;->setPressed(Z)V

    .line 349
    .line 350
    .line 351
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->n:F

    .line 356
    .line 357
    iget v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 358
    .line 359
    iput v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->q:I

    .line 360
    .line 361
    return v6
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onVisibilityChanged(Landroid/view/View;I)V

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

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
    return-void
.end method

.method public final p([F[F)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    array-length v1, p1

    .line 5
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->С(I)V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A:[F

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v3, v1, :cond_1

    .line 12
    .line 13
    aget v4, p1, v3

    .line 14
    .line 15
    const/high16 v5, 0x3f800000    # 1.0f

    .line 16
    .line 17
    add-float/2addr v4, v5

    .line 18
    const/high16 v6, 0x40000000    # 2.0f

    .line 19
    .line 20
    div-float/2addr v4, v6

    .line 21
    sub-float/2addr v5, v4

    .line 22
    aput v5, v2, v3

    .line 23
    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->С(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    const/4 p1, 0x1

    .line 31
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 34
    .line 35
    .line 36
    array-length v1, p2

    .line 37
    const/4 v2, 0x2

    .line 38
    if-lt v1, v2, :cond_3

    .line 39
    .line 40
    aget v1, p2, v0

    .line 41
    .line 42
    invoke-virtual {p0, v1, p1}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->C(FZ)V

    .line 43
    .line 44
    .line 45
    aget v1, p2, p1

    .line 46
    .line 47
    invoke-virtual {p0, v1, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->C(FZ)V

    .line 48
    .line 49
    .line 50
    aget v1, p2, v0

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    cmpl-float v1, v1, v2

    .line 54
    .line 55
    if-lez v1, :cond_2

    .line 56
    .line 57
    aget p2, p2, p1

    .line 58
    .line 59
    cmpl-float p2, p2, v2

    .line 60
    .line 61
    if-lez p2, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->o(Z)V

    .line 68
    .line 69
    .line 70
    :cond_3
    :goto_1
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->u:Z

    .line 71
    .line 72
    if-eq p2, p1, :cond_4

    .line 73
    .line 74
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->u:Z

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 77
    .line 78
    .line 79
    :cond_4
    return-void
.end method

.method public final performAccessibilityAction(ILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public final setHorizontalScrollBarEnabled(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setVerticalScrollBarEnabled(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public final x(Lcom/maxmpz/widget/base/FastLayout;IIII)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->M:Lׅ/yy0;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v3, p3

    .line 8
    move v4, p4

    .line 9
    move v5, p5

    .line 10
    invoke-interface/range {v0 .. v5}, Lׅ/yy0;->x(Lcom/maxmpz/widget/base/FastLayout;IIII)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->a:Lcom/maxmpz/widget/base/FastLayout;

    .line 14
    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    if-ne v1, p1, :cond_2

    .line 18
    .line 19
    iget p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 20
    .line 21
    if-eq p1, v2, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->F:Lׅ/t70;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Lׅ/e5;->B()Lׅ/e5;

    .line 28
    .line 29
    .line 30
    :cond_1
    iput v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->В()V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final y(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final А(Landroid/graphics/Canvas;)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-boolean v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 6
    .line 7
    iget-boolean v3, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->l:Z

    .line 8
    .line 9
    iget v7, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->I:I

    .line 10
    .line 11
    iget v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->m:I

    .line 12
    .line 13
    iget-object v8, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->x:Lׅ/bx;

    .line 14
    .line 15
    iget-object v9, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->y:Landroid/graphics/Paint;

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    if-eqz v2, :cond_e

    .line 19
    .line 20
    iget-boolean v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->S:Z

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    if-eqz v2, :cond_8

    .line 24
    .line 25
    iget-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 26
    .line 27
    array-length v2, v2

    .line 28
    if-eqz v3, :cond_5

    .line 29
    .line 30
    const/16 v13, 0xa

    .line 31
    .line 32
    if-le v2, v13, :cond_5

    .line 33
    .line 34
    const/4 v14, 0x0

    .line 35
    const/4 v15, 0x0

    .line 36
    const/high16 v16, 0x40000000    # 2.0f

    .line 37
    .line 38
    :goto_0
    const/4 v11, 0x6

    .line 39
    if-ge v14, v2, :cond_2

    .line 40
    .line 41
    const/16 v17, 0x0

    .line 42
    .line 43
    iget-object v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 44
    .line 45
    aget-object v10, v10, v14

    .line 46
    .line 47
    invoke-virtual {v10}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 48
    .line 49
    .line 50
    move-result v12

    .line 51
    if-eq v12, v11, :cond_0

    .line 52
    .line 53
    iget v10, v10, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 54
    .line 55
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 56
    .line 57
    .line 58
    move-result v10

    .line 59
    cmpl-float v10, v10, v16

    .line 60
    .line 61
    if-ltz v10, :cond_1

    .line 62
    .line 63
    :cond_0
    iget-object v10, v8, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v10, [Lׅ/s70;

    .line 66
    .line 67
    aget-object v10, v10, v14

    .line 68
    .line 69
    iget-object v11, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 70
    .line 71
    aget-object v11, v11, v14

    .line 72
    .line 73
    invoke-virtual {v0, v10, v11}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->Р(Lׅ/s70;Lcom/maxmpz/dsp/data/Band;)Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    if-eqz v10, :cond_1

    .line 78
    .line 79
    add-int/lit8 v15, v15, 0x1

    .line 80
    .line 81
    :cond_1
    add-int/lit8 v14, v14, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    const/16 v17, 0x0

    .line 85
    .line 86
    if-ge v15, v13, :cond_6

    .line 87
    .line 88
    const/4 v10, 0x0

    .line 89
    :goto_1
    if-ge v10, v2, :cond_6

    .line 90
    .line 91
    iget-object v12, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 92
    .line 93
    aget-object v12, v12, v10

    .line 94
    .line 95
    invoke-virtual {v12}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 96
    .line 97
    .line 98
    move-result v14

    .line 99
    if-eq v14, v11, :cond_4

    .line 100
    .line 101
    iget v12, v12, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 102
    .line 103
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 104
    .line 105
    .line 106
    move-result v12

    .line 107
    cmpl-float v12, v12, v16

    .line 108
    .line 109
    if-ltz v12, :cond_3

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    iget-object v12, v8, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v12, [Lׅ/s70;

    .line 115
    .line 116
    aget-object v12, v12, v10

    .line 117
    .line 118
    iget-object v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 119
    .line 120
    aget-object v14, v14, v10

    .line 121
    .line 122
    invoke-virtual {v0, v12, v14}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->Р(Lׅ/s70;Lcom/maxmpz/dsp/data/Band;)Z

    .line 123
    .line 124
    .line 125
    move-result v12

    .line 126
    if-eqz v12, :cond_4

    .line 127
    .line 128
    add-int/lit8 v15, v15, 0x1

    .line 129
    .line 130
    if-lt v15, v13, :cond_4

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_4
    :goto_2
    add-int/lit8 v10, v10, 0x1

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    const/high16 v16, 0x40000000    # 2.0f

    .line 137
    .line 138
    const/16 v17, 0x0

    .line 139
    .line 140
    const/4 v10, 0x0

    .line 141
    :goto_3
    if-ge v10, v2, :cond_6

    .line 142
    .line 143
    iget-object v11, v8, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v11, [Lׅ/s70;

    .line 146
    .line 147
    aget-object v11, v11, v10

    .line 148
    .line 149
    iget-object v12, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 150
    .line 151
    aget-object v12, v12, v10

    .line 152
    .line 153
    invoke-virtual {v0, v11, v12}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->Р(Lׅ/s70;Lcom/maxmpz/dsp/data/Band;)Z

    .line 154
    .line 155
    .line 156
    add-int/lit8 v10, v10, 0x1

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_6
    :goto_4
    iput-object v6, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 160
    .line 161
    invoke-virtual {v9, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 162
    .line 163
    .line 164
    :cond_7
    :goto_5
    const/4 v2, 0x0

    .line 165
    goto/16 :goto_9

    .line 166
    .line 167
    :cond_8
    const/high16 v16, 0x40000000    # 2.0f

    .line 168
    .line 169
    const/16 v17, 0x0

    .line 170
    .line 171
    iget v2, v8, Lׅ/bx;->A:I

    .line 172
    .line 173
    if-eq v2, v5, :cond_9

    .line 174
    .line 175
    goto/16 :goto_8

    .line 176
    .line 177
    :cond_9
    iget-object v2, v8, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v2, [Lׅ/s70;

    .line 180
    .line 181
    aget-object v2, v2, v17

    .line 182
    .line 183
    iget-object v2, v2, Lׅ/s70;->В:Landroid/graphics/Path;

    .line 184
    .line 185
    iget-object v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A:[F

    .line 186
    .line 187
    array-length v11, v10

    .line 188
    if-gt v11, v5, :cond_a

    .line 189
    .line 190
    goto/16 :goto_8

    .line 191
    .line 192
    :cond_a
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 193
    .line 194
    .line 195
    move-result v12

    .line 196
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 197
    .line 198
    .line 199
    move-result v13

    .line 200
    sub-int/2addr v12, v13

    .line 201
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 202
    .line 203
    .line 204
    move-result v13

    .line 205
    sub-int/2addr v12, v13

    .line 206
    int-to-float v12, v12

    .line 207
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 208
    .line 209
    .line 210
    move-result v13

    .line 211
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    sub-int/2addr v13, v14

    .line 216
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 217
    .line 218
    .line 219
    move-result v14

    .line 220
    sub-int/2addr v13, v14

    .line 221
    sub-int/2addr v13, v7

    .line 222
    int-to-float v13, v13

    .line 223
    invoke-virtual {v2}, Landroid/graphics/Path;->rewind()V

    .line 224
    .line 225
    .line 226
    if-eq v4, v5, :cond_b

    .line 227
    .line 228
    add-int/lit8 v14, v11, -0x1

    .line 229
    .line 230
    int-to-float v14, v14

    .line 231
    div-float/2addr v12, v14

    .line 232
    aget v14, v10, v17

    .line 233
    .line 234
    mul-float v14, v14, v13

    .line 235
    .line 236
    const/4 v15, 0x0

    .line 237
    invoke-virtual {v2, v15, v14}, Landroid/graphics/Path;->moveTo(FF)V

    .line 238
    .line 239
    .line 240
    add-float v18, v12, v15

    .line 241
    .line 242
    move/from16 v21, v14

    .line 243
    .line 244
    move/from16 v24, v18

    .line 245
    .line 246
    const/4 v14, 0x1

    .line 247
    :goto_6
    if-ge v14, v11, :cond_c

    .line 248
    .line 249
    aget v18, v10, v14

    .line 250
    .line 251
    mul-float v23, v18, v13

    .line 252
    .line 253
    div-float v18, v12, v16

    .line 254
    .line 255
    sub-float v18, v24, v18

    .line 256
    .line 257
    sub-float v20, v18, v15

    .line 258
    .line 259
    add-float v22, v18, v15

    .line 260
    .line 261
    move/from16 v25, v23

    .line 262
    .line 263
    move-object/from16 v19, v2

    .line 264
    .line 265
    invoke-virtual/range {v19 .. v25}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 266
    .line 267
    .line 268
    add-float v24, v24, v12

    .line 269
    .line 270
    add-int/lit8 v14, v14, 0x1

    .line 271
    .line 272
    move/from16 v21, v23

    .line 273
    .line 274
    const/4 v15, 0x0

    .line 275
    goto :goto_6

    .line 276
    :cond_b
    add-int/lit8 v14, v11, -0x1

    .line 277
    .line 278
    int-to-float v14, v14

    .line 279
    div-float/2addr v13, v14

    .line 280
    aget v14, v10, v17

    .line 281
    .line 282
    mul-float v14, v14, v12

    .line 283
    .line 284
    sub-float v14, v12, v14

    .line 285
    .line 286
    const/4 v15, 0x0

    .line 287
    invoke-virtual {v2, v14, v15}, Landroid/graphics/Path;->moveTo(FF)V

    .line 288
    .line 289
    .line 290
    add-float v18, v13, v15

    .line 291
    .line 292
    move/from16 v20, v14

    .line 293
    .line 294
    move/from16 v25, v18

    .line 295
    .line 296
    const/4 v14, 0x1

    .line 297
    :goto_7
    if-ge v14, v11, :cond_c

    .line 298
    .line 299
    aget v18, v10, v14

    .line 300
    .line 301
    mul-float v18, v18, v12

    .line 302
    .line 303
    sub-float v22, v12, v18

    .line 304
    .line 305
    div-float v18, v13, v16

    .line 306
    .line 307
    sub-float v18, v25, v18

    .line 308
    .line 309
    sub-float v21, v18, v15

    .line 310
    .line 311
    add-float v23, v18, v15

    .line 312
    .line 313
    move/from16 v24, v22

    .line 314
    .line 315
    move-object/from16 v19, v2

    .line 316
    .line 317
    invoke-virtual/range {v19 .. v25}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 318
    .line 319
    .line 320
    add-float v25, v25, v13

    .line 321
    .line 322
    add-int/lit8 v14, v14, 0x1

    .line 323
    .line 324
    move/from16 v20, v22

    .line 325
    .line 326
    const/4 v15, 0x0

    .line 327
    goto :goto_7

    .line 328
    :cond_c
    :goto_8
    iget-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 329
    .line 330
    iget v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->b0:I

    .line 331
    .line 332
    if-nez v2, :cond_d

    .line 333
    .line 334
    if-eqz v10, :cond_d

    .line 335
    .line 336
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 341
    .line 342
    .line 343
    move-result v6

    .line 344
    sub-int/2addr v2, v6

    .line 345
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    sub-int/2addr v2, v6

    .line 350
    sub-int/2addr v2, v7

    .line 351
    new-instance v19, Landroid/graphics/LinearGradient;

    .line 352
    .line 353
    int-to-float v2, v2

    .line 354
    iget v6, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d0:I

    .line 355
    .line 356
    iget v11, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e0:I

    .line 357
    .line 358
    iget v12, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c0:I

    .line 359
    .line 360
    iget v13, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->R:I

    .line 361
    .line 362
    filled-new-array {v10, v12, v13, v6, v11}, [I

    .line 363
    .line 364
    .line 365
    move-result-object v24

    .line 366
    const/4 v6, 0x5

    .line 367
    new-array v6, v6, [F

    .line 368
    .line 369
    fill-array-data v6, :array_0

    .line 370
    .line 371
    .line 372
    sget-object v26, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 373
    .line 374
    const/16 v20, 0x0

    .line 375
    .line 376
    const/16 v21, 0x0

    .line 377
    .line 378
    const/16 v22, 0x0

    .line 379
    .line 380
    move/from16 v23, v2

    .line 381
    .line 382
    move-object/from16 v25, v6

    .line 383
    .line 384
    invoke-direct/range {v19 .. v26}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 385
    .line 386
    .line 387
    move-object/from16 v2, v19

    .line 388
    .line 389
    iput-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 390
    .line 391
    invoke-virtual {v9, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 392
    .line 393
    .line 394
    goto/16 :goto_5

    .line 395
    .line 396
    :cond_d
    if-nez v10, :cond_7

    .line 397
    .line 398
    if-eqz v2, :cond_7

    .line 399
    .line 400
    iput-object v6, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 401
    .line 402
    invoke-virtual {v9, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 403
    .line 404
    .line 405
    goto/16 :goto_5

    .line 406
    .line 407
    :goto_9
    iput-boolean v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 408
    .line 409
    goto :goto_a

    .line 410
    :cond_e
    const/high16 v16, 0x40000000    # 2.0f

    .line 411
    .line 412
    :goto_a
    iget-boolean v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e:Z

    .line 413
    .line 414
    iget-object v6, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->р:Landroid/graphics/Path;

    .line 415
    .line 416
    iget-object v10, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->P:Landroid/graphics/Path;

    .line 417
    .line 418
    iget v11, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->G:I

    .line 419
    .line 420
    if-eqz v2, :cond_13

    .line 421
    .line 422
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 423
    .line 424
    .line 425
    move-result v2

    .line 426
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 427
    .line 428
    .line 429
    move-result v12

    .line 430
    sub-int/2addr v2, v12

    .line 431
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 432
    .line 433
    .line 434
    move-result v12

    .line 435
    sub-int/2addr v2, v12

    .line 436
    int-to-float v2, v2

    .line 437
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 438
    .line 439
    .line 440
    move-result v12

    .line 441
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 442
    .line 443
    .line 444
    move-result v13

    .line 445
    sub-int/2addr v12, v13

    .line 446
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 447
    .line 448
    .line 449
    move-result v13

    .line 450
    sub-int/2addr v12, v13

    .line 451
    sub-int/2addr v12, v11

    .line 452
    int-to-float v12, v12

    .line 453
    invoke-virtual {v6}, Landroid/graphics/Path;->rewind()V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v10}, Landroid/graphics/Path;->rewind()V

    .line 457
    .line 458
    .line 459
    if-eq v4, v5, :cond_12

    .line 460
    .line 461
    if-eqz v3, :cond_f

    .line 462
    .line 463
    const v3, 0x3ecccccd    # 0.4f

    .line 464
    .line 465
    .line 466
    goto :goto_b

    .line 467
    :cond_f
    const v3, 0x3e99999a    # 0.3f

    .line 468
    .line 469
    .line 470
    :goto_b
    mul-float v3, v3, v2

    .line 471
    .line 472
    iget v13, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f:F

    .line 473
    .line 474
    const/high16 v14, 0x3f800000    # 1.0f

    .line 475
    .line 476
    const/4 v15, 0x0

    .line 477
    cmpl-float v18, v13, v15

    .line 478
    .line 479
    if-lez v18, :cond_10

    .line 480
    .line 481
    sub-float v13, v14, v13

    .line 482
    .line 483
    mul-float v13, v13, v12

    .line 484
    .line 485
    invoke-virtual {v6, v15, v13}, Landroid/graphics/Path;->moveTo(FF)V

    .line 486
    .line 487
    .line 488
    invoke-virtual {v10, v15, v13}, Landroid/graphics/Path;->moveTo(FF)V

    .line 489
    .line 490
    .line 491
    add-float v20, v3, v15

    .line 492
    .line 493
    move/from16 v22, v20

    .line 494
    .line 495
    move/from16 v24, v20

    .line 496
    .line 497
    move/from16 v25, v12

    .line 498
    .line 499
    move-object/from16 v19, v6

    .line 500
    .line 501
    move/from16 v23, v12

    .line 502
    .line 503
    move/from16 v21, v13

    .line 504
    .line 505
    invoke-virtual/range {v19 .. v25}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 506
    .line 507
    .line 508
    move/from16 v25, v23

    .line 509
    .line 510
    move-object/from16 v19, v10

    .line 511
    .line 512
    invoke-virtual/range {v19 .. v25}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 513
    .line 514
    .line 515
    move-object/from16 v12, v19

    .line 516
    .line 517
    move/from16 v10, v23

    .line 518
    .line 519
    invoke-virtual {v6, v15, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 520
    .line 521
    .line 522
    goto :goto_c

    .line 523
    :cond_10
    move/from16 v27, v12

    .line 524
    .line 525
    move-object v12, v10

    .line 526
    move/from16 v10, v27

    .line 527
    .line 528
    :goto_c
    iget v13, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->g:F

    .line 529
    .line 530
    cmpl-float v19, v13, v15

    .line 531
    .line 532
    if-lez v19, :cond_11

    .line 533
    .line 534
    sub-float/2addr v14, v13

    .line 535
    mul-float v14, v14, v10

    .line 536
    .line 537
    invoke-virtual {v6, v2, v14}, Landroid/graphics/Path;->moveTo(FF)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v12, v2, v14}, Landroid/graphics/Path;->moveTo(FF)V

    .line 541
    .line 542
    .line 543
    sub-float v20, v2, v3

    .line 544
    .line 545
    move/from16 v22, v20

    .line 546
    .line 547
    move/from16 v24, v20

    .line 548
    .line 549
    move/from16 v25, v10

    .line 550
    .line 551
    move-object/from16 v19, v6

    .line 552
    .line 553
    move/from16 v23, v10

    .line 554
    .line 555
    move/from16 v21, v14

    .line 556
    .line 557
    invoke-virtual/range {v19 .. v25}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 558
    .line 559
    .line 560
    move-object/from16 v10, v19

    .line 561
    .line 562
    move/from16 v25, v23

    .line 563
    .line 564
    move-object/from16 v19, v12

    .line 565
    .line 566
    invoke-virtual/range {v19 .. v25}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 567
    .line 568
    .line 569
    move/from16 v3, v23

    .line 570
    .line 571
    invoke-virtual {v10, v2, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 572
    .line 573
    .line 574
    :goto_d
    const/4 v13, 0x0

    .line 575
    goto :goto_f

    .line 576
    :cond_11
    :goto_e
    move-object v10, v6

    .line 577
    goto :goto_d

    .line 578
    :cond_12
    move-object v12, v10

    .line 579
    goto :goto_e

    .line 580
    :goto_f
    iput-boolean v13, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->e:Z

    .line 581
    .line 582
    goto :goto_10

    .line 583
    :cond_13
    move-object v12, v10

    .line 584
    const/4 v13, 0x0

    .line 585
    move-object v10, v6

    .line 586
    :goto_10
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 587
    .line 588
    .line 589
    iget-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->N:Landroid/graphics/Path;

    .line 590
    .line 591
    if-eqz v2, :cond_14

    .line 592
    .line 593
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 594
    .line 595
    .line 596
    :cond_14
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    int-to-float v2, v2

    .line 601
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 602
    .line 603
    .line 604
    move-result v3

    .line 605
    int-to-float v3, v3

    .line 606
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 610
    .line 611
    .line 612
    move-result v2

    .line 613
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 614
    .line 615
    .line 616
    move-result v3

    .line 617
    sub-int/2addr v2, v3

    .line 618
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 619
    .line 620
    .line 621
    move-result v3

    .line 622
    sub-int/2addr v2, v3

    .line 623
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 624
    .line 625
    .line 626
    move-result v3

    .line 627
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 628
    .line 629
    .line 630
    move-result v6

    .line 631
    sub-int/2addr v3, v6

    .line 632
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 633
    .line 634
    .line 635
    move-result v6

    .line 636
    sub-int/2addr v3, v6

    .line 637
    iget-object v6, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->Р:Landroid/graphics/Paint;

    .line 638
    .line 639
    if-eq v4, v5, :cond_15

    .line 640
    .line 641
    int-to-float v3, v3

    .line 642
    div-float v3, v3, v16

    .line 643
    .line 644
    const/4 v4, 0x0

    .line 645
    const/4 v5, 0x0

    .line 646
    int-to-float v4, v2

    .line 647
    const/4 v2, 0x0

    .line 648
    move v5, v3

    .line 649
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 650
    .line 651
    .line 652
    move-object/from16 v1, p1

    .line 653
    .line 654
    goto :goto_11

    .line 655
    :cond_15
    int-to-float v1, v2

    .line 656
    div-float v2, v1, v16

    .line 657
    .line 658
    const/4 v1, 0x0

    .line 659
    int-to-float v5, v3

    .line 660
    move v4, v2

    .line 661
    move-object/from16 v1, p1

    .line 662
    .line 663
    const/4 v3, 0x0

    .line 664
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 665
    .line 666
    .line 667
    :goto_11
    iget-boolean v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->t:Z

    .line 668
    .line 669
    iget-object v3, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->H:Landroid/graphics/Paint;

    .line 670
    .line 671
    if-eqz v2, :cond_18

    .line 672
    .line 673
    int-to-float v2, v11

    .line 674
    div-float v4, v2, v16

    .line 675
    .line 676
    const/4 v15, 0x0

    .line 677
    invoke-virtual {v1, v15, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 678
    .line 679
    .line 680
    iget-object v5, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->О:Landroid/graphics/Paint;

    .line 681
    .line 682
    invoke-virtual {v1, v10, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 683
    .line 684
    .line 685
    iget v5, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->s:I

    .line 686
    .line 687
    if-eqz v5, :cond_16

    .line 688
    .line 689
    if-lez v11, :cond_16

    .line 690
    .line 691
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 692
    .line 693
    .line 694
    invoke-virtual {v3, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v1, v12, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 698
    .line 699
    .line 700
    :cond_16
    iget-object v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->p:Landroid/graphics/Paint;

    .line 701
    .line 702
    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    .line 703
    .line 704
    .line 705
    move-result v5

    .line 706
    if-eqz v5, :cond_17

    .line 707
    .line 708
    invoke-virtual {v1, v12, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 709
    .line 710
    .line 711
    :cond_17
    neg-float v2, v4

    .line 712
    const/4 v15, 0x0

    .line 713
    invoke-virtual {v1, v15, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 714
    .line 715
    .line 716
    :cond_18
    iget-boolean v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->u:Z

    .line 717
    .line 718
    if-eqz v2, :cond_1d

    .line 719
    .line 720
    iget-boolean v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->S:Z

    .line 721
    .line 722
    if-eqz v2, :cond_19

    .line 723
    .line 724
    iget v7, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->J:I

    .line 725
    .line 726
    :cond_19
    int-to-float v2, v7

    .line 727
    div-float v2, v2, v16

    .line 728
    .line 729
    const/4 v15, 0x0

    .line 730
    invoke-virtual {v1, v15, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 731
    .line 732
    .line 733
    iget v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->r:I

    .line 734
    .line 735
    if-eqz v4, :cond_1a

    .line 736
    .line 737
    iget-boolean v5, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->S:Z

    .line 738
    .line 739
    if-nez v5, :cond_1a

    .line 740
    .line 741
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 742
    .line 743
    .line 744
    const/4 v4, 0x0

    .line 745
    :goto_12
    iget v5, v8, Lׅ/bx;->A:I

    .line 746
    .line 747
    if-ge v4, v5, :cond_1a

    .line 748
    .line 749
    iget-object v5, v8, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 750
    .line 751
    check-cast v5, [Lׅ/s70;

    .line 752
    .line 753
    aget-object v5, v5, v4

    .line 754
    .line 755
    iget-object v5, v5, Lׅ/s70;->В:Landroid/graphics/Path;

    .line 756
    .line 757
    invoke-virtual {v1, v5, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 758
    .line 759
    .line 760
    add-int/lit8 v4, v4, 0x1

    .line 761
    .line 762
    goto :goto_12

    .line 763
    :cond_1a
    const/4 v10, 0x0

    .line 764
    :goto_13
    iget v3, v8, Lׅ/bx;->A:I

    .line 765
    .line 766
    if-ge v10, v3, :cond_1c

    .line 767
    .line 768
    iget-object v3, v8, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 769
    .line 770
    check-cast v3, [Lׅ/s70;

    .line 771
    .line 772
    aget-object v3, v3, v10

    .line 773
    .line 774
    iget-boolean v4, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->S:Z

    .line 775
    .line 776
    if-eqz v4, :cond_1b

    .line 777
    .line 778
    iget v4, v3, Lׅ/s70;->A:I

    .line 779
    .line 780
    iget-object v5, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->K:Landroid/graphics/Paint;

    .line 781
    .line 782
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 783
    .line 784
    .line 785
    iget-object v4, v3, Lׅ/s70;->В:Landroid/graphics/Path;

    .line 786
    .line 787
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 788
    .line 789
    .line 790
    :cond_1b
    iget v4, v3, Lׅ/s70;->А:I

    .line 791
    .line 792
    invoke-virtual {v9, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 793
    .line 794
    .line 795
    iget-object v3, v3, Lׅ/s70;->В:Landroid/graphics/Path;

    .line 796
    .line 797
    invoke-virtual {v1, v3, v9}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 798
    .line 799
    .line 800
    add-int/lit8 v10, v10, 0x1

    .line 801
    .line 802
    goto :goto_13

    .line 803
    :cond_1c
    neg-float v2, v2

    .line 804
    const/4 v15, 0x0

    .line 805
    invoke-virtual {v1, v15, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 806
    .line 807
    .line 808
    :cond_1d
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 809
    .line 810
    .line 811
    return-void

    .line 812
    nop

    .line 813
    :array_0
    .array-data 4
        0x0
        0x3e800000    # 0.25f
        0x3f000000    # 0.5f
        0x3f400000    # 0.75f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final В()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_8

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->c:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-gtz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->о()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->i:I

    .line 22
    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->о()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    iget v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j:I

    .line 30
    .line 31
    int-to-float v2, v2

    .line 32
    int-to-float v3, v1

    .line 33
    div-float/2addr v2, v3

    .line 34
    const/high16 v4, 0x3f800000    # 1.0f

    .line 35
    .line 36
    cmpg-float v4, v2, v4

    .line 37
    .line 38
    if-gez v4, :cond_7

    .line 39
    .line 40
    iget-object v4, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    iput v5, v4, Landroid/graphics/Rect;->top:I

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    iput v6, v4, Landroid/graphics/Rect;->bottom:I

    .line 50
    .line 51
    int-to-float v0, v0

    .line 52
    mul-float v2, v2, v0

    .line 53
    .line 54
    float-to-int v2, v2

    .line 55
    div-float/2addr v0, v3

    .line 56
    iput v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->k:F

    .line 57
    .line 58
    iget v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->j:I

    .line 59
    .line 60
    sub-int/2addr v1, v0

    .line 61
    iget v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 62
    .line 63
    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    int-to-float v0, v0

    .line 72
    iget v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->k:F

    .line 73
    .line 74
    mul-float v0, v0, v1

    .line 75
    .line 76
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    add-int/2addr v2, v0

    .line 81
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->z:Z

    .line 82
    .line 83
    const/4 v3, 0x1

    .line 84
    if-eqz v1, :cond_6

    .line 85
    .line 86
    iget-object v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->g0:Lׅ/К;

    .line 87
    .line 88
    invoke-virtual {v1}, Lׅ/e5;->A()Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_5

    .line 93
    .line 94
    iget v5, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->C:I

    .line 95
    .line 96
    if-ne v5, v0, :cond_4

    .line 97
    .line 98
    iget v5, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->С:I

    .line 99
    .line 100
    if-eq v5, v2, :cond_3

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    return-void

    .line 104
    :cond_4
    :goto_0
    invoke-virtual {v1}, Lׅ/e5;->B()Lׅ/e5;

    .line 105
    .line 106
    .line 107
    :cond_5
    sub-int v5, v2, v0

    .line 108
    .line 109
    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    sub-int/2addr v5, v6

    .line 114
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-le v5, v3, :cond_6

    .line 119
    .line 120
    invoke-virtual {v1}, Lׅ/e5;->B()Lׅ/e5;

    .line 121
    .line 122
    .line 123
    iput v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->C:I

    .line 124
    .line 125
    iput v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->С:I

    .line 126
    .line 127
    iget v0, v4, Landroid/graphics/Rect;->left:I

    .line 128
    .line 129
    iput v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->о:I

    .line 130
    .line 131
    iget v0, v4, Landroid/graphics/Rect;->right:I

    .line 132
    .line 133
    iput v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->o:I

    .line 134
    .line 135
    const-wide/16 v4, 0xfa

    .line 136
    .line 137
    invoke-virtual {v1, v4, v5, v3}, Lׅ/e5;->x(JZ)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_6
    iput v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->C:I

    .line 142
    .line 143
    iput v0, v4, Landroid/graphics/Rect;->left:I

    .line 144
    .line 145
    iput v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->С:I

    .line 146
    .line 147
    iput v2, v4, Landroid/graphics/Rect;->right:I

    .line 148
    .line 149
    iput-boolean v3, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->z:Z

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->с()V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_7
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->о()V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_8
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->о()V

    .line 160
    .line 161
    .line 162
    return-void
.end method

.method public final К(Lׅ/fn1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->b:Lׅ/fn1;

    .line 2
    .line 3
    return-void
.end method

.method public final Н(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final О(Lׅ/en1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->с:Lׅ/en1;

    .line 2
    .line 3
    return-void
.end method

.method public final Р(Lׅ/s70;Lcom/maxmpz/dsp/data/Band;)Z
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v2, Lcom/maxmpz/dsp/data/Band;->K:I

    .line 8
    .line 9
    iget v4, v1, Lׅ/s70;->х:I

    .line 10
    .line 11
    if-le v3, v4, :cond_a

    .line 12
    .line 13
    iput v3, v1, Lׅ/s70;->х:I

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    sub-int/2addr v3, v4

    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    sub-int/2addr v3, v4

    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    sub-int/2addr v4, v6

    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    sub-int/2addr v4, v6

    .line 43
    iget v6, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->J:I

    .line 44
    .line 45
    sub-int/2addr v4, v6

    .line 46
    int-to-float v4, v4

    .line 47
    const/high16 v7, 0x40000000    # 2.0f

    .line 48
    .line 49
    div-float v7, v4, v7

    .line 50
    .line 51
    const/high16 v8, 0x41f00000    # 30.0f

    .line 52
    .line 53
    div-float v8, v4, v8

    .line 54
    .line 55
    neg-float v8, v8

    .line 56
    invoke-virtual {v2}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    const/4 v10, 0x6

    .line 61
    const/4 v11, 0x1

    .line 62
    if-ne v9, v10, :cond_0

    .line 63
    .line 64
    const/4 v9, 0x1

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/4 v9, 0x0

    .line 67
    :goto_0
    if-eqz v9, :cond_1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    move v4, v7

    .line 71
    :goto_1
    neg-int v10, v6

    .line 72
    int-to-float v10, v10

    .line 73
    iget-object v1, v1, Lׅ/s70;->В:Landroid/graphics/Path;

    .line 74
    .line 75
    invoke-virtual {v1}, Landroid/graphics/Path;->rewind()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v10, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 79
    .line 80
    .line 81
    iget-boolean v12, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->l:Z

    .line 82
    .line 83
    if-eqz v12, :cond_2

    .line 84
    .line 85
    const/4 v12, 0x4

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    const/4 v12, 0x2

    .line 88
    :goto_2
    div-int v13, v3, v12

    .line 89
    .line 90
    iget-object v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->B:[F

    .line 91
    .line 92
    iget v15, v2, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 93
    .line 94
    const/high16 v16, 0x41700000    # 15.0f

    .line 95
    .line 96
    mul-float v20, v15, v16

    .line 97
    .line 98
    if-eqz v14, :cond_4

    .line 99
    .line 100
    array-length v15, v14

    .line 101
    if-ge v15, v13, :cond_3

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_3
    :goto_3
    move-object/from16 v21, v14

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_4
    :goto_4
    new-array v14, v13, [F

    .line 108
    .line 109
    iput-object v14, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->B:[F

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :goto_5
    invoke-virtual {v2}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 113
    .line 114
    .line 115
    move-result v14

    .line 116
    invoke-virtual {v2}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 117
    .line 118
    .line 119
    move-result v15

    .line 120
    invoke-virtual {v2}, Lcom/maxmpz/dsp/data/Band;->А()F

    .line 121
    .line 122
    .line 123
    move-result v16

    .line 124
    const/high16 v17, 0x41a00000    # 20.0f

    .line 125
    .line 126
    const v18, 0x46bb8000    # 24000.0f

    .line 127
    .line 128
    .line 129
    move/from16 v19, v13

    .line 130
    .line 131
    const v13, 0xbb80

    .line 132
    .line 133
    .line 134
    invoke-static/range {v13 .. v21}, Lcom/maxmpz/audioplayer/equalizer/Coefs;->native_filter_evaluate_freqs(IIIFFFIF[F)V

    .line 135
    .line 136
    .line 137
    move/from16 v2, v19

    .line 138
    .line 139
    move v14, v7

    .line 140
    const/4 v13, 0x0

    .line 141
    const/4 v15, 0x1

    .line 142
    :goto_6
    if-ge v13, v2, :cond_9

    .line 143
    .line 144
    aget v14, v21, v13

    .line 145
    .line 146
    const/16 v16, 0x0

    .line 147
    .line 148
    mul-int v5, v13, v12

    .line 149
    .line 150
    int-to-float v5, v5

    .line 151
    if-nez v13, :cond_5

    .line 152
    .line 153
    mul-float v14, v14, v8

    .line 154
    .line 155
    add-float/2addr v14, v7

    .line 156
    invoke-virtual {v1, v10, v14}, Landroid/graphics/Path;->lineTo(FF)V

    .line 157
    .line 158
    .line 159
    goto :goto_8

    .line 160
    :cond_5
    if-nez v9, :cond_8

    .line 161
    .line 162
    invoke-static {v14}, Ljava/lang/Math;->abs(F)F

    .line 163
    .line 164
    .line 165
    move-result v17

    .line 166
    const v18, 0x3da3d70a    # 0.08f

    .line 167
    .line 168
    .line 169
    cmpl-float v17, v17, v18

    .line 170
    .line 171
    if-lez v17, :cond_6

    .line 172
    .line 173
    goto :goto_7

    .line 174
    :cond_6
    if-eqz v15, :cond_7

    .line 175
    .line 176
    invoke-virtual {v1, v5, v7}, Landroid/graphics/Path;->lineTo(FF)V

    .line 177
    .line 178
    .line 179
    move v14, v7

    .line 180
    const/4 v15, 0x0

    .line 181
    goto :goto_8

    .line 182
    :cond_7
    invoke-virtual {v1, v5, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 183
    .line 184
    .line 185
    move v14, v7

    .line 186
    goto :goto_8

    .line 187
    :cond_8
    :goto_7
    mul-float v14, v14, v8

    .line 188
    .line 189
    add-float/2addr v14, v7

    .line 190
    invoke-virtual {v1, v5, v14}, Landroid/graphics/Path;->lineTo(FF)V

    .line 191
    .line 192
    .line 193
    const/4 v15, 0x1

    .line 194
    :goto_8
    add-int/lit8 v13, v13, 0x1

    .line 195
    .line 196
    goto :goto_6

    .line 197
    :cond_9
    add-int/2addr v3, v6

    .line 198
    int-to-float v2, v3

    .line 199
    invoke-virtual {v1, v2, v14}, Landroid/graphics/Path;->lineTo(FF)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 203
    .line 204
    .line 205
    return v11

    .line 206
    :cond_a
    const/16 v16, 0x0

    .line 207
    .line 208
    return v16
.end method

.method public final С(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->S:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A:[F

    .line 5
    .line 6
    array-length v1, v1

    .line 7
    if-eq v1, p1, :cond_0

    .line 8
    .line 9
    new-array p1, p1, [F

    .line 10
    .line 11
    iput-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A:[F

    .line 12
    .line 13
    :cond_0
    new-instance p1, Lׅ/s70;

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    invoke-direct {p1, v1}, Lׅ/s70;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iget v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->R:I

    .line 20
    .line 21
    iput v1, p1, Lׅ/s70;->А:I

    .line 22
    .line 23
    iget-object v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->x:Lׅ/bx;

    .line 24
    .line 25
    invoke-virtual {v1}, Lׅ/bx;->clear()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 32
    .line 33
    array-length p1, p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    new-array p1, v0, [Lcom/maxmpz/dsp/data/Band;

    .line 37
    .line 38
    iput-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 39
    .line 40
    :cond_1
    iget p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->I:I

    .line 41
    .line 42
    int-to-float p1, p1

    .line 43
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->y:Landroid/graphics/Paint;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final Х()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final о()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->z:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->g0:Lׅ/К;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->z:Z

    .line 12
    .line 13
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->W:Lׅ/u70;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/16 v1, 0x8

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final р([Lcom/maxmpz/dsp/data/Band;I)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_b

    .line 4
    .line 5
    array-length v2, p1

    .line 6
    sub-int v3, v2, p2

    .line 7
    .line 8
    if-lez v3, :cond_b

    .line 9
    .line 10
    aget-object v4, p1, p2

    .line 11
    .line 12
    iget-boolean v4, v4, Lcom/maxmpz/dsp/data/Band;->х:Z

    .line 13
    .line 14
    if-eqz v4, :cond_a

    .line 15
    .line 16
    if-lez p2, :cond_0

    .line 17
    .line 18
    array-length v2, p1

    .line 19
    if-ge p2, v2, :cond_0

    .line 20
    .line 21
    array-length v2, p1

    .line 22
    invoke-static {p1, p2, v2}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, [Lcom/maxmpz/dsp/data/Band;

    .line 27
    .line 28
    :cond_0
    iput-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->T:[Lcom/maxmpz/dsp/data/Band;

    .line 29
    .line 30
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->S:Z

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    iput-object p2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->f0:Landroid/graphics/LinearGradient;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->y:Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 38
    .line 39
    .line 40
    array-length v3, p1

    .line 41
    iget-object v4, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->x:Lׅ/bx;

    .line 42
    .line 43
    iget v5, v4, Lׅ/bx;->A:I

    .line 44
    .line 45
    if-le v5, v3, :cond_4

    .line 46
    .line 47
    if-gt v5, v3, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move v5, v3

    .line 51
    :goto_0
    iget v6, v4, Lׅ/bx;->A:I

    .line 52
    .line 53
    if-ge v5, v6, :cond_2

    .line 54
    .line 55
    iget-object v6, v4, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 56
    .line 57
    aput-object p2, v6, v5

    .line 58
    .line 59
    add-int/lit8 v5, v5, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    iput v3, v4, Lׅ/bx;->A:I

    .line 63
    .line 64
    :goto_1
    iget-object p2, v4, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 65
    .line 66
    array-length p2, p2

    .line 67
    if-le v3, p2, :cond_3

    .line 68
    .line 69
    const/16 p2, 0x8

    .line 70
    .line 71
    invoke-static {p2, v3}, Ljava/lang/Math;->max(II)I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    invoke-virtual {v4, p2}, Lׅ/bx;->x(I)[Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    :cond_3
    iput v3, v4, Lׅ/bx;->A:I

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_4
    :goto_2
    if-ge v5, v3, :cond_5

    .line 82
    .line 83
    new-instance p2, Lׅ/s70;

    .line 84
    .line 85
    aget-object v6, p1, v5

    .line 86
    .line 87
    iget v6, v6, Lcom/maxmpz/dsp/data/Band;->Х:I

    .line 88
    .line 89
    invoke-direct {p2, v6}, Lׅ/s70;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, p2}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    add-int/lit8 v5, v5, 0x1

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    :goto_3
    const/4 p2, 0x0

    .line 99
    :goto_4
    if-ge p2, v3, :cond_8

    .line 100
    .line 101
    aget-object v5, p1, p2

    .line 102
    .line 103
    iget-object v6, v4, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v6, [Lׅ/s70;

    .line 106
    .line 107
    aget-object v7, v6, p2

    .line 108
    .line 109
    iget v8, v5, Lcom/maxmpz/dsp/data/Band;->Х:I

    .line 110
    .line 111
    iget v9, v7, Lׅ/s70;->B:I

    .line 112
    .line 113
    if-ne v8, v9, :cond_6

    .line 114
    .line 115
    iget v9, v5, Lcom/maxmpz/dsp/data/Band;->K:I

    .line 116
    .line 117
    iget v7, v7, Lׅ/s70;->х:I

    .line 118
    .line 119
    if-le v9, v7, :cond_7

    .line 120
    .line 121
    :cond_6
    new-instance v7, Lׅ/s70;

    .line 122
    .line 123
    invoke-direct {v7, v8}, Lׅ/s70;-><init>(I)V

    .line 124
    .line 125
    .line 126
    aput-object v7, v6, p2

    .line 127
    .line 128
    iget v5, v5, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 129
    .line 130
    invoke-virtual {p0, v5}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->H(I)I

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    iput v6, v7, Lׅ/s70;->А:I

    .line 135
    .line 136
    invoke-virtual {p0, v5}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->K(I)I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    iput v5, v7, Lׅ/s70;->A:I

    .line 141
    .line 142
    :cond_7
    add-int/lit8 p2, p2, 0x1

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_8
    iget-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A:[F

    .line 146
    .line 147
    array-length p1, p1

    .line 148
    if-eqz p1, :cond_9

    .line 149
    .line 150
    new-array p1, v0, [F

    .line 151
    .line 152
    iput-object p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A:[F

    .line 153
    .line 154
    :cond_9
    iget p1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->J:I

    .line 155
    .line 156
    int-to-float p1, p1

    .line 157
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 158
    .line 159
    .line 160
    goto :goto_6

    .line 161
    :cond_a
    invoke-virtual {p0, v3}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->С(I)V

    .line 162
    .line 163
    .line 164
    move v0, p2

    .line 165
    :goto_5
    if-ge v0, v2, :cond_c

    .line 166
    .line 167
    iget-object v3, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A:[F

    .line 168
    .line 169
    sub-int v4, v0, p2

    .line 170
    .line 171
    aget-object v5, p1, v0

    .line 172
    .line 173
    iget v5, v5, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 174
    .line 175
    const/high16 v6, -0x40800000    # -1.0f

    .line 176
    .line 177
    const/high16 v7, 0x3f800000    # 1.0f

    .line 178
    .line 179
    invoke-static {v5, v6, v7}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    sub-float/2addr v7, v5

    .line 184
    aput v7, v3, v4

    .line 185
    .line 186
    add-int/lit8 v0, v0, 0x1

    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_b
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->С(I)V

    .line 190
    .line 191
    .line 192
    :cond_c
    :goto_6
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->В()V

    .line 193
    .line 194
    .line 195
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->d:Z

    .line 196
    .line 197
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->A()V

    .line 198
    .line 199
    .line 200
    return-void
.end method

.method public final с()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->W:Lׅ/u70;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 14
    .line 15
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 16
    .line 17
    add-int/2addr v1, v3

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    iget v4, v2, Landroid/graphics/Rect;->top:I

    .line 23
    .line 24
    add-int/2addr v3, v4

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    iget v5, v2, Landroid/graphics/Rect;->right:I

    .line 30
    .line 31
    add-int/2addr v4, v5

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 37
    .line 38
    add-int/2addr v5, v2

    .line 39
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/view/View;->layout(IIII)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final у()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final х(Lׅ/ok0;)V
    .locals 0

    .line 1
    return-void
.end method
