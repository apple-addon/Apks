.class public final Lׅ/ut;
.super Lׅ/zt;
.source "_"


# instance fields
.field public A:Lׅ/i7;

.field public final B:Z

.field public А:Z


# direct methods
.method public constructor <init>(Lׅ/ow1;Z)V
    .locals 1

    .line 1
    const-string v0, "operation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lׅ/zt;-><init>(Lׅ/ow1;)V

    .line 7
    .line 8
    .line 9
    iput-boolean p2, p0, Lׅ/ut;->B:Z

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final x(Landroid/content/Context;)Lׅ/i7;
    .locals 8

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lׅ/ut;->А:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/ut;->A:Lׅ/i7;

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/zt;->В:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lׅ/ow1;

    .line 16
    .line 17
    iget-object v1, v0, Lׅ/ow1;->А:Landroidx/fragment/app/B;

    .line 18
    .line 19
    iget v0, v0, Lׅ/ow1;->В:I

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x1

    .line 24
    if-ne v0, v2, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    :goto_0
    iget-object v2, v1, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 30
    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    iget v5, v2, Lׅ/l70;->Х:I

    .line 36
    .line 37
    :goto_1
    iget-boolean v6, p0, Lׅ/ut;->B:Z

    .line 38
    .line 39
    if-eqz v6, :cond_6

    .line 40
    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    :goto_2
    const/4 v2, 0x0

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    iget v2, v2, Lׅ/l70;->A:I

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    if-nez v2, :cond_5

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_5
    iget v2, v2, Lׅ/l70;->х:I

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_6
    if-eqz v0, :cond_8

    .line 57
    .line 58
    if-nez v2, :cond_7

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_7
    iget v2, v2, Lׅ/l70;->B:I

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_8
    if-nez v2, :cond_9

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_9
    iget v2, v2, Lׅ/l70;->А:I

    .line 68
    .line 69
    :goto_3
    invoke-virtual {v1, v3, v3, v3, v3}, Landroidx/fragment/app/B;->K(IIII)V

    .line 70
    .line 71
    .line 72
    iget-object v3, v1, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 73
    .line 74
    const/4 v6, 0x0

    .line 75
    if-eqz v3, :cond_a

    .line 76
    .line 77
    const v7, 0x7f0d04ee

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v7}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    if-eqz v3, :cond_a

    .line 85
    .line 86
    iget-object v3, v1, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 87
    .line 88
    invoke-virtual {v3, v7, v6}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_a
    iget-object v1, v1, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 92
    .line 93
    if-eqz v1, :cond_b

    .line 94
    .line 95
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getLayoutTransition()Landroid/animation/LayoutTransition;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    if-eqz v1, :cond_b

    .line 100
    .line 101
    goto/16 :goto_7

    .line 102
    .line 103
    :cond_b
    if-nez v2, :cond_16

    .line 104
    .line 105
    if-eqz v5, :cond_16

    .line 106
    .line 107
    const/16 v1, 0x1001

    .line 108
    .line 109
    if-eq v5, v1, :cond_14

    .line 110
    .line 111
    const/16 v1, 0x2002

    .line 112
    .line 113
    if-eq v5, v1, :cond_12

    .line 114
    .line 115
    const/16 v1, 0x2005

    .line 116
    .line 117
    if-eq v5, v1, :cond_10

    .line 118
    .line 119
    const/16 v1, 0x1003

    .line 120
    .line 121
    if-eq v5, v1, :cond_e

    .line 122
    .line 123
    const/16 v1, 0x1004

    .line 124
    .line 125
    if-eq v5, v1, :cond_c

    .line 126
    .line 127
    const/4 v0, -0x1

    .line 128
    const/4 v2, -0x1

    .line 129
    goto :goto_5

    .line 130
    :cond_c
    if-eqz v0, :cond_d

    .line 131
    .line 132
    const v0, 0x10100b8

    .line 133
    .line 134
    .line 135
    invoke-static {p1, v0}, Lׅ/vs;->i(Landroid/content/Context;I)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    :goto_4
    move v2, v0

    .line 140
    goto :goto_5

    .line 141
    :cond_d
    const v0, 0x10100b9

    .line 142
    .line 143
    .line 144
    invoke-static {p1, v0}, Lׅ/vs;->i(Landroid/content/Context;I)I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    goto :goto_4

    .line 149
    :cond_e
    if-eqz v0, :cond_f

    .line 150
    .line 151
    const v0, 0x7f050005

    .line 152
    .line 153
    .line 154
    const v2, 0x7f050005

    .line 155
    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_f
    const v0, 0x7f050006

    .line 159
    .line 160
    .line 161
    const v2, 0x7f050006

    .line 162
    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_10
    if-eqz v0, :cond_11

    .line 166
    .line 167
    const v0, 0x10100ba

    .line 168
    .line 169
    .line 170
    invoke-static {p1, v0}, Lׅ/vs;->i(Landroid/content/Context;I)I

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    goto :goto_4

    .line 175
    :cond_11
    const v0, 0x10100bb

    .line 176
    .line 177
    .line 178
    invoke-static {p1, v0}, Lׅ/vs;->i(Landroid/content/Context;I)I

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    goto :goto_4

    .line 183
    :cond_12
    if-eqz v0, :cond_13

    .line 184
    .line 185
    const v0, 0x7f050003

    .line 186
    .line 187
    .line 188
    const v2, 0x7f050003

    .line 189
    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_13
    const v0, 0x7f050004

    .line 193
    .line 194
    .line 195
    const v2, 0x7f050004

    .line 196
    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_14
    if-eqz v0, :cond_15

    .line 200
    .line 201
    const v0, 0x7f050007

    .line 202
    .line 203
    .line 204
    const v2, 0x7f050007

    .line 205
    .line 206
    .line 207
    goto :goto_5

    .line 208
    :cond_15
    const v0, 0x7f050008

    .line 209
    .line 210
    .line 211
    const v2, 0x7f050008

    .line 212
    .line 213
    .line 214
    :cond_16
    :goto_5
    if-eqz v2, :cond_19

    .line 215
    .line 216
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    const-string v1, "anim"

    .line 225
    .line 226
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_17

    .line 231
    .line 232
    :try_start_0
    invoke-static {p1, v2}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    if-eqz v1, :cond_19

    .line 237
    .line 238
    new-instance v3, Lׅ/i7;

    .line 239
    .line 240
    const/16 v5, 0x11

    .line 241
    .line 242
    const/4 v7, 0x0

    .line 243
    invoke-direct {v3, v5, v1, v7}, Lׅ/i7;-><init>(ILjava/lang/Object;Z)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 244
    .line 245
    .line 246
    :goto_6
    move-object v6, v3

    .line 247
    goto :goto_7

    .line 248
    :catch_0
    move-exception p1

    .line 249
    throw p1

    .line 250
    :catch_1
    :cond_17
    :try_start_1
    invoke-static {p1, v2}, Landroid/animation/AnimatorInflater;->loadAnimator(Landroid/content/Context;I)Landroid/animation/Animator;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    if-eqz v1, :cond_19

    .line 255
    .line 256
    new-instance v3, Lׅ/i7;

    .line 257
    .line 258
    invoke-direct {v3, v1}, Lׅ/i7;-><init>(Landroid/animation/Animator;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_2

    .line 259
    .line 260
    .line 261
    goto :goto_6

    .line 262
    :catch_2
    move-exception v1

    .line 263
    if-nez v0, :cond_18

    .line 264
    .line 265
    invoke-static {p1, v2}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    if-eqz p1, :cond_19

    .line 270
    .line 271
    new-instance v6, Lׅ/i7;

    .line 272
    .line 273
    const/16 v0, 0x11

    .line 274
    .line 275
    const/4 v1, 0x0

    .line 276
    invoke-direct {v6, v0, p1, v1}, Lׅ/i7;-><init>(ILjava/lang/Object;Z)V

    .line 277
    .line 278
    .line 279
    goto :goto_7

    .line 280
    :cond_18
    throw v1

    .line 281
    :cond_19
    :goto_7
    iput-object v6, p0, Lׅ/ut;->A:Lׅ/i7;

    .line 282
    .line 283
    iput-boolean v4, p0, Lׅ/ut;->А:Z

    .line 284
    .line 285
    return-object v6
.end method
