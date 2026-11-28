.class public final Lcom/maxmpz/widget/player/SleepTimerBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Lׅ/hj1;
.implements Lׅ/rl;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lcom/maxmpz/widget/base/FastTextView;

.field public final B:Lcom/maxmpz/widget/player/RoundKnob;

.field public final H:Lׅ/xj2;

.field public final K:Lcom/maxmpz/widget/StateBus;

.field public final X:Lcom/maxmpz/widget/base/FastTextView;

.field public final x:Lcom/maxmpz/widget/base/FastCheckBox;

.field public final y:Lcom/maxmpz/widget/base/FastLayout;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p2, Lׅ/xj2;

    .line 5
    .line 6
    const/16 p3, 0xf

    .line 7
    .line 8
    invoke-direct {p2, p0, p3, p5}, Lׅ/xj2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->H:Lׅ/xj2;

    .line 12
    .line 13
    const-string p3, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayout"

    .line 14
    .line 15
    invoke-static {p5, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p5, Lcom/maxmpz/widget/base/FastLayout;

    .line 19
    .line 20
    iput-object p5, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->y:Lcom/maxmpz/widget/base/FastLayout;

    .line 21
    .line 22
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 23
    .line 24
    .line 25
    instance-of p3, p5, Lׅ/ol;

    .line 26
    .line 27
    if-eqz p3, :cond_0

    .line 28
    .line 29
    move-object p3, p5

    .line 30
    check-cast p3, Lׅ/ol;

    .line 31
    .line 32
    check-cast p3, Lcom/maxmpz/widget/base/В;

    .line 33
    .line 34
    iput-object p0, p3, Lcom/maxmpz/widget/base/В;->V:Lcom/maxmpz/widget/player/SleepTimerBehavior;

    .line 35
    .line 36
    :cond_0
    const p3, 0x7f0d0033

    .line 37
    .line 38
    .line 39
    invoke-static {p1, p3}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->K:Lcom/maxmpz/widget/StateBus;

    .line 44
    .line 45
    const p3, 0x7f0d02e1

    .line 46
    .line 47
    .line 48
    invoke-virtual {p5, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    check-cast p3, Lcom/maxmpz/widget/base/FastTextView;

    .line 53
    .line 54
    iput-object p3, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->A:Lcom/maxmpz/widget/base/FastTextView;

    .line 55
    .line 56
    const p3, 0x7f0d068c

    .line 57
    .line 58
    .line 59
    invoke-virtual {p5, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    check-cast p3, Lcom/maxmpz/widget/base/FastTextView;

    .line 64
    .line 65
    iput-object p3, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 66
    .line 67
    const p3, 0x7f0d02e3

    .line 68
    .line 69
    .line 70
    invoke-virtual {p5, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    check-cast p3, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 75
    .line 76
    iput-object p3, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->x:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 77
    .line 78
    const p4, 0x7f0d0706

    .line 79
    .line 80
    .line 81
    invoke-virtual {p5, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object p4

    .line 85
    check-cast p4, Lcom/maxmpz/widget/player/RoundKnob;

    .line 86
    .line 87
    iput-object p4, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->B:Lcom/maxmpz/widget/player/RoundKnob;

    .line 88
    .line 89
    iput-object p0, p4, Lcom/maxmpz/widget/player/RoundKnob;->x:Lׅ/hj1;

    .line 90
    .line 91
    const/high16 v0, 0x43340000    # 180.0f

    .line 92
    .line 93
    iput v0, p4, Lcom/maxmpz/widget/player/RoundKnob;->p:F

    .line 94
    .line 95
    const v0, 0x44ca8000    # 1620.0f

    .line 96
    .line 97
    .line 98
    iput v0, p4, Lcom/maxmpz/widget/player/RoundKnob;->О:F

    .line 99
    .line 100
    sget-object v0, Lׅ/q20;->l:Lׅ/yf0;

    .line 101
    .line 102
    iget v0, v0, Lׅ/zf0;->А:I

    .line 103
    .line 104
    int-to-double v0, v0

    .line 105
    const-wide/high16 v2, 0x406e000000000000L    # 240.0

    .line 106
    .line 107
    div-double/2addr v0, v2

    .line 108
    const/4 v2, 0x0

    .line 109
    invoke-virtual {p4, v0, v1, v2}, Lcom/maxmpz/widget/player/RoundKnob;->b(DZ)V

    .line 110
    .line 111
    .line 112
    sget-object p4, Lׅ/q20;->m:Lׅ/zh0;

    .line 113
    .line 114
    iget-boolean p4, p4, Lׅ/hh;->А:Z

    .line 115
    .line 116
    invoke-virtual {p3, p4, v2}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SleepTimerBehavior;->B()V

    .line 120
    .line 121
    .line 122
    invoke-interface {p1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 127
    .line 128
    .line 129
    const-wide/16 p3, 0x1f4

    .line 130
    .line 131
    invoke-virtual {p5, p2, p3, p4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 132
    .line 133
    .line 134
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->y:Lcom/maxmpz/widget/base/FastLayout;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const v2, 0x7f0809ca

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object v3, v0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->K:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    const v4, 0x7f0d00c3

    .line 19
    .line 20
    .line 21
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v6, 0x2

    .line 26
    const/4 v7, 0x1

    .line 27
    const/4 v8, 0x0

    .line 28
    const v9, 0x7f08021a

    .line 29
    .line 30
    .line 31
    const v10, 0x7f0803b6

    .line 32
    .line 33
    .line 34
    if-lez v5, :cond_2

    .line 35
    .line 36
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 37
    .line 38
    .line 39
    move-result-wide v3

    .line 40
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide v11

    .line 44
    const-wide/16 v13, 0x0

    .line 45
    .line 46
    cmp-long v15, v3, v13

    .line 47
    .line 48
    if-lez v15, :cond_1

    .line 49
    .line 50
    sub-long v15, v3, v11

    .line 51
    .line 52
    cmp-long v5, v15, v13

    .line 53
    .line 54
    if-lez v5, :cond_0

    .line 55
    .line 56
    invoke-virtual {v0, v3, v4, v11, v12}, Lcom/maxmpz/widget/player/SleepTimerBehavior;->В(JJ)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const-string v3, "-:--"

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    int-to-long v3, v5

    .line 65
    const-wide/16 v13, 0x3e8

    .line 66
    .line 67
    mul-long v3, v3, v13

    .line 68
    .line 69
    add-long/2addr v3, v11

    .line 70
    invoke-virtual {v0, v3, v4, v11, v12}, Lcom/maxmpz/widget/player/SleepTimerBehavior;->В(JJ)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    :goto_0
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    new-array v4, v6, [Ljava/lang/Object;

    .line 87
    .line 88
    aput-object v2, v4, v8

    .line 89
    .line 90
    aput-object v3, v4, v7

    .line 91
    .line 92
    invoke-virtual {v1, v10, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    new-array v4, v6, [Ljava/lang/Object;

    .line 110
    .line 111
    aput-object v2, v4, v8

    .line 112
    .line 113
    aput-object v3, v4, v7

    .line 114
    .line 115
    invoke-virtual {v1, v10, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    :goto_1
    iget-object v3, v0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->A:Lcom/maxmpz/widget/base/FastTextView;

    .line 120
    .line 121
    invoke-virtual {v3, v2}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    iget-object v2, v0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->B:Lcom/maxmpz/widget/player/RoundKnob;

    .line 125
    .line 126
    iget-wide v2, v2, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 127
    .line 128
    const-wide/high16 v4, 0x406e000000000000L    # 240.0

    .line 129
    .line 130
    mul-double v2, v2, v4

    .line 131
    .line 132
    invoke-static {v2, v3}, Lkotlin/math/MathKt;->B(D)I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    iget-object v3, v0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 137
    .line 138
    if-lez v2, :cond_3

    .line 139
    .line 140
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    new-array v4, v7, [Ljava/lang/Object;

    .line 145
    .line 146
    aput-object v2, v4, v8

    .line 147
    .line 148
    const v2, 0x7f0801eb

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v2, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {v3, v1}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_3
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v3, v1}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 164
    .line 165
    .line 166
    return-void
.end method

.method public final J0(Landroid/view/View;)I
    .locals 11

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v2, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    const v3, 0x7f0d0034

    .line 9
    .line 10
    .line 11
    iget-object v6, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->y:Lcom/maxmpz/widget/base/FastLayout;

    .line 12
    .line 13
    iget-object v7, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->x:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 14
    .line 15
    if-ne v0, v2, :cond_1

    .line 16
    .line 17
    iget-object v8, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->B:Lcom/maxmpz/widget/player/RoundKnob;

    .line 18
    .line 19
    iget-wide v4, v8, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 20
    .line 21
    const-wide/high16 v9, 0x406e000000000000L    # 240.0

    .line 22
    .line 23
    mul-double v4, v4, v9

    .line 24
    .line 25
    invoke-static {v4, v5}, Lkotlin/math/MathKt;->B(D)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-boolean v4, v7, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 30
    .line 31
    if-lez v0, :cond_0

    .line 32
    .line 33
    mul-int/lit8 v0, v0, 0x3c

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    :goto_0
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {v2, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    move v3, v0

    .line 46
    move-object v0, v2

    .line 47
    const v2, 0x7f0d00e4

    .line 48
    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    move-object v1, p0

    .line 52
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-boolean v0, v7, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 56
    .line 57
    sget-object v1, Lׅ/q20;->m:Lׅ/zh0;

    .line 58
    .line 59
    invoke-virtual {v1, v0}, Lׅ/hh;->у(Z)V

    .line 60
    .line 61
    .line 62
    iget-wide v0, v8, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 63
    .line 64
    mul-double v0, v0, v9

    .line 65
    .line 66
    invoke-static {v0, v1}, Lkotlin/math/MathKt;->B(D)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    sget-object v1, Lׅ/q20;->l:Lׅ/yf0;

    .line 71
    .line 72
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const v1, 0x7f0d0233

    .line 77
    .line 78
    .line 79
    if-eq v0, v1, :cond_3

    .line 80
    .line 81
    const v1, 0x7f0d0232

    .line 82
    .line 83
    .line 84
    if-ne v0, v1, :cond_2

    .line 85
    .line 86
    iget-boolean v4, v7, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 87
    .line 88
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {v0, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const/4 v3, 0x0

    .line 97
    const/4 v5, 0x0

    .line 98
    const v2, 0x7f0d00e4

    .line 99
    .line 100
    .line 101
    move-object v1, p0

    .line 102
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    const/4 v0, 0x1

    .line 107
    return v0

    .line 108
    :cond_3
    :goto_1
    instance-of v0, v6, Lcom/maxmpz/widget/base/В;

    .line 109
    .line 110
    if-eqz v0, :cond_4

    .line 111
    .line 112
    check-cast v6, Lcom/maxmpz/widget/base/В;

    .line 113
    .line 114
    invoke-virtual {v6}, Lcom/maxmpz/widget/base/В;->v1()V

    .line 115
    .line 116
    .line 117
    :cond_4
    const/4 v0, 0x2

    .line 118
    return v0
.end method

.method public final l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d009c

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SleepTimerBehavior;->B()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final onChangesEnded(Lcom/maxmpz/widget/player/RoundKnob;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onValueChanged(Lcom/maxmpz/widget/player/RoundKnob;DZ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SleepTimerBehavior;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->K:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->H:Lׅ/xj2;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->y:Lcom/maxmpz/widget/base/FastLayout;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final В(JJ)Ljava/lang/String;
    .locals 7

    .line 1
    const-wide/16 v4, 0x3e8

    .line 2
    .line 3
    const/high16 v6, 0x40000

    .line 4
    .line 5
    move-wide v0, p1

    .line 6
    move-wide v2, p3

    .line 7
    invoke-static/range {v0 .. v6}, Landroid/text/format/DateUtils;->getRelativeTimeSpanString(JJJI)Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string p2, "."

    .line 16
    .line 17
    const-string p3, ""

    .line 18
    .line 19
    invoke-static {p1, p2, p3}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sub-long p2, v0, v2

    .line 24
    .line 25
    const/16 p4, 0x3e8

    .line 26
    .line 27
    int-to-long v0, p4

    .line 28
    div-long/2addr p2, v0

    .line 29
    const-wide/16 v0, 0xe4c

    .line 30
    .line 31
    cmp-long p4, p2, v0

    .line 32
    .line 33
    if-lez p4, :cond_0

    .line 34
    .line 35
    const/16 p4, 0x3c

    .line 36
    .line 37
    int-to-long v0, p4

    .line 38
    div-long/2addr p2, v0

    .line 39
    div-long v2, p2, v0

    .line 40
    .line 41
    mul-long v2, v2, v0

    .line 42
    .line 43
    sub-long/2addr p2, v2

    .line 44
    const-wide/16 v0, 0x0

    .line 45
    .line 46
    cmp-long p4, p2, v0

    .line 47
    .line 48
    if-lez p4, :cond_0

    .line 49
    .line 50
    iget-object p4, p0, Lcom/maxmpz/widget/player/SleepTimerBehavior;->y:Lcom/maxmpz/widget/base/FastLayout;

    .line 51
    .line 52
    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object p4

    .line 56
    const v0, 0x7f0801eb

    .line 57
    .line 58
    .line 59
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {p4, v0, p2}, Lcom/maxmpz/utils/AUtils;->o(Landroid/content/Context;ILjava/lang/Object;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    const-string p3, " "

    .line 68
    .line 69
    invoke-static {p1, p3, p2}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    :cond_0
    return-object p1
.end method
