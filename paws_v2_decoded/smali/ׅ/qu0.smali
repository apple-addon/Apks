.class public final Lׅ/qu0;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic P:I

.field public final synthetic р:Lׅ/ru0;


# direct methods
.method public synthetic constructor <init>(Lׅ/ru0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/qu0;->P:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/qu0;->р:Lׅ/ru0;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget v3, v0, Lׅ/qu0;->P:I

    .line 6
    .line 7
    packed-switch v3, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, Lׅ/qu0;->р:Lׅ/ru0;

    .line 11
    .line 12
    iget-object v3, v3, Lׅ/ru0;->A:Landroid/view/View;

    .line 13
    .line 14
    double-to-float v1, v1

    .line 15
    invoke-virtual {v3, v1}, Landroid/view/View;->setAlpha(F)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    double-to-float v1, v1

    .line 20
    iget-object v2, v0, Lׅ/qu0;->р:Lׅ/ru0;

    .line 21
    .line 22
    iget v3, v2, Lׅ/ru0;->р:F

    .line 23
    .line 24
    iget v4, v2, Lׅ/ru0;->p:F

    .line 25
    .line 26
    invoke-static {v1, v3, v4}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iget-object v3, v2, Lׅ/ru0;->A:Landroid/view/View;

    .line 31
    .line 32
    invoke-virtual {v3, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 33
    .line 34
    .line 35
    float-to-double v3, v1

    .line 36
    iput-wide v3, v2, Lׅ/ru0;->H:D

    .line 37
    .line 38
    iget-object v1, v2, Lׅ/ru0;->B:Lׅ/vl0;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/maxmpz/widget/list/PowerList;->E0()Lׅ/r61;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v2, :cond_c

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    invoke-interface {v2, v8}, Lׅ/r61;->a(Z)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_c

    .line 52
    .line 53
    iget-object v2, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 54
    .line 55
    invoke-virtual {v2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    instance-of v3, v2, Lׅ/n62;

    .line 60
    .line 61
    const/4 v14, 0x1

    .line 62
    if-eqz v3, :cond_0

    .line 63
    .line 64
    check-cast v2, Lׅ/n62;

    .line 65
    .line 66
    iget-object v3, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Lׅ/n62;->f0(Lׅ/ej0;)V

    .line 69
    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    const/4 v2, 0x0

    .line 74
    :goto_0
    iget-object v3, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 75
    .line 76
    iget-object v4, v3, Lׅ/ej0;->А:Lׅ/rt;

    .line 77
    .line 78
    iget-object v4, v4, Lׅ/rt;->X:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v4, Lׅ/aj0;

    .line 81
    .line 82
    instance-of v5, v4, Lׅ/n62;

    .line 83
    .line 84
    if-eqz v5, :cond_1

    .line 85
    .line 86
    check-cast v4, Lׅ/n62;

    .line 87
    .line 88
    invoke-virtual {v4, v3}, Lׅ/n62;->f0(Lׅ/ej0;)V

    .line 89
    .line 90
    .line 91
    const/4 v2, 0x1

    .line 92
    :cond_1
    if-eqz v2, :cond_c

    .line 93
    .line 94
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 95
    .line 96
    iget-object v2, v1, Lׅ/ej0;->А:Lׅ/rt;

    .line 97
    .line 98
    iget-object v3, v1, Lׅ/ej0;->B:Lׅ/rt;

    .line 99
    .line 100
    iget-object v4, v2, Lׅ/rt;->X:Ljava/lang/Object;

    .line 101
    .line 102
    move-object v7, v4

    .line 103
    check-cast v7, Lׅ/aj0;

    .line 104
    .line 105
    if-eqz v7, :cond_2

    .line 106
    .line 107
    invoke-virtual {v7}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    const/4 v4, 0x0

    .line 113
    :goto_1
    iget v5, v1, Lׅ/ej0;->x:I

    .line 114
    .line 115
    if-eqz v5, :cond_3

    .line 116
    .line 117
    const/4 v5, 0x1

    .line 118
    goto :goto_2

    .line 119
    :cond_3
    const/4 v5, 0x0

    .line 120
    :goto_2
    iget-object v6, v3, Lׅ/rt;->X:Ljava/lang/Object;

    .line 121
    .line 122
    move-object v13, v6

    .line 123
    check-cast v13, Lׅ/aj0;

    .line 124
    .line 125
    const/16 v6, -0xa

    .line 126
    .line 127
    if-eqz v13, :cond_9

    .line 128
    .line 129
    invoke-virtual {v13}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    if-eqz v5, :cond_6

    .line 134
    .line 135
    array-length v5, v9

    .line 136
    if-lez v5, :cond_9

    .line 137
    .line 138
    if-eq v9, v4, :cond_9

    .line 139
    .line 140
    array-length v5, v9

    .line 141
    const/4 v10, 0x0

    .line 142
    :goto_3
    if-ge v10, v5, :cond_9

    .line 143
    .line 144
    move-object v11, v9

    .line 145
    aget-object v9, v11, v10

    .line 146
    .line 147
    if-eqz v9, :cond_4

    .line 148
    .line 149
    iget-boolean v12, v9, Lׅ/s51;->x:Z

    .line 150
    .line 151
    if-nez v12, :cond_4

    .line 152
    .line 153
    iget v12, v9, Lׅ/s51;->В:I

    .line 154
    .line 155
    if-eq v6, v12, :cond_5

    .line 156
    .line 157
    :cond_4
    move/from16 v16, v10

    .line 158
    .line 159
    move-object v8, v11

    .line 160
    goto :goto_4

    .line 161
    :cond_5
    move v12, v10

    .line 162
    iget v10, v1, Lׅ/ej0;->х:F

    .line 163
    .line 164
    move-object v15, v11

    .line 165
    iget-boolean v11, v1, Lׅ/ej0;->y:Z

    .line 166
    .line 167
    move/from16 v16, v12

    .line 168
    .line 169
    iget v12, v3, Lׅ/rt;->B:I

    .line 170
    .line 171
    move-object/from16 v17, v15

    .line 172
    .line 173
    const/4 v15, 0x1

    .line 174
    move-object/from16 v8, v17

    .line 175
    .line 176
    invoke-static/range {v9 .. v15}, Lׅ/yn1;->A(Lׅ/s51;FZILׅ/aj0;ZZ)V

    .line 177
    .line 178
    .line 179
    :goto_4
    add-int/lit8 v10, v16, 0x1

    .line 180
    .line 181
    move-object v9, v8

    .line 182
    const/4 v8, 0x0

    .line 183
    goto :goto_3

    .line 184
    :cond_6
    move-object v8, v9

    .line 185
    array-length v5, v8

    .line 186
    array-length v5, v8

    .line 187
    const/4 v9, 0x0

    .line 188
    :goto_5
    if-ge v9, v5, :cond_9

    .line 189
    .line 190
    aget-object v10, v8, v9

    .line 191
    .line 192
    if-eqz v10, :cond_8

    .line 193
    .line 194
    iget-boolean v11, v10, Lׅ/s51;->x:Z

    .line 195
    .line 196
    if-nez v11, :cond_8

    .line 197
    .line 198
    iget v11, v10, Lׅ/s51;->В:I

    .line 199
    .line 200
    if-eq v6, v11, :cond_7

    .line 201
    .line 202
    goto :goto_6

    .line 203
    :cond_7
    iget v11, v3, Lׅ/rt;->B:I

    .line 204
    .line 205
    invoke-static {v11, v10}, Lׅ/yn1;->А(ILׅ/s51;)V

    .line 206
    .line 207
    .line 208
    :cond_8
    :goto_6
    add-int/lit8 v9, v9, 0x1

    .line 209
    .line 210
    goto :goto_5

    .line 211
    :cond_9
    if-eqz v7, :cond_c

    .line 212
    .line 213
    if-eqz v4, :cond_c

    .line 214
    .line 215
    array-length v10, v4

    .line 216
    const/4 v11, 0x0

    .line 217
    :goto_7
    if-ge v11, v10, :cond_c

    .line 218
    .line 219
    aget-object v3, v4, v11

    .line 220
    .line 221
    if-eqz v3, :cond_a

    .line 222
    .line 223
    iget-boolean v5, v3, Lׅ/s51;->x:Z

    .line 224
    .line 225
    if-nez v5, :cond_a

    .line 226
    .line 227
    iget v5, v3, Lׅ/s51;->В:I

    .line 228
    .line 229
    if-eq v6, v5, :cond_b

    .line 230
    .line 231
    :cond_a
    move-object v12, v4

    .line 232
    const/4 v8, 0x0

    .line 233
    const/16 v13, -0xa

    .line 234
    .line 235
    goto :goto_8

    .line 236
    :cond_b
    move-object v5, v4

    .line 237
    iget v4, v1, Lׅ/ej0;->х:F

    .line 238
    .line 239
    move-object v8, v5

    .line 240
    iget-boolean v5, v1, Lׅ/ej0;->y:Z

    .line 241
    .line 242
    const/16 v9, -0xa

    .line 243
    .line 244
    iget v6, v2, Lׅ/rt;->B:I

    .line 245
    .line 246
    const/16 v12, -0xa

    .line 247
    .line 248
    const/4 v9, 0x1

    .line 249
    move-object v12, v8

    .line 250
    const/4 v8, 0x0

    .line 251
    const/16 v13, -0xa

    .line 252
    .line 253
    invoke-static/range {v3 .. v9}, Lׅ/yn1;->A(Lׅ/s51;FZILׅ/aj0;ZZ)V

    .line 254
    .line 255
    .line 256
    :goto_8
    add-int/lit8 v11, v11, 0x1

    .line 257
    .line 258
    move-object v4, v12

    .line 259
    const/16 v6, -0xa

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_c
    return-void

    .line 263
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public Р()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/qu0;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Lׅ/qu0;->р:Lׅ/ru0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, v0, Lׅ/ru0;->P:I

    .line 11
    .line 12
    return-void

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
