.class public final Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;
.super Lcom/maxmpz/widget/list/PowerListTransitionBase;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/list/TransType$TransTypeItemToHeader;
.implements Lׅ/v22;


# instance fields
.field public A:Landroid/view/View;

.field public H:Landroid/graphics/Rect;

.field public K:I

.field public P:Lׅ/s51;

.field public X:Lcom/maxmpz/widget/base/FastTextView;

.field public x:Lcom/maxmpz/widget/base/FastButton;

.field public y:Lׅ/nm1;

.field public Р:Lׅ/ct;

.field public р:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static Х(Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;Lׅ/aj0;Lׅ/a61;)Landroid/view/View;
    .locals 9

    .line 1
    iget-object v0, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto/16 :goto_5

    .line 7
    .line 8
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    goto/16 :goto_5

    .line 15
    .line 16
    :cond_1
    if-eq v2, p0, :cond_2

    .line 17
    .line 18
    instance-of v3, v2, Lcom/maxmpz/widget/list/PowerList;

    .line 19
    .line 20
    if-eqz v3, :cond_12

    .line 21
    .line 22
    check-cast v2, Lcom/maxmpz/widget/list/PowerList;

    .line 23
    .line 24
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eq v2, p0, :cond_2

    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_2
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 33
    .line 34
    invoke-virtual {v2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget-object v2, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 39
    .line 40
    iget v2, v2, Lׅ/p9;->В:I

    .line 41
    .line 42
    const/4 v3, -0x1

    .line 43
    if-ne v2, v3, :cond_3

    .line 44
    .line 45
    goto/16 :goto_5

    .line 46
    .line 47
    :cond_3
    invoke-virtual {p1, v2}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    if-eqz v4, :cond_12

    .line 52
    .line 53
    invoke-virtual {v4}, Lׅ/bj0;->A()Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_4

    .line 58
    .line 59
    goto/16 :goto_5

    .line 60
    .line 61
    :cond_4
    iget-object v5, p2, Lׅ/aj0;->B:Lׅ/p9;

    .line 62
    .line 63
    iget v5, v5, Lׅ/p9;->В:I

    .line 64
    .line 65
    instance-of v6, p2, Lׅ/k0;

    .line 66
    .line 67
    if-eqz v6, :cond_5

    .line 68
    .line 69
    move-object v7, p2

    .line 70
    check-cast v7, Lׅ/k0;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_5
    move-object v7, v1

    .line 74
    :goto_0
    if-eqz v7, :cond_6

    .line 75
    .line 76
    iget-object v7, v7, Lׅ/k0;->O:Lׅ/xk;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_6
    move-object v7, v1

    .line 80
    :goto_1
    if-nez v7, :cond_7

    .line 81
    .line 82
    goto/16 :goto_5

    .line 83
    .line 84
    :cond_7
    iget-object v7, v7, Lׅ/xk;->p:Lׅ/s51;

    .line 85
    .line 86
    invoke-virtual {v7, v5}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    if-eqz v5, :cond_12

    .line 91
    .line 92
    invoke-virtual {v5}, Lׅ/bj0;->A()Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-eqz v7, :cond_8

    .line 97
    .line 98
    goto/16 :goto_5

    .line 99
    .line 100
    :cond_8
    invoke-virtual {v5}, Lׅ/bj0;->A()Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-eqz v7, :cond_9

    .line 105
    .line 106
    goto/16 :goto_5

    .line 107
    .line 108
    :cond_9
    iget v7, v5, Lׅ/bj0;->A:I

    .line 109
    .line 110
    if-ltz v7, :cond_12

    .line 111
    .line 112
    iget v7, v5, Lׅ/bj0;->А:I

    .line 113
    .line 114
    if-ltz v7, :cond_12

    .line 115
    .line 116
    iget v7, v5, Lׅ/bj0;->В:I

    .line 117
    .line 118
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    if-gt v7, v8, :cond_12

    .line 123
    .line 124
    iget v5, v5, Lׅ/bj0;->B:I

    .line 125
    .line 126
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    if-gt v5, v7, :cond_12

    .line 131
    .line 132
    iput-object v1, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 133
    .line 134
    new-instance v5, Lׅ/ct;

    .line 135
    .line 136
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 137
    .line 138
    .line 139
    iget v7, p1, Lׅ/s51;->В:I

    .line 140
    .line 141
    iput v7, v5, Lׅ/ct;->А:I

    .line 142
    .line 143
    iget v7, p1, Lׅ/s51;->А:I

    .line 144
    .line 145
    iput v7, v5, Lׅ/ct;->B:I

    .line 146
    .line 147
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    iput p0, v5, Lׅ/ct;->В:I

    .line 152
    .line 153
    if-eqz v6, :cond_a

    .line 154
    .line 155
    check-cast p2, Lׅ/k0;

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_a
    move-object p2, v1

    .line 159
    :goto_2
    if-eqz p2, :cond_b

    .line 160
    .line 161
    iget-object p0, p2, Lׅ/k0;->O:Lׅ/xk;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_b
    move-object p0, v1

    .line 165
    :goto_3
    if-nez p0, :cond_c

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_c
    iget p1, p1, Lׅ/s51;->А:I

    .line 169
    .line 170
    iget-object p2, p0, Lׅ/xk;->p:Lׅ/s51;

    .line 171
    .line 172
    instance-of v6, v0, Lׅ/d61;

    .line 173
    .line 174
    if-eqz v6, :cond_d

    .line 175
    .line 176
    move-object v6, v0

    .line 177
    check-cast v6, Lׅ/d61;

    .line 178
    .line 179
    const/4 v7, -0x2

    .line 180
    invoke-interface {v6, v7}, Lׅ/d61;->A(I)V

    .line 181
    .line 182
    .line 183
    :cond_d
    iput-object v5, p0, Lׅ/xk;->K:Lׅ/ct;

    .line 184
    .line 185
    iget-object v5, p2, Lׅ/s51;->A:Landroid/view/View;

    .line 186
    .line 187
    if-eq v0, v5, :cond_e

    .line 188
    .line 189
    invoke-virtual {p2, v0, p1}, Lׅ/s51;->A(Landroid/view/View;I)V

    .line 190
    .line 191
    .line 192
    :cond_e
    invoke-virtual {p2, v2}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p1, v4}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 197
    .line 198
    .line 199
    iget p1, p0, Lׅ/xk;->A:I

    .line 200
    .line 201
    if-eq p1, v3, :cond_f

    .line 202
    .line 203
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    instance-of v2, p1, Lׅ/vx1;

    .line 208
    .line 209
    if-eqz v2, :cond_f

    .line 210
    .line 211
    check-cast p1, Lׅ/vx1;

    .line 212
    .line 213
    iput-object p1, p0, Lׅ/xk;->О:Lׅ/vx1;

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_f
    iput-object v1, p0, Lׅ/xk;->О:Lׅ/vx1;

    .line 217
    .line 218
    :goto_4
    const/4 p1, 0x0

    .line 219
    iput p1, p0, Lׅ/xk;->р:I

    .line 220
    .line 221
    instance-of p0, p3, Lׅ/md;

    .line 222
    .line 223
    if-eqz p0, :cond_11

    .line 224
    .line 225
    check-cast p3, Lׅ/md;

    .line 226
    .line 227
    iget-object p0, p3, Lׅ/md;->O:Lׅ/ld;

    .line 228
    .line 229
    iget-object p1, p2, Lׅ/s51;->A:Landroid/view/View;

    .line 230
    .line 231
    instance-of v1, p1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 232
    .line 233
    if-eqz v1, :cond_10

    .line 234
    .line 235
    move-object v1, p1

    .line 236
    check-cast v1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 237
    .line 238
    iget-object p3, p3, Lׅ/md;->О:Lׅ/j;

    .line 239
    .line 240
    iget p2, p2, Lׅ/s51;->В:I

    .line 241
    .line 242
    iget v2, p0, Lׅ/ld;->Х:I

    .line 243
    .line 244
    invoke-virtual {v1, p3, p2, v2}, Lcom/maxmpz/widget/player/list/AAItemView;->w1(Lׅ/j;II)V

    .line 245
    .line 246
    .line 247
    :cond_10
    instance-of p2, p1, Lׅ/f61;

    .line 248
    .line 249
    if-eqz p2, :cond_11

    .line 250
    .line 251
    check-cast p1, Lׅ/f61;

    .line 252
    .line 253
    iget p2, p0, Lׅ/ld;->A:I

    .line 254
    .line 255
    iget p0, p0, Lׅ/ld;->х:F

    .line 256
    .line 257
    check-cast p1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 258
    .line 259
    iput p2, p1, Lcom/maxmpz/widget/player/list/AAItemView;->g0:I

    .line 260
    .line 261
    iput p0, p1, Lcom/maxmpz/widget/player/list/AAItemView;->h0:F

    .line 262
    .line 263
    :cond_11
    return-object v0

    .line 264
    :cond_12
    :goto_5
    return-object v1
