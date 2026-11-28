.class public final Lׅ/ba0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public A:Lcom/maxmpz/widget/StateBus;

.field public final B:Lׅ/bx;

.field public X:Lcom/maxmpz/widget/MsgBus;

.field public x:I

.field public y:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/list/AAItemView;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/bx;

    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {p1, v0, v1}, Lׅ/bx;-><init>(IZ)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/ba0;->B:Lׅ/bx;

    .line 12
    .line 13
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 14
    .line 15
    iput-object p1, p0, Lׅ/ba0;->X:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/View;I)V
    .locals 2

    .line 1
    const v0, 0x7f0d02ca

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, Lׅ/ba0;->y:Landroid/view/View;

    .line 7
    .line 8
    check-cast p1, Lcom/maxmpz/widget/base/BusActionButton;

    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-virtual {p0, p1, p2}, Lׅ/ba0;->В(Lcom/maxmpz/widget/base/BusActionButton;I)Z

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const v0, 0x7f0d01fd

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lׅ/ba0;->B:Lׅ/bx;

    .line 19
    .line 20
    if-ne p2, v0, :cond_1

    .line 21
    .line 22
    move-object p2, p1

    .line 23
    check-cast p2, Lcom/maxmpz/widget/base/BusActionButton;

    .line 24
    .line 25
    const/4 v0, 0x2

    .line 26
    invoke-virtual {p0, p2, v0}, Lׅ/ba0;->В(Lcom/maxmpz/widget/base/BusActionButton;I)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_4

    .line 31
    .line 32
    invoke-virtual {v1, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    const v0, 0x7f0d02cb

    .line 37
    .line 38
    .line 39
    if-ne p2, v0, :cond_2

    .line 40
    .line 41
    move-object p2, p1

    .line 42
    check-cast p2, Lcom/maxmpz/widget/base/BusActionButton;

    .line 43
    .line 44
    const/4 v0, 0x4

    .line 45
    invoke-virtual {p0, p2, v0}, Lׅ/ba0;->В(Lcom/maxmpz/widget/base/BusActionButton;I)Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-eqz p2, :cond_4

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    const v0, 0x7f0d02cc

    .line 56
    .line 57
    .line 58
    if-ne p2, v0, :cond_3

    .line 59
    .line 60
    move-object p2, p1

    .line 61
    check-cast p2, Lcom/maxmpz/widget/base/BusActionButton;

    .line 62
    .line 63
    const/16 v0, 0x8

    .line 64
    .line 65
    invoke-virtual {p0, p2, v0}, Lׅ/ba0;->В(Lcom/maxmpz/widget/base/BusActionButton;I)Z

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-eqz p2, :cond_4

    .line 70
    .line 71
    invoke-virtual {v1, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    const v0, 0x7f0d0021

    .line 76
    .line 77
    .line 78
    if-eq p2, v0, :cond_5

    .line 79
    .line 80
    const v0, 0x7f0d03a2

    .line 81
    .line 82
    .line 83
    if-ne p2, v0, :cond_4

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    return-void

    .line 87
    :cond_5
    :goto_0
    invoke-virtual {v1, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    if-eq p2, p1, :cond_1

    .line 3
    .line 4
    const p1, 0x7f0d0161

    .line 5
    .line 6
    .line 7
    if-eq p2, p1, :cond_0

    .line 8
    .line 9
    const p1, 0x7f0d0168

    .line 10
    .line 11
    .line 12
    if-ne p2, p1, :cond_1

    .line 13
    .line 14
    :cond_0
    const/4 p1, 0x1

    .line 15
    invoke-virtual {p0, p1}, Lׅ/ba0;->А(Z)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final А(Z)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/ba0;->A:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    if-eqz v0, :cond_a

    .line 4
    .line 5
    const v1, 0x7f0d070b

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x1

    .line 14
    if-lez v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    const v4, 0x7f0d0161

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v4}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    xor-int/lit8 v4, v0, 0x1

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    const/4 v5, 0x1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 v5, 0x0

    .line 35
    :goto_1
    iget-object v6, p0, Lׅ/ba0;->B:Lׅ/bx;

    .line 36
    .line 37
    iget v7, v6, Lׅ/bx;->A:I

    .line 38
    .line 39
    iget-object v6, v6, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    :goto_2
    if-ge v8, v7, :cond_5

    .line 43
    .line 44
    aget-object v9, v6, v8

    .line 45
    .line 46
    check-cast v9, Landroid/view/View;

    .line 47
    .line 48
    invoke-virtual {v9}, Landroid/view/View;->getVisibility()I

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    const/16 v11, 0x8

    .line 53
    .line 54
    if-eq v10, v11, :cond_4

    .line 55
    .line 56
    invoke-virtual {v9}, Landroid/view/View;->getId()I

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    const v11, 0x7f0d0021

    .line 61
    .line 62
    .line 63
    if-ne v10, v11, :cond_2

    .line 64
    .line 65
    move v10, v4

    .line 66
    goto :goto_3

    .line 67
    :cond_2
    move v10, v5

    .line 68
    :goto_3
    instance-of v11, v9, Lׅ/pl;

    .line 69
    .line 70
    if-eqz v11, :cond_3

    .line 71
    .line 72
    check-cast v9, Lׅ/pl;

    .line 73
    .line 74
    invoke-interface {v9, v10, p1}, Lׅ/pl;->K0(ZZ)V

    .line 75
    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_3
    invoke-virtual {v9, v10}, Landroid/view/View;->setEnabled(Z)V

    .line 79
    .line 80
    .line 81
    :cond_4
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_5
    iget-object v4, p0, Lׅ/ba0;->y:Landroid/view/View;

    .line 85
    .line 86
    if-eqz v4, :cond_a

    .line 87
    .line 88
    iget v5, p0, Lׅ/ba0;->x:I

    .line 89
    .line 90
    and-int/2addr v5, v3

    .line 91
    if-nez v5, :cond_6

    .line 92
    .line 93
    const/4 v5, 0x1

    .line 94
    goto :goto_5

    .line 95
    :cond_6
    const/4 v5, 0x0

    .line 96
    :goto_5
    if-eqz p1, :cond_7

    .line 97
    .line 98
    if-eqz v5, :cond_7

    .line 99
    .line 100
    const/4 p1, 0x1

    .line 101
    goto :goto_6

    .line 102
    :cond_7
    const/4 p1, 0x0

    .line 103
    :goto_6
    if-eqz v1, :cond_8

    .line 104
    .line 105
    if-nez v0, :cond_8

    .line 106
    .line 107
    if-eqz v5, :cond_8

    .line 108
    .line 109
    const/4 v2, 0x1

    .line 110
    :cond_8
    instance-of v0, v4, Lׅ/pl;

    .line 111
    .line 112
    if-eqz v0, :cond_9

    .line 113
    .line 114
    check-cast v4, Lׅ/pl;

    .line 115
    .line 116
    invoke-interface {v4, v2, p1}, Lׅ/pl;->K0(ZZ)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_9
    invoke-virtual {v4, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 121
    .line 122
    .line 123
    :cond_a
    return-void
.end method

.method public final В(Lcom/maxmpz/widget/base/BusActionButton;I)Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ba0;->x:I

    .line 2
    .line 3
    and-int/2addr p2, v0

    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/BusActionButton;->W(Z)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/base/BusActionButton;->W(Z)V

    .line 13
    .line 14
    .line 15
    return v0
.end method
