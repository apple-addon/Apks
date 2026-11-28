.class public final Lׅ/ii;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/zw1;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public A:Lcom/maxmpz/widget/MsgBus;

.field public final B:Lcom/maxmpz/widget/base/BusCheckBox;

.field public C:I

.field public H:Z

.field public K:I

.field public O:I

.field public P:I

.field public X:Lcom/maxmpz/widget/StateBus;

.field public o:I

.field public final p:Z

.field public x:I

.field public y:I

.field public О:Z

.field public Р:I

.field public С:Ljava/lang/String;

.field public о:I

.field public р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/maxmpz/widget/base/BusCheckBox;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lׅ/ii;->B:Lcom/maxmpz/widget/base/BusCheckBox;

    .line 5
    .line 6
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    iput-object v0, p0, Lׅ/ii;->A:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    const v0, 0xf000

    .line 11
    .line 12
    .line 13
    iput v0, p0, Lׅ/ii;->о:I

    .line 14
    .line 15
    sget-object v0, Lׅ/m91;->Н:[I

    .line 16
    .line 17
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 p2, 0x2

    .line 22
    const/4 p3, -0x1

    .line 23
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    iput p2, p0, Lׅ/ii;->x:I

    .line 28
    .line 29
    const/16 p2, 0x9

    .line 30
    .line 31
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    iput p2, p0, Lׅ/ii;->y:I

    .line 36
    .line 37
    const/4 p2, 0x4

    .line 38
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    iput p2, p0, Lׅ/ii;->K:I

    .line 43
    .line 44
    const/4 p2, 0x5

    .line 45
    const/4 p4, 0x1

    .line 46
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iput-boolean p2, p0, Lׅ/ii;->H:Z

    .line 51
    .line 52
    const/4 p2, 0x3

    .line 53
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    iput p2, p0, Lׅ/ii;->Р:I

    .line 58
    .line 59
    const/4 p2, 0x6

    .line 60
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    iput p2, p0, Lׅ/ii;->P:I

    .line 65
    .line 66
    const/4 p2, 0x7

    .line 67
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    iput p2, p0, Lׅ/ii;->р:I

    .line 72
    .line 73
    const/16 p2, 0xd

    .line 74
    .line 75
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    iput-boolean p2, p0, Lׅ/ii;->p:Z

    .line 80
    .line 81
    const/16 p2, 0xa

    .line 82
    .line 83
    const/4 p3, 0x0

    .line 84
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    iput-boolean p2, p0, Lׅ/ii;->О:Z

    .line 89
    .line 90
    const/16 p2, 0xb

    .line 91
    .line 92
    iget v0, p0, Lׅ/ii;->O:I

    .line 93
    .line 94
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    iput p2, p0, Lׅ/ii;->O:I

    .line 99
    .line 100
    const/16 p2, 0xc

    .line 101
    .line 102
    iget v0, p0, Lׅ/ii;->о:I

    .line 103
    .line 104
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    iput p2, p0, Lׅ/ii;->о:I

    .line 109
    .line 110
    invoke-virtual {p1, p3, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    iput p2, p0, Lׅ/ii;->o:I

    .line 115
    .line 116
    if-eqz p2, :cond_0

    .line 117
    .line 118
    const/16 p2, 0x8

    .line 119
    .line 120
    const p3, 0x7f0d0036

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    iput p2, p0, Lׅ/ii;->C:I

    .line 128
    .line 129
    invoke-virtual {p5, p4}, Landroid/view/View;->setLongClickable(Z)V

    .line 130
    .line 131
    .line 132
    :cond_0
    invoke-virtual {p1, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    iput-object p2, p0, Lׅ/ii;->С:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 139
    .line 140
    .line 141
    return-void
.end method


# virtual methods
.method public final B(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ii;->X:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget v1, p0, Lׅ/ii;->Р:I

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-boolean v1, p0, Lׅ/ii;->H:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    if-nez v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget-object v1, p0, Lׅ/ii;->B:Lcom/maxmpz/widget/base/BusCheckBox;

    .line 22
    .line 23
    invoke-interface {v1, v0}, Landroid/widget/Checkable;->setChecked(Z)V

    .line 24
    .line 25
    .line 26
    if-nez p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastTextView;->jumpDrawablesToCurrentState()V

    .line 29
    .line 30
    .line 31
    :cond_2
    return-void
.end method

.method public final S(I)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ii;->x:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/ii;->A:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lׅ/ii;->A:Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lׅ/ii;->X:Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    iput p1, p0, Lׅ/ii;->x:I

    .line 20
    .line 21
    const/4 v0, -0x1

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lׅ/ii;->B:Lcom/maxmpz/widget/base/BusCheckBox;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lׅ/ii;->В()V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ii;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/ii;->K:I

    .line 2
    .line 3
    if-ne p2, p1, :cond_3

    .line 4
    .line 5
    iget-boolean p1, p0, Lׅ/ii;->О:Z

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lׅ/ii;->B(Z)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-boolean p1, p0, Lׅ/ii;->H:Z

    .line 15
    .line 16
    const/4 p4, 0x0

    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    if-ne p3, p2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p2, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    if-nez p3, :cond_1

    .line 25
    .line 26
    :goto_0
    iget-object p1, p0, Lׅ/ii;->B:Lcom/maxmpz/widget/base/BusCheckBox;

    .line 27
    .line 28
    invoke-interface {p1, p2}, Landroid/widget/Checkable;->setChecked(Z)V

    .line 29
    .line 30
    .line 31
    :cond_3
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/ii;->x:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v2, p0, Lׅ/ii;->Р:I

    .line 9
    .line 10
    if-eq v2, v1, :cond_0

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/ii;->B:Lcom/maxmpz/widget/base/BusCheckBox;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1, v0}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, Lׅ/ii;->A:Lcom/maxmpz/widget/MsgBus;

    .line 37
    .line 38
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lׅ/ii;->X:Lcom/maxmpz/widget/StateBus;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {p0, v0}, Lׅ/ii;->B(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method