.end method


# virtual methods
.method public final B(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;IIZZLׅ/f32;)Z
    .locals 21

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    move/from16 v0, p3

    .line 8
    .line 9
    iget-object v7, v6, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    return v8

    .line 15
    :cond_0
    move-object/from16 v2, p7

    .line 16
    .line 17
    iput-object v2, v5, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 18
    .line 19
    invoke-virtual {v7}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 20
    .line 21
    .line 22
    move-result-object v9

    .line 23
    const/4 v2, -0x1

    .line 24
    if-eq v0, v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {v7, v9, v0}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    move-object v11, v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v11, 0x0

    .line 33
    :goto_0
    iget-object v0, v1, Lׅ/k32;->A:Ljava/lang/Object;

    .line 34
    .line 35
    move-object v12, v0

    .line 36
    check-cast v12, Lׅ/aj0;

    .line 37
    .line 38
    iget-object v0, v1, Lׅ/k32;->X:Ljava/lang/Object;

    .line 39
    .line 40
    move-object v13, v0

    .line 41
    check-cast v13, Lׅ/a61;

    .line 42
    .line 43
    iget-object v0, v6, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    move/from16 v3, p5

    .line 47
    .line 48
    move/from16 v4, p6

    .line 49
    .line 50
    invoke-virtual/range {v0 .. v5}, Lׅ/l32;->В(Lׅ/k32;ZZZLcom/maxmpz/widget/list/PowerListTransitionBase;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_16

    .line 55
    .line 56
    invoke-static {v12, v8}, Lׅ/pl2;->В(Lׅ/aj0;I)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    iput-boolean v0, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->р:Z

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    invoke-virtual {v7, v0, v8}, Lׅ/ej0;->р(ZZ)V

    .line 64
    .line 65
    .line 66
    instance-of v1, v12, Lׅ/k0;

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    move-object v2, v12

    .line 71
    check-cast v2, Lׅ/k0;

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    const/4 v2, 0x0

    .line 75
    :goto_1
    if-eqz v2, :cond_3

    .line 76
    .line 77
    iget-object v2, v2, Lׅ/k0;->O:Lׅ/xk;

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    const/4 v2, 0x0

    .line 81
    :goto_2
    if-eqz v11, :cond_6

    .line 82
    .line 83
    if-eqz v2, :cond_6

    .line 84
    .line 85
    if-eqz v1, :cond_4

    .line 86
    .line 87
    move-object v3, v12

    .line 88
    check-cast v3, Lׅ/k0;

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_4
    const/4 v3, 0x0

    .line 92
    :goto_3
    if-eqz v3, :cond_6

    .line 93
    .line 94
    iget-object v3, v3, Lׅ/k0;->O:Lׅ/xk;

    .line 95
    .line 96
    if-eqz v3, :cond_6

    .line 97
    .line 98
    invoke-virtual {v2}, Lׅ/xk;->А()Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_6

    .line 103
    .line 104
    iget-object v2, v12, Lׅ/aj0;->B:Lׅ/p9;

    .line 105
    .line 106
    invoke-virtual {v2}, Lׅ/p9;->B()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-nez v2, :cond_6

    .line 111
    .line 112
    iget-object v2, v11, Lׅ/s51;->A:Landroid/view/View;

    .line 113
    .line 114
    if-eqz v2, :cond_6

    .line 115
    .line 116
    new-instance v3, Lׅ/ct;

    .line 117
    .line 118
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 119
    .line 120
    .line 121
    iget v4, v11, Lׅ/s51;->А:I

    .line 122
    .line 123
    iput v4, v3, Lׅ/ct;->B:I

    .line 124
    .line 125
    invoke-virtual {v6, v2}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    iput v2, v3, Lׅ/ct;->В:I

    .line 130
    .line 131
    iget v2, v11, Lׅ/s51;->В:I

    .line 132
    .line 133
    iput v2, v3, Lׅ/ct;->А:I

    .line 134
    .line 135
    iput-object v3, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->Р:Lׅ/ct;

    .line 136
    .line 137
    iput-object v11, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->P:Lׅ/s51;

    .line 138
    .line 139
    invoke-static {v6, v11, v12, v13}, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->Х(Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;Lׅ/aj0;Lׅ/a61;)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    iput-object v2, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->A:Landroid/view/View;

    .line 144
    .line 145
    if-eqz v2, :cond_5

    .line 146
    .line 147
    invoke-virtual {v2}, Landroid/view/View;->getX()F

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    float-to-int v3, v3

    .line 152
    invoke-virtual {v2}, Landroid/view/View;->getY()F

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    float-to-int v4, v4

    .line 157
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 162
    .line 163
    .line 164
    move-result v13

    .line 165
    goto :goto_4

    .line 166
    :cond_5
    const/4 v3, 0x0

    .line 167
    const/4 v4, 0x0

    .line 168
    const/4 v11, 0x0

    .line 169
    const/4 v13, 0x0

    .line 170
    :goto_4
    move/from16 v17, v11

    .line 171
    .line 172
    goto :goto_5

    .line 173
    :cond_6
    const/4 v2, 0x0

    .line 174
    const/4 v3, 0x0

    .line 175
    const/4 v4, 0x0

    .line 176
    const/4 v13, 0x0

    .line 177
    const/16 v17, 0x0

    .line 178
    .line 179
    :goto_5
    instance-of v11, v9, Lׅ/k0;

    .line 180
    .line 181
    if-eqz v11, :cond_7

    .line 182
    .line 183
    if-eqz v1, :cond_7

    .line 184
    .line 185
    const/16 v18, 0x1

    .line 186
    .line 187
    goto :goto_6

    .line 188
    :cond_7
    const/16 v18, 0x0

    .line 189
    .line 190
    :goto_6
    if-eqz v18, :cond_f

    .line 191
    .line 192
    if-eqz v11, :cond_f

    .line 193
    .line 194
    if-eqz v1, :cond_f

    .line 195
    .line 196
    move-object v1, v9

    .line 197
    check-cast v1, Lׅ/k0;

    .line 198
    .line 199
    iget-object v1, v1, Lׅ/k0;->O:Lׅ/xk;

    .line 200
    .line 201
    move-object v11, v12

    .line 202
    check-cast v11, Lׅ/k0;

    .line 203
    .line 204
    iget-object v11, v11, Lׅ/k0;->O:Lׅ/xk;

    .line 205
    .line 206
    if-eqz v1, :cond_f

    .line 207
    .line 208
    invoke-virtual {v1}, Lׅ/xk;->А()Z

    .line 209
    .line 210
    .line 211
    move-result v14

    .line 212
    if-eqz v14, :cond_f

    .line 213
    .line 214
    if-eqz v11, :cond_f

    .line 215
    .line 216
    iget-object v1, v1, Lׅ/xk;->p:Lׅ/s51;

    .line 217
    .line 218
    iget-object v14, v1, Lׅ/s51;->A:Landroid/view/View;

    .line 219
    .line 220
    if-nez v14, :cond_8

    .line 221
    .line 222
    goto/16 :goto_a

    .line 223
    .line 224
    :cond_8
    iget-object v15, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 225
    .line 226
    iget v15, v15, Lׅ/p9;->В:I

    .line 227
    .line 228
    if-nez v15, :cond_9

    .line 229
    .line 230
    const/4 v10, 0x1

    .line 231
    goto :goto_7

    .line 232
    :cond_9
    const/4 v10, 0x0

    .line 233
    :goto_7
    invoke-virtual {v1, v15}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    const v15, 0x7f0d001d

    .line 238
    .line 239
    .line 240
    invoke-virtual {v14, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 241
    .line 242
    .line 243
    move-result-object v14

    .line 244
    check-cast v14, Lcom/maxmpz/widget/base/FastTextView;

    .line 245
    .line 246
    iget-object v11, v11, Lׅ/xk;->Р:Lׅ/s51;

    .line 247
    .line 248
    if-eqz v14, :cond_f

    .line 249
    .line 250
    if-eqz v11, :cond_f

    .line 251
    .line 252
    iget-boolean v0, v11, Lׅ/s51;->x:Z

    .line 253
    .line 254
    if-nez v0, :cond_f

    .line 255
    .line 256
    iget-object v0, v11, Lׅ/s51;->A:Landroid/view/View;

    .line 257
    .line 258
    instance-of v8, v0, Landroid/view/ViewGroup;

    .line 259
    .line 260
    if-eqz v8, :cond_a

    .line 261
    .line 262
    check-cast v0, Landroid/view/ViewGroup;

    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_a
    const/4 v0, 0x0

    .line 266
    :goto_8
    if-eqz v0, :cond_f

    .line 267
    .line 268
    invoke-virtual {v14}, Landroid/view/View;->getVisibility()I

    .line 269
    .line 270
    .line 271
    move-result v8

    .line 272
    iput v8, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->K:I

    .line 273
    .line 274
    iput-object v14, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 275
    .line 276
    invoke-virtual {v0, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 277
    .line 278
    .line 279
    move-result-object v8

    .line 280
    check-cast v8, Lcom/maxmpz/widget/base/FastButton;

    .line 281
    .line 282
    if-eqz v8, :cond_b

    .line 283
    .line 284
    iget-object v15, v14, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 285
    .line 286
    invoke-static {v15}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v15

    .line 290
    invoke-virtual {v8, v15}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    :cond_b
    iget v15, v1, Lׅ/bj0;->х:I

    .line 294
    .line 295
    move/from16 p3, v3

    .line 296
    .line 297
    const v3, 0x7f0d027d

    .line 298
    .line 299
    .line 300
    if-ne v15, v3, :cond_c

    .line 301
    .line 302
    goto :goto_9

    .line 303
    :cond_c
    const/4 v3, 0x0

    .line 304
    :goto_9
    move-object v15, v0

    .line 305
    check-cast v15, Lׅ/dm1;

    .line 306
    .line 307
    check-cast v15, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 308
    .line 309
    iget-object v15, v15, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 310
    .line 311
    invoke-virtual {v15, v3}, Lׅ/rm1;->f(I)Z

    .line 312
    .line 313
    .line 314
    iget-object v15, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 315
    .line 316
    iget v15, v15, Lׅ/p9;->В:I

    .line 317
    .line 318
    invoke-virtual {v11, v15}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 319
    .line 320
    .line 321
    move-result-object v15

    .line 322
    invoke-virtual {v15, v1}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v15, v3}, Lׅ/bj0;->H(I)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v11, v10}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    invoke-virtual {v3, v1}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 333
    .line 334
    .line 335
    const v1, 0x7f0d027e

    .line 336
    .line 337
    .line 338
    invoke-virtual {v3, v1}, Lׅ/bj0;->H(I)V

    .line 339
    .line 340
    .line 341
    if-eqz v8, :cond_d

    .line 342
    .line 343
    new-instance v10, Landroid/graphics/Rect;

    .line 344
    .line 345
    invoke-virtual {v14}, Landroid/view/View;->getLeft()I

    .line 346
    .line 347
    .line 348
    move-result v11

    .line 349
    invoke-virtual {v14}, Landroid/view/View;->getTop()I

    .line 350
    .line 351
    .line 352
    move-result v15

    .line 353
    invoke-virtual {v14}, Landroid/view/View;->getRight()I

    .line 354
    .line 355
    .line 356
    move-result v1

    .line 357
    invoke-virtual {v14}, Landroid/view/View;->getBottom()I

    .line 358
    .line 359
    .line 360
    move-result v14

    .line 361
    invoke-direct {v10, v11, v15, v1, v14}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 362
    .line 363
    .line 364
    iput-object v10, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->H:Landroid/graphics/Rect;

    .line 365
    .line 366
    iput-object v8, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->x:Lcom/maxmpz/widget/base/FastButton;

    .line 367
    .line 368
    const v1, 0x7f0d027e

    .line 369
    .line 370
    .line 371
    invoke-virtual {v8, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    const-string v10, "null cannot be cast to non-null type com.maxmpz.widget.base.SceneParams.CapturedSceneParams"

    .line 376
    .line 377
    invoke-static {v1, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    check-cast v1, Lׅ/nm1;

    .line 381
    .line 382
    iput-object v1, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->y:Lׅ/nm1;

    .line 383
    .line 384
    :cond_d
    instance-of v1, v0, Lׅ/va2;

    .line 385
    .line 386
    if-eqz v1, :cond_e

    .line 387
    .line 388
    instance-of v1, v6, Lׅ/wa2;

    .line 389
    .line 390
    if-eqz v1, :cond_e

    .line 391
    .line 392
    move-object v1, v0

    .line 393
    check-cast v1, Lׅ/va2;

    .line 394
    .line 395
    move-object v10, v6

    .line 396
    check-cast v10, Lׅ/wa2;

    .line 397
    .line 398
    invoke-interface {v10}, Lׅ/wa2;->T()Landroid/view/WindowInsets;

    .line 399
    .line 400
    .line 401
    move-result-object v10

    .line 402
    invoke-interface {v1, v10}, Lׅ/va2;->V(Landroid/view/WindowInsets;)V

    .line 403
    .line 404
    .line 405
    :cond_e
    if-nez v8, :cond_10

    .line 406
    .line 407
    invoke-virtual {v3}, Lׅ/bj0;->Р()I

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    invoke-virtual {v3}, Lׅ/bj0;->B()I

    .line 412
    .line 413
    .line 414
    move-result v3

    .line 415
    invoke-virtual {v0}, Landroid/view/View;->forceLayout()V

    .line 416
    .line 417
    .line 418
    const/high16 v8, 0x40000000    # 2.0f

    .line 419
    .line 420
    invoke-static {v1, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 421
    .line 422
    .line 423
    move-result v10

    .line 424
    invoke-static {v3, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 425
    .line 426
    .line 427
    move-result v8

    .line 428
    invoke-virtual {v0, v10, v8}, Landroid/view/View;->measure(II)V

    .line 429
    .line 430
    .line 431
    const/4 v8, 0x0

    .line 432
    invoke-virtual {v0, v8, v8, v1, v3}, Landroid/view/View;->layout(IIII)V

    .line 433
    .line 434
    .line 435
    goto :goto_b

    .line 436
    :cond_f
    :goto_a
    move/from16 p3, v3

    .line 437
    .line 438
    :cond_10
    :goto_b
    iget-object v0, v9, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 439
    .line 440
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 441
    .line 442
    .line 443
    move-result v0

    .line 444
    neg-int v0, v0

    .line 445
    const/4 v1, 0x2

    .line 446
    div-int/2addr v0, v1

    .line 447
    add-int v3, v4, v13

    .line 448
    .line 449
    add-int/2addr v0, v3

    .line 450
    const/4 v14, 0x0

    .line 451
    const/4 v15, 0x0

    .line 452
    const/4 v11, 0x0

    .line 453
    const/4 v13, 0x0

    .line 454
    const/16 v16, 0x1

    .line 455
    .line 456
    move-object v10, v12

    .line 457
    move v12, v0

    .line 458
    invoke-static/range {v9 .. v16}, Lׅ/pl2;->A(Lׅ/aj0;Lׅ/aj0;IIIIZZ)V

    .line 459
    .line 460
    .line 461
    instance-of v0, v9, Lׅ/k0;

    .line 462
    .line 463
    if-eqz v0, :cond_12

    .line 464
    .line 465
    move-object v0, v9

    .line 466
    check-cast v0, Lׅ/k0;

    .line 467
    .line 468
    invoke-virtual {v0}, Lׅ/k0;->A()I

    .line 469
    .line 470
    .line 471
    move-result v0

    .line 472
    const/4 v8, 0x1

    .line 473
    if-le v0, v8, :cond_12

    .line 474
    .line 475
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 476
    .line 477
    .line 478
    move-result v0

    .line 479
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 480
    .line 481
    .line 482
    move-result v8

    .line 483
    check-cast v9, Lׅ/k0;

    .line 484
    .line 485
    add-int v11, p3, v17

    .line 486
    .line 487
    move/from16 p6, v0

    .line 488
    .line 489
    move/from16 p4, v4

    .line 490
    .line 491
    move/from16 p7, v8

    .line 492
    .line 493
    move-object/from16 p2, v9

    .line 494
    .line 495
    move/from16 p5, v11

    .line 496
    .line 497
    invoke-static/range {p2 .. p7}, Lׅ/pl2;->А(Lׅ/k0;IIIII)V

    .line 498
    .line 499
    .line 500
    move/from16 v0, p3

    .line 501
    .line 502
    move/from16 v8, p4

    .line 503
    .line 504
    instance-of v4, v10, Lׅ/k0;

    .line 505
    .line 506
    if-eqz v4, :cond_12

    .line 507
    .line 508
    move-object v12, v10

    .line 509
    check-cast v12, Lׅ/k0;

    .line 510
    .line 511
    add-int v4, v0, v17

    .line 512
    .line 513
    add-int/2addr v4, v0

    .line 514
    add-int/2addr v3, v8

    .line 515
    iget-object v9, v12, Lׅ/k0;->i:Landroid/graphics/Rect;

    .line 516
    .line 517
    if-nez v9, :cond_11

    .line 518
    .line 519
    new-instance v9, Landroid/graphics/Rect;

    .line 520
    .line 521
    invoke-direct {v9}, Landroid/graphics/Rect;-><init>()V

    .line 522
    .line 523
    .line 524
    iput-object v9, v12, Lׅ/k0;->i:Landroid/graphics/Rect;

    .line 525
    .line 526
    :cond_11
    invoke-virtual {v9, v0, v8, v4, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 527
    .line 528
    .line 529
    iput v1, v12, Lׅ/k0;->c:I

    .line 530
    .line 531
    :cond_12
    if-eqz v18, :cond_13

    .line 532
    .line 533
    iget-object v0, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->x:Lcom/maxmpz/widget/base/FastButton;

    .line 534
    .line 535
    iget-object v1, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 536
    .line 537
    iget-object v3, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->y:Lׅ/nm1;

    .line 538
    .line 539
    iget-object v4, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->H:Landroid/graphics/Rect;

    .line 540
    .line 541
    if-eqz v1, :cond_13

    .line 542
    .line 543
    if-eqz v0, :cond_13

    .line 544
    .line 545
    if-eqz v3, :cond_13

    .line 546
    .line 547
    if-eqz v4, :cond_13

    .line 548
    .line 549
    const/4 v8, 0x1

    .line 550
    const/4 v9, 0x0

    .line 551
    invoke-virtual {v7, v9, v8}, Lׅ/ej0;->р(ZZ)V

    .line 552
    .line 553
    .line 554
    iget-object v7, v3, Lׅ/nm1;->P:Landroid/graphics/Rect;

    .line 555
    .line 556
    iget-object v3, v3, Lׅ/nm1;->р:Landroid/graphics/Rect;

    .line 557
    .line 558
    iget v8, v4, Landroid/graphics/Rect;->left:I

    .line 559
    .line 560
    iget v9, v4, Landroid/graphics/Rect;->top:I

    .line 561
    .line 562
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    .line 563
    .line 564
    .line 565
    move-result v10

    .line 566
    add-int/2addr v10, v8

    .line 567
    iget v4, v4, Landroid/graphics/Rect;->top:I

    .line 568
    .line 569
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 570
    .line 571
    .line 572
    move-result v3

    .line 573
    add-int/2addr v3, v4

    .line 574
    invoke-virtual {v7, v8, v9, v10, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 575
    .line 576
    .line 577
    iget v3, v7, Landroid/graphics/Rect;->left:I

    .line 578
    .line 579
    iget v4, v7, Landroid/graphics/Rect;->top:I

    .line 580
    .line 581
    iget v8, v7, Landroid/graphics/Rect;->right:I

    .line 582
    .line 583
    iget v9, v7, Landroid/graphics/Rect;->bottom:I

    .line 584
    .line 585
    const/4 v10, 0x0

    .line 586
    move-object/from16 p2, v0

    .line 587
    .line 588
    move/from16 p3, v3

    .line 589
    .line 590
    move/from16 p4, v4

    .line 591
    .line 592
    move/from16 p5, v8

    .line 593
    .line 594
    move/from16 p6, v9

    .line 595
    .line 596
    const/16 p7, 0x0

    .line 597
    .line 598
    invoke-static/range {p2 .. p7}, Lׅ/rm1;->m(Landroid/view/View;IIIIZ)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastTextView;->h()I

    .line 602
    .line 603
    .line 604
    move-result v3

    .line 605
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastTextView;->h()I

    .line 606
    .line 607
    .line 608
    move-result v4

    .line 609
    sub-int/2addr v3, v4

    .line 610
    int-to-float v3, v3

    .line 611
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 612
    .line 613
    .line 614
    move-result v4

    .line 615
    mul-float v4, v4, v3

    .line 616
    .line 617
    invoke-static {v4}, Lkotlin/math/MathKt;->А(F)I

    .line 618
    .line 619
    .line 620
    move-result v3

    .line 621
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastTextView;->i()I

    .line 622
    .line 623
    .line 624
    move-result v4

    .line 625
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastTextView;->i()I

    .line 626
    .line 627
    .line 628
    move-result v8

    .line 629
    sub-int/2addr v4, v8

    .line 630
    int-to-float v4, v4

    .line 631
    invoke-virtual {v1}, Landroid/view/View;->getScaleY()F

    .line 632
    .line 633
    .line 634
    move-result v1

    .line 635
    mul-float v1, v1, v4

    .line 636
    .line 637
    invoke-static {v1}, Lkotlin/math/MathKt;->А(F)I

    .line 638
    .line 639
    .line 640
    move-result v1

    .line 641
    neg-int v3, v3

    .line 642
    neg-int v1, v1

    .line 643
    invoke-virtual {v7, v3, v1}, Landroid/graphics/Rect;->offset(II)V

    .line 644
    .line 645
    .line 646
    iget v1, v7, Landroid/graphics/Rect;->left:I

    .line 647
    .line 648
    iget v3, v7, Landroid/graphics/Rect;->top:I

    .line 649
    .line 650
    iget v4, v7, Landroid/graphics/Rect;->right:I

    .line 651
    .line 652
    iget v7, v7, Landroid/graphics/Rect;->bottom:I

    .line 653
    .line 654
    const/4 v8, 0x0

    .line 655
    move/from16 p3, v1

    .line 656
    .line 657
    move/from16 p4, v3

    .line 658
    .line 659
    move/from16 p5, v4

    .line 660
    .line 661
    move/from16 p6, v7

    .line 662
    .line 663
    const/16 p7, 0x0

    .line 664
    .line 665
    invoke-static/range {p2 .. p7}, Lׅ/rm1;->m(Landroid/view/View;IIIIZ)V

    .line 666
    .line 667
    .line 668
    :cond_13
    if-eqz v2, :cond_15

    .line 669
    .line 670
    invoke-virtual {v6}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 671
    .line 672
    .line 673
    iget-object v0, v5, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 674
    .line 675
    if-eqz v0, :cond_14

    .line 676
    .line 677
    const/4 v1, 0x4

    .line 678
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 679
    .line 680
    .line 681
    :cond_14
    invoke-virtual {v6, v2}, Landroid/view/ViewGroup;->bringChildToFront(Landroid/view/View;)V

    .line 682
    .line 683
    .line 684
    invoke-virtual {v6}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 685
    .line 686
    .line 687
    const/16 v19, 0x1

    .line 688
    .line 689
    return v19

    .line 690
    :cond_15
    const/16 v19, 0x1

    .line 691
    .line 692
    return v19

    .line 693
    :cond_16
    const/4 v0, 0x0

    .line 694
    iput-object v0, v5, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 695
    .line 696
    const/16 v20, 0x0

    .line 697
    .line 698
    return v20
.end method

.method public final P(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->X(Lcom/maxmpz/widget/list/PowerList;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/list/PowerListTransitionBase;->P(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final X(Lcom/maxmpz/widget/list/PowerList;)V
    .locals 10

    .line 1
    iget-object v0, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/aj0;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->Р:Lׅ/ct;

    .line 10
    .line 11
    iget-object v6, p0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->A:Landroid/view/View;

    .line 12
    .line 13
    if-eqz v6, :cond_0

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    instance-of v3, v1, Lׅ/k0;

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    check-cast v1, Lׅ/k0;

    .line 22
    .line 23
    iget-object v1, v1, Lׅ/k0;->O:Lׅ/xk;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iget-object v0, v1, Lׅ/xk;->p:Lׅ/s51;

    .line 32
    .line 33
    iget-object v4, v0, Lׅ/s51;->A:Landroid/view/View;

    .line 34
    .line 35
    if-ne v4, v6, :cond_0

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    iput-object v5, v0, Lׅ/s51;->A:Landroid/view/View;

    .line 39
    .line 40
    invoke-virtual {v1}, Lׅ/xk;->A()V

    .line 41
    .line 42
    .line 43
    iput-object v5, v1, Lׅ/xk;->О:Lׅ/vx1;

    .line 44
    .line 45
    if-ne v4, v6, :cond_0

    .line 46
    .line 47
    iget v5, v2, Lׅ/ct;->B:I

    .line 48
    .line 49
    iget v7, v2, Lׅ/ct;->А:I

    .line 50
    .line 51
    iget v8, v2, Lׅ/ct;->В:I

    .line 52
    .line 53
    const/4 v9, 0x0

    .line 54
    move-object v4, p1

    .line 55
    invoke-static/range {v3 .. v9}, Lׅ/s21;->G(Lׅ/aj0;Lcom/maxmpz/widget/list/PowerList;ILandroid/view/View;IIZ)Lׅ/s51;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_0

    .line 60
    .line 61
    iput-object p1, p0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->P:Lׅ/s51;

    .line 62
    .line 63
    :cond_0
    return-void
.end method

.method public final g0(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->K:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->y:Lׅ/nm1;

    .line 14
    .line 15
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/list/PowerListTransitionBase;->g0(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->р:Z

    .line 2
    .line 3
    return v0
.end method
