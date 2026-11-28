.class public Lcom/maxmpz/widget/player/KnobLabelAndValue;
.super Lׅ/n82;
.source "_"


# static fields
.field public static final synthetic E:I


# instance fields
.field public C:Lׅ/ii0;

.field public D:I

.field public final H:I

.field public final K:I

.field public final O:F

.field public final P:Landroid/graphics/Paint;

.field public final a:I

.field public final b:Lׅ/s02;

.field public c:F

.field public final d:Lׅ/s02;

.field public final e:Lׅ/rm;

.field public final f:Lׅ/rm;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public final i:I

.field public final j:I

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:I

.field public final o:F

.field public final p:I

.field public q:Ljava/lang/CharSequence;

.field public r:I

.field public s:Lׅ/hi0;

.field public final t:I

.field public u:I

.field public final v:Z

.field public w:Z

.field public final x:Landroid/graphics/drawable/Drawable;

.field public final y:I

.field public z:I

.field public final О:I

.field public final Р:I

.field public С:F

.field public final о:F

.field public final р:Landroid/graphics/Paint;

.field public с:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/у;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Lׅ/у;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/widget/player/KnobLabelAndValue;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 4
    invoke-direct/range {p0 .. p4}, Lׅ/n82;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->P:Landroid/graphics/Paint;

    .line 6
    new-instance v3, Landroid/graphics/Paint;

    invoke-direct {v3}, Landroid/graphics/Paint;-><init>()V

    iput-object v3, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->р:Landroid/graphics/Paint;

    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->С:F

    .line 8
    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->c:F

    .line 9
    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->с:F

    .line 10
    new-instance v0, Lׅ/s02;

    .line 11
    invoke-direct {v0}, Landroid/graphics/Paint$FontMetricsInt;-><init>()V

    .line 12
    iput-object v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->b:Lׅ/s02;

    .line 13
    new-instance v4, Lׅ/s02;

    .line 14
    invoke-direct {v4}, Landroid/graphics/Paint$FontMetricsInt;-><init>()V

    .line 15
    iput-object v4, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->d:Lׅ/s02;

    .line 16
    const-string v5, ""

    iput-object v5, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    const/4 v15, 0x1

    .line 17
    iput-boolean v15, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->m:Z

    .line 18
    sget-object v0, Lׅ/m91;->L:[I

    move-object/from16 v6, p2

    move/from16 v7, p3

    move/from16 v8, p4

    invoke-virtual {v2, v6, v0, v7, v8}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v8

    const/16 v0, 0xa

    const/4 v9, 0x0

    .line 19
    invoke-virtual {v8, v0, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v0

    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->p:I

    const/16 v0, 0xd

    const/16 v6, 0xfa

    .line 20
    invoke-virtual {v8, v0, v6}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v0

    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->О:I

    const/16 v0, 0xc

    const v6, 0x3f8ccccd    # 1.1f

    .line 21
    invoke-virtual {v8, v0, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->O:F

    const/16 v0, 0x14

    .line 22
    invoke-virtual {v8, v0, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v6

    iput v6, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->о:F

    const/16 v7, 0x15

    .line 23
    invoke-virtual {v8, v7, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v6

    iput v6, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->o:F

    const/16 v6, 0xb

    .line 24
    invoke-virtual {v8, v6, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    const/16 v7, 0xf

    .line 25
    invoke-virtual {v8, v7}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    iput-object v7, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    const/16 v10, 0x10

    .line 26
    invoke-virtual {v8, v10, v9}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v10

    iput v10, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->y:I

    const/16 v10, 0x11

    .line 27
    invoke-virtual {v8, v10, v9}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v10

    iput v10, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->K:I

    const/16 v10, 0x12

    .line 28
    invoke-virtual {v8, v10, v9}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v10

    iput v10, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->H:I

    const/16 v10, 0x13

    .line 29
    invoke-virtual {v8, v10, v9}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v10

    iput v10, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->Р:I

    const/16 v10, 0x16

    .line 30
    invoke-virtual {v8, v10, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v10

    iput-boolean v10, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->v:Z

    if-eqz v7, :cond_0

    .line 31
    invoke-virtual {v7, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 32
    instance-of v10, v7, Landroid/graphics/drawable/RippleDrawable;

    if-eqz v10, :cond_0

    .line 33
    check-cast v7, Landroid/graphics/drawable/RippleDrawable;

    invoke-static {v7}, Lcom/maxmpz/utils/AUtils;->В(Landroid/graphics/drawable/RippleDrawable;)V

    :cond_0
    const/16 v10, 0x17

    const/4 v13, 0x5

    if-eqz v6, :cond_c

    .line 34
    sget-object v7, Lׅ/t02;->В:Lׅ/cy0;

    .line 35
    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    .line 36
    sget-object v14, Lׅ/m91;->I0:[I

    invoke-virtual {v7, v6, v14}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v14

    .line 37
    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v6

    const/4 v7, -0x1

    const/4 v0, 0x0

    const/16 v11, 0x14

    const/16 v16, 0x0

    const/16 v17, -0x1

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    :goto_0
    if-ge v0, v6, :cond_9

    .line 38
    invoke-virtual {v14, v0}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v12

    const/4 v9, 0x3

    if-ne v12, v9, :cond_2

    .line 39
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v9, v10, :cond_1

    invoke-virtual {v14, v12}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object v9

    :goto_1
    move-object/from16 v20, v9

    goto :goto_2

    .line 40
    :cond_1
    invoke-static {v12, v2, v14}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v9

    goto :goto_1

    :goto_2
    const/4 v9, 0x0

    goto :goto_3

    :cond_2
    if-nez v12, :cond_3

    .line 41
    invoke-virtual {v14, v12, v11}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v9

    move v11, v9

    goto :goto_2

    :cond_3
    if-ne v12, v15, :cond_4

    .line 42
    invoke-virtual {v14, v12, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v17

    goto :goto_2

    :cond_4
    const/4 v9, 0x2

    if-ne v12, v9, :cond_5

    .line 43
    invoke-virtual {v14, v12, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v18

    goto :goto_2

    :cond_5
    if-ne v12, v13, :cond_6

    .line 44
    sget-object v9, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 45
    invoke-virtual {v14, v12, v9}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    move-object/from16 v19, v9

    goto :goto_2

    :cond_6
    const/4 v9, 0x4

    if-ne v12, v9, :cond_7

    const/4 v9, 0x0

    .line 46
    invoke-virtual {v14, v12, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v12

    iput-boolean v12, v4, Lׅ/s02;->В:Z

    goto :goto_3

    :cond_7
    const/4 v7, 0x6

    const/4 v9, 0x0

    if-ne v12, v7, :cond_8

    .line 47
    invoke-virtual {v14, v12, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v16

    :cond_8
    :goto_3
    add-int/lit8 v0, v0, 0x1

    const/4 v7, -0x1

    goto :goto_0

    :cond_9
    move/from16 v0, v16

    if-eqz v0, :cond_a

    .line 48
    :try_start_0
    invoke-static {v2}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    move-result-object v6

    const/4 v7, 0x0

    .line 49
    invoke-virtual {v6, v0, v7}, Lׅ/v02;->B(IF)F

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    int-to-float v5, v11

    mul-float v5, v5, v0

    float-to-int v11, v5

    goto :goto_4

    :catchall_0
    move-exception v0

    .line 50
    const-string v6, "TextWidgetUtils"

    invoke-static {v6, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 51
    :cond_a
    :goto_4
    invoke-virtual {v3, v15}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    int-to-float v0, v11

    .line 52
    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    move/from16 v6, v17

    move/from16 v7, v18

    move-object/from16 v5, v19

    .line 53
    invoke-static/range {v2 .. v7}, Lׅ/t02;->x(Landroid/content/Context;Landroid/graphics/Paint;Lׅ/s02;Landroid/util/TypedValue;II)Landroid/graphics/Typeface;

    move-result-object v3

    .line 54
    iput v0, v4, Lׅ/s02;->B:F

    if-eqz v5, :cond_b

    .line 55
    iget-object v0, v5, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    goto :goto_5

    :cond_b
    const/4 v0, 0x0

    :goto_5
    iput-object v0, v4, Lׅ/s02;->А:Ljava/lang/CharSequence;

    .line 56
    iput-object v3, v4, Lׅ/s02;->A:Landroid/graphics/Typeface;

    .line 57
    invoke-virtual {v3}, Landroid/graphics/Typeface;->getStyle()I

    move-result v0

    iput v0, v4, Lׅ/s02;->х:I

    .line 58
    invoke-virtual {v14}, Landroid/content/res/TypedArray;->recycle()V

    move-object/from16 v11, v20

    if-eqz v11, :cond_c

    .line 59
    new-instance v0, Lׅ/rm;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v11, v2, v2}, Lׅ/rm;-><init>(Lׅ/n82;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    iput-object v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->f:Lׅ/rm;

    :goto_6
    const/4 v7, 0x6

    goto :goto_7

    :cond_c
    const/4 v2, 0x0

    goto :goto_6

    .line 60
    :goto_7
    invoke-virtual {v8, v7, v15}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 61
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v3

    .line 62
    iget-object v5, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->P:Landroid/graphics/Paint;

    iget-object v6, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->b:Lׅ/s02;

    const/4 v4, 0x5

    const/16 v13, 0x8

    const/16 v14, 0xe

    const/4 v7, 0x0

    move-object v4, v8

    const/4 v11, 0x5

    const/4 v8, 0x1

    const/4 v12, 0x0

    const/4 v9, 0x3

    const/16 v16, 0x17

    const/4 v10, 0x2

    const/16 v17, 0x5

    const/16 v11, 0x9

    const/16 v18, 0x0

    const/4 v12, 0x4

    move-object v15, v2

    move-object/from16 v2, p1

    invoke-static/range {v2 .. v14}, Lׅ/t02;->y(Landroid/content/Context;Landroid/content/res/Resources$Theme;Landroid/content/res/TypedArray;Landroid/graphics/Paint;Lׅ/s02;IIIIIIII)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 63
    new-instance v2, Lׅ/rm;

    invoke-direct {v2, v1, v0, v15, v15}, Lׅ/rm;-><init>(Lׅ/n82;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    iput-object v2, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->e:Lׅ/rm;

    .line 64
    iget-object v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->P:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    const/4 v0, 0x7

    .line 65
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->p(Ljava/lang/CharSequence;)V

    .line 66
    iget-object v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->b:Lׅ/s02;

    iget v2, v0, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    iget v0, v0, Landroid/graphics/Paint$FontMetricsInt;->top:I

    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    neg-int v0, v0

    iget-object v2, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->b:Lׅ/s02;

    iget v3, v2, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    iget v2, v2, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/2addr v2, v0

    iput v2, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->i:I

    .line 67
    iget-object v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->d:Lׅ/s02;

    iget v2, v0, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    iget v0, v0, Landroid/graphics/Paint$FontMetricsInt;->top:I

    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    neg-int v0, v0

    iget-object v2, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->d:Lׅ/s02;

    iget v3, v2, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    iget v2, v2, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/2addr v2, v0

    iput v2, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->j:I

    const/16 v2, 0x17

    const/4 v12, 0x0

    .line 68
    invoke-virtual {v4, v2, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    const/16 v0, 0x18

    .line 69
    invoke-virtual {v4, v0, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->r:I

    const/4 v2, 0x1

    const/4 v11, 0x5

    .line 70
    invoke-virtual {v4, v11, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v0

    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->t:I

    .line 71
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public static e(Landroid/content/Context;Lׅ/hi0;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    invoke-interface {p1, p4}, Lׅ/hi0;->getValueForDialog(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    if-eqz p4, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string p4, ""

    .line 13
    .line 14
    :goto_0
    invoke-static {p0}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    instance-of v0, p0, Lׅ/m81;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 23
    .line 24
    check-cast p0, Lׅ/m81;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const p2, 0x7f0400d8

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setView(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    new-instance p2, Lׅ/gi0;

    .line 41
    .line 42
    invoke-direct {p2, p3, p4}, Lׅ/gi0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnShowListener(Landroid/content/DialogInterface$OnShowListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    new-instance p2, Lׅ/yf;

    .line 50
    .line 51
    const/4 p3, 0x4

    .line 52
    invoke-direct {p2, p3, p1}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const p1, 0x7f080001

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const p1, 0x7f080169

    .line 63
    .line 64
    .line 65
    const/4 p2, 0x0

    .line 66
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    const/16 p1, 0x10

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferGravity(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 77
    .line 78
    .line 79
    :cond_1
    const/4 p0, 0x1

    .line 80
    return p0

    .line 81
    :cond_2
    const/4 p0, 0x0

    .line 82
    return p0
.end method


# virtual methods
.method public final b()I
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->v:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    iget-object v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->P:Landroid/graphics/Paint;

    .line 15
    .line 16
    invoke-virtual {v4, v2, v1, v3, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-boolean v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    sget-object v2, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const-string v3, "100%"

    .line 37
    .line 38
    :goto_1
    iget-object v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->р:Landroid/graphics/Paint;

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    invoke-virtual {v4, v3, v1, v5, v2}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    iput v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->u:I

    .line 52
    .line 53
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    :cond_2
    iput v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->D:I

    .line 58
    .line 59
    return v0
.end method

.method public c()Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->q:Ljava/lang/CharSequence;

    .line 17
    .line 18
    return-object v0
.end method

.method public final d(I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, ""

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->p(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->p(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->m:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public drawableStateChanged()V
    .locals 5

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
    const/4 v3, 0x0

    .line 23
    iget-object v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->e:Lׅ/rm;

    .line 24
    .line 25
    if-eqz v4, :cond_1

    .line 26
    .line 27
    invoke-virtual {v4, v0, v3, v1}, Lׅ/rm;->p([IFZ)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    :cond_1
    iget-object v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->f:Lׅ/rm;

    .line 32
    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    invoke-virtual {v4, v0, v3, v1}, Lׅ/rm;->p([IFZ)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    or-int/2addr v2, v1

    .line 40
    :cond_2
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->m:Z

    .line 41
    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    iget-object v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    or-int/2addr v2, v0

    .line 53
    :cond_3
    if-eqz v2, :cond_4

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 56
    .line 57
    .line 58
    :cond_4
    return-void
.end method

.method public jumpDrawablesToCurrentState()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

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
    const/4 v0, 0x1

    .line 12
    iget-object v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->e:Lׅ/rm;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, v0, v0}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->f:Lׅ/rm;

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
    return-void
.end method

.method public final o(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->C:Lׅ/ii0;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lׅ/ii0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lׅ/ii0;-><init>(Lcom/maxmpz/widget/player/KnobLabelAndValue;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->C:Lׅ/ii0;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 20
    .line 21
    .line 22
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->C:Lׅ/ii0;

    .line 23
    .line 24
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->С:F

    .line 25
    .line 26
    iput v1, v0, Lׅ/ii0;->P:F

    .line 27
    .line 28
    const/high16 v1, 0x3f800000    # 1.0f

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iget v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->O:F

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/high16 v2, 0x3f800000    # 1.0f

    .line 36
    .line 37
    :goto_1
    iput v2, v0, Lׅ/ii0;->р:F

    .line 38
    .line 39
    iget v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->c:F

    .line 40
    .line 41
    iput v2, v0, Lׅ/ii0;->p:F

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    iget v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->о:F

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/high16 v2, 0x3f800000    # 1.0f

    .line 49
    .line 50
    :goto_2
    iput v2, v0, Lׅ/ii0;->О:F

    .line 51
    .line 52
    iget v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->с:F

    .line 53
    .line 54
    iput v2, v0, Lׅ/ii0;->O:F

    .line 55
    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    iget p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->o:F

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const/high16 p1, 0x3f800000    # 1.0f

    .line 62
    .line 63
    :goto_3
    iput p1, v0, Lׅ/ii0;->о:F

    .line 64
    .line 65
    new-instance p1, Landroid/view/animation/DecelerateInterpolator;

    .line 66
    .line 67
    invoke-direct {p1, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 68
    .line 69
    .line 70
    iput-object p1, v0, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 71
    .line 72
    iget-object p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->C:Lׅ/ii0;

    .line 73
    .line 74
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->О:I

    .line 75
    .line 76
    int-to-long v0, v0

    .line 77
    invoke-virtual {p1, v0, v1}, Lׅ/e5;->X(J)V

    .line 78
    .line 79
    .line 80
    :cond_4
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->k:Z

    .line 9
    .line 10
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->k:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->C:Lׅ/ii0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget v4, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->c:F

    .line 17
    .line 18
    iget v5, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->с:F

    .line 19
    .line 20
    invoke-virtual {v3}, Landroid/graphics/Rect;->exactCenterX()F

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    invoke-virtual {v3}, Landroid/graphics/Rect;->exactCenterY()F

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {v1, v4, v5, v6, v3}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 38
    .line 39
    .line 40
    iget-object v2, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v3, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->р:Landroid/graphics/Paint;

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    iget-object v2, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->f:Lׅ/rm;

    .line 47
    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    iget v2, v2, Lׅ/rm;->d:I

    .line 51
    .line 52
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget v2, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->t:I

    .line 56
    .line 57
    and-int/lit8 v2, v2, 0x7

    .line 58
    .line 59
    iget v4, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->Р:I

    .line 60
    .line 61
    const/4 v5, 0x3

    .line 62
    const/4 v6, 0x1

    .line 63
    iget v7, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 64
    .line 65
    iget-object v8, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->b:Lׅ/s02;

    .line 66
    .line 67
    iget v9, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->p:I

    .line 68
    .line 69
    iget-boolean v10, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->v:Z

    .line 70
    .line 71
    iget v11, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->j:I

    .line 72
    .line 73
    iget-object v12, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->d:Lׅ/s02;

    .line 74
    .line 75
    const/4 v13, 0x0

    .line 76
    iget v14, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->y:I

    .line 77
    .line 78
    if-ne v7, v6, :cond_4

    .line 79
    .line 80
    if-eq v2, v5, :cond_2

    .line 81
    .line 82
    const/high16 v16, 0x40000000    # 2.0f

    .line 83
    .line 84
    sget-object v15, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 85
    .line 86
    invoke-virtual {v3, v15}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 90
    .line 91
    .line 92
    move-result v15

    .line 93
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 94
    .line 95
    .line 96
    move-result v17

    .line 97
    sub-int v15, v15, v17

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 100
    .line 101
    .line 102
    move-result v17

    .line 103
    sub-int v15, v15, v17

    .line 104
    .line 105
    sub-int/2addr v15, v14

    .line 106
    iget v5, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->K:I

    .line 107
    .line 108
    sub-int/2addr v15, v5

    .line 109
    int-to-float v5, v15

    .line 110
    div-float v5, v5, v16

    .line 111
    .line 112
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 117
    .line 118
    .line 119
    move-result v15

    .line 120
    add-int/2addr v15, v5

    .line 121
    add-int/2addr v15, v14

    .line 122
    int-to-float v5, v15

    .line 123
    goto :goto_0

    .line 124
    :cond_2
    const/high16 v16, 0x40000000    # 2.0f

    .line 125
    .line 126
    sget-object v5, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 127
    .line 128
    invoke-virtual {v3, v5}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    add-int/2addr v5, v14

    .line 136
    int-to-float v5, v5

    .line 137
    iget v15, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->u:I

    .line 138
    .line 139
    int-to-float v15, v15

    .line 140
    div-float v15, v15, v16

    .line 141
    .line 142
    add-float/2addr v15, v5

    .line 143
    invoke-static {v15}, Ljava/lang/Math;->round(F)I

    .line 144
    .line 145
    .line 146
    move-result v15

    .line 147
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 148
    .line 149
    .line 150
    move-result v16

    .line 151
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 152
    .line 153
    .line 154
    move-result v18

    .line 155
    sub-int v16, v16, v18

    .line 156
    .line 157
    sub-int v16, v16, v4

    .line 158
    .line 159
    iget-object v4, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 160
    .line 161
    if-eqz v4, :cond_3

    .line 162
    .line 163
    iget-boolean v4, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    .line 164
    .line 165
    if-nez v4, :cond_3

    .line 166
    .line 167
    iget v4, v12, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 168
    .line 169
    sub-int v4, v16, v4

    .line 170
    .line 171
    int-to-float v8, v4

    .line 172
    invoke-virtual {v1, v13, v8}, Landroid/graphics/Canvas;->translate(FF)V

    .line 173
    .line 174
    .line 175
    iget v8, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->С:F

    .line 176
    .line 177
    int-to-float v12, v15

    .line 178
    invoke-virtual {v1, v8, v8, v12, v13}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 179
    .line 180
    .line 181
    iget-object v8, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v1, v8, v5, v13, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 184
    .line 185
    .line 186
    sub-int/2addr v4, v11

    .line 187
    if-nez v10, :cond_8

    .line 188
    .line 189
    sub-int/2addr v4, v9

    .line 190
    goto/16 :goto_3

    .line 191
    .line 192
    :cond_3
    iget v3, v8, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 193
    .line 194
    sub-int v4, v16, v3

    .line 195
    .line 196
    goto/16 :goto_3

    .line 197
    .line 198
    :cond_4
    const/high16 v16, 0x40000000    # 2.0f

    .line 199
    .line 200
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    iget v15, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->D:I

    .line 205
    .line 206
    int-to-float v15, v15

    .line 207
    div-float v15, v15, v16

    .line 208
    .line 209
    invoke-static {v15}, Ljava/lang/Math;->round(F)I

    .line 210
    .line 211
    .line 212
    move-result v15

    .line 213
    add-int/2addr v15, v5

    .line 214
    add-int/2addr v15, v14

    .line 215
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 220
    .line 221
    .line 222
    move-result v18

    .line 223
    sub-int v5, v5, v18

    .line 224
    .line 225
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 226
    .line 227
    .line 228
    move-result v18

    .line 229
    sub-int v5, v5, v18

    .line 230
    .line 231
    iget v6, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->H:I

    .line 232
    .line 233
    sub-int/2addr v5, v6

    .line 234
    sub-int/2addr v5, v4

    .line 235
    int-to-float v4, v5

    .line 236
    div-float v4, v4, v16

    .line 237
    .line 238
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    int-to-float v5, v5

    .line 243
    add-float/2addr v4, v5

    .line 244
    int-to-float v5, v6

    .line 245
    add-float/2addr v4, v5

    .line 246
    if-nez v10, :cond_6

    .line 247
    .line 248
    iget-boolean v5, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    .line 249
    .line 250
    if-eqz v5, :cond_5

    .line 251
    .line 252
    goto :goto_1

    .line 253
    :cond_5
    int-to-float v5, v11

    .line 254
    add-float/2addr v5, v4

    .line 255
    iget v6, v12, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 256
    .line 257
    neg-int v6, v6

    .line 258
    int-to-float v6, v6

    .line 259
    div-float v6, v6, v16

    .line 260
    .line 261
    sub-float/2addr v5, v6

    .line 262
    int-to-float v6, v9

    .line 263
    div-float v6, v6, v16

    .line 264
    .line 265
    add-float/2addr v5, v6

    .line 266
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 267
    .line 268
    .line 269
    move-result v5

    .line 270
    iget v8, v8, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 271
    .line 272
    int-to-float v8, v8

    .line 273
    div-float v8, v8, v16

    .line 274
    .line 275
    sub-float/2addr v4, v8

    .line 276
    sub-float/2addr v4, v6

    .line 277
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 278
    .line 279
    .line 280
    move-result v4

    .line 281
    goto :goto_2

    .line 282
    :cond_6
    :goto_1
    const/4 v5, 0x0

    .line 283
    if-nez v10, :cond_7

    .line 284
    .line 285
    iget v6, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->i:I

    .line 286
    .line 287
    iget v9, v8, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 288
    .line 289
    add-int/2addr v6, v9

    .line 290
    iget v8, v8, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 291
    .line 292
    add-int/2addr v6, v8

    .line 293
    int-to-float v6, v6

    .line 294
    div-float v6, v6, v16

    .line 295
    .line 296
    add-float/2addr v6, v4

    .line 297
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 298
    .line 299
    .line 300
    move-result v4

    .line 301
    goto :goto_2

    .line 302
    :cond_7
    iget v6, v12, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 303
    .line 304
    add-int/2addr v11, v6

    .line 305
    iget v6, v12, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 306
    .line 307
    add-int/2addr v11, v6

    .line 308
    div-int/lit8 v11, v11, 0x2

    .line 309
    .line 310
    int-to-float v6, v11

    .line 311
    add-float/2addr v4, v6

    .line 312
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 313
    .line 314
    .line 315
    move-result v4

    .line 316
    move v5, v4

    .line 317
    const/4 v4, 0x0

    .line 318
    :goto_2
    iget-boolean v6, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    .line 319
    .line 320
    if-nez v6, :cond_8

    .line 321
    .line 322
    iget-object v6, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 323
    .line 324
    if-eqz v6, :cond_8

    .line 325
    .line 326
    int-to-float v5, v5

    .line 327
    invoke-virtual {v1, v13, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 328
    .line 329
    .line 330
    iget v5, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->С:F

    .line 331
    .line 332
    int-to-float v6, v15

    .line 333
    iget v8, v12, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 334
    .line 335
    neg-int v8, v8

    .line 336
    int-to-float v8, v8

    .line 337
    invoke-virtual {v1, v5, v5, v6, v8}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 338
    .line 339
    .line 340
    sget-object v5, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 341
    .line 342
    invoke-virtual {v3, v5}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 343
    .line 344
    .line 345
    iget-object v5, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 346
    .line 347
    invoke-virtual {v1, v5, v6, v13, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 348
    .line 349
    .line 350
    :cond_8
    :goto_3
    if-nez v10, :cond_c

    .line 351
    .line 352
    iget-object v3, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->P:Landroid/graphics/Paint;

    .line 353
    .line 354
    iget-object v5, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->e:Lׅ/rm;

    .line 355
    .line 356
    if-eqz v5, :cond_9

    .line 357
    .line 358
    iget v5, v5, Lׅ/rm;->d:I

    .line 359
    .line 360
    invoke-virtual {v3, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 361
    .line 362
    .line 363
    :cond_9
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 364
    .line 365
    .line 366
    const/4 v5, 0x1

    .line 367
    if-ne v7, v5, :cond_b

    .line 368
    .line 369
    const/4 v5, 0x3

    .line 370
    if-eq v2, v5, :cond_a

    .line 371
    .line 372
    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 373
    .line 374
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 375
    .line 376
    .line 377
    goto :goto_4

    .line 378
    :cond_a
    sget-object v2, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 379
    .line 380
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 384
    .line 385
    .line 386
    move-result v2

    .line 387
    add-int v15, v2, v14

    .line 388
    .line 389
    goto :goto_4

    .line 390
    :cond_b
    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 391
    .line 392
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 393
    .line 394
    .line 395
    :goto_4
    iget-object v2, v0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    .line 396
    .line 397
    int-to-float v5, v15

    .line 398
    int-to-float v4, v4

    .line 399
    invoke-virtual {v1, v2, v5, v4, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 400
    .line 401
    .line 402
    :cond_c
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
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getAccessibilityClassName()Ljava/lang/CharSequence;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onMeasure(II)V
    .locals 5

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
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->с()I

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->b()I

    .line 23
    .line 24
    .line 25
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->z:I

    .line 26
    .line 27
    add-int/2addr v2, v0

    .line 28
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->D:I

    .line 29
    .line 30
    add-int/2addr v1, v0

    .line 31
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    sget-object v3, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 36
    .line 37
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 38
    .line 39
    .line 40
    iget v0, v3, Landroid/graphics/Rect;->left:I

    .line 41
    .line 42
    iget v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->y:I

    .line 43
    .line 44
    add-int/2addr v0, v4

    .line 45
    add-int/2addr v0, v1

    .line 46
    iget v1, v3, Landroid/graphics/Rect;->right:I

    .line 47
    .line 48
    iget v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->K:I

    .line 49
    .line 50
    add-int/2addr v1, v4

    .line 51
    add-int/2addr v1, v0

    .line 52
    iget v0, v3, Landroid/graphics/Rect;->top:I

    .line 53
    .line 54
    iget v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->H:I

    .line 55
    .line 56
    add-int/2addr v0, v4

    .line 57
    add-int/2addr v0, v2

    .line 58
    iget v2, v3, Landroid/graphics/Rect;->bottom:I

    .line 59
    .line 60
    iget v3, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->Р:I

    .line 61
    .line 62
    add-int/2addr v2, v3

    .line 63
    add-int/2addr v2, v0

    .line 64
    :cond_0
    invoke-static {v1, p1}, Landroid/view/View;->resolveSize(II)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-static {v2, p2}, Landroid/view/View;->resolveSize(II)I

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz p3, :cond_1

    .line 7
    .line 8
    sget-object p4, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 9
    .line 10
    invoke-virtual {p3, p4}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 11
    .line 12
    .line 13
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->a:I

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    iget v0, p4, Landroid/graphics/Rect;->left:I

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    add-int/2addr v1, v0

    .line 25
    iget v0, p4, Landroid/graphics/Rect;->right:I

    .line 26
    .line 27
    sub-int/2addr p1, v0

    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    sub-int/2addr p1, v0

    .line 33
    iget v0, p4, Landroid/graphics/Rect;->bottom:I

    .line 34
    .line 35
    sub-int/2addr p2, v0

    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    sub-int/2addr p2, v0

    .line 41
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->z:I

    .line 42
    .line 43
    sub-int v0, p2, v0

    .line 44
    .line 45
    iget p4, p4, Landroid/graphics/Rect;->top:I

    .line 46
    .line 47
    sub-int/2addr v0, p4

    .line 48
    iget p4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->H:I

    .line 49
    .line 50
    sub-int/2addr v0, p4

    .line 51
    iget p4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->Р:I

    .line 52
    .line 53
    sub-int/2addr v0, p4

    .line 54
    invoke-virtual {p3, v1, v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    iget p1, p4, Landroid/graphics/Rect;->left:I

    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    add-int/2addr v0, p1

    .line 65
    iget p1, p4, Landroid/graphics/Rect;->top:I

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    add-int/2addr v1, p1

    .line 72
    iget p1, p4, Landroid/graphics/Rect;->bottom:I

    .line 73
    .line 74
    sub-int/2addr p2, p1

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    sub-int/2addr p2, p1

    .line 80
    iget p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->D:I

    .line 81
    .line 82
    add-int/2addr p1, v0

    .line 83
    iget p4, p4, Landroid/graphics/Rect;->right:I

    .line 84
    .line 85
    add-int/2addr p1, p4

    .line 86
    iget p4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->y:I

    .line 87
    .line 88
    add-int/2addr p1, p4

    .line 89
    iget p4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->K:I

    .line 90
    .line 91
    add-int/2addr p1, p4

    .line 92
    invoke-virtual {p3, v0, v1, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 93
    .line 94
    .line 95
    :cond_1
    return-void
.end method

.method public onVisibilityChanged(Landroid/view/View;I)V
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
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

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
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->jumpDrawablesToCurrentState()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->l:Z

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->l:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->jumpDrawablesToCurrentState()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final p(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, ""

    .line 11
    .line 12
    iput-object p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    .line 13
    .line 14
    :goto_0
    iget-object p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->b:Lׅ/s02;

    .line 15
    .line 16
    iget-boolean p1, p1, Lׅ/s02;->В:Z

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 36
    .line 37
    .line 38
    return-void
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

.method public final performLongClick()Z
    .locals 6

    .line 1
    iget-boolean v0, p0, Lׅ/n82;->A:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :goto_0
    return v1

    .line 12
    :cond_1
    invoke-static {p0, v1}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    invoke-super {p0}, Landroid/view/View;->performLongClick()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->s:Lׅ/hi0;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->c()Ljava/lang/CharSequence;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget v4, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->r:I

    .line 30
    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    iget v5, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->r:I

    .line 38
    .line 39
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    const/4 v4, 0x0

    .line 45
    :goto_1
    iget-object v5, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->h:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v1, v2, v3, v4, v5}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->e(Landroid/content/Context;Lׅ/hi0;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    invoke-static {p0}, Lׅ/ww0;->d(Landroid/view/View;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_4

    .line 59
    .line 60
    return v0

    .line 61
    :cond_4
    :goto_2
    const/4 v0, 0x1

    .line 62
    return v0
.end method

.method public verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    :cond_1
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_2
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public final с()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->v:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->i:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    iget-boolean v2, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->w:Z

    .line 10
    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->p:I

    .line 16
    .line 17
    add-int/2addr v1, v0

    .line 18
    :cond_1
    iget v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->j:I

    .line 19
    .line 20
    add-int/2addr v1, v0

    .line 21
    :cond_2
    iput v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->z:I

    .line 22
    .line 23
    return v1
.end method
