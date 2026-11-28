.class public final Lׅ/С;
.super Lׅ/yc;
.source "_"

# interfaces
.implements Lׅ/a21;
.implements Lׅ/b21;
.implements Lׅ/z11;
.implements Lׅ/d21;
.implements Lׅ/f21;


# instance fields
.field public b:Z


# virtual methods
.method public final A0()Z
    .locals 7

    .line 1
    sget-object v0, Lׅ/q20;->B0:Lׅ/zf0;

    .line 2
    .line 3
    sget-object v2, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    const/4 v3, 0x2

    .line 6
    invoke-static {v2, v3}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v6, 0x1

    .line 11
    if-lt v3, v6, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v3, 0x4

    .line 15
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-ne v2, v3, :cond_1

    .line 20
    .line 21
    :goto_0
    iget v0, v0, Lׅ/zf0;->А:I

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget v0, v0, Lׅ/zf0;->B:I

    .line 25
    .line 26
    :goto_1
    const v2, 0x7f0d0037

    .line 27
    .line 28
    .line 29
    iget-object v3, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 30
    .line 31
    iget-object v4, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 32
    .line 33
    packed-switch v0, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :pswitch_0
    invoke-static {v3, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    const v2, 0x7f0d0022

    .line 44
    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    move-object v1, p0

    .line 48
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return v6

    .line 52
    :pswitch_1
    invoke-static {v3, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const/4 v4, 0x0

    .line 57
    const/4 v5, 0x0

    .line 58
    const v2, 0x7f0d0022

    .line 59
    .line 60
    .line 61
    const/4 v3, 0x5

    .line 62
    move-object v1, p0

    .line 63
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return v6

    .line 67
    :pswitch_2
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 68
    .line 69
    iget-object v2, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 70
    .line 71
    invoke-static {v0, v2}, Lׅ/pl2;->у(Lׅ/ii1;Lׅ/m22;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_2

    .line 76
    .line 77
    :goto_2
    const/4 v0, 0x0

    .line 78
    return v0

    .line 79
    :cond_2
    invoke-interface {v4}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 84
    .line 85
    iget-object v0, v0, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 86
    .line 87
    const/4 v4, 0x0

    .line 88
    const/4 v5, 0x0

    .line 89
    const v2, 0x7f0d0466

    .line 90
    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    move-object v1, p0

    .line 94
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return v6

    .line 98
    :pswitch_3
    invoke-static {v3, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const/4 v4, 0x0

    .line 103
    const/4 v5, 0x0

    .line 104
    const v2, 0x7f0d03f0

    .line 105
    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    move-object v1, p0

    .line 109
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    return v6

    .line 113
    :pswitch_4
    invoke-interface {v4}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 118
    .line 119
    iget-object v0, v0, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 120
    .line 121
    const/4 v4, 0x0

    .line 122
    const/4 v5, 0x0

    .line 123
    const v2, 0x7f0d007c

    .line 124
    .line 125
    .line 126
    const/4 v3, 0x0

    .line 127
    move-object v1, p0

    .line 128
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    return v6

    .line 132
    :pswitch_5
    invoke-interface {v4}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 137
    .line 138
    iget-object v0, v0, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 139
    .line 140
    const/4 v4, 0x0

    .line 141
    const/4 v5, 0x0

    .line 142
    const v2, 0x7f0d007b

    .line 143
    .line 144
    .line 145
    const/4 v3, 0x0

    .line 146
    move-object v1, p0

    .line 147
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    return v6

    .line 151
    :pswitch_6
    invoke-static {v3, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    const/4 v4, 0x0

    .line 156
    const/4 v5, 0x0

    .line 157
    const v2, 0x7f0d0447

    .line 158
    .line 159
    .line 160
    const/4 v3, 0x0

    .line 161
    move-object v1, p0

    .line 162
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    return v6

    .line 166
    :pswitch_7
    invoke-interface {v4}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 171
    .line 172
    iget-object v0, v0, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 173
    .line 174
    const/4 v4, 0x0

    .line 175
    const/4 v5, 0x0

    .line 176
    const v2, 0x7f0d0061

    .line 177
    .line 178
    .line 179
    const/4 v3, 0x0

    .line 180
    move-object v1, p0

    .line 181
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    return v6

    .line 185
    :pswitch_8
    invoke-static {v3, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    const/4 v4, 0x0

    .line 190
    const/4 v5, 0x0

    .line 191
    const v2, 0x7f0d005e

    .line 192
    .line 193
    .line 194
    const/4 v3, 0x0

    .line 195
    move-object v1, p0

    .line 196
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    return v6

    .line 200
    :pswitch_9
    invoke-interface {v4}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 205
    .line 206
    iget-object v0, v0, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 207
    .line 208
    const/4 v4, 0x0

    .line 209
    const/4 v5, 0x0

    .line 210
    const v2, 0x7f0d0075

    .line 211
    .line 212
    .line 213
    const/4 v3, 0x0

    .line 214
    move-object v1, p0

    .line 215
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    return v6

    .line 219
    :pswitch_a
    invoke-interface {v4}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 224
    .line 225
    iget-object v0, v0, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 226
    .line 227
    const/4 v4, 0x0

    .line 228
    const/4 v5, 0x0

    .line 229
    const v2, 0x7f0d0068

    .line 230
    .line 231
    .line 232
    const/4 v3, 0x0

    .line 233
    move-object v1, p0

    .line 234
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    return v6

    .line 238
    nop

    .line 239
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final B0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/С;->b:Z

    .line 3
    .line 4
    invoke-super {p0}, Lׅ/sd;->i0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final C0(IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/aj0;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/sd;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    sget-object v0, Lׅ/p20;->F:Lׅ/mt1;

    .line 18
    .line 19
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    invoke-interface {v1}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-interface {v1}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 42
    .line 43
    invoke-virtual {p2, p1}, Lׅ/vl0;->A(I)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iput p1, v0, Lׅ/P;->r:I

    .line 48
    .line 49
    return-void
.end method

.method public final D()I
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    return v0
.end method

.method public final E()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final H(Ljava/lang/Object;Lׅ/aj0;)Lׅ/aj0;
    .locals 29

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lׅ/nk0;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Lׅ/P;

    .line 8
    .line 9
    iget v4, v0, Lׅ/nk0;->X:I

    .line 10
    .line 11
    iget v5, v0, Lׅ/nk0;->B:F

    .line 12
    .line 13
    iget v6, v0, Lׅ/nk0;->А:I

    .line 14
    .line 15
    iget v7, v0, Lׅ/nk0;->A:I

    .line 16
    .line 17
    iget v8, v0, Lׅ/nk0;->х:I

    .line 18
    .line 19
    iget v9, v0, Lׅ/nk0;->Х:I

    .line 20
    .line 21
    iget v10, v0, Lׅ/nk0;->у:I

    .line 22
    .line 23
    iget v11, v0, Lׅ/nk0;->К:I

    .line 24
    .line 25
    iget v12, v0, Lׅ/nk0;->K:I

    .line 26
    .line 27
    iget v13, v0, Lׅ/nk0;->Н:I

    .line 28
    .line 29
    iget v14, v0, Lׅ/nk0;->Р:I

    .line 30
    .line 31
    iget v15, v0, Lׅ/nk0;->P:I

    .line 32
    .line 33
    iget v1, v0, Lׅ/nk0;->р:I

    .line 34
    .line 35
    iget v2, v0, Lׅ/nk0;->c:I

    .line 36
    .line 37
    iget v3, v0, Lׅ/nk0;->a:F

    .line 38
    .line 39
    move/from16 v16, v1

    .line 40
    .line 41
    iget-boolean v1, v0, Lׅ/nk0;->e:Z

    .line 42
    .line 43
    move/from16 v19, v1

    .line 44
    .line 45
    iget v1, v0, Lׅ/nk0;->b:F

    .line 46
    .line 47
    move/from16 v20, v1

    .line 48
    .line 49
    iget-boolean v1, v0, Lׅ/nk0;->f:Z

    .line 50
    .line 51
    move/from16 v21, v1

    .line 52
    .line 53
    iget v1, v0, Lׅ/nk0;->d:F

    .line 54
    .line 55
    move/from16 v22, v1

    .line 56
    .line 57
    iget-boolean v1, v0, Lׅ/nk0;->g:Z

    .line 58
    .line 59
    move/from16 v23, v1

    .line 60
    .line 61
    iget v1, v0, Lׅ/nk0;->h:F

    .line 62
    .line 63
    move/from16 v24, v1

    .line 64
    .line 65
    iget v1, v0, Lׅ/nk0;->i:F

    .line 66
    .line 67
    move/from16 v25, v1

    .line 68
    .line 69
    iget v1, v0, Lׅ/nk0;->x:F

    .line 70
    .line 71
    move/from16 v26, v1

    .line 72
    .line 73
    iget v1, v0, Lׅ/nk0;->y:F

    .line 74
    .line 75
    move/from16 v27, v1

    .line 76
    .line 77
    iget-boolean v1, v0, Lׅ/nk0;->p:Z

    .line 78
    .line 79
    if-eqz v1, :cond_0

    .line 80
    .line 81
    :goto_0
    move-object/from16 v28, v0

    .line 82
    .line 83
    move/from16 v17, v2

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_0
    const/4 v0, 0x0

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    new-instance v2, Lׅ/C;

    .line 89
    .line 90
    move/from16 v18, v3

    .line 91
    .line 92
    move-object/from16 v3, p0

    .line 93
    .line 94
    invoke-direct/range {v2 .. v28}, Lׅ/C;-><init>(Lׅ/С;IFIIIIIIIIIIIIFZFZFZFFFFLׅ/nk0;)V

    .line 95
    .line 96
    .line 97
    const/4 v0, 0x1

    .line 98
    iput-boolean v0, v2, Lׅ/P;->W:Z

    .line 99
    .line 100
    iput-boolean v0, v2, Lׅ/P;->Y:Z

    .line 101
    .line 102
    return-object v2
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 6

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    new-instance v0, Lׅ/Р;

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 6
    .line 7
    invoke-interface {p1}, Lׅ/g21;->getViewCache()Lׅ/u62;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-interface {p1, v1}, Lׅ/g21;->G0(Z)[I

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 19
    .line 20
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 21
    .line 22
    invoke-direct/range {v0 .. v5}, Lׅ/af;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V

    .line 23
    .line 24
    .line 25
    iget-object p1, v0, Lׅ/md;->O:Lׅ/ld;

    .line 26
    .line 27
    check-cast p1, Lׅ/tc;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    iput v1, p1, Lׅ/ld;->X:I

    .line 31
    .line 32
    const v1, 0x7f04006c

    .line 33
    .line 34
    .line 35
    iput v1, p1, Lׅ/ld;->А:I

    .line 36
    .line 37
    return-object v0
.end method

.method public final Q()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final a0()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/sd;->a0()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lׅ/sd;->x:I

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 10
    .line 11
    check-cast v0, Lׅ/O;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-boolean v1, v0, Lׅ/kl0;->Х:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget v0, v0, Lׅ/kl0;->Р:I

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, v0, v1}, Lׅ/С;->C0(IZ)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final b0(Lׅ/s51;Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 4
    .line 5
    check-cast p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 6
    .line 7
    invoke-static {p1, v0, p2}, Lׅ/pl2;->j(Lׅ/ii1;Lׅ/m22;Lcom/maxmpz/widget/base/FastLayout;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final c0(Lׅ/kl0;)Z
    .locals 0

    .line 1
    check-cast p1, Lׅ/O;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 4
    .line 5
    check-cast p1, Lׅ/P;

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/P;->v:[Lׅ/s51;

    .line 8
    .line 9
    invoke-static {p1}, Lׅ/mr;->N([Lׅ/s51;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method public final e(I)Landroid/net/Uri;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/sd;->L()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    :cond_0
    :goto_0
    move-object v2, v1

    .line 9
    goto :goto_2

    .line 10
    :cond_1
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    if-ne p1, v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 15
    .line 16
    check-cast v0, Lׅ/P;

    .line 17
    .line 18
    iget v0, v0, Lׅ/P;->r:I

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move v0, p1

    .line 22
    :goto_1
    iget-object v2, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 23
    .line 24
    check-cast v2, Lׅ/qd;

    .line 25
    .line 26
    if-nez v2, :cond_3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    iget-object v3, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 30
    .line 31
    if-nez v3, :cond_4

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_4
    invoke-virtual {v2}, Lׅ/kl0;->А()Landroid/database/Cursor;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    if-nez v2, :cond_5

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_5
    if-ltz v0, :cond_0

    .line 42
    .line 43
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-lt v0, v3, :cond_6

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_6
    invoke-interface {v2, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_7

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_7
    :goto_2
    if-nez v2, :cond_8

    .line 58
    .line 59
    return-object v1

    .line 60
    :cond_8
    const/4 v0, 0x0

    .line 61
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    invoke-virtual {p0, p1, v0, v1}, Lׅ/С;->y0(IJ)Landroid/net/Uri;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1
.end method

.method public final e0(Lׅ/sd;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/sd;->с()Lׅ/rg1;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, v0, Lׅ/m22;->Y:Lׅ/rg1;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lׅ/rg1;->q(Lׅ/rg1;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 21
    .line 22
    invoke-interface {v0}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 29
    .line 30
    iget-object v1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 31
    .line 32
    invoke-virtual {v0, v1, p2}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    iget-object p2, p2, Lׅ/s51;->A:Landroid/view/View;

    .line 39
    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    invoke-virtual {p2, p1}, Landroid/view/View;->setActivated(Z)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public final i()I
    .locals 1

    .line 1
    const v0, 0x7f0d0053

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final i0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/aj0;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lׅ/С;->b:Z

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Lׅ/С;->B0()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final j(I)I
    .locals 0

    .line 1
    const/high16 p1, -0x80000000

    .line 2
    .line 3
    return p1
.end method

.method public final l()Landroid/net/Uri;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final m([I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f04008b

    .line 3
    .line 4
    .line 5
    aput v1, p1, v0

    .line 6
    .line 7
    sget-object v0, Lׅ/q20;->с:Lׅ/pt1;

    .line 8
    .line 9
    iget v0, v0, Lׅ/zf0;->А:I

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const v0, 0x7f0d0299

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const v0, 0x7f0d013c

    .line 18
    .line 19
    .line 20
    :goto_0
    const/4 v1, 0x1

    .line 21
    aput v0, p1, v1

    .line 22
    .line 23
    return v1
.end method

.method public final n()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    iget v0, v0, Lׅ/P;->r:I

    .line 6
    .line 7
    return v0
.end method

.method public final n0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final o0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final q(I)I
    .locals 0

    .line 1
    const/high16 p1, -0x80000000

    .line 2
    .line 3
    return p1
.end method

.method public final r()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final s0(Lׅ/m22;Z)V
    .locals 7

    .line 1
    iput-object p1, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0, p1}, Lׅ/yc;->w0(ILׅ/m22;)J

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 8
    .line 9
    invoke-interface {v1}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 14
    .line 15
    iget-object v1, v1, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    const v2, 0x7f0d0656

    .line 18
    .line 19
    .line 20
    invoke-interface {v1, v2, v0, v0, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget v1, p1, Lׅ/m22;->y:I

    .line 27
    .line 28
    iget-object v2, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 29
    .line 30
    check-cast v2, Lׅ/O;

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    iput v1, v2, Lׅ/kl0;->Р:I

    .line 35
    .line 36
    :cond_1
    iget-object v2, p0, Lׅ/sd;->P:Lׅ/md;

    .line 37
    .line 38
    check-cast v2, Lׅ/Р;

    .line 39
    .line 40
    iget-boolean v3, p1, Lׅ/m22;->d:Z

    .line 41
    .line 42
    iget-object v4, p1, Lׅ/m22;->a:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v5, p1, Lׅ/m22;->b:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v6, v2, Lׅ/c4;->P:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v6, Landroid/content/Context;

    .line 49
    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const v4, 0x7f080488

    .line 56
    .line 57
    .line 58
    invoke-virtual {v6, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    :goto_0
    iput-object v4, v2, Lׅ/Р;->m:Ljava/lang/String;

    .line 63
    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const v3, 0x7f080486

    .line 70
    .line 71
    .line 72
    invoke-virtual {v6, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    :goto_1
    iput-object v5, v2, Lׅ/Р;->n:Ljava/lang/String;

    .line 77
    .line 78
    iget v2, p0, Lׅ/sd;->x:I

    .line 79
    .line 80
    const/4 v3, 0x1

    .line 81
    if-eq v2, v3, :cond_7

    .line 82
    .line 83
    const/4 v4, 0x2

    .line 84
    if-ne v2, v4, :cond_4

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    if-eqz p2, :cond_6

    .line 88
    .line 89
    invoke-virtual {p1}, Lׅ/m22;->х()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eq p1, v3, :cond_5

    .line 94
    .line 95
    if-eq p1, v4, :cond_5

    .line 96
    .line 97
    const/4 p2, 0x3

    .line 98
    if-eq p1, p2, :cond_5

    .line 99
    .line 100
    const/4 p2, 0x4

    .line 101
    if-eq p1, p2, :cond_5

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_5
    const/4 v0, 0x1

    .line 105
    :cond_6
    :goto_2
    invoke-virtual {p0, v1, v0}, Lׅ/С;->C0(IZ)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_7
    :goto_3
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 110
    .line 111
    check-cast p1, Lׅ/P;

    .line 112
    .line 113
    iput v1, p1, Lׅ/P;->r:I

    .line 114
    .line 115
    return-void
.end method

.method public final t0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final u0(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final x()J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    iget v0, v0, Lׅ/P;->r:I

    .line 6
    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/sd;->P:Lׅ/md;

    .line 10
    .line 11
    check-cast v1, Lׅ/Р;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lׅ/xc;->х(I)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    return-wide v0

    .line 18
    :cond_0
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    return-wide v0
.end method

.method public final x0(Lׅ/sd;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    instance-of v0, p1, Lׅ/jn1;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    return v2

    .line 13
    :cond_1
    instance-of v0, p1, Lׅ/oo0;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    return v2

    .line 18
    :cond_2
    instance-of v0, p1, Lׅ/w40;

    .line 19
    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    return v2

    .line 23
    :cond_3
    instance-of v0, p1, Lׅ/t22;

    .line 24
    .line 25
    if-nez v0, :cond_4

    .line 26
    .line 27
    return v1

    .line 28
    :cond_4
    check-cast p1, Lׅ/t22;

    .line 29
    .line 30
    iget-object p1, p1, Lׅ/sd;->H:Lׅ/ii1;

    .line 31
    .line 32
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 33
    .line 34
    instance-of v0, p1, Lׅ/ie1;

    .line 35
    .line 36
    if-eqz v0, :cond_6

    .line 37
    .line 38
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 39
    .line 40
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 41
    .line 42
    instance-of v3, v0, Lׅ/qg1;

    .line 43
    .line 44
    if-eqz v3, :cond_5

    .line 45
    .line 46
    invoke-interface {v0, p1}, Lׅ/rg1;->q(Lׅ/rg1;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_6

    .line 51
    .line 52
    :cond_5
    return v2

    .line 53
    :cond_6
    return v1
.end method

.method public final y(Lׅ/s51;Landroid/view/View;)Z
    .locals 7

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const p2, 0x7f0d057e

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 12
    .line 13
    invoke-interface {p1}, Lׅ/g21;->o()Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v5, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    const v3, 0x7f0d053c

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    move-object v2, p0

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return v0

    .line 28
    :cond_0
    move-object v2, p0

    .line 29
    const p2, 0x7f0d001e

    .line 30
    .line 31
    .line 32
    if-ne p1, p2, :cond_3

    .line 33
    .line 34
    sget-object p1, Lׅ/p20;->p2:Lׅ/zf0;

    .line 35
    .line 36
    sget-object p2, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 37
    .line 38
    const/4 v1, 0x2

    .line 39
    invoke-static {p2, v1}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-lt v1, v0, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v1, 0x4

    .line 47
    invoke-virtual {p2, v1}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-ne p2, v1, :cond_2

    .line 52
    .line 53
    :goto_0
    iget p1, p1, Lׅ/zf0;->А:I

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    iget p1, p1, Lׅ/zf0;->B:I

    .line 57
    .line 58
    :goto_1
    invoke-virtual {p0, p1}, Lׅ/С;->z0(I)V

    .line 59
    .line 60
    .line 61
    return v0

    .line 62
    :cond_3
    const/4 p1, 0x0

    .line 63
    return p1
.end method

.method public final y0(IJ)Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    iget-object v0, v0, Lׅ/m22;->i:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {v0, p2}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const/high16 p3, -0x80000000

    .line 26
    .line 27
    if-ne p1, p3, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 30
    .line 31
    check-cast p1, Lׅ/P;

    .line 32
    .line 33
    iget p1, p1, Lׅ/P;->r:I

    .line 34
    .line 35
    :cond_1
    const/4 p3, -0x1

    .line 36
    if-eq p1, p3, :cond_2

    .line 37
    .line 38
    const-string p3, "pos"

    .line 39
    .line 40
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p2, p3, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public final z()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    iget v0, v0, Lׅ/P;->r:I

    .line 6
    .line 7
    return v0
.end method

.method public final z0(I)V
    .locals 6

    .line 1
    const/4 v2, 0x1

    .line 2
    const v3, 0x7f0d0037

    .line 3
    .line 4
    .line 5
    iget-object v4, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 6
    .line 7
    if-eq p1, v2, :cond_3

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    iget-object v5, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 11
    .line 12
    if-eq p1, v2, :cond_2

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    if-eq p1, v2, :cond_1

    .line 16
    .line 17
    const/4 v2, 0x4

    .line 18
    if-eq p1, v2, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-static {v4, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const v2, 0x7f0d03f0

    .line 28
    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    move-object v1, p0

    .line 32
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-interface {v5}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 41
    .line 42
    iget-object v0, v0, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    const v2, 0x7f0d007c

    .line 47
    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    move-object v1, p0

    .line 51
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    invoke-interface {v5}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 60
    .line 61
    iget-object v0, v0, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    const/4 v5, 0x0

    .line 65
    const v2, 0x7f0d007b

    .line 66
    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    move-object v1, p0

    .line 70
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    invoke-static {v4, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const/4 v4, 0x0

    .line 79
    const/4 v5, 0x0

    .line 80
    const v2, 0x7f0d0447

    .line 81
    .line 82
    .line 83
    const/4 v3, 0x0

    .line 84
    move-object v1, p0

    .line 85
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final А()Landroid/net/Uri;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/m22;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/m22;->X()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    const-wide/16 v3, 0x0

    .line 16
    .line 17
    cmp-long v5, v1, v3

    .line 18
    .line 19
    if-eqz v5, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v1}, Lׅ/m22;->В(Z)Landroid/net/Uri$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return-object v0
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestFilesBase"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/ie1;

    .line 11
    .line 12
    invoke-static {v0}, Lׅ/uy1;->A(Lׅ/je1;)[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 17
    .line 18
    invoke-interface {v1}, Lׅ/g21;->A0()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lׅ/nk0;

    .line 23
    .line 24
    iget v1, v1, Lׅ/nk0;->X:I

    .line 25
    .line 26
    sub-int/2addr p1, v1

    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    new-instance v1, Lׅ/O;

    .line 33
    .line 34
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 35
    .line 36
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 37
    .line 38
    invoke-direct {v1, v0, v2, p1}, Lׅ/O;-><init>([Ljava/lang/String;Landroid/net/Uri;I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 42
    .line 43
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 44
    .line 45
    invoke-interface {p1}, Lׅ/rg1;->Р()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput p1, v1, Lׅ/O;->c:I

    .line 50
    .line 51
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 52
    .line 53
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 54
    .line 55
    instance-of v2, p1, Lׅ/qg1;

    .line 56
    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    const/4 v2, 0x6

    .line 60
    iput v2, v1, Lׅ/qd;->о:I

    .line 61
    .line 62
    invoke-interface {p1}, Lׅ/rg1;->x0()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    aput-object p1, v0, v2

    .line 67
    .line 68
    :cond_0
    return-object v1
.end method

.method public final Р(Lׅ/yq;Lׅ/e10;)Lׅ/r8;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lׅ/yq;->В()Lׅ/nc;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lׅ/r8;

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {v0, v1, p0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p2, Lׅ/e10;->В:Lׅ/gd;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final р(Ljava/lang/Object;)Lׅ/x61;
    .locals 6

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    new-instance v0, Lׅ/w;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 6
    .line 7
    invoke-interface {v1}, Lׅ/g21;->х()Lׅ/qo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 12
    .line 13
    check-cast v2, Lׅ/v;

    .line 14
    .line 15
    iget v3, p1, Lׅ/nk0;->k0:F

    .line 16
    .line 17
    iget v4, p1, Lׅ/nk0;->j0:F

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    invoke-direct/range {v0 .. v5}, Lׅ/w;-><init>(Lׅ/qo;Lׅ/v;FFZ)V

    .line 21
    .line 22
    .line 23
    new-instance p1, Lׅ/d0;

    .line 24
    .line 25
    invoke-direct {p1, v0}, Lׅ/m0;-><init>(Lׅ/r61;)V

    .line 26
    .line 27
    .line 28
    return-object p1
.end method
