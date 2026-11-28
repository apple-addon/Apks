.class public final Lׅ/xo;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/xo;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/xo;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 10

    .line 1
    iget v0, p0, Lׅ/xo;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/xo;->A:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    .line 11
    .line 12
    iget-object v0, v2, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    goto/16 :goto_5

    .line 21
    .line 22
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    instance-of v5, v4, Lcom/maxmpz/widget/base/В;

    .line 27
    .line 28
    if-eqz v5, :cond_1

    .line 29
    .line 30
    check-cast v4, Lcom/maxmpz/widget/base/В;

    .line 31
    .line 32
    iget-boolean v4, v4, Lcom/maxmpz/widget/base/В;->b0:Z

    .line 33
    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    goto/16 :goto_5

    .line 37
    .line 38
    :cond_1
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->p()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р()Lcom/maxmpz/widget/base/FastLayout;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    iget v5, v2, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->n:I

    .line 46
    .line 47
    const/high16 v6, -0x80000000

    .line 48
    .line 49
    iput v6, v2, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->n:I

    .line 50
    .line 51
    const v7, 0x7f0d03b6

    .line 52
    .line 53
    .line 54
    const-class v8, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 55
    .line 56
    const/4 v9, 0x0

    .line 57
    if-eqz v4, :cond_7

    .line 58
    .line 59
    if-ne v5, v6, :cond_2

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    iget v0, v4, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 63
    .line 64
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    sub-int/2addr v0, v6

    .line 69
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    sub-int v5, v0, v5

    .line 74
    .line 75
    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    invoke-virtual {v4}, Landroid/view/View;->getScrollY()I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    sub-int/2addr v0, v5

    .line 88
    if-nez v0, :cond_3

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_3
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р()Lcom/maxmpz/widget/base/FastLayout;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    if-nez v2, :cond_4

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_4
    instance-of v5, v2, Lׅ/k61;

    .line 99
    .line 100
    if-eqz v5, :cond_5

    .line 101
    .line 102
    move-object v9, v2

    .line 103
    check-cast v9, Lׅ/k61;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_5
    invoke-static {v8, v2, v7}, Lׅ/tt0;->р(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    move-object v9, v2

    .line 111
    check-cast v9, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 112
    .line 113
    :goto_0
    if-eqz v9, :cond_6

    .line 114
    .line 115
    neg-int v0, v0

    .line 116
    int-to-float v0, v0

    .line 117
    const/4 v2, 0x0

    .line 118
    invoke-interface {v9, v2, v0, v1}, Lׅ/k61;->В(FFZ)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_6
    invoke-virtual {v4, v1, v0}, Landroid/view/View;->scrollBy(II)V

    .line 123
    .line 124
    .line 125
    :goto_1
    const/4 v1, 0x1

    .line 126
    goto :goto_4

    .line 127
    :cond_7
    :goto_2
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р()Lcom/maxmpz/widget/base/FastLayout;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    if-nez v2, :cond_8

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_8
    instance-of v4, v2, Lׅ/k61;

    .line 135
    .line 136
    if-eqz v4, :cond_9

    .line 137
    .line 138
    move-object v9, v2

    .line 139
    check-cast v9, Lׅ/k61;

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_9
    invoke-static {v8, v2, v7}, Lׅ/tt0;->р(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    move-object v9, v2

    .line 147
    check-cast v9, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 148
    .line 149
    :goto_3
    if-eqz v9, :cond_a

    .line 150
    .line 151
    new-instance v2, Lׅ/Н;

    .line 152
    .line 153
    const/16 v4, 0x15

    .line 154
    .line 155
    invoke-direct {v2, v4, v9}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    const-wide/16 v4, 0x190

    .line 159
    .line 160
    invoke-virtual {v0, v2, v4, v5}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 161
    .line 162
    .line 163
    :cond_a
    :goto_4
    xor-int/2addr v3, v1

    .line 164
    :goto_5
    return v3

    .line 165
    :pswitch_0
    check-cast v2, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 166
    .line 167
    invoke-virtual {v2, v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->P(I)V

    .line 168
    .line 169
    .line 170
    return v3

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
