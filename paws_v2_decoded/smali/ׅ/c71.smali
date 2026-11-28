.class public final Lׅ/c71;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic A:Lׅ/d71;

.field public final synthetic B:Landroid/view/View;

.field public final synthetic X:I


# direct methods
.method public constructor <init>(Landroid/view/View;Lׅ/d71;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/c71;->B:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/c71;->A:Lׅ/d71;

    .line 7
    .line 8
    iput p3, p0, Lׅ/c71;->X:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/c71;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lׅ/c71;->A:Lׅ/d71;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lׅ/d71;->A(Landroid/view/View;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget v3, p0, Lׅ/c71;->X:I

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    iget v0, v1, Lׅ/d71;->A:I

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    iput v3, v1, Lׅ/d71;->A:I

    .line 26
    .line 27
    :cond_0
    return v4

    .line 28
    :cond_1
    iget-object v2, v1, Lׅ/d71;->X:Lׅ/e5;

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {v2}, Lׅ/e5;->H()Lׅ/e5;

    .line 33
    .line 34
    .line 35
    :cond_2
    iget v2, v1, Lׅ/d71;->y:I

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget v2, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 44
    .line 45
    iput v2, v1, Lׅ/d71;->y:I

    .line 46
    .line 47
    :cond_3
    iget v2, v1, Lׅ/d71;->x:I

    .line 48
    .line 49
    if-nez v2, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    iput v2, v1, Lׅ/d71;->x:I

    .line 56
    .line 57
    if-ne v3, v4, :cond_5

    .line 58
    .line 59
    iput v4, v1, Lׅ/d71;->K:I

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    iput v4, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    if-ne v3, v4, :cond_5

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iget v2, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 78
    .line 79
    iput v2, v1, Lׅ/d71;->K:I

    .line 80
    .line 81
    :cond_5
    :goto_0
    iget v2, v1, Lׅ/d71;->x:I

    .line 82
    .line 83
    iget v3, v1, Lׅ/d71;->K:I

    .line 84
    .line 85
    const/4 v5, 0x0

    .line 86
    if-ne v2, v3, :cond_6

    .line 87
    .line 88
    iput v5, v1, Lׅ/d71;->x:I

    .line 89
    .line 90
    iput v5, v1, Lׅ/d71;->y:I

    .line 91
    .line 92
    return v4

    .line 93
    :cond_6
    const-class v2, Landroid/widget/ListView;

    .line 94
    .line 95
    const/4 v3, 0x0

    .line 96
    invoke-static {v0, v2, v3}, Lcom/maxmpz/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    check-cast v2, Landroid/widget/ListView;

    .line 101
    .line 102
    if-eqz v2, :cond_7

    .line 103
    .line 104
    invoke-virtual {v2, v5}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 105
    .line 106
    .line 107
    :cond_7
    iput-boolean v5, v1, Lׅ/d71;->P:Z

    .line 108
    .line 109
    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    .line 110
    .line 111
    invoke-direct {v2}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 112
    .line 113
    .line 114
    new-instance v4, Lׅ/k51;

    .line 115
    .line 116
    invoke-direct {v4, v1, v0, v2}, Lׅ/k51;-><init>(Lׅ/d71;Landroid/view/View;Landroid/view/animation/DecelerateInterpolator;)V

    .line 117
    .line 118
    .line 119
    const/16 v0, 0x12c

    .line 120
    .line 121
    int-to-long v6, v0

    .line 122
    invoke-virtual {v4, v6, v7}, Lׅ/e5;->X(J)V

    .line 123
    .line 124
    .line 125
    iput-object v4, v1, Lׅ/d71;->X:Lׅ/e5;

    .line 126
    .line 127
    iget-object v0, v1, Lׅ/d71;->B:Lcom/maxmpz/audioplayer/preference/PrefBase;

    .line 128
    .line 129
    if-eqz v0, :cond_b

    .line 130
    .line 131
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    instance-of v1, v0, Lׅ/f71;

    .line 140
    .line 141
    if-nez v1, :cond_8

    .line 142
    .line 143
    move-object v0, v3

    .line 144
    goto :goto_1

    .line 145
    :cond_8
    check-cast v0, Lׅ/f71;

    .line 146
    .line 147
    invoke-interface {v0}, Lׅ/f71;->getPrefHost()Lׅ/g71;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    :goto_1
    instance-of v1, v0, Lׅ/no1;

    .line 152
    .line 153
    if-eqz v1, :cond_9

    .line 154
    .line 155
    move-object v3, v0

    .line 156
    check-cast v3, Lׅ/no1;

    .line 157
    .line 158
    :cond_9
    if-eqz v3, :cond_a

    .line 159
    .line 160
    invoke-virtual {v3}, Lׅ/no1;->W()V

    .line 161
    .line 162
    .line 163
    :cond_a
    return v5

    .line 164
    :cond_b
    const-string v0, "pref"

    .line 165
    .line 166
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw v3
.end method
