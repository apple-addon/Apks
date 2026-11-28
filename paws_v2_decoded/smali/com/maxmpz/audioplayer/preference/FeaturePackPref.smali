.class public final Lcom/maxmpz/audioplayer/preference/FeaturePackPref;
.super Lcom/maxmpz/audioplayer/preference/BuyPrefBase;
.source "_"


# instance fields
.field public D:Z

.field public E:Z

.field public z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/y31;->k:Lׅ/y31;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Lׅ/kd;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->l:Z

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    const p2, 0x7f080352

    .line 11
    .line 12
    .line 13
    sget-boolean v0, Lׅ/t30;->В:Z

    .line 14
    .line 15
    invoke-static {p1, p2, v0}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const p2, 0x7f080141

    .line 23
    .line 24
    .line 25
    sget-boolean v0, Lׅ/t30;->В:Z

    .line 26
    .line 27
    invoke-static {p1, p2, v0}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string p2, ""

    .line 32
    .line 33
    invoke-static {p2, p1}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->q:Ljava/lang/CharSequence;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final X()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->v:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    sget-object v0, Lׅ/q20;->y0:Lׅ/yf0;

    .line 6
    .line 7
    iget v0, v0, Lׅ/zf0;->А:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 15
    .line 16
    iget v0, v0, Lׅ/zf0;->А:I

    .line 17
    .line 18
    const/16 v2, 0xe5

    .line 19
    .line 20
    if-lt v0, v2, :cond_1

    .line 21
    .line 22
    sget-object v0, Lׅ/q20;->z0:Lׅ/mt1;

    .line 23
    .line 24
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :cond_1
    :goto_0
    return v1

    .line 29
    :cond_2
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final handleClose()V
    .locals 2

    .line 1
    sget-object v0, Lׅ/q20;->y0:Lׅ/yf0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    or-int/lit8 v1, v1, 0x1

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lׅ/zf0;->у(I)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-interface {p0, v0}, Lׅ/i71;->animateRemoval(Lkotlin/jvm/functions/Function0;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 2

    .line 1
    const p1, 0x7f0d0669

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_3

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    and-int/lit8 p2, p3, 0x1

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p2, 0x0

    .line 14
    :goto_0
    const/16 p3, 0x64

    .line 15
    .line 16
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->calcThrottleTimeDelayMs(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide p3

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->m:Z

    .line 23
    .line 24
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->i:Landroid/os/Handler;

    .line 25
    .line 26
    iget-object p2, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->j:Lׅ/Н;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    const-wide/16 v0, 0x0

    .line 32
    .line 33
    cmp-long p5, p3, v0

    .line 34
    .line 35
    if-lez p5, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->update()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    const p1, 0x7f0d0537

    .line 46
    .line 47
    .line 48
    if-ne p2, p1, :cond_4

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->handleClose()V

    .line 51
    .line 52
    .line 53
    :cond_4
    return-void
.end method

.method public final update()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->h:Lׅ/kd;

    .line 4
    .line 5
    iget-boolean v2, v1, Lׅ/kd;->Р:Z

    .line 6
    .line 7
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->z:Z

    .line 8
    .line 9
    iget-boolean v3, v1, Lׅ/kd;->K:Z

    .line 10
    .line 11
    iput-boolean v3, v0, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->D:Z

    .line 12
    .line 13
    iget-boolean v3, v1, Lׅ/kd;->О:Z

    .line 14
    .line 15
    iput-boolean v3, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->s:Z

    .line 16
    .line 17
    iget-boolean v3, v1, Lׅ/kd;->H:Z

    .line 18
    .line 19
    iput-boolean v3, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 20
    .line 21
    iget v4, v1, Lׅ/kd;->h:I

    .line 22
    .line 23
    const/4 v5, 0x4

    .line 24
    if-ne v4, v5, :cond_0

    .line 25
    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v2, 0x0

    .line 33
    :goto_0
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->t:Z

    .line 34
    .line 35
    sget-object v2, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 36
    .line 37
    iget v2, v2, Lׅ/zf0;->А:I

    .line 38
    .line 39
    const/16 v3, 0xe5

    .line 40
    .line 41
    if-lt v2, v3, :cond_1

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/4 v2, 0x0

    .line 46
    :goto_1
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->E:Z

    .line 47
    .line 48
    iget-object v2, v1, Lׅ/kd;->y:Ljava/lang/String;

    .line 49
    .line 50
    if-nez v2, :cond_2

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/4 v2, 0x0

    .line 55
    :goto_2
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->u:Z

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iget-object v3, v1, Lׅ/kd;->y:Ljava/lang/String;

    .line 62
    .line 63
    iget-boolean v4, v0, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->E:Z

    .line 64
    .line 65
    iget-boolean v5, v1, Lׅ/kd;->K:Z

    .line 66
    .line 67
    iget-boolean v8, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 68
    .line 69
    iget-boolean v9, v0, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->z:Z

    .line 70
    .line 71
    iget v10, v1, Lׅ/kd;->о:I

    .line 72
    .line 73
    iget-boolean v11, v1, Lׅ/kd;->P:Z

    .line 74
    .line 75
    iget-boolean v12, v1, Lׅ/kd;->р:Z

    .line 76
    .line 77
    iget-boolean v1, v1, Lׅ/kd;->p:Z

    .line 78
    .line 79
    iget-boolean v13, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->s:Z

    .line 80
    .line 81
    new-instance v14, Lׅ/dw1;

    .line 82
    .line 83
    invoke-direct {v14}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    sget-boolean v15, Lׅ/t30;->В:Z

    .line 87
    .line 88
    if-eqz v15, :cond_3

    .line 89
    .line 90
    if-nez v9, :cond_3

    .line 91
    .line 92
    const/16 v16, 0x1

    .line 93
    .line 94
    :goto_3
    const/16 v17, 0x0

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_3
    const/16 v16, 0x0

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :goto_4
    iget-boolean v6, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->l:Z

    .line 101
    .line 102
    const-string v7, "\n"

    .line 103
    .line 104
    if-eqz v3, :cond_4

    .line 105
    .line 106
    if-nez v4, :cond_6

    .line 107
    .line 108
    :cond_4
    if-nez v4, :cond_5

    .line 109
    .line 110
    const v1, 0x7f080497

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v14, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 118
    .line 119
    .line 120
    if-eqz v6, :cond_12

    .line 121
    .line 122
    invoke-virtual {v14}, Landroid/text/SpannableStringBuilder;->length()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-virtual {v14, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    const v3, 0x7f080144

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    new-instance v3, Lׅ/k1;

    .line 137
    .line 138
    const-string v4, "settings/buy_methods"

    .line 139
    .line 140
    invoke-direct {v3, v4}, Lׅ/k1;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v14, v2, v3}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    new-instance v2, Landroid/text/style/RelativeSizeSpan;

    .line 147
    .line 148
    const/high16 v3, 0x3fa00000    # 1.25f

    .line 149
    .line 150
    invoke-direct {v2, v3}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v14}, Landroid/text/SpannableStringBuilder;->length()I

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    const/16 v4, 0x21

    .line 158
    .line 159
    invoke-virtual {v14, v2, v1, v3, v4}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 160
    .line 161
    .line 162
    goto/16 :goto_7

    .line 163
    .line 164
    :cond_5
    if-nez v9, :cond_6

    .line 165
    .line 166
    const/4 v14, 0x0

    .line 167
    goto/16 :goto_7

    .line 168
    .line 169
    :cond_6
    const-string v4, "\ud83d\udc4d "

    .line 170
    .line 171
    move/from16 v18, v1

    .line 172
    .line 173
    const/high16 v1, 0x3fc00000    # 1.5f

    .line 174
    .line 175
    if-eqz v9, :cond_c

    .line 176
    .line 177
    const-string v3, "#"

    .line 178
    .line 179
    invoke-static {v10, v3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    const/4 v5, 0x1

    .line 184
    new-array v5, v5, [Ljava/lang/Object;

    .line 185
    .line 186
    aput-object v3, v5, v17

    .line 187
    .line 188
    const v3, 0x7f0804e0

    .line 189
    .line 190
    .line 191
    invoke-virtual {v2, v3, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    new-instance v5, Landroid/text/style/RelativeSizeSpan;

    .line 196
    .line 197
    invoke-direct {v5, v1}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v14, v3, v5}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    if-eqz v11, :cond_8

    .line 204
    .line 205
    invoke-virtual {v14, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 206
    .line 207
    .line 208
    if-eqz v16, :cond_7

    .line 209
    .line 210
    invoke-virtual {v14, v4}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 211
    .line 212
    .line 213
    :cond_7
    const v1, 0x7f08085c

    .line 214
    .line 215
    .line 216
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-virtual {v14, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 221
    .line 222
    .line 223
    goto/16 :goto_7

    .line 224
    .line 225
    :cond_8
    if-eqz v12, :cond_a

    .line 226
    .line 227
    invoke-virtual {v14, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 228
    .line 229
    .line 230
    if-eqz v16, :cond_9

    .line 231
    .line 232
    invoke-virtual {v14, v4}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 233
    .line 234
    .line 235
    :cond_9
    const v1, 0x7f08085b

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-virtual {v14, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 243
    .line 244
    .line 245
    goto/16 :goto_7

    .line 246
    .line 247
    :cond_a
    if-eqz v18, :cond_12

    .line 248
    .line 249
    invoke-virtual {v14, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 250
    .line 251
    .line 252
    if-eqz v16, :cond_b

    .line 253
    .line 254
    invoke-virtual {v14, v4}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 255
    .line 256
    .line 257
    :cond_b
    const v1, 0x7f080349

    .line 258
    .line 259
    .line 260
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {v14, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 265
    .line 266
    .line 267
    goto/16 :goto_7

    .line 268
    .line 269
    :cond_c
    if-eqz v8, :cond_d

    .line 270
    .line 271
    const v3, 0x7f0804df

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    new-instance v4, Landroid/text/style/RelativeSizeSpan;

    .line 279
    .line 280
    invoke-direct {v4, v1}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v14, v3, v4}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v14, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 287
    .line 288
    .line 289
    const v1, 0x7f080a30

    .line 290
    .line 291
    .line 292
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    invoke-virtual {v14, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 297
    .line 298
    .line 299
    goto/16 :goto_7

    .line 300
    .line 301
    :cond_d
    if-eqz v5, :cond_10

    .line 302
    .line 303
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    invoke-virtual {v5}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    invoke-virtual {v5}, Landroid/content/res/Configuration;->getLayoutDirection()I

    .line 312
    .line 313
    .line 314
    move-result v5

    .line 315
    const v8, 0x7f08021c

    .line 316
    .line 317
    .line 318
    const-string v9, ":"

    .line 319
    .line 320
    const-string v10, " "

    .line 321
    .line 322
    const/4 v12, 0x1

    .line 323
    if-ne v5, v12, :cond_e

    .line 324
    .line 325
    new-instance v5, Landroid/text/style/RelativeSizeSpan;

    .line 326
    .line 327
    invoke-direct {v5, v1}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v14, v3, v5}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v14, v10}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v14, v9}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {v14, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 344
    .line 345
    .line 346
    goto :goto_5

    .line 347
    :cond_e
    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v5

    .line 351
    invoke-virtual {v14, v5}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v14, v9}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v14, v10}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 358
    .line 359
    .line 360
    new-instance v5, Landroid/text/style/RelativeSizeSpan;

    .line 361
    .line 362
    invoke-direct {v5, v1}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v14, v3, v5}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    :goto_5
    if-eqz v11, :cond_11

    .line 369
    .line 370
    if-nez v13, :cond_11

    .line 371
    .line 372
    invoke-virtual {v14, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 373
    .line 374
    .line 375
    if-eqz v16, :cond_f

    .line 376
    .line 377
    invoke-virtual {v14, v4}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 378
    .line 379
    .line 380
    :cond_f
    const v1, 0x7f08085c

    .line 381
    .line 382
    .line 383
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    invoke-virtual {v14, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 388
    .line 389
    .line 390
    goto :goto_6

    .line 391
    :cond_10
    invoke-virtual {v14, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v14, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 395
    .line 396
    .line 397
    if-nez v13, :cond_11

    .line 398
    .line 399
    const v1, 0x7f0804a0

    .line 400
    .line 401
    .line 402
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    invoke-virtual {v14, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 407
    .line 408
    .line 409
    :cond_11
    :goto_6
    if-eqz v13, :cond_12

    .line 410
    .line 411
    invoke-virtual {v14, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 412
    .line 413
    .line 414
    const v1, 0x7f080851

    .line 415
    .line 416
    .line 417
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    invoke-virtual {v14, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v14, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 425
    .line 426
    .line 427
    const v1, 0x7f080a43

    .line 428
    .line 429
    .line 430
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    new-instance v2, Lׅ/k1;

    .line 435
    .line 436
    const-string v3, "settings/feature_packages#restore_purchase"

    .line 437
    .line 438
    invoke-direct {v2, v3}, Lׅ/k1;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v14, v1, v2}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    :cond_12
    :goto_7
    iput-object v14, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->n:Lׅ/dw1;

    .line 445
    .line 446
    if-nez v6, :cond_15

    .line 447
    .line 448
    sget-boolean v1, Lׅ/t30;->В:Z

    .line 449
    .line 450
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    iget-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->D:Z

    .line 455
    .line 456
    new-instance v3, Lׅ/dw1;

    .line 457
    .line 458
    invoke-direct {v3}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 459
    .line 460
    .line 461
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 462
    .line 463
    .line 464
    move-result-object v4

    .line 465
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 466
    .line 467
    .line 468
    move-result-object v4

    .line 469
    const/4 v5, 0x2

    .line 470
    const/high16 v6, 0x41700000    # 15.0f

    .line 471
    .line 472
    invoke-static {v5, v6, v4}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 473
    .line 474
    .line 475
    move-result v4

    .line 476
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 477
    .line 478
    .line 479
    move-result v4

    .line 480
    new-instance v5, Lׅ/dw1;

    .line 481
    .line 482
    invoke-direct {v5}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 483
    .line 484
    .line 485
    const-string v6, "\u25cf   "

    .line 486
    .line 487
    invoke-virtual {v5, v6}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 488
    .line 489
    .line 490
    const v7, 0x7f080299

    .line 491
    .line 492
    .line 493
    invoke-static {v1, v7, v15}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v7

    .line 497
    invoke-virtual {v5, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 498
    .line 499
    .line 500
    invoke-static {v4}, Lׅ/t30;->B(I)Landroid/text/style/LeadingMarginSpan$Standard;

    .line 501
    .line 502
    .line 503
    move-result-object v7

    .line 504
    invoke-virtual {v3, v5, v7}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    const-string v5, "\n\n"

    .line 508
    .line 509
    invoke-virtual {v3, v5}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 510
    .line 511
    .line 512
    new-instance v7, Lׅ/dw1;

    .line 513
    .line 514
    invoke-direct {v7}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v7, v6}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 518
    .line 519
    .line 520
    const v8, 0x7f08029b

    .line 521
    .line 522
    .line 523
    invoke-static {v1, v8, v15}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v8

    .line 527
    invoke-virtual {v7, v8}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 528
    .line 529
    .line 530
    invoke-static {v4}, Lׅ/t30;->B(I)Landroid/text/style/LeadingMarginSpan$Standard;

    .line 531
    .line 532
    .line 533
    move-result-object v8

    .line 534
    invoke-virtual {v3, v7, v8}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v3, v5}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 538
    .line 539
    .line 540
    new-instance v7, Lׅ/dw1;

    .line 541
    .line 542
    invoke-direct {v7}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v7, v6}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 546
    .line 547
    .line 548
    const v8, 0x7f08029c

    .line 549
    .line 550
    .line 551
    invoke-static {v1, v8, v15}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v8

    .line 555
    invoke-virtual {v7, v8}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 556
    .line 557
    .line 558
    invoke-static {v4}, Lׅ/t30;->B(I)Landroid/text/style/LeadingMarginSpan$Standard;

    .line 559
    .line 560
    .line 561
    move-result-object v8

    .line 562
    invoke-virtual {v3, v7, v8}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 563
    .line 564
    .line 565
    if-eqz v2, :cond_14

    .line 566
    .line 567
    invoke-virtual {v3, v5}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 568
    .line 569
    .line 570
    new-instance v2, Lׅ/dw1;

    .line 571
    .line 572
    invoke-direct {v2}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 573
    .line 574
    .line 575
    if-eqz v15, :cond_13

    .line 576
    .line 577
    const-string v6, "\ud83d\udd25 "

    .line 578
    .line 579
    :cond_13
    invoke-virtual {v2, v6}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 580
    .line 581
    .line 582
    const v5, 0x7f08029d

    .line 583
    .line 584
    .line 585
    invoke-static {v1, v5, v15}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v1

    .line 589
    invoke-virtual {v2, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 590
    .line 591
    .line 592
    invoke-static {v4}, Lׅ/t30;->B(I)Landroid/text/style/LeadingMarginSpan$Standard;

    .line 593
    .line 594
    .line 595
    move-result-object v1

    .line 596
    invoke-virtual {v3, v2, v1}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 597
    .line 598
    .line 599
    :cond_14
    invoke-virtual {v0, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 600
    .line 601
    .line 602
    :cond_15
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 603
    .line 604
    .line 605
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->notifyChanged()V

    .line 606
    .line 607
    .line 608
    return-void
.end method

.method public final x(Lcom/maxmpz/widget/base/FastLayout;ILandroid/widget/TextView;Landroid/widget/TextView;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const p3, 0x7f0202b4

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, p3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p6, p2, p1}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p6, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 20
    .line 21
    const p2, 0xf0d0148

    .line 22
    .line 23
    .line 24
    iput p2, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 25
    .line 26
    const p2, 0xf0d015c

    .line 27
    .line 28
    .line 29
    iput p2, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 30
    .line 31
    const-string p2, "fp"

    .line 32
    .line 33
    iput-object p2, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 34
    .line 35
    const p1, 0x7f0d0537

    .line 36
    .line 37
    .line 38
    iget-object p2, p5, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 39
    .line 40
    iput p1, p2, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 41
    .line 42
    const-string p1, "settings/feature_packages?no_backstack=1"

    .line 43
    .line 44
    iget-object p2, p7, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 45
    .line 46
    iput-object p1, p2, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 47
    .line 48
    return-void
.end method

.method public final y()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->E:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->u:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->t:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->s:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final К()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->К()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->z:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final у()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/FeaturePackPref;->z:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method
