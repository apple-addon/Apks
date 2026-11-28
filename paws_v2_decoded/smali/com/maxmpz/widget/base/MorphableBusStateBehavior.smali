.class public final Lcom/maxmpz/widget/base/MorphableBusStateBehavior;
.super Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;
.source "_"


# instance fields
.field public final C:I

.field public final O:I

.field public final a:I

.field public final b:I

.field public c:Z

.field public final d:I

.field public final e:I

.field public final f:Lcom/maxmpz/widget/base/BusActionBehavior;

.field public final g:Ljava/lang/String;

.field public final h:I

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/CharSequence;

.field public final k:Z

.field public final l:Z

.field public final o:Ljava/lang/String;

.field public p:I

.field public О:I

.field public final С:I

.field public final о:I

.field public р:I

.field public final с:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 8

    const/4 v6, 0x1

    const/4 v7, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    .line 31
    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V
    .locals 4

    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    move-object p6, p5

    move p5, p4

    move p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    const/4 p7, 0x1

    .line 2
    iput-boolean p7, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->k:Z

    .line 3
    const-class v0, Lcom/maxmpz/widget/base/BusActionBehavior;

    const/4 v1, -0x1

    invoke-static {v0, p6, v1}, Lׅ/tt0;->p(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    move-result-object v0

    check-cast v0, Lcom/maxmpz/widget/base/BusActionBehavior;

    iput-object v0, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->f:Lcom/maxmpz/widget/base/BusActionBehavior;

    const/4 v2, 0x0

    if-eqz p3, :cond_0

    .line 4
    sget-object v3, Lׅ/m91;->a0:[I

    invoke-virtual {p2, p3, v3, p4, p5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    .line 5
    invoke-virtual {p2, p7, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->р:I

    const/4 p3, 0x2

    .line 6
    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->p:I

    const/4 p3, 0x3

    .line 7
    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->О:I

    const/4 p3, 0x4

    .line 8
    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p3

    iput p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->O:I

    const/4 p3, 0x5

    .line 9
    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p3

    iput p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->о:I

    const/4 p3, 0x6

    .line 10
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->o:Ljava/lang/String;

    const/4 p3, 0x7

    .line 11
    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->C:I

    const/16 p3, 0x8

    .line 12
    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->С:I

    const/16 p3, 0x9

    .line 13
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->i:Ljava/lang/String;

    .line 14
    invoke-virtual {p2, v2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->h:I

    const/16 p3, 0xa

    .line 15
    invoke-virtual {p2, p3, p7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    iput-boolean p3, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->l:Z

    .line 16
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_1

    .line 17
    :cond_0
    iget-object p2, p1, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B:Landroid/view/View;

    instance-of p3, p2, Lcom/maxmpz/widget/base/FastTextView;

    if-eqz p3, :cond_1

    check-cast p2, Lcom/maxmpz/widget/base/FastTextView;

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_2

    invoke-virtual {p2}, Lcom/maxmpz/widget/base/FastTextView;->e()I

    move-result v2

    :cond_2
    iput v2, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->h:I

    .line 18
    :goto_1
    iget p2, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 19
    iput p2, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->с:I

    .line 20
    iget p2, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    .line 21
    iput p2, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->a:I

    .line 22
    iget p2, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 23
    iput p2, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->b:I

    .line 24
    iget-object p2, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 25
    iput-object p2, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->g:Ljava/lang/String;

    .line 26
    iget p2, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->y:I

    .line 27
    iput p2, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->d:I

    .line 28
    iget p2, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->K:I

    .line 29
    iput p2, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->e:I

    .line 30
    invoke-virtual {p6}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object p2

    iput-object p2, p1, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->j:Ljava/lang/CharSequence;

    return-void
.end method


# virtual methods
.method public final А(Z)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->X:Lcom/maxmpz/widget/StateBus;

    .line 4
    .line 5
    iget v2, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->р:I

    .line 6
    .line 7
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    iget-object v3, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->i:Ljava/lang/String;

    .line 13
    .line 14
    iget-boolean v4, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->l:Z

    .line 15
    .line 16
    const/16 v5, 0x96

    .line 17
    .line 18
    const/4 v6, -0x1

    .line 19
    iget-boolean v7, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->k:Z

    .line 20
    .line 21
    iget-object v8, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->f:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 22
    .line 23
    iget-object v9, v0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B:Landroid/view/View;

    .line 24
    .line 25
    if-eqz v1, :cond_5

    .line 26
    .line 27
    instance-of v1, v9, Lׅ/pl;

    .line 28
    .line 29
    const/4 v10, 0x1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.ClickHandlerTarget.ExtendedSetEnabled"

    .line 33
    .line 34
    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    move-object v1, v9

    .line 38
    check-cast v1, Lׅ/pl;

    .line 39
    .line 40
    move/from16 v11, p1

    .line 41
    .line 42
    invoke-interface {v1, v10, v11}, Lׅ/pl;->K0(ZZ)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {v9, v10}, Landroid/view/View;->setEnabled(Z)V

    .line 47
    .line 48
    .line 49
    :goto_0
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->c:Z

    .line 50
    .line 51
    if-nez v1, :cond_4

    .line 52
    .line 53
    iget v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 54
    .line 55
    iget v11, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->О:I

    .line 56
    .line 57
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 58
    .line 59
    iput v11, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 60
    .line 61
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->O:I

    .line 62
    .line 63
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 64
    .line 65
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->о:I

    .line 66
    .line 67
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    .line 68
    .line 69
    iget-object v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->o:Ljava/lang/String;

    .line 70
    .line 71
    iput-object v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 72
    .line 73
    iput v2, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->O:I

    .line 74
    .line 75
    iput v2, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->о:I

    .line 76
    .line 77
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->C:I

    .line 78
    .line 79
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->y:I

    .line 80
    .line 81
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->С:I

    .line 82
    .line 83
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->K:I

    .line 84
    .line 85
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->p:I

    .line 86
    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    instance-of v1, v9, Lcom/maxmpz/widget/base/FastTextView;

    .line 90
    .line 91
    if-eqz v1, :cond_2

    .line 92
    .line 93
    move-object v1, v9

    .line 94
    check-cast v1, Lcom/maxmpz/widget/base/FastTextView;

    .line 95
    .line 96
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastTextView;->e()I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    iget v8, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->p:I

    .line 101
    .line 102
    if-eq v2, v8, :cond_2

    .line 103
    .line 104
    if-eqz v7, :cond_1

    .line 105
    .line 106
    invoke-virtual {v1, v8, v6, v5, v4}, Lcom/maxmpz/widget/base/FastTextView;->F(IIIZ)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_1
    invoke-virtual {v1, v8}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 111
    .line 112
    .line 113
    :cond_2
    :goto_1
    if-eqz v3, :cond_3

    .line 114
    .line 115
    invoke-virtual {v9, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    iput-boolean v10, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->c:Z

    .line 119
    .line 120
    :cond_4
    return-void

    .line 121
    :cond_5
    move/from16 v11, p1

    .line 122
    .line 123
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->c:Z

    .line 124
    .line 125
    if-eqz v1, :cond_a

    .line 126
    .line 127
    invoke-virtual {v9}, Landroid/view/View;->isPressed()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_6

    .line 132
    .line 133
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 134
    .line 135
    .line 136
    move-result-wide v14

    .line 137
    const/16 v18, 0x0

    .line 138
    .line 139
    const/16 v19, 0x0

    .line 140
    .line 141
    const-wide/16 v12, 0x0

    .line 142
    .line 143
    const/16 v16, 0x3

    .line 144
    .line 145
    const/16 v17, 0x0

    .line 146
    .line 147
    invoke-static/range {v12 .. v19}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v9, v1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 152
    .line 153
    .line 154
    :cond_6
    iget v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 155
    .line 156
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 157
    .line 158
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->b:I

    .line 159
    .line 160
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 161
    .line 162
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->с:I

    .line 163
    .line 164
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 165
    .line 166
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->a:I

    .line 167
    .line 168
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    .line 169
    .line 170
    iget-object v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->g:Ljava/lang/String;

    .line 171
    .line 172
    iput-object v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 173
    .line 174
    iput v2, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->O:I

    .line 175
    .line 176
    iput v2, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->о:I

    .line 177
    .line 178
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->d:I

    .line 179
    .line 180
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->y:I

    .line 181
    .line 182
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->e:I

    .line 183
    .line 184
    iput v1, v8, Lcom/maxmpz/widget/base/BusActionBehavior;->K:I

    .line 185
    .line 186
    iget v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->p:I

    .line 187
    .line 188
    if-eqz v1, :cond_8

    .line 189
    .line 190
    instance-of v1, v9, Lcom/maxmpz/widget/base/FastTextView;

    .line 191
    .line 192
    if-eqz v1, :cond_8

    .line 193
    .line 194
    move-object v1, v9

    .line 195
    check-cast v1, Lcom/maxmpz/widget/base/FastTextView;

    .line 196
    .line 197
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastTextView;->e()I

    .line 198
    .line 199
    .line 200
    move-result v8

    .line 201
    iget v10, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->h:I

    .line 202
    .line 203
    if-eq v8, v10, :cond_8

    .line 204
    .line 205
    if-eqz v7, :cond_7

    .line 206
    .line 207
    invoke-virtual {v1, v10, v6, v5, v4}, Lcom/maxmpz/widget/base/FastTextView;->F(IIIZ)V

    .line 208
    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_7
    invoke-virtual {v1, v10}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 212
    .line 213
    .line 214
    :cond_8
    :goto_2
    if-eqz v3, :cond_9

    .line 215
    .line 216
    iget-object v1, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->j:Ljava/lang/CharSequence;

    .line 217
    .line 218
    invoke-virtual {v9, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 219
    .line 220
    .line 221
    :cond_9
    iput-boolean v2, v0, Lcom/maxmpz/widget/base/MorphableBusStateBehavior;->c:Z

    .line 222
    .line 223
    :cond_a
    invoke-super/range {p0 .. p1}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->А(Z)V

    .line 224
    .line 225
    .line 226
    return-void
.end method
