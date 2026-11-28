.class public final Lׅ/pa1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/pa1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/pa1;->A:Landroidx/recyclerview/widget/RecyclerView;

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
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/pa1;->B:I

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/pa1;->A:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    packed-switch v1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v1, v2, Landroidx/recyclerview/widget/RecyclerView;->t:Lׅ/zr;

    .line 11
    .line 12
    if-eqz v1, :cond_b

    .line 13
    .line 14
    iget-wide v5, v1, Lׅ/zr;->A:J

    .line 15
    .line 16
    iget-object v7, v1, Lׅ/zr;->x:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v8

    .line 22
    iget-object v9, v1, Lׅ/zr;->у:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v10

    .line 28
    iget-object v11, v1, Lׅ/zr;->К:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v12

    .line 34
    iget-object v13, v1, Lׅ/zr;->y:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v14

    .line 40
    if-eqz v8, :cond_0

    .line 41
    .line 42
    if-eqz v10, :cond_0

    .line 43
    .line 44
    if-eqz v14, :cond_0

    .line 45
    .line 46
    if-eqz v12, :cond_0

    .line 47
    .line 48
    goto/16 :goto_6

    .line 49
    .line 50
    :cond_0
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 51
    .line 52
    .line 53
    move-result v15

    .line 54
    const/4 v3, 0x0

    .line 55
    :goto_0
    if-ge v3, v15, :cond_1

    .line 56
    .line 57
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v16

    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 62
    .line 63
    move-object/from16 v4, v16

    .line 64
    .line 65
    check-cast v4, Lׅ/gb1;

    .line 66
    .line 67
    iget-object v0, v4, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 68
    .line 69
    move/from16 v16, v3

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    move-object/from16 v17, v7

    .line 76
    .line 77
    iget-object v7, v1, Lׅ/zr;->р:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3, v5, v6}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    move/from16 v18, v8

    .line 87
    .line 88
    const/4 v8, 0x0

    .line 89
    invoke-virtual {v7, v8}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    new-instance v8, Lׅ/ur;

    .line 94
    .line 95
    invoke-direct {v8, v1, v4, v3, v0}, Lׅ/ur;-><init>(Lׅ/zr;Lׅ/gb1;Landroid/view/ViewPropertyAnimator;Landroid/view/View;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v7, v8}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 103
    .line 104
    .line 105
    move-object/from16 v0, p0

    .line 106
    .line 107
    move/from16 v3, v16

    .line 108
    .line 109
    move-object/from16 v7, v17

    .line 110
    .line 111
    move/from16 v8, v18

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_1
    move-object/from16 v17, v7

    .line 115
    .line 116
    move/from16 v18, v8

    .line 117
    .line 118
    invoke-virtual/range {v17 .. v17}, Ljava/util/ArrayList;->clear()V

    .line 119
    .line 120
    .line 121
    if-nez v10, :cond_3

    .line 122
    .line 123
    new-instance v0, Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 129
    .line 130
    .line 131
    iget-object v3, v1, Lׅ/zr;->Н:Ljava/util/ArrayList;

    .line 132
    .line 133
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    invoke-virtual {v9}, Ljava/util/ArrayList;->clear()V

    .line 137
    .line 138
    .line 139
    new-instance v3, Lׅ/tr;

    .line 140
    .line 141
    const/4 v4, 0x0

    .line 142
    invoke-direct {v3, v1, v0, v4}, Lׅ/tr;-><init>(Lׅ/zr;Ljava/util/ArrayList;I)V

    .line 143
    .line 144
    .line 145
    if-nez v18, :cond_2

    .line 146
    .line 147
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Lׅ/yr;

    .line 152
    .line 153
    iget-object v0, v0, Lׅ/yr;->В:Lׅ/gb1;

    .line 154
    .line 155
    iget-object v0, v0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 156
    .line 157
    sget-object v4, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 158
    .line 159
    invoke-virtual {v0, v3, v5, v6}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_2
    invoke-virtual {v3}, Lׅ/tr;->run()V

    .line 164
    .line 165
    .line 166
    :cond_3
    :goto_1
    if-nez v12, :cond_5

    .line 167
    .line 168
    new-instance v0, Ljava/util/ArrayList;

    .line 169
    .line 170
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 174
    .line 175
    .line 176
    iget-object v3, v1, Lׅ/zr;->H:Ljava/util/ArrayList;

    .line 177
    .line 178
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    .line 182
    .line 183
    .line 184
    new-instance v3, Lׅ/tr;

    .line 185
    .line 186
    const/4 v4, 0x1

    .line 187
    invoke-direct {v3, v1, v0, v4}, Lׅ/tr;-><init>(Lׅ/zr;Ljava/util/ArrayList;I)V

    .line 188
    .line 189
    .line 190
    if-nez v18, :cond_4

    .line 191
    .line 192
    const/4 v4, 0x0

    .line 193
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    check-cast v0, Lׅ/xr;

    .line 198
    .line 199
    iget-object v0, v0, Lׅ/xr;->В:Lׅ/gb1;

    .line 200
    .line 201
    iget-object v0, v0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 202
    .line 203
    sget-object v4, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 204
    .line 205
    invoke-virtual {v0, v3, v5, v6}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    .line 206
    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_4
    invoke-virtual {v3}, Lׅ/tr;->run()V

    .line 210
    .line 211
    .line 212
    :cond_5
    :goto_2
    if-nez v14, :cond_b

    .line 213
    .line 214
    new-instance v0, Ljava/util/ArrayList;

    .line 215
    .line 216
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v13}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 220
    .line 221
    .line 222
    iget-object v3, v1, Lׅ/zr;->K:Ljava/util/ArrayList;

    .line 223
    .line 224
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    invoke-virtual {v13}, Ljava/util/ArrayList;->clear()V

    .line 228
    .line 229
    .line 230
    new-instance v3, Lׅ/tr;

    .line 231
    .line 232
    const/4 v4, 0x2

    .line 233
    invoke-direct {v3, v1, v0, v4}, Lׅ/tr;-><init>(Lׅ/zr;Ljava/util/ArrayList;I)V

    .line 234
    .line 235
    .line 236
    if-eqz v18, :cond_7

    .line 237
    .line 238
    if-eqz v10, :cond_7

    .line 239
    .line 240
    if-nez v12, :cond_6

    .line 241
    .line 242
    goto :goto_3

    .line 243
    :cond_6
    invoke-virtual {v3}, Lׅ/tr;->run()V

    .line 244
    .line 245
    .line 246
    goto :goto_6

    .line 247
    :cond_7
    :goto_3
    const-wide/16 v7, 0x0

    .line 248
    .line 249
    if-nez v18, :cond_8

    .line 250
    .line 251
    goto :goto_4

    .line 252
    :cond_8
    move-wide v5, v7

    .line 253
    :goto_4
    if-nez v10, :cond_9

    .line 254
    .line 255
    iget-wide v9, v1, Lׅ/zr;->х:J

    .line 256
    .line 257
    goto :goto_5

    .line 258
    :cond_9
    move-wide v9, v7

    .line 259
    :goto_5
    if-nez v12, :cond_a

    .line 260
    .line 261
    iget-wide v7, v1, Lׅ/zr;->Х:J

    .line 262
    .line 263
    :cond_a
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 264
    .line 265
    .line 266
    move-result-wide v7

    .line 267
    add-long/2addr v7, v5

    .line 268
    const/4 v4, 0x0

    .line 269
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Lׅ/gb1;

    .line 274
    .line 275
    iget-object v0, v0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 276
    .line 277
    sget-object v1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 278
    .line 279
    invoke-virtual {v0, v3, v7, v8}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    .line 280
    .line 281
    .line 282
    goto :goto_7

    .line 283
    :cond_b
    :goto_6
    const/4 v4, 0x0

    .line 284
    :goto_7
    iput-boolean v4, v2, Landroidx/recyclerview/widget/RecyclerView;->a0:Z

    .line 285
    .line 286
    return-void

    .line 287
    :pswitch_0
    iget-boolean v0, v2, Landroidx/recyclerview/widget/RecyclerView;->с:Z

    .line 288
    .line 289
    if-eqz v0, :cond_f

    .line 290
    .line 291
    invoke-virtual {v2}, Landroid/view/View;->isLayoutRequested()Z

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    if-eqz v0, :cond_c

    .line 296
    .line 297
    goto :goto_8

    .line 298
    :cond_c
    iget-boolean v0, v2, Landroidx/recyclerview/widget/RecyclerView;->c:Z

    .line 299
    .line 300
    if-nez v0, :cond_d

    .line 301
    .line 302
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 303
    .line 304
    .line 305
    goto :goto_8

    .line 306
    :cond_d
    iget-boolean v0, v2, Landroidx/recyclerview/widget/RecyclerView;->d:Z

    .line 307
    .line 308
    if-eqz v0, :cond_e

    .line 309
    .line 310
    const/4 v4, 0x1

    .line 311
    iput-boolean v4, v2, Landroidx/recyclerview/widget/RecyclerView;->b:Z

    .line 312
    .line 313
    goto :goto_8

    .line 314
    :cond_e
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->К()V

    .line 315
    .line 316
    .line 317
    :cond_f
    :goto_8
    return-void

    .line 318
    nop

    .line 319
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
