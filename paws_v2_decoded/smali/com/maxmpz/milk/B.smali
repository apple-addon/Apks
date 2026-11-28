.class public final Lcom/maxmpz/milk/B;
.super Landroid/os/Handler;
.source "_"


# instance fields
.field public B:Z

.field public В:Lcom/maxmpz/milk/MilkRenderer;


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/milk/B;->В:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "msg for null renderer="

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v0, "MilkRenderer"

    .line 20
    .line 21
    invoke-static {v0, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-boolean v1, p0, Lcom/maxmpz/milk/B;->B:Z

    .line 26
    .line 27
    const/16 v2, 0x8

    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    iget v1, p1, Landroid/os/Message;->what:I

    .line 33
    .line 34
    if-eq v1, v3, :cond_2

    .line 35
    .line 36
    if-eq v1, v2, :cond_1

    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :cond_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/maxmpz/milk/MilkPresetRef;

    .line 43
    .line 44
    if-eqz p1, :cond_c

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/maxmpz/milk/TempNativeRef;->В()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    iget v1, p1, Landroid/os/Message;->what:I

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    const/4 v5, 0x1

    .line 54
    packed-switch v1, :pswitch_data_0

    .line 55
    .line 56
    .line 57
    :pswitch_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 58
    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    const-string v2, "bad msg="

    .line 62
    .line 63
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v0

    .line 77
    :pswitch_1
    const/16 v2, 0x14

    .line 78
    .line 79
    if-ne v1, v2, :cond_3

    .line 80
    .line 81
    const/4 v4, 0x1

    .line 82
    :cond_3
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 83
    .line 84
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 85
    .line 86
    invoke-virtual {v0, v1, p1, v4}, Lcom/maxmpz/milk/MilkRenderer;->O(IIZ)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :pswitch_2
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 91
    .line 92
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 93
    .line 94
    const v2, 0xffff

    .line 95
    .line 96
    .line 97
    and-int v3, v1, v2

    .line 98
    .line 99
    ushr-int/lit8 v4, v1, 0x10

    .line 100
    .line 101
    and-int v5, v4, v2

    .line 102
    .line 103
    and-int v6, p1, v2

    .line 104
    .line 105
    ushr-int/lit8 v7, p1, 0x10

    .line 106
    .line 107
    and-int/2addr v2, v7

    .line 108
    const v8, 0x8000

    .line 109
    .line 110
    .line 111
    and-int/2addr v1, v8

    .line 112
    const/high16 v9, -0x10000

    .line 113
    .line 114
    if-eqz v1, :cond_4

    .line 115
    .line 116
    or-int/2addr v3, v9

    .line 117
    :cond_4
    and-int/2addr p1, v8

    .line 118
    if-eqz p1, :cond_5

    .line 119
    .line 120
    or-int/2addr v6, v9

    .line 121
    :cond_5
    and-int p1, v4, v8

    .line 122
    .line 123
    if-eqz p1, :cond_6

    .line 124
    .line 125
    or-int/2addr v5, v9

    .line 126
    :cond_6
    and-int p1, v7, v8

    .line 127
    .line 128
    if-eqz p1, :cond_7

    .line 129
    .line 130
    or-int/2addr v2, v9

    .line 131
    :cond_7
    invoke-virtual {v0, v3, v5, v6, v2}, Lcom/maxmpz/milk/MilkRenderer;->p(IIII)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :pswitch_3
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 136
    .line 137
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 138
    .line 139
    invoke-virtual {v0, v1, p1}, Lcom/maxmpz/milk/MilkRenderer;->x(II)V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :pswitch_4
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 144
    .line 145
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    invoke-virtual {v0, p1}, Lcom/maxmpz/milk/MilkRenderer;->P(F)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_5
    invoke-virtual {v0}, Lcom/maxmpz/milk/MilkRenderer;->А()V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :pswitch_6
    iget-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 158
    .line 159
    instance-of v3, v2, Lcom/maxmpz/milk/В;

    .line 160
    .line 161
    if-eqz v3, :cond_c

    .line 162
    .line 163
    const/16 v3, 0xe

    .line 164
    .line 165
    if-ne v1, v3, :cond_8

    .line 166
    .line 167
    const/4 v4, 0x1

    .line 168
    :cond_8
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 169
    .line 170
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 171
    .line 172
    check-cast v2, Lcom/maxmpz/milk/В;

    .line 173
    .line 174
    invoke-virtual {v0, v2, v4, v1, p1}, Lcom/maxmpz/milk/MilkRenderer;->Р(Lcom/maxmpz/milk/В;ZII)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :pswitch_7
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 179
    .line 180
    if-ne v1, v5, :cond_9

    .line 181
    .line 182
    const/4 v4, 0x1

    .line 183
    :cond_9
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 184
    .line 185
    invoke-virtual {v0, p1, v4}, Lcom/maxmpz/milk/MilkRenderer;->О(IZ)V

    .line 186
    .line 187
    .line 188
    return-void

    .line 189
    :pswitch_8
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 190
    .line 191
    if-ne v1, v5, :cond_a

    .line 192
    .line 193
    const/4 v4, 0x1

    .line 194
    :cond_a
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 195
    .line 196
    invoke-virtual {v0, p1, v4}, Lcom/maxmpz/milk/MilkRenderer;->у(IZ)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :pswitch_9
    iget-boolean p1, v0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 201
    .line 202
    if-eqz p1, :cond_c

    .line 203
    .line 204
    iput-boolean v4, v0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 205
    .line 206
    invoke-virtual {v0}, Lcom/maxmpz/milk/MilkRenderer;->A()V

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :pswitch_a
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 211
    .line 212
    iget-boolean v1, v0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 213
    .line 214
    if-nez v1, :cond_c

    .line 215
    .line 216
    iput-boolean v5, v0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 217
    .line 218
    iget v1, v0, Lcom/maxmpz/milk/MilkRenderer;->O:I

    .line 219
    .line 220
    if-le p1, v1, :cond_b

    .line 221
    .line 222
    iput p1, v0, Lcom/maxmpz/milk/MilkRenderer;->O:I

    .line 223
    .line 224
    :cond_b
    invoke-virtual {v0, v4}, Lcom/maxmpz/milk/MilkRenderer;->х(Z)V

    .line 225
    .line 226
    .line 227
    :cond_c
    :goto_0
    return-void

    .line 228
    :pswitch_b
    invoke-virtual {v0}, Lcom/maxmpz/milk/MilkRenderer;->р()V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :pswitch_c
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast p1, Lcom/maxmpz/milk/MilkPresetRef;

    .line 235
    .line 236
    invoke-virtual {v0, p1}, Lcom/maxmpz/milk/MilkRenderer;->K(Lcom/maxmpz/milk/MilkPresetRef;)V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :pswitch_d
    iput-boolean v4, v0, Lcom/maxmpz/milk/MilkRenderer;->y:Z

    .line 241
    .line 242
    invoke-virtual {v0}, Lcom/maxmpz/milk/MilkRenderer;->A()V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :pswitch_e
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 247
    .line 248
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 249
    .line 250
    invoke-virtual {v0, v1, p1}, Lcom/maxmpz/milk/MilkRenderer;->о(II)V

    .line 251
    .line 252
    .line 253
    return-void

    .line 254
    :pswitch_f
    invoke-virtual {v0, v4}, Lcom/maxmpz/milk/MilkRenderer;->H(Z)V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :pswitch_10
    invoke-virtual {p0, v2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 259
    .line 260
    .line 261
    move-result p1

    .line 262
    if-eqz p1, :cond_d

    .line 263
    .line 264
    iput-boolean v5, p0, Lcom/maxmpz/milk/B;->B:Z

    .line 265
    .line 266
    invoke-virtual {p0, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p0, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 270
    .line 271
    .line 272
    return-void

    .line 273
    :cond_d
    invoke-virtual {v0}, Lcom/maxmpz/milk/MilkRenderer;->Н()V

    .line 274
    .line 275
    .line 276
    const/4 p1, 0x0

    .line 277
    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    iput-object p1, p0, Lcom/maxmpz/milk/B;->В:Lcom/maxmpz/milk/MilkRenderer;

    .line 281
    .line 282
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    invoke-virtual {p1}, Landroid/os/Looper;->quitSafely()V

    .line 287
    .line 288
    .line 289
    return-void

    .line 290
    :pswitch_11
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast p1, Landroid/view/Surface;

    .line 293
    .line 294
    invoke-virtual {v0, p1}, Lcom/maxmpz/milk/MilkRenderer;->К(Landroid/view/Surface;)V

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :pswitch_12
    iget-object p1, v0, Lcom/maxmpz/milk/MilkRenderer;->E:Lׅ/p5;

    .line 299
    .line 300
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 301
    .line 302
    .line 303
    move-result-wide v0

    .line 304
    invoke-virtual {p1, v0, v1}, Lׅ/p5;->doFrame(J)V

    .line 305
    .line 306
    .line 307
    return-void

    .line 308
    :pswitch_13
    invoke-virtual {v0}, Lcom/maxmpz/milk/MilkRenderer;->y()V

    .line 309
    .line 310
    .line 311
    return-void

    .line 312
    nop

    .line 313
    :pswitch_data_0
    .packed-switch -0x3
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method
