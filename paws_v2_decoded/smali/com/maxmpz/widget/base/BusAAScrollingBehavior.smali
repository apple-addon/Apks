.class public final Lcom/maxmpz/widget/base/BusAAScrollingBehavior;
.super Lׅ/z;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final g:I

.field public final h:I

.field public final i:Lcom/maxmpz/widget/StateBus;

.field public final j:Lcom/maxmpz/widget/MsgBus;

.field public final k:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    const-string v0, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayout"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p5, Lcom/maxmpz/widget/base/FastLayout;

    .line 7
    .line 8
    invoke-direct {p0, p5}, Lׅ/z;-><init>(Lcom/maxmpz/widget/base/FastLayout;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->i:Lcom/maxmpz/widget/StateBus;

    .line 14
    .line 15
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 16
    .line 17
    iput-object v1, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->j:Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    sget-object v1, Lׅ/m91;->К:[I

    .line 20
    .line 21
    invoke-virtual {p1, p2, v1, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const/16 p3, 0x8

    .line 26
    .line 27
    invoke-virtual {p0, p2, p3}, Lׅ/gn1;->h(Landroid/content/res/TypedArray;I)V

    .line 28
    .line 29
    .line 30
    const/4 p3, 0x3

    .line 31
    const/4 p4, -0x1

    .line 32
    invoke-virtual {p2, p3, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-virtual {p2, v1, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iput v1, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->g:I

    .line 42
    .line 43
    const/4 v1, 0x2

    .line 44
    invoke-virtual {p2, v1, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    iput v1, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->h:I

    .line 49
    .line 50
    const/4 v1, 0x7

    .line 51
    const/4 v2, 0x0

    .line 52
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iput v1, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->k:I

    .line 57
    .line 58
    const/4 v1, 0x4

    .line 59
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    const v4, 0x3a83126f    # 0.001f

    .line 64
    .line 65
    .line 66
    if-eqz v3, :cond_0

    .line 67
    .line 68
    iget-object v3, p0, Lׅ/gn1;->A:Lׅ/m0;

    .line 69
    .line 70
    check-cast v3, Lׅ/d0;

    .line 71
    .line 72
    iget-object v3, v3, Lׅ/m0;->B:Lׅ/r61;

    .line 73
    .line 74
    check-cast v3, Lׅ/w;

    .line 75
    .line 76
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    int-to-float v1, v1

    .line 81
    mul-float v1, v1, v4

    .line 82
    .line 83
    iput v1, v3, Lׅ/w;->a:F

    .line 84
    .line 85
    :cond_0
    const/4 v1, 0x5

    .line 86
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_1

    .line 91
    .line 92
    iget-object v3, p0, Lׅ/gn1;->A:Lׅ/m0;

    .line 93
    .line 94
    check-cast v3, Lׅ/d0;

    .line 95
    .line 96
    iget-object v3, v3, Lׅ/m0;->B:Lׅ/r61;

    .line 97
    .line 98
    check-cast v3, Lׅ/w;

    .line 99
    .line 100
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    int-to-float v1, v1

    .line 105
    mul-float v1, v1, v4

    .line 106
    .line 107
    iput v1, v3, Lׅ/w;->с:F

    .line 108
    .line 109
    :cond_1
    const/high16 v1, -0x1000000

    .line 110
    .line 111
    invoke-virtual {p2, v2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    iput v1, p0, Lׅ/gn1;->o:I

    .line 116
    .line 117
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 118
    .line 119
    .line 120
    iput-object p0, p5, Lcom/maxmpz/widget/base/FastLayout;->О:Lׅ/uy0;

    .line 121
    .line 122
    invoke-virtual {p5, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 126
    .line 127
    .line 128
    iput-object p0, p5, Lcom/maxmpz/widget/base/FastLayout;->p:Lׅ/gn1;

    .line 129
    .line 130
    iput-object p0, p5, Lcom/maxmpz/widget/base/FastLayout;->O:Lׅ/gn1;

    .line 131
    .line 132
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v2}, Lׅ/gn1;->g(I)V

    .line 136
    .line 137
    .line 138
    if-eq p3, p4, :cond_3

    .line 139
    .line 140
    invoke-static {p1, p3}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-nez p1, :cond_2

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_2
    move-object v0, p1

    .line 148
    :goto_0
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->i:Lcom/maxmpz/widget/StateBus;

    .line 149
    .line 150
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    iput-object p1, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->j:Lcom/maxmpz/widget/MsgBus;

    .line 155
    .line 156
    :cond_3
    return-void
.end method


# virtual methods
.method public final Y0(IZ)Z
    .locals 6

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget v2, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->k:I

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    iget v3, p0, Lׅ/z;->a:I

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->j:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    move-object v1, p0

    .line 16
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 p1, 0x1

    .line 20
    return p1
.end method

.method public final k(I)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/z;->a:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-gez p1, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    iget v0, p0, Lׅ/z;->d:I

    .line 10
    .line 11
    if-lt p1, v0, :cond_2

    .line 12
    .line 13
    :goto_0
    return-void

    .line 14
    :cond_2
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 15
    .line 16
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    iget-object v0, p0, Lׅ/gn1;->A:Lׅ/m0;

    .line 31
    .line 32
    check-cast v0, Lׅ/d0;

    .line 33
    .line 34
    iget-object v0, v0, Lׅ/m0;->B:Lׅ/r61;

    .line 35
    .line 36
    check-cast v0, Lׅ/w;

    .line 37
    .line 38
    invoke-virtual {v0, p1, p0}, Lׅ/w;->В(ILׅ/q51;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    invoke-virtual {p0, p1}, Lׅ/z;->A(I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->g:I

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    if-eq p3, p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->k(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->j:Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    if-eq v0, p1, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->i:Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    iget v0, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->h:I

    .line 13
    .line 14
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->k(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusAAScrollingBehavior;->j:Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    if-eq v0, p1, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
