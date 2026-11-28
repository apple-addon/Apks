.class public final Lׅ/q82;
.super Lׅ/cd;
.source "_"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/maxmpz/audioplayer/widget/VisPanelFrame;

.field public final synthetic с:Lcom/maxmpz/audioplayer/widget/VisPanelFrame;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/widget/VisPanelFrame;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;I)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/q82;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/q82;->b:Lcom/maxmpz/audioplayer/widget/VisPanelFrame;

    .line 4
    .line 5
    iput-object p1, p0, Lׅ/q82;->с:Lcom/maxmpz/audioplayer/widget/VisPanelFrame;

    .line 6
    .line 7
    const p1, 0x7f010132

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p2, p3, p4, p1}, Lׅ/cd;-><init>(Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public a(Lׅ/kl0;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/q82;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lׅ/cd;->a(Lׅ/kl0;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    check-cast p1, Lׅ/uv0;

    .line 11
    .line 12
    invoke-super {p0, p1}, Lׅ/cd;->a(Lׅ/kl0;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lׅ/q82;->b:Lcom/maxmpz/audioplayer/widget/VisPanelFrame;

    .line 16
    .line 17
    iget-object p1, p1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 18
    .line 19
    invoke-virtual {p1}, Lׅ/hm;->B()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d()J
    .locals 2

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e(I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/q82;->с:Lcom/maxmpz/audioplayer/widget/VisPanelFrame;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->Q:Lׅ/bn0;

    .line 4
    .line 5
    iget v1, v0, Lׅ/bn0;->B:I

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, v0, Lׅ/bn0;->A:[J

    .line 11
    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    invoke-static {v1, v2, v3}, Ljava/util/Arrays;->fill([JJ)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput v1, v0, Lׅ/bn0;->B:I

    .line 19
    .line 20
    iput-boolean v1, v0, Lׅ/bn0;->y:Z

    .line 21
    .line 22
    return-void
.end method

.method public final g(Lׅ/kl0;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/q82;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lׅ/uv0;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/q82;->b:Lcom/maxmpz/audioplayer/widget/VisPanelFrame;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->T:Lׅ/xt0;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget v1, v0, Lׅ/xt0;->y:I

    .line 15
    .line 16
    iget p1, p1, Lׅ/uv0;->O:I

    .line 17
    .line 18
    if-eq v1, p1, :cond_0

    .line 19
    .line 20
    const/4 v1, -0x1

    .line 21
    if-ne p1, v1, :cond_1

    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, Lׅ/cd;->С:Lcom/maxmpz/widget/list/PowerList;

    .line 24
    .line 25
    iget v0, v0, Lׅ/xt0;->у:I

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/list/PowerList;->A(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void

    .line 31
    :pswitch_0
    check-cast p1, Lׅ/uv0;

    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final o(I)I
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f04007e

    .line 4
    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    const/4 v0, -0x4

    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    const p1, 0x7f04006d

    .line 11
    .line 12
    .line 13
    return p1

    .line 14
    :cond_1
    invoke-super {p0, p1}, Lׅ/cd;->o(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v6, p4

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/q82;->с:Lcom/maxmpz/audioplayer/widget/VisPanelFrame;

    .line 8
    .line 9
    iget-object v3, v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->a0:Ljava/util/HashMap;

    .line 10
    .line 11
    iget-object v4, v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->t:Lׅ/xf0;

    .line 12
    .line 13
    instance-of v5, v1, Lׅ/d61;

    .line 14
    .line 15
    if-eqz v5, :cond_0

    .line 16
    .line 17
    move-object v5, v1

    .line 18
    check-cast v5, Lׅ/d61;

    .line 19
    .line 20
    invoke-interface {v5, v6}, Lׅ/d61;->A(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const/4 v5, -0x4

    .line 24
    if-ne v6, v5, :cond_1

    .line 25
    .line 26
    goto/16 :goto_8

    .line 27
    .line 28
    :cond_1
    instance-of v5, v1, Lcom/maxmpz/audioplayer/widget/VisPanelItemView;

    .line 29
    .line 30
    if-eqz v5, :cond_12

    .line 31
    .line 32
    iget-object v5, v0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 33
    .line 34
    if-ltz v6, :cond_12

    .line 35
    .line 36
    if-eqz v5, :cond_12

    .line 37
    .line 38
    invoke-interface {v5, v6}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-eqz v7, :cond_12

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    invoke-interface {v5, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 46
    .line 47
    .line 48
    move-result-wide v8

    .line 49
    const/4 v10, 0x1

    .line 50
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v11

    .line 54
    const/4 v12, 0x2

    .line 55
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v13

    .line 59
    const/4 v14, 0x3

    .line 60
    invoke-interface {v5, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v14

    .line 64
    const/4 v15, 0x4

    .line 65
    invoke-interface {v5, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 66
    .line 67
    .line 68
    move-result v15

    .line 69
    const/4 v12, 0x5

    .line 70
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    const v12, 0x7f080a51

    .line 75
    .line 76
    .line 77
    if-eqz v13, :cond_3

    .line 78
    .line 79
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v16

    .line 83
    if-nez v16, :cond_2

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    :goto_0
    const/16 v16, 0x1

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_3
    :goto_1
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 90
    .line 91
    .line 92
    move-result-object v13

    .line 93
    invoke-virtual {v13, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v13

    .line 97
    goto :goto_0

    .line 98
    :goto_2
    const/16 v10, 0x8

    .line 99
    .line 100
    const-string v12, " | "

    .line 101
    .line 102
    if-ne v15, v10, :cond_4

    .line 103
    .line 104
    invoke-virtual {v4, v15}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    check-cast v3, Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {v3, v12, v13}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    goto :goto_6

    .line 115
    :cond_4
    const/16 v10, 0xa

    .line 116
    .line 117
    if-ne v15, v10, :cond_8

    .line 118
    .line 119
    iget-object v4, v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->b0:Landroid/content/pm/PackageManager;

    .line 120
    .line 121
    invoke-virtual {v3, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    check-cast v10, Ljava/lang/String;

    .line 126
    .line 127
    if-nez v10, :cond_7

    .line 128
    .line 129
    :try_start_0
    invoke-virtual {v4, v14, v7}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 130
    .line 131
    .line 132
    move-result-object v15

    .line 133
    invoke-virtual {v4, v15}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v10
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    goto :goto_3

    .line 142
    :catch_0
    nop

    .line 143
    :goto_3
    if-eqz v10, :cond_5

    .line 144
    .line 145
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-nez v4, :cond_6

    .line 150
    .line 151
    :cond_5
    move-object v10, v14

    .line 152
    :cond_6
    invoke-virtual {v3, v14, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    :cond_7
    move-object v14, v10

    .line 156
    goto :goto_4

    .line 157
    :cond_8
    const/16 v3, 0xf

    .line 158
    .line 159
    if-ne v15, v3, :cond_9

    .line 160
    .line 161
    goto :goto_4

    .line 162
    :cond_9
    invoke-virtual {v4, v15}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    check-cast v3, Ljava/lang/String;

    .line 167
    .line 168
    if-nez v3, :cond_a

    .line 169
    .line 170
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    const v4, 0x7f080a51

    .line 175
    .line 176
    .line 177
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    :cond_a
    move-object v14, v3

    .line 182
    const/16 v3, 0x14

    .line 183
    .line 184
    if-ne v15, v3, :cond_b

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_b
    const/4 v13, 0x0

    .line 188
    :goto_4
    if-eqz v13, :cond_d

    .line 189
    .line 190
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-nez v3, :cond_c

    .line 195
    .line 196
    goto :goto_5

    .line 197
    :cond_c
    invoke-static {v14, v12, v13}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    goto :goto_6

    .line 202
    :cond_d
    :goto_5
    move-object v3, v14

    .line 203
    :goto_6
    check-cast v1, Lcom/maxmpz/audioplayer/widget/VisPanelItemView;

    .line 204
    .line 205
    iget-object v4, v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->Q:Lׅ/bn0;

    .line 206
    .line 207
    invoke-virtual {v4, v7, v8, v9}, Lׅ/bn0;->B(IJ)I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    and-int/lit8 v4, v4, 0x7

    .line 212
    .line 213
    if-eqz v4, :cond_e

    .line 214
    .line 215
    add-int/lit8 v12, v4, -0x1

    .line 216
    .line 217
    const/4 v4, 0x1

    .line 218
    goto :goto_7

    .line 219
    :cond_e
    const/4 v4, 0x1

    .line 220
    if-eq v5, v4, :cond_10

    .line 221
    .line 222
    const/4 v10, 0x5

    .line 223
    if-eq v5, v10, :cond_f

    .line 224
    .line 225
    const/4 v12, 0x0

    .line 226
    goto :goto_7

    .line 227
    :cond_f
    const/4 v12, 0x1

    .line 228
    goto :goto_7

    .line 229
    :cond_10
    const/4 v12, 0x2

    .line 230
    :goto_7
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/VisPanelItemView;->q0:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 231
    .line 232
    invoke-virtual {v5, v12}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->о(I)V

    .line 233
    .line 234
    .line 235
    iget-wide v12, v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->U:J

    .line 236
    .line 237
    cmp-long v2, v12, v8

    .line 238
    .line 239
    if-nez v2, :cond_11

    .line 240
    .line 241
    const/4 v7, 0x1

    .line 242
    :cond_11
    iget v2, v0, Lׅ/cd;->C:I

    .line 243
    .line 244
    move-object v5, v3

    .line 245
    move-object v4, v11

    .line 246
    move/from16 v17, v7

    .line 247
    .line 248
    move v7, v2

    .line 249
    move-wide v2, v8

    .line 250
    move/from16 v8, v17

    .line 251
    .line 252
    invoke-virtual/range {v1 .. v8}, Lcom/maxmpz/widget/player/list/TextItemView;->r(JLjava/lang/String;Ljava/lang/String;IIZ)V

    .line 253
    .line 254
    .line 255
    :cond_12
    :goto_8
    return-void
.end method

.method public final р()V
    .locals 0

    .line 1
    return-void
.end method

.method public final с()Lׅ/kl0;
    .locals 6

    .line 1
    iget v0, p0, Lׅ/q82;->a:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/q82;->b:Lcom/maxmpz/audioplayer/widget/VisPanelFrame;

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->T:Lׅ/xt0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v1, Lׅ/uv0;

    .line 14
    .line 15
    sget-object v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->g0:[Ljava/lang/String;

    .line 16
    .line 17
    iget-object v3, v0, Lׅ/xt0;->B:Landroid/net/Uri;

    .line 18
    .line 19
    iget v4, v0, Lׅ/xt0;->у:I

    .line 20
    .line 21
    iget v0, v0, Lׅ/xt0;->y:I

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, v4, v0}, Lׅ/uv0;-><init>([Ljava/lang/String;Landroid/net/Uri;II)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v1, Lׅ/uv0;

    .line 28
    .line 29
    sget-object v0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->g0:[Ljava/lang/String;

    .line 30
    .line 31
    sget-object v3, Lׅ/cu0;->x:Lׅ/cu0;

    .line 32
    .line 33
    sget-object v3, Lׅ/bh1;->B:Landroid/net/Uri;

    .line 34
    .line 35
    invoke-direct {v1, v0, v3, v2, v2}, Lׅ/uv0;-><init>([Ljava/lang/String;Landroid/net/Uri;II)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-object v1

    .line 39
    :pswitch_0
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->W:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    sget-object v0, Lׅ/cu0;->x:Lׅ/cu0;

    .line 48
    .line 49
    sget-object v0, Lׅ/bh1;->B:Landroid/net/Uri;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v3, "mflt"

    .line 60
    .line 61
    iget-object v4, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->W:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v0, v3, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    sget-object v0, Lׅ/cu0;->x:Lׅ/cu0;

    .line 73
    .line 74
    sget-object v0, Lׅ/bh1;->B:Landroid/net/Uri;

    .line 75
    .line 76
    :goto_1
    iget-object v1, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->T:Lׅ/xt0;

    .line 77
    .line 78
    new-instance v3, Lׅ/uv0;

    .line 79
    .line 80
    sget-object v4, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->g0:[Ljava/lang/String;

    .line 81
    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    iget v5, v1, Lׅ/xt0;->у:I

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_2
    const/4 v5, -0x1

    .line 88
    :goto_2
    if-eqz v1, :cond_3

    .line 89
    .line 90
    iget v2, v1, Lׅ/xt0;->y:I

    .line 91
    .line 92
    :cond_3
    invoke-direct {v3, v4, v0, v5, v2}, Lׅ/uv0;-><init>([Ljava/lang/String;Landroid/net/Uri;II)V

    .line 93
    .line 94
    .line 95
    return-object v3

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
