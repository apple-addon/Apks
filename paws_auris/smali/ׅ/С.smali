.class public final Lׅ/С;
.super Lׅ/yc;
.source "_"

# interfaces
.implements Lׅ/b31;
.implements Lׅ/c31;
.implements Lׅ/a31;
.implements Lׅ/e31;
.implements Lׅ/g31;


# instance fields
.field public b:Z


# virtual methods
.method public final A0(I)V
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
    iget-object v5, p0, Lׅ/sd;->B:Lׅ/h31;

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
    invoke-static {v4, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-interface {v5}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 41
    .line 42
    iget-object v0, v0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    invoke-interface {v5}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 60
    .line 61
    iget-object v0, v0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    invoke-static {v4, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final B0()Z
    .locals 7

    .line 1
    sget-object v0, Lׅ/c40;->z0:Lׅ/qg0;

    .line 2
    .line 3
    sget-object v2, Lׅ/dj0;->В:Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    const/4 v3, 0x2

    .line 6
    invoke-static {v2, v3}, Lׅ/ul1;->В(Ljava/nio/ByteBuffer;I)I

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
    iget v0, v0, Lׅ/qg0;->А:I

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget v0, v0, Lׅ/qg0;->B:I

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
    iget-object v4, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 32
    .line 33
    packed-switch v0, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    return v0

    .line 38
    :pswitch_0
    invoke-static {v3, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    const v2, 0x7f0d0022

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x1

    .line 48
    move-object v1, p0

    .line 49
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return v6

    .line 53
    :pswitch_1
    invoke-static {v3, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const/4 v4, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    const v2, 0x7f0d0022

    .line 60
    .line 61
    .line 62
    const/4 v3, 0x5

    .line 63
    move-object v1, p0

    .line 64
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return v6

    .line 68
    :pswitch_2
    invoke-interface {v4}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 73
    .line 74
    iget-object v0, v0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 75
    .line 76
    const/4 v4, 0x0

    .line 77
    const/4 v5, 0x0

    .line 78
    const v2, 0x7f0d0466

    .line 79
    .line 80
    .line 81
    const/4 v3, 0x0

    .line 82
    move-object v1, p0

    .line 83
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return v6

    .line 87
    :pswitch_3
    invoke-static {v3, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    const/4 v4, 0x0

    .line 92
    const/4 v5, 0x0

    .line 93
    const v2, 0x7f0d03f0

    .line 94
    .line 95
    .line 96
    const/4 v3, 0x0

    .line 97
    move-object v1, p0

    .line 98
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    return v6

    .line 102
    :pswitch_4
    invoke-interface {v4}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 107
    .line 108
    iget-object v0, v0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 109
    .line 110
    const/4 v4, 0x0

    .line 111
    const/4 v5, 0x0

    .line 112
    const v2, 0x7f0d007c

    .line 113
    .line 114
    .line 115
    const/4 v3, 0x0

    .line 116
    move-object v1, p0

    .line 117
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return v6

    .line 121
    :pswitch_5
    invoke-interface {v4}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 126
    .line 127
    iget-object v0, v0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 128
    .line 129
    const/4 v4, 0x0

    .line 130
    const/4 v5, 0x0

    .line 131
    const v2, 0x7f0d007b

    .line 132
    .line 133
    .line 134
    const/4 v3, 0x0

    .line 135
    move-object v1, p0

    .line 136
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    return v6

    .line 140
    :pswitch_6
    invoke-static {v3, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const/4 v4, 0x0

    .line 145
    const/4 v5, 0x0

    .line 146
    const v2, 0x7f0d0447

    .line 147
    .line 148
    .line 149
    const/4 v3, 0x0

    .line 150
    move-object v1, p0

    .line 151
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    return v6

    .line 155
    :pswitch_7
    invoke-interface {v4}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 160
    .line 161
    iget-object v0, v0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 162
    .line 163
    const/4 v4, 0x0

    .line 164
    const/4 v5, 0x0

    .line 165
    const v2, 0x7f0d0061

    .line 166
    .line 167
    .line 168
    const/4 v3, 0x0

    .line 169
    move-object v1, p0

    .line 170
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    return v6

    .line 174
    :pswitch_8
    invoke-static {v3, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    const/4 v4, 0x0

    .line 179
    const/4 v5, 0x0

    .line 180
    const v2, 0x7f0d005e

    .line 181
    .line 182
    .line 183
    const/4 v3, 0x0

    .line 184
    move-object v1, p0

    .line 185
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    return v6

    .line 189
    :pswitch_9
    invoke-interface {v4}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 194
    .line 195
    iget-object v0, v0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 196
    .line 197
    const/4 v4, 0x0

    .line 198
    const/4 v5, 0x0

    .line 199
    const v2, 0x7f0d0075

    .line 200
    .line 201
    .line 202
    const/4 v3, 0x0

    .line 203
    move-object v1, p0

    .line 204
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    return v6

    .line 208
    :pswitch_a
    invoke-interface {v4}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 213
    .line 214
    iget-object v0, v0, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 215
    .line 216
    const/4 v4, 0x0

    .line 217
    const/4 v5, 0x0

    .line 218
    const v2, 0x7f0d0068

    .line 219
    .line 220
    .line 221
    const/4 v3, 0x0

    .line 222
    move-object v1, p0

    .line 223
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    return v6

    .line 227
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

.method public final C0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/С;->b:Z

    .line 3
    .line 4
    invoke-super {p0}, Lׅ/sd;->j0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final D()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    iget v0, v0, Lׅ/P;->q:I

    .line 6
    .line 7
    return v0
.end method

.method public final D0(IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/rj0;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/sd;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    sget-object v0, Lׅ/b40;->E:Lׅ/xu1;

    .line 18
    .line 19
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    invoke-interface {v1}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Lcom/auris/audioplayer/list/ListWidget;

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Lcom/auris/widget/list/PowerList;->Z(I)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-interface {v1}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Lcom/auris/audioplayer/list/ListWidget;

    .line 42
    .line 43
    invoke-virtual {p2, p1}, Lׅ/om0;->A(I)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iput p1, v0, Lׅ/P;->q:I

    .line 48
    .line 49
    return-void
.end method

.method public final E()I
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    return v0
.end method

.method public final F()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final H(Ljava/lang/Object;Lׅ/rj0;)Lׅ/rj0;
    .locals 28

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lׅ/hl0;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Lׅ/P;

    .line 8
    .line 9
    iget v4, v0, Lׅ/hl0;->X:I

    .line 10
    .line 11
    iget v5, v0, Lׅ/hl0;->B:F

    .line 12
    .line 13
    iget v6, v0, Lׅ/hl0;->А:I

    .line 14
    .line 15
    iget v7, v0, Lׅ/hl0;->A:I

    .line 16
    .line 17
    iget v8, v0, Lׅ/hl0;->х:I

    .line 18
    .line 19
    iget v9, v0, Lׅ/hl0;->Х:I

    .line 20
    .line 21
    iget v10, v0, Lׅ/hl0;->у:I

    .line 22
    .line 23
    iget v11, v0, Lׅ/hl0;->К:I

    .line 24
    .line 25
    iget v12, v0, Lׅ/hl0;->K:I

    .line 26
    .line 27
    iget v13, v0, Lׅ/hl0;->Н:I

    .line 28
    .line 29
    iget v14, v0, Lׅ/hl0;->H:I

    .line 30
    .line 31
    iget v15, v0, Lׅ/hl0;->Р:I

    .line 32
    .line 33
    iget v1, v0, Lׅ/hl0;->P:I

    .line 34
    .line 35
    iget v2, v0, Lׅ/hl0;->р:I

    .line 36
    .line 37
    iget v3, v0, Lׅ/hl0;->p:F

    .line 38
    .line 39
    move/from16 v16, v1

    .line 40
    .line 41
    iget-boolean v1, v0, Lׅ/hl0;->о:Z

    .line 42
    .line 43
    move/from16 v19, v1

    .line 44
    .line 45
    iget v1, v0, Lׅ/hl0;->О:F

    .line 46
    .line 47
    move/from16 v20, v1

    .line 48
    .line 49
    iget-boolean v1, v0, Lׅ/hl0;->o:Z

    .line 50
    .line 51
    move/from16 v21, v1

    .line 52
    .line 53
    iget v1, v0, Lׅ/hl0;->O:F

    .line 54
    .line 55
    move/from16 v22, v1

    .line 56
    .line 57
    iget-boolean v1, v0, Lׅ/hl0;->C:Z

    .line 58
    .line 59
    move/from16 v23, v1

    .line 60
    .line 61
    iget v1, v0, Lׅ/hl0;->С:F

    .line 62
    .line 63
    move/from16 v24, v1

    .line 64
    .line 65
    iget v1, v0, Lׅ/hl0;->c:F

    .line 66
    .line 67
    move/from16 v25, v1

    .line 68
    .line 69
    iget v1, v0, Lׅ/hl0;->x:F

    .line 70
    .line 71
    iget v0, v0, Lׅ/hl0;->y:F

    .line 72
    .line 73
    move/from16 v17, v2

    .line 74
    .line 75
    new-instance v2, Lׅ/C;

    .line 76
    .line 77
    move/from16 v27, v0

    .line 78
    .line 79
    move/from16 v26, v1

    .line 80
    .line 81
    move/from16 v18, v3

    .line 82
    .line 83
    move-object/from16 v3, p0

    .line 84
    .line 85
    invoke-direct/range {v2 .. v27}, Lׅ/C;-><init>(Lׅ/С;IFIIIIIIIIIIIIFZFZFZFFFF)V

    .line 86
    .line 87
    .line 88
    const/4 v0, 0x1

    .line 89
    iput-boolean v0, v2, Lׅ/P;->V:Z

    .line 90
    .line 91
    iput-boolean v0, v2, Lׅ/P;->W:Z

    .line 92
    .line 93
    return-object v2
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 6

    .line 1
    check-cast p1, Lׅ/hl0;

    .line 2
    .line 3
    new-instance v0, Lׅ/Р;

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 6
    .line 7
    invoke-interface {p1}, Lׅ/h31;->getViewCache()Lׅ/e72;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-interface {p1, v1}, Lׅ/h31;->F0(Z)[I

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
    invoke-direct/range {v0 .. v5}, Lׅ/ze;-><init>(Landroid/content/Context;Lׅ/e72;Lׅ/tj1;Lׅ/j;[I)V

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

.method public final R()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final b0()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/sd;->b0()V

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
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 10
    .line 11
    check-cast v0, Lׅ/O;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-boolean v1, v0, Lׅ/em0;->Х:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget v0, v0, Lׅ/em0;->Р:I

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, v0, v1}, Lׅ/С;->D0(IZ)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final d0(Lׅ/x61;Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/z22;

    .line 4
    .line 5
    check-cast p2, Lcom/auris/widget/base/FastLayout;

    .line 6
    .line 7
    invoke-static {p1, v0, p2}, Lׅ/lp1;->c(Lׅ/tj1;Lׅ/z22;Lcom/auris/widget/base/FastLayout;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final e0(Lׅ/em0;)Z
    .locals 0

    .line 1
    check-cast p1, Lׅ/O;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 4
    .line 5
    check-cast p1, Lׅ/P;

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/P;->u:[Lׅ/x61;

    .line 8
    .line 9
    invoke-static {p1}, Lׅ/cm2;->D([Lׅ/x61;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method public final f(I)Landroid/net/Uri;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/sd;->Q()Z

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
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 15
    .line 16
    check-cast v0, Lׅ/P;

    .line 17
    .line 18
    iget v0, v0, Lׅ/P;->q:I

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move v0, p1

    .line 22
    :goto_1
    iget-object v2, p0, Lׅ/sd;->О:Lׅ/em0;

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
    iget-object v3, p0, Lׅ/sd;->C:Lׅ/z22;

    .line 30
    .line 31
    if-nez v3, :cond_4

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_4
    invoke-virtual {v2}, Lׅ/em0;->А()Landroid/database/Cursor;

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
    invoke-virtual {p0, p1, v0, v1}, Lׅ/С;->z0(IJ)Landroid/net/Uri;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1
.end method

.method public final f0(Lׅ/sd;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/z22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/sd;->a()Lׅ/ci1;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, v0, Lׅ/z22;->W:Lׅ/ci1;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lׅ/ci1;->q(Lׅ/ci1;)Z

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
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 21
    .line 22
    invoke-interface {v0}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 29
    .line 30
    iget-object v1, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 31
    .line 32
    invoke-virtual {v0, v1, p2}, Lׅ/vj0;->у(Lׅ/rj0;I)Lׅ/x61;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    iget-object p2, p2, Lׅ/x61;->A:Landroid/view/View;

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

.method public final j()I
    .locals 1

    .line 1
    const v0, 0x7f0d0053

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final j0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/rj0;->g()Z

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
    invoke-virtual {p0}, Lׅ/С;->C0()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final k(I)I
    .locals 0

    .line 1
    const/high16 p1, -0x80000000

    .line 2
    .line 3
    return p1
.end method

.method public final m()Landroid/net/Uri;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final n([I)Z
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
    sget-object v0, Lׅ/c40;->c:Lׅ/av1;

    .line 8
    .line 9
    iget v0, v0, Lׅ/qg0;->А:I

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

.method public final p0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final q()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    iget v0, v0, Lׅ/P;->q:I

    .line 6
    .line 7
    return v0
.end method

.method public final r(I)I
    .locals 0

    .line 1
    const/high16 p1, -0x80000000

    .line 2
    .line 3
    return p1
.end method

.method public final s()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final t0(Lׅ/z22;Z)V
    .locals 7

    .line 1
    iput-object p1, p0, Lׅ/sd;->C:Lׅ/z22;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0, p1}, Lׅ/yc;->x0(ILׅ/z22;)J

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 8
    .line 9
    invoke-interface {v1}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lcom/auris/audioplayer/list/ListWidget;

    .line 14
    .line 15
    iget-object v1, v1, Lׅ/om0;->N:Lcom/auris/widget/MsgBus;

    .line 16
    .line 17
    const v2, 0x7f0d0656

    .line 18
    .line 19
    .line 20
    invoke-interface {v1, v2, v0, v0, p1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget v1, p1, Lׅ/z22;->y:I

    .line 27
    .line 28
    iget-object v2, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 29
    .line 30
    check-cast v2, Lׅ/O;

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    iput v1, v2, Lׅ/em0;->Р:I

    .line 35
    .line 36
    :cond_1
    iget-object v2, p0, Lׅ/sd;->P:Lׅ/md;

    .line 37
    .line 38
    check-cast v2, Lׅ/Р;

    .line 39
    .line 40
    iget-boolean v3, p1, Lׅ/z22;->b:Z

    .line 41
    .line 42
    iget-object v4, p1, Lׅ/z22;->с:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v5, p1, Lׅ/z22;->a:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v6, v2, Lׅ/e4;->P:Ljava/lang/Object;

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
    const v4, 0x7f0803ff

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
    const v3, 0x7f0803fd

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
    invoke-virtual {p1}, Lׅ/z22;->х()I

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
    invoke-virtual {p0, v1, v0}, Lׅ/С;->D0(IZ)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_7
    :goto_3
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 110
    .line 111
    check-cast p1, Lׅ/P;

    .line 112
    .line 113
    iput v1, p1, Lׅ/P;->q:I

    .line 114
    .line 115
    return-void
.end method

.method public final v0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final w0(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final x()J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    iget v0, v0, Lׅ/P;->q:I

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

.method public final y(Lׅ/x61;Landroid/view/View;)Z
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
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 12
    .line 13
    invoke-interface {p1}, Lׅ/h31;->o()Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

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
    sget-object p1, Lׅ/b40;->o2:Lׅ/qg0;

    .line 35
    .line 36
    sget-object p2, Lׅ/dj0;->В:Ljava/nio/ByteBuffer;

    .line 37
    .line 38
    const/4 v1, 0x2

    .line 39
    invoke-static {p2, v1}, Lׅ/ul1;->В(Ljava/nio/ByteBuffer;I)I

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
    iget p1, p1, Lׅ/qg0;->А:I

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    iget p1, p1, Lׅ/qg0;->B:I

    .line 57
    .line 58
    :goto_1
    invoke-virtual {p0, p1}, Lׅ/С;->A0(I)V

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

.method public final y0(Lׅ/sd;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/z22;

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
    instance-of v0, p1, Lׅ/vo1;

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
    instance-of v0, p1, Lׅ/fp0;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    return v2

    .line 18
    :cond_2
    instance-of v0, p1, Lׅ/h60;

    .line 19
    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    return v2

    .line 23
    :cond_3
    instance-of v0, p1, Lׅ/g32;

    .line 24
    .line 25
    if-nez v0, :cond_4

    .line 26
    .line 27
    return v1

    .line 28
    :cond_4
    check-cast p1, Lׅ/g32;

    .line 29
    .line 30
    iget-object p1, p1, Lׅ/sd;->H:Lׅ/tj1;

    .line 31
    .line 32
    iget-object p1, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 33
    .line 34
    instance-of v0, p1, Lׅ/tf1;

    .line 35
    .line 36
    if-eqz v0, :cond_6

    .line 37
    .line 38
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 39
    .line 40
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 41
    .line 42
    instance-of v3, v0, Lׅ/bi1;

    .line 43
    .line 44
    if-eqz v3, :cond_5

    .line 45
    .line 46
    invoke-interface {v0, p1}, Lׅ/ci1;->q(Lׅ/ci1;)Z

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

.method public final z0(IJ)Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/z22;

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
    iget-object v0, v0, Lׅ/z22;->h:Landroid/net/Uri;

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
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 30
    .line 31
    check-cast p1, Lׅ/P;

    .line 32
    .line 33
    iget p1, p1, Lׅ/P;->q:I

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

.method public final А()Landroid/net/Uri;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/z22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/z22;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/z22;->X()J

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
    invoke-virtual {v0, v1}, Lׅ/z22;->В(Z)Landroid/net/Uri$Builder;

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

.method public final Н(I)Lׅ/em0;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestFilesBase"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/tf1;

    .line 11
    .line 12
    invoke-static {v0}, Lׅ/u12;->В(Lׅ/uf1;)[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 17
    .line 18
    invoke-interface {v1}, Lׅ/h31;->z0()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lׅ/hl0;

    .line 23
    .line 24
    iget v1, v1, Lׅ/hl0;->X:I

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
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 35
    .line 36
    iget-object v2, v2, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 37
    .line 38
    invoke-direct {v1, v0, v2, p1}, Lׅ/O;-><init>([Ljava/lang/String;Landroid/net/Uri;I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 42
    .line 43
    iget-object p1, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 44
    .line 45
    invoke-interface {p1}, Lׅ/ci1;->H()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput p1, v1, Lׅ/O;->c:I

    .line 50
    .line 51
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 52
    .line 53
    iget-object p1, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 54
    .line 55
    instance-of v2, p1, Lׅ/bi1;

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
    invoke-interface {p1}, Lׅ/ci1;->y0()Ljava/lang/String;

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

.method public final Р(Lׅ/fs;Lׅ/p20;)Lׅ/t8;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lׅ/fs;->В()Lׅ/oc;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lׅ/t8;

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {v0, v1, p0}, Lׅ/t8;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p2, Lׅ/p20;->В:Lׅ/gd;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final р(Ljava/lang/Object;)Lׅ/c81;
    .locals 6

    .line 1
    check-cast p1, Lׅ/hl0;

    .line 2
    .line 3
    new-instance v0, Lׅ/w;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 6
    .line 7
    invoke-interface {v1}, Lׅ/h31;->х()Lׅ/xp;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 12
    .line 13
    check-cast v2, Lׅ/v;

    .line 14
    .line 15
    iget v3, p1, Lׅ/hl0;->a0:F

    .line 16
    .line 17
    iget v4, p1, Lׅ/hl0;->Z:F

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    invoke-direct/range {v0 .. v5}, Lׅ/w;-><init>(Lׅ/xp;Lׅ/v;FFZ)V

    .line 21
    .line 22
    .line 23
    new-instance p1, Lׅ/a0;

    .line 24
    .line 25
    invoke-direct {p1, v0}, Lׅ/j0;-><init>(Lׅ/w71;)V

    .line 26
    .line 27
    .line 28
    return-object p1
.end method
