.class public Lcom/maxmpz/widget/player/list/LikeUnlikeLayout;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/rl;
.implements Lׅ/v91;


# instance fields
.field public t:Lcom/maxmpz/widget/base/FastCheckBox;

.field public u:Lcom/maxmpz/widget/base/FastCheckBox;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final J0(Landroid/view/View;)I
    .locals 11

    .line 1
    instance-of v0, p1, Landroid/widget/Checkable;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/high16 v2, -0x80000000

    .line 5
    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Landroid/widget/Checkable;

    .line 10
    .line 11
    invoke-interface {v0}, Landroid/widget/Checkable;->isChecked()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    :goto_0
    if-ge v5, v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    instance-of v7, v6, Landroid/widget/Checkable;

    .line 28
    .line 29
    if-eqz v7, :cond_0

    .line 30
    .line 31
    move-object v7, v6

    .line 32
    check-cast v7, Landroid/widget/Checkable;

    .line 33
    .line 34
    if-eq v6, p1, :cond_0

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    xor-int/lit8 v6, v0, 0x1

    .line 39
    .line 40
    invoke-interface {v7, v6}, Landroid/widget/Checkable;->setChecked(Z)V

    .line 41
    .line 42
    .line 43
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    const v3, 0x7f0d029c

    .line 53
    .line 54
    .line 55
    if-ne v0, v3, :cond_2

    .line 56
    .line 57
    const/4 v0, 0x5

    .line 58
    const/4 v4, 0x5

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    const/4 v4, 0x1

    .line 61
    :goto_1
    move v8, v4

    .line 62
    goto :goto_2

    .line 63
    :cond_3
    const/4 v8, 0x0

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/high16 v8, -0x80000000

    .line 66
    .line 67
    :goto_2
    if-eq v8, v2, :cond_5

    .line 68
    .line 69
    const-class v0, Lׅ/e61;

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-static {p1, v0, v2}, Lcom/maxmpz/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Lׅ/e61;

    .line 77
    .line 78
    instance-of v0, p1, Lׅ/b61;

    .line 79
    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    check-cast p1, Lׅ/b61;

    .line 83
    .line 84
    check-cast p1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 85
    .line 86
    iget-object p1, p1, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 87
    .line 88
    invoke-interface {p1}, Lׅ/yg0;->B()J

    .line 89
    .line 90
    .line 91
    move-result-wide v2

    .line 92
    const-wide/16 v4, -0x1

    .line 93
    .line 94
    cmp-long p1, v2, v4

    .line 95
    .line 96
    if-eqz p1, :cond_5

    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const v0, 0x7f0d0037

    .line 103
    .line 104
    .line 105
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    const/4 v9, 0x0

    .line 110
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object v10

    .line 114
    const v7, 0x7f0d0022

    .line 115
    .line 116
    .line 117
    move-object v6, p0

    .line 118
    invoke-interface/range {v5 .. v10}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    const/4 p1, 0x2

    .line 122
    return p1

    .line 123
    :cond_5
    return v1
.end method

.method public final l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final n(IZ)V
    .locals 4

    .line 1
    iget-object p2, p0, Lcom/maxmpz/widget/player/list/LikeUnlikeLayout;->t:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/LikeUnlikeLayout;->u:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 4
    .line 5
    const/4 v1, 0x5

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne p1, v1, :cond_1

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2, v2, v3}, Lcom/maxmpz/widget/base/FastTextView;->K0(ZZ)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, v2, v3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 16
    .line 17
    .line 18
    :cond_0
    if-eqz v0, :cond_7

    .line 19
    .line 20
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/widget/base/FastTextView;->K0(ZZ)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v3, v3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    if-ne p1, v2, :cond_3

    .line 28
    .line 29
    invoke-virtual {p0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 30
    .line 31
    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    invoke-virtual {p2, v2, v3}, Lcom/maxmpz/widget/base/FastTextView;->K0(ZZ)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, v3, v3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 38
    .line 39
    .line 40
    :cond_2
    if-eqz v0, :cond_7

    .line 41
    .line 42
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/widget/base/FastTextView;->K0(ZZ)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_3
    if-eqz p2, :cond_5

    .line 50
    .line 51
    if-ltz p1, :cond_4

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_4
    const/4 v1, 0x0

    .line 56
    :goto_0
    invoke-virtual {p2, v1, v3}, Lcom/maxmpz/widget/base/FastTextView;->K0(ZZ)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2, v3, v3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 60
    .line 61
    .line 62
    :cond_5
    if-eqz v0, :cond_7

    .line 63
    .line 64
    if-ltz p1, :cond_6

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_6
    const/4 v2, 0x0

    .line 68
    :goto_1
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/widget/base/FastTextView;->K0(ZZ)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v3, v3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 72
    .line 73
    .line 74
    :cond_7
    return-void
.end method

.method public final onFinishInflate()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_3

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-virtual {v2}, Landroid/view/View;->isEnabled()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const v4, 0x7f0d029c

    .line 27
    .line 28
    .line 29
    if-ne v3, v4, :cond_1

    .line 30
    .line 31
    check-cast v2, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 32
    .line 33
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/LikeUnlikeLayout;->t:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const v4, 0x7f0d02c9

    .line 37
    .line 38
    .line 39
    if-ne v3, v4, :cond_2

    .line 40
    .line 41
    check-cast v2, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 42
    .line 43
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/LikeUnlikeLayout;->u:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 44
    .line 45
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    return-void
.end method
