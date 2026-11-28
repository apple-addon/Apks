.class public Lcom/maxmpz/widget/base/FastTextView;
.super Lcom/maxmpz/widget/base/NonOverlappingView;
.source "_"

# interfaces
.implements Lׅ/fm1;
.implements Lׅ/hm1;
.implements Lׅ/jm1;
.implements Lׅ/pl;
.implements Lׅ/c30;
.implements Lׅ/d30;
.implements Lׅ/p02;
.implements Lׅ/zv;


# static fields
.field public static final r0:Z

.field public static final s0:[F

.field public static final t0:Landroid/graphics/Rect;

.field public static final u0:Lׅ/s02;

.field public static final v0:Lׅ/n30;


# instance fields
.field public final A:I

.field public B:Landroid/content/res/ColorStateList;

.field public C:Landroid/content/res/ColorStateList;

.field public D:[Lׅ/p30;

.field public E:[F

.field public F:I

.field public G:I

.field public H:I

.field public I:I

.field public final J:I

.field public K:I

.field public final L:I

.field public final M:I

.field public final N:Landroid/graphics/Paint;

.field public O:I

.field public final P:I

.field public Q:I

.field public R:Landroid/database/CharArrayBuffer;

.field public S:I

.field public T:Z

.field public U:I

.field public V:I

.field public final W:I

.field public final a:F

.field public final a0:I

.field public b:I

.field public b0:Z

.field public final c:F

.field public c0:Z

.field public final d:Z

.field public d0:Z

.field public final e:Z

.field public e0:Z

.field public final f:Z

.field public f0:I

.field public final g:Z

.field public g0:Lׅ/h4;

.field public h:Lׅ/n30;

.field public h0:F

.field public i:Lׅ/n30;

.field public i0:F

.field public final j:Ljava/util/Locale;

.field public final j0:Landroid/graphics/Paint;

.field public k:I

.field public k0:Lׅ/n30;

.field public l:I

.field public l0:Landroid/graphics/drawable/Drawable;

.field public m:Z

.field public m0:I

.field public n:I

.field public n0:I

.field public final o:Landroid/graphics/PorterDuff$Mode;

.field public o0:I

.field public p:I

.field public p0:Lׅ/o30;

.field public q:I

.field public q0:Lׅ/q30;

.field public r:I

.field public s:I

.field public t:I

.field public u:I

.field public v:F

.field public w:I

.field public x:I

.field public y:Z

.field public z:I

.field public О:I

.field public final Р:Z

.field public final С:Z

.field public final о:I

.field public final р:I

.field public final с:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    sput-boolean v0, Lcom/maxmpz/widget/base/FastTextView;->r0:Z

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    new-array v0, v0, [F

    .line 15
    .line 16
    sput-object v0, Lcom/maxmpz/widget/base/FastTextView;->s0:[F

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/Rect;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/maxmpz/widget/base/FastTextView;->t0:Landroid/graphics/Rect;

    .line 24
    .line 25
    new-instance v0, Lׅ/s02;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/graphics/Paint$FontMetricsInt;-><init>()V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/maxmpz/widget/base/FastTextView;->u0:Lׅ/s02;

    .line 31
    .line 32
    new-instance v0, Lׅ/n30;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {v0, v1, v2}, Lׅ/n30;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lcom/maxmpz/widget/base/FastTextView;->v0:Lׅ/n30;

    .line 39
    .line 40
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 86
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 87
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 19

    move-object/from16 v0, p0

    .line 1
    invoke-direct/range {p0 .. p4}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/high16 v1, -0x80000000

    .line 2
    iput v1, v0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 3
    new-instance v1, Lׅ/p30;

    .line 4
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x1

    .line 5
    new-array v3, v2, [Lׅ/p30;

    const/4 v4, 0x0

    aput-object v1, v3, v4

    iput-object v3, v0, Lcom/maxmpz/widget/base/FastTextView;->D:[Lׅ/p30;

    const/4 v1, -0x1

    .line 6
    iput v1, v0, Lcom/maxmpz/widget/base/FastTextView;->F:I

    .line 7
    new-instance v8, Landroid/graphics/Paint;

    invoke-direct {v8}, Landroid/graphics/Paint;-><init>()V

    iput-object v8, v0, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    const/high16 v3, 0x3f800000    # 1.0f

    .line 8
    iput v3, v0, Lcom/maxmpz/widget/base/FastTextView;->i0:F

    .line 9
    sget-object v5, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    invoke-virtual {v8, v5}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 10
    sget-object v9, Lcom/maxmpz/widget/base/FastTextView;->u0:Lׅ/s02;

    iput v4, v9, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 11
    iput v4, v9, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    iput v4, v9, Landroid/graphics/Paint$FontMetricsInt;->leading:I

    iput v4, v9, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    iput v4, v9, Landroid/graphics/Paint$FontMetricsInt;->top:I

    .line 12
    iput-boolean v4, v9, Lׅ/s02;->В:Z

    const/4 v5, 0x0

    .line 13
    iput v5, v9, Lׅ/s02;->B:F

    const/4 v6, 0x0

    .line 14
    iput-object v6, v9, Lׅ/s02;->А:Ljava/lang/CharSequence;

    .line 15
    iput-object v6, v9, Lׅ/s02;->A:Landroid/graphics/Typeface;

    .line 16
    iput v4, v9, Lׅ/s02;->х:I

    move-object v7, v6

    .line 17
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    .line 18
    sget-object v10, Lׅ/m91;->s:[I

    move-object/from16 v11, p2

    move/from16 v12, p3

    move/from16 v13, p4

    invoke-virtual {v6, v11, v10, v12, v13}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v10

    const/16 v16, 0x14

    const/16 v17, 0x22

    move-object v11, v7

    move-object v7, v10

    const/4 v10, 0x2

    move-object v12, v11

    const/4 v11, 0x3

    move-object v13, v12

    const/4 v12, 0x5

    move-object v14, v13

    const/4 v13, 0x4

    move-object v15, v14

    const/16 v14, 0x15

    move-object/from16 v18, v15

    const/4 v15, 0x6

    move-object/from16 v5, p1

    move-object/from16 v3, v18

    .line 19
    invoke-static/range {v5 .. v17}, Lׅ/t02;->y(Landroid/content/Context;Landroid/content/res/Resources$Theme;Landroid/content/res/TypedArray;Landroid/graphics/Paint;Lׅ/s02;IIIIIIII)Landroid/content/res/ColorStateList;

    move-result-object v6

    .line 20
    iget v5, v9, Landroid/graphics/Paint$FontMetricsInt;->top:I

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->L:I

    .line 21
    iget v5, v9, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->M:I

    const/16 v5, 0x8

    const/16 v8, 0x33

    .line 22
    invoke-virtual {v7, v5, v8}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    const/16 v5, 0xe

    .line 23
    invoke-virtual {v7, v5, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    const/16 v5, 0xd

    const v8, 0x7fffffff

    .line 24
    invoke-virtual {v7, v5, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    .line 25
    :goto_0
    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->H:I

    const/16 v5, 0x21

    .line 26
    invoke-virtual {v7, v5, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v5

    iput-boolean v5, v0, Lcom/maxmpz/widget/base/FastTextView;->Р:Z

    const/16 v5, 0x10

    .line 27
    invoke-virtual {v7, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->О:I

    const/16 v5, 0x18

    .line 28
    invoke-virtual {v7, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->O:I

    const/16 v5, 0x20

    .line 29
    invoke-virtual {v7, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->о:I

    const/16 v5, 0x1b

    .line 30
    invoke-virtual {v7, v5, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->P:I

    const/16 v5, 0x1c

    .line 31
    invoke-virtual {v7, v5, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->р:I

    const/16 v5, 0x29

    .line 32
    invoke-virtual {v7, v5, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v5

    iput-boolean v5, v0, Lcom/maxmpz/widget/base/FastTextView;->e:Z

    .line 33
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x17

    const/16 v10, 0x1a

    if-lt v5, v8, :cond_1

    invoke-virtual {v7, v10}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    goto :goto_1

    :cond_1
    move-object/from16 v5, p1

    .line 34
    invoke-static {v10, v5, v7}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v5

    .line 35
    :goto_1
    iput-object v5, v0, Lcom/maxmpz/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    if-eqz v5, :cond_2

    const/16 v5, 0x25

    .line 36
    invoke-virtual {v7, v5, v4}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v5

    .line 37
    sget-object v10, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 38
    invoke-static {v5, v10}, Lcom/maxmpz/utils/AUtils;->r(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v5

    iput-object v5, v0, Lcom/maxmpz/widget/base/FastTextView;->o:Landroid/graphics/PorterDuff$Mode;

    :cond_2
    const/16 v5, 0x16

    .line 39
    invoke-static {v7, v5, v3}, Lcom/maxmpz/widget/base/FastTextView;->j(Landroid/content/res/TypedArray;ILׅ/n30;)Lׅ/n30;

    move-result-object v5

    iput-object v5, v0, Lcom/maxmpz/widget/base/FastTextView;->h:Lׅ/n30;

    const/16 v5, 0x11

    .line 40
    invoke-static {v7, v5, v3}, Lcom/maxmpz/widget/base/FastTextView;->j(Landroid/content/res/TypedArray;ILׅ/n30;)Lׅ/n30;

    move-result-object v3

    if-eqz v3, :cond_4

    .line 41
    iget-object v5, v3, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    if-nez v5, :cond_3

    .line 42
    iput-object v3, v0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    goto :goto_2

    .line 43
    :cond_3
    invoke-virtual {v0, v3, v2, v4}, Lcom/maxmpz/widget/base/FastTextView;->u(Lׅ/n30;ZZ)Z

    .line 44
    :cond_4
    :goto_2
    invoke-virtual {v7, v8, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    .line 45
    iput-boolean v3, v0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    if-eqz v3, :cond_5

    const/4 v3, -0x1

    goto :goto_3

    :cond_5
    const/4 v3, 0x0

    :goto_3
    const/16 v5, 0x19

    .line 46
    invoke-virtual {v7, v5, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    iput v3, v0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    const/4 v3, 0x7

    .line 47
    invoke-virtual {v7, v3, v4}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    iput v3, v0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 48
    iget-boolean v3, v9, Lׅ/s02;->В:Z

    if-nez v3, :cond_6

    const/16 v3, 0xf

    invoke-virtual {v7, v3, v4}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    const/4 v5, 0x3

    if-ne v3, v5, :cond_7

    .line 49
    :cond_6
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v3

    iput-object v3, v0, Lcom/maxmpz/widget/base/FastTextView;->j:Ljava/util/Locale;

    :cond_7
    const/16 v3, 0xa

    .line 50
    invoke-virtual {v7, v3, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->W:I

    const/16 v5, 0xb

    .line 51
    invoke-virtual {v7, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->a0:I

    const v5, 0x3f333333    # 0.7f

    .line 52
    invoke-virtual {v7, v2, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->c:F

    const/16 v5, 0x13

    const/high16 v8, 0x3f800000    # 1.0f

    .line 53
    invoke-virtual {v7, v5, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    const/16 v8, 0x12

    .line 54
    invoke-virtual {v7, v8, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v8

    .line 55
    invoke-virtual {v7, v4, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v10

    if-nez v10, :cond_8

    .line 56
    invoke-virtual {v0, v4}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    :cond_8
    const/16 v10, 0x1d

    .line 57
    invoke-virtual {v7, v10, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v10

    iput-boolean v10, v0, Lcom/maxmpz/widget/base/FastTextView;->С:Z

    const/16 v10, 0x1f

    .line 58
    invoke-virtual {v7, v10, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v10

    iput-boolean v10, v0, Lcom/maxmpz/widget/base/FastTextView;->с:Z

    const/16 v10, 0x24

    .line 59
    invoke-virtual {v7, v10, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v10

    int-to-float v10, v10

    iput v10, v0, Lcom/maxmpz/widget/base/FastTextView;->a:F

    const/16 v10, 0x26

    .line 60
    invoke-virtual {v7, v10, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v10

    if-eqz v10, :cond_9

    goto :goto_4

    :cond_9
    const/4 v1, 0x0

    :goto_4
    iput v1, v0, Lcom/maxmpz/widget/base/FastTextView;->b:I

    const/16 v1, 0x23

    .line 61
    invoke-virtual {v7, v1, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    if-eqz v1, :cond_a

    .line 62
    new-instance v10, Landroid/graphics/Paint;

    invoke-direct {v10}, Landroid/graphics/Paint;-><init>()V

    .line 63
    invoke-virtual {v10, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 64
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v10, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const/4 v1, 0x0

    .line 65
    invoke-virtual {v10, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 66
    invoke-virtual {v10, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 67
    iput-object v10, v0, Lcom/maxmpz/widget/base/FastTextView;->j0:Landroid/graphics/Paint;

    :cond_a
    const/16 v1, 0x27

    .line 68
    invoke-virtual {v7, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, Lcom/maxmpz/widget/base/FastTextView;->d:Z

    const/16 v1, 0x2a

    .line 69
    invoke-virtual {v7, v1, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, Lcom/maxmpz/widget/base/FastTextView;->f:Z

    const/16 v1, 0x2b

    .line 70
    invoke-virtual {v7, v1, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, Lcom/maxmpz/widget/base/FastTextView;->g:Z

    .line 71
    iget-object v1, v0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    if-nez v1, :cond_b

    .line 72
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_b

    .line 73
    new-instance v10, Lׅ/n30;

    const/16 v11, 0x9

    invoke-virtual {v7, v11, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    invoke-direct {v10, v1, v4}, Lׅ/n30;-><init>(Landroid/graphics/drawable/Drawable;I)V

    iput-object v10, v0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    :cond_b
    const/16 v1, 0xc

    .line 74
    invoke-virtual {v7, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 75
    invoke-virtual {v7}, Landroid/content/res/TypedArray;->recycle()V

    .line 76
    iput-object v6, v0, Lcom/maxmpz/widget/base/FastTextView;->B:Landroid/content/res/ColorStateList;

    .line 77
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastTextView;->U()Z

    .line 78
    iget v4, v9, Landroid/graphics/Paint$FontMetricsInt;->top:I

    neg-int v4, v4

    iget v6, v9, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    add-int/2addr v4, v6

    int-to-float v4, v4

    float-to-double v6, v4

    .line 79
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v6

    double-to-int v6, v6

    iput v6, v0, Lcom/maxmpz/widget/base/FastTextView;->J:I

    const/high16 v6, 0x3f000000    # 0.5f

    const/high16 v7, 0x3f800000    # 1.0f

    .line 80
    invoke-static {v5, v7, v4, v6}, Lׅ/hw1;->X(FFFF)F

    move-result v4

    float-to-int v4, v4

    add-int/2addr v4, v8

    iput v4, v0, Lcom/maxmpz/widget/base/FastTextView;->A:I

    if-eqz v1, :cond_c

    .line 81
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 82
    :cond_c
    iget v1, v0, Lcom/maxmpz/widget/base/FastTextView;->S:I

    if-ne v1, v2, :cond_d

    .line 83
    iget v1, v0, Lcom/maxmpz/widget/base/FastTextView;->h0:F

    iget v2, v0, Lcom/maxmpz/widget/base/FastTextView;->i0:F

    mul-float v1, v1, v2

    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->t(F)V

    goto :goto_5

    :cond_d
    const/high16 v7, 0x3f800000    # 1.0f

    .line 84
    iput v7, v0, Lcom/maxmpz/widget/base/FastTextView;->h0:F

    .line 85
    :goto_5
    iput v3, v0, Lcom/maxmpz/widget/base/FastTextView;->S:I

    return-void
.end method

.method public static c(Landroid/graphics/Canvas;Lׅ/p30;Landroid/graphics/drawable/Drawable;II)V
    .locals 4

    .line 1
    iget v0, p1, Lׅ/p30;->В:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    const/high16 v1, 0x3f000000    # 0.5f

    .line 5
    .line 6
    add-float/2addr v0, v1

    .line 7
    float-to-int v0, v0

    .line 8
    iget v2, p1, Lׅ/p30;->B:I

    .line 9
    .line 10
    int-to-float v2, v2

    .line 11
    add-float/2addr v2, v1

    .line 12
    float-to-int v2, v2

    .line 13
    iget v3, p1, Lׅ/p30;->А:I

    .line 14
    .line 15
    int-to-float v3, v3

    .line 16
    add-float/2addr v3, v1

    .line 17
    float-to-int v3, v3

    .line 18
    add-int/2addr v3, p3

    .line 19
    iget p1, p1, Lׅ/p30;->A:I

    .line 20
    .line 21
    int-to-float p1, p1

    .line 22
    add-float/2addr p1, v1

    .line 23
    float-to-int p1, p1

    .line 24
    add-int/2addr p1, p4

    .line 25
    invoke-virtual {p2, v0, v2, v3, p1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, p0}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static j(Landroid/content/res/TypedArray;ILׅ/n30;)Lׅ/n30;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    const/16 v1, 0x1f

    .line 11
    .line 12
    if-gt v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    new-instance v0, Lׅ/n30;

    .line 28
    .line 29
    invoke-virtual {p0, p1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    invoke-direct {v0, p2, p0}, Lׅ/n30;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 34
    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 38
    .line 39
    const/16 v1, 0x16

    .line 40
    .line 41
    if-lt v0, v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->hasValueOrEmpty(I)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    :goto_0
    sget-object p0, Lcom/maxmpz/widget/base/FastTextView;->v0:Lׅ/n30;

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_2
    return-object p2
.end method


# virtual methods
.method public final D(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/n30;->B:I

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-eqz p1, :cond_1

    .line 11
    .line 12
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    sget v0, Lkotlin/text/HexFormat;->В:I

    .line 25
    .line 26
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {p1, v0}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v0, "FAIL no drawable=0x"

    .line 35
    .line 36
    const-string v1, "FastTextView"

    .line 37
    .line 38
    invoke-static {v0, p1, v1}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final F(IIIZ)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_4

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eqz v2, :cond_3

    .line 14
    .line 15
    iget-object v3, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    invoke-static {v3}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 21
    .line 22
    .line 23
    instance-of v5, v3, Lׅ/g40;

    .line 24
    .line 25
    if-eqz v5, :cond_1

    .line 26
    .line 27
    move-object v5, v3

    .line 28
    check-cast v5, Lׅ/g40;

    .line 29
    .line 30
    invoke-virtual {v5}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-lez v5, :cond_1

    .line 35
    .line 36
    check-cast v3, Lׅ/g40;

    .line 37
    .line 38
    sub-int/2addr v5, v4

    .line 39
    invoke-virtual {v3, v5}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception p2

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 47
    .line 48
    invoke-direct {v3, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 49
    .line 50
    .line 51
    :cond_1
    :goto_0
    const/4 v5, -0x1

    .line 52
    if-eq p2, v5, :cond_2

    .line 53
    .line 54
    invoke-virtual {v2, p2}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 55
    .line 56
    .line 57
    :cond_2
    new-instance p2, Lׅ/g40;

    .line 58
    .line 59
    const/4 v5, 0x2

    .line 60
    new-array v6, v5, [Landroid/graphics/drawable/Drawable;

    .line 61
    .line 62
    aput-object v3, v6, v1

    .line 63
    .line 64
    aput-object v2, v6, v4

    .line 65
    .line 66
    invoke-direct {p2, v6}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 67
    .line 68
    .line 69
    iput v5, p2, Lׅ/g40;->B:I

    .line 70
    .line 71
    iput v1, p2, Lׅ/g40;->y:I

    .line 72
    .line 73
    iput-boolean p4, p2, Lׅ/g40;->K:Z

    .line 74
    .line 75
    invoke-virtual {p0, p2, p1}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 76
    .line 77
    .line 78
    const/16 p4, 0xff

    .line 79
    .line 80
    iput p4, p2, Lׅ/g40;->X:I

    .line 81
    .line 82
    iput v1, p2, Lׅ/g40;->y:I

    .line 83
    .line 84
    iput p3, p2, Lׅ/g40;->x:I

    .line 85
    .line 86
    iput v1, p2, Lׅ/g40;->B:I

    .line 87
    .line 88
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :goto_1
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    invoke-static {p1, p3}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    new-instance p3, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string p4, "resId=0x"

    .line 107
    .line 108
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const-string p3, "FastTextView"

    .line 119
    .line 120
    invoke-static {p3, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_4
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method public final G(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public I0(Lׅ/nm1;IZ)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lcom/maxmpz/widget/base/FastTextView;->o0:I

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 v2, 0x1

    .line 11
    iput v2, v0, Lcom/maxmpz/widget/base/FastTextView;->o0:I

    .line 12
    .line 13
    iget-object v3, v1, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 14
    .line 15
    instance-of v4, v3, Lׅ/o30;

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    check-cast v3, Lׅ/o30;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move-object v3, v5

    .line 24
    :goto_0
    if-nez v3, :cond_2

    .line 25
    .line 26
    :goto_1
    return-void

    .line 27
    :cond_2
    iget-object v4, v0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 28
    .line 29
    if-nez v4, :cond_3

    .line 30
    .line 31
    new-instance v4, Lׅ/q30;

    .line 32
    .line 33
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v4, v0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 37
    .line 38
    :cond_3
    iput-boolean v2, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 39
    .line 40
    iput-object v3, v0, Lcom/maxmpz/widget/base/FastTextView;->p0:Lׅ/o30;

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    iget-object v7, v3, Lׅ/o30;->x:Landroid/content/res/ColorStateList;

    .line 47
    .line 48
    iget-object v8, v0, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 49
    .line 50
    const/high16 v9, -0x1000000

    .line 51
    .line 52
    const/4 v10, 0x0

    .line 53
    if-eqz v7, :cond_4

    .line 54
    .line 55
    invoke-virtual {v8}, Landroid/graphics/Paint;->getColor()I

    .line 56
    .line 57
    .line 58
    move-result v11

    .line 59
    iput v11, v4, Lׅ/q30;->p:I

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    .line 62
    .line 63
    .line 64
    move-result-object v11

    .line 65
    invoke-virtual {v7, v11, v10}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    iput v7, v4, Lׅ/q30;->О:I

    .line 70
    .line 71
    iget v11, v4, Lׅ/q30;->p:I

    .line 72
    .line 73
    if-eq v11, v7, :cond_4

    .line 74
    .line 75
    and-int/2addr v11, v9

    .line 76
    ushr-int/lit8 v11, v11, 0x18

    .line 77
    .line 78
    iput v11, v4, Lׅ/q30;->O:I

    .line 79
    .line 80
    and-int/2addr v7, v9

    .line 81
    ushr-int/lit8 v7, v7, 0x18

    .line 82
    .line 83
    iput v7, v4, Lׅ/q30;->о:I

    .line 84
    .line 85
    const/4 v7, 0x1

    .line 86
    goto :goto_2

    .line 87
    :cond_4
    const/4 v7, 0x0

    .line 88
    :goto_2
    iget-object v11, v0, Lcom/maxmpz/widget/base/FastTextView;->h:Lׅ/n30;

    .line 89
    .line 90
    iget-object v12, v3, Lׅ/o30;->B:Lׅ/n30;

    .line 91
    .line 92
    if-eqz v12, :cond_6

    .line 93
    .line 94
    invoke-virtual {v12, v11}, Lׅ/n30;->В(Lׅ/n30;)Z

    .line 95
    .line 96
    .line 97
    move-result v13

    .line 98
    if-nez v13, :cond_6

    .line 99
    .line 100
    iget-object v12, v12, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 101
    .line 102
    if-eqz v12, :cond_5

    .line 103
    .line 104
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    goto :goto_3

    .line 109
    :cond_5
    move-object v12, v5

    .line 110
    :goto_3
    iput-object v12, v4, Lׅ/q30;->А:Landroid/graphics/drawable/Drawable;

    .line 111
    .line 112
    or-int/lit8 v7, v7, 0x2

    .line 113
    .line 114
    if-eqz v11, :cond_6

    .line 115
    .line 116
    iget-object v11, v11, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 117
    .line 118
    if-eqz v11, :cond_6

    .line 119
    .line 120
    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 121
    .line 122
    .line 123
    :cond_6
    iget-object v11, v0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    .line 124
    .line 125
    iget-object v12, v3, Lׅ/o30;->A:Lׅ/n30;

    .line 126
    .line 127
    if-eqz v12, :cond_9

    .line 128
    .line 129
    invoke-virtual {v12, v11}, Lׅ/n30;->В(Lׅ/n30;)Z

    .line 130
    .line 131
    .line 132
    move-result v13

    .line 133
    if-nez v13, :cond_9

    .line 134
    .line 135
    iget-object v12, v12, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 136
    .line 137
    iput-object v12, v4, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 138
    .line 139
    if-eqz v12, :cond_7

    .line 140
    .line 141
    invoke-virtual {v12}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 145
    .line 146
    .line 147
    move-result v13

    .line 148
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 149
    .line 150
    .line 151
    move-result v14

    .line 152
    invoke-virtual {v12, v10, v10, v13, v14}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v12, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 156
    .line 157
    .line 158
    :cond_7
    if-eqz v11, :cond_8

    .line 159
    .line 160
    iget-object v11, v11, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 161
    .line 162
    if-eqz v11, :cond_8

    .line 163
    .line 164
    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 165
    .line 166
    .line 167
    :cond_8
    or-int/lit8 v7, v7, 0x4

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_9
    iput-object v5, v4, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 171
    .line 172
    :goto_4
    iget-object v11, v4, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 173
    .line 174
    if-eqz v11, :cond_a

    .line 175
    .line 176
    invoke-virtual {v11, v5}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 177
    .line 178
    .line 179
    move-object v11, v5

    .line 180
    :cond_a
    iget-object v12, v0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 181
    .line 182
    iget-object v13, v0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 183
    .line 184
    iget-object v14, v3, Lׅ/o30;->X:Lׅ/n30;

    .line 185
    .line 186
    const/4 v15, 0x2

    .line 187
    const/high16 p2, -0x1000000

    .line 188
    .line 189
    iget-object v9, v0, Lcom/maxmpz/widget/base/FastTextView;->o:Landroid/graphics/PorterDuff$Mode;

    .line 190
    .line 191
    const/16 v16, 0x400

    .line 192
    .line 193
    if-eqz v14, :cond_12

    .line 194
    .line 195
    invoke-virtual {v14, v12}, Lׅ/n30;->В(Lׅ/n30;)Z

    .line 196
    .line 197
    .line 198
    move-result v17

    .line 199
    if-nez v17, :cond_12

    .line 200
    .line 201
    iget-object v14, v14, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 202
    .line 203
    const/16 v17, 0xc00

    .line 204
    .line 205
    if-eqz v14, :cond_f

    .line 206
    .line 207
    iget-object v11, v3, Lׅ/o30;->y:Landroid/content/res/ColorStateList;

    .line 208
    .line 209
    if-eqz v11, :cond_b

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_b
    iget-object v11, v0, Lcom/maxmpz/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 213
    .line 214
    :goto_5
    iget-object v12, v3, Lׅ/o30;->X:Lׅ/n30;

    .line 215
    .line 216
    invoke-virtual {v14}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v14}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 220
    .line 221
    .line 222
    move-result v18

    .line 223
    if-eqz v18, :cond_c

    .line 224
    .line 225
    invoke-virtual {v14, v6}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 226
    .line 227
    .line 228
    :cond_c
    invoke-static {v14}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v14, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 232
    .line 233
    .line 234
    if-eqz v11, :cond_d

    .line 235
    .line 236
    invoke-virtual {v14, v11}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 237
    .line 238
    .line 239
    if-eqz v9, :cond_d

    .line 240
    .line 241
    invoke-virtual {v14, v9}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 242
    .line 243
    .line 244
    :cond_d
    if-eqz v13, :cond_e

    .line 245
    .line 246
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 247
    .line 248
    .line 249
    iput v15, v4, Lׅ/q30;->X:I

    .line 250
    .line 251
    iput v2, v4, Lׅ/q30;->Х:I

    .line 252
    .line 253
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    invoke-virtual {v14, v5}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 258
    .line 259
    .line 260
    move-object v11, v12

    .line 261
    move-object v5, v14

    .line 262
    goto/16 :goto_b

    .line 263
    .line 264
    :cond_e
    iput v2, v4, Lׅ/q30;->X:I

    .line 265
    .line 266
    iget-object v6, v3, Lׅ/o30;->X:Lׅ/n30;

    .line 267
    .line 268
    invoke-virtual {v0, v6, v10, v2}, Lcom/maxmpz/widget/base/FastTextView;->u(Lׅ/n30;ZZ)Z

    .line 269
    .line 270
    .line 271
    move-object v11, v5

    .line 272
    const/16 v16, 0xc00

    .line 273
    .line 274
    goto/16 :goto_b

    .line 275
    .line 276
    :cond_f
    if-eqz v12, :cond_10

    .line 277
    .line 278
    iget-object v6, v12, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 279
    .line 280
    goto :goto_6

    .line 281
    :cond_10
    move-object v6, v5

    .line 282
    :goto_6
    if-eqz v6, :cond_18

    .line 283
    .line 284
    if-eqz v13, :cond_18

    .line 285
    .line 286
    if-nez p3, :cond_11

    .line 287
    .line 288
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 289
    .line 290
    .line 291
    move-result-object v11

    .line 292
    iget-object v6, v0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 293
    .line 294
    iput v15, v4, Lׅ/q30;->Х:I

    .line 295
    .line 296
    goto :goto_7

    .line 297
    :cond_11
    move-object v6, v5

    .line 298
    :goto_7
    invoke-virtual {v0, v5, v2, v10}, Lcom/maxmpz/widget/base/FastTextView;->u(Lׅ/n30;ZZ)Z

    .line 299
    .line 300
    .line 301
    move-object v5, v11

    .line 302
    const/16 v16, 0xc00

    .line 303
    .line 304
    move-object v11, v6

    .line 305
    goto/16 :goto_b

    .line 306
    .line 307
    :cond_12
    iget-object v12, v3, Lׅ/o30;->y:Landroid/content/res/ColorStateList;

    .line 308
    .line 309
    if-eqz v12, :cond_18

    .line 310
    .line 311
    iget-object v14, v0, Lcom/maxmpz/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 312
    .line 313
    if-eq v12, v14, :cond_18

    .line 314
    .line 315
    if-eqz v13, :cond_18

    .line 316
    .line 317
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 318
    .line 319
    .line 320
    if-eqz p3, :cond_13

    .line 321
    .line 322
    iget-object v5, v0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 323
    .line 324
    move-object v11, v5

    .line 325
    move-object v5, v13

    .line 326
    goto :goto_9

    .line 327
    :cond_13
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 328
    .line 329
    .line 330
    move-result-object v11

    .line 331
    if-eqz v11, :cond_14

    .line 332
    .line 333
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 334
    .line 335
    .line 336
    move-result-object v12

    .line 337
    invoke-virtual {v11, v12}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 338
    .line 339
    .line 340
    move-result-object v11

    .line 341
    if-eqz v11, :cond_14

    .line 342
    .line 343
    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 344
    .line 345
    .line 346
    move-result-object v11

    .line 347
    goto :goto_8

    .line 348
    :cond_14
    move-object v11, v5

    .line 349
    :goto_8
    if-eqz v11, :cond_15

    .line 350
    .line 351
    iput v15, v4, Lׅ/q30;->X:I

    .line 352
    .line 353
    iput v2, v4, Lׅ/q30;->Х:I

    .line 354
    .line 355
    iget-object v5, v0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 356
    .line 357
    :cond_15
    move-object/from16 v19, v11

    .line 358
    .line 359
    move-object v11, v5

    .line 360
    move-object/from16 v5, v19

    .line 361
    .line 362
    :goto_9
    if-eqz v5, :cond_17

    .line 363
    .line 364
    iget-object v12, v3, Lׅ/o30;->y:Landroid/content/res/ColorStateList;

    .line 365
    .line 366
    invoke-virtual {v5, v12}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 370
    .line 371
    .line 372
    move-result-object v12

    .line 373
    invoke-virtual {v5, v12}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 377
    .line 378
    .line 379
    move-result v12

    .line 380
    if-eqz v12, :cond_16

    .line 381
    .line 382
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 383
    .line 384
    .line 385
    :cond_16
    invoke-static {v5}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v5, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 389
    .line 390
    .line 391
    if-eqz v9, :cond_19

    .line 392
    .line 393
    invoke-virtual {v5, v9}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 394
    .line 395
    .line 396
    goto :goto_b

    .line 397
    :cond_17
    :goto_a
    const/16 v16, 0x0

    .line 398
    .line 399
    goto :goto_b

    .line 400
    :cond_18
    move-object/from16 v16, v11

    .line 401
    .line 402
    move-object v11, v5

    .line 403
    move-object/from16 v5, v16

    .line 404
    .line 405
    goto :goto_a

    .line 406
    :cond_19
    :goto_b
    iput-object v5, v4, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 407
    .line 408
    iput-object v11, v4, Lׅ/q30;->х:Lׅ/n30;

    .line 409
    .line 410
    or-int v5, v7, v16

    .line 411
    .line 412
    iget v6, v3, Lׅ/o30;->K:I

    .line 413
    .line 414
    const/high16 v7, -0x80000000

    .line 415
    .line 416
    if-eq v6, v7, :cond_1a

    .line 417
    .line 418
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->H:I

    .line 419
    .line 420
    if-eq v9, v6, :cond_1a

    .line 421
    .line 422
    iput v9, v4, Lׅ/q30;->Н:I

    .line 423
    .line 424
    iput v6, v0, Lcom/maxmpz/widget/base/FastTextView;->H:I

    .line 425
    .line 426
    or-int/lit8 v5, v5, 0x8

    .line 427
    .line 428
    :cond_1a
    iget v6, v3, Lׅ/o30;->Р:I

    .line 429
    .line 430
    if-eq v6, v7, :cond_1b

    .line 431
    .line 432
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 433
    .line 434
    if-eq v6, v9, :cond_1b

    .line 435
    .line 436
    iput v9, v4, Lׅ/q30;->C:I

    .line 437
    .line 438
    iput v6, v0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 439
    .line 440
    or-int/lit8 v5, v5, 0x10

    .line 441
    .line 442
    :cond_1b
    iget v6, v3, Lׅ/o30;->H:I

    .line 443
    .line 444
    if-eq v6, v7, :cond_1d

    .line 445
    .line 446
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 447
    .line 448
    if-eq v6, v9, :cond_1d

    .line 449
    .line 450
    iput v9, v4, Lׅ/q30;->o:I

    .line 451
    .line 452
    iget v1, v1, Lׅ/nm1;->A:I

    .line 453
    .line 454
    and-int/lit8 v1, v1, 0x7

    .line 455
    .line 456
    if-ne v1, v2, :cond_1c

    .line 457
    .line 458
    iput v6, v0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 459
    .line 460
    :cond_1c
    or-int/lit8 v5, v5, 0x20

    .line 461
    .line 462
    :cond_1d
    iget v1, v3, Lׅ/o30;->P:I

    .line 463
    .line 464
    if-eq v1, v7, :cond_1e

    .line 465
    .line 466
    iget v6, v0, Lcom/maxmpz/widget/base/FastTextView;->O:I

    .line 467
    .line 468
    if-eq v1, v6, :cond_1e

    .line 469
    .line 470
    iput v6, v4, Lׅ/q30;->H:I

    .line 471
    .line 472
    iput v1, v0, Lcom/maxmpz/widget/base/FastTextView;->O:I

    .line 473
    .line 474
    or-int/lit8 v5, v5, 0x40

    .line 475
    .line 476
    :cond_1e
    iget v1, v3, Lׅ/o30;->р:I

    .line 477
    .line 478
    if-eq v1, v7, :cond_1f

    .line 479
    .line 480
    iget v6, v0, Lcom/maxmpz/widget/base/FastTextView;->О:I

    .line 481
    .line 482
    if-eq v1, v6, :cond_1f

    .line 483
    .line 484
    iput v6, v4, Lׅ/q30;->Р:I

    .line 485
    .line 486
    iput v1, v0, Lcom/maxmpz/widget/base/FastTextView;->О:I

    .line 487
    .line 488
    or-int/lit16 v5, v5, 0x80

    .line 489
    .line 490
    :cond_1f
    iget v1, v3, Lׅ/o30;->p:I

    .line 491
    .line 492
    if-eq v1, v7, :cond_20

    .line 493
    .line 494
    iget v6, v0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    .line 495
    .line 496
    if-eq v1, v6, :cond_20

    .line 497
    .line 498
    iput v6, v4, Lׅ/q30;->P:I

    .line 499
    .line 500
    iput v1, v0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    .line 501
    .line 502
    or-int/lit16 v5, v5, 0x100

    .line 503
    .line 504
    :cond_20
    iget v1, v3, Lׅ/o30;->О:I

    .line 505
    .line 506
    if-eq v1, v7, :cond_26

    .line 507
    .line 508
    if-eqz v1, :cond_21

    .line 509
    .line 510
    const/4 v1, 0x1

    .line 511
    goto :goto_c

    .line 512
    :cond_21
    const/4 v1, 0x0

    .line 513
    :goto_c
    iget-boolean v3, v0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 514
    .line 515
    if-eq v1, v3, :cond_26

    .line 516
    .line 517
    iput-boolean v3, v4, Lׅ/q30;->р:Z

    .line 518
    .line 519
    if-eqz v3, :cond_24

    .line 520
    .line 521
    iget-object v1, v0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 522
    .line 523
    if-eqz v1, :cond_22

    .line 524
    .line 525
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    invoke-virtual {v1}, Landroid/graphics/Rect;->centerX()I

    .line 530
    .line 531
    .line 532
    move-result v3

    .line 533
    iput v3, v0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 534
    .line 535
    invoke-virtual {v1}, Landroid/graphics/Rect;->centerY()I

    .line 536
    .line 537
    .line 538
    move-result v1

    .line 539
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->J:I

    .line 540
    .line 541
    int-to-float v3, v3

    .line 542
    const/high16 v6, 0x40000000    # 2.0f

    .line 543
    .line 544
    div-float/2addr v3, v6

    .line 545
    invoke-static {v3}, Lkotlin/math/MathKt;->А(F)I

    .line 546
    .line 547
    .line 548
    move-result v3

    .line 549
    sub-int/2addr v1, v3

    .line 550
    iput v1, v0, Lcom/maxmpz/widget/base/FastTextView;->u:I

    .line 551
    .line 552
    :cond_22
    iput v10, v4, Lׅ/q30;->O:I

    .line 553
    .line 554
    and-int/lit8 v1, v5, 0x1

    .line 555
    .line 556
    if-nez v1, :cond_23

    .line 557
    .line 558
    invoke-virtual {v8}, Landroid/graphics/Paint;->getColor()I

    .line 559
    .line 560
    .line 561
    move-result v1

    .line 562
    iput v1, v4, Lׅ/q30;->О:I

    .line 563
    .line 564
    and-int v3, v1, p2

    .line 565
    .line 566
    ushr-int/lit8 v3, v3, 0x18

    .line 567
    .line 568
    iput v3, v4, Lׅ/q30;->о:I

    .line 569
    .line 570
    iput v1, v4, Lׅ/q30;->p:I

    .line 571
    .line 572
    or-int/lit8 v5, v5, 0x1

    .line 573
    .line 574
    :cond_23
    iput-boolean v10, v0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 575
    .line 576
    goto :goto_d

    .line 577
    :cond_24
    iput v10, v4, Lׅ/q30;->о:I

    .line 578
    .line 579
    and-int/lit8 v1, v5, 0x1

    .line 580
    .line 581
    if-nez v1, :cond_25

    .line 582
    .line 583
    invoke-virtual {v8}, Landroid/graphics/Paint;->getColor()I

    .line 584
    .line 585
    .line 586
    move-result v1

    .line 587
    iput v1, v4, Lׅ/q30;->О:I

    .line 588
    .line 589
    iput v1, v4, Lׅ/q30;->p:I

    .line 590
    .line 591
    and-int v1, v1, p2

    .line 592
    .line 593
    ushr-int/lit8 v1, v1, 0x18

    .line 594
    .line 595
    iput v1, v4, Lׅ/q30;->O:I

    .line 596
    .line 597
    or-int/lit8 v5, v5, 0x1

    .line 598
    .line 599
    :cond_25
    :goto_d
    or-int/lit16 v5, v5, 0x200

    .line 600
    .line 601
    :cond_26
    and-int/lit16 v1, v5, 0xbd8

    .line 602
    .line 603
    if-eqz v1, :cond_2b

    .line 604
    .line 605
    iget-object v1, v0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 606
    .line 607
    if-eqz v1, :cond_29

    .line 608
    .line 609
    iget-object v3, v4, Lׅ/q30;->y:Landroid/graphics/Rect;

    .line 610
    .line 611
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 612
    .line 613
    .line 614
    move-result-object v1

    .line 615
    if-eqz v3, :cond_27

    .line 616
    .line 617
    invoke-virtual {v3, v1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 618
    .line 619
    .line 620
    goto :goto_e

    .line 621
    :cond_27
    new-instance v3, Landroid/graphics/Rect;

    .line 622
    .line 623
    invoke-direct {v3, v1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 624
    .line 625
    .line 626
    :goto_e
    iput-object v3, v4, Lׅ/q30;->y:Landroid/graphics/Rect;

    .line 627
    .line 628
    iget-object v1, v4, Lׅ/q30;->у:Landroid/graphics/Rect;

    .line 629
    .line 630
    if-nez v1, :cond_28

    .line 631
    .line 632
    new-instance v1, Landroid/graphics/Rect;

    .line 633
    .line 634
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 635
    .line 636
    .line 637
    iput-object v1, v4, Lׅ/q30;->у:Landroid/graphics/Rect;

    .line 638
    .line 639
    goto :goto_f

    .line 640
    :cond_28
    invoke-virtual {v1}, Landroid/graphics/Rect;->setEmpty()V

    .line 641
    .line 642
    .line 643
    :cond_29
    :goto_f
    iget v1, v0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 644
    .line 645
    if-eq v1, v7, :cond_2a

    .line 646
    .line 647
    iput v1, v4, Lׅ/q30;->К:I

    .line 648
    .line 649
    iget v1, v0, Lcom/maxmpz/widget/base/FastTextView;->u:I

    .line 650
    .line 651
    iput v1, v4, Lׅ/q30;->K:I

    .line 652
    .line 653
    :cond_2a
    iput-boolean v2, v0, Lcom/maxmpz/widget/base/FastTextView;->e0:Z

    .line 654
    .line 655
    iput-boolean v2, v0, Lcom/maxmpz/widget/base/FastTextView;->d0:Z

    .line 656
    .line 657
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastTextView;->forceLayout()V

    .line 658
    .line 659
    .line 660
    goto :goto_10

    .line 661
    :cond_2b
    if-eqz p3, :cond_2c

    .line 662
    .line 663
    if-eqz v5, :cond_2c

    .line 664
    .line 665
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 666
    .line 667
    .line 668
    :cond_2c
    :goto_10
    iput-boolean v10, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 669
    .line 670
    iput v5, v4, Lׅ/q30;->В:I

    .line 671
    .line 672
    const/4 v1, 0x0

    .line 673
    iput v1, v4, Lׅ/q30;->x:F

    .line 674
    .line 675
    return-void
.end method

.method public final J(ILjava/lang/String;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->j:Ljava/util/Locale;

    .line 3
    .line 4
    if-eqz v1, :cond_1

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, v0

    .line 14
    :cond_1
    :goto_0
    const/4 v1, 0x0

    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    const/4 v2, 0x0

    .line 23
    :goto_1
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/base/FastTextView;->k(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v3, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 27
    .line 28
    if-eqz v3, :cond_3

    .line 29
    .line 30
    iget v4, v3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 31
    .line 32
    if-eqz p2, :cond_5

    .line 33
    .line 34
    invoke-static {v3, p2}, Lׅ/mr;->J(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    move-object v0, v3

    .line 38
    goto :goto_2

    .line 39
    :cond_3
    if-eqz p2, :cond_4

    .line 40
    .line 41
    new-instance v0, Landroid/database/CharArrayBuffer;

    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/String;->toCharArray()[C

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-direct {v0, v3}, Landroid/database/CharArrayBuffer;-><init>([C)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    iput p2, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 55
    .line 56
    :cond_4
    const/4 v4, 0x0

    .line 57
    :cond_5
    :goto_2
    if-eq v4, v2, :cond_6

    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    :cond_6
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public K0(ZZ)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    .line 4
    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    .line 9
    const/high16 p2, 0x3f800000    # 1.0f

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    iget p2, p0, Lcom/maxmpz/widget/base/FastTextView;->c:F

    .line 13
    .line 14
    :goto_0
    iput p2, p0, Lcom/maxmpz/widget/base/FastTextView;->i0:F

    .line 15
    .line 16
    iget p2, p0, Lcom/maxmpz/widget/base/FastTextView;->h0:F

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/base/FastTextView;->setAlpha(F)V

    .line 19
    .line 20
    .line 21
    :goto_1
    invoke-super {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final L(Ljava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->j:Ljava/util/Locale;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :cond_1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->k(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-static {v1, p1}, Lׅ/mr;->J(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    new-instance v1, Landroid/database/CharArrayBuffer;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-direct {v1, v2}, Landroid/database/CharArrayBuffer;-><init>([C)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iput p1, v1, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 45
    .line 46
    iput-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 47
    .line 48
    :goto_0
    invoke-virtual {p0, v1, v0}, Lcom/maxmpz/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public Q(Lׅ/nm1;ZII)V
    .locals 7

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->p0:Lׅ/o30;

    .line 2
    .line 3
    iget p3, p0, Lcom/maxmpz/widget/base/FastTextView;->o0:I

    .line 4
    .line 5
    const/4 p4, 0x2

    .line 6
    if-ne p3, p4, :cond_0

    .line 7
    .line 8
    new-instance p3, Lׅ/Н;

    .line 9
    .line 10
    const/16 p4, 0x1d

    .line 11
    .line 12
    invoke-direct {p3, p4, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p3, 0x0

    .line 19
    iput p3, p0, Lcom/maxmpz/widget/base/FastTextView;->o0:I

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object p4, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 25
    .line 26
    if-nez p4, :cond_2

    .line 27
    .line 28
    :goto_0
    return-void

    .line 29
    :cond_2
    const/4 v0, 0x1

    .line 30
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 31
    .line 32
    iget-object v1, p4, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 33
    .line 34
    iget v2, p4, Lׅ/q30;->В:I

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    const/16 v4, 0xff

    .line 38
    .line 39
    if-eqz p2, :cond_6

    .line 40
    .line 41
    and-int/lit8 p2, v2, 0x1

    .line 42
    .line 43
    if-eqz p2, :cond_3

    .line 44
    .line 45
    iget-object p2, p1, Lׅ/o30;->x:Landroid/content/res/ColorStateList;

    .line 46
    .line 47
    iput-object p2, p0, Lcom/maxmpz/widget/base/FastTextView;->B:Landroid/content/res/ColorStateList;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->U()Z

    .line 50
    .line 51
    .line 52
    :cond_3
    and-int/lit8 p2, v2, 0x2

    .line 53
    .line 54
    if-eqz p2, :cond_4

    .line 55
    .line 56
    iget-object p2, p1, Lׅ/o30;->B:Lׅ/n30;

    .line 57
    .line 58
    iput-object p2, p0, Lcom/maxmpz/widget/base/FastTextView;->h:Lׅ/n30;

    .line 59
    .line 60
    if-eqz p2, :cond_4

    .line 61
    .line 62
    iget-object p2, p2, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 63
    .line 64
    if-eqz p2, :cond_4

    .line 65
    .line 66
    invoke-virtual {p2, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 67
    .line 68
    .line 69
    :cond_4
    and-int/lit8 p2, v2, 0x4

    .line 70
    .line 71
    if-eqz p2, :cond_a

    .line 72
    .line 73
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->c0:Z

    .line 74
    .line 75
    iget-object p1, p1, Lׅ/o30;->A:Lׅ/n30;

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-eqz p1, :cond_5

    .line 94
    .line 95
    iget-object v6, p1, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_5
    move-object v6, v3

    .line 99
    :goto_1
    invoke-super {p0, v6}, Lcom/maxmpz/widget/base/NonOverlappingView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 100
    .line 101
    .line 102
    iput-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    .line 103
    .line 104
    invoke-virtual {p0, p2, v0, v5, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 105
    .line 106
    .line 107
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/FastTextView;->c0:Z

    .line 108
    .line 109
    if-eqz v1, :cond_a

    .line 110
    .line 111
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eq p1, v4, :cond_a

    .line 116
    .line 117
    invoke-virtual {v1, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_6
    and-int/lit8 p1, v2, 0x2

    .line 122
    .line 123
    if-eqz p1, :cond_7

    .line 124
    .line 125
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->h:Lׅ/n30;

    .line 126
    .line 127
    if-eqz p1, :cond_7

    .line 128
    .line 129
    iget-object p1, p1, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 130
    .line 131
    if-eqz p1, :cond_7

    .line 132
    .line 133
    invoke-virtual {p1, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 134
    .line 135
    .line 136
    :cond_7
    and-int/lit8 p1, v2, 0x4

    .line 137
    .line 138
    if-eqz p1, :cond_8

    .line 139
    .line 140
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    .line 141
    .line 142
    if-eqz p1, :cond_8

    .line 143
    .line 144
    iget-object p1, p1, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 145
    .line 146
    if-eqz p1, :cond_8

    .line 147
    .line 148
    invoke-virtual {p1, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 149
    .line 150
    .line 151
    :cond_8
    if-eqz v1, :cond_9

    .line 152
    .line 153
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 154
    .line 155
    .line 156
    :cond_9
    and-int/lit8 p1, v2, 0x1

    .line 157
    .line 158
    if-eqz p1, :cond_a

    .line 159
    .line 160
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 161
    .line 162
    iget p2, p0, Lcom/maxmpz/widget/base/FastTextView;->Q:I

    .line 163
    .line 164
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 165
    .line 166
    .line 167
    :cond_a
    :goto_2
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 168
    .line 169
    iput-object v3, p4, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 170
    .line 171
    iput p3, p4, Lׅ/q30;->В:I

    .line 172
    .line 173
    iput-object v3, p0, Lcom/maxmpz/widget/base/FastTextView;->p0:Lׅ/o30;

    .line 174
    .line 175
    return-void
.end method

.method public final R(Ljava/lang/StringBuilder;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->j:Ljava/util/Locale;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->k(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 28
    .line 29
    invoke-static {p1, v1}, Lׅ/mr;->F(Ljava/lang/StringBuilder;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public T(Landroid/database/CharArrayBuffer;I)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget v0, p1, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p1, Landroid/database/CharArrayBuffer;->data:[C

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    array-length v0, v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :cond_1
    iput-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->z:I

    .line 19
    .line 20
    const/4 v1, -0x1

    .line 21
    iput v1, p0, Lcom/maxmpz/widget/base/FastTextView;->F:I

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 27
    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    :cond_2
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->m:Z

    .line 32
    .line 33
    iput-boolean v1, p0, Lcom/maxmpz/widget/base/FastTextView;->T:Z

    .line 34
    .line 35
    if-eqz p2, :cond_4

    .line 36
    .line 37
    if-eq p2, v1, :cond_3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->f0:I

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->o(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_4
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/FastTextView;->f:Z

    .line 50
    .line 51
    if-eqz p1, :cond_5

    .line 52
    .line 53
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->o0:I

    .line 54
    .line 55
    if-eqz p1, :cond_5

    .line 56
    .line 57
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->f0:I

    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->o(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->requestLayout()V

    .line 66
    .line 67
    .line 68
    const/4 p1, 0x2

    .line 69
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->o0:I

    .line 70
    .line 71
    return-void

    .line 72
    :cond_5
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->requestLayout()V

    .line 73
    .line 74
    .line 75
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/FastTextView;->g:Z

    .line 76
    .line 77
    if-eqz p1, :cond_6

    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_6

    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Landroid/view/View;->isLayoutRequested()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_6

    .line 94
    .line 95
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->f0:I

    .line 96
    .line 97
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->o(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 101
    .line 102
    .line 103
    :cond_6
    :goto_0
    return-void
.end method

.method public final U()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->B:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v0, v2, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget v2, p0, Lcom/maxmpz/widget/base/FastTextView;->Q:I

    .line 15
    .line 16
    if-eq v0, v2, :cond_0

    .line 17
    .line 18
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->Q:I

    .line 19
    .line 20
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    return v1
.end method

.method public final W0(Lׅ/nm1;F)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->p0:Lׅ/o30;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 4
    .line 5
    if-eqz p1, :cond_3

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    cmpl-float v1, p2, p1

    .line 13
    .line 14
    if-lez v1, :cond_1

    .line 15
    .line 16
    const/high16 p2, 0x3f800000    # 1.0f

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    cmpg-float v1, p2, p1

    .line 21
    .line 22
    if-gez v1, :cond_2

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    :cond_2
    :goto_0
    iput p2, v0, Lׅ/q30;->x:F

    .line 26
    .line 27
    iget p1, v0, Lׅ/q30;->В:I

    .line 28
    .line 29
    and-int/lit16 p1, p1, 0xfdf

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 34
    .line 35
    .line 36
    :cond_3
    :goto_1
    return-void
.end method

.method public final b()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->w:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 6
    .line 7
    const-string v1, "\u2026 "

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x2

    .line 11
    sget-object v4, Lcom/maxmpz/widget/base/FastTextView;->s0:[F

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/Paint;->getTextWidths(Ljava/lang/String;II[F)I

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    aget v1, v4, v2

    .line 18
    .line 19
    add-float/2addr v0, v1

    .line 20
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->w:I

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    aget v0, v4, v0

    .line 28
    .line 29
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->v:F

    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public d()F
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->getAlpha()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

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
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/view/View;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->B:Landroid/content/res/ColorStateList;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->U()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    iget-object v2, v0, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object v0, v0, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public final e()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/n30;->B:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final e0(I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->e()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, p1, :cond_1

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-static {p1, v3}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v3, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v4, "drawable not found: resId=0x"

    .line 35
    .line 36
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p1, " me="

    .line 43
    .line 44
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v3, "FastTextView"

    .line 55
    .line 56
    invoke-static {v3, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {p0, v2, v1}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 61
    .line 62
    .line 63
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 64
    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 74
    .line 75
    if-eqz p1, :cond_2

    .line 76
    .line 77
    iget-object v2, p1, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 78
    .line 79
    :cond_2
    if-eqz v2, :cond_3

    .line 80
    .line 81
    invoke-static {v2}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 85
    .line 86
    .line 87
    :cond_3
    return-void
.end method

.method public final f(II)Lׅ/p30;
    .locals 5

    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->D:[Lׅ/p30;

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    if-ge v2, v0, :cond_4

    .line 7
    .line 8
    array-length v2, v1

    .line 9
    mul-int/lit8 v2, v2, 0x2

    .line 10
    .line 11
    if-ge v2, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v2

    .line 15
    :goto_0
    const/4 v2, 0x4

    .line 16
    if-ge v0, v2, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    :cond_1
    new-array v2, v0, [Lׅ/p30;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_1
    if-ge v3, v0, :cond_3

    .line 23
    .line 24
    array-length v4, v1

    .line 25
    if-ge v3, v4, :cond_2

    .line 26
    .line 27
    aget-object v4, v1, v3

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    new-instance v4, Lׅ/p30;

    .line 31
    .line 32
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    :goto_2
    aput-object v4, v2, v3

    .line 36
    .line 37
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_3
    iput-object v2, p0, Lcom/maxmpz/widget/base/FastTextView;->D:[Lׅ/p30;

    .line 41
    .line 42
    move-object v1, v2

    .line 43
    :cond_4
    aget-object p1, v1, p1

    .line 44
    .line 45
    iput p2, p1, Lׅ/p30;->B:I

    .line 46
    .line 47
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->J:I

    .line 48
    .line 49
    add-int/2addr p2, v0

    .line 50
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->M:I

    .line 51
    .line 52
    sub-int v0, p2, v0

    .line 53
    .line 54
    iput v0, p1, Lׅ/p30;->х:I

    .line 55
    .line 56
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->l:I

    .line 57
    .line 58
    sub-int/2addr p2, v0

    .line 59
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->k:I

    .line 60
    .line 61
    sub-int/2addr p2, v0

    .line 62
    iput p2, p1, Lׅ/p30;->A:I

    .line 63
    .line 64
    return-object p1
.end method

.method public final forceLayout()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->U:I

    .line 3
    .line 4
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->V:I

    .line 5
    .line 6
    invoke-super {p0}, Landroid/view/View;->forceLayout()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public g()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 6
    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method public getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-string v0, "com.maxmpz.widget.base.FastTextView"

    .line 2
    .line 3
    return-object v0
.end method

.method public final getAlpha()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->h0:F

    .line 2
    .line 3
    return v0
.end method

.method public final h()I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->e0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->о(II)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 17
    .line 18
    return v0
.end method

.method public final i()I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->e0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->о(II)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->u:I

    .line 17
    .line 18
    return v0
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/View;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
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
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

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
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object v1, v0, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-static {v1}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v0, v0, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public k(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final l(Z)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->p0:Lׅ/o30;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_8

    .line 6
    .line 7
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_8

    .line 12
    .line 13
    :cond_1
    iget-object v2, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v3, v1, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x1

    .line 19
    const/4 v6, 0x2

    .line 20
    const/4 v7, 0x0

    .line 21
    const/16 v8, 0xff

    .line 22
    .line 23
    if-eqz p1, :cond_9

    .line 24
    .line 25
    iget-object v9, v0, Lׅ/o30;->y:Landroid/content/res/ColorStateList;

    .line 26
    .line 27
    iput-object v9, p0, Lcom/maxmpz/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 28
    .line 29
    iget v9, v1, Lׅ/q30;->X:I

    .line 30
    .line 31
    if-eqz v9, :cond_5

    .line 32
    .line 33
    if-eqz v2, :cond_4

    .line 34
    .line 35
    iput-boolean v5, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 36
    .line 37
    if-ne v9, v5, :cond_2

    .line 38
    .line 39
    invoke-virtual {v2, v8}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    if-ne v9, v6, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0, v7, v5, v4}, Lcom/maxmpz/widget/base/FastTextView;->u(Lׅ/n30;ZZ)Z

    .line 46
    .line 47
    .line 48
    :cond_3
    :goto_0
    iput-boolean v4, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 49
    .line 50
    :cond_4
    iput v4, v1, Lׅ/q30;->X:I

    .line 51
    .line 52
    :cond_5
    iget v2, v1, Lׅ/q30;->Х:I

    .line 53
    .line 54
    if-eqz v2, :cond_11

    .line 55
    .line 56
    if-eqz v3, :cond_8

    .line 57
    .line 58
    if-ne v2, v5, :cond_7

    .line 59
    .line 60
    iput-boolean v5, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 61
    .line 62
    invoke-virtual {v3, v8}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 63
    .line 64
    .line 65
    iget-object v2, v1, Lׅ/q30;->х:Lׅ/n30;

    .line 66
    .line 67
    invoke-virtual {p0, v2, v5, v5}, Lcom/maxmpz/widget/base/FastTextView;->u(Lׅ/n30;ZZ)Z

    .line 68
    .line 69
    .line 70
    iget-object v2, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    invoke-virtual {v2, v8}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 75
    .line 76
    .line 77
    :cond_6
    iput-boolean v4, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_7
    if-ne v2, v6, :cond_8

    .line 81
    .line 82
    invoke-virtual {v3, v7}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 83
    .line 84
    .line 85
    :cond_8
    :goto_1
    iput v4, v1, Lׅ/q30;->Х:I

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_9
    iget v9, v1, Lׅ/q30;->X:I

    .line 89
    .line 90
    if-eqz v9, :cond_d

    .line 91
    .line 92
    if-eqz v2, :cond_c

    .line 93
    .line 94
    iput-boolean v5, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 95
    .line 96
    if-ne v9, v5, :cond_a

    .line 97
    .line 98
    invoke-virtual {p0, v7, v5, v4}, Lcom/maxmpz/widget/base/FastTextView;->u(Lׅ/n30;ZZ)Z

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->forceLayout()V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_a
    if-ne v9, v6, :cond_b

    .line 106
    .line 107
    invoke-virtual {v2, v8}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 108
    .line 109
    .line 110
    :cond_b
    :goto_2
    iput-boolean v4, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 111
    .line 112
    :cond_c
    iput v4, v1, Lׅ/q30;->X:I

    .line 113
    .line 114
    :cond_d
    iget v2, v1, Lׅ/q30;->Х:I

    .line 115
    .line 116
    if-eqz v2, :cond_11

    .line 117
    .line 118
    if-eqz v3, :cond_10

    .line 119
    .line 120
    iput-boolean v5, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 121
    .line 122
    if-ne v2, v5, :cond_e

    .line 123
    .line 124
    invoke-virtual {v3, v7}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 125
    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_e
    if-ne v2, v6, :cond_f

    .line 129
    .line 130
    invoke-virtual {v3, v8}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 131
    .line 132
    .line 133
    iget-object v2, v1, Lׅ/q30;->х:Lׅ/n30;

    .line 134
    .line 135
    invoke-virtual {p0, v2, v5, v5}, Lcom/maxmpz/widget/base/FastTextView;->u(Lׅ/n30;ZZ)Z

    .line 136
    .line 137
    .line 138
    iget-object v2, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 139
    .line 140
    if-eqz v2, :cond_f

    .line 141
    .line 142
    invoke-virtual {v2, v8}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 143
    .line 144
    .line 145
    :cond_f
    :goto_3
    iput-boolean v4, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 146
    .line 147
    :cond_10
    iput v4, v1, Lׅ/q30;->Х:I

    .line 148
    .line 149
    :cond_11
    :goto_4
    iput-object v7, v1, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 150
    .line 151
    iput-object v7, v1, Lׅ/q30;->х:Lׅ/n30;

    .line 152
    .line 153
    iget v2, v1, Lׅ/q30;->В:I

    .line 154
    .line 155
    iget-object v3, p0, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 156
    .line 157
    if-eqz p1, :cond_15

    .line 158
    .line 159
    and-int/lit8 p1, v2, 0x20

    .line 160
    .line 161
    if-eqz p1, :cond_12

    .line 162
    .line 163
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 164
    .line 165
    iget v6, v0, Lׅ/o30;->H:I

    .line 166
    .line 167
    if-eq p1, v6, :cond_12

    .line 168
    .line 169
    iput v6, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 170
    .line 171
    const/4 p1, 0x1

    .line 172
    goto :goto_5

    .line 173
    :cond_12
    const/4 p1, 0x0

    .line 174
    :goto_5
    and-int/lit16 v6, v2, 0x200

    .line 175
    .line 176
    if-eqz v6, :cond_14

    .line 177
    .line 178
    iget p1, v0, Lׅ/o30;->О:I

    .line 179
    .line 180
    if-eqz p1, :cond_13

    .line 181
    .line 182
    const/4 v4, 0x1

    .line 183
    :cond_13
    iput-boolean v4, p0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 184
    .line 185
    const/4 p1, 0x1

    .line 186
    :cond_14
    and-int/lit8 v0, v2, 0x1

    .line 187
    .line 188
    if-eqz v0, :cond_20

    .line 189
    .line 190
    iget v0, v1, Lׅ/q30;->О:I

    .line 191
    .line 192
    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 193
    .line 194
    .line 195
    goto/16 :goto_7

    .line 196
    .line 197
    :cond_15
    and-int/lit8 p1, v2, 0x20

    .line 198
    .line 199
    if-eqz p1, :cond_16

    .line 200
    .line 201
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 202
    .line 203
    iget v0, v1, Lׅ/q30;->o:I

    .line 204
    .line 205
    if-eq p1, v0, :cond_16

    .line 206
    .line 207
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 208
    .line 209
    const/4 p1, 0x1

    .line 210
    goto :goto_6

    .line 211
    :cond_16
    const/4 p1, 0x0

    .line 212
    :goto_6
    and-int/lit8 v0, v2, 0x8

    .line 213
    .line 214
    if-eqz v0, :cond_17

    .line 215
    .line 216
    iget p1, v1, Lׅ/q30;->Н:I

    .line 217
    .line 218
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->H:I

    .line 219
    .line 220
    const/4 p1, 0x1

    .line 221
    :cond_17
    and-int/lit8 v0, v2, 0x10

    .line 222
    .line 223
    if-eqz v0, :cond_18

    .line 224
    .line 225
    iget p1, v1, Lׅ/q30;->C:I

    .line 226
    .line 227
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 228
    .line 229
    const/4 p1, 0x1

    .line 230
    :cond_18
    and-int/lit8 v0, v2, 0x40

    .line 231
    .line 232
    if-eqz v0, :cond_19

    .line 233
    .line 234
    iget v0, v1, Lׅ/q30;->H:I

    .line 235
    .line 236
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->O:I

    .line 237
    .line 238
    :cond_19
    and-int/lit16 v0, v2, 0x80

    .line 239
    .line 240
    if-eqz v0, :cond_1a

    .line 241
    .line 242
    iget v0, v1, Lׅ/q30;->Р:I

    .line 243
    .line 244
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->О:I

    .line 245
    .line 246
    :cond_1a
    and-int/lit16 v0, v2, 0x100

    .line 247
    .line 248
    if-eqz v0, :cond_1b

    .line 249
    .line 250
    iget v0, v1, Lׅ/q30;->P:I

    .line 251
    .line 252
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    .line 253
    .line 254
    :cond_1b
    and-int/lit16 v0, v2, 0x200

    .line 255
    .line 256
    if-eqz v0, :cond_1c

    .line 257
    .line 258
    iget-boolean v0, v1, Lׅ/q30;->р:Z

    .line 259
    .line 260
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 261
    .line 262
    :cond_1c
    and-int/lit16 v0, v2, 0xbd8

    .line 263
    .line 264
    if-eqz v0, :cond_1f

    .line 265
    .line 266
    iget v0, v1, Lׅ/q30;->К:I

    .line 267
    .line 268
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 269
    .line 270
    iget v0, v1, Lׅ/q30;->K:I

    .line 271
    .line 272
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->u:I

    .line 273
    .line 274
    iput-boolean v5, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 275
    .line 276
    iget-object v0, v1, Lׅ/q30;->y:Landroid/graphics/Rect;

    .line 277
    .line 278
    if-eqz v0, :cond_1e

    .line 279
    .line 280
    iget-object v6, p0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 281
    .line 282
    if-eqz v6, :cond_1d

    .line 283
    .line 284
    iget-object v6, v6, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 285
    .line 286
    if-eqz v6, :cond_1d

    .line 287
    .line 288
    invoke-virtual {v6, v0}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 289
    .line 290
    .line 291
    :cond_1d
    iget-object v6, v1, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 292
    .line 293
    if-eqz v6, :cond_1e

    .line 294
    .line 295
    invoke-virtual {v6, v0}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 296
    .line 297
    .line 298
    :cond_1e
    iput-boolean v4, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 299
    .line 300
    :cond_1f
    and-int/lit8 v0, v2, 0x1

    .line 301
    .line 302
    if-eqz v0, :cond_20

    .line 303
    .line 304
    iget v0, v1, Lׅ/q30;->p:I

    .line 305
    .line 306
    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 307
    .line 308
    .line 309
    :cond_20
    :goto_7
    if-eqz p1, :cond_21

    .line 310
    .line 311
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->forceLayout()V

    .line 312
    .line 313
    .line 314
    :cond_21
    :goto_8
    return-void
.end method

.method public final l0(Lׅ/nm1;ILandroid/util/AttributeSet;IIILׅ/nm1;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p6

    .line 5
    iget-object v0, p1, Lׅ/nm1;->С:Lׅ/nm1;

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/o30;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    new-instance v1, Lׅ/o30;

    .line 15
    .line 16
    invoke-direct {v1}, Lׅ/o30;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v3, p0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    .line 20
    .line 21
    iput-object v3, v1, Lׅ/o30;->A:Lׅ/n30;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/maxmpz/widget/base/FastTextView;->h:Lׅ/n30;

    .line 24
    .line 25
    iput-object v3, v1, Lׅ/o30;->B:Lׅ/n30;

    .line 26
    .line 27
    iget-object v3, p0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 28
    .line 29
    iput-object v3, v1, Lׅ/o30;->X:Lׅ/n30;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/maxmpz/widget/base/FastTextView;->B:Landroid/content/res/ColorStateList;

    .line 32
    .line 33
    iput-object v3, v1, Lׅ/o30;->x:Landroid/content/res/ColorStateList;

    .line 34
    .line 35
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->H:I

    .line 36
    .line 37
    iput v3, v1, Lׅ/o30;->K:I

    .line 38
    .line 39
    iget-object v3, p0, Lcom/maxmpz/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 40
    .line 41
    iput-object v3, v1, Lׅ/o30;->y:Landroid/content/res/ColorStateList;

    .line 42
    .line 43
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 44
    .line 45
    iput v3, v1, Lׅ/o30;->H:I

    .line 46
    .line 47
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 48
    .line 49
    iput v3, v1, Lׅ/o30;->Р:I

    .line 50
    .line 51
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->O:I

    .line 52
    .line 53
    iput v3, v1, Lׅ/o30;->P:I

    .line 54
    .line 55
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->О:I

    .line 56
    .line 57
    iput v3, v1, Lׅ/o30;->р:I

    .line 58
    .line 59
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    .line 60
    .line 61
    iput v3, v1, Lׅ/o30;->p:I

    .line 62
    .line 63
    iget-boolean v3, p0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 64
    .line 65
    if-eqz v3, :cond_0

    .line 66
    .line 67
    const/4 v3, -0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    const/4 v3, 0x0

    .line 70
    :goto_0
    iput v3, v1, Lׅ/o30;->О:I

    .line 71
    .line 72
    iput-object v1, v0, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 73
    .line 74
    :cond_1
    iget v0, p1, Lׅ/nm1;->о:I

    .line 75
    .line 76
    if-nez v0, :cond_2

    .line 77
    .line 78
    const v0, 0x7f0d0133

    .line 79
    .line 80
    .line 81
    if-ne p2, v0, :cond_2

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_2
    if-eqz p7, :cond_3

    .line 85
    .line 86
    iget-object p2, p7, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast p2, Lׅ/o30;

    .line 89
    .line 90
    if-eqz p2, :cond_3

    .line 91
    .line 92
    :try_start_0
    invoke-virtual {p2}, Lׅ/o30;->clone()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    const-string p7, "null cannot be cast to non-null type com.maxmpz.widget.base.FastTextView.InnerSceneParams"

    .line 97
    .line 98
    invoke-static {p2, p7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    check-cast p2, Lׅ/o30;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    .line 103
    :goto_1
    move-object v1, p2

    .line 104
    goto :goto_2

    .line 105
    :catchall_0
    move-exception p1

    .line 106
    new-instance p2, Ljava/lang/AssertionError;

    .line 107
    .line 108
    invoke-direct {p2, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    throw p2

    .line 112
    :cond_3
    const/4 p2, 0x0

    .line 113
    goto :goto_1

    .line 114
    :goto_2
    if-nez v1, :cond_4

    .line 115
    .line 116
    new-instance v1, Lׅ/o30;

    .line 117
    .line 118
    invoke-direct {v1}, Lׅ/o30;-><init>()V

    .line 119
    .line 120
    .line 121
    :cond_4
    :goto_3
    iput-object v1, p1, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 122
    .line 123
    sget-object p1, Lׅ/m91;->t:[I

    .line 124
    .line 125
    invoke-virtual {p6, p3, p1, p4, p5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    const/16 p3, 0x17

    .line 134
    .line 135
    if-eqz p2, :cond_6

    .line 136
    .line 137
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 138
    .line 139
    if-lt p2, p3, :cond_5

    .line 140
    .line 141
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    goto :goto_4

    .line 146
    :cond_5
    invoke-static {v2, p6, p1}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    :goto_4
    iput-object p2, v1, Lׅ/o30;->x:Landroid/content/res/ColorStateList;

    .line 151
    .line 152
    :cond_6
    const/4 p2, 0x4

    .line 153
    iget p4, v1, Lׅ/o30;->K:I

    .line 154
    .line 155
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 156
    .line 157
    .line 158
    move-result p2

    .line 159
    iput p2, v1, Lׅ/o30;->K:I

    .line 160
    .line 161
    const/4 p2, 0x1

    .line 162
    iget p4, v1, Lׅ/o30;->H:I

    .line 163
    .line 164
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 165
    .line 166
    .line 167
    move-result p2

    .line 168
    iput p2, v1, Lׅ/o30;->H:I

    .line 169
    .line 170
    const/4 p2, 0x2

    .line 171
    iget p4, v1, Lׅ/o30;->Р:I

    .line 172
    .line 173
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    iput p2, v1, Lׅ/o30;->Р:I

    .line 178
    .line 179
    const/16 p2, 0x9

    .line 180
    .line 181
    iget p4, v1, Lׅ/o30;->P:I

    .line 182
    .line 183
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 184
    .line 185
    .line 186
    move-result p2

    .line 187
    iput p2, v1, Lׅ/o30;->P:I

    .line 188
    .line 189
    const/4 p2, 0x5

    .line 190
    iget p4, v1, Lׅ/o30;->р:I

    .line 191
    .line 192
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 193
    .line 194
    .line 195
    move-result p2

    .line 196
    iput p2, v1, Lׅ/o30;->р:I

    .line 197
    .line 198
    const/16 p2, 0xa

    .line 199
    .line 200
    iget p4, v1, Lׅ/o30;->p:I

    .line 201
    .line 202
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 203
    .line 204
    .line 205
    move-result p2

    .line 206
    iput p2, v1, Lׅ/o30;->p:I

    .line 207
    .line 208
    const/16 p2, 0x8

    .line 209
    .line 210
    iget p4, v1, Lׅ/o30;->О:I

    .line 211
    .line 212
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 213
    .line 214
    .line 215
    move-result p2

    .line 216
    iput p2, v1, Lׅ/o30;->О:I

    .line 217
    .line 218
    const/4 p2, 0x7

    .line 219
    iget-object p4, v1, Lׅ/o30;->B:Lׅ/n30;

    .line 220
    .line 221
    invoke-static {p1, p2, p4}, Lcom/maxmpz/widget/base/FastTextView;->j(Landroid/content/res/TypedArray;ILׅ/n30;)Lׅ/n30;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    iput-object p2, v1, Lׅ/o30;->B:Lׅ/n30;

    .line 226
    .line 227
    const/4 p2, 0x3

    .line 228
    iget-object p4, v1, Lׅ/o30;->A:Lׅ/n30;

    .line 229
    .line 230
    invoke-static {p1, p2, p4}, Lcom/maxmpz/widget/base/FastTextView;->j(Landroid/content/res/TypedArray;ILׅ/n30;)Lׅ/n30;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    iput-object p2, v1, Lׅ/o30;->A:Lׅ/n30;

    .line 235
    .line 236
    const/4 p2, 0x6

    .line 237
    iget-object p4, v1, Lׅ/o30;->X:Lׅ/n30;

    .line 238
    .line 239
    invoke-static {p1, p2, p4}, Lcom/maxmpz/widget/base/FastTextView;->j(Landroid/content/res/TypedArray;ILׅ/n30;)Lׅ/n30;

    .line 240
    .line 241
    .line 242
    move-result-object p2

    .line 243
    iput-object p2, v1, Lׅ/o30;->X:Lׅ/n30;

    .line 244
    .line 245
    const/16 p2, 0xb

    .line 246
    .line 247
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 248
    .line 249
    .line 250
    move-result p4

    .line 251
    if-eqz p4, :cond_8

    .line 252
    .line 253
    sget p4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 254
    .line 255
    if-lt p4, p3, :cond_7

    .line 256
    .line 257
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    goto :goto_5

    .line 262
    :cond_7
    invoke-static {p2, p6, p1}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    :goto_5
    iput-object p2, v1, Lׅ/o30;->y:Landroid/content/res/ColorStateList;

    .line 267
    .line 268
    :cond_8
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 269
    .line 270
    .line 271
    return-void
.end method

.method public o(I)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 6
    .line 7
    iget-boolean v3, v0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 8
    .line 9
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->J:I

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-static {v2}, Lׅ/mr;->x(Landroid/database/CharArrayBuffer;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    if-gtz v1, :cond_1

    .line 24
    .line 25
    :cond_0
    move/from16 v18, v4

    .line 26
    .line 27
    goto/16 :goto_1e

    .line 28
    .line 29
    :cond_1
    iput-boolean v6, v0, Lcom/maxmpz/widget/base/FastTextView;->e0:Z

    .line 30
    .line 31
    iget v3, v2, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 32
    .line 33
    iget-object v7, v0, Lcom/maxmpz/widget/base/FastTextView;->E:[F

    .line 34
    .line 35
    if-eqz v7, :cond_2

    .line 36
    .line 37
    invoke-static {v7, v3}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    new-array v3, v3, [F

    .line 43
    .line 44
    :goto_0
    iput-object v3, v0, Lcom/maxmpz/widget/base/FastTextView;->E:[F

    .line 45
    .line 46
    iget-object v7, v2, Landroid/database/CharArrayBuffer;->data:[C

    .line 47
    .line 48
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->F:I

    .line 49
    .line 50
    const/4 v9, -0x1

    .line 51
    if-ne v8, v9, :cond_3

    .line 52
    .line 53
    iget-object v8, v0, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 54
    .line 55
    iget v10, v2, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 56
    .line 57
    invoke-virtual {v8, v7, v5, v10, v3}, Landroid/graphics/Paint;->getTextWidths([CII[F)I

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    iput v8, v0, Lcom/maxmpz/widget/base/FastTextView;->F:I

    .line 62
    .line 63
    :cond_3
    if-ltz v8, :cond_4

    .line 64
    .line 65
    iget v10, v2, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 66
    .line 67
    if-eq v8, v10, :cond_4

    .line 68
    .line 69
    iput v8, v2, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 70
    .line 71
    :cond_4
    iget v2, v0, Lcom/maxmpz/widget/base/FastTextView;->H:I

    .line 72
    .line 73
    if-ne v2, v6, :cond_5

    .line 74
    .line 75
    const/4 v10, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_5
    const/4 v10, 0x0

    .line 78
    :goto_1
    const/4 v5, -0x1

    .line 79
    const/4 v11, 0x0

    .line 80
    const/4 v12, 0x0

    .line 81
    const/4 v13, 0x0

    .line 82
    const/4 v14, 0x0

    .line 83
    const/4 v15, 0x0

    .line 84
    const/16 v16, 0x0

    .line 85
    .line 86
    const/16 v17, 0x1

    .line 87
    .line 88
    const/16 v18, 0x0

    .line 89
    .line 90
    const/16 v19, 0x0

    .line 91
    .line 92
    const/16 v20, 0x0

    .line 93
    .line 94
    const/16 v21, 0x0

    .line 95
    .line 96
    :goto_2
    if-ge v12, v8, :cond_c

    .line 97
    .line 98
    aget-char v9, v7, v12

    .line 99
    .line 100
    aget v22, v3, v12

    .line 101
    .line 102
    iget-boolean v6, v0, Lcom/maxmpz/widget/base/FastTextView;->Р:Z

    .line 103
    .line 104
    move-object/from16 v25, v3

    .line 105
    .line 106
    const/16 v3, 0xa

    .line 107
    .line 108
    if-ne v9, v3, :cond_8

    .line 109
    .line 110
    if-nez v10, :cond_7

    .line 111
    .line 112
    if-eqz v6, :cond_6

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_6
    move/from16 v26, v22

    .line 116
    .line 117
    const/16 v22, 0x1

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_7
    :goto_3
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastTextView;->b()V

    .line 121
    .line 122
    .line 123
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->v:F

    .line 124
    .line 125
    move/from16 v26, v9

    .line 126
    .line 127
    const/16 v9, 0x20

    .line 128
    .line 129
    :goto_4
    const/16 v22, 0x0

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_8
    move/from16 v26, v22

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :goto_5
    if-nez v13, :cond_d

    .line 136
    .line 137
    if-lez v14, :cond_d

    .line 138
    .line 139
    :goto_6
    add-int/lit8 v3, v8, -0x1

    .line 140
    .line 141
    if-ge v12, v3, :cond_b

    .line 142
    .line 143
    const/16 v3, 0x20

    .line 144
    .line 145
    if-eq v9, v3, :cond_9

    .line 146
    .line 147
    const/16 v3, 0x9

    .line 148
    .line 149
    if-ne v9, v3, :cond_a

    .line 150
    .line 151
    :cond_9
    const/16 v3, 0xa

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :cond_a
    if-eqz v10, :cond_b

    .line 155
    .line 156
    const/16 v3, 0xa

    .line 157
    .line 158
    if-ne v9, v3, :cond_b

    .line 159
    .line 160
    :goto_7
    add-int/lit8 v18, v12, 0x1

    .line 161
    .line 162
    aget-char v9, v7, v18

    .line 163
    .line 164
    aget v26, v25, v18

    .line 165
    .line 166
    move/from16 v12, v18

    .line 167
    .line 168
    goto :goto_6

    .line 169
    :cond_b
    if-ne v12, v8, :cond_d

    .line 170
    .line 171
    invoke-virtual {v0, v14, v11}, Lcom/maxmpz/widget/base/FastTextView;->q(II)V

    .line 172
    .line 173
    .line 174
    add-int/lit8 v14, v14, 0x1

    .line 175
    .line 176
    add-int/2addr v11, v4

    .line 177
    :cond_c
    move/from16 v18, v4

    .line 178
    .line 179
    :goto_8
    move/from16 v1, v21

    .line 180
    .line 181
    goto/16 :goto_19

    .line 182
    .line 183
    :cond_d
    move/from16 v3, v18

    .line 184
    .line 185
    add-float v15, v15, v26

    .line 186
    .line 187
    move/from16 v18, v4

    .line 188
    .line 189
    add-int/lit8 v4, v13, 0x1

    .line 190
    .line 191
    if-nez v6, :cond_e

    .line 192
    .line 193
    const/high16 v6, 0x3f000000    # 0.5f

    .line 194
    .line 195
    add-float/2addr v6, v15

    .line 196
    float-to-int v6, v6

    .line 197
    if-le v6, v1, :cond_e

    .line 198
    .line 199
    const/4 v6, 0x1

    .line 200
    goto :goto_9

    .line 201
    :cond_e
    const/4 v6, 0x0

    .line 202
    :goto_9
    move/from16 v24, v6

    .line 203
    .line 204
    add-int/lit8 v6, v8, -0x1

    .line 205
    .line 206
    if-ne v12, v6, :cond_f

    .line 207
    .line 208
    const/16 v27, 0x1

    .line 209
    .line 210
    goto :goto_a

    .line 211
    :cond_f
    const/16 v27, 0x0

    .line 212
    .line 213
    :goto_a
    if-nez v24, :cond_15

    .line 214
    .line 215
    if-nez v22, :cond_15

    .line 216
    .line 217
    if-eqz v27, :cond_10

    .line 218
    .line 219
    goto :goto_d

    .line 220
    :cond_10
    if-nez v10, :cond_12

    .line 221
    .line 222
    invoke-static {v9}, Ljava/lang/Character;->isSpace(C)Z

    .line 223
    .line 224
    .line 225
    move-result v6

    .line 226
    if-eqz v6, :cond_14

    .line 227
    .line 228
    const/4 v6, 0x1

    .line 229
    if-ne v4, v6, :cond_11

    .line 230
    .line 231
    const/16 v17, 0x0

    .line 232
    .line 233
    :cond_11
    const/4 v6, -0x1

    .line 234
    if-eq v5, v6, :cond_13

    .line 235
    .line 236
    if-eqz v19, :cond_12

    .line 237
    .line 238
    goto :goto_c

    .line 239
    :cond_12
    move v13, v4

    .line 240
    :goto_b
    const/16 v23, 0x1

    .line 241
    .line 242
    move v4, v3

    .line 243
    move v3, v10

    .line 244
    goto/16 :goto_18

    .line 245
    .line 246
    :cond_13
    :goto_c
    sub-float v20, v15, v26

    .line 247
    .line 248
    move v13, v4

    .line 249
    move v5, v12

    .line 250
    const/16 v19, 0x0

    .line 251
    .line 252
    goto :goto_b

    .line 253
    :cond_14
    move v13, v4

    .line 254
    const/16 v17, 0x1

    .line 255
    .line 256
    const/16 v19, 0x1

    .line 257
    .line 258
    goto :goto_b

    .line 259
    :cond_15
    :goto_d
    if-eqz v22, :cond_17

    .line 260
    .line 261
    add-int/lit8 v4, v12, 0x1

    .line 262
    .line 263
    cmpl-float v5, v26, v16

    .line 264
    .line 265
    if-lez v5, :cond_16

    .line 266
    .line 267
    sub-float v15, v15, v26

    .line 268
    .line 269
    int-to-float v5, v1

    .line 270
    cmpl-float v9, v15, v5

    .line 271
    .line 272
    if-lez v9, :cond_16

    .line 273
    .line 274
    move v9, v12

    .line 275
    move v12, v4

    .line 276
    move v4, v9

    .line 277
    move v15, v5

    .line 278
    :goto_e
    const/4 v9, -0x1

    .line 279
    goto/16 :goto_12

    .line 280
    .line 281
    :cond_16
    move v9, v12

    .line 282
    move v12, v4

    .line 283
    move v4, v9

    .line 284
    goto :goto_e

    .line 285
    :cond_17
    move/from16 v19, v5

    .line 286
    .line 287
    if-eqz v24, :cond_19

    .line 288
    .line 289
    const/4 v5, 0x1

    .line 290
    if-ne v4, v5, :cond_19

    .line 291
    .line 292
    int-to-float v15, v1

    .line 293
    add-int/lit8 v5, v12, 0x1

    .line 294
    .line 295
    invoke-static {v9}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 296
    .line 297
    .line 298
    move-result v9

    .line 299
    if-eqz v9, :cond_18

    .line 300
    .line 301
    if-ge v12, v6, :cond_18

    .line 302
    .line 303
    add-int/lit8 v12, v12, 0x2

    .line 304
    .line 305
    add-int/lit8 v13, v13, 0x2

    .line 306
    .line 307
    move v4, v5

    .line 308
    goto :goto_e

    .line 309
    :cond_18
    move v13, v4

    .line 310
    move v4, v12

    .line 311
    const/4 v9, -0x1

    .line 312
    :goto_f
    move v12, v5

    .line 313
    goto :goto_12

    .line 314
    :cond_19
    if-eqz v24, :cond_1d

    .line 315
    .line 316
    invoke-static {v9}, Ljava/lang/Character;->isSpace(C)Z

    .line 317
    .line 318
    .line 319
    move-result v5

    .line 320
    if-eqz v5, :cond_1a

    .line 321
    .line 322
    sub-float v20, v15, v26

    .line 323
    .line 324
    move v5, v12

    .line 325
    :goto_10
    const/4 v9, -0x1

    .line 326
    goto :goto_11

    .line 327
    :cond_1a
    move/from16 v5, v19

    .line 328
    .line 329
    goto :goto_10

    .line 330
    :goto_11
    if-eq v5, v9, :cond_1b

    .line 331
    .line 332
    if-eqz v17, :cond_1b

    .line 333
    .line 334
    sub-int v13, v5, v3

    .line 335
    .line 336
    add-int/lit8 v12, v5, -0x1

    .line 337
    .line 338
    move v4, v12

    .line 339
    move/from16 v15, v20

    .line 340
    .line 341
    goto :goto_f

    .line 342
    :cond_1b
    int-to-float v5, v1

    .line 343
    cmpl-float v5, v15, v5

    .line 344
    .line 345
    if-lez v5, :cond_1c

    .line 346
    .line 347
    sub-float v15, v15, v26

    .line 348
    .line 349
    add-int/lit8 v4, v12, -0x1

    .line 350
    .line 351
    goto :goto_12

    .line 352
    :cond_1c
    add-int/lit8 v5, v12, 0x1

    .line 353
    .line 354
    move v13, v4

    .line 355
    move v4, v12

    .line 356
    goto :goto_f

    .line 357
    :cond_1d
    const/4 v9, -0x1

    .line 358
    move v13, v4

    .line 359
    move v4, v12

    .line 360
    :goto_12
    if-lez v14, :cond_1e

    .line 361
    .line 362
    iget v5, v0, Lcom/maxmpz/widget/base/FastTextView;->A:I

    .line 363
    .line 364
    add-int/2addr v11, v5

    .line 365
    :cond_1e
    invoke-virtual {v0, v14, v11}, Lcom/maxmpz/widget/base/FastTextView;->f(II)Lׅ/p30;

    .line 366
    .line 367
    .line 368
    move-result-object v5

    .line 369
    iput v3, v5, Lׅ/p30;->Х:I

    .line 370
    .line 371
    iput v13, v5, Lׅ/p30;->X:I

    .line 372
    .line 373
    const/4 v3, 0x0

    .line 374
    iput v3, v5, Lׅ/p30;->В:I

    .line 375
    .line 376
    move v3, v10

    .line 377
    float-to-double v9, v15

    .line 378
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 379
    .line 380
    .line 381
    move-result-wide v9

    .line 382
    double-to-int v9, v9

    .line 383
    iput v9, v5, Lׅ/p30;->x:I

    .line 384
    .line 385
    iput v9, v5, Lׅ/p30;->А:I

    .line 386
    .line 387
    const/high16 v9, -0x80000000

    .line 388
    .line 389
    iput v9, v5, Lׅ/p30;->у:I

    .line 390
    .line 391
    iput v9, v5, Lׅ/p30;->y:I

    .line 392
    .line 393
    add-int v11, v11, v18

    .line 394
    .line 395
    cmpl-float v9, v15, v21

    .line 396
    .line 397
    if-lez v9, :cond_1f

    .line 398
    .line 399
    move/from16 v21, v15

    .line 400
    .line 401
    :cond_1f
    add-int/lit8 v9, v14, 0x1

    .line 402
    .line 403
    if-lt v9, v2, :cond_28

    .line 404
    .line 405
    iget v2, v0, Lcom/maxmpz/widget/base/FastTextView;->x:I

    .line 406
    .line 407
    const/4 v3, 0x3

    .line 408
    if-ne v2, v3, :cond_27

    .line 409
    .line 410
    if-ge v4, v6, :cond_27

    .line 411
    .line 412
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastTextView;->b()V

    .line 413
    .line 414
    .line 415
    iget v2, v5, Lׅ/p30;->x:I

    .line 416
    .line 417
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->w:I

    .line 418
    .line 419
    sub-int v6, v1, v3

    .line 420
    .line 421
    if-gt v2, v6, :cond_20

    .line 422
    .line 423
    goto :goto_15

    .line 424
    :cond_20
    if-gt v1, v3, :cond_21

    .line 425
    .line 426
    const/4 v3, 0x0

    .line 427
    iput v3, v5, Lׅ/p30;->X:I

    .line 428
    .line 429
    const/4 v2, 0x0

    .line 430
    goto :goto_15

    .line 431
    :cond_21
    const/4 v3, 0x0

    .line 432
    sub-int v2, v1, v2

    .line 433
    .line 434
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 435
    .line 436
    .line 437
    move-result v2

    .line 438
    int-to-float v2, v2

    .line 439
    :goto_13
    iget v3, v5, Lׅ/p30;->Х:I

    .line 440
    .line 441
    if-lt v4, v3, :cond_23

    .line 442
    .line 443
    aget v6, v25, v4

    .line 444
    .line 445
    add-float/2addr v2, v6

    .line 446
    iget v6, v0, Lcom/maxmpz/widget/base/FastTextView;->w:I

    .line 447
    .line 448
    int-to-float v6, v6

    .line 449
    cmpl-float v6, v2, v6

    .line 450
    .line 451
    if-ltz v6, :cond_22

    .line 452
    .line 453
    goto :goto_14

    .line 454
    :cond_22
    add-int/lit8 v4, v4, -0x1

    .line 455
    .line 456
    goto :goto_13

    .line 457
    :cond_23
    :goto_14
    sub-int/2addr v4, v3

    .line 458
    iput v4, v5, Lׅ/p30;->X:I

    .line 459
    .line 460
    invoke-static {v2}, Lkotlin/math/MathKt;->А(F)I

    .line 461
    .line 462
    .line 463
    move-result v2

    .line 464
    sub-int v2, v1, v2

    .line 465
    .line 466
    :goto_15
    iget-boolean v3, v0, Lcom/maxmpz/widget/base/FastTextView;->с:Z

    .line 467
    .line 468
    if-eqz v3, :cond_24

    .line 469
    .line 470
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 471
    .line 472
    and-int/lit8 v3, v3, 0x7

    .line 473
    .line 474
    const/4 v6, 0x1

    .line 475
    if-eq v3, v6, :cond_24

    .line 476
    .line 477
    if-lez v2, :cond_26

    .line 478
    .line 479
    sub-int v3, v1, v2

    .line 480
    .line 481
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->w:I

    .line 482
    .line 483
    sub-int/2addr v3, v4

    .line 484
    div-int/lit8 v3, v3, 0x2

    .line 485
    .line 486
    add-int/2addr v2, v3

    .line 487
    goto :goto_16

    .line 488
    :cond_24
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->w:I

    .line 489
    .line 490
    add-int/2addr v3, v2

    .line 491
    if-le v3, v1, :cond_25

    .line 492
    .line 493
    goto :goto_16

    .line 494
    :cond_25
    move v1, v3

    .line 495
    :cond_26
    :goto_16
    iput v2, v5, Lׅ/p30;->у:I

    .line 496
    .line 497
    iput v2, v5, Lׅ/p30;->y:I

    .line 498
    .line 499
    iput v1, v5, Lׅ/p30;->А:I

    .line 500
    .line 501
    iput v1, v5, Lׅ/p30;->x:I

    .line 502
    .line 503
    int-to-float v1, v1

    .line 504
    cmpl-float v2, v1, v21

    .line 505
    .line 506
    if-lez v2, :cond_27

    .line 507
    .line 508
    move/from16 v21, v1

    .line 509
    .line 510
    :cond_27
    move v14, v9

    .line 511
    goto/16 :goto_8

    .line 512
    .line 513
    :cond_28
    if-eqz v22, :cond_2a

    .line 514
    .line 515
    if-ne v4, v6, :cond_2a

    .line 516
    .line 517
    invoke-virtual {v0, v9, v11}, Lcom/maxmpz/widget/base/FastTextView;->q(II)V

    .line 518
    .line 519
    .line 520
    add-int v11, v11, v18

    .line 521
    .line 522
    add-int/lit8 v14, v14, 0x2

    .line 523
    .line 524
    if-lt v14, v2, :cond_29

    .line 525
    .line 526
    goto/16 :goto_8

    .line 527
    .line 528
    :cond_29
    move v5, v12

    .line 529
    move v12, v4

    .line 530
    move v4, v5

    .line 531
    :goto_17
    const/4 v5, -0x1

    .line 532
    const/4 v13, 0x0

    .line 533
    const/4 v15, 0x0

    .line 534
    const/16 v17, 0x1

    .line 535
    .line 536
    const/16 v19, 0x0

    .line 537
    .line 538
    const/16 v20, 0x0

    .line 539
    .line 540
    const/16 v23, 0x1

    .line 541
    .line 542
    goto :goto_18

    .line 543
    :cond_2a
    move v5, v12

    .line 544
    move v12, v4

    .line 545
    move v4, v5

    .line 546
    move v14, v9

    .line 547
    goto :goto_17

    .line 548
    :goto_18
    add-int/lit8 v12, v12, 0x1

    .line 549
    .line 550
    move/from16 v6, v18

    .line 551
    .line 552
    move/from16 v18, v4

    .line 553
    .line 554
    move v4, v6

    .line 555
    move v10, v3

    .line 556
    move-object/from16 v3, v25

    .line 557
    .line 558
    const/4 v6, 0x1

    .line 559
    const/4 v9, -0x1

    .line 560
    goto/16 :goto_2

    .line 561
    .line 562
    :goto_19
    if-lez v14, :cond_30

    .line 563
    .line 564
    iput v14, v0, Lcom/maxmpz/widget/base/FastTextView;->z:I

    .line 565
    .line 566
    float-to-double v1, v1

    .line 567
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 568
    .line 569
    .line 570
    move-result-wide v1

    .line 571
    double-to-int v1, v1

    .line 572
    iput v1, v0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 573
    .line 574
    iget v2, v0, Lcom/maxmpz/widget/base/FastTextView;->k:I

    .line 575
    .line 576
    sub-int/2addr v11, v2

    .line 577
    iget v2, v0, Lcom/maxmpz/widget/base/FastTextView;->l:I

    .line 578
    .line 579
    sub-int/2addr v11, v2

    .line 580
    iput v11, v0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 581
    .line 582
    iget v2, v0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 583
    .line 584
    and-int/lit8 v2, v2, 0x7

    .line 585
    .line 586
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->z:I

    .line 587
    .line 588
    iget-object v4, v0, Lcom/maxmpz/widget/base/FastTextView;->D:[Lׅ/p30;

    .line 589
    .line 590
    const/4 v6, 0x1

    .line 591
    if-eq v2, v6, :cond_2d

    .line 592
    .line 593
    const/4 v5, 0x5

    .line 594
    if-eq v2, v5, :cond_2b

    .line 595
    .line 596
    const/4 v1, 0x0

    .line 597
    :goto_1a
    if-ge v1, v3, :cond_2f

    .line 598
    .line 599
    aget-object v2, v4, v1

    .line 600
    .line 601
    const/4 v5, 0x0

    .line 602
    iput v5, v2, Lׅ/p30;->В:I

    .line 603
    .line 604
    iget v5, v2, Lׅ/p30;->x:I

    .line 605
    .line 606
    iput v5, v2, Lׅ/p30;->А:I

    .line 607
    .line 608
    iget v5, v2, Lׅ/p30;->у:I

    .line 609
    .line 610
    iput v5, v2, Lׅ/p30;->y:I

    .line 611
    .line 612
    add-int/lit8 v1, v1, 0x1

    .line 613
    .line 614
    goto :goto_1a

    .line 615
    :cond_2b
    const/4 v2, 0x0

    .line 616
    :goto_1b
    if-ge v2, v3, :cond_2f

    .line 617
    .line 618
    aget-object v5, v4, v2

    .line 619
    .line 620
    iget v6, v5, Lׅ/p30;->x:I

    .line 621
    .line 622
    sub-int v6, v1, v6

    .line 623
    .line 624
    iput v6, v5, Lׅ/p30;->В:I

    .line 625
    .line 626
    iput v1, v5, Lׅ/p30;->А:I

    .line 627
    .line 628
    iget v6, v5, Lׅ/p30;->y:I

    .line 629
    .line 630
    const/high16 v9, -0x80000000

    .line 631
    .line 632
    if-eq v6, v9, :cond_2c

    .line 633
    .line 634
    iget v6, v0, Lcom/maxmpz/widget/base/FastTextView;->w:I

    .line 635
    .line 636
    sub-int v6, v1, v6

    .line 637
    .line 638
    iput v6, v5, Lׅ/p30;->y:I

    .line 639
    .line 640
    if-gez v6, :cond_2c

    .line 641
    .line 642
    const/4 v6, 0x0

    .line 643
    iput v6, v5, Lׅ/p30;->y:I

    .line 644
    .line 645
    :cond_2c
    add-int/lit8 v2, v2, 0x1

    .line 646
    .line 647
    goto :goto_1b

    .line 648
    :cond_2d
    const/4 v2, 0x0

    .line 649
    :goto_1c
    if-ge v2, v3, :cond_2f

    .line 650
    .line 651
    aget-object v5, v4, v2

    .line 652
    .line 653
    iget v6, v5, Lׅ/p30;->x:I

    .line 654
    .line 655
    sub-int v6, v1, v6

    .line 656
    .line 657
    int-to-float v6, v6

    .line 658
    const/high16 v7, 0x40000000    # 2.0f

    .line 659
    .line 660
    div-float/2addr v6, v7

    .line 661
    invoke-static {v6}, Lkotlin/math/MathKt;->А(F)I

    .line 662
    .line 663
    .line 664
    move-result v6

    .line 665
    iput v6, v5, Lׅ/p30;->В:I

    .line 666
    .line 667
    iget v7, v5, Lׅ/p30;->x:I

    .line 668
    .line 669
    add-int/2addr v6, v7

    .line 670
    iput v6, v5, Lׅ/p30;->А:I

    .line 671
    .line 672
    iget v7, v5, Lׅ/p30;->y:I

    .line 673
    .line 674
    const/high16 v9, -0x80000000

    .line 675
    .line 676
    if-eq v7, v9, :cond_2e

    .line 677
    .line 678
    iget v7, v0, Lcom/maxmpz/widget/base/FastTextView;->w:I

    .line 679
    .line 680
    sub-int/2addr v6, v7

    .line 681
    const/4 v7, 0x0

    .line 682
    invoke-static {v7, v6}, Ljava/lang/Math;->max(II)I

    .line 683
    .line 684
    .line 685
    move-result v6

    .line 686
    iput v6, v5, Lׅ/p30;->y:I

    .line 687
    .line 688
    goto :goto_1d

    .line 689
    :cond_2e
    const/4 v7, 0x0

    .line 690
    :goto_1d
    add-int/lit8 v2, v2, 0x1

    .line 691
    .line 692
    goto :goto_1c

    .line 693
    :cond_2f
    return-void

    .line 694
    :cond_30
    const/4 v7, 0x0

    .line 695
    invoke-virtual {v0, v7, v7}, Lcom/maxmpz/widget/base/FastTextView;->q(II)V

    .line 696
    .line 697
    .line 698
    const/4 v6, 0x1

    .line 699
    iput v6, v0, Lcom/maxmpz/widget/base/FastTextView;->z:I

    .line 700
    .line 701
    iput v7, v0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 702
    .line 703
    iget v1, v0, Lcom/maxmpz/widget/base/FastTextView;->k:I

    .line 704
    .line 705
    sub-int v4, v18, v1

    .line 706
    .line 707
    iget v1, v0, Lcom/maxmpz/widget/base/FastTextView;->l:I

    .line 708
    .line 709
    sub-int/2addr v4, v1

    .line 710
    iput v4, v0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 711
    .line 712
    return-void

    .line 713
    :goto_1e
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 714
    .line 715
    if-nez v1, :cond_32

    .line 716
    .line 717
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/FastTextView;->С:Z

    .line 718
    .line 719
    if-eqz v1, :cond_31

    .line 720
    .line 721
    goto :goto_20

    .line 722
    :cond_31
    const/4 v6, 0x0

    .line 723
    :goto_1f
    const/4 v3, 0x0

    .line 724
    goto :goto_21

    .line 725
    :cond_32
    :goto_20
    const/4 v6, 0x1

    .line 726
    goto :goto_1f

    .line 727
    :goto_21
    invoke-virtual {v0, v3, v3}, Lcom/maxmpz/widget/base/FastTextView;->q(II)V

    .line 728
    .line 729
    .line 730
    const/4 v5, 0x1

    .line 731
    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->z:I

    .line 732
    .line 733
    iput v3, v0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 734
    .line 735
    if-eqz v6, :cond_33

    .line 736
    .line 737
    const/4 v5, 0x0

    .line 738
    goto :goto_22

    .line 739
    :cond_33
    iget v1, v0, Lcom/maxmpz/widget/base/FastTextView;->k:I

    .line 740
    .line 741
    sub-int v4, v18, v1

    .line 742
    .line 743
    iget v1, v0, Lcom/maxmpz/widget/base/FastTextView;->l:I

    .line 744
    .line 745
    sub-int v5, v4, v1

    .line 746
    .line 747
    :goto_22
    iput v5, v0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 748
    .line 749
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v7, 0x0

    .line 6
    iput-boolean v7, v0, Lcom/maxmpz/widget/base/FastTextView;->T:Z

    .line 7
    .line 8
    iget-object v8, v0, Lcom/maxmpz/widget/base/FastTextView;->D:[Lׅ/p30;

    .line 9
    .line 10
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->z:I

    .line 11
    .line 12
    if-nez v9, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    iget-boolean v4, v0, Lcom/maxmpz/widget/base/FastTextView;->d0:Z

    .line 24
    .line 25
    const/4 v10, 0x2

    .line 26
    const/4 v11, 0x1

    .line 27
    if-eqz v4, :cond_8

    .line 28
    .line 29
    iget-object v5, v0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    if-eqz v5, :cond_8

    .line 32
    .line 33
    iget v6, v0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    .line 34
    .line 35
    const/4 v12, -0x2

    .line 36
    if-eq v6, v12, :cond_6

    .line 37
    .line 38
    const/4 v12, -0x1

    .line 39
    if-eq v6, v12, :cond_4

    .line 40
    .line 41
    const/high16 v12, 0x40000000    # 2.0f

    .line 42
    .line 43
    if-eqz v6, :cond_3

    .line 44
    .line 45
    if-eq v6, v11, :cond_2

    .line 46
    .line 47
    if-ne v6, v10, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    iget v13, v0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 54
    .line 55
    sub-int v14, v3, v6

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 58
    .line 59
    .line 60
    move-result v15

    .line 61
    sub-int/2addr v14, v15

    .line 62
    sub-int/2addr v14, v13

    .line 63
    int-to-float v13, v14

    .line 64
    div-float/2addr v13, v12

    .line 65
    int-to-float v6, v6

    .line 66
    add-float/2addr v13, v6

    .line 67
    invoke-static {v13}, Lkotlin/math/MathKt;->А(F)I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    iget v12, v0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 72
    .line 73
    sub-int v12, v2, v12

    .line 74
    .line 75
    iget v13, v0, Lcom/maxmpz/widget/base/FastTextView;->O:I

    .line 76
    .line 77
    sub-int/2addr v12, v13

    .line 78
    invoke-virtual {v0, v5, v12, v6}, Lcom/maxmpz/widget/base/FastTextView;->v(Landroid/graphics/drawable/Drawable;II)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_0

    .line 82
    .line 83
    :cond_1
    new-instance v1, Ljava/lang/AssertionError;

    .line 84
    .line 85
    iget v2, v0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    .line 86
    .line 87
    invoke-direct {v1, v2}, Ljava/lang/AssertionError;-><init>(I)V

    .line 88
    .line 89
    .line 90
    throw v1

    .line 91
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    iget v13, v0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 96
    .line 97
    sub-int v14, v2, v6

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 100
    .line 101
    .line 102
    move-result v15

    .line 103
    sub-int/2addr v14, v15

    .line 104
    sub-int/2addr v14, v13

    .line 105
    int-to-float v13, v14

    .line 106
    div-float/2addr v13, v12

    .line 107
    int-to-float v6, v6

    .line 108
    add-float/2addr v13, v6

    .line 109
    invoke-static {v13}, Lkotlin/math/MathKt;->А(F)I

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    iget v12, v0, Lcom/maxmpz/widget/base/FastTextView;->O:I

    .line 114
    .line 115
    invoke-virtual {v0, v5, v6, v12}, Lcom/maxmpz/widget/base/FastTextView;->v(Landroid/graphics/drawable/Drawable;II)V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_0

    .line 119
    .line 120
    :cond_3
    iget v6, v0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 121
    .line 122
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 123
    .line 124
    .line 125
    move-result v13

    .line 126
    sub-int v14, v3, v13

    .line 127
    .line 128
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 129
    .line 130
    .line 131
    move-result v15

    .line 132
    sub-int/2addr v14, v15

    .line 133
    sub-int/2addr v14, v6

    .line 134
    int-to-float v6, v14

    .line 135
    div-float/2addr v6, v12

    .line 136
    int-to-float v12, v13

    .line 137
    add-float/2addr v6, v12

    .line 138
    invoke-static {v6}, Lkotlin/math/MathKt;->А(F)I

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    iget v12, v0, Lcom/maxmpz/widget/base/FastTextView;->O:I

    .line 143
    .line 144
    invoke-virtual {v0, v5, v12, v6}, Lcom/maxmpz/widget/base/FastTextView;->v(Landroid/graphics/drawable/Drawable;II)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_4
    sget-object v6, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 149
    .line 150
    sget-object v19, Lׅ/kx1;->B:Landroid/graphics/Rect;

    .line 151
    .line 152
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 153
    .line 154
    .line 155
    move-result v12

    .line 156
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 157
    .line 158
    .line 159
    move-result v13

    .line 160
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 161
    .line 162
    .line 163
    move-result v14

    .line 164
    sub-int v14, v2, v14

    .line 165
    .line 166
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 167
    .line 168
    .line 169
    move-result v15

    .line 170
    sub-int v15, v3, v15

    .line 171
    .line 172
    invoke-virtual {v6, v12, v13, v14, v15}, Landroid/graphics/Rect;->set(IIII)V

    .line 173
    .line 174
    .line 175
    iget v13, v0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 176
    .line 177
    iget v14, v0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 178
    .line 179
    iget v15, v0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 180
    .line 181
    const/16 v17, 0x0

    .line 182
    .line 183
    const/16 v18, 0x0

    .line 184
    .line 185
    move-object/from16 v16, v6

    .line 186
    .line 187
    invoke-static/range {v13 .. v19}, Landroid/view/Gravity;->apply(IIILandroid/graphics/Rect;IILandroid/graphics/Rect;)V

    .line 188
    .line 189
    .line 190
    move-object/from16 v6, v19

    .line 191
    .line 192
    iput-boolean v11, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 193
    .line 194
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 195
    .line 196
    .line 197
    iget-object v5, v0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 198
    .line 199
    if-eqz v5, :cond_5

    .line 200
    .line 201
    iget-object v5, v5, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 202
    .line 203
    if-eqz v5, :cond_5

    .line 204
    .line 205
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 206
    .line 207
    .line 208
    :cond_5
    iput-boolean v7, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_6
    sget-object v15, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 212
    .line 213
    sget-object v18, Lׅ/kx1;->B:Landroid/graphics/Rect;

    .line 214
    .line 215
    invoke-virtual {v15, v7, v7, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 216
    .line 217
    .line 218
    iget v12, v0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 219
    .line 220
    iget v13, v0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 221
    .line 222
    iget v14, v0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 223
    .line 224
    const/16 v16, 0x0

    .line 225
    .line 226
    const/16 v17, 0x0

    .line 227
    .line 228
    invoke-static/range {v12 .. v18}, Landroid/view/Gravity;->apply(IIILandroid/graphics/Rect;IILandroid/graphics/Rect;)V

    .line 229
    .line 230
    .line 231
    move-object/from16 v6, v18

    .line 232
    .line 233
    iput-boolean v11, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 234
    .line 235
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 236
    .line 237
    .line 238
    iget-object v5, v0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 239
    .line 240
    if-eqz v5, :cond_7

    .line 241
    .line 242
    iget-object v5, v5, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 243
    .line 244
    if-eqz v5, :cond_7

    .line 245
    .line 246
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 247
    .line 248
    .line 249
    :cond_7
    iput-boolean v7, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 250
    .line 251
    :goto_0
    iput-boolean v7, v0, Lcom/maxmpz/widget/base/FastTextView;->d0:Z

    .line 252
    .line 253
    :cond_8
    iget-boolean v5, v0, Lcom/maxmpz/widget/base/FastTextView;->e0:Z

    .line 254
    .line 255
    if-eqz v5, :cond_9

    .line 256
    .line 257
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/widget/base/FastTextView;->о(II)V

    .line 258
    .line 259
    .line 260
    :cond_9
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 261
    .line 262
    .line 263
    move-result v12

    .line 264
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 265
    .line 266
    .line 267
    move-result v13

    .line 268
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 269
    .line 270
    .line 271
    move-result v14

    .line 272
    iget-object v15, v0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 273
    .line 274
    iget-object v2, v0, Lcom/maxmpz/widget/base/FastTextView;->p0:Lׅ/o30;

    .line 275
    .line 276
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 277
    .line 278
    iget v5, v0, Lcom/maxmpz/widget/base/FastTextView;->u:I

    .line 279
    .line 280
    iget-object v6, v0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 281
    .line 282
    const/16 v16, 0x0

    .line 283
    .line 284
    const/16 v17, 0x2

    .line 285
    .line 286
    const/16 v10, 0xff

    .line 287
    .line 288
    if-eqz v2, :cond_1e

    .line 289
    .line 290
    if-eqz v15, :cond_1e

    .line 291
    .line 292
    iget v7, v15, Lׅ/q30;->В:I

    .line 293
    .line 294
    and-int/lit16 v7, v7, 0xbd8

    .line 295
    .line 296
    if-eqz v7, :cond_a

    .line 297
    .line 298
    iget v7, v15, Lׅ/q30;->x:F

    .line 299
    .line 300
    iget v11, v15, Lׅ/q30;->К:I

    .line 301
    .line 302
    invoke-static {v11, v3, v7}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    iget v7, v15, Lׅ/q30;->x:F

    .line 307
    .line 308
    iget v11, v15, Lׅ/q30;->K:I

    .line 309
    .line 310
    invoke-static {v11, v5, v7}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 311
    .line 312
    .line 313
    move-result v5

    .line 314
    :cond_a
    int-to-float v7, v10

    .line 315
    iget v11, v15, Lׅ/q30;->x:F

    .line 316
    .line 317
    mul-float v7, v7, v11

    .line 318
    .line 319
    const/high16 v11, 0x3f000000    # 0.5f

    .line 320
    .line 321
    add-float/2addr v7, v11

    .line 322
    float-to-int v7, v7

    .line 323
    rsub-int v11, v7, 0xff

    .line 324
    .line 325
    iget-object v10, v15, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 326
    .line 327
    move-object/from16 v20, v2

    .line 328
    .line 329
    iget-object v2, v0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    .line 330
    .line 331
    if-eqz v2, :cond_b

    .line 332
    .line 333
    iget-object v2, v2, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 334
    .line 335
    :goto_1
    move/from16 v21, v3

    .line 336
    .line 337
    goto :goto_2

    .line 338
    :cond_b
    move-object/from16 v2, v16

    .line 339
    .line 340
    goto :goto_1

    .line 341
    :goto_2
    iget v3, v15, Lׅ/q30;->В:I

    .line 342
    .line 343
    and-int/lit8 v3, v3, 0x4

    .line 344
    .line 345
    if-nez v3, :cond_d

    .line 346
    .line 347
    if-eqz v2, :cond_c

    .line 348
    .line 349
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 350
    .line 351
    .line 352
    move-result v3

    .line 353
    const/16 v10, 0xff

    .line 354
    .line 355
    if-eq v3, v10, :cond_c

    .line 356
    .line 357
    const/4 v3, 0x1

    .line 358
    iput-boolean v3, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 359
    .line 360
    invoke-virtual {v2, v10}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 361
    .line 362
    .line 363
    const/4 v2, 0x0

    .line 364
    iput-boolean v2, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 365
    .line 366
    :goto_3
    move/from16 v22, v4

    .line 367
    .line 368
    goto :goto_4

    .line 369
    :cond_c
    const/4 v3, 0x1

    .line 370
    goto :goto_3

    .line 371
    :cond_d
    move/from16 v22, v4

    .line 372
    .line 373
    const/4 v3, 0x1

    .line 374
    const/4 v4, 0x0

    .line 375
    if-eqz v10, :cond_e

    .line 376
    .line 377
    iput-boolean v3, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 378
    .line 379
    invoke-virtual {v10, v7}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 380
    .line 381
    .line 382
    iput-boolean v4, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 383
    .line 384
    invoke-virtual {v10, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 385
    .line 386
    .line 387
    :cond_e
    if-eqz v2, :cond_f

    .line 388
    .line 389
    iput-boolean v3, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 390
    .line 391
    invoke-virtual {v2, v11}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 392
    .line 393
    .line 394
    iput-boolean v4, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 395
    .line 396
    :cond_f
    :goto_4
    iput-boolean v3, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 397
    .line 398
    iget-object v2, v15, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 399
    .line 400
    iget v3, v15, Lׅ/q30;->В:I

    .line 401
    .line 402
    and-int/lit16 v3, v3, 0xbd8

    .line 403
    .line 404
    if-eqz v3, :cond_10

    .line 405
    .line 406
    iget-object v3, v15, Lׅ/q30;->y:Landroid/graphics/Rect;

    .line 407
    .line 408
    iget-object v4, v15, Lׅ/q30;->у:Landroid/graphics/Rect;

    .line 409
    .line 410
    if-eqz v3, :cond_10

    .line 411
    .line 412
    if-eqz v4, :cond_10

    .line 413
    .line 414
    if-nez v6, :cond_11

    .line 415
    .line 416
    if-eqz v2, :cond_10

    .line 417
    .line 418
    goto :goto_5

    .line 419
    :cond_10
    move/from16 v22, v5

    .line 420
    .line 421
    move/from16 v23, v7

    .line 422
    .line 423
    move-object/from16 v24, v8

    .line 424
    .line 425
    goto/16 :goto_7

    .line 426
    .line 427
    :cond_11
    :goto_5
    if-nez v22, :cond_12

    .line 428
    .line 429
    invoke-virtual {v4}, Landroid/graphics/Rect;->isEmpty()Z

    .line 430
    .line 431
    .line 432
    move-result v10

    .line 433
    if-eqz v10, :cond_15

    .line 434
    .line 435
    :cond_12
    if-eqz v6, :cond_13

    .line 436
    .line 437
    invoke-virtual {v6}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 438
    .line 439
    .line 440
    move-result-object v10

    .line 441
    if-nez v10, :cond_14

    .line 442
    .line 443
    :cond_13
    if-eqz v2, :cond_18

    .line 444
    .line 445
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 446
    .line 447
    .line 448
    move-result-object v10

    .line 449
    if-eqz v10, :cond_18

    .line 450
    .line 451
    :cond_14
    invoke-virtual {v4, v10}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 452
    .line 453
    .line 454
    :cond_15
    invoke-virtual {v3}, Landroid/graphics/Rect;->isEmpty()Z

    .line 455
    .line 456
    .line 457
    move-result v10

    .line 458
    if-nez v10, :cond_16

    .line 459
    .line 460
    iget v10, v15, Lׅ/q30;->x:F

    .line 461
    .line 462
    move/from16 v22, v5

    .line 463
    .line 464
    iget v5, v3, Landroid/graphics/Rect;->left:I

    .line 465
    .line 466
    move/from16 v23, v7

    .line 467
    .line 468
    iget v7, v4, Landroid/graphics/Rect;->left:I

    .line 469
    .line 470
    invoke-static {v5, v7, v10}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 471
    .line 472
    .line 473
    move-result v5

    .line 474
    sget-object v7, Lcom/maxmpz/widget/base/FastTextView;->t0:Landroid/graphics/Rect;

    .line 475
    .line 476
    iput v5, v7, Landroid/graphics/Rect;->left:I

    .line 477
    .line 478
    iget v5, v3, Landroid/graphics/Rect;->top:I

    .line 479
    .line 480
    move-object/from16 v24, v8

    .line 481
    .line 482
    iget v8, v4, Landroid/graphics/Rect;->top:I

    .line 483
    .line 484
    invoke-static {v5, v8, v10}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 485
    .line 486
    .line 487
    move-result v5

    .line 488
    iput v5, v7, Landroid/graphics/Rect;->top:I

    .line 489
    .line 490
    iget v5, v3, Landroid/graphics/Rect;->right:I

    .line 491
    .line 492
    iget v8, v4, Landroid/graphics/Rect;->right:I

    .line 493
    .line 494
    invoke-static {v5, v8, v10}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 495
    .line 496
    .line 497
    move-result v5

    .line 498
    iput v5, v7, Landroid/graphics/Rect;->right:I

    .line 499
    .line 500
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 501
    .line 502
    iget v4, v4, Landroid/graphics/Rect;->bottom:I

    .line 503
    .line 504
    invoke-static {v3, v4, v10}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 505
    .line 506
    .line 507
    move-result v3

    .line 508
    iput v3, v7, Landroid/graphics/Rect;->bottom:I

    .line 509
    .line 510
    move-object v4, v7

    .line 511
    goto :goto_6

    .line 512
    :cond_16
    move/from16 v22, v5

    .line 513
    .line 514
    move/from16 v23, v7

    .line 515
    .line 516
    move-object/from16 v24, v8

    .line 517
    .line 518
    :goto_6
    if-eqz v6, :cond_17

    .line 519
    .line 520
    invoke-virtual {v6, v4}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 521
    .line 522
    .line 523
    :cond_17
    if-eqz v2, :cond_19

    .line 524
    .line 525
    invoke-virtual {v2, v4}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 526
    .line 527
    .line 528
    goto :goto_7

    .line 529
    :cond_18
    new-instance v1, Ljava/lang/AssertionError;

    .line 530
    .line 531
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    throw v1

    .line 535
    :cond_19
    :goto_7
    if-eqz v2, :cond_1b

    .line 536
    .line 537
    iget v3, v15, Lׅ/q30;->Х:I

    .line 538
    .line 539
    const/4 v4, 0x1

    .line 540
    if-ne v3, v4, :cond_1a

    .line 541
    .line 542
    move/from16 v3, v23

    .line 543
    .line 544
    goto :goto_8

    .line 545
    :cond_1a
    move v3, v11

    .line 546
    :goto_8
    invoke-virtual {v2, v3}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 550
    .line 551
    .line 552
    goto :goto_9

    .line 553
    :cond_1b
    const/4 v4, 0x1

    .line 554
    :goto_9
    if-eqz v6, :cond_1d

    .line 555
    .line 556
    iget v2, v15, Lׅ/q30;->X:I

    .line 557
    .line 558
    if-eqz v2, :cond_1d

    .line 559
    .line 560
    if-ne v2, v4, :cond_1c

    .line 561
    .line 562
    move/from16 v2, v23

    .line 563
    .line 564
    goto :goto_a

    .line 565
    :cond_1c
    move v2, v11

    .line 566
    :goto_a
    invoke-virtual {v6, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 567
    .line 568
    .line 569
    :cond_1d
    const/4 v2, 0x0

    .line 570
    iput-boolean v2, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 571
    .line 572
    move/from16 v7, v23

    .line 573
    .line 574
    goto :goto_b

    .line 575
    :cond_1e
    move-object/from16 v20, v2

    .line 576
    .line 577
    move-object/from16 v24, v8

    .line 578
    .line 579
    move/from16 v21, v3

    .line 580
    .line 581
    move/from16 v22, v5

    .line 582
    .line 583
    const/4 v7, 0x0

    .line 584
    const/16 v11, 0xff

    .line 585
    .line 586
    :goto_b
    if-eqz v6, :cond_20

    .line 587
    .line 588
    move-object v2, v6

    .line 589
    iget-object v6, v0, Lcom/maxmpz/widget/base/FastTextView;->j0:Landroid/graphics/Paint;

    .line 590
    .line 591
    if-eqz v6, :cond_1f

    .line 592
    .line 593
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 594
    .line 595
    .line 596
    move-result-object v3

    .line 597
    iget v4, v3, Landroid/graphics/Rect;->left:I

    .line 598
    .line 599
    int-to-float v4, v4

    .line 600
    iget v5, v3, Landroid/graphics/Rect;->top:I

    .line 601
    .line 602
    int-to-float v5, v5

    .line 603
    iget v8, v3, Landroid/graphics/Rect;->right:I

    .line 604
    .line 605
    const/16 v19, 0x1

    .line 606
    .line 607
    add-int/lit8 v8, v8, -0x1

    .line 608
    .line 609
    int-to-float v8, v8

    .line 610
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 611
    .line 612
    add-int/lit8 v3, v3, -0x1

    .line 613
    .line 614
    int-to-float v3, v3

    .line 615
    move/from16 v25, v8

    .line 616
    .line 617
    move-object v8, v2

    .line 618
    move v2, v4

    .line 619
    move/from16 v4, v25

    .line 620
    .line 621
    move/from16 v25, v5

    .line 622
    .line 623
    move v5, v3

    .line 624
    move/from16 v3, v25

    .line 625
    .line 626
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 627
    .line 628
    .line 629
    goto :goto_c

    .line 630
    :cond_1f
    move-object v8, v2

    .line 631
    :goto_c
    invoke-virtual {v8, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 632
    .line 633
    .line 634
    :cond_20
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 635
    .line 636
    .line 637
    move-result v2

    .line 638
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 639
    .line 640
    .line 641
    move-result v3

    .line 642
    sub-int v4, v21, v2

    .line 643
    .line 644
    int-to-float v4, v4

    .line 645
    sub-int v5, v22, v12

    .line 646
    .line 647
    int-to-float v5, v5

    .line 648
    iget-boolean v6, v0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 649
    .line 650
    if-nez v6, :cond_2e

    .line 651
    .line 652
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 653
    .line 654
    .line 655
    const/4 v4, 0x1

    .line 656
    iput-boolean v4, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 657
    .line 658
    add-int/2addr v3, v2

    .line 659
    add-int/2addr v13, v12

    .line 660
    iget-object v4, v0, Lcom/maxmpz/widget/base/FastTextView;->h:Lׅ/n30;

    .line 661
    .line 662
    if-eqz v4, :cond_21

    .line 663
    .line 664
    iget-object v4, v4, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 665
    .line 666
    goto :goto_d

    .line 667
    :cond_21
    move-object/from16 v4, v16

    .line 668
    .line 669
    :goto_d
    if-eqz v15, :cond_25

    .line 670
    .line 671
    iget v6, v15, Lׅ/q30;->В:I

    .line 672
    .line 673
    and-int/lit8 v6, v6, 0x2

    .line 674
    .line 675
    if-eqz v6, :cond_25

    .line 676
    .line 677
    iget-object v6, v15, Lׅ/q30;->А:Landroid/graphics/drawable/Drawable;

    .line 678
    .line 679
    if-eqz v6, :cond_24

    .line 680
    .line 681
    invoke-virtual {v6, v7}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 682
    .line 683
    .line 684
    const/4 v8, 0x0

    .line 685
    :goto_e
    if-ge v8, v9, :cond_24

    .line 686
    .line 687
    aget-object v10, v24, v8

    .line 688
    .line 689
    iget v5, v10, Lׅ/p30;->X:I

    .line 690
    .line 691
    if-gtz v5, :cond_22

    .line 692
    .line 693
    iget v5, v10, Lׅ/p30;->y:I

    .line 694
    .line 695
    move/from16 v17, v7

    .line 696
    .line 697
    const/high16 v7, -0x80000000

    .line 698
    .line 699
    if-eq v5, v7, :cond_23

    .line 700
    .line 701
    goto :goto_f

    .line 702
    :cond_22
    move/from16 v17, v7

    .line 703
    .line 704
    :goto_f
    invoke-static {v1, v10, v6, v3, v13}, Lcom/maxmpz/widget/base/FastTextView;->c(Landroid/graphics/Canvas;Lׅ/p30;Landroid/graphics/drawable/Drawable;II)V

    .line 705
    .line 706
    .line 707
    :cond_23
    add-int/lit8 v8, v8, 0x1

    .line 708
    .line 709
    move/from16 v7, v17

    .line 710
    .line 711
    goto :goto_e

    .line 712
    :cond_24
    move/from16 v17, v7

    .line 713
    .line 714
    if-eqz v4, :cond_26

    .line 715
    .line 716
    invoke-virtual {v4, v11}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 717
    .line 718
    .line 719
    goto :goto_10

    .line 720
    :cond_25
    move/from16 v17, v7

    .line 721
    .line 722
    :cond_26
    :goto_10
    if-eqz v4, :cond_29

    .line 723
    .line 724
    const/4 v5, 0x0

    .line 725
    :goto_11
    if-ge v5, v9, :cond_29

    .line 726
    .line 727
    aget-object v6, v24, v5

    .line 728
    .line 729
    iget v7, v6, Lׅ/p30;->X:I

    .line 730
    .line 731
    if-gtz v7, :cond_27

    .line 732
    .line 733
    iget v7, v6, Lׅ/p30;->y:I

    .line 734
    .line 735
    const/high16 v8, -0x80000000

    .line 736
    .line 737
    if-eq v7, v8, :cond_28

    .line 738
    .line 739
    goto :goto_12

    .line 740
    :cond_27
    const/high16 v8, -0x80000000

    .line 741
    .line 742
    :goto_12
    invoke-static {v1, v6, v4, v3, v13}, Lcom/maxmpz/widget/base/FastTextView;->c(Landroid/graphics/Canvas;Lׅ/p30;Landroid/graphics/drawable/Drawable;II)V

    .line 743
    .line 744
    .line 745
    :cond_28
    add-int/lit8 v5, v5, 0x1

    .line 746
    .line 747
    goto :goto_11

    .line 748
    :cond_29
    iget-object v4, v0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 749
    .line 750
    if-eqz v4, :cond_2d

    .line 751
    .line 752
    iget v3, v4, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 753
    .line 754
    if-lez v3, :cond_2d

    .line 755
    .line 756
    iget-object v5, v0, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 757
    .line 758
    if-eqz v20, :cond_2b

    .line 759
    .line 760
    if-eqz v15, :cond_2b

    .line 761
    .line 762
    iget v3, v15, Lׅ/q30;->В:I

    .line 763
    .line 764
    const/16 v19, 0x1

    .line 765
    .line 766
    and-int/lit8 v3, v3, 0x1

    .line 767
    .line 768
    if-eqz v3, :cond_2b

    .line 769
    .line 770
    iget v3, v15, Lׅ/q30;->p:I

    .line 771
    .line 772
    iget v6, v15, Lׅ/q30;->О:I

    .line 773
    .line 774
    iget v7, v15, Lׅ/q30;->O:I

    .line 775
    .line 776
    iget v8, v15, Lׅ/q30;->о:I

    .line 777
    .line 778
    if-ne v3, v6, :cond_2a

    .line 779
    .line 780
    if-eq v7, v8, :cond_2b

    .line 781
    .line 782
    :cond_2a
    and-int/lit16 v10, v3, 0xff

    .line 783
    .line 784
    ushr-int/lit8 v11, v3, 0x8

    .line 785
    .line 786
    const/16 v13, 0xff

    .line 787
    .line 788
    and-int/2addr v11, v13

    .line 789
    ushr-int/lit8 v3, v3, 0x10

    .line 790
    .line 791
    and-int/2addr v3, v13

    .line 792
    and-int/lit16 v15, v6, 0xff

    .line 793
    .line 794
    move/from16 v16, v3

    .line 795
    .line 796
    ushr-int/lit8 v3, v6, 0x8

    .line 797
    .line 798
    and-int/2addr v3, v13

    .line 799
    ushr-int/lit8 v6, v6, 0x10

    .line 800
    .line 801
    and-int/2addr v6, v13

    .line 802
    sub-int v6, v6, v16

    .line 803
    .line 804
    mul-int v6, v6, v17

    .line 805
    .line 806
    div-int/2addr v6, v13

    .line 807
    add-int v6, v6, v16

    .line 808
    .line 809
    sub-int/2addr v3, v11

    .line 810
    mul-int v3, v3, v17

    .line 811
    .line 812
    div-int/2addr v3, v13

    .line 813
    add-int/2addr v3, v11

    .line 814
    sub-int/2addr v15, v10

    .line 815
    mul-int v15, v15, v17

    .line 816
    .line 817
    div-int/2addr v15, v13

    .line 818
    add-int/2addr v15, v10

    .line 819
    sub-int/2addr v8, v7

    .line 820
    mul-int v8, v8, v17

    .line 821
    .line 822
    div-int/2addr v8, v13

    .line 823
    add-int/2addr v8, v7

    .line 824
    and-int/lit16 v7, v8, 0xff

    .line 825
    .line 826
    shl-int/lit8 v7, v7, 0x18

    .line 827
    .line 828
    and-int/2addr v6, v13

    .line 829
    shl-int/lit8 v6, v6, 0x10

    .line 830
    .line 831
    or-int/2addr v6, v7

    .line 832
    and-int/2addr v3, v13

    .line 833
    shl-int/lit8 v3, v3, 0x8

    .line 834
    .line 835
    or-int/2addr v3, v6

    .line 836
    and-int/lit16 v6, v15, 0xff

    .line 837
    .line 838
    or-int/2addr v3, v6

    .line 839
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 840
    .line 841
    .line 842
    :cond_2b
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->b:I

    .line 843
    .line 844
    if-nez v3, :cond_2c

    .line 845
    .line 846
    int-to-float v2, v2

    .line 847
    :goto_13
    int-to-float v3, v12

    .line 848
    goto :goto_14

    .line 849
    :cond_2c
    int-to-float v2, v2

    .line 850
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->k:I

    .line 851
    .line 852
    sub-int/2addr v12, v3

    .line 853
    goto :goto_13

    .line 854
    :goto_14
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 855
    .line 856
    .line 857
    move v3, v9

    .line 858
    move-object/from16 v2, v24

    .line 859
    .line 860
    invoke-virtual/range {v0 .. v5}, Lcom/maxmpz/widget/base/FastTextView;->с(Landroid/graphics/Canvas;[Lׅ/p30;ILandroid/database/CharArrayBuffer;Landroid/graphics/Paint;)V

    .line 861
    .line 862
    .line 863
    :cond_2d
    const/4 v2, 0x0

    .line 864
    iput-boolean v2, v0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 865
    .line 866
    :cond_2e
    invoke-virtual {v1, v14}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 867
    .line 868
    .line 869
    return-void
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 2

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
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->getAccessibilityClassName()Ljava/lang/CharSequence;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->g()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/16 v0, 0x100

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 36
    .line 37
    .line 38
    const/16 v0, 0x200

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 41
    .line 42
    .line 43
    const/16 v0, 0x1f

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMovementGranularities(I)V

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_0
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->H:I

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    if-le v0, v1, :cond_3

    .line 52
    .line 53
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMultiLine(Z)V

    .line 54
    .line 55
    .line 56
    :cond_3
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/FastTextView;->T:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/FastTextView;->T:Z

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    const v5, 0x7fffffff

    .line 20
    .line 21
    .line 22
    iget v6, v0, Lcom/maxmpz/widget/base/FastTextView;->W:I

    .line 23
    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    const v4, 0x7fffffff

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    if-ge v3, v6, :cond_1

    .line 31
    .line 32
    move v3, v6

    .line 33
    :cond_1
    :goto_0
    iget v7, v0, Lcom/maxmpz/widget/base/FastTextView;->a0:I

    .line 34
    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v5, v3

    .line 39
    if-ge v4, v7, :cond_3

    .line 40
    .line 41
    move v4, v7

    .line 42
    :cond_3
    :goto_1
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->z:I

    .line 43
    .line 44
    const/high16 v8, 0x40000000    # 2.0f

    .line 45
    .line 46
    if-eqz v3, :cond_4

    .line 47
    .line 48
    if-ne v1, v8, :cond_4

    .line 49
    .line 50
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->V:I

    .line 51
    .line 52
    if-ne v5, v3, :cond_4

    .line 53
    .line 54
    if-ne v2, v8, :cond_4

    .line 55
    .line 56
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->U:I

    .line 57
    .line 58
    if-ne v4, v9, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0, v3, v9}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_4
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->b:I

    .line 65
    .line 66
    const/4 v9, 0x0

    .line 67
    const/4 v10, -0x1

    .line 68
    const/4 v11, 0x1

    .line 69
    if-ne v3, v10, :cond_5

    .line 70
    .line 71
    iget-object v3, v0, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 72
    .line 73
    const-string v12, "Z"

    .line 74
    .line 75
    sget-object v13, Lcom/maxmpz/widget/base/FastTextView;->t0:Landroid/graphics/Rect;

    .line 76
    .line 77
    invoke-virtual {v3, v12, v9, v11, v13}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 78
    .line 79
    .line 80
    iget v3, v13, Landroid/graphics/Rect;->top:I

    .line 81
    .line 82
    iget v12, v0, Lcom/maxmpz/widget/base/FastTextView;->L:I

    .line 83
    .line 84
    sub-int/2addr v3, v12

    .line 85
    iput v3, v0, Lcom/maxmpz/widget/base/FastTextView;->k:I

    .line 86
    .line 87
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->M:I

    .line 88
    .line 89
    iget v12, v13, Landroid/graphics/Rect;->bottom:I

    .line 90
    .line 91
    sub-int/2addr v3, v12

    .line 92
    iput v3, v0, Lcom/maxmpz/widget/base/FastTextView;->l:I

    .line 93
    .line 94
    iput v11, v0, Lcom/maxmpz/widget/base/FastTextView;->b:I

    .line 95
    .line 96
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 101
    .line 102
    .line 103
    move-result v12

    .line 104
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 105
    .line 106
    .line 107
    move-result v13

    .line 108
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 109
    .line 110
    .line 111
    move-result v14

    .line 112
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 113
    .line 114
    .line 115
    move-result v15

    .line 116
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 117
    .line 118
    .line 119
    move-result v9

    .line 120
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 121
    .line 122
    .line 123
    move-result v8

    .line 124
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 125
    .line 126
    .line 127
    move-result v10

    .line 128
    iput v15, v0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 129
    .line 130
    iput v9, v0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 131
    .line 132
    iput v8, v0, Lcom/maxmpz/widget/base/FastTextView;->r:I

    .line 133
    .line 134
    iput v10, v0, Lcom/maxmpz/widget/base/FastTextView;->s:I

    .line 135
    .line 136
    iget-object v10, v0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 137
    .line 138
    if-eqz v10, :cond_9

    .line 139
    .line 140
    iget v10, v0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 141
    .line 142
    iget v11, v0, Lcom/maxmpz/widget/base/FastTextView;->O:I

    .line 143
    .line 144
    add-int/2addr v10, v11

    .line 145
    move/from16 v16, v3

    .line 146
    .line 147
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->О:I

    .line 148
    .line 149
    add-int/2addr v10, v3

    .line 150
    move/from16 v17, v3

    .line 151
    .line 152
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    .line 153
    .line 154
    if-eqz v3, :cond_8

    .line 155
    .line 156
    move/from16 v18, v4

    .line 157
    .line 158
    const/4 v4, 0x1

    .line 159
    if-eq v3, v4, :cond_7

    .line 160
    .line 161
    const/4 v4, 0x2

    .line 162
    if-eq v3, v4, :cond_6

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_6
    add-int/2addr v9, v10

    .line 166
    iput v9, v0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_7
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 170
    .line 171
    add-int/2addr v11, v3

    .line 172
    add-int v11, v11, v17

    .line 173
    .line 174
    add-int/2addr v11, v8

    .line 175
    iput v11, v0, Lcom/maxmpz/widget/base/FastTextView;->r:I

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_8
    move/from16 v18, v4

    .line 179
    .line 180
    add-int/2addr v15, v10

    .line 181
    iput v15, v0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_9
    move/from16 v16, v3

    .line 185
    .line 186
    move/from16 v18, v4

    .line 187
    .line 188
    :goto_2
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 189
    .line 190
    sub-int v3, v5, v3

    .line 191
    .line 192
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 193
    .line 194
    sub-int/2addr v3, v4

    .line 195
    const/4 v4, 0x1

    .line 196
    iput-boolean v4, v0, Lcom/maxmpz/widget/base/FastTextView;->T:Z

    .line 197
    .line 198
    iput v3, v0, Lcom/maxmpz/widget/base/FastTextView;->f0:I

    .line 199
    .line 200
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/base/FastTextView;->o(I)V

    .line 201
    .line 202
    .line 203
    iget-object v3, v0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 204
    .line 205
    if-eqz v3, :cond_14

    .line 206
    .line 207
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    .line 208
    .line 209
    const/4 v8, -0x2

    .line 210
    if-eq v3, v8, :cond_12

    .line 211
    .line 212
    const/4 v8, -0x1

    .line 213
    if-eq v3, v8, :cond_10

    .line 214
    .line 215
    if-eqz v3, :cond_d

    .line 216
    .line 217
    if-eq v3, v4, :cond_b

    .line 218
    .line 219
    const/4 v4, 0x2

    .line 220
    if-ne v3, v4, :cond_a

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_a
    new-instance v1, Ljava/lang/AssertionError;

    .line 224
    .line 225
    iget v2, v0, Lcom/maxmpz/widget/base/FastTextView;->p:I

    .line 226
    .line 227
    invoke-direct {v1, v2}, Ljava/lang/AssertionError;-><init>(I)V

    .line 228
    .line 229
    .line 230
    throw v1

    .line 231
    :cond_b
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->r:I

    .line 232
    .line 233
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 234
    .line 235
    add-int/2addr v3, v4

    .line 236
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->s:I

    .line 237
    .line 238
    add-int/2addr v3, v4

    .line 239
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 240
    .line 241
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 242
    .line 243
    add-int/2addr v4, v8

    .line 244
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 245
    .line 246
    add-int/2addr v4, v8

    .line 247
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 248
    .line 249
    add-int v8, v8, v16

    .line 250
    .line 251
    add-int/2addr v8, v12

    .line 252
    invoke-static {v4, v8}, Ljava/lang/Math;->max(II)I

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    :cond_c
    :goto_3
    const/high16 v8, 0x40000000    # 2.0f

    .line 257
    .line 258
    goto/16 :goto_7

    .line 259
    .line 260
    :cond_d
    :goto_4
    iget-boolean v3, v0, Lcom/maxmpz/widget/base/FastTextView;->d:Z

    .line 261
    .line 262
    if-eqz v3, :cond_e

    .line 263
    .line 264
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 265
    .line 266
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 267
    .line 268
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 269
    .line 270
    .line 271
    move-result v3

    .line 272
    goto :goto_5

    .line 273
    :cond_e
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 274
    .line 275
    :goto_5
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->r:I

    .line 276
    .line 277
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->s:I

    .line 278
    .line 279
    add-int/2addr v4, v8

    .line 280
    add-int/2addr v3, v4

    .line 281
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 282
    .line 283
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 284
    .line 285
    add-int/2addr v8, v4

    .line 286
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 287
    .line 288
    add-int/2addr v8, v9

    .line 289
    if-nez v4, :cond_f

    .line 290
    .line 291
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->о:I

    .line 292
    .line 293
    add-int/2addr v4, v8

    .line 294
    goto :goto_3

    .line 295
    :cond_f
    move v4, v8

    .line 296
    goto :goto_3

    .line 297
    :cond_10
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 298
    .line 299
    add-int v3, v3, v16

    .line 300
    .line 301
    add-int v4, v3, v12

    .line 302
    .line 303
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 304
    .line 305
    add-int/2addr v3, v14

    .line 306
    add-int/2addr v3, v13

    .line 307
    iget-boolean v8, v0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 308
    .line 309
    if-nez v8, :cond_c

    .line 310
    .line 311
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 312
    .line 313
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 314
    .line 315
    add-int/2addr v8, v9

    .line 316
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 317
    .line 318
    add-int/2addr v8, v9

    .line 319
    if-le v8, v4, :cond_11

    .line 320
    .line 321
    move v4, v8

    .line 322
    :cond_11
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 323
    .line 324
    add-int/2addr v8, v14

    .line 325
    add-int/2addr v8, v13

    .line 326
    if-le v8, v3, :cond_c

    .line 327
    .line 328
    :goto_6
    move v3, v8

    .line 329
    goto :goto_3

    .line 330
    :cond_12
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 331
    .line 332
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 333
    .line 334
    iget-boolean v8, v0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 335
    .line 336
    if-nez v8, :cond_c

    .line 337
    .line 338
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 339
    .line 340
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 341
    .line 342
    add-int/2addr v8, v9

    .line 343
    iget v9, v0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 344
    .line 345
    add-int/2addr v8, v9

    .line 346
    if-le v8, v4, :cond_13

    .line 347
    .line 348
    move v4, v8

    .line 349
    :cond_13
    iget v8, v0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 350
    .line 351
    add-int/2addr v8, v14

    .line 352
    add-int/2addr v8, v13

    .line 353
    if-le v8, v3, :cond_c

    .line 354
    .line 355
    goto :goto_6

    .line 356
    :cond_14
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 357
    .line 358
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 359
    .line 360
    add-int/2addr v3, v4

    .line 361
    iget v4, v0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 362
    .line 363
    add-int/2addr v4, v3

    .line 364
    iget v3, v0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 365
    .line 366
    add-int/2addr v3, v14

    .line 367
    add-int/2addr v3, v13

    .line 368
    goto :goto_3

    .line 369
    :goto_7
    if-ne v1, v8, :cond_15

    .line 370
    .line 371
    goto :goto_8

    .line 372
    :cond_15
    if-le v4, v5, :cond_16

    .line 373
    .line 374
    goto :goto_8

    .line 375
    :cond_16
    move v5, v4

    .line 376
    :goto_8
    if-ne v2, v8, :cond_17

    .line 377
    .line 378
    move/from16 v4, v18

    .line 379
    .line 380
    goto :goto_a

    .line 381
    :cond_17
    add-int/2addr v14, v13

    .line 382
    if-gt v3, v14, :cond_19

    .line 383
    .line 384
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/FastTextView;->С:Z

    .line 385
    .line 386
    if-nez v1, :cond_18

    .line 387
    .line 388
    goto :goto_9

    .line 389
    :cond_18
    const/4 v4, 0x0

    .line 390
    goto :goto_a

    .line 391
    :cond_19
    :goto_9
    move v4, v3

    .line 392
    :goto_a
    if-ge v5, v6, :cond_1a

    .line 393
    .line 394
    goto :goto_b

    .line 395
    :cond_1a
    move v6, v5

    .line 396
    :goto_b
    if-ge v4, v7, :cond_1b

    .line 397
    .line 398
    goto :goto_c

    .line 399
    :cond_1b
    move v7, v4

    .line 400
    :goto_c
    iput v6, v0, Lcom/maxmpz/widget/base/FastTextView;->V:I

    .line 401
    .line 402
    iput v7, v0, Lcom/maxmpz/widget/base/FastTextView;->U:I

    .line 403
    .line 404
    invoke-virtual {v0, v6, v7}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 405
    .line 406
    .line 407
    return-void
.end method

.method public final onPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->g()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    const/4 p3, 0x1

    .line 2
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/FastTextView;->e0:Z

    .line 3
    .line 4
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/FastTextView;->d0:Z

    .line 5
    .line 6
    iget-object p4, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 7
    .line 8
    if-eqz p4, :cond_0

    .line 9
    .line 10
    iget-object p4, p4, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    if-eqz p4, :cond_0

    .line 13
    .line 14
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 15
    .line 16
    const/4 p3, 0x0

    .line 17
    invoke-virtual {p4, p3, p3, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 18
    .line 19
    .line 20
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public onVisibilityChanged(Landroid/view/View;I)V
    .locals 2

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
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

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
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 24
    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    iget-object v1, v0, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-virtual {v1, p2, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 32
    .line 33
    .line 34
    :cond_2
    iget-object v0, v0, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 39
    .line 40
    .line 41
    :cond_3
    return-void
.end method

.method public final p(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final q(II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->f(II)Lׅ/p30;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x0

    .line 6
    iput p2, p1, Lׅ/p30;->Х:I

    .line 7
    .line 8
    iput p2, p1, Lׅ/p30;->X:I

    .line 9
    .line 10
    iput p2, p1, Lׅ/p30;->В:I

    .line 11
    .line 12
    iput p2, p1, Lׅ/p30;->А:I

    .line 13
    .line 14
    const/high16 p2, -0x80000000

    .line 15
    .line 16
    iput p2, p1, Lׅ/p30;->y:I

    .line 17
    .line 18
    iput p2, p1, Lׅ/p30;->у:I

    .line 19
    .line 20
    return-void
.end method

.method public final requestLayout()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->c0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/view/View;->requestLayout()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setAlpha(F)V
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
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->h0:F

    .line 9
    .line 10
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->S:I

    .line 11
    .line 12
    const/16 v1, 0xa

    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->i0:F

    .line 17
    .line 18
    mul-float p1, p1, v0

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->t(F)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 p1, 0x1

    .line 25
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->S:I

    .line 26
    .line 27
    return-void
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    instance-of v1, p1, Landroid/graphics/drawable/ColorDrawable;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    move-object v1, p1

    .line 9
    check-cast v1, Landroid/graphics/drawable/ColorDrawable;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    move-object v3, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object v3, p1

    .line 26
    :goto_1
    invoke-super {p0, v3}, Lcom/maxmpz/widget/base/NonOverlappingView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 27
    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    sget-object p1, Lcom/maxmpz/widget/base/FastTextView;->v0:Lׅ/n30;

    .line 32
    .line 33
    iput-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    iget v1, p0, Lcom/maxmpz/widget/base/FastTextView;->S:I

    .line 37
    .line 38
    const/16 v3, 0xa

    .line 39
    .line 40
    if-ne v1, v3, :cond_4

    .line 41
    .line 42
    if-nez p1, :cond_3

    .line 43
    .line 44
    iput-object v2, p0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    .line 45
    .line 46
    return-void

    .line 47
    :cond_3
    new-instance v1, Lׅ/n30;

    .line 48
    .line 49
    invoke-direct {v1, p1, v0}, Lׅ/n30;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->i:Lׅ/n30;

    .line 53
    .line 54
    :cond_4
    return-void
.end method

.method public setEnabled(Z)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->setPressed(Z)V

    .line 5
    .line 6
    .line 7
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    .line 9
    const/high16 v0, 0x3f800000    # 1.0f

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->c:F

    .line 13
    .line 14
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->g0:Lׅ/h4;

    .line 15
    .line 16
    iget v2, p0, Lcom/maxmpz/widget/base/FastTextView;->i0:F

    .line 17
    .line 18
    cmpg-float v2, v2, v0

    .line 19
    .line 20
    if-nez v2, :cond_2

    .line 21
    .line 22
    if-eqz v1, :cond_5

    .line 23
    .line 24
    invoke-virtual {v1}, Lׅ/e5;->B()Lׅ/e5;

    .line 25
    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_4

    .line 33
    .line 34
    if-nez v1, :cond_3

    .line 35
    .line 36
    new-instance v1, Lׅ/h4;

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    invoke-direct {v1, v2, p0}, Lׅ/h4;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->g0:Lׅ/h4;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-virtual {v1}, Lׅ/e5;->B()Lׅ/e5;

    .line 46
    .line 47
    .line 48
    :goto_1
    iput v0, v1, Lׅ/h4;->р:F

    .line 49
    .line 50
    iget v2, p0, Lcom/maxmpz/widget/base/FastTextView;->i0:F

    .line 51
    .line 52
    float-to-double v3, v2

    .line 53
    iput-wide v3, v1, Lׅ/h4;->О:D

    .line 54
    .line 55
    sub-float/2addr v0, v2

    .line 56
    float-to-double v2, v0

    .line 57
    iput-wide v2, v1, Lׅ/h4;->p:D

    .line 58
    .line 59
    const-wide/16 v2, 0xfa

    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    invoke-virtual {v1, v2, v3, v0}, Lׅ/e5;->x(JZ)V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->i0:F

    .line 67
    .line 68
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->h0:F

    .line 69
    .line 70
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastTextView;->setAlpha(F)V

    .line 71
    .line 72
    .line 73
    :cond_5
    :goto_2
    invoke-super {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public t(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/view/View;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 8
    .line 9
    invoke-static {v2}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, " drawable="

    .line 22
    .line 23
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, " text="

    .line 30
    .line 31
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0
.end method

.method public final u(Lׅ/n30;ZZ)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    if-eqz p3, :cond_1

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    sget-object v2, Lcom/maxmpz/widget/base/FastTextView;->v0:Lׅ/n30;

    .line 11
    .line 12
    if-ne p1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    if-nez p3, :cond_2

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lׅ/n30;->В(Lׅ/n30;)Z

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-eqz p3, :cond_2

    .line 24
    .line 25
    :cond_1
    :goto_0
    return v1

    .line 26
    :cond_2
    const/4 p3, 0x0

    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_3
    move-object v0, p3

    .line 33
    :goto_1
    if-eqz p1, :cond_4

    .line 34
    .line 35
    iget-object v2, p1, Lׅ/n30;->В:Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_4
    move-object v2, p3

    .line 39
    :goto_2
    if-eqz v0, :cond_5

    .line 40
    .line 41
    invoke-virtual {v0, p3}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 45
    .line 46
    .line 47
    instance-of p3, v2, Landroid/graphics/drawable/Animatable;

    .line 48
    .line 49
    if-eqz p3, :cond_5

    .line 50
    .line 51
    move-object p3, v2

    .line 52
    check-cast p3, Landroid/graphics/drawable/Animatable;

    .line 53
    .line 54
    invoke-interface {p3}, Landroid/graphics/drawable/Animatable;->stop()V

    .line 55
    .line 56
    .line 57
    :cond_5
    sget-boolean p3, Lcom/maxmpz/widget/base/FastTextView;->r0:Z

    .line 58
    .line 59
    if-eqz p3, :cond_6

    .line 60
    .line 61
    if-eqz v2, :cond_6

    .line 62
    .line 63
    iget-boolean p3, p0, Lcom/maxmpz/widget/base/FastTextView;->e:Z

    .line 64
    .line 65
    if-eqz p3, :cond_6

    .line 66
    .line 67
    invoke-static {v2}, Lcom/maxmpz/utils/AUtils;->y(Landroid/graphics/drawable/Drawable;)V

    .line 68
    .line 69
    .line 70
    :cond_6
    iput-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    .line 71
    .line 72
    iput-object v2, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 73
    .line 74
    const/4 p1, 0x1

    .line 75
    if-eqz v2, :cond_b

    .line 76
    .line 77
    invoke-virtual {v2, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    if-nez p3, :cond_7

    .line 85
    .line 86
    const/4 p3, 0x1

    .line 87
    goto :goto_3

    .line 88
    :cond_7
    const/4 p3, 0x0

    .line 89
    :goto_3
    invoke-virtual {v2, p3, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 90
    .line 91
    .line 92
    if-eqz p2, :cond_8

    .line 93
    .line 94
    iget-object p2, p0, Lcom/maxmpz/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 95
    .line 96
    if-eqz p2, :cond_8

    .line 97
    .line 98
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, p2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 102
    .line 103
    .line 104
    iget-object p2, p0, Lcom/maxmpz/widget/base/FastTextView;->o:Landroid/graphics/PorterDuff$Mode;

    .line 105
    .line 106
    if-eqz p2, :cond_8

    .line 107
    .line 108
    invoke-virtual {v2, p2}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 109
    .line 110
    .line 111
    :cond_8
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    if-eqz p2, :cond_9

    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {v2, p2}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 122
    .line 123
    .line 124
    :cond_9
    instance-of p2, v2, Landroid/graphics/drawable/Animatable;

    .line 125
    .line 126
    if-eqz p2, :cond_a

    .line 127
    .line 128
    check-cast v2, Landroid/graphics/drawable/Animatable;

    .line 129
    .line 130
    invoke-interface {v2}, Landroid/graphics/drawable/Animatable;->start()V

    .line 131
    .line 132
    .line 133
    :cond_a
    iput-boolean v1, p0, Lcom/maxmpz/widget/base/FastTextView;->m:Z

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_b
    iget-object p2, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 137
    .line 138
    if-nez p2, :cond_c

    .line 139
    .line 140
    const/4 p2, 0x1

    .line 141
    goto :goto_4

    .line 142
    :cond_c
    const/4 p2, 0x0

    .line 143
    :goto_4
    iput-boolean p2, p0, Lcom/maxmpz/widget/base/FastTextView;->m:Z

    .line 144
    .line 145
    :goto_5
    iget-object p2, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 146
    .line 147
    if-eqz p2, :cond_f

    .line 148
    .line 149
    const/4 p3, -0x1

    .line 150
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->P:I

    .line 151
    .line 152
    if-ne v0, p3, :cond_d

    .line 153
    .line 154
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    :cond_d
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 159
    .line 160
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->р:I

    .line 161
    .line 162
    if-ne v0, p3, :cond_e

    .line 163
    .line 164
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    :cond_e
    iput v0, p0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_f
    iput v1, p0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 172
    .line 173
    iput v1, p0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 174
    .line 175
    :goto_6
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/FastTextView;->d0:Z

    .line 176
    .line 177
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/FastTextView;->e0:Z

    .line 178
    .line 179
    return p1
.end method

.method public final v(Landroid/graphics/drawable/Drawable;II)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 3
    .line 4
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->m0:I

    .line 5
    .line 6
    add-int/2addr v0, p2

    .line 7
    iget v1, p0, Lcom/maxmpz/widget/base/FastTextView;->n0:I

    .line 8
    .line 9
    add-int/2addr v1, p3

    .line 10
    invoke-virtual {p1, p2, p3, v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p2, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/FastTextView;->b0:Z

    .line 30
    .line 31
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq p1, v0, :cond_3

    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/view/View;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v2, v0, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    if-eq p1, v2, :cond_1

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/q30;->B:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    if-ne p1, v0, :cond_2

    .line 24
    .line 25
    :cond_1
    return v1

    .line 26
    :cond_2
    const/4 p1, 0x0

    .line 27
    return p1

    .line 28
    :cond_3
    :goto_0
    return v1
.end method

.method public final w(Landroid/graphics/drawable/Drawable;I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/maxmpz/widget/base/FastTextView;->v0:Lׅ/n30;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lׅ/n30;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, Lׅ/n30;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 9
    .line 10
    .line 11
    move-object p1, v0

    .line 12
    :goto_0
    const/4 p2, 0x1

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, p1, p2, v0}, Lcom/maxmpz/widget/base/FastTextView;->u(Lׅ/n30;ZZ)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->z:I

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastTextView;->requestLayout()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public y0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->m:Z

    .line 2
    .line 3
    return v0
.end method

.method public final о(II)V
    .locals 4

    .line 1
    if-lez p1, :cond_6

    .line 2
    .line 3
    if-gtz p2, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->e0:Z

    .line 9
    .line 10
    iget v1, p0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 11
    .line 12
    const/high16 v2, -0x80000000

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    if-ne v1, v2, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    :cond_1
    iget v1, p0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 19
    .line 20
    and-int/lit8 v1, v1, 0x7

    .line 21
    .line 22
    const/high16 v2, 0x40000000    # 2.0f

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    const/4 v3, 0x5

    .line 27
    if-eq v1, v3, :cond_2

    .line 28
    .line 29
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 30
    .line 31
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget v1, p0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 35
    .line 36
    sub-int/2addr p1, v1

    .line 37
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 38
    .line 39
    sub-int/2addr p1, v3

    .line 40
    add-int/2addr p1, v1

    .line 41
    iget v1, p0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 42
    .line 43
    sub-int/2addr p1, v1

    .line 44
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    iget v1, p0, Lcom/maxmpz/widget/base/FastTextView;->n:I

    .line 48
    .line 49
    sub-int/2addr p1, v1

    .line 50
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->q:I

    .line 51
    .line 52
    sub-int/2addr p1, v3

    .line 53
    int-to-float v1, v1

    .line 54
    iget v3, p0, Lcom/maxmpz/widget/base/FastTextView;->G:I

    .line 55
    .line 56
    sub-int/2addr p1, v3

    .line 57
    int-to-float p1, p1

    .line 58
    div-float/2addr p1, v2

    .line 59
    add-float/2addr p1, v1

    .line 60
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 65
    .line 66
    :goto_0
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->K:I

    .line 67
    .line 68
    and-int/lit8 p1, p1, 0x70

    .line 69
    .line 70
    const/16 v1, 0x10

    .line 71
    .line 72
    if-eq p1, v1, :cond_5

    .line 73
    .line 74
    const/16 v1, 0x50

    .line 75
    .line 76
    if-eq p1, v1, :cond_4

    .line 77
    .line 78
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->r:I

    .line 79
    .line 80
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->u:I

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 84
    .line 85
    sub-int/2addr p2, p1

    .line 86
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->s:I

    .line 87
    .line 88
    sub-int/2addr p2, p1

    .line 89
    iput p2, p0, Lcom/maxmpz/widget/base/FastTextView;->u:I

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    iget p1, p0, Lcom/maxmpz/widget/base/FastTextView;->r:I

    .line 93
    .line 94
    sub-int/2addr p2, p1

    .line 95
    iget v1, p0, Lcom/maxmpz/widget/base/FastTextView;->s:I

    .line 96
    .line 97
    sub-int/2addr p2, v1

    .line 98
    iget v1, p0, Lcom/maxmpz/widget/base/FastTextView;->I:I

    .line 99
    .line 100
    sub-int/2addr p2, v1

    .line 101
    int-to-float p2, p2

    .line 102
    div-float/2addr p2, v2

    .line 103
    int-to-float p1, p1

    .line 104
    add-float/2addr p2, p1

    .line 105
    invoke-static {p2}, Lkotlin/math/MathKt;->А(F)I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    iput p1, p0, Lcom/maxmpz/widget/base/FastTextView;->u:I

    .line 110
    .line 111
    :goto_1
    iget-object p1, p0, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 112
    .line 113
    if-eqz p1, :cond_6

    .line 114
    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    iget p2, p0, Lcom/maxmpz/widget/base/FastTextView;->t:I

    .line 118
    .line 119
    iput p2, p1, Lׅ/q30;->К:I

    .line 120
    .line 121
    iget p2, p0, Lcom/maxmpz/widget/base/FastTextView;->u:I

    .line 122
    .line 123
    iput p2, p1, Lׅ/q30;->K:I

    .line 124
    .line 125
    :cond_6
    :goto_2
    return-void
.end method

.method public с(Landroid/graphics/Canvas;[Lׅ/p30;ILandroid/database/CharArrayBuffer;Landroid/graphics/Paint;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move/from16 v2, p3

    .line 5
    .line 6
    :goto_0
    if-ge v1, v2, :cond_3

    .line 7
    .line 8
    aget-object v3, p2, v1

    .line 9
    .line 10
    iget v4, v3, Lׅ/p30;->X:I

    .line 11
    .line 12
    if-lez v4, :cond_1

    .line 13
    .line 14
    iget-object v10, v0, Lcom/maxmpz/widget/base/FastTextView;->j0:Landroid/graphics/Paint;

    .line 15
    .line 16
    if-eqz v10, :cond_0

    .line 17
    .line 18
    iget v4, v3, Lׅ/p30;->В:I

    .line 19
    .line 20
    int-to-float v6, v4

    .line 21
    iget v4, v3, Lׅ/p30;->B:I

    .line 22
    .line 23
    iget v5, v0, Lcom/maxmpz/widget/base/FastTextView;->k:I

    .line 24
    .line 25
    add-int/2addr v4, v5

    .line 26
    int-to-float v7, v4

    .line 27
    iget v4, v3, Lׅ/p30;->А:I

    .line 28
    .line 29
    add-int/lit8 v4, v4, -0x1

    .line 30
    .line 31
    int-to-float v8, v4

    .line 32
    iget v4, v3, Lׅ/p30;->A:I

    .line 33
    .line 34
    add-int/2addr v4, v5

    .line 35
    add-int/lit8 v4, v4, -0x1

    .line 36
    .line 37
    int-to-float v9, v4

    .line 38
    move-object/from16 v5, p1

    .line 39
    .line 40
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    move-object/from16 v4, p4

    .line 44
    .line 45
    iget-object v12, v4, Landroid/database/CharArrayBuffer;->data:[C

    .line 46
    .line 47
    iget v13, v3, Lׅ/p30;->Х:I

    .line 48
    .line 49
    iget v14, v3, Lׅ/p30;->X:I

    .line 50
    .line 51
    iget v5, v3, Lׅ/p30;->В:I

    .line 52
    .line 53
    int-to-float v15, v5

    .line 54
    iget v5, v3, Lׅ/p30;->х:I

    .line 55
    .line 56
    int-to-float v5, v5

    .line 57
    move-object/from16 v11, p1

    .line 58
    .line 59
    move-object/from16 v17, p5

    .line 60
    .line 61
    move/from16 v16, v5

    .line 62
    .line 63
    invoke-virtual/range {v11 .. v17}, Landroid/graphics/Canvas;->drawText([CIIFFLandroid/graphics/Paint;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    move-object/from16 v4, p4

    .line 68
    .line 69
    :goto_1
    iget v5, v3, Lׅ/p30;->y:I

    .line 70
    .line 71
    const/high16 v6, -0x80000000

    .line 72
    .line 73
    if-eq v5, v6, :cond_2

    .line 74
    .line 75
    int-to-float v15, v5

    .line 76
    iget v3, v3, Lׅ/p30;->х:I

    .line 77
    .line 78
    int-to-float v3, v3

    .line 79
    const-string v12, "\u2026"

    .line 80
    .line 81
    const/4 v13, 0x0

    .line 82
    const/4 v14, 0x1

    .line 83
    move-object/from16 v11, p1

    .line 84
    .line 85
    move-object/from16 v17, p5

    .line 86
    .line 87
    move/from16 v16, v3

    .line 88
    .line 89
    invoke-virtual/range {v11 .. v17}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V

    .line 90
    .line 91
    .line 92
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_3
    return-void
.end method
