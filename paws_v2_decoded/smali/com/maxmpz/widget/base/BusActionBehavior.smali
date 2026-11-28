.class public final Lcom/maxmpz/widget/base/BusActionBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Lׅ/tu0;


# instance fields
.field public A:I

.field public final B:Landroid/view/View;

.field public final C:Ljava/lang/String;

.field public H:I

.field public K:I

.field public O:I

.field public P:Ljava/lang/String;

.field public X:I

.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public d:Lcom/maxmpz/widget/PseudoAlertDialogAPI;

.field public final e:Lׅ/xb1;

.field public final f:Ljava/lang/String;

.field public g:Lcom/maxmpz/widget/StateBus;

.field public h:Z

.field public final i:Z

.field public final o:Z

.field public final p:I

.field public x:I

.field public y:I

.field public final О:Ljava/lang/String;

.field public Р:I

.field public final С:Ljava/lang/String;

.field public о:I

.field public р:I

.field public final с:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 9

    if-eqz p2, :cond_0

    const/4 v0, 0x1

    const/4 v8, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    const/4 v8, 0x0

    :goto_0
    const/4 v7, 0x1

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move v5, p4

    move-object v6, p5

    .line 44
    invoke-direct/range {v1 .. v8}, Lcom/maxmpz/widget/base/BusActionBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p5, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->B:Landroid/view/View;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 4
    iput v0, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->X:I

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->р:I

    .line 6
    iput v0, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->p:I

    const/4 v1, 0x0

    if-eqz p7, :cond_5

    .line 7
    sget-object p7, Lׅ/m91;->K:[I

    invoke-virtual {p1, p2, p7, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 8
    invoke-static {p1, v1, v0}, Lׅ/h0;->К(Landroid/content/res/TypedArray;II)I

    move-result p3

    .line 9
    iput p3, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    const/4 p3, 0x1

    .line 10
    invoke-static {p1, p3, v0}, Lׅ/h0;->К(Landroid/content/res/TypedArray;II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    const/4 p4, 0x3

    .line 11
    invoke-virtual {p0, p1, p4, p2, v1}, Lcom/maxmpz/widget/base/BusActionBehavior;->A(Landroid/content/res/TypedArray;ILandroid/util/AttributeSet;I)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    const/4 p4, 0x4

    .line 12
    invoke-virtual {p0, p1, p4, p2, v1}, Lcom/maxmpz/widget/base/BusActionBehavior;->A(Landroid/content/res/TypedArray;ILandroid/util/AttributeSet;I)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    const/4 p4, 0x5

    .line 13
    invoke-virtual {p1, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p4

    iput-object p4, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    const/4 p4, 0x2

    .line 14
    invoke-static {p1, p4, v0}, Lׅ/h0;->К(Landroid/content/res/TypedArray;II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->y:I

    if-eq p4, v0, :cond_0

    const/16 p4, 0xf

    .line 15
    iget p7, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 16
    invoke-static {p1, p4, p7}, Lׅ/h0;->К(Landroid/content/res/TypedArray;II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->X:I

    const/16 p4, 0xb

    .line 17
    invoke-static {p1, p4, v0}, Lׅ/h0;->К(Landroid/content/res/TypedArray;II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->K:I

    const/16 p4, 0x14

    .line 18
    invoke-virtual {p0, p1, p4, p2, v0}, Lcom/maxmpz/widget/base/BusActionBehavior;->A(Landroid/content/res/TypedArray;ILandroid/util/AttributeSet;I)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->р:I

    const/16 p4, 0x15

    .line 19
    invoke-virtual {p0, p1, p4, p2, v0}, Lcom/maxmpz/widget/base/BusActionBehavior;->A(Landroid/content/res/TypedArray;ILandroid/util/AttributeSet;I)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->p:I

    const/16 p2, 0x16

    .line 20
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->О:Ljava/lang/String;

    goto :goto_0

    .line 21
    :cond_0
    iput v0, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->K:I

    .line 22
    iput v0, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->X:I

    :goto_0
    const/4 p2, 0x6

    .line 23
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->C:Ljava/lang/String;

    if-eqz p2, :cond_1

    const/4 p2, 0x7

    .line 24
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->С:Ljava/lang/String;

    const/16 p2, 0x10

    .line 25
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->c:Ljava/lang/String;

    :cond_1
    const/16 p2, 0xd

    .line 26
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->a:Ljava/lang/String;

    if-eqz p2, :cond_2

    const/16 p2, 0xe

    .line 27
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->b:Ljava/lang/String;

    const/16 p2, 0x13

    .line 28
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->с:Ljava/lang/String;

    :cond_2
    const/16 p2, 0x8

    .line 29
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->O:I

    const/16 p2, 0x9

    .line 30
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    if-eq p2, v0, :cond_3

    goto :goto_1

    :cond_3
    const/4 p3, 0x0

    :goto_1
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->o:Z

    const/16 p2, 0xa

    .line 31
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    if-lez p2, :cond_4

    .line 32
    new-instance p3, Lׅ/xb1;

    invoke-direct {p3, p5, p2, p0}, Lׅ/xb1;-><init>(Landroid/view/View;ILcom/maxmpz/widget/base/BusActionBehavior;)V

    iput-object p3, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->e:Lׅ/xb1;

    :cond_4
    const/16 p2, 0xc

    .line 33
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->f:Ljava/lang/String;

    const/16 p2, 0x11

    .line 34
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->h:Z

    const/16 p2, 0x12

    .line 35
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->i:Z

    .line 36
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_2

    .line 37
    :cond_5
    iput-boolean v1, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->o:Z

    :goto_2
    if-eqz p6, :cond_7

    .line 38
    invoke-virtual {p5}, Landroid/view/View;->isClickable()Z

    move-result p1

    .line 39
    invoke-virtual {p5, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 40
    iget p2, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->y:I

    if-eq p2, v0, :cond_6

    .line 41
    invoke-virtual {p5, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    :cond_6
    if-nez p1, :cond_7

    .line 42
    invoke-virtual {p5, v1}, Landroid/view/View;->setClickable(Z)V

    .line 43
    invoke-virtual {p5, v1}, Landroid/view/View;->setFocusable(Z)V

    :cond_7
    return-void
.end method

.method public static synthetic B(Lcom/maxmpz/widget/base/BusActionBehavior;ZZI)Z
    .locals 11

    .line 1
    const/4 v9, 0x0

    .line 2
    const/4 v10, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    const/4 v8, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move v1, p1

    .line 10
    move v4, p2

    .line 11
    move v5, p3

    .line 12
    invoke-virtual/range {v0 .. v10}, Lcom/maxmpz/widget/base/BusActionBehavior;->В(ZZIZIZLjava/lang/Object;III)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method


# virtual methods
.method public final A(Landroid/content/res/TypedArray;ILandroid/util/AttributeSet;I)I
    .locals 4

    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    const/16 v1, 0x1c

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/16 v3, 0x1f

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    if-gt v0, v3, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    const/16 v1, 0x10

    .line 22
    .line 23
    if-lt v0, v1, :cond_1

    .line 24
    .line 25
    if-gt v0, v3, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    :cond_1
    const/4 v1, 0x5

    .line 33
    const/4 v2, 0x0

    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :cond_2
    const/4 v1, 0x4

    .line 46
    if-ne v0, v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    return p1

    .line 57
    :cond_3
    const/4 v1, 0x6

    .line 58
    if-ne v0, v1, :cond_4

    .line 59
    .line 60
    const/4 p3, 0x1

    .line 61
    invoke-virtual {p1, p2, p3, p3, v2}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    return p1

    .line 70
    :cond_4
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_6

    .line 75
    .line 76
    if-eqz p3, :cond_5

    .line 77
    .line 78
    invoke-interface {p3}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    goto :goto_0

    .line 83
    :cond_5
    const/4 p2, 0x0

    .line 84
    :goto_0
    new-instance p3, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string p4, "bad arg1 type="

    .line 87
    .line 88
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string p4, " parent="

    .line 95
    .line 96
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    iget-object p4, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->B:Landroid/view/View;

    .line 100
    .line 101
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string p4, " "

    .line 105
    .line 106
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    const-string p3, "BusActionBehavior"

    .line 117
    .line 118
    invoke-static {p3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    :cond_6
    return p1

    .line 122
    :cond_7
    return p4
.end method

.method public final I()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 2
    .line 3
    return v0
.end method

.method public final S0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 2
    .line 3
    return-void
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p0, p1, p1, p1}, Lcom/maxmpz/widget/base/BusActionBehavior;->B(Lcom/maxmpz/widget/base/BusActionBehavior;ZZI)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/maxmpz/widget/base/BusActionBehavior;->e:Lׅ/xb1;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Lׅ/xb1;->onLongClick(Landroid/view/View;)Z

    .line 7
    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    invoke-static {p0, v0, p1, p1}, Lcom/maxmpz/widget/base/BusActionBehavior;->B(Lcom/maxmpz/widget/base/BusActionBehavior;ZZI)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public final А(IIZIZIZLjava/lang/Object;ZIIIZ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->B:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object v4, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->f:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v4, :cond_1

    .line 14
    .line 15
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {v2, v4}, Lׅ/pl2;->P(Landroid/view/View;Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    invoke-static {v3, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v4, "BusActionBehavior"

    .line 30
    .line 31
    if-eqz v2, :cond_13

    .line 32
    .line 33
    new-instance v5, Lkotlin/jvm/internal/Ref$IntRef;

    .line 34
    .line 35
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    const/4 v6, -0x1

    .line 39
    if-eqz p13, :cond_2

    .line 40
    .line 41
    iget v7, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->р:I

    .line 42
    .line 43
    if-eq v7, v6, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    iget v7, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 47
    .line 48
    :goto_1
    iput v7, v5, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 49
    .line 50
    new-instance v7, Lkotlin/jvm/internal/Ref$IntRef;

    .line 51
    .line 52
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    if-eqz p13, :cond_3

    .line 56
    .line 57
    iget v8, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->p:I

    .line 58
    .line 59
    if-eq v8, v6, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    iget v8, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    .line 63
    .line 64
    :goto_2
    iput v8, v7, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 65
    .line 66
    new-instance v8, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 67
    .line 68
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 69
    .line 70
    .line 71
    if-eqz p13, :cond_4

    .line 72
    .line 73
    iget-object v9, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->О:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v9, :cond_4

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    iget-object v9, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 79
    .line 80
    :goto_3
    iput-object v9, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 81
    .line 82
    iget-object v9, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->B:Landroid/view/View;

    .line 83
    .line 84
    instance-of v10, v9, Landroid/widget/Checkable;

    .line 85
    .line 86
    if-eqz v10, :cond_6

    .line 87
    .line 88
    iget v10, v5, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 89
    .line 90
    if-ne v10, v6, :cond_5

    .line 91
    .line 92
    move-object v10, v9

    .line 93
    check-cast v10, Landroid/widget/Checkable;

    .line 94
    .line 95
    invoke-interface {v10}, Landroid/widget/Checkable;->isChecked()Z

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    iput v10, v5, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 100
    .line 101
    :cond_5
    iget v10, v7, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 102
    .line 103
    if-ne v10, v6, :cond_6

    .line 104
    .line 105
    move-object v10, v9

    .line 106
    check-cast v10, Landroid/widget/Checkable;

    .line 107
    .line 108
    invoke-interface {v10}, Landroid/widget/Checkable;->isChecked()Z

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    iput v10, v7, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 113
    .line 114
    :cond_6
    if-eqz p3, :cond_7

    .line 115
    .line 116
    move/from16 v10, p4

    .line 117
    .line 118
    iput v10, v5, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 119
    .line 120
    :cond_7
    if-eqz p5, :cond_8

    .line 121
    .line 122
    move/from16 v10, p6

    .line 123
    .line 124
    iput v10, v7, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 125
    .line 126
    :cond_8
    if-eqz p7, :cond_9

    .line 127
    .line 128
    move-object/from16 v10, p8

    .line 129
    .line 130
    iput-object v10, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 131
    .line 132
    :cond_9
    if-eqz p9, :cond_a

    .line 133
    .line 134
    const/4 v10, 0x0

    .line 135
    invoke-virtual {v9, v10}, Landroid/view/View;->setEnabled(Z)V

    .line 136
    .line 137
    .line 138
    :cond_a
    if-eqz p10, :cond_b

    .line 139
    .line 140
    move/from16 v10, p10

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_b
    move/from16 v10, p2

    .line 144
    .line 145
    :goto_4
    if-eqz p12, :cond_c

    .line 146
    .line 147
    move/from16 v11, p12

    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_c
    iget v11, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->о:I

    .line 151
    .line 152
    :goto_5
    if-lez p11, :cond_d

    .line 153
    .line 154
    move/from16 v12, p11

    .line 155
    .line 156
    goto :goto_6

    .line 157
    :cond_d
    iget v12, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->O:I

    .line 158
    .line 159
    :goto_6
    if-eqz v10, :cond_e

    .line 160
    .line 161
    if-eq v10, v6, :cond_e

    .line 162
    .line 163
    if-lez v12, :cond_f

    .line 164
    .line 165
    if-eqz v11, :cond_e

    .line 166
    .line 167
    if-eq v11, v6, :cond_e

    .line 168
    .line 169
    goto :goto_7

    .line 170
    :cond_e
    move-object v0, v2

    .line 171
    goto :goto_8

    .line 172
    :cond_f
    :goto_7
    iget v13, v5, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 173
    .line 174
    iget v14, v7, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 175
    .line 176
    iget-object v15, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 177
    .line 178
    move-object/from16 p3, v0

    .line 179
    .line 180
    move-object/from16 p2, v2

    .line 181
    .line 182
    move/from16 p4, v10

    .line 183
    .line 184
    move/from16 p5, v13

    .line 185
    .line 186
    move/from16 p6, v14

    .line 187
    .line 188
    move-object/from16 p7, v15

    .line 189
    .line 190
    invoke-interface/range {p2 .. p7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    move-object/from16 v0, p2

    .line 194
    .line 195
    :goto_8
    if-lez v12, :cond_12

    .line 196
    .line 197
    if-eqz v11, :cond_10

    .line 198
    .line 199
    if-eq v11, v6, :cond_10

    .line 200
    .line 201
    move v10, v11

    .line 202
    :cond_10
    if-eqz v10, :cond_11

    .line 203
    .line 204
    if-eq v10, v6, :cond_11

    .line 205
    .line 206
    new-instance v2, Lׅ/fi;

    .line 207
    .line 208
    move-object/from16 p12, p0

    .line 209
    .line 210
    move-object/from16 p11, v0

    .line 211
    .line 212
    move/from16 p10, v1

    .line 213
    .line 214
    move-object/from16 p2, v2

    .line 215
    .line 216
    move-object/from16 p9, v3

    .line 217
    .line 218
    move-object/from16 p6, v5

    .line 219
    .line 220
    move-object/from16 p7, v7

    .line 221
    .line 222
    move-object/from16 p8, v8

    .line 223
    .line 224
    move-object/from16 p4, v9

    .line 225
    .line 226
    move/from16 p5, v10

    .line 227
    .line 228
    move/from16 p3, v12

    .line 229
    .line 230
    invoke-direct/range {p2 .. p12}, Lׅ/fi;-><init>(ILandroid/view/View;ILkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$ObjectRef;Landroid/content/Context;ILcom/maxmpz/widget/MsgBus;Lcom/maxmpz/widget/base/BusActionBehavior;)V

    .line 231
    .line 232
    .line 233
    move-object/from16 v1, p2

    .line 234
    .line 235
    move-object/from16 v2, p4

    .line 236
    .line 237
    move-object/from16 v0, p12

    .line 238
    .line 239
    int-to-long v3, v12

    .line 240
    invoke-virtual {v2, v1, v3, v4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 241
    .line 242
    .line 243
    return-void

    .line 244
    :cond_11
    move-object/from16 v0, p0

    .line 245
    .line 246
    new-instance v1, Ljava/lang/StringBuilder;

    .line 247
    .line 248
    const-string v2, "FAIL cmd me="

    .line 249
    .line 250
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 261
    .line 262
    .line 263
    return-void

    .line 264
    :cond_12
    move-object/from16 v0, p0

    .line 265
    .line 266
    return-void

    .line 267
    :cond_13
    move-object v2, v3

    .line 268
    invoke-static {v2, v1}, Lׅ/h0;->O(Landroid/content/Context;I)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    const-string v2, "doAction no such bus="

    .line 273
    .line 274
    invoke-static {v2, v1, v4}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    return-void
.end method

.method public final В(ZZIZIZLjava/lang/Object;III)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->B:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->g:Lcom/maxmpz/widget/StateBus;

    .line 10
    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    const v3, 0x7f0d015d

    .line 14
    .line 15
    .line 16
    invoke-static {v2, v3}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iput-object v3, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->g:Lcom/maxmpz/widget/StateBus;

    .line 21
    .line 22
    :cond_0
    const/4 v4, 0x0

    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const v5, 0x7f0d03d2

    .line 28
    .line 29
    .line 30
    invoke-interface {v3, v5}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    :goto_0
    if-eqz v3, :cond_2

    .line 35
    .line 36
    return v4

    .line 37
    :cond_2
    if-eqz p1, :cond_3

    .line 38
    .line 39
    iget v3, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->X:I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_3
    iget v3, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 43
    .line 44
    :goto_1
    const/4 v5, -0x1

    .line 45
    if-nez v3, :cond_5

    .line 46
    .line 47
    const-class v6, Lׅ/c2;

    .line 48
    .line 49
    invoke-static {v1, v6}, Lcom/maxmpz/utils/AUtils;->p(Landroid/view/View;Ljava/lang/Class;)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    check-cast v6, Lׅ/c2;

    .line 54
    .line 55
    if-eqz v6, :cond_5

    .line 56
    .line 57
    check-cast v6, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 58
    .line 59
    iget-object v3, v6, Lׅ/be;->i0:Lׅ/ae;

    .line 60
    .line 61
    if-eqz v3, :cond_4

    .line 62
    .line 63
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    const/4 v3, -0x1

    .line 69
    :cond_5
    :goto_2
    if-eqz p1, :cond_6

    .line 70
    .line 71
    iget v6, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->y:I

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_6
    iget v6, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 75
    .line 76
    :goto_3
    if-lez v6, :cond_13

    .line 77
    .line 78
    if-eq v3, v5, :cond_7

    .line 79
    .line 80
    if-eqz v3, :cond_7

    .line 81
    .line 82
    const/4 v7, 0x1

    .line 83
    goto :goto_4

    .line 84
    :cond_7
    const/4 v7, 0x0

    .line 85
    :goto_4
    if-eqz v7, :cond_13

    .line 86
    .line 87
    if-eqz p1, :cond_9

    .line 88
    .line 89
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->i:Z

    .line 90
    .line 91
    if-eqz v1, :cond_8

    .line 92
    .line 93
    iget v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->K:I

    .line 94
    .line 95
    if-ne v1, v5, :cond_8

    .line 96
    .line 97
    const/4 v9, 0x1

    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/4 v9, 0x0

    .line 100
    goto :goto_5

    .line 101
    :cond_9
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->h:Z

    .line 102
    .line 103
    move v9, v1

    .line 104
    :goto_5
    iget-object v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->C:Ljava/lang/String;

    .line 105
    .line 106
    if-eqz v1, :cond_12

    .line 107
    .line 108
    iget-object v5, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->d:Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 109
    .line 110
    if-nez v5, :cond_12

    .line 111
    .line 112
    invoke-static {v2}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    instance-of v7, v5, Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;

    .line 117
    .line 118
    if-eqz v7, :cond_11

    .line 119
    .line 120
    if-eqz p1, :cond_a

    .line 121
    .line 122
    iget-object v7, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->b:Ljava/lang/String;

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_a
    iget-object v7, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->С:Ljava/lang/String;

    .line 126
    .line 127
    :goto_6
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->А(Ljava/lang/CharSequence;)Z

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    if-eqz v8, :cond_b

    .line 132
    .line 133
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    const/4 v8, 0x0

    .line 138
    invoke-static {v2, v7, v4, v8, v8}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    :cond_b
    if-eqz p1, :cond_c

    .line 143
    .line 144
    iget-object v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->a:Ljava/lang/String;

    .line 145
    .line 146
    :cond_c
    if-eqz p1, :cond_d

    .line 147
    .line 148
    iget-object v8, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->с:Ljava/lang/String;

    .line 149
    .line 150
    goto :goto_7

    .line 151
    :cond_d
    iget-object v8, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->c:Ljava/lang/String;

    .line 152
    .line 153
    :goto_7
    if-eqz v8, :cond_e

    .line 154
    .line 155
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result v10

    .line 159
    if-nez v10, :cond_f

    .line 160
    .line 161
    :cond_e
    const/4 v4, 0x1

    .line 162
    :cond_f
    if-eqz v4, :cond_10

    .line 163
    .line 164
    const v4, 0x104000a

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v8

    .line 171
    :cond_10
    check-cast v5, Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;

    .line 172
    .line 173
    invoke-interface {v5}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;->getAlertDialogBuilder()Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-interface {v2, v1}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-interface {v1, v7}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    new-instance v0, Lׅ/gi;

    .line 186
    .line 187
    move/from16 v14, p1

    .line 188
    .line 189
    move/from16 v4, p2

    .line 190
    .line 191
    move/from16 v5, p3

    .line 192
    .line 193
    move/from16 v7, p5

    .line 194
    .line 195
    move/from16 v11, p8

    .line 196
    .line 197
    move/from16 v12, p9

    .line 198
    .line 199
    move/from16 v13, p10

    .line 200
    .line 201
    move-object/from16 v16, v1

    .line 202
    .line 203
    move v2, v3

    .line 204
    move v3, v6

    .line 205
    move-object v15, v8

    .line 206
    move v10, v9

    .line 207
    move-object/from16 v1, p0

    .line 208
    .line 209
    move/from16 v6, p4

    .line 210
    .line 211
    move/from16 v8, p6

    .line 212
    .line 213
    move-object/from16 v9, p7

    .line 214
    .line 215
    invoke-direct/range {v0 .. v14}, Lׅ/gi;-><init>(Lcom/maxmpz/widget/base/BusActionBehavior;IIZIZIZLjava/lang/Object;ZIIIZ)V

    .line 216
    .line 217
    .line 218
    move-object v2, v0

    .line 219
    move-object v0, v1

    .line 220
    move-object/from16 v1, v16

    .line 221
    .line 222
    invoke-interface {v1, v15, v2}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    new-instance v2, Lׅ/qf;

    .line 227
    .line 228
    const/4 v14, 0x1

    .line 229
    invoke-direct {v2, v14}, Lׅ/qf;-><init>(I)V

    .line 230
    .line 231
    .line 232
    const/high16 v3, 0x1040000

    .line 233
    .line 234
    invoke-interface {v1, v3, v2}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    new-instance v2, Lׅ/ja;

    .line 239
    .line 240
    const/4 v3, 0x3

    .line 241
    invoke-direct {v2, v3, v0}, Lׅ/ja;-><init>(ILjava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-interface {v1}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->show()Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    iput-object v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->d:Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 253
    .line 254
    return v14

    .line 255
    :cond_11
    const/4 v14, 0x1

    .line 256
    return v14

    .line 257
    :cond_12
    const/4 v14, 0x1

    .line 258
    move/from16 v13, p1

    .line 259
    .line 260
    move/from16 v4, p3

    .line 261
    .line 262
    move/from16 v5, p4

    .line 263
    .line 264
    move/from16 v7, p6

    .line 265
    .line 266
    move-object/from16 v8, p7

    .line 267
    .line 268
    move/from16 v10, p8

    .line 269
    .line 270
    move/from16 v11, p9

    .line 271
    .line 272
    move/from16 v12, p10

    .line 273
    .line 274
    move v1, v3

    .line 275
    move v2, v6

    .line 276
    move/from16 v3, p2

    .line 277
    .line 278
    move/from16 v6, p5

    .line 279
    .line 280
    invoke-virtual/range {v0 .. v13}, Lcom/maxmpz/widget/base/BusActionBehavior;->А(IIZIZIZLjava/lang/Object;ZIIIZ)V

    .line 281
    .line 282
    .line 283
    return v14

    .line 284
    :cond_13
    move/from16 v13, p1

    .line 285
    .line 286
    move v2, v3

    .line 287
    move v3, v6

    .line 288
    const-string v0, "<failed> 0x"

    .line 289
    .line 290
    const-string v6, "0x"

    .line 291
    .line 292
    if-eqz v2, :cond_14

    .line 293
    .line 294
    if-eq v2, v5, :cond_14

    .line 295
    .line 296
    :try_start_0
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 297
    .line 298
    .line 299
    move-result-object v7

    .line 300
    invoke-virtual {v7, v2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    goto :goto_8

    .line 305
    :cond_14
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-static {v2, v7}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    new-instance v8, Ljava/lang/StringBuilder;

    .line 314
    .line 315
    invoke-direct {v8, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 325
    goto :goto_8

    .line 326
    :catchall_0
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 327
    .line 328
    .line 329
    move-result-object v7

    .line 330
    invoke-static {v2, v7}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    invoke-static {v0, v2}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    :goto_8
    if-eqz v3, :cond_15

    .line 339
    .line 340
    if-eq v3, v5, :cond_15

    .line 341
    .line 342
    :try_start_1
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    goto :goto_9

    .line 351
    :cond_15
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 352
    .line 353
    .line 354
    move-result-object v5

    .line 355
    invoke-static {v3, v5}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v5

    .line 359
    new-instance v7, Ljava/lang/StringBuilder;

    .line 360
    .line 361
    invoke-direct {v7, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 371
    goto :goto_9

    .line 372
    :catchall_1
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 373
    .line 374
    .line 375
    move-result-object v5

    .line 376
    invoke-static {v3, v5}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v3

    .line 380
    invoke-static {v0, v3}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    :goto_9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 385
    .line 386
    const-string v5, "doAction FAIL longClick="

    .line 387
    .line 388
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    const-string v5, " busId="

    .line 395
    .line 396
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    const-string v2, " msgId="

    .line 403
    .line 404
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    const-string v0, " view="

    .line 411
    .line 412
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    const-string v1, "BusActionBehavior"

    .line 423
    .line 424
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 425
    .line 426
    .line 427
    return v4
.end method
