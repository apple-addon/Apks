.class public Lׅ/r40;
.super Landroid/view/ViewGroup$MarginLayoutParams;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public final H:F

.field public K:F

.field public final O:F

.field public final P:I

.field public X:I

.field public a:Landroid/view/View;

.field public b:Landroid/view/View;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Landroid/view/View;

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public final o:I

.field public final p:I

.field public q:I

.field public r:I

.field public final x:I

.field public y:F

.field public А:I

.field public final В:I

.field public К:F

.field public Н:F

.field public final О:F

.field public final Р:I

.field public final С:I

.field public final Х:I

.field public final о:F

.field public final р:I

.field public с:Landroid/view/View;

.field public у:F

.field public х:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 102
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    const/4 p1, -0x1

    .line 103
    iput p1, p0, Lׅ/r40;->B:I

    .line 104
    iput p1, p0, Lׅ/r40;->А:I

    .line 105
    iput p1, p0, Lׅ/r40;->A:I

    .line 106
    iput p1, p0, Lׅ/r40;->х:I

    .line 107
    iput p1, p0, Lׅ/r40;->Х:I

    const p2, 0x7fffffff

    .line 108
    iput p2, p0, Lׅ/r40;->Р:I

    .line 109
    iput p2, p0, Lׅ/r40;->P:I

    const/high16 p2, 0x3f800000    # 1.0f

    .line 110
    iput p2, p0, Lׅ/r40;->О:F

    .line 111
    iput p2, p0, Lׅ/r40;->O:F

    .line 112
    iput p1, p0, Lׅ/r40;->o:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 18

    move-object/from16 v0, p0

    const/4 v1, 0x0

    .line 1
    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    const/4 v2, -0x1

    .line 2
    iput v2, v0, Lׅ/r40;->B:I

    .line 3
    iput v2, v0, Lׅ/r40;->А:I

    .line 4
    iput v2, v0, Lׅ/r40;->A:I

    .line 5
    iput v2, v0, Lׅ/r40;->х:I

    .line 6
    iput v2, v0, Lׅ/r40;->Х:I

    const v3, 0x7fffffff

    .line 7
    iput v3, v0, Lׅ/r40;->Р:I

    .line 8
    iput v3, v0, Lׅ/r40;->P:I

    const/high16 v4, 0x3f800000    # 1.0f

    .line 9
    iput v4, v0, Lׅ/r40;->О:F

    .line 10
    iput v4, v0, Lׅ/r40;->O:F

    .line 11
    iput v2, v0, Lׅ/r40;->o:I

    .line 12
    sget-object v5, Lׅ/wa1;->n:[I

    move-object/from16 v6, p1

    move-object/from16 v7, p2

    move/from16 v8, p3

    move/from16 v9, p4

    invoke-virtual {v6, v7, v5, v8, v9}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v5

    .line 13
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v6

    const/high16 v7, -0x80000000

    const/4 v8, 0x0

    const/4 v9, -0x1

    const/high16 v10, -0x80000000

    const/high16 v11, -0x80000000

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_0
    if-ge v8, v6, :cond_36

    .line 14
    invoke-virtual {v5, v8}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v4

    const/4 v3, 0x1

    if-ne v4, v3, :cond_0

    .line 15
    invoke-virtual {v5, v3, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v3

    iput v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    goto :goto_1

    :cond_0
    const/4 v3, 0x2

    if-ne v4, v3, :cond_1

    .line 16
    invoke-virtual {v5, v3, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v3

    iput v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    goto :goto_1

    :cond_1
    const/4 v3, 0x3

    if-ne v4, v3, :cond_3

    .line 17
    invoke-virtual {v5, v3, v2}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v9

    :cond_2
    :goto_1
    const/4 v2, 0x0

    const/4 v3, -0x1

    goto/16 :goto_3

    :cond_3
    const/4 v3, 0x4

    if-ne v4, v3, :cond_4

    .line 18
    invoke-virtual {v5, v3, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v12

    goto :goto_1

    :cond_4
    const/4 v2, 0x5

    if-ne v4, v2, :cond_5

    .line 19
    invoke-virtual {v5, v2, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v13

    goto :goto_1

    :cond_5
    const/4 v2, 0x6

    if-ne v4, v2, :cond_6

    .line 20
    invoke-virtual {v5, v2, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v14

    goto :goto_1

    :cond_6
    const/4 v2, 0x7

    if-ne v4, v2, :cond_7

    .line 21
    invoke-virtual {v5, v2, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v15

    goto :goto_1

    :cond_7
    const/16 v2, 0x8

    if-ne v4, v2, :cond_8

    .line 22
    invoke-virtual {v5, v2, v7}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v10

    goto :goto_1

    :cond_8
    const/16 v2, 0x9

    if-ne v4, v2, :cond_9

    .line 23
    invoke-virtual {v5, v2, v7}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v11

    goto :goto_1

    :cond_9
    const/16 v2, 0x1a

    if-ne v4, v2, :cond_a

    .line 24
    invoke-virtual {v5, v2, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v2

    .line 25
    iget v3, v0, Lׅ/r40;->C:I

    const/high16 v4, -0x780000

    and-int/2addr v2, v4

    or-int/2addr v2, v3

    iput v2, v0, Lׅ/r40;->C:I

    goto :goto_1

    :cond_a
    const/16 v2, 0x12

    if-ne v4, v2, :cond_b

    .line 26
    invoke-virtual {v0, v5, v2, v3}, Lׅ/r40;->В(Landroid/content/res/TypedArray;II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->А:I

    goto :goto_1

    :cond_b
    const/16 v2, 0x11

    if-ne v4, v2, :cond_c

    const/4 v3, 0x1

    .line 27
    invoke-virtual {v0, v5, v2, v3}, Lׅ/r40;->В(Landroid/content/res/TypedArray;II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->B:I

    goto :goto_1

    :cond_c
    const/16 v16, 0x4

    const/16 v2, 0x13

    if-ne v4, v2, :cond_d

    const/4 v3, 0x2

    .line 28
    invoke-virtual {v0, v5, v2, v3}, Lׅ/r40;->В(Landroid/content/res/TypedArray;II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->A:I

    goto :goto_1

    :cond_d
    const/16 v2, 0x14

    if-ne v4, v2, :cond_e

    const/16 v3, 0x8

    .line 29
    invoke-virtual {v0, v5, v2, v3}, Lׅ/r40;->В(Landroid/content/res/TypedArray;II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->х:I

    goto :goto_1

    :cond_e
    const/16 v2, 0x33

    if-nez v4, :cond_10

    const/4 v3, -0x1

    .line 30
    invoke-virtual {v5, v1, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v4

    iput v4, v0, Lׅ/r40;->X:I

    if-ne v4, v3, :cond_f

    .line 31
    iput v2, v0, Lׅ/r40;->X:I

    goto/16 :goto_1

    :cond_f
    :goto_2
    const/4 v2, 0x0

    goto/16 :goto_3

    :cond_10
    const/16 v3, 0xc

    if-ne v4, v3, :cond_11

    const v7, 0x7fffffff

    .line 32
    invoke-virtual {v5, v3, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->Р:I

    if-gez v2, :cond_2

    .line 33
    iput v1, v0, Lׅ/r40;->Р:I

    goto/16 :goto_1

    :cond_11
    const v7, 0x7fffffff

    const/16 v3, 0xd

    if-ne v4, v3, :cond_12

    .line 34
    invoke-virtual {v5, v3, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->P:I

    if-gez v2, :cond_2

    .line 35
    iput v1, v0, Lׅ/r40;->P:I

    goto/16 :goto_1

    :cond_12
    const/16 v3, 0x25

    if-ne v4, v3, :cond_13

    .line 36
    invoke-virtual {v5, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->р:I

    if-gez v2, :cond_2

    .line 37
    iput v1, v0, Lׅ/r40;->р:I

    goto/16 :goto_1

    :cond_13
    const/16 v3, 0x26

    if-ne v4, v3, :cond_14

    .line 38
    invoke-virtual {v5, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->p:I

    if-gez v2, :cond_2

    .line 39
    iput v1, v0, Lׅ/r40;->p:I

    goto/16 :goto_1

    :cond_14
    const/16 v3, 0x2e

    if-ne v4, v3, :cond_15

    .line 40
    invoke-virtual {v5, v4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    goto/16 :goto_1

    :cond_15
    const/16 v3, 0x29

    if-ne v4, v3, :cond_16

    .line 41
    invoke-virtual {v5, v4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    goto/16 :goto_1

    :cond_16
    const/16 v3, 0x2b

    if-ne v4, v3, :cond_17

    .line 42
    invoke-virtual {v5, v4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v12

    goto/16 :goto_1

    :cond_17
    const/16 v3, 0x2d

    if-ne v4, v3, :cond_18

    .line 43
    invoke-virtual {v5, v4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    goto/16 :goto_1

    :cond_18
    const/16 v3, 0x2c

    if-ne v4, v3, :cond_19

    .line 44
    invoke-virtual {v5, v4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v14

    goto/16 :goto_1

    :cond_19
    const/16 v3, 0x2a

    if-ne v4, v3, :cond_1a

    .line 45
    invoke-virtual {v5, v4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v15

    goto/16 :goto_1

    :cond_1a
    const/16 v3, 0x28

    if-ne v4, v3, :cond_1b

    .line 46
    iget v2, v0, Lׅ/r40;->С:I

    invoke-virtual {v5, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    const/high16 v4, 0x30000

    and-int/2addr v3, v4

    or-int/2addr v2, v3

    iput v2, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_1b
    const/16 v3, 0xe

    if-ne v4, v3, :cond_1c

    .line 47
    invoke-virtual {v5, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v2

    .line 48
    iget v3, v0, Lׅ/r40;->C:I

    const/high16 v4, 0x300000

    and-int/2addr v2, v4

    or-int/2addr v2, v3

    iput v2, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_1c
    const/16 v3, 0x1d

    if-ne v4, v3, :cond_1d

    const/high16 v7, 0x3f800000    # 1.0f

    .line 49
    invoke-virtual {v5, v3, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    iput v2, v0, Lׅ/r40;->О:F

    div-float v4, v7, v2

    .line 50
    iput v4, v0, Lׅ/r40;->O:F

    .line 51
    iget v2, v0, Lׅ/r40;->С:I

    const/4 v3, 0x2

    or-int/2addr v2, v3

    iput v2, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_1d
    const/high16 v7, 0x3f800000    # 1.0f

    const/16 v3, 0x19

    if-ne v4, v3, :cond_1e

    .line 52
    invoke-virtual {v5, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->x:I

    goto/16 :goto_1

    :cond_1e
    const/16 v3, 0x23

    if-ne v4, v3, :cond_1f

    .line 53
    iget v2, v0, Lׅ/r40;->C:I

    const/16 v4, 0x300

    invoke-virtual {v5, v3, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    and-int/2addr v3, v4

    or-int/2addr v2, v3

    iput v2, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_1f
    const/16 v3, 0x22

    if-ne v4, v3, :cond_20

    .line 54
    invoke-virtual {v5, v4, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 55
    iget v2, v0, Lׅ/r40;->C:I

    or-int/lit16 v2, v2, 0x80

    iput v2, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_20
    const/16 v3, 0x15

    if-ne v4, v3, :cond_21

    const/4 v7, -0x1

    .line 56
    invoke-virtual {v5, v3, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->A:I

    if-eq v2, v7, :cond_2

    .line 57
    iget v2, v0, Lׅ/r40;->С:I

    or-int/lit16 v2, v2, 0x200

    iput v2, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_21
    const/4 v7, -0x1

    const/16 v3, 0x16

    if-ne v4, v3, :cond_22

    .line 58
    invoke-virtual {v5, v3, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->х:I

    if-eq v2, v7, :cond_2

    .line 59
    iget v2, v0, Lׅ/r40;->С:I

    or-int/lit16 v2, v2, 0x800

    iput v2, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_22
    const/16 v3, 0x17

    if-ne v4, v3, :cond_23

    .line 60
    invoke-virtual {v5, v3, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->B:I

    if-eq v2, v7, :cond_2

    .line 61
    iget v2, v0, Lׅ/r40;->С:I

    or-int/lit16 v2, v2, 0x100

    iput v2, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_23
    const/16 v3, 0x18

    if-ne v4, v3, :cond_24

    .line 62
    invoke-virtual {v5, v3, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, v0, Lׅ/r40;->А:I

    if-eq v2, v7, :cond_2

    .line 63
    iget v2, v0, Lׅ/r40;->С:I

    or-int/lit16 v2, v2, 0x400

    iput v2, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_24
    const/high16 v3, -0x40800000    # -1.0f

    const/16 v7, 0xa

    if-ne v4, v7, :cond_25

    const/4 v2, 0x1

    const/16 v17, 0x10

    .line 64
    invoke-virtual {v5, v7, v2, v2, v3}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    move-result v2

    iput v2, v0, Lׅ/r40;->Н:F

    .line 65
    iget v2, v0, Lׅ/r40;->C:I

    or-int/lit8 v2, v2, 0x10

    iput v2, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_25
    const/4 v2, 0x1

    const/16 v17, 0x10

    const/16 v7, 0xb

    const/16 v1, 0x20

    if-ne v4, v7, :cond_26

    .line 66
    invoke-virtual {v5, v7, v2, v2, v3}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    move-result v2

    iput v2, v0, Lׅ/r40;->H:F

    .line 67
    iget v2, v0, Lׅ/r40;->C:I

    or-int/2addr v1, v2

    iput v1, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_26
    const/16 v2, 0x1b

    if-ne v4, v2, :cond_27

    const/4 v3, -0x1

    .line 68
    invoke-virtual {v5, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, v0, Lׅ/r40;->Х:I

    goto/16 :goto_1

    :cond_27
    const/16 v2, 0x1c

    if-ne v4, v2, :cond_28

    const/4 v3, 0x0

    .line 69
    invoke-virtual {v5, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 70
    iget v1, v0, Lׅ/r40;->C:I

    const/high16 v2, 0x400000

    or-int/2addr v1, v2

    iput v1, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_28
    const/16 v2, 0x30

    if-ne v4, v2, :cond_29

    const/4 v3, -0x1

    .line 71
    invoke-virtual {v5, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, v0, Lׅ/r40;->В:I

    goto/16 :goto_1

    :cond_29
    const/16 v2, 0x31

    if-ne v4, v2, :cond_2a

    const/4 v3, 0x0

    .line 72
    invoke-virtual {v5, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 73
    iget v1, v0, Lׅ/r40;->С:I

    const/16 v2, 0x8

    or-int/2addr v1, v2

    iput v1, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_2a
    const/4 v3, 0x0

    const/16 v2, 0xf

    if-ne v4, v2, :cond_2b

    .line 74
    invoke-virtual {v5, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    .line 75
    iget v2, v0, Lׅ/r40;->C:I

    and-int/lit16 v1, v1, 0xc00

    or-int/2addr v1, v2

    iput v1, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_2b
    const/16 v2, 0x10

    if-ne v4, v2, :cond_2c

    const/4 v1, 0x0

    .line 76
    invoke-virtual {v5, v2, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, v0, Lׅ/r40;->о:F

    .line 77
    iget v1, v0, Lׅ/r40;->C:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_2c
    const/16 v2, 0x1f

    if-ne v4, v2, :cond_2d

    .line 78
    iget v1, v0, Lׅ/r40;->C:I

    or-int/lit16 v1, v1, 0x4000

    iput v1, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_2d
    if-ne v4, v1, :cond_2e

    .line 79
    iget v2, v0, Lׅ/r40;->С:I

    const/4 v3, 0x0

    invoke-virtual {v5, v1, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    const/high16 v4, -0x1000000

    and-int/2addr v1, v4

    or-int/2addr v1, v2

    iput v1, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_2e
    const/4 v3, 0x0

    const/16 v1, 0x1e

    if-ne v4, v1, :cond_2f

    const/16 v1, 0x1e

    .line 80
    invoke-virtual {v5, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 81
    iget v1, v0, Lׅ/r40;->С:I

    or-int/lit8 v1, v1, 0x4

    iput v1, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_2f
    const/16 v1, 0x21

    if-ne v4, v1, :cond_30

    const/16 v1, 0x21

    .line 82
    invoke-virtual {v5, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 83
    iget v1, v0, Lׅ/r40;->C:I

    or-int/lit8 v1, v1, 0x40

    iput v1, v0, Lׅ/r40;->C:I

    goto/16 :goto_1

    :cond_30
    const/16 v1, 0x24

    if-ne v4, v1, :cond_31

    const/16 v1, 0x24

    .line 84
    invoke-virtual {v5, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 85
    iget v1, v0, Lׅ/r40;->С:I

    const/16 v17, 0x10

    or-int/lit8 v1, v1, 0x10

    iput v1, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_31
    const/16 v1, 0x27

    if-ne v4, v1, :cond_32

    .line 86
    iget v1, v0, Lׅ/r40;->С:I

    const/16 v2, 0x27

    invoke-virtual {v5, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v2

    const/high16 v4, 0x600000

    and-int/2addr v2, v4

    or-int/2addr v1, v2

    iput v1, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_32
    const/16 v1, 0x2f

    if-ne v4, v1, :cond_33

    const/16 v1, 0x2f

    .line 87
    invoke-virtual {v5, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 88
    iget v1, v0, Lׅ/r40;->С:I

    const/4 v2, 0x1

    or-int/2addr v1, v2

    iput v1, v0, Lׅ/r40;->С:I

    goto/16 :goto_1

    :cond_33
    const/16 v1, 0x32

    if-ne v4, v1, :cond_34

    const/16 v1, 0x32

    const/4 v3, -0x1

    .line 89
    invoke-virtual {v5, v1, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    const/4 v2, 0x3

    .line 90
    invoke-static {v1, v3, v2}, Lcom/auris/utils/Utils;->у(III)I

    move-result v1

    iput v1, v0, Lׅ/r40;->o:I

    goto/16 :goto_2

    :cond_34
    const/16 v1, 0x33

    const/4 v3, -0x1

    if-ne v4, v1, :cond_f

    const/4 v2, 0x0

    .line 91
    invoke-virtual {v5, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    const/4 v4, 0x1

    if-ne v1, v4, :cond_35

    .line 92
    iget v1, v0, Lׅ/r40;->С:I

    const/high16 v4, 0x800000

    or-int/2addr v1, v4

    iput v1, v0, Lׅ/r40;->С:I

    :cond_35
    :goto_3
    add-int/lit8 v8, v8, 0x1

    const/4 v1, 0x0

    const/4 v2, -0x1

    const v3, 0x7fffffff

    const/high16 v4, 0x3f800000    # 1.0f

    const/high16 v7, -0x80000000

    goto/16 :goto_0

    .line 93
    :cond_36
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    if-ltz v9, :cond_37

    .line 94
    invoke-virtual {v0, v9, v9, v9, v9}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    return-void

    :cond_37
    const/high16 v1, -0x80000000

    if-ne v10, v1, :cond_39

    if-eq v11, v1, :cond_38

    goto :goto_4

    .line 95
    :cond_38
    iput v12, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 96
    iput v13, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 97
    iput v14, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 98
    iput v15, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    return-void

    .line 99
    :cond_39
    :goto_4
    invoke-virtual {v0, v10}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 100
    invoke-virtual {v0, v11}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 101
    invoke-virtual {v0, v12, v13, v14, v15}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    .line 113
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, -0x1

    .line 114
    iput p1, p0, Lׅ/r40;->B:I

    .line 115
    iput p1, p0, Lׅ/r40;->А:I

    .line 116
    iput p1, p0, Lׅ/r40;->A:I

    .line 117
    iput p1, p0, Lׅ/r40;->х:I

    .line 118
    iput p1, p0, Lׅ/r40;->Х:I

    const v0, 0x7fffffff

    .line 119
    iput v0, p0, Lׅ/r40;->Р:I

    .line 120
    iput v0, p0, Lׅ/r40;->P:I

    const/high16 v0, 0x3f800000    # 1.0f

    .line 121
    iput v0, p0, Lׅ/r40;->О:F

    .line 122
    iput v0, p0, Lׅ/r40;->O:F

    .line 123
    iput p1, p0, Lׅ/r40;->o:I

    return-void
.end method

.method public constructor <init>(Lׅ/r40;)V
    .locals 2

    .line 124
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    const/4 v0, -0x1

    .line 125
    iput v0, p0, Lׅ/r40;->B:I

    .line 126
    iput v0, p0, Lׅ/r40;->А:I

    .line 127
    iput v0, p0, Lׅ/r40;->A:I

    .line 128
    iput v0, p0, Lׅ/r40;->х:I

    .line 129
    iput v0, p0, Lׅ/r40;->Х:I

    const v1, 0x7fffffff

    .line 130
    iput v1, p0, Lׅ/r40;->Р:I

    .line 131
    iput v1, p0, Lׅ/r40;->P:I

    const/high16 v1, 0x3f800000    # 1.0f

    .line 132
    iput v1, p0, Lׅ/r40;->О:F

    .line 133
    iput v1, p0, Lׅ/r40;->O:F

    .line 134
    iput v0, p0, Lׅ/r40;->o:I

    .line 135
    iget v0, p1, Lׅ/r40;->В:I

    iput v0, p0, Lׅ/r40;->В:I

    .line 136
    iget v0, p1, Lׅ/r40;->X:I

    iput v0, p0, Lׅ/r40;->X:I

    .line 137
    iget v0, p1, Lׅ/r40;->B:I

    iput v0, p0, Lׅ/r40;->B:I

    .line 138
    iget v0, p1, Lׅ/r40;->А:I

    iput v0, p0, Lׅ/r40;->А:I

    .line 139
    iget v0, p1, Lׅ/r40;->A:I

    iput v0, p0, Lׅ/r40;->A:I

    .line 140
    iget v0, p1, Lׅ/r40;->х:I

    iput v0, p0, Lׅ/r40;->х:I

    .line 141
    iget v0, p1, Lׅ/r40;->y:F

    iput v0, p0, Lׅ/r40;->y:F

    .line 142
    iget v0, p1, Lׅ/r40;->у:F

    iput v0, p0, Lׅ/r40;->у:F

    .line 143
    iget v0, p1, Lׅ/r40;->К:F

    iput v0, p0, Lׅ/r40;->К:F

    .line 144
    iget v0, p1, Lׅ/r40;->K:F

    iput v0, p0, Lׅ/r40;->K:F

    .line 145
    iget v0, p1, Lׅ/r40;->Н:F

    iput v0, p0, Lׅ/r40;->Н:F

    .line 146
    iget v0, p1, Lׅ/r40;->H:F

    iput v0, p0, Lׅ/r40;->H:F

    .line 147
    iget v0, p1, Lׅ/r40;->Р:I

    iput v0, p0, Lׅ/r40;->Р:I

    .line 148
    iget v0, p1, Lׅ/r40;->P:I

    iput v0, p0, Lׅ/r40;->P:I

    .line 149
    iget v0, p1, Lׅ/r40;->р:I

    iput v0, p0, Lׅ/r40;->р:I

    .line 150
    iget v0, p1, Lׅ/r40;->p:I

    iput v0, p0, Lׅ/r40;->p:I

    .line 151
    iget v0, p1, Lׅ/r40;->Х:I

    iput v0, p0, Lׅ/r40;->Х:I

    .line 152
    iget v0, p1, Lׅ/r40;->x:I

    iput v0, p0, Lׅ/r40;->x:I

    .line 153
    iget v0, p1, Lׅ/r40;->О:F

    iput v0, p0, Lׅ/r40;->О:F

    .line 154
    iget v0, p1, Lׅ/r40;->O:F

    iput v0, p0, Lׅ/r40;->O:F

    .line 155
    iget v0, p1, Lׅ/r40;->о:F

    iput v0, p0, Lׅ/r40;->о:F

    .line 156
    iget v0, p1, Lׅ/r40;->C:I

    const v1, -0xa001

    and-int/2addr v0, v1

    iput v0, p0, Lׅ/r40;->C:I

    .line 157
    iget v0, p1, Lׅ/r40;->С:I

    iput v0, p0, Lׅ/r40;->С:I

    .line 158
    iget p1, p1, Lׅ/r40;->o:I

    iput p1, p0, Lׅ/r40;->o:I

    return-void
.end method


# virtual methods
.method public final setBaseAttributes(Landroid/content/res/TypedArray;II)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    .line 3
    .line 4
    .line 5
    move-result p2

    .line 6
    iput p2, p0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 7
    .line 8
    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 13
    .line 14
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " gravity=0x"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v2, p0, Lׅ/r40;->X:I

    .line 19
    .line 20
    const-string v3, " attachLeft="

    .line 21
    .line 22
    invoke-static {v2, v3, v0}, Lׅ/su0;->C(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 23
    .line 24
    .line 25
    iget v2, p0, Lׅ/r40;->B:I

    .line 26
    .line 27
    const-string v3, "0x"

    .line 28
    .line 29
    const/4 v4, -0x1

    .line 30
    if-ne v2, v4, :cond_0

    .line 31
    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget v5, p0, Lׅ/r40;->B:I

    .line 43
    .line 44
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, " attachTop="

    .line 59
    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget v2, p0, Lׅ/r40;->А:I

    .line 64
    .line 65
    if-ne v2, v4, :cond_1

    .line 66
    .line 67
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget v5, p0, Lׅ/r40;->А:I

    .line 78
    .line 79
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    :goto_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v2, " attachRight="

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget v2, p0, Lׅ/r40;->A:I

    .line 99
    .line 100
    if-ne v2, v4, :cond_2

    .line 101
    .line 102
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    goto :goto_2

    .line 107
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iget v5, p0, Lׅ/r40;->A:I

    .line 113
    .line 114
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    :goto_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v2, " attachBottom="

    .line 129
    .line 130
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    iget v2, p0, Lׅ/r40;->х:I

    .line 134
    .line 135
    if-ne v2, v4, :cond_3

    .line 136
    .line 137
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    goto :goto_3

    .line 142
    :cond_3
    new-instance v2, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget v3, p0, Lׅ/r40;->х:I

    .line 148
    .line 149
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    :goto_3
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v2, " flags=0x"

    .line 164
    .line 165
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    iget v2, p0, Lׅ/r40;->C:I

    .line 169
    .line 170
    const-string v3, " flags2=0x"

    .line 171
    .line 172
    invoke-static {v2, v3, v0}, Lׅ/su0;->C(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 173
    .line 174
    .line 175
    iget v2, p0, Lׅ/r40;->С:I

    .line 176
    .line 177
    const-string v3, " flexH="

    .line 178
    .line 179
    invoke-static {v2, v3, v0}, Lׅ/su0;->C(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 180
    .line 181
    .line 182
    iget v2, p0, Lׅ/r40;->C:I

    .line 183
    .line 184
    and-int/lit16 v2, v2, 0x400

    .line 185
    .line 186
    const/4 v3, 0x0

    .line 187
    const/4 v4, 0x1

    .line 188
    if-eqz v2, :cond_4

    .line 189
    .line 190
    const/4 v2, 0x1

    .line 191
    goto :goto_4

    .line 192
    :cond_4
    const/4 v2, 0x0

    .line 193
    :goto_4
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    const-string v2, " flexV="

    .line 197
    .line 198
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    iget v2, p0, Lׅ/r40;->C:I

    .line 202
    .line 203
    and-int/lit16 v2, v2, 0x800

    .line 204
    .line 205
    if-eqz v2, :cond_5

    .line 206
    .line 207
    const/4 v3, 0x1

    .line 208
    :cond_5
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    const-string v2, " flexWeight="

    .line 212
    .line 213
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    iget v2, p0, Lׅ/r40;->о:F

    .line 217
    .line 218
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    iget v1, p0, Lׅ/r40;->X:I

    .line 225
    .line 226
    const-string v2, " width="

    .line 227
    .line 228
    invoke-static {v1, v2, v0}, Lׅ/su0;->C(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 229
    .line 230
    .line 231
    iget v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 232
    .line 233
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const-string v1, " height="

    .line 237
    .line 238
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    iget v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 242
    .line 243
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    const-string v1, " margins=["

    .line 247
    .line 248
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    iget v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 252
    .line 253
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    const-string v1, ", "

    .line 257
    .line 258
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    iget v2, p0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 262
    .line 263
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    iget v2, p0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 270
    .line 271
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    iget v2, p0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 278
    .line 279
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    const-string v2, "] l="

    .line 283
    .line 284
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    iget v2, p0, Lׅ/r40;->j:I

    .line 288
    .line 289
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    const-string v2, " t="

    .line 293
    .line 294
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    iget v2, p0, Lׅ/r40;->k:I

    .line 298
    .line 299
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    const-string v2, " r="

    .line 303
    .line 304
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    iget v2, p0, Lׅ/r40;->l:I

    .line 308
    .line 309
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    const-string v2, " b="

    .line 313
    .line 314
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    iget v2, p0, Lׅ/r40;->m:I

    .line 318
    .line 319
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    const-string v2, " resolvedMargins=["

    .line 323
    .line 324
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    iget v2, p0, Lׅ/r40;->f:I

    .line 328
    .line 329
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    iget v2, p0, Lׅ/r40;->g:I

    .line 336
    .line 337
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    iget v2, p0, Lׅ/r40;->h:I

    .line 344
    .line 345
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    iget v1, p0, Lׅ/r40;->i:I

    .line 352
    .line 353
    const-string v2, "]"

    .line 354
    .line 355
    invoke-static {v1, v2, v0}, Lׅ/fw1;->Х(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    return-object v0
.end method

.method public final В(Landroid/content/res/TypedArray;II)I
    .locals 3

    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x6

    .line 6
    const/4 v2, -0x1

    .line 7
    if-ne v0, v1, :cond_4

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {p1, p2, v1, v1, v0}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eq p3, v1, :cond_3

    .line 16
    .line 17
    const/4 p2, 0x2

    .line 18
    if-eq p3, p2, :cond_2

    .line 19
    .line 20
    const/4 p2, 0x4

    .line 21
    if-eq p3, p2, :cond_1

    .line 22
    .line 23
    const/16 p2, 0x8

    .line 24
    .line 25
    if-ne p3, p2, :cond_0

    .line 26
    .line 27
    iput p1, p0, Lׅ/r40;->K:F

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_1
    iput p1, p0, Lׅ/r40;->y:F

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    iput p1, p0, Lׅ/r40;->К:F

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    iput p1, p0, Lׅ/r40;->у:F

    .line 43
    .line 44
    :goto_0
    iget p1, p0, Lׅ/r40;->C:I

    .line 45
    .line 46
    or-int/2addr p1, p3

    .line 47
    iput p1, p0, Lׅ/r40;->C:I

    .line 48
    .line 49
    return v2

    .line 50
    :cond_4
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 51
    .line 52
    .line 53
    move-result p3

    .line 54
    if-ne p3, v2, :cond_5

    .line 55
    .line 56
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    return p1

    .line 61
    :cond_5
    return p3
.end method
