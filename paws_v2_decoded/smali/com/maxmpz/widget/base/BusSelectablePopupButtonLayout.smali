.class public final Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;
.super Lׅ/tn1;
.source "_"

# interfaces
.implements Lׅ/ig;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/ql;
.implements Lׅ/zw1;
.implements Lׅ/tu0;


# instance fields
.field public final A0:Lׅ/i4;

.field public B0:I

.field public C0:I

.field public D0:I

.field public E0:Lcom/maxmpz/widget/StateBus;

.field public F0:Lcom/maxmpz/widget/MsgBus;

.field public final G0:Z

.field public H0:Z

.field public I0:Z

.field public final J0:I

.field public K0:I

.field public L0:Ljava/lang/String;

.field public M0:I

.field public N0:I

.field public O0:[I

.field public P0:Z

.field public final Q0:Z

.field public R0:I

.field public final S0:I

.field public final T0:I

.field public final U0:Z

.field public V0:[Ljava/lang/CharSequence;

.field public W0:I

.field public final X0:I

.field public Y0:I

.field public Z0:I

.field public a1:Ljava/lang/String;

.field public b1:I

.field public c1:I

.field public d1:I

.field public final e1:I

.field public final f1:I

.field public g1:Ljava/lang/String;

.field public final h1:I

.field public final i1:I

.field public final j1:I

.field public k1:Landroid/content/res/TypedArray;

.field public l1:Z

.field public final z0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 14

    .line 4
    invoke-direct/range {p0 .. p4}, Lׅ/tn1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->B0:I

    .line 6
    iput v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->C0:I

    .line 7
    iput v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->D0:I

    .line 8
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object v1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->E0:Lcom/maxmpz/widget/StateBus;

    .line 9
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object v1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->F0:Lcom/maxmpz/widget/MsgBus;

    .line 10
    iput v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->R0:I

    .line 11
    iput v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Z0:I

    .line 12
    sget-object v1, Lׅ/m91;->P:[I

    move-object/from16 v4, p2

    move/from16 v5, p3

    move/from16 v6, p4

    invoke-virtual {p1, v4, v1, v5, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v1

    const/4 v2, 0x7

    .line 13
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->S(I)V

    const/4 v2, 0x1

    .line 14
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->B0:I

    const/16 v3, 0xb

    const/4 v12, 0x0

    .line 15
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    iput-boolean v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->P0:Z

    const/4 v3, 0x6

    .line 16
    invoke-virtual {v1, v3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->C0:I

    const/4 v3, 0x2

    .line 17
    invoke-virtual {v1, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 18
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    .line 19
    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->J0:I

    .line 20
    iput-boolean v2, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->G0:Z

    :cond_0
    const/4 v3, 0x3

    .line 21
    invoke-virtual {v1, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v7

    if-eqz v7, :cond_1

    .line 22
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    .line 23
    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->K0:I

    .line 24
    iput-boolean v2, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->H0:Z

    :cond_1
    const/4 v3, 0x4

    .line 25
    invoke-virtual {v1, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v7

    if-eqz v7, :cond_2

    .line 26
    invoke-virtual {v1, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 27
    iput-object v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->L0:Ljava/lang/String;

    .line 28
    iput-boolean v2, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->I0:Z

    .line 29
    :cond_2
    iget-object v2, p0, Lׅ/tn1;->i0:[Ljava/lang/CharSequence;

    if-eqz v2, :cond_4

    const/16 v3, 0x8

    .line 30
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->M0:I

    const/16 v3, 0x9

    .line 31
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->N0:I

    const/16 v3, 0xa

    .line 32
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    if-eqz v3, :cond_3

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7, v3}, Landroid/content/res/Resources;->getIntArray(I)[I

    move-result-object v3

    if-eqz v3, :cond_3

    .line 34
    array-length v7, v3

    array-length v8, v2

    if-lt v7, v8, :cond_3

    .line 35
    iput-object v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->O0:[I

    :cond_3
    const/16 v3, 0x10

    .line 36
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Y0:I

    :cond_4
    const/16 v3, 0x1e

    .line 37
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->W0:I

    if-lez v3, :cond_5

    const/16 v3, 0x12

    .line 38
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->X0:I

    const/16 v3, 0x13

    .line 39
    invoke-virtual {v1, v3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    .line 40
    iput v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Z0:I

    :cond_5
    const/16 v3, 0x11

    .line 41
    invoke-virtual {v1, v3, v12}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    iput-boolean v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->U0:Z

    if-eqz v3, :cond_7

    const/16 v3, 0xf

    .line 42
    invoke-virtual {v1, v3}, Landroid/content/res/TypedArray;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object v3

    if-eqz v3, :cond_7

    .line 43
    array-length v7, v3

    if-eqz v2, :cond_6

    array-length v2, v2

    goto :goto_0

    :cond_6
    const/4 v2, 0x0

    :goto_0
    if-lt v7, v2, :cond_7

    .line 44
    iput-object v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->V0:[Ljava/lang/CharSequence;

    :cond_7
    const/4 v2, 0x5

    .line 45
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    const/4 v13, 0x0

    if-eq v2, v0, :cond_9

    .line 46
    new-instance v2, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    const/16 v10, 0x40

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v7, p0

    move-object v3, p1

    invoke-direct/range {v2 .. v11}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 47
    iput-object v2, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->z0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    const/high16 p1, 0x3f800000    # 1.0f

    .line 48
    invoke-virtual {v1, v12, p1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    cmpg-float p1, v2, p1

    if-nez p1, :cond_8

    goto :goto_1

    .line 49
    :cond_8
    new-instance v13, Lׅ/i4;

    invoke-direct {v13, p0, v2}, Lׅ/i4;-><init>(Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;F)V

    .line 50
    :goto_1
    iput-object v13, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->A0:Lׅ/i4;

    goto :goto_2

    .line 51
    :cond_9
    iput-object v13, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->z0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 52
    iput-object v13, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->A0:Lׅ/i4;

    :goto_2
    const/16 p1, 0xe

    .line 53
    invoke-virtual {v1, p1, v12}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Q0:Z

    if-eqz p1, :cond_a

    const/16 p1, 0xc

    .line 54
    invoke-virtual {v1, p1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->S0:I

    const/16 p1, 0xd

    .line 55
    invoke-virtual {v1, p1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->T0:I

    :cond_a
    const/16 p1, 0x14

    .line 56
    invoke-virtual {v1, p1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->a1:Ljava/lang/String;

    if-eqz p1, :cond_c

    .line 57
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_b

    goto :goto_3

    :cond_b
    const/16 p1, 0x18

    .line 58
    invoke-virtual {v1, p1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->b1:I

    const/16 p1, 0x17

    .line 59
    invoke-virtual {v1, p1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->c1:I

    const/16 p1, 0x1a

    .line 60
    invoke-virtual {v1, p1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->d1:I

    const/16 p1, 0x15

    .line 61
    invoke-virtual {v1, p1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->e1:I

    const/16 p1, 0x16

    .line 62
    invoke-virtual {v1, p1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->f1:I

    const/16 p1, 0x1c

    .line 63
    invoke-virtual {v1, p1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->g1:Ljava/lang/String;

    :cond_c
    :goto_3
    const/16 p1, 0x1d

    .line 64
    iget v0, p0, Lׅ/tn1;->m0:I

    .line 65
    invoke-virtual {v1, p1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->h1:I

    const/16 p1, 0x19

    .line 66
    iget v0, p0, Lׅ/tn1;->n0:I

    .line 67
    invoke-virtual {v1, p1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    .line 68
    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->i1:I

    const/16 p1, 0x1b

    .line 69
    invoke-virtual {v1, p1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->j1:I

    .line 70
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 71
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final G1(Landroid/view/View;Ljava/lang/Object;)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p2}, Lׅ/tn1;->G1(Landroid/view/View;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->l1:Z

    .line 7
    .line 8
    const/4 v8, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    iget-object v1, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->a1:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :cond_0
    const/4 v9, 0x1

    .line 24
    iput-boolean v9, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->l1:Z

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    new-instance v2, Lcom/maxmpz/widget/base/NonOverlappingView;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    iget v3, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->j1:I

    .line 34
    .line 35
    invoke-direct {v2, v10, v1, v8, v3}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 36
    .line 37
    .line 38
    const/16 v11, 0x8

    .line 39
    .line 40
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 45
    .line 46
    .line 47
    new-instance v4, Lׅ/f30;

    .line 48
    .line 49
    invoke-direct {v4, v10, v1, v8, v3}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v2, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 53
    .line 54
    .line 55
    new-instance v12, Lׅ/f30;

    .line 56
    .line 57
    invoke-direct {v12, v10, v1, v8, v3}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 58
    .line 59
    .line 60
    new-instance v1, Lׅ/nm1;

    .line 61
    .line 62
    iget v6, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->j1:I

    .line 63
    .line 64
    const/4 v7, 0x0

    .line 65
    const/4 v3, -0x1

    .line 66
    const/4 v4, 0x0

    .line 67
    const/4 v5, 0x0

    .line 68
    move-object/from16 v27, v1

    .line 69
    .line 70
    move-object v1, v0

    .line 71
    move-object/from16 v0, v27

    .line 72
    .line 73
    invoke-direct/range {v0 .. v7}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 74
    .line 75
    .line 76
    move-object/from16 v16, v12

    .line 77
    .line 78
    move-object v12, v0

    .line 79
    move-object v0, v1

    .line 80
    invoke-virtual {v12, v8}, Lׅ/nm1;->А(I)V

    .line 81
    .line 82
    .line 83
    iget v1, v12, Lׅ/nm1;->A:I

    .line 84
    .line 85
    const/high16 v3, 0x8000000

    .line 86
    .line 87
    or-int/2addr v1, v3

    .line 88
    iput v1, v12, Lׅ/nm1;->A:I

    .line 89
    .line 90
    const/16 v18, 0x0

    .line 91
    .line 92
    iget v1, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->j1:I

    .line 93
    .line 94
    iget v13, v0, Lcom/maxmpz/widget/base/В;->F:I

    .line 95
    .line 96
    const/4 v14, 0x0

    .line 97
    const/4 v15, 0x0

    .line 98
    const/16 v17, 0x0

    .line 99
    .line 100
    move/from16 v19, v1

    .line 101
    .line 102
    invoke-static/range {v12 .. v19}, Lׅ/rm1;->А(Lׅ/nm1;IIZLandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 103
    .line 104
    .line 105
    new-instance v1, Lׅ/nm1;

    .line 106
    .line 107
    invoke-direct {v1, v2}, Lׅ/nm1;-><init>(Landroid/view/View;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v11}, Lׅ/nm1;->А(I)V

    .line 111
    .line 112
    .line 113
    iget v2, v1, Lׅ/nm1;->A:I

    .line 114
    .line 115
    or-int/2addr v2, v3

    .line 116
    iput v2, v1, Lׅ/nm1;->A:I

    .line 117
    .line 118
    const/16 v25, 0x0

    .line 119
    .line 120
    const/16 v26, 0x0

    .line 121
    .line 122
    iget v2, v0, Lcom/maxmpz/widget/base/В;->E:I

    .line 123
    .line 124
    const/16 v21, 0x0

    .line 125
    .line 126
    const/16 v22, 0x0

    .line 127
    .line 128
    const/16 v23, 0x0

    .line 129
    .line 130
    const/16 v24, 0x0

    .line 131
    .line 132
    move-object/from16 v19, v1

    .line 133
    .line 134
    move/from16 v20, v2

    .line 135
    .line 136
    invoke-static/range {v19 .. v26}, Lׅ/rm1;->А(Lׅ/nm1;IIZLandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 137
    .line 138
    .line 139
    iget-object v3, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->a1:Ljava/lang/String;

    .line 140
    .line 141
    iget v4, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->b1:I

    .line 142
    .line 143
    iget v6, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->i1:I

    .line 144
    .line 145
    const/4 v7, -0x1

    .line 146
    const/4 v2, -0x1

    .line 147
    iget v5, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->h1:I

    .line 148
    .line 149
    move-object v1, v10

    .line 150
    invoke-virtual/range {v0 .. v7}, Lׅ/tn1;->J1(Landroid/content/Context;ILjava/lang/CharSequence;IIII)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    move-object v2, v1

    .line 155
    check-cast v2, Lׅ/ji;

    .line 156
    .line 157
    invoke-interface {v2}, Lׅ/ji;->w0()V

    .line 158
    .line 159
    .line 160
    move-object v2, v1

    .line 161
    check-cast v2, Lׅ/hi;

    .line 162
    .line 163
    invoke-interface {v2}, Lׅ/hi;->s()Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    iget v3, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->c1:I

    .line 168
    .line 169
    iget v4, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->d1:I

    .line 170
    .line 171
    iget-object v5, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->g1:Ljava/lang/String;

    .line 172
    .line 173
    iput v3, v2, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 174
    .line 175
    iput v4, v2, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 176
    .line 177
    iget v3, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->e1:I

    .line 178
    .line 179
    iput v3, v2, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 180
    .line 181
    iget v3, v0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->f1:I

    .line 182
    .line 183
    iput v3, v2, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    .line 184
    .line 185
    iput-object v5, v2, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 186
    .line 187
    iput v8, v2, Lcom/maxmpz/widget/base/BusActionBehavior;->O:I

    .line 188
    .line 189
    iput v8, v2, Lcom/maxmpz/widget/base/BusActionBehavior;->о:I

    .line 190
    .line 191
    invoke-virtual {v1, v9}, Landroid/view/View;->setClickable(Z)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v1, v9}, Landroid/view/View;->setFocusable(Z)V

    .line 195
    .line 196
    .line 197
    :cond_1
    :goto_0
    const v1, 0x7f0d013d

    .line 198
    .line 199
    .line 200
    move-object/from16 v2, p1

    .line 201
    .line 202
    invoke-virtual {v2, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    check-cast v1, Lׅ/nm1;

    .line 207
    .line 208
    if-eqz v1, :cond_4

    .line 209
    .line 210
    iget-object v1, v1, Lׅ/nm1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 211
    .line 212
    check-cast v1, Lׅ/f30;

    .line 213
    .line 214
    if-eqz v1, :cond_4

    .line 215
    .line 216
    iget v3, v1, Lׅ/f30;->х:I

    .line 217
    .line 218
    if-nez v3, :cond_4

    .line 219
    .line 220
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    const-string v4, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayout"

    .line 225
    .line 226
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    check-cast v3, Lcom/maxmpz/widget/base/FastLayout;

    .line 230
    .line 231
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    const-string v5, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayoutParams"

    .line 236
    .line 237
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    check-cast v4, Lׅ/f30;

    .line 241
    .line 242
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 243
    .line 244
    .line 245
    move-result v5

    .line 246
    iget v6, v4, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 247
    .line 248
    sub-int/2addr v5, v6

    .line 249
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 250
    .line 251
    .line 252
    move-result v6

    .line 253
    sub-int/2addr v5, v6

    .line 254
    iput v5, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 255
    .line 256
    iput v8, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 257
    .line 258
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    iget v5, v1, Lׅ/f30;->р:I

    .line 263
    .line 264
    if-le v5, v2, :cond_2

    .line 265
    .line 266
    iput v5, v1, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 267
    .line 268
    goto :goto_1

    .line 269
    :cond_2
    iput v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 270
    .line 271
    :goto_1
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 272
    .line 273
    iget v5, v4, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 274
    .line 275
    add-int/2addr v2, v5

    .line 276
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    if-le v2, v3, :cond_3

    .line 281
    .line 282
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 283
    .line 284
    sub-int/2addr v3, v2

    .line 285
    iput v3, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 286
    .line 287
    return-void

    .line 288
    :cond_3
    iget v2, v4, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 289
    .line 290
    iput v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 291
    .line 292
    :cond_4
    return-void
.end method

.method public final I()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->N0:I

    .line 2
    .line 3
    return v0
.end method

.method public final K0(ZZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->A0:Lׅ/i4;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget v1, v0, Lׅ/i4;->B:F

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/i4;->В:Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;

    .line 8
    .line 9
    const/high16 v3, 0x3f800000    # 1.0f

    .line 10
    .line 11
    if-eqz p2, :cond_2

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p2, 0x0

    .line 16
    invoke-virtual {v2, p2}, Landroid/view/View;->setPressed(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    if-eqz p1, :cond_1

    .line 20
    .line 21
    const/high16 v1, 0x3f800000    # 1.0f

    .line 22
    .line 23
    :cond_1
    invoke-virtual {v0, v1}, Lׅ/i4;->B(F)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    if-eqz p1, :cond_3

    .line 28
    .line 29
    const/high16 v1, 0x3f800000    # 1.0f

    .line 30
    .line 31
    :cond_3
    iput v1, v0, Lׅ/i4;->А:F

    .line 32
    .line 33
    iget p2, v0, Lׅ/i4;->A:F

    .line 34
    .line 35
    invoke-virtual {v0, p2}, Lׅ/i4;->В(F)V

    .line 36
    .line 37
    .line 38
    :goto_0
    invoke-super {v2, p1}, Lׅ/tn1;->setEnabled(Z)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_4
    invoke-super {p0, p1}, Lׅ/tn1;->setEnabled(Z)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final K1(Landroid/view/View;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/ji;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lׅ/ji;

    .line 6
    .line 7
    invoke-interface {p1}, Lׅ/ji;->j0()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lׅ/ji;->n0()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    const/high16 p1, -0x80000000

    .line 19
    .line 20
    return p1
.end method

.method public final O1(Landroid/content/Context;II)Landroid/view/View;
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->U0:Z

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->X0:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    new-instance v0, Lׅ/gx;

    .line 10
    .line 11
    iget v4, p0, Lׅ/tn1;->m0:I

    .line 12
    .line 13
    if-ne p3, v4, :cond_0

    .line 14
    .line 15
    iget-object v4, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->k1:Landroid/content/res/TypedArray;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v4, v3

    .line 19
    :goto_0
    invoke-direct {v0, p3, p1, v4}, Lׅ/gx;-><init>(ILandroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 20
    .line 21
    .line 22
    if-ltz p2, :cond_2

    .line 23
    .line 24
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->O0:[I

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    aget p1, p1, p2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move p1, p2

    .line 32
    :goto_1
    invoke-virtual {v0}, Lׅ/gx;->s()Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    iget v4, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->N0:I

    .line 37
    .line 38
    iget v5, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->M0:I

    .line 39
    .line 40
    iget v6, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->W0:I

    .line 41
    .line 42
    iput v4, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 43
    .line 44
    iput v5, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 45
    .line 46
    iput p1, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 47
    .line 48
    iput v2, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    .line 49
    .line 50
    iput-object v3, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 51
    .line 52
    iput v6, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->O:I

    .line 53
    .line 54
    iput v1, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->о:I

    .line 55
    .line 56
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->V0:[Ljava/lang/CharSequence;

    .line 57
    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    array-length p3, p1

    .line 61
    if-ge p2, p3, :cond_2

    .line 62
    .line 63
    aget-object p1, p1, p2

    .line 64
    .line 65
    iget-object p2, v0, Lׅ/gx;->E:Lcom/maxmpz/widget/base/FastTextView;

    .line 66
    .line 67
    if-eqz p2, :cond_2

    .line 68
    .line 69
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    return-object v0

    .line 73
    :cond_3
    new-instance v4, Lׅ/j51;

    .line 74
    .line 75
    const/4 v7, 0x0

    .line 76
    const/4 v9, 0x0

    .line 77
    const/4 v6, 0x0

    .line 78
    move-object v5, p1

    .line 79
    move v8, p3

    .line 80
    invoke-direct/range {v4 .. v9}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V

    .line 81
    .line 82
    .line 83
    const/4 p1, 0x1

    .line 84
    iput-boolean p1, v4, Lׅ/j51;->G0:Z

    .line 85
    .line 86
    const/4 p1, -0x1

    .line 87
    iput p1, v4, Lׅ/j51;->H0:I

    .line 88
    .line 89
    if-ltz p2, :cond_5

    .line 90
    .line 91
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->O0:[I

    .line 92
    .line 93
    if-eqz p1, :cond_4

    .line 94
    .line 95
    aget p2, p1, p2

    .line 96
    .line 97
    :cond_4
    invoke-virtual {v4}, Lcom/maxmpz/widget/base/BusActionButton;->s()Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget p3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->N0:I

    .line 102
    .line 103
    iget v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->M0:I

    .line 104
    .line 105
    iget v5, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->W0:I

    .line 106
    .line 107
    iput p3, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 108
    .line 109
    iput v0, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 110
    .line 111
    iput p2, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 112
    .line 113
    iput v2, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    .line 114
    .line 115
    iput-object v3, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 116
    .line 117
    iput v5, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->O:I

    .line 118
    .line 119
    iput v1, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->о:I

    .line 120
    .line 121
    :cond_5
    return-object v4
.end method

.method public final P1(Landroid/view/View;ZZZZ)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lׅ/ji;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lׅ/ji;

    .line 7
    .line 8
    invoke-interface {v0}, Lׅ/hi;->s()Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v0, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 13
    .line 14
    iget v1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->R0:I

    .line 15
    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    iput v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->R0:I

    .line 19
    .line 20
    :cond_0
    invoke-super/range {p0 .. p5}, Lׅ/tn1;->P1(Landroid/view/View;ZZZZ)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public final R1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final S(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->D0:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_3

    .line 4
    .line 5
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->E0:Lcom/maxmpz/widget/StateBus;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->F0:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 12
    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->z0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B()V

    .line 23
    .line 24
    .line 25
    :cond_1
    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->D0:I

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->S(I)V

    .line 30
    .line 31
    .line 32
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Z1()V

    .line 39
    .line 40
    .line 41
    :cond_3
    return-void
.end method

.method public final S0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->N0:I

    .line 2
    .line 3
    return-void
.end method

.method public final S1()Landroid/view/View;
    .locals 13

    .line 1
    invoke-super {p0}, Lׅ/tn1;->S1()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lׅ/hi;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Lׅ/hi;

    .line 11
    .line 12
    invoke-interface {v1}, Lׅ/hi;->s()Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-boolean v6, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->H0:Z

    .line 17
    .line 18
    iget v7, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->K0:I

    .line 19
    .line 20
    iget-boolean v8, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->I0:Z

    .line 21
    .line 22
    iget-object v9, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->L0:Ljava/lang/String;

    .line 23
    .line 24
    iget v10, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Y0:I

    .line 25
    .line 26
    iget v11, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->W0:I

    .line 27
    .line 28
    iget v12, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Z0:I

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    iget-boolean v4, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->G0:Z

    .line 32
    .line 33
    iget v5, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->J0:I

    .line 34
    .line 35
    invoke-virtual/range {v2 .. v12}, Lcom/maxmpz/widget/base/BusActionBehavior;->В(ZZIZIZLjava/lang/Object;III)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    return-object v0
.end method

.method public final T1(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-eq p2, v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p1, Lׅ/ji;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lׅ/ji;

    .line 10
    .line 11
    invoke-interface {p1}, Lׅ/ji;->j0()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p1, p2}, Lׅ/ji;->E(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    const-string p1, "bad index="

    .line 22
    .line 23
    invoke-static {p2, p1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p2
.end method

.method public final V1(Landroid/view/View;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/ji;

    .line 2
    .line 3
    return p1
.end method

.method public final W1()F
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->getAlpha()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final X1(I)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/tn1;->i0:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->O0:[I

    .line 4
    .line 5
    if-nez v1, :cond_2

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-ltz p1, :cond_0

    .line 10
    .line 11
    array-length v0, v0

    .line 12
    if-ge p1, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    move-object v5, p0

    .line 17
    goto :goto_4

    .line 18
    :cond_2
    :goto_0
    iget v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->R0:I

    .line 19
    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->O0:[I

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v2, -0x1

    .line 29
    if-nez v0, :cond_3

    .line 30
    .line 31
    move v4, p1

    .line 32
    goto :goto_2

    .line 33
    :cond_3
    array-length v3, v0

    .line 34
    const/4 v4, 0x0

    .line 35
    :goto_1
    if-ge v4, v3, :cond_5

    .line 36
    .line 37
    aget v5, v0, v4

    .line 38
    .line 39
    if-ne v5, p1, :cond_4

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_5
    const/4 v4, -0x1

    .line 46
    :goto_2
    if-eq v4, v2, :cond_7

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    if-nez v4, :cond_6

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    :cond_6
    const/4 v2, 0x0

    .line 53
    invoke-virtual {p0, v2, v4}, Lׅ/tn1;->L1([II)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    if-eqz v6, :cond_7

    .line 58
    .line 59
    const/4 v9, 0x0

    .line 60
    xor-int/lit8 v10, v1, 0x1

    .line 61
    .line 62
    const/4 v7, 0x0

    .line 63
    const/4 v8, 0x0

    .line 64
    move-object v5, p0

    .line 65
    invoke-virtual/range {v5 .. v10}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->P1(Landroid/view/View;ZZZZ)Z

    .line 66
    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_7
    move-object v5, p0

    .line 70
    :goto_3
    iput p1, v5, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->R0:I

    .line 71
    .line 72
    :goto_4
    return-void
.end method

.method public final Y1(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setAlpha(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final Z1()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->D0:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    sget-object v2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 5
    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->D0:I

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->E0:Lcom/maxmpz/widget/StateBus;

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->F0:Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    if-eq v0, v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->z0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->В()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void

    .line 39
    :cond_2
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->E0:Lcom/maxmpz/widget/StateBus;

    .line 42
    .line 43
    iput-object v2, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->F0:Lcom/maxmpz/widget/MsgBus;

    .line 44
    .line 45
    return-void
.end method

.method public final getAlpha()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->A0:Lׅ/i4;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/i4;->A:F

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->getAlpha()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->D0:I

    .line 2
    .line 3
    return v0
.end method

.method public final o0(Ljava/lang/Class;)Lׅ/jg;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->z0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Lׅ/tn1;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->U0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget v1, p0, Lׅ/tn1;->m0:I

    .line 17
    .line 18
    sget-object v2, Lׅ/m91;->f:[I

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual {v0, v3, v2, v4, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->k1:Landroid/content/res/TypedArray;

    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Z1()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->E0:Lcom/maxmpz/widget/StateBus;

    .line 32
    .line 33
    iget v1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->C0:I

    .line 34
    .line 35
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->X1(I)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->B0:I

    .line 2
    .line 3
    if-ne p2, p1, :cond_1

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->P0:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->E0:Lcom/maxmpz/widget/StateBus;

    .line 10
    .line 11
    iget p2, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->C0:I

    .line 12
    .line 13
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->X1(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->X1(I)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->E0:Lcom/maxmpz/widget/StateBus;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->F0:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 12
    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->z0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B()V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->k1:Landroid/content/res/TypedArray;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 30
    .line 31
    .line 32
    :cond_2
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->k1:Landroid/content/res/TypedArray;

    .line 34
    .line 35
    :cond_3
    invoke-super {p0}, Lcom/maxmpz/widget/base/В;->onDetachedFromWindow()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final performClick()Z
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Q0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->d0:Z

    .line 6
    .line 7
    if-nez v0, :cond_4

    .line 8
    .line 9
    iget v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 10
    .line 11
    if-nez v0, :cond_4

    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    iget v1, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->S0:I

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eq v1, v0, :cond_3

    .line 18
    .line 19
    iget v3, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->T0:I

    .line 20
    .line 21
    if-eq v3, v0, :cond_3

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v1, 0x0

    .line 38
    :goto_0
    if-ge v1, v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eqz v4, :cond_0

    .line 45
    .line 46
    invoke-virtual {p0, v4}, Lׅ/tn1;->M1(Landroid/view/View;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_0

    .line 51
    .line 52
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-nez v5, :cond_0

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const/4 v4, 0x0

    .line 63
    :goto_1
    instance-of v0, v4, Lׅ/ji;

    .line 64
    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    check-cast v4, Lׅ/ji;

    .line 68
    .line 69
    invoke-interface {v4}, Lׅ/hi;->s()Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget v0, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 74
    .line 75
    move v6, v0

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    const/4 v6, 0x0

    .line 78
    :goto_2
    const/4 v7, 0x0

    .line 79
    const/4 v8, 0x0

    .line 80
    iget v5, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->T0:I

    .line 81
    .line 82
    move-object v4, p0

    .line 83
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_3
    return v2

    .line 87
    :cond_4
    invoke-super {p0}, Lׅ/tn1;->performClick()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    return v0
.end method

.method public final setAlpha(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->A0:Lׅ/i4;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/i4;->В(F)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setAlpha(F)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final setEnabled(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->A0:Lׅ/i4;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/i4;->В:Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v2}, Landroid/view/View;->setPressed(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/high16 v2, 0x3f800000    # 1.0f

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget v2, v0, Lׅ/i4;->B:F

    .line 19
    .line 20
    :goto_0
    invoke-virtual {v0, v2}, Lׅ/i4;->B(F)V

    .line 21
    .line 22
    .line 23
    invoke-super {v1, p1}, Lׅ/tn1;->setEnabled(Z)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    invoke-super {p0, p1}, Lׅ/tn1;->setEnabled(Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
