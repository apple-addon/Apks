.class public abstract Lׅ/be;
.super Lcom/maxmpz/widget/base/В;
.source "_"

# interfaces
.implements Lׅ/ug0;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public A0:Lcom/maxmpz/widget/StateBus;

.field public B0:Lcom/maxmpz/widget/MsgBus;

.field public final h0:Lcom/maxmpz/widget/MsgBus;

.field public i0:Lׅ/ae;

.field public j0:Lׅ/c4;

.field public final k0:I

.field public final l0:I

.field public final m0:I

.field public n0:I

.field public o0:Lcom/maxmpz/widget/MsgBus;

.field public p0:Lׅ/u62;

.field public final q0:I

.field public final r0:I

.field public final s0:Ljava/lang/String;

.field public t0:Lcom/maxmpz/widget/base/FastTextView;

.field public final u0:I

.field public final v0:I

.field public w0:Z

.field public x0:Z

.field public y0:Z

.field public z0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/В;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lׅ/be;->x0:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lׅ/be;->y0:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lׅ/be;->z0:Z

    .line 10
    .line 11
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 12
    .line 13
    iput-object v1, p0, Lׅ/be;->A0:Lcom/maxmpz/widget/StateBus;

    .line 14
    .line 15
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 16
    .line 17
    iput-object v1, p0, Lׅ/be;->B0:Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    sget-object v1, Lׅ/m91;->h0:[I

    .line 20
    .line 21
    invoke-virtual {p1, p2, v1, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const/4 p3, 0x7

    .line 26
    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/В;->G:Z

    .line 31
    .line 32
    const/4 p3, 0x0

    .line 33
    const/16 p4, 0x15e

    .line 34
    .line 35
    invoke-virtual {p2, p3, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    int-to-float v1, v1

    .line 40
    const/high16 v2, 0x447a0000    # 1000.0f

    .line 41
    .line 42
    div-float/2addr v1, v2

    .line 43
    iput v1, p0, Lcom/maxmpz/widget/base/В;->N:F

    .line 44
    .line 45
    invoke-virtual {p2, v0, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 46
    .line 47
    .line 48
    move-result p4

    .line 49
    int-to-float p4, p4

    .line 50
    div-float/2addr p4, v2

    .line 51
    iput p4, p0, Lcom/maxmpz/widget/base/В;->Q:F

    .line 52
    .line 53
    const/4 p4, 0x2

    .line 54
    const v1, 0x7f0d0017

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 58
    .line 59
    .line 60
    move-result p4

    .line 61
    iput p4, p0, Lcom/maxmpz/widget/base/В;->M:I

    .line 62
    .line 63
    const/16 p4, 0x9

    .line 64
    .line 65
    const v1, 0x7f0e02cd

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    iput p4, p0, Lׅ/be;->m0:I

    .line 73
    .line 74
    const/16 p4, 0xb

    .line 75
    .line 76
    const/16 v1, 0xc8

    .line 77
    .line 78
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 79
    .line 80
    .line 81
    move-result p4

    .line 82
    iput p4, p0, Lׅ/be;->k0:I

    .line 83
    .line 84
    const/16 p4, 0xc

    .line 85
    .line 86
    const/16 v1, 0x96

    .line 87
    .line 88
    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 89
    .line 90
    .line 91
    move-result p4

    .line 92
    iput p4, p0, Lׅ/be;->l0:I

    .line 93
    .line 94
    const/4 p4, 0x3

    .line 95
    invoke-virtual {p2, p4, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 96
    .line 97
    .line 98
    move-result p4

    .line 99
    iput p4, p0, Lׅ/be;->q0:I

    .line 100
    .line 101
    const/4 p4, 0x5

    .line 102
    invoke-virtual {p2, p4, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 103
    .line 104
    .line 105
    move-result p4

    .line 106
    iput p4, p0, Lׅ/be;->r0:I

    .line 107
    .line 108
    const/4 p4, 0x6

    .line 109
    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p4

    .line 113
    iput-object p4, p0, Lׅ/be;->s0:Ljava/lang/String;

    .line 114
    .line 115
    const/16 p4, 0xa

    .line 116
    .line 117
    invoke-virtual {p2, p4, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 118
    .line 119
    .line 120
    move-result p4

    .line 121
    iput p4, p0, Lׅ/be;->u0:I

    .line 122
    .line 123
    const/4 p4, 0x4

    .line 124
    invoke-virtual {p2, p4, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 125
    .line 126
    .line 127
    move-result p3

    .line 128
    iput p3, p0, Lׅ/be;->v0:I

    .line 129
    .line 130
    const/16 p3, 0x8

    .line 131
    .line 132
    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 133
    .line 134
    .line 135
    move-result p3

    .line 136
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/В;->W:Z

    .line 137
    .line 138
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 139
    .line 140
    .line 141
    const p2, 0x7f0d015d

    .line 142
    .line 143
    .line 144
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    iput-object p1, p0, Lׅ/be;->h0:Lcom/maxmpz/widget/MsgBus;

    .line 149
    .line 150
    return-void
.end method


# virtual methods
.method public A1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/be;->N1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public G1(Landroid/view/View;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/be;->S1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public J1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/be;->h0:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    iget v0, p0, Lׅ/be;->q0:I

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1, v0}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lׅ/be;->A0:Lcom/maxmpz/widget/StateBus;

    .line 34
    .line 35
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lׅ/be;->B0:Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/be;->t0:Lcom/maxmpz/widget/base/FastTextView;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iget v1, p0, Lׅ/be;->r0:I

    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    iget-object v2, p0, Lׅ/be;->A0:Lcom/maxmpz/widget/StateBus;

    .line 53
    .line 54
    invoke-interface {v2, v1}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iget-object v2, p0, Lׅ/be;->s0:Ljava/lang/String;

    .line 59
    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    invoke-static {v1, v2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    :cond_0
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void

    .line 70
    :cond_2
    new-instance v0, Ljava/lang/RuntimeException;

    .line 71
    .line 72
    new-instance v1, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    const-string v2, "id is required me="

    .line 75
    .line 76
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw v0
.end method

.method public K1()Lׅ/aj0;
    .locals 4

    .line 1
    new-instance v0, Lׅ/n62;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    iget v3, p0, Lׅ/be;->k0:I

    .line 15
    .line 16
    invoke-direct {v0, v2, v3, v1}, Lׅ/n62;-><init>(IIF)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public abstract L1(Landroid/content/Context;Lׅ/u62;Lׅ/ae;)Lׅ/c4;
.end method

.method public M1()Lׅ/k32;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/be;->K1()Lׅ/aj0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/z12;

    .line 6
    .line 7
    new-instance v2, Lׅ/k90;

    .line 8
    .line 9
    new-instance v3, Lׅ/qo;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-direct {v3, v4}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-direct {v2, v3, v4}, Lׅ/k90;-><init>(Lׅ/qo;Z)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, v2}, Lׅ/z12;-><init>(Lׅ/fc;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lׅ/k32;

    .line 26
    .line 27
    iget-object v3, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 28
    .line 29
    invoke-direct {v2, v0, v3, v1, v4}, Lׅ/k32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    return-object v2
.end method

.method public N1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->b()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 13
    .line 14
    :cond_0
    iget-object v2, p0, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v2, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    :cond_1
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v1}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1, v0}, Lׅ/bx1;->В(Lcom/maxmpz/widget/StateBus;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
.end method

.method public synthetic O(Lׅ/s51;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final O0(Lׅ/s51;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    instance-of v1, v1, Lׅ/ui0;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget v1, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    if-ne v1, v2, :cond_3

    .line 22
    .line 23
    :cond_1
    iget v1, p1, Lׅ/s51;->В:I

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    if-gez v1, :cond_2

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 31
    .line 32
    invoke-virtual {v0, p1, v3, v2, v2}, Lׅ/wn1;->A(Lׅ/s51;ZZZ)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    :goto_0
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iget-object p1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 39
    .line 40
    invoke-static {p1, v3}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 41
    .line 42
    .line 43
    :cond_3
    :goto_1
    return-void
.end method

.method public O1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/be;->h0:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->p()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lׅ/be;->B0:Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 28
    .line 29
    if-eq v0, v1, :cond_2

    .line 30
    .line 31
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lׅ/be;->B0:Lcom/maxmpz/widget/MsgBus;

    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public P1(I)Lׅ/ae;
    .locals 2

    .line 1
    new-instance v0, Lׅ/ae;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, v1, p1}, Lׅ/ae;-><init>(Lׅ/be;Landroid/content/Context;I)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public Q1()V
    .locals 0

    .line 1
    return-void
.end method

.method public R1(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public S1()V
    .locals 14

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Lׅ/be;->m0:I

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lׅ/be;->P1(I)Lׅ/ae;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Lׅ/f30;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    invoke-direct {v3, v0, v4, v5, v1}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 20
    .line 21
    .line 22
    const/4 v1, -0x1

    .line 23
    invoke-virtual {p0, v2, v1, v3}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)Z

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lׅ/be;->p0:Lׅ/u62;

    .line 27
    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    invoke-static {v0}, Lׅ/oz1;->B(Landroid/content/Context;)Lׅ/u62;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iput-object v1, p0, Lׅ/be;->p0:Lׅ/u62;

    .line 35
    .line 36
    :cond_0
    invoke-virtual {p0, v0, v1, v2}, Lׅ/be;->L1(Landroid/content/Context;Lׅ/u62;Lׅ/ae;)Lׅ/c4;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/be;->M1()Lׅ/k32;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, v2, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    iget-object v4, v0, Lׅ/k32;->A:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v4, Lׅ/aj0;

    .line 54
    .line 55
    iget-object v6, v0, Lׅ/k32;->X:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v6, Lׅ/a61;

    .line 58
    .line 59
    iget-object v0, v0, Lׅ/k32;->x:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Lׅ/x61;

    .line 62
    .line 63
    invoke-virtual {v1, v4, v6, v0}, Lׅ/l32;->Х(Lׅ/aj0;Lׅ/a61;Lׅ/x61;)V

    .line 64
    .line 65
    .line 66
    iput-object p0, v2, Lcom/maxmpz/widget/list/PowerList;->P:Lׅ/ug0;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->x1()Lׅ/o51;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-object v0, v0, Lׅ/o51;->X:Lcom/maxmpz/widget/base/MenuPlaceholderLayout;

    .line 73
    .line 74
    iget-object v6, v0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 75
    .line 76
    new-instance v7, Lׅ/nm1;

    .line 77
    .line 78
    const/4 v0, 0x1

    .line 79
    invoke-direct {v7, v2, v0}, Lׅ/nm1;-><init>(Landroid/view/View;Z)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v7, v5}, Lׅ/nm1;->А(I)V

    .line 83
    .line 84
    .line 85
    new-instance v10, Lׅ/f30;

    .line 86
    .line 87
    invoke-direct {v10, v3}, Lׅ/f30;-><init>(Lׅ/f30;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v7, v0}, Lׅ/nm1;->В(I)V

    .line 91
    .line 92
    .line 93
    const/4 v12, 0x0

    .line 94
    const/4 v13, 0x0

    .line 95
    iget v8, p0, Lcom/maxmpz/widget/base/В;->F:I

    .line 96
    .line 97
    const/4 v9, 0x0

    .line 98
    const/4 v11, 0x0

    .line 99
    invoke-virtual/range {v6 .. v13}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 100
    .line 101
    .line 102
    new-instance v7, Lׅ/nm1;

    .line 103
    .line 104
    invoke-direct {v7, v2, v0}, Lׅ/nm1;-><init>(Landroid/view/View;Z)V

    .line 105
    .line 106
    .line 107
    const/16 v0, 0x8

    .line 108
    .line 109
    invoke-virtual {v7, v0}, Lׅ/nm1;->А(I)V

    .line 110
    .line 111
    .line 112
    iget v8, p0, Lcom/maxmpz/widget/base/В;->E:I

    .line 113
    .line 114
    const/4 v10, 0x0

    .line 115
    invoke-virtual/range {v6 .. v13}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 116
    .line 117
    .line 118
    iput-object v2, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 119
    .line 120
    move-object v0, v2

    .line 121
    :cond_1
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 126
    .line 127
    .line 128
    iget-boolean v2, p0, Lׅ/be;->z0:Z

    .line 129
    .line 130
    if-eqz v2, :cond_2

    .line 131
    .line 132
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-static {v2, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    iput-object v1, p0, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 141
    .line 142
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 143
    .line 144
    .line 145
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-static {v1}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-interface {v1}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-interface {v1, v0}, Lׅ/bx1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 158
    .line 159
    .line 160
    return-void
.end method

.method public final synthetic f(Lׅ/s51;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    const v0, 0x7f0d000b

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v1, v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 20
    .line 21
    iput-object v0, p0, Lׅ/be;->t0:Lcom/maxmpz/widget/base/FastTextView;

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Lׅ/be;->J1()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    iget p1, p0, Lׅ/be;->u0:I

    .line 4
    .line 5
    iget p3, p0, Lׅ/be;->r0:I

    .line 6
    .line 7
    if-eq p2, p1, :cond_0

    .line 8
    .line 9
    iget p1, p0, Lׅ/be;->v0:I

    .line 10
    .line 11
    if-eq p2, p1, :cond_0

    .line 12
    .line 13
    if-ne p2, p3, :cond_2

    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, Lׅ/be;->t0:Lcom/maxmpz/widget/base/FastTextView;

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    if-eqz p3, :cond_2

    .line 20
    .line 21
    iget-object p4, p0, Lׅ/be;->A0:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    invoke-interface {p4, p3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    iget-object p4, p0, Lׅ/be;->s0:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz p4, :cond_1

    .line 30
    .line 31
    invoke-static {p3, p4}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    :cond_1
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    const p1, 0x7f0d017d

    .line 39
    .line 40
    .line 41
    const/4 p3, 0x1

    .line 42
    if-ne p2, p1, :cond_3

    .line 43
    .line 44
    iget-object p1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 45
    .line 46
    if-eqz p1, :cond_6

    .line 47
    .line 48
    iget p2, p1, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 49
    .line 50
    if-ne p2, p3, :cond_6

    .line 51
    .line 52
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 53
    .line 54
    invoke-virtual {p1, p3}, Lׅ/wn1;->х(Z)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    const p1, 0x7f0d016f

    .line 59
    .line 60
    .line 61
    if-ne p2, p1, :cond_4

    .line 62
    .line 63
    iget-object p1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 64
    .line 65
    if-eqz p1, :cond_6

    .line 66
    .line 67
    iget p2, p1, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 68
    .line 69
    if-ne p2, p3, :cond_6

    .line 70
    .line 71
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 72
    .line 73
    invoke-virtual {p1, p3, p3}, Lׅ/wn1;->у(ZZ)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_4
    const p1, 0x7f0d0170

    .line 78
    .line 79
    .line 80
    if-ne p2, p1, :cond_5

    .line 81
    .line 82
    iget-object p1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 83
    .line 84
    if-eqz p1, :cond_6

    .line 85
    .line 86
    iget p2, p1, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 87
    .line 88
    if-ne p2, p3, :cond_6

    .line 89
    .line 90
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 91
    .line 92
    const/4 p2, 0x0

    .line 93
    invoke-virtual {p1, p2, p3}, Lׅ/wn1;->у(ZZ)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_5
    const p1, 0x7f0d03b2

    .line 98
    .line 99
    .line 100
    if-ne p2, p1, :cond_6

    .line 101
    .line 102
    iget-object p1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 103
    .line 104
    if-eqz p1, :cond_6

    .line 105
    .line 106
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 107
    .line 108
    invoke-virtual {p1}, Lׅ/wn1;->K()V

    .line 109
    .line 110
    .line 111
    :cond_6
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/be;->O1()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/widget/base/В;->onDetachedFromWindow()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onItemClick(Lׅ/s51;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_1

    .line 9
    .line 10
    iget v1, p1, Lׅ/s51;->В:I

    .line 11
    .line 12
    if-gez v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, p1, v1, v2, v1}, Lׅ/wn1;->A(Lׅ/s51;ZZZ)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-boolean v1, p0, Lׅ/be;->x0:Z

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->v1()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    if-eqz v0, :cond_3

    .line 31
    .line 32
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 33
    .line 34
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0, p1}, Lׅ/s21;->у(Lׅ/aj0;Lׅ/s51;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    :goto_0
    return-void
.end method

.method public final u1(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    iget-object p1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget v1, p1, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 7
    .line 8
    if-ne v1, v0, :cond_0

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "canClosePopupMenu list="

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "BasePopupListLayout"

    .line 25
    .line 26
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lׅ/wn1;->х(Z)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    return p1

    .line 36
    :cond_0
    return v0
.end method

.method public final y1()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final z1()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
