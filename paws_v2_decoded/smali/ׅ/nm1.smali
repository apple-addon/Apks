.class public final Lׅ/nm1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/t81;


# instance fields
.field public A:I

.field public B:F

.field public C:F

.field public H:F

.field public K:F

.field public final O:Landroid/view/View;

.field public final P:Landroid/graphics/Rect;

.field public X:I

.field public a:[I

.field public c:Lׅ/qm1;

.field public o:F

.field public p:Landroid/view/ViewGroup$LayoutParams;

.field public x:I

.field public y:F

.field public О:Landroid/view/ViewGroup$LayoutParams;

.field public Р:F

.field public С:Lׅ/nm1;

.field public о:I

.field public final р:Landroid/graphics/Rect;

.field public с:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lׅ/nm1;->P:Landroid/graphics/Rect;

    .line 15
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lׅ/nm1;->р:Landroid/graphics/Rect;

    .line 16
    sget-object v0, Lcom/maxmpz/widget/base/SceneParams;->В:[I

    iput-object v0, p0, Lׅ/nm1;->a:[I

    .line 17
    iput-object p1, p0, Lׅ/nm1;->O:Landroid/view/View;

    .line 18
    iput-object p0, p0, Lׅ/nm1;->С:Lׅ/nm1;

    const/4 p1, -0x1

    .line 19
    iput p1, p0, Lׅ/nm1;->о:I

    return-void
.end method

.method public constructor <init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p4

    .line 20
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 21
    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    iput-object v3, v1, Lׅ/nm1;->P:Landroid/graphics/Rect;

    .line 22
    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    iput-object v3, v1, Lׅ/nm1;->р:Landroid/graphics/Rect;

    .line 23
    sget-object v3, Lcom/maxmpz/widget/base/SceneParams;->В:[I

    iput-object v3, v1, Lׅ/nm1;->a:[I

    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    .line 25
    sget-object v5, Lׅ/m91;->w0:[I

    move/from16 v6, p5

    move/from16 v7, p6

    invoke-virtual {v4, v2, v5, v6, v7}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v4

    .line 26
    move-object v5, v0

    check-cast v5, Landroid/view/ViewGroup;

    const/4 v6, 0x5

    const/4 v7, -0x1

    const/4 v8, 0x0

    if-nez p2, :cond_4

    .line 27
    invoke-virtual {v4, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v9

    if-eqz v9, :cond_3

    .line 28
    invoke-virtual {v4, v6, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v9

    if-eq v9, v7, :cond_0

    .line 29
    invoke-static {v5, v9, v7}, Lׅ/rm1;->e(Landroid/view/ViewGroup;II)Landroid/view/View;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/high16 v9, -0x80000000

    .line 30
    invoke-virtual {v4, v6, v9}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v9

    if-nez v9, :cond_1

    move-object v0, v5

    goto :goto_0

    :cond_1
    if-ne v9, v7, :cond_2

    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    goto :goto_0

    .line 32
    :cond_2
    new-instance v2, Landroid/view/InflateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "bad forId value="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " parent="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_3
    move/from16 v0, p3

    .line 33
    invoke-static {v5, v7, v0}, Lׅ/rm1;->e(Landroid/view/ViewGroup;II)Landroid/view/View;

    move-result-object v0

    const/4 v9, -0x1

    goto :goto_0

    :cond_4
    move-object/from16 v0, p2

    const/4 v9, 0x0

    :goto_0
    if-eqz v0, :cond_1f

    .line 34
    iput-object v1, v1, Lׅ/nm1;->С:Lׅ/nm1;

    .line 35
    iput-object v0, v1, Lׅ/nm1;->O:Landroid/view/View;

    const/16 v5, 0x8

    const/4 v9, 0x7

    const/4 v10, 0x3

    const/4 v11, 0x4

    const/4 v12, 0x2

    const/4 v13, 0x6

    const/4 v14, 0x1

    if-eqz p7, :cond_8

    .line 36
    invoke-virtual {v4, v13, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v15

    if-ne v15, v7, :cond_5

    .line 37
    invoke-virtual {v4, v13, v7}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v15

    :cond_5
    if-eq v15, v7, :cond_7

    .line 38
    iput-object v3, v1, Lׅ/nm1;->a:[I

    .line 39
    aput v15, v3, v8

    .line 40
    invoke-virtual {v4, v9, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    aput v0, v3, v14

    if-eq v0, v7, :cond_9

    .line 41
    invoke-virtual {v4, v5, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    aput v0, v3, v12

    if-eq v0, v7, :cond_6

    const/16 v0, 0x9

    .line 42
    invoke-virtual {v4, v0, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    aput v0, v3, v10

    if-eq v0, v7, :cond_6

    const/16 v0, 0xa

    .line 43
    invoke-virtual {v4, v0, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    aput v0, v3, v11

    if-eq v0, v7, :cond_6

    const/16 v0, 0xb

    .line 44
    invoke-virtual {v4, v0, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    aput v0, v3, v6

    :cond_6
    const/16 v0, 0x80

    goto :goto_1

    .line 45
    :cond_7
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 46
    new-instance v2, Landroid/view/InflateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "missing w:scene for SceneParams view="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    throw v2

    .line 47
    :cond_8
    iput-object v3, v1, Lׅ/nm1;->a:[I

    .line 48
    aput v7, v3, v8

    :cond_9
    const/4 v0, 0x0

    :goto_1
    const/16 v3, 0xc

    .line 49
    invoke-virtual {v4, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_a

    .line 50
    invoke-virtual {v4, v3, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, v1, Lׅ/nm1;->о:I

    if-ne v3, v7, :cond_b

    .line 51
    iput v8, v1, Lׅ/nm1;->о:I

    goto :goto_2

    .line 52
    :cond_a
    iput v7, v1, Lׅ/nm1;->о:I

    .line 53
    :cond_b
    :goto_2
    invoke-virtual {v4, v8, v7}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    if-eq v3, v7, :cond_d

    if-eq v3, v14, :cond_c

    if-eq v3, v12, :cond_e

    goto :goto_3

    :cond_c
    const/4 v5, 0x4

    goto :goto_4

    :cond_d
    const/high16 v3, 0x2000000

    or-int/2addr v0, v3

    :goto_3
    const/4 v5, 0x0

    .line 54
    :cond_e
    :goto_4
    iput v5, v1, Lׅ/nm1;->X:I

    const/4 v3, 0x0

    const/high16 v6, 0x3f800000    # 1.0f

    if-eqz v5, :cond_f

    .line 55
    iput v3, v1, Lׅ/nm1;->K:F

    goto :goto_5

    .line 56
    :cond_f
    invoke-virtual {v4, v12}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    if-eqz v5, :cond_10

    .line 57
    invoke-virtual {v4, v12, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    iput v5, v1, Lׅ/nm1;->K:F

    or-int/lit16 v0, v0, 0x100

    goto :goto_5

    .line 58
    :cond_10
    iput v6, v1, Lׅ/nm1;->K:F

    :goto_5
    const/16 v5, 0xd

    .line 59
    invoke-virtual {v4, v5}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v7

    if-eqz v7, :cond_12

    .line 60
    iget v7, v7, Landroid/util/TypedValue;->type:I

    if-ne v7, v13, :cond_11

    .line 61
    invoke-virtual {v4, v5, v14, v14, v3}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    move-result v5

    iput v5, v1, Lׅ/nm1;->B:F

    const/4 v5, 0x3

    goto :goto_6

    .line 62
    :cond_11
    invoke-virtual {v4, v5, v8}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v5

    :goto_6
    or-int/lit16 v0, v0, 0x200

    goto :goto_7

    :cond_12
    const/4 v5, 0x0

    :goto_7
    and-int/2addr v5, v9

    or-int/2addr v0, v5

    .line 63
    invoke-virtual {v4, v14}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    if-eqz v5, :cond_13

    or-int/lit16 v0, v0, 0x800

    :cond_13
    move v5, v0

    .line 64
    invoke-virtual {v4, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_14

    .line 65
    :try_start_0
    invoke-virtual {v4, v11, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, v1, Lׅ/nm1;->Р:F
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    or-int/lit16 v5, v5, 0x400

    goto :goto_8

    :catch_0
    move-exception v0

    .line 66
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "BAD float SceneParams_scale "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {v2}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v6, "SceneParams"

    invoke-static {v6, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_8

    .line 67
    :cond_14
    iput v6, v1, Lׅ/nm1;->Р:F

    .line 68
    :goto_8
    invoke-virtual {v4, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_15

    .line 69
    invoke-virtual {v4, v10, v8}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v0

    int-to-float v0, v0

    iput v0, v1, Lׅ/nm1;->C:F

    const v0, 0x8000

    or-int/2addr v5, v0

    goto :goto_9

    .line 70
    :cond_15
    iput v3, v1, Lׅ/nm1;->C:F

    :goto_9
    const/16 v0, 0xe

    .line 71
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_17

    .line 72
    invoke-virtual {v4, v0, v14}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    if-nez v0, :cond_16

    const/high16 v0, 0x1000000

    or-int/2addr v5, v0

    :cond_16
    or-int/lit16 v5, v5, 0x1000

    :cond_17
    const/16 v0, 0x10

    .line 73
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_19

    .line 74
    invoke-virtual {v4, v0, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    if-eqz v2, :cond_18

    const/high16 v2, 0x8000000

    or-int/2addr v5, v2

    :cond_18
    or-int/lit16 v5, v5, 0x4000

    :cond_19
    const/16 v2, 0xf

    .line 75
    invoke-virtual {v4, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_1b

    or-int/lit16 v3, v5, 0x2000

    .line 76
    invoke-virtual {v4, v2, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    if-eqz v2, :cond_1a

    const v2, 0x4002000

    or-int/2addr v5, v2

    goto :goto_a

    :cond_1a
    move v5, v3

    :cond_1b
    :goto_a
    const/16 v2, 0x11

    .line 77
    invoke-virtual {v4, v2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v2

    if-eqz v2, :cond_1e

    or-int/lit8 v3, v5, 0x40

    .line 78
    iget v6, v2, Landroid/util/TypedValue;->type:I

    if-lt v6, v0, :cond_1d

    const/16 v0, 0x1f

    if-gt v6, v0, :cond_1d

    .line 79
    iget v0, v2, Landroid/util/TypedValue;->data:I

    if-ne v0, v12, :cond_1c

    const v0, 0x20000040

    :goto_b
    or-int/2addr v5, v0

    goto :goto_c

    :cond_1c
    if-eqz v0, :cond_1d

    const v0, 0x10000040

    goto :goto_b

    :cond_1d
    move v5, v3

    .line 80
    :cond_1e
    :goto_c
    iput v5, v1, Lׅ/nm1;->A:I

    .line 81
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    .line 82
    :cond_1f
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 83
    new-instance v0, Landroid/view/InflateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v6, "failed to attach SceneParams - no children view above this tag in parent="

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " or bad forId="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4, v9}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v2, :cond_20

    invoke-interface {v2}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object v2

    goto :goto_d

    :cond_20
    const-string v2, ""

    :goto_d
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public constructor <init>(Landroid/view/View;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lׅ/nm1;->P:Landroid/graphics/Rect;

    .line 3
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lׅ/nm1;->р:Landroid/graphics/Rect;

    .line 4
    sget-object v0, Lcom/maxmpz/widget/base/SceneParams;->В:[I

    iput-object v0, p0, Lׅ/nm1;->a:[I

    .line 5
    iput-object p1, p0, Lׅ/nm1;->O:Landroid/view/View;

    const/high16 p1, 0x3f800000    # 1.0f

    .line 6
    iput p1, p0, Lׅ/nm1;->Р:F

    .line 7
    iput p1, p0, Lׅ/nm1;->K:F

    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lׅ/nm1;->C:F

    const/4 p1, -0x1

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v1, -0x1

    .line 9
    :goto_0
    iput v1, p0, Lׅ/nm1;->X:I

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    const/high16 v0, 0x2000000

    .line 10
    :goto_1
    iput v0, p0, Lׅ/nm1;->A:I

    .line 11
    iput p1, p0, Lׅ/nm1;->о:I

    .line 12
    iput-object p0, p0, Lׅ/nm1;->С:Lׅ/nm1;

    return-void
.end method


# virtual methods
.method public final B(I)V
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/widget/base/SceneParams;->В:[I

    .line 2
    .line 3
    iput-object v0, p0, Lׅ/nm1;->a:[I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    const/4 v1, -0x1

    .line 10
    aput v1, v0, p1

    .line 11
    .line 12
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/nm1;->a:[I

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/nm1;->O:Landroid/view/View;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    array-length v4, v1

    .line 14
    if-lez v4, :cond_0

    .line 15
    .line 16
    array-length v4, v1

    .line 17
    const/4 v5, 0x0

    .line 18
    :goto_0
    if-ge v5, v4, :cond_0

    .line 19
    .line 20
    aget v6, v1, v5

    .line 21
    .line 22
    const/4 v7, -0x1

    .line 23
    if-eq v6, v7, :cond_0

    .line 24
    .line 25
    invoke-static {v2, v6}, Lcom/maxmpz/utils/AUtils;->i(Landroid/view/View;I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v6, " "

    .line 33
    .line 34
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    add-int/lit8 v5, v5, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v4, "CapturedSceneParams@"

    .line 43
    .line 44
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v4, " view="

    .line 59
    .line 60
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v2, " scenes="

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v0, " flags=0x"

    .line 75
    .line 76
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    iget v0, p0, Lׅ/nm1;->A:I

    .line 80
    .line 81
    const-string v2, " baseScene=0x"

    .line 82
    .line 83
    invoke-static {v0, v2, v1}, Lׅ/cz0;->р(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 84
    .line 85
    .line 86
    iget v0, p0, Lׅ/nm1;->о:I

    .line 87
    .line 88
    const-string v2, " is zero="

    .line 89
    .line 90
    invoke-static {v0, v2, v1}, Lׅ/cz0;->р(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lׅ/nm1;->С:Lׅ/nm1;

    .line 94
    .line 95
    if-ne v0, p0, :cond_1

    .line 96
    .line 97
    const/4 v3, 0x1

    .line 98
    :cond_1
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v0, " recalcRatio="

    .line 102
    .line 103
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    iget v0, p0, Lׅ/nm1;->B:F

    .line 107
    .line 108
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v0, " toVis="

    .line 112
    .line 113
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    iget v0, p0, Lׅ/nm1;->X:I

    .line 117
    .line 118
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v0, " fromVis="

    .line 122
    .line 123
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    iget v0, p0, Lׅ/nm1;->x:I

    .line 127
    .line 128
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v0, " toScale="

    .line 132
    .line 133
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    iget v0, p0, Lׅ/nm1;->Р:F

    .line 137
    .line 138
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v0, " fromScale="

    .line 142
    .line 143
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    iget v0, p0, Lׅ/nm1;->H:F

    .line 147
    .line 148
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string v0, " toAlpha="

    .line 152
    .line 153
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    iget v0, p0, Lׅ/nm1;->K:F

    .line 157
    .line 158
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v0, " fromAlpha="

    .line 162
    .line 163
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    iget v0, p0, Lׅ/nm1;->y:F

    .line 167
    .line 168
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string v0, " fromRect="

    .line 172
    .line 173
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, Lׅ/nm1;->P:Landroid/graphics/Rect;

    .line 177
    .line 178
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v0, " toRect="

    .line 182
    .line 183
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    iget-object v0, p0, Lׅ/nm1;->р:Landroid/graphics/Rect;

    .line 187
    .line 188
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    const-string v0, " toElevation="

    .line 192
    .line 193
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    iget v0, p0, Lׅ/nm1;->C:F

    .line 197
    .line 198
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    const-string v0, " fromElevation="

    .line 202
    .line 203
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    iget v0, p0, Lׅ/nm1;->o:F

    .line 207
    .line 208
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    const-string v0, " toLP="

    .line 212
    .line 213
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lׅ/nm1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 217
    .line 218
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    const-string v0, " fromLP="

    .line 222
    .line 223
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    iget-object v0, p0, Lׅ/nm1;->О:Landroid/view/ViewGroup$LayoutParams;

    .line 227
    .line 228
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    const-string v0, " perViewParams="

    .line 232
    .line 233
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    iget-object v0, p0, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 237
    .line 238
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    return-object v0
.end method

.method public final А(I)V
    .locals 1

    .line 1
    iput p1, p0, Lׅ/nm1;->X:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/high16 p1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    iput p1, p0, Lׅ/nm1;->K:F

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    iput p1, p0, Lׅ/nm1;->K:F

    .line 12
    .line 13
    :goto_0
    iget p1, p0, Lׅ/nm1;->A:I

    .line 14
    .line 15
    const v0, -0x2000001

    .line 16
    .line 17
    .line 18
    and-int/2addr p1, v0

    .line 19
    or-int/lit16 p1, p1, 0x100

    .line 20
    .line 21
    iput p1, p0, Lׅ/nm1;->A:I

    .line 22
    .line 23
    return-void
.end method

.method public final В(I)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/nm1;->A:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x8

    .line 4
    .line 5
    or-int/lit16 v0, v0, 0x200

    .line 6
    .line 7
    and-int/lit8 v1, p1, 0x7

    .line 8
    .line 9
    or-int/2addr v0, v1

    .line 10
    iput v0, p0, Lׅ/nm1;->A:I

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput p1, p0, Lׅ/nm1;->B:F

    .line 17
    .line 18
    :cond_0
    return-void
.end method
