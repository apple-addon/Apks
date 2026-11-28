.class final Lcom/auris/widget/player/EqKnobsList$NewDataLoadedTrans;
.super Lcom/auris/widget/list/PowerListTransitionBase;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auris/widget/player/EqKnobsList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "NewDataLoadedTrans"
.end annotation


# instance fields
.field public final synthetic A:Lcom/auris/widget/player/EqKnobsList;


# direct methods
.method public constructor <init>(Lcom/auris/widget/player/EqKnobsList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/widget/player/EqKnobsList$NewDataLoadedTrans;->A:Lcom/auris/widget/player/EqKnobsList;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auris/widget/list/PowerListTransitionBase;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A(Lcom/auris/widget/list/PowerList;FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f0(Lcom/auris/widget/list/PowerList;Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auris/widget/list/PowerListTransitionBase;->f0(Lcom/auris/widget/list/PowerList;Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auris/widget/player/EqKnobsList$NewDataLoadedTrans;->A:Lcom/auris/widget/player/EqKnobsList;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/auris/widget/list/PowerList;->f:Lׅ/i41;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lׅ/i41;->В()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final В(Lcom/auris/widget/list/PowerList;Lׅ/l22;IIZZLׅ/s32;)Z
    .locals 6

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p5, :cond_3

    .line 3
    .line 4
    iput-object p7, p0, Lcom/auris/widget/list/PowerListTransitionBase;->B:Lׅ/s32;

    .line 5
    .line 6
    iget-object v0, p1, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 7
    .line 8
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    move-object v5, p0

    .line 13
    move-object v1, p2

    .line 14
    move v3, p5

    .line 15
    move v4, p6

    .line 16
    invoke-virtual/range {v0 .. v5}, Lׅ/x32;->В(Lׅ/l22;ZZZLcom/auris/widget/list/PowerListTransitionBase;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_4

    .line 21
    .line 22
    iget-object p2, v5, Lcom/auris/widget/player/EqKnobsList$NewDataLoadedTrans;->A:Lcom/auris/widget/player/EqKnobsList;

    .line 23
    .line 24
    iget-object p4, p2, Lcom/auris/widget/list/PowerList;->f:Lׅ/i41;

    .line 25
    .line 26
    if-eqz p4, :cond_0

    .line 27
    .line 28
    invoke-virtual {p4}, Lׅ/i41;->А()V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p1, p1, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 32
    .line 33
    invoke-virtual {p1}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 34
    .line 35
    .line 36
    move-result-object p4

    .line 37
    check-cast p4, Lׅ/e10;

    .line 38
    .line 39
    iget-object p1, p1, Lׅ/vj0;->А:Lׅ/ev;

    .line 40
    .line 41
    iget-object p1, p1, Lׅ/ev;->X:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lׅ/rj0;

    .line 44
    .line 45
    const-string p5, "null cannot be cast to non-null type com.auris.widget.player.EqKnobsList.EqHorGridLE"

    .line 46
    .line 47
    invoke-static {p1, p5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    check-cast p1, Lׅ/e10;

    .line 51
    .line 52
    iget-object p5, p4, Lׅ/rj0;->B:Lׅ/u9;

    .line 53
    .line 54
    invoke-virtual {p5}, Lׅ/u9;->В()I

    .line 55
    .line 56
    .line 57
    move-result p5

    .line 58
    const/4 p6, 0x2

    .line 59
    if-gt p5, p6, :cond_1

    .line 60
    .line 61
    return p3

    .line 62
    :cond_1
    iget-object p6, p4, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 63
    .line 64
    iget-object p7, p4, Lׅ/rj0;->B:Lׅ/u9;

    .line 65
    .line 66
    invoke-virtual {p7}, Lׅ/u9;->B()I

    .line 67
    .line 68
    .line 69
    move-result p7

    .line 70
    add-int/lit8 v0, p5, -0x1

    .line 71
    .line 72
    filled-new-array {p7, v0}, [I

    .line 73
    .line 74
    .line 75
    move-result-object p7

    .line 76
    invoke-virtual {p4, p5, p3, p7}, Lׅ/e10;->D(IZ[I)V

    .line 77
    .line 78
    .line 79
    aget p3, p7, p3

    .line 80
    .line 81
    const/4 p5, 0x1

    .line 82
    aget p7, p7, p5

    .line 83
    .line 84
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    invoke-virtual {p2}, Landroid/view/View;->getPaddingLeft()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    sub-int/2addr v0, v1

    .line 93
    invoke-virtual {p2}, Landroid/view/View;->getPaddingRight()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    sub-int/2addr v0, v1

    .line 98
    sub-int/2addr p7, p3

    .line 99
    iget p2, p2, Lcom/auris/widget/player/EqKnobsList;->E:I

    .line 100
    .line 101
    add-int/2addr p7, p2

    .line 102
    iget p3, p6, Landroid/graphics/Point;->x:I

    .line 103
    .line 104
    add-int/2addr p7, p3

    .line 105
    sub-int/2addr p7, v0

    .line 106
    int-to-float p2, p2

    .line 107
    const v0, 0x3e4ccccd    # 0.2f

    .line 108
    .line 109
    .line 110
    mul-float p2, p2, v0

    .line 111
    .line 112
    float-to-int p2, p2

    .line 113
    sub-int/2addr p7, p2

    .line 114
    if-lez p7, :cond_2

    .line 115
    .line 116
    sub-int/2addr p3, p7

    .line 117
    int-to-double p2, p3

    .line 118
    iget p6, p6, Landroid/graphics/Point;->y:I

    .line 119
    .line 120
    int-to-double v0, p6

    .line 121
    invoke-virtual {p1, p2, p3, v0, v1}, Lׅ/rj0;->b(DD)V

    .line 122
    .line 123
    .line 124
    int-to-float p1, p7

    .line 125
    neg-float p1, p1

    .line 126
    const/4 p2, 0x5

    .line 127
    iput p2, p4, Lׅ/h0;->c:I

    .line 128
    .line 129
    iput p1, p4, Lׅ/h0;->n:F

    .line 130
    .line 131
    const/4 p1, 0x0

    .line 132
    iput p1, p4, Lׅ/h0;->q:F

    .line 133
    .line 134
    :cond_2
    return p5

    .line 135
    :cond_3
    move-object v5, p0

    .line 136
    :cond_4
    const/4 p1, 0x0

    .line 137
    iput-object p1, v5, Lcom/auris/widget/list/PowerListTransitionBase;->B:Lׅ/s32;

    .line 138
    .line 139
    return p3
.end method
