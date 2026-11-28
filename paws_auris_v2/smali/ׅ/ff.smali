.class public final Lׅ/ff;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/nf;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/nf;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ff;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ff;->A:Lׅ/nf;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lׅ/ff;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ff;->A:Lׅ/nf;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v0, v1, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto/16 :goto_0

    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    const/4 v5, 0x0

    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v4, v0, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;->x:I

    .line 27
    .line 28
    if-ne v4, v2, :cond_2

    .line 29
    .line 30
    new-array v0, v3, [F

    .line 31
    .line 32
    fill-array-data v0, :array_0

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sget-object v4, Lׅ/r5;->В:Landroid/view/animation/LinearInterpolator;

    .line 40
    .line 41
    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 42
    .line 43
    .line 44
    new-instance v4, Lׅ/df;

    .line 45
    .line 46
    invoke-direct {v4, v1, v5, v5}, Lׅ/df;-><init>(Lׅ/nf;IB)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 50
    .line 51
    .line 52
    new-array v4, v3, [F

    .line 53
    .line 54
    fill-array-data v4, :array_1

    .line 55
    .line 56
    .line 57
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    sget-object v6, Lׅ/r5;->A:Lׅ/g30;

    .line 62
    .line 63
    invoke-virtual {v4, v6}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 64
    .line 65
    .line 66
    new-instance v6, Lׅ/df;

    .line 67
    .line 68
    invoke-direct {v6, v1, v2, v5}, Lׅ/df;-><init>(Lׅ/nf;IB)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v6}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 72
    .line 73
    .line 74
    new-instance v6, Landroid/animation/AnimatorSet;

    .line 75
    .line 76
    invoke-direct {v6}, Landroid/animation/AnimatorSet;-><init>()V

    .line 77
    .line 78
    .line 79
    new-array v3, v3, [Landroid/animation/Animator;

    .line 80
    .line 81
    aput-object v0, v3, v5

    .line 82
    .line 83
    aput-object v4, v3, v2

    .line 84
    .line 85
    invoke-virtual {v6, v3}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 86
    .line 87
    .line 88
    const-wide/16 v2, 0x96

    .line 89
    .line 90
    invoke-virtual {v6, v2, v3}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 91
    .line 92
    .line 93
    new-instance v0, Lׅ/cf;

    .line 94
    .line 95
    invoke-direct {v0, v1, v5}, Lׅ/cf;-><init>(Lׅ/nf;I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v6, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v6}, Landroid/animation/AnimatorSet;->start()V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    instance-of v6, v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 114
    .line 115
    if-eqz v6, :cond_3

    .line 116
    .line 117
    check-cast v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 118
    .line 119
    iget v4, v4, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 120
    .line 121
    add-int/2addr v2, v4

    .line 122
    :cond_3
    int-to-float v4, v2

    .line 123
    invoke-virtual {v0, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 124
    .line 125
    .line 126
    new-instance v0, Landroid/animation/ValueAnimator;

    .line 127
    .line 128
    invoke-direct {v0}, Landroid/animation/ValueAnimator;-><init>()V

    .line 129
    .line 130
    .line 131
    filled-new-array {v2, v5}, [I

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->setIntValues([I)V

    .line 136
    .line 137
    .line 138
    sget-object v4, Lׅ/r5;->B:Lׅ/g30;

    .line 139
    .line 140
    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 141
    .line 142
    .line 143
    const-wide/16 v4, 0xfa

    .line 144
    .line 145
    invoke-virtual {v0, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 146
    .line 147
    .line 148
    new-instance v4, Lׅ/cf;

    .line 149
    .line 150
    invoke-direct {v4, v1, v3}, Lׅ/cf;-><init>(Lׅ/nf;I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 154
    .line 155
    .line 156
    new-instance v3, Lׅ/df;

    .line 157
    .line 158
    invoke-direct {v3, v1, v2}, Lׅ/df;-><init>(Lׅ/nf;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 165
    .line 166
    .line 167
    :goto_0
    return-void

    .line 168
    :pswitch_0
    iget-object v0, v1, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 169
    .line 170
    if-eqz v0, :cond_7

    .line 171
    .line 172
    iget-object v0, v1, Lׅ/nf;->B:Landroid/content/Context;

    .line 173
    .line 174
    if-nez v0, :cond_4

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_4
    const-string v4, "window"

    .line 178
    .line 179
    invoke-virtual {v0, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    check-cast v0, Landroid/view/WindowManager;

    .line 184
    .line 185
    new-instance v4, Landroid/util/DisplayMetrics;

    .line 186
    .line 187
    invoke-direct {v4}, Landroid/util/DisplayMetrics;-><init>()V

    .line 188
    .line 189
    .line 190
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {v0, v4}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    .line 195
    .line 196
    .line 197
    iget v0, v4, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 198
    .line 199
    new-array v3, v3, [I

    .line 200
    .line 201
    iget-object v4, v1, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 202
    .line 203
    invoke-virtual {v4, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 204
    .line 205
    .line 206
    aget v2, v3, v2

    .line 207
    .line 208
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    add-int/2addr v3, v2

    .line 213
    sub-int/2addr v0, v3

    .line 214
    iget-object v2, v1, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 215
    .line 216
    invoke-virtual {v2}, Landroid/view/View;->getTranslationY()F

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    float-to-int v2, v2

    .line 221
    add-int/2addr v0, v2

    .line 222
    iget v2, v1, Lׅ/nf;->К:I

    .line 223
    .line 224
    if-lt v0, v2, :cond_5

    .line 225
    .line 226
    goto :goto_1

    .line 227
    :cond_5
    iget-object v2, v1, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 228
    .line 229
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    instance-of v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 234
    .line 235
    if-nez v3, :cond_6

    .line 236
    .line 237
    sget-object v0, Lׅ/nf;->р:Ljava/lang/String;

    .line 238
    .line 239
    const-string v1, "Unable to apply gesture inset because layout params are not MarginLayoutParams"

    .line 240
    .line 241
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 242
    .line 243
    .line 244
    goto :goto_1

    .line 245
    :cond_6
    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 246
    .line 247
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 248
    .line 249
    iget v4, v1, Lׅ/nf;->К:I

    .line 250
    .line 251
    sub-int/2addr v4, v0

    .line 252
    add-int/2addr v4, v3

    .line 253
    iput v4, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 254
    .line 255
    iget-object v0, v1, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 256
    .line 257
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 258
    .line 259
    .line 260
    :cond_7
    :goto_1
    return-void

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    :array_1
    .array-data 4
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
    .end array-data
.end method
