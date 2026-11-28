.class public final Lׅ/df;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/Handler$Callback;


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 9

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    if-eq v0, v3, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/mf;

    .line 14
    .line 15
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 16
    .line 17
    iget-object v4, v0, Lׅ/mf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 18
    .line 19
    iget-object v5, v0, Lׅ/mf;->Н:Landroid/view/accessibility/AccessibilityManager;

    .line 20
    .line 21
    if-nez v5, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {v5, v3}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    if-eqz v5, :cond_4

    .line 29
    .line 30
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_4

    .line 35
    .line 36
    :goto_0
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-nez v5, :cond_4

    .line 41
    .line 42
    iget v4, v4, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;->x:I

    .line 43
    .line 44
    if-ne v4, v3, :cond_2

    .line 45
    .line 46
    new-array v1, v1, [F

    .line 47
    .line 48
    fill-array-data v1, :array_0

    .line 49
    .line 50
    .line 51
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    sget-object v4, Lׅ/u5;->В:Landroid/view/animation/LinearInterpolator;

    .line 56
    .line 57
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 58
    .line 59
    .line 60
    new-instance v4, Lׅ/cf;

    .line 61
    .line 62
    invoke-direct {v4, v0, v2, v2}, Lׅ/cf;-><init>(Lׅ/mf;IB)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 66
    .line 67
    .line 68
    const-wide/16 v4, 0x4b

    .line 69
    .line 70
    invoke-virtual {v1, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 71
    .line 72
    .line 73
    new-instance v2, Lׅ/bf;

    .line 74
    .line 75
    invoke-direct {v2, v0, p1, v3}, Lׅ/bf;-><init>(Lׅ/mf;II)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 82
    .line 83
    .line 84
    return v3

    .line 85
    :cond_2
    new-instance v1, Landroid/animation/ValueAnimator;

    .line 86
    .line 87
    invoke-direct {v1}, Landroid/animation/ValueAnimator;-><init>()V

    .line 88
    .line 89
    .line 90
    iget-object v4, v0, Lׅ/mf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 91
    .line 92
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    instance-of v6, v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 101
    .line 102
    if-eqz v6, :cond_3

    .line 103
    .line 104
    check-cast v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 105
    .line 106
    iget v4, v4, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 107
    .line 108
    add-int/2addr v5, v4

    .line 109
    :cond_3
    filled-new-array {v2, v5}, [I

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->setIntValues([I)V

    .line 114
    .line 115
    .line 116
    sget-object v4, Lׅ/u5;->B:Lׅ/s40;

    .line 117
    .line 118
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 119
    .line 120
    .line 121
    const-wide/16 v4, 0xfa

    .line 122
    .line 123
    invoke-virtual {v1, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 124
    .line 125
    .line 126
    new-instance v4, Lׅ/bf;

    .line 127
    .line 128
    const/4 v5, 0x3

    .line 129
    invoke-direct {v4, v0, p1, v5}, Lׅ/bf;-><init>(Lׅ/mf;II)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 133
    .line 134
    .line 135
    new-instance p1, Lׅ/cf;

    .line 136
    .line 137
    invoke-direct {p1, v0, v5, v2}, Lׅ/cf;-><init>(Lׅ/mf;IB)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 144
    .line 145
    .line 146
    return v3

    .line 147
    :cond_4
    invoke-virtual {v0}, Lׅ/mf;->А()V

    .line 148
    .line 149
    .line 150
    return v3

    .line 151
    :cond_5
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast p1, Lׅ/mf;

    .line 154
    .line 155
    iget-object v0, p1, Lׅ/mf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 156
    .line 157
    iget-object v4, p1, Lׅ/mf;->В:Landroid/view/ViewGroup;

    .line 158
    .line 159
    new-instance v5, Lׅ/jf;

    .line 160
    .line 161
    invoke-direct {v5, p1}, Lׅ/jf;-><init>(Lׅ/mf;)V

    .line 162
    .line 163
    .line 164
    iput-object v5, v0, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;->A:Lׅ/jf;

    .line 165
    .line 166
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    if-nez v5, :cond_a

    .line 171
    .line 172
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    instance-of v6, v5, Lׅ/dq;

    .line 177
    .line 178
    if-eqz v6, :cond_8

    .line 179
    .line 180
    check-cast v5, Lׅ/dq;

    .line 181
    .line 182
    new-instance v6, Lcom/google/android/material/snackbar/BaseTransientBottomBar$Behavior;

    .line 183
    .line 184
    invoke-direct {v6}, Lcom/google/android/material/snackbar/BaseTransientBottomBar$Behavior;-><init>()V

    .line 185
    .line 186
    .line 187
    iget-object v7, v6, Lcom/google/android/material/snackbar/BaseTransientBottomBar$Behavior;->x:Lׅ/c5;

    .line 188
    .line 189
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    iget-object v8, p1, Lׅ/mf;->H:Lׅ/hf;

    .line 193
    .line 194
    iput-object v8, v7, Lׅ/c5;->A:Ljava/lang/Object;

    .line 195
    .line 196
    new-instance v7, Lׅ/ff;

    .line 197
    .line 198
    invoke-direct {v7, p1}, Lׅ/ff;-><init>(Lׅ/mf;)V

    .line 199
    .line 200
    .line 201
    iput-object v7, v6, Lcom/google/android/material/behavior/SwipeDismissBehavior;->B:Lׅ/ff;

    .line 202
    .line 203
    iget-object v7, v5, Lׅ/dq;->В:Lׅ/aq;

    .line 204
    .line 205
    if-eq v7, v6, :cond_7

    .line 206
    .line 207
    if-eqz v7, :cond_6

    .line 208
    .line 209
    invoke-virtual {v7}, Lׅ/aq;->х()V

    .line 210
    .line 211
    .line 212
    :cond_6
    iput-object v6, v5, Lׅ/dq;->В:Lׅ/aq;

    .line 213
    .line 214
    iput-boolean v3, v5, Lׅ/dq;->B:Z

    .line 215
    .line 216
    :cond_7
    invoke-virtual {p1}, Lׅ/mf;->B()Landroid/view/View;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    if-nez v6, :cond_8

    .line 221
    .line 222
    const/16 v6, 0x50

    .line 223
    .line 224
    iput v6, v5, Lׅ/dq;->X:I

    .line 225
    .line 226
    :cond_8
    invoke-virtual {p1}, Lׅ/mf;->B()Landroid/view/View;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    if-nez v5, :cond_9

    .line 231
    .line 232
    goto :goto_1

    .line 233
    :cond_9
    new-array v2, v1, [I

    .line 234
    .line 235
    invoke-virtual {p1}, Lׅ/mf;->B()Landroid/view/View;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    invoke-virtual {v5, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 240
    .line 241
    .line 242
    aget v2, v2, v3

    .line 243
    .line 244
    new-array v1, v1, [I

    .line 245
    .line 246
    invoke-virtual {v4, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 247
    .line 248
    .line 249
    aget v1, v1, v3

    .line 250
    .line 251
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    add-int/2addr v5, v1

    .line 256
    sub-int v2, v5, v2

    .line 257
    .line 258
    :goto_1
    iput v2, p1, Lׅ/mf;->K:I

    .line 259
    .line 260
    invoke-virtual {p1}, Lׅ/mf;->Х()V

    .line 261
    .line 262
    .line 263
    const/4 v1, 0x4

    .line 264
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v4, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 268
    .line 269
    .line 270
    :cond_a
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 271
    .line 272
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-eqz v1, :cond_b

    .line 277
    .line 278
    invoke-virtual {p1}, Lׅ/mf;->х()V

    .line 279
    .line 280
    .line 281
    return v3

    .line 282
    :cond_b
    new-instance v1, Lׅ/ff;

    .line 283
    .line 284
    invoke-direct {v1, p1}, Lׅ/ff;-><init>(Lׅ/mf;)V

    .line 285
    .line 286
    .line 287
    iput-object v1, v0, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;->B:Lׅ/ff;

    .line 288
    .line 289
    return v3

    .line 290
    nop

    .line 291
    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method
