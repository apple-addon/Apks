.class public final Lׅ/hn1;
.super Lׅ/xc;
.source "_"

# interfaces
.implements Lׅ/z51;


# instance fields
.field public final j:I

.field public final k:I

.field public l:[I

.field public m:[Lׅ/ai1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/md;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;)V

    .line 2
    .line 3
    .line 4
    iput p5, p0, Lׅ/hn1;->j:I

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    new-array p3, p2, [Lׅ/ai1;

    .line 8
    .line 9
    iput-object p3, p0, Lׅ/hn1;->m:[Lׅ/ai1;

    .line 10
    .line 11
    iget-object p3, p0, Lׅ/md;->O:Lׅ/ld;

    .line 12
    .line 13
    move-object p4, p3

    .line 14
    check-cast p4, Lׅ/tc;

    .line 15
    .line 16
    iput p2, p4, Lׅ/tc;->P:I

    .line 17
    .line 18
    check-cast p3, Lׅ/tc;

    .line 19
    .line 20
    const p2, 0x7f04006d

    .line 21
    .line 22
    .line 23
    iput p2, p3, Lׅ/ld;->А:I

    .line 24
    .line 25
    const p2, 0x7f0104ff

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p2}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lׅ/hn1;->k:I

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final X(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 2
    .line 3
    check-cast v0, Lׅ/y12;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, v0, Lׅ/in1;->c:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-super {p0, p1}, Lׅ/eh0;->X(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final a(Lׅ/kl0;)V
    .locals 3

    .line 1
    check-cast p1, Lׅ/y12;

    .line 2
    .line 3
    sget-object v0, Lׅ/a20;->С:Lׅ/mt1;

    .line 4
    .line 5
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v2, v1}, Lׅ/xc;->D(II)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0, v1, v2}, Lׅ/xc;->D(II)V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-super {p0, p1}, Lׅ/xc;->a(Lׅ/kl0;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p1, Lׅ/in1;->O:[Lׅ/ai1;

    .line 22
    .line 23
    iput-object v0, p0, Lׅ/hn1;->m:[Lׅ/ai1;

    .line 24
    .line 25
    iget-object p1, p1, Lׅ/in1;->C:[I

    .line 26
    .line 27
    iput-object p1, p0, Lׅ/hn1;->l:[I

    .line 28
    .line 29
    return-void
.end method

.method public final o(I)I
    .locals 5

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    const-wide/16 v2, -0x2

    .line 19
    .line 20
    cmp-long v4, v0, v2

    .line 21
    .line 22
    if-nez v4, :cond_0

    .line 23
    .line 24
    const p1, 0x7f0d0141

    .line 25
    .line 26
    .line 27
    return p1

    .line 28
    :cond_0
    const-wide/16 v2, -0x3

    .line 29
    .line 30
    cmp-long v4, v0, v2

    .line 31
    .line 32
    if-nez v4, :cond_2

    .line 33
    .line 34
    iget v0, p0, Lׅ/a61;->x:I

    .line 35
    .line 36
    add-int/lit8 v0, v0, -0x1

    .line 37
    .line 38
    if-ne p1, v0, :cond_1

    .line 39
    .line 40
    const p1, 0x7f0400cf

    .line 41
    .line 42
    .line 43
    return p1

    .line 44
    :cond_1
    const p1, 0x7f0400d6

    .line 45
    .line 46
    .line 47
    return p1

    .line 48
    :cond_2
    const p1, 0x7f0d0140

    .line 49
    .line 50
    .line 51
    return p1

    .line 52
    :cond_3
    invoke-super {p0, p1}, Lׅ/md;->o(I)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v8, p4

    .line 8
    .line 9
    if-ltz v8, :cond_d

    .line 10
    .line 11
    iget-object v3, v0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    goto/16 :goto_6

    .line 16
    .line 17
    :cond_0
    invoke-interface {v3, v8}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-nez v4, :cond_1

    .line 22
    .line 23
    goto/16 :goto_6

    .line 24
    .line 25
    :cond_1
    const v4, 0x7f0400d6

    .line 26
    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    const-wide/16 v6, -0x3

    .line 30
    .line 31
    const/4 v9, 0x1

    .line 32
    const/4 v10, 0x0

    .line 33
    if-ne v2, v4, :cond_2

    .line 34
    .line 35
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 36
    .line 37
    .line 38
    move-result-wide v10

    .line 39
    cmp-long v2, v10, v6

    .line 40
    .line 41
    if-nez v2, :cond_c

    .line 42
    .line 43
    instance-of v2, v1, Lcom/maxmpz/widget/player/list/SeparatorItemView;

    .line 44
    .line 45
    if-eqz v2, :cond_c

    .line 46
    .line 47
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v1, Lcom/maxmpz/widget/player/list/SeparatorItemView;

    .line 52
    .line 53
    iget v3, v0, Lׅ/hn1;->k:I

    .line 54
    .line 55
    invoke-virtual {v1, v8, v2, v3, v5}, Lcom/maxmpz/widget/player/list/SeparatorItemView;->u1(ILjava/lang/String;ILjava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    const v4, 0x7f0400cf

    .line 60
    .line 61
    .line 62
    if-ne v2, v4, :cond_3

    .line 63
    .line 64
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 65
    .line 66
    .line 67
    move-result-wide v11

    .line 68
    cmp-long v2, v11, v6

    .line 69
    .line 70
    if-nez v2, :cond_c

    .line 71
    .line 72
    instance-of v2, v1, Lcom/maxmpz/widget/player/list/SeparatorItemView;

    .line 73
    .line 74
    if-eqz v2, :cond_c

    .line 75
    .line 76
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v1, Lcom/maxmpz/widget/player/list/SeparatorItemView;

    .line 81
    .line 82
    invoke-virtual {v1, v8, v5, v10, v2}, Lcom/maxmpz/widget/player/list/SeparatorItemView;->u1(ILjava/lang/String;ILjava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_3
    const v4, 0x7f0d0141

    .line 87
    .line 88
    .line 89
    if-ne v2, v4, :cond_4

    .line 90
    .line 91
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 92
    .line 93
    .line 94
    move-result-wide v4

    .line 95
    const-wide/16 v6, -0x2

    .line 96
    .line 97
    cmp-long v2, v4, v6

    .line 98
    .line 99
    if-nez v2, :cond_c

    .line 100
    .line 101
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    const-string v3, "null cannot be cast to non-null type com.maxmpz.widget.list.PowerListItemProviderWithTypes.GenericDecorationItemSupport"

    .line 106
    .line 107
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    check-cast v1, Lׅ/c61;

    .line 111
    .line 112
    invoke-interface {v1, v8, v2}, Lׅ/c61;->z0(ILjava/lang/String;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_4
    const v4, 0x7f0d0140

    .line 117
    .line 118
    .line 119
    if-ne v2, v4, :cond_c

    .line 120
    .line 121
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 122
    .line 123
    .line 124
    move-result-wide v6

    .line 125
    const/4 v2, 0x4

    .line 126
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-ltz v2, :cond_c

    .line 131
    .line 132
    iget-object v4, v0, Lׅ/hn1;->m:[Lׅ/ai1;

    .line 133
    .line 134
    array-length v5, v4

    .line 135
    if-le v2, v5, :cond_5

    .line 136
    .line 137
    goto/16 :goto_6

    .line 138
    .line 139
    :cond_5
    aget-object v4, v4, v2

    .line 140
    .line 141
    const-string v5, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity"

    .line 142
    .line 143
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    check-cast v4, Lׅ/rg1;

    .line 147
    .line 148
    invoke-interface {v4}, Lׅ/rg1;->Р()I

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    instance-of v11, v4, Lׅ/qf1;

    .line 153
    .line 154
    if-eqz v11, :cond_6

    .line 155
    .line 156
    iget v11, v0, Lׅ/hn1;->j:I

    .line 157
    .line 158
    move v12, v11

    .line 159
    goto :goto_0

    .line 160
    :cond_6
    const/4 v12, 0x0

    .line 161
    :goto_0
    instance-of v11, v4, Lׅ/qg1;

    .line 162
    .line 163
    if-eqz v11, :cond_7

    .line 164
    .line 165
    const/4 v11, 0x7

    .line 166
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 167
    .line 168
    .line 169
    move-result-wide v13

    .line 170
    goto :goto_1

    .line 171
    :cond_7
    move-wide v13, v6

    .line 172
    :goto_1
    iget-object v11, v0, Lׅ/hn1;->l:[I

    .line 173
    .line 174
    if-eqz v11, :cond_8

    .line 175
    .line 176
    aget v2, v11, v2

    .line 177
    .line 178
    move/from16 v16, v2

    .line 179
    .line 180
    :goto_2
    move-wide v14, v13

    .line 181
    goto :goto_3

    .line 182
    :cond_8
    const/16 v16, 0x0

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :goto_3
    invoke-interface {v4}, Lׅ/rg1;->C0()I

    .line 186
    .line 187
    .line 188
    move-result v13

    .line 189
    instance-of v2, v4, Lׅ/he1;

    .line 190
    .line 191
    const/4 v4, 0x3

    .line 192
    if-eqz v2, :cond_b

    .line 193
    .line 194
    sget-object v2, Lׅ/q20;->U:Lׅ/pt1;

    .line 195
    .line 196
    iget v2, v2, Lׅ/zf0;->А:I

    .line 197
    .line 198
    if-ne v2, v4, :cond_b

    .line 199
    .line 200
    const/4 v2, 0x5

    .line 201
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-gez v2, :cond_9

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_9
    const/16 v10, 0x3e7

    .line 209
    .line 210
    if-le v2, v10, :cond_a

    .line 211
    .line 212
    goto :goto_4

    .line 213
    :cond_a
    move v10, v2

    .line 214
    :goto_4
    const/4 v2, 0x6

    .line 215
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    move/from16 v21, v2

    .line 220
    .line 221
    move/from16 v19, v10

    .line 222
    .line 223
    goto :goto_5

    .line 224
    :cond_b
    const/16 v19, 0x0

    .line 225
    .line 226
    const/16 v21, 0x0

    .line 227
    .line 228
    :goto_5
    const-string v2, "null cannot be cast to non-null type com.maxmpz.widget.list.PowerListItemProviderWithTypes.AAItemTrackViewType"

    .line 229
    .line 230
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    check-cast v1, Lׅ/b61;

    .line 234
    .line 235
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    const/4 v2, 0x2

    .line 240
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v10

    .line 244
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v11

    .line 248
    const/16 v17, 0x0

    .line 249
    .line 250
    const/16 v22, 0x0

    .line 251
    .line 252
    iget-object v2, v0, Lׅ/md;->О:Lׅ/j;

    .line 253
    .line 254
    move v3, v5

    .line 255
    move-wide v4, v14

    .line 256
    const/4 v14, 0x0

    .line 257
    const/4 v15, 0x0

    .line 258
    const/16 v18, 0x0

    .line 259
    .line 260
    const/16 v20, 0x0

    .line 261
    .line 262
    invoke-interface/range {v1 .. v22}, Lׅ/b61;->m(Lׅ/j;IJJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZIILjava/lang/String;IIIIZ)V

    .line 263
    .line 264
    .line 265
    :cond_c
    :goto_6
    return-void

    .line 266
    :cond_d
    invoke-virtual/range {p0 .. p4}, Lׅ/md;->c(Lׅ/s51;Landroid/view/View;II)V

    .line 267
    .line 268
    .line 269
    return-void
.end method

.method public final с()Lׅ/ld;
    .locals 1

    .line 1
    new-instance v0, Lׅ/tc;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/tc;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
