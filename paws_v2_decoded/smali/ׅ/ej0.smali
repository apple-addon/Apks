.class public final Lׅ/ej0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Lׅ/d82;

.field public B:Lׅ/rt;

.field public final K:Lׅ/ka1;

.field public X:Z

.field public x:I

.field public y:Z

.field public А:Lׅ/rt;

.field public final В:Lcom/maxmpz/widget/list/PowerList;

.field public final К:Lׅ/qx0;

.field public Х:F

.field public final у:Lׅ/px0;

.field public х:F


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/list/PowerList;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 5
    .line 6
    new-instance v0, Lׅ/rt;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lׅ/rt;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 13
    .line 14
    new-instance v0, Lׅ/rt;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-direct {v0, v1}, Lׅ/rt;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 21
    .line 22
    new-instance v0, Lׅ/d82;

    .line 23
    .line 24
    invoke-direct {v0}, Lׅ/d82;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lׅ/ej0;->A:Lׅ/d82;

    .line 28
    .line 29
    new-instance v0, Lׅ/px0;

    .line 30
    .line 31
    invoke-direct {v0, p1}, Lׅ/px0;-><init>(Lcom/maxmpz/widget/list/PowerList;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lׅ/ej0;->у:Lׅ/px0;

    .line 35
    .line 36
    new-instance p1, Lׅ/qx0;

    .line 37
    .line 38
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lׅ/ej0;->К:Lׅ/qx0;

    .line 42
    .line 43
    new-instance v2, Lׅ/b0;

    .line 44
    .line 45
    const/16 v3, 0x9

    .line 46
    .line 47
    invoke-direct {v2, v3}, Lׅ/b0;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-static {v2}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iput-object v2, p0, Lׅ/ej0;->K:Lׅ/ka1;

    .line 55
    .line 56
    iget-object v2, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 57
    .line 58
    invoke-virtual {v2, p1}, Lׅ/rt;->B(Lׅ/a61;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0, v1}, Lׅ/ej0;->o(Lׅ/aj0;Z)V

    .line 62
    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final A(Lׅ/rt;Z)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 6
    .line 7
    invoke-virtual {v2}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    iget-object v3, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 15
    .line 16
    :cond_0
    iget-object v4, v0, Lׅ/ej0;->K:Lׅ/ka1;

    .line 17
    .line 18
    invoke-virtual {v4}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Lׅ/bx;

    .line 23
    .line 24
    iget-object v5, v0, Lׅ/ej0;->A:Lׅ/d82;

    .line 25
    .line 26
    iget v6, v0, Lׅ/ej0;->x:I

    .line 27
    .line 28
    iget-object v7, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 29
    .line 30
    const/4 v9, 0x1

    .line 31
    if-ne v1, v7, :cond_1

    .line 32
    .line 33
    const/4 v7, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v7, 0x0

    .line 36
    :goto_0
    iget-object v10, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v10, Lׅ/aj0;

    .line 39
    .line 40
    iget-object v3, v3, Lׅ/rt;->X:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v3, Lׅ/aj0;

    .line 43
    .line 44
    invoke-static/range {p1 .. p2}, Lׅ/yn1;->x(Lׅ/rt;Z)V

    .line 45
    .line 46
    .line 47
    if-eqz v10, :cond_6

    .line 48
    .line 49
    if-eq v3, v10, :cond_6

    .line 50
    .line 51
    invoke-virtual {v10}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    invoke-virtual {v10}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 56
    .line 57
    .line 58
    move-result-object v13

    .line 59
    array-length v13, v13

    .line 60
    invoke-virtual {v4, v13, v12}, Lׅ/bx;->А(I[Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    if-eqz v3, :cond_6

    .line 64
    .line 65
    invoke-virtual {v3}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 66
    .line 67
    .line 68
    move-result-object v12

    .line 69
    iget-object v13, v4, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v13, [Lׅ/s51;

    .line 72
    .line 73
    iget v14, v4, Lׅ/bx;->A:I

    .line 74
    .line 75
    sub-int/2addr v14, v9

    .line 76
    :goto_1
    const/4 v15, -0x1

    .line 77
    if-ge v15, v14, :cond_4

    .line 78
    .line 79
    aget-object v15, v13, v14

    .line 80
    .line 81
    const/16 p2, 0x0

    .line 82
    .line 83
    if-eqz v15, :cond_3

    .line 84
    .line 85
    array-length v11, v12

    .line 86
    const/4 v8, 0x0

    .line 87
    :goto_2
    if-ge v8, v11, :cond_3

    .line 88
    .line 89
    aget-object v9, v12, v8

    .line 90
    .line 91
    if-ne v15, v9, :cond_2

    .line 92
    .line 93
    aput-object p2, v13, v14

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_2
    add-int/lit8 v8, v8, 0x1

    .line 97
    .line 98
    const/4 v9, 0x1

    .line 99
    goto :goto_2

    .line 100
    :cond_3
    :goto_3
    add-int/lit8 v14, v14, -0x1

    .line 101
    .line 102
    const/4 v9, 0x1

    .line 103
    goto :goto_1

    .line 104
    :cond_4
    const/16 p2, 0x0

    .line 105
    .line 106
    instance-of v8, v3, Lׅ/k0;

    .line 107
    .line 108
    if-eqz v8, :cond_5

    .line 109
    .line 110
    instance-of v8, v10, Lׅ/k0;

    .line 111
    .line 112
    if-eqz v8, :cond_5

    .line 113
    .line 114
    move-object v8, v3

    .line 115
    check-cast v8, Lׅ/k0;

    .line 116
    .line 117
    iget-object v8, v8, Lׅ/k0;->O:Lׅ/xk;

    .line 118
    .line 119
    if-eqz v8, :cond_5

    .line 120
    .line 121
    move-object v9, v10

    .line 122
    check-cast v9, Lׅ/k0;

    .line 123
    .line 124
    iget-object v11, v9, Lׅ/k0;->O:Lׅ/xk;

    .line 125
    .line 126
    if-ne v8, v11, :cond_5

    .line 127
    .line 128
    invoke-virtual {v9}, Lׅ/k0;->E()V

    .line 129
    .line 130
    .line 131
    :cond_5
    instance-of v8, v3, Lׅ/n62;

    .line 132
    .line 133
    if-eqz v8, :cond_7

    .line 134
    .line 135
    instance-of v8, v10, Lׅ/n62;

    .line 136
    .line 137
    if-eqz v8, :cond_7

    .line 138
    .line 139
    move-object v8, v3

    .line 140
    check-cast v8, Lׅ/n62;

    .line 141
    .line 142
    iget-object v8, v8, Lׅ/n62;->J:Lׅ/rh;

    .line 143
    .line 144
    if-eqz v8, :cond_7

    .line 145
    .line 146
    move-object v9, v10

    .line 147
    check-cast v9, Lׅ/n62;

    .line 148
    .line 149
    iget-object v11, v9, Lׅ/n62;->J:Lׅ/rh;

    .line 150
    .line 151
    if-ne v8, v11, :cond_7

    .line 152
    .line 153
    invoke-virtual {v9}, Lׅ/n62;->e0()V

    .line 154
    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_6
    const/16 p2, 0x0

    .line 158
    .line 159
    :cond_7
    :goto_4
    iget-object v8, v1, Lׅ/rt;->х:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v8, Lׅ/d82;

    .line 162
    .line 163
    if-eqz v8, :cond_8

    .line 164
    .line 165
    if-eq v8, v5, :cond_8

    .line 166
    .line 167
    invoke-static {v1}, Lׅ/yn1;->j(Lׅ/rt;)V

    .line 168
    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_8
    if-eqz v3, :cond_9

    .line 172
    .line 173
    const/4 v8, 0x1

    .line 174
    if-ne v6, v8, :cond_9

    .line 175
    .line 176
    iget-object v3, v3, Lׅ/aj0;->B:Lׅ/p9;

    .line 177
    .line 178
    check-cast v3, Lׅ/ki0;

    .line 179
    .line 180
    const/4 v7, 0x0

    .line 181
    iput-boolean v7, v5, Lׅ/d82;->B:Z

    .line 182
    .line 183
    iget v7, v3, Lׅ/ki0;->А:I

    .line 184
    .line 185
    iget v3, v3, Lׅ/ki0;->A:I

    .line 186
    .line 187
    invoke-virtual {v5, v7, v3}, Lׅ/d82;->Х(II)V

    .line 188
    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_9
    if-eqz v7, :cond_a

    .line 192
    .line 193
    invoke-static {v1}, Lׅ/yn1;->j(Lׅ/rt;)V

    .line 194
    .line 195
    .line 196
    :cond_a
    :goto_5
    if-eqz v10, :cond_b

    .line 197
    .line 198
    iget v3, v4, Lׅ/bx;->A:I

    .line 199
    .line 200
    if-lez v3, :cond_b

    .line 201
    .line 202
    iget-object v3, v4, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 203
    .line 204
    check-cast v3, [Lׅ/s51;

    .line 205
    .line 206
    invoke-static {v3}, Lׅ/mr;->N([Lׅ/s51;)V

    .line 207
    .line 208
    .line 209
    :cond_b
    invoke-virtual {v4}, Lׅ/bx;->clear()V

    .line 210
    .line 211
    .line 212
    move-object/from16 v3, p2

    .line 213
    .line 214
    iput-object v3, v1, Lׅ/rt;->х:Ljava/lang/Object;

    .line 215
    .line 216
    iput-object v3, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 217
    .line 218
    iput-object v3, v1, Lׅ/rt;->x:Ljava/lang/Object;

    .line 219
    .line 220
    const/4 v7, 0x0

    .line 221
    iput-boolean v7, v1, Lׅ/rt;->A:Z

    .line 222
    .line 223
    const/4 v8, 0x1

    .line 224
    if-ne v6, v8, :cond_c

    .line 225
    .line 226
    iput-boolean v8, v5, Lׅ/d82;->B:Z

    .line 227
    .line 228
    :cond_c
    if-eqz v10, :cond_d

    .line 229
    .line 230
    invoke-virtual {v10}, Lׅ/aj0;->m()V

    .line 231
    .line 232
    .line 233
    :cond_d
    invoke-virtual {v2}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 234
    .line 235
    .line 236
    return-void
.end method

.method public final B()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v6, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 6
    .line 7
    iget v2, v1, Lׅ/rt;->А:I

    .line 8
    .line 9
    iget v3, v1, Lׅ/rt;->B:I

    .line 10
    .line 11
    iget v4, v6, Lׅ/rt;->А:I

    .line 12
    .line 13
    iget-object v5, v6, Lׅ/rt;->X:Ljava/lang/Object;

    .line 14
    .line 15
    move-object v11, v5

    .line 16
    check-cast v11, Lׅ/aj0;

    .line 17
    .line 18
    const/4 v7, 0x1

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v9, -0x1

    .line 22
    if-eqz v11, :cond_1

    .line 23
    .line 24
    iget-object v10, v11, Lׅ/aj0;->B:Lׅ/p9;

    .line 25
    .line 26
    check-cast v10, Lׅ/ki0;

    .line 27
    .line 28
    iget v12, v10, Lׅ/ki0;->А:I

    .line 29
    .line 30
    iget v10, v10, Lׅ/ki0;->A:I

    .line 31
    .line 32
    invoke-virtual {v11}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 33
    .line 34
    .line 35
    move-result-object v13

    .line 36
    iget v14, v0, Lׅ/ej0;->x:I

    .line 37
    .line 38
    if-ne v14, v7, :cond_0

    .line 39
    .line 40
    if-ltz v10, :cond_0

    .line 41
    .line 42
    sget-object v14, Lׅ/kx1;->х:[I

    .line 43
    .line 44
    aput v12, v14, v8

    .line 45
    .line 46
    aput v10, v14, v7

    .line 47
    .line 48
    invoke-virtual {v11, v14}, Lׅ/aj0;->q([I)Z

    .line 49
    .line 50
    .line 51
    move-result v15

    .line 52
    if-eqz v15, :cond_0

    .line 53
    .line 54
    aget v15, v14, v8

    .line 55
    .line 56
    invoke-static {v12, v15}, Ljava/lang/Math;->max(II)I

    .line 57
    .line 58
    .line 59
    move-result v12

    .line 60
    aget v14, v14, v7

    .line 61
    .line 62
    invoke-static {v10, v14}, Ljava/lang/Math;->min(II)I

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    :cond_0
    if-lt v10, v4, :cond_2

    .line 67
    .line 68
    add-int/lit8 v10, v4, -0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    move-object v13, v5

    .line 72
    const/4 v10, -0x1

    .line 73
    const/4 v12, 0x0

    .line 74
    :cond_2
    :goto_0
    iget v4, v0, Lׅ/ej0;->x:I

    .line 75
    .line 76
    if-eqz v4, :cond_3

    .line 77
    .line 78
    const/4 v4, 0x1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    const/4 v4, 0x0

    .line 81
    :goto_1
    iget-object v14, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v14, Lׅ/aj0;

    .line 84
    .line 85
    if-eqz v14, :cond_15

    .line 86
    .line 87
    iget-object v9, v14, Lׅ/aj0;->B:Lׅ/p9;

    .line 88
    .line 89
    instance-of v15, v9, Lׅ/ki0;

    .line 90
    .line 91
    if-eqz v15, :cond_4

    .line 92
    .line 93
    move-object v5, v9

    .line 94
    check-cast v5, Lׅ/ki0;

    .line 95
    .line 96
    :cond_4
    if-nez v5, :cond_5

    .line 97
    .line 98
    goto/16 :goto_18

    .line 99
    .line 100
    :cond_5
    iget v9, v5, Lׅ/ki0;->А:I

    .line 101
    .line 102
    iget v5, v5, Lׅ/ki0;->A:I

    .line 103
    .line 104
    invoke-virtual {v14}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 105
    .line 106
    .line 107
    move-result-object v15

    .line 108
    if-lt v5, v2, :cond_6

    .line 109
    .line 110
    add-int/lit8 v5, v2, -0x1

    .line 111
    .line 112
    :cond_6
    if-eqz v4, :cond_11

    .line 113
    .line 114
    iget v3, v0, Lׅ/ej0;->x:I

    .line 115
    .line 116
    if-ne v3, v7, :cond_7

    .line 117
    .line 118
    const/16 v16, 0x1

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_7
    const/16 v16, 0x0

    .line 122
    .line 123
    :goto_2
    if-eqz v16, :cond_9

    .line 124
    .line 125
    if-ltz v5, :cond_9

    .line 126
    .line 127
    sget-object v3, Lׅ/kx1;->х:[I

    .line 128
    .line 129
    aput v9, v3, v8

    .line 130
    .line 131
    aput v5, v3, v7

    .line 132
    .line 133
    invoke-virtual {v14, v3}, Lׅ/aj0;->q([I)Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-eqz v4, :cond_9

    .line 138
    .line 139
    aget v4, v3, v8

    .line 140
    .line 141
    invoke-static {v9, v4}, Ljava/lang/Math;->max(II)I

    .line 142
    .line 143
    .line 144
    move-result v9

    .line 145
    aget v3, v3, v7

    .line 146
    .line 147
    invoke-static {v5, v3}, Ljava/lang/Math;->min(II)I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-lt v3, v2, :cond_8

    .line 152
    .line 153
    sub-int/2addr v2, v7

    .line 154
    goto :goto_3

    .line 155
    :cond_8
    move v2, v3

    .line 156
    goto :goto_3

    .line 157
    :cond_9
    move v2, v5

    .line 158
    :goto_3
    if-gt v9, v2, :cond_c

    .line 159
    .line 160
    move v3, v9

    .line 161
    :goto_4
    if-eqz v16, :cond_b

    .line 162
    .line 163
    if-gt v12, v3, :cond_a

    .line 164
    .line 165
    if-gt v3, v10, :cond_a

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_a
    const/4 v5, 0x0

    .line 169
    goto :goto_6

    .line 170
    :cond_b
    :goto_5
    const/4 v5, 0x1

    .line 171
    :goto_6
    const/4 v4, 0x1

    .line 172
    move-object/from16 v20, v14

    .line 173
    .line 174
    move v14, v2

    .line 175
    move-object/from16 v2, v20

    .line 176
    .line 177
    invoke-virtual/range {v0 .. v5}, Lׅ/ej0;->В(Lׅ/rt;Lׅ/aj0;IZZ)V

    .line 178
    .line 179
    .line 180
    if-eq v3, v14, :cond_d

    .line 181
    .line 182
    add-int/lit8 v3, v3, 0x1

    .line 183
    .line 184
    move/from16 v20, v14

    .line 185
    .line 186
    move-object v14, v2

    .line 187
    move/from16 v2, v20

    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_c
    move-object/from16 v20, v14

    .line 191
    .line 192
    move v14, v2

    .line 193
    move-object/from16 v2, v20

    .line 194
    .line 195
    :cond_d
    array-length v3, v15

    .line 196
    if-lez v3, :cond_f

    .line 197
    .line 198
    if-eq v15, v13, :cond_f

    .line 199
    .line 200
    array-length v3, v15

    .line 201
    const/4 v4, 0x0

    .line 202
    :goto_7
    if-ge v4, v3, :cond_f

    .line 203
    .line 204
    move v5, v12

    .line 205
    aget-object v12, v15, v4

    .line 206
    .line 207
    if-eqz v12, :cond_e

    .line 208
    .line 209
    iget-boolean v7, v12, Lׅ/s51;->x:Z

    .line 210
    .line 211
    if-nez v7, :cond_e

    .line 212
    .line 213
    move-object v7, v13

    .line 214
    iget v13, v0, Lׅ/ej0;->х:F

    .line 215
    .line 216
    move/from16 v16, v14

    .line 217
    .line 218
    iget-boolean v14, v0, Lׅ/ej0;->y:Z

    .line 219
    .line 220
    move-object/from16 v18, v15

    .line 221
    .line 222
    iget v15, v1, Lׅ/rt;->B:I

    .line 223
    .line 224
    move-object/from16 v19, v18

    .line 225
    .line 226
    const/16 v18, 0x1

    .line 227
    .line 228
    move/from16 v17, v16

    .line 229
    .line 230
    move-object/from16 v16, v2

    .line 231
    .line 232
    move v2, v5

    .line 233
    move/from16 v5, v17

    .line 234
    .line 235
    const/16 v17, 0x1

    .line 236
    .line 237
    invoke-static/range {v12 .. v18}, Lׅ/yn1;->A(Lׅ/s51;FZILׅ/aj0;ZZ)V

    .line 238
    .line 239
    .line 240
    :goto_8
    const/4 v12, 0x1

    .line 241
    goto :goto_9

    .line 242
    :cond_e
    move-object/from16 v16, v2

    .line 243
    .line 244
    move v2, v5

    .line 245
    move-object v7, v13

    .line 246
    move v5, v14

    .line 247
    move-object/from16 v19, v15

    .line 248
    .line 249
    goto :goto_8

    .line 250
    :goto_9
    add-int/lit8 v4, v4, 0x1

    .line 251
    .line 252
    move v12, v2

    .line 253
    move v14, v5

    .line 254
    move-object v13, v7

    .line 255
    move-object/from16 v2, v16

    .line 256
    .line 257
    move-object/from16 v15, v19

    .line 258
    .line 259
    const/4 v7, 0x1

    .line 260
    goto :goto_7

    .line 261
    :cond_f
    move v2, v12

    .line 262
    move-object v7, v13

    .line 263
    move v5, v14

    .line 264
    const/4 v12, 0x1

    .line 265
    :cond_10
    move v13, v5

    .line 266
    goto :goto_c

    .line 267
    :cond_11
    move v2, v12

    .line 268
    move-object v7, v13

    .line 269
    move-object v4, v15

    .line 270
    const/4 v12, 0x1

    .line 271
    if-gt v9, v5, :cond_13

    .line 272
    .line 273
    move v13, v9

    .line 274
    :goto_a
    invoke-virtual {v0, v1, v13}, Lׅ/ej0;->Н(Lׅ/rt;I)Lׅ/s51;

    .line 275
    .line 276
    .line 277
    move-result-object v14

    .line 278
    if-eqz v14, :cond_12

    .line 279
    .line 280
    invoke-static {v3, v14}, Lׅ/yn1;->А(ILׅ/s51;)V

    .line 281
    .line 282
    .line 283
    :cond_12
    if-eq v13, v5, :cond_13

    .line 284
    .line 285
    add-int/lit8 v13, v13, 0x1

    .line 286
    .line 287
    goto :goto_a

    .line 288
    :cond_13
    array-length v1, v4

    .line 289
    array-length v1, v4

    .line 290
    const/4 v13, 0x0

    .line 291
    :goto_b
    if-ge v13, v1, :cond_10

    .line 292
    .line 293
    aget-object v14, v4, v13

    .line 294
    .line 295
    if-eqz v14, :cond_14

    .line 296
    .line 297
    iget-boolean v15, v14, Lׅ/s51;->x:Z

    .line 298
    .line 299
    if-nez v15, :cond_14

    .line 300
    .line 301
    invoke-static {v3, v14}, Lׅ/yn1;->А(ILׅ/s51;)V

    .line 302
    .line 303
    .line 304
    :cond_14
    add-int/lit8 v13, v13, 0x1

    .line 305
    .line 306
    goto :goto_b

    .line 307
    :cond_15
    move v2, v12

    .line 308
    move-object v7, v13

    .line 309
    const/4 v12, 0x1

    .line 310
    const/4 v9, 0x0

    .line 311
    const/4 v13, -0x1

    .line 312
    :goto_c
    if-eqz v11, :cond_24

    .line 313
    .line 314
    iget v1, v0, Lׅ/ej0;->x:I

    .line 315
    .line 316
    if-ne v1, v12, :cond_21

    .line 317
    .line 318
    iget-object v14, v0, Lׅ/ej0;->A:Lׅ/d82;

    .line 319
    .line 320
    if-ge v2, v9, :cond_1d

    .line 321
    .line 322
    if-ge v10, v9, :cond_16

    .line 323
    .line 324
    move v15, v10

    .line 325
    goto :goto_d

    .line 326
    :cond_16
    add-int/lit8 v1, v9, -0x1

    .line 327
    .line 328
    move v15, v1

    .line 329
    :goto_d
    if-gt v2, v15, :cond_17

    .line 330
    .line 331
    move v3, v2

    .line 332
    :goto_e
    const/4 v4, 0x0

    .line 333
    const/4 v5, 0x0

    .line 334
    move-object v1, v6

    .line 335
    move-object v2, v11

    .line 336
    invoke-virtual/range {v0 .. v5}, Lׅ/ej0;->В(Lׅ/rt;Lׅ/aj0;IZZ)V

    .line 337
    .line 338
    .line 339
    if-eq v3, v15, :cond_18

    .line 340
    .line 341
    add-int/lit8 v3, v3, 0x1

    .line 342
    .line 343
    move-object/from16 v0, p0

    .line 344
    .line 345
    move-object v6, v1

    .line 346
    move-object v11, v2

    .line 347
    goto :goto_e

    .line 348
    :cond_17
    move-object v1, v6

    .line 349
    move-object v2, v11

    .line 350
    :cond_18
    if-ge v10, v9, :cond_1b

    .line 351
    .line 352
    add-int/2addr v10, v12

    .line 353
    :goto_f
    if-ge v10, v9, :cond_1a

    .line 354
    .line 355
    invoke-virtual {v14, v10}, Lׅ/d82;->B(I)Lׅ/s51;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    if-eqz v0, :cond_19

    .line 360
    .line 361
    invoke-virtual {v0, v12}, Lׅ/s51;->х(Z)V

    .line 362
    .line 363
    .line 364
    :cond_19
    add-int/lit8 v10, v10, 0x1

    .line 365
    .line 366
    goto :goto_f

    .line 367
    :cond_1a
    move-object/from16 v0, p0

    .line 368
    .line 369
    goto/16 :goto_15

    .line 370
    .line 371
    :cond_1b
    if-le v10, v13, :cond_1a

    .line 372
    .line 373
    add-int/2addr v13, v12

    .line 374
    if-gt v13, v10, :cond_1a

    .line 375
    .line 376
    move v3, v13

    .line 377
    :goto_10
    const/4 v4, 0x0

    .line 378
    const/4 v5, 0x0

    .line 379
    move-object/from16 v0, p0

    .line 380
    .line 381
    invoke-virtual/range {v0 .. v5}, Lׅ/ej0;->В(Lׅ/rt;Lׅ/aj0;IZZ)V

    .line 382
    .line 383
    .line 384
    move-object v11, v2

    .line 385
    if-eq v3, v10, :cond_1c

    .line 386
    .line 387
    add-int/lit8 v3, v3, 0x1

    .line 388
    .line 389
    move-object v2, v11

    .line 390
    goto :goto_10

    .line 391
    :cond_1c
    move-object/from16 v0, p0

    .line 392
    .line 393
    move-object v2, v11

    .line 394
    goto :goto_15

    .line 395
    :cond_1d
    move-object v1, v6

    .line 396
    if-le v10, v13, :cond_1c

    .line 397
    .line 398
    if-le v2, v13, :cond_1e

    .line 399
    .line 400
    move v0, v2

    .line 401
    goto :goto_11

    .line 402
    :cond_1e
    add-int/lit8 v0, v13, 0x1

    .line 403
    .line 404
    :goto_11
    if-gt v0, v10, :cond_1f

    .line 405
    .line 406
    move v3, v0

    .line 407
    :goto_12
    const/4 v4, 0x0

    .line 408
    const/4 v5, 0x0

    .line 409
    move-object/from16 v0, p0

    .line 410
    .line 411
    move-object v2, v11

    .line 412
    invoke-virtual/range {v0 .. v5}, Lׅ/ej0;->В(Lׅ/rt;Lׅ/aj0;IZZ)V

    .line 413
    .line 414
    .line 415
    if-eq v3, v10, :cond_1f

    .line 416
    .line 417
    add-int/lit8 v3, v3, 0x1

    .line 418
    .line 419
    goto :goto_12

    .line 420
    :cond_1f
    add-int/2addr v13, v12

    .line 421
    :goto_13
    if-ge v13, v9, :cond_1c

    .line 422
    .line 423
    invoke-virtual {v14, v13}, Lׅ/d82;->B(I)Lׅ/s51;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    if-eqz v0, :cond_20

    .line 428
    .line 429
    invoke-virtual {v0, v12}, Lׅ/s51;->х(Z)V

    .line 430
    .line 431
    .line 432
    :cond_20
    add-int/lit8 v13, v13, 0x1

    .line 433
    .line 434
    goto :goto_13

    .line 435
    :cond_21
    move-object v1, v6

    .line 436
    if-gt v2, v10, :cond_1c

    .line 437
    .line 438
    move v3, v2

    .line 439
    :goto_14
    const/4 v4, 0x0

    .line 440
    const/4 v5, 0x1

    .line 441
    move-object/from16 v0, p0

    .line 442
    .line 443
    move-object v2, v11

    .line 444
    invoke-virtual/range {v0 .. v5}, Lׅ/ej0;->В(Lׅ/rt;Lׅ/aj0;IZZ)V

    .line 445
    .line 446
    .line 447
    if-eq v3, v10, :cond_22

    .line 448
    .line 449
    add-int/lit8 v3, v3, 0x1

    .line 450
    .line 451
    move-object v11, v2

    .line 452
    goto :goto_14

    .line 453
    :cond_22
    :goto_15
    if-eqz v7, :cond_24

    .line 454
    .line 455
    array-length v3, v7

    .line 456
    const/4 v4, 0x0

    .line 457
    :goto_16
    if-ge v4, v3, :cond_24

    .line 458
    .line 459
    move-object v13, v7

    .line 460
    aget-object v7, v13, v4

    .line 461
    .line 462
    if-eqz v7, :cond_23

    .line 463
    .line 464
    iget-boolean v5, v7, Lׅ/s51;->x:Z

    .line 465
    .line 466
    if-nez v5, :cond_23

    .line 467
    .line 468
    const/4 v12, 0x0

    .line 469
    iget v8, v0, Lׅ/ej0;->х:F

    .line 470
    .line 471
    iget-boolean v9, v0, Lׅ/ej0;->y:Z

    .line 472
    .line 473
    iget v10, v1, Lׅ/rt;->B:I

    .line 474
    .line 475
    move-object v5, v13

    .line 476
    const/4 v13, 0x1

    .line 477
    move-object v11, v2

    .line 478
    invoke-static/range {v7 .. v13}, Lׅ/yn1;->A(Lׅ/s51;FZILׅ/aj0;ZZ)V

    .line 479
    .line 480
    .line 481
    goto :goto_17

    .line 482
    :cond_23
    move-object v5, v13

    .line 483
    const/4 v12, 0x0

    .line 484
    :goto_17
    add-int/lit8 v4, v4, 0x1

    .line 485
    .line 486
    move-object v7, v5

    .line 487
    const/4 v8, 0x0

    .line 488
    goto :goto_16

    .line 489
    :cond_24
    :goto_18
    return-void
.end method

.method public final H(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/d82;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, [Lׅ/s51;

    .line 12
    .line 13
    invoke-static {v1}, Lׅ/mr;->k([Lׅ/s51;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/d82;->A()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v1, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 20
    .line 21
    iget-object v2, v1, Lׅ/rt;->х:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v2, Lׅ/d82;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    if-eq v2, v0, :cond_1

    .line 28
    .line 29
    iget-object v0, v1, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Lׅ/a61;

    .line 32
    .line 33
    iget-object v1, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 34
    .line 35
    iget-object v1, v1, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Lׅ/a61;

    .line 38
    .line 39
    if-eq v0, v1, :cond_1

    .line 40
    .line 41
    iget-object v0, v2, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, [Lׅ/s51;

    .line 44
    .line 45
    invoke-static {v0}, Lׅ/mr;->k([Lׅ/s51;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Lׅ/d82;->A()V

    .line 49
    .line 50
    .line 51
    :cond_1
    const/4 v0, 0x1

    .line 52
    invoke-virtual {p0, v0, p1}, Lׅ/ej0;->р(ZZ)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final K()Lׅ/a61;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/a61;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 11
    .line 12
    iget-object v0, v0, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/a61;

    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final O(Lׅ/a61;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/a61;

    .line 6
    .line 7
    iget v1, p0, Lׅ/ej0;->x:I

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq v1, v2, :cond_0

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 15
    .line 16
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 17
    .line 18
    invoke-virtual {p1, v1}, Lׅ/a61;->H(Lׅ/cr;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v1, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 22
    .line 23
    invoke-virtual {v1, p1}, Lׅ/rt;->B(Lׅ/a61;)V

    .line 24
    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/a61;->P()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final P(Lׅ/rt;ILׅ/s51;)Lׅ/s51;
    .locals 5

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    iget-boolean v0, p3, Lׅ/s51;->x:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    return-object p3

    .line 9
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 10
    .line 11
    iget v1, v0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 12
    .line 13
    and-int/lit8 v1, v1, 0x10

    .line 14
    .line 15
    const-string v2, "PowerList.LayoutStateManagement"

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    new-instance p1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string p2, "IA_NEW_BINDING_DISABLED me="

    .line 23
    .line 24
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {v2, p1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 35
    .line 36
    .line 37
    return-object v3

    .line 38
    :cond_2
    iget-object v1, p1, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Lׅ/a61;

    .line 41
    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    new-instance p1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string p2, "!provider me="

    .line 47
    .line 48
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {v2, p1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 59
    .line 60
    .line 61
    return-object v3

    .line 62
    :cond_3
    const/4 v4, 0x0

    .line 63
    if-nez p3, :cond_4

    .line 64
    .line 65
    new-instance p3, Lׅ/s51;

    .line 66
    .line 67
    invoke-direct {p3, v4}, Lׅ/s51;-><init>(Z)V

    .line 68
    .line 69
    .line 70
    :cond_4
    invoke-virtual {v1, p2, p3}, Lׅ/a61;->K(ILׅ/s51;)Z

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    const/4 v1, 0x1

    .line 75
    if-nez p2, :cond_5

    .line 76
    .line 77
    invoke-virtual {p3, v1}, Lׅ/s51;->х(Z)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p3}, Lׅ/s51;->Х()V

    .line 81
    .line 82
    .line 83
    new-instance p1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    const-string p2, "!provItem me="

    .line 86
    .line 87
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {v2, p1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 98
    .line 99
    .line 100
    return-object v3

    .line 101
    :cond_5
    iget-object p2, p3, Lׅ/s51;->A:Landroid/view/View;

    .line 102
    .line 103
    if-nez p2, :cond_6

    .line 104
    .line 105
    return-object v3

    .line 106
    :cond_6
    iget p1, p1, Lׅ/rt;->B:I

    .line 107
    .line 108
    invoke-virtual {v0, p1, p3}, Lcom/maxmpz/widget/list/PowerList;->R(ILׅ/s51;)V

    .line 109
    .line 110
    .line 111
    instance-of p1, p2, Lׅ/tk;

    .line 112
    .line 113
    if-eqz p1, :cond_b

    .line 114
    .line 115
    iget-object p1, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 116
    .line 117
    move-object v0, p2

    .line 118
    check-cast v0, Lׅ/tk;

    .line 119
    .line 120
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    iget v2, p3, Lׅ/s51;->В:I

    .line 124
    .line 125
    if-ltz v2, :cond_a

    .line 126
    .line 127
    iget-object v3, p1, Lׅ/wn1;->X:[I

    .line 128
    .line 129
    if-eqz v3, :cond_9

    .line 130
    .line 131
    invoke-interface {v0, v4, v1}, Lׅ/tk;->H(IZ)V

    .line 132
    .line 133
    .line 134
    iget p1, p1, Lׅ/wn1;->Х:I

    .line 135
    .line 136
    if-eqz p1, :cond_7

    .line 137
    .line 138
    invoke-interface {v0, v4, v4}, Lׅ/tk;->Q0(ZZ)Z

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_7
    array-length p1, v3

    .line 143
    if-ge v2, p1, :cond_b

    .line 144
    .line 145
    aget p1, v3, v2

    .line 146
    .line 147
    if-eqz p1, :cond_8

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_8
    const/4 v1, 0x0

    .line 151
    :goto_1
    invoke-interface {v0, v1, v4}, Lׅ/tk;->Q0(ZZ)Z

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_9
    invoke-interface {v0, v4, v4}, Lׅ/tk;->H(IZ)V

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_a
    invoke-interface {v0, v4, v4}, Lׅ/tk;->H(IZ)V

    .line 160
    .line 161
    .line 162
    :cond_b
    :goto_2
    iget-boolean p1, p3, Lׅ/s51;->x:Z

    .line 163
    .line 164
    if-nez p1, :cond_c

    .line 165
    .line 166
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 167
    .line 168
    .line 169
    :cond_c
    invoke-virtual {p3, v4}, Lׅ/s51;->х(Z)V

    .line 170
    .line 171
    .line 172
    return-object p3
.end method

.method public final X()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/aj0;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget v0, v0, Lׅ/rt;->А:I

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 13
    .line 14
    iget v0, v0, Lׅ/rt;->А:I

    .line 15
    .line 16
    return v0
.end method

.method public final o(Lׅ/aj0;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 2
    .line 3
    iput-boolean p2, v0, Lׅ/rt;->A:Z

    .line 4
    .line 5
    iput-object p1, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object p2, p0, Lׅ/ej0;->A:Lׅ/d82;

    .line 8
    .line 9
    iput-object p2, v0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance p2, Lׅ/ki0;

    .line 12
    .line 13
    invoke-direct {p2, v0}, Lׅ/ki0;-><init>(Lׅ/rt;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 17
    .line 18
    return-void
.end method

.method public final p(F)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    :cond_0
    iput p1, p0, Lׅ/ej0;->х:F

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 11
    .line 12
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/aj0;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, p1, v1}, Lׅ/aj0;->t(FZ)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 23
    .line 24
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lׅ/aj0;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    const/high16 v1, 0x3f800000    # 1.0f

    .line 31
    .line 32
    sub-float/2addr v1, p1

    .line 33
    const/4 p1, 0x1

    .line 34
    invoke-virtual {v0, v1, p1}, Lׅ/aj0;->t(FZ)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
.end method

.method public final x(Landroid/view/View;)Lׅ/s51;
    .locals 8

    .line 1
    instance-of v0, p1, Lׅ/d61;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_9

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lׅ/d61;

    .line 9
    .line 10
    invoke-interface {v0}, Lׅ/d61;->X()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-gez v0, :cond_2

    .line 15
    .line 16
    invoke-virtual {p0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    array-length v3, v0

    .line 25
    const/4 v4, 0x0

    .line 26
    :goto_0
    if-ge v4, v3, :cond_1

    .line 27
    .line 28
    aget-object v5, v0, v4

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    iget-boolean v6, v5, Lׅ/s51;->x:Z

    .line 33
    .line 34
    if-nez v6, :cond_0

    .line 35
    .line 36
    iget-object v6, v5, Lׅ/s51;->A:Landroid/view/View;

    .line 37
    .line 38
    if-ne v6, p1, :cond_0

    .line 39
    .line 40
    goto :goto_5

    .line 41
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    :goto_1
    move-object v5, v2

    .line 45
    goto :goto_5

    .line 46
    :cond_2
    invoke-virtual {p0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v3}, Lׅ/aj0;->g()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-virtual {p0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    iget-object v3, v3, Lׅ/aj0;->B:Lׅ/p9;

    .line 62
    .line 63
    check-cast v3, Lׅ/ki0;

    .line 64
    .line 65
    iget-object v3, v3, Lׅ/ki0;->B:Lׅ/rt;

    .line 66
    .line 67
    invoke-virtual {p0, v3, v0}, Lׅ/ej0;->Н(Lׅ/rt;I)Lׅ/s51;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    if-gez v0, :cond_4

    .line 72
    .line 73
    :goto_2
    move-object v5, v4

    .line 74
    goto :goto_5

    .line 75
    :cond_4
    if-eqz v4, :cond_5

    .line 76
    .line 77
    iget v5, v4, Lׅ/s51;->В:I

    .line 78
    .line 79
    if-ne v5, v0, :cond_5

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    iget-object v4, v3, Lׅ/rt;->x:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v4, Lׅ/bh0;

    .line 85
    .line 86
    if-eqz v4, :cond_1

    .line 87
    .line 88
    iget-object v3, v3, Lׅ/rt;->х:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v3, Lׅ/d82;

    .line 91
    .line 92
    if-eqz v3, :cond_7

    .line 93
    .line 94
    iget-object v3, v3, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v3, [Lׅ/s51;

    .line 97
    .line 98
    if-eqz v3, :cond_7

    .line 99
    .line 100
    array-length v4, v3

    .line 101
    const/4 v5, 0x0

    .line 102
    :goto_3
    if-ge v5, v4, :cond_7

    .line 103
    .line 104
    aget-object v6, v3, v5

    .line 105
    .line 106
    if-eqz v6, :cond_6

    .line 107
    .line 108
    iget v7, v6, Lׅ/s51;->В:I

    .line 109
    .line 110
    if-ne v7, v0, :cond_6

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_6
    add-int/lit8 v5, v5, 0x1

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_7
    move-object v6, v2

    .line 117
    :goto_4
    move-object v5, v6

    .line 118
    :goto_5
    if-eqz v5, :cond_8

    .line 119
    .line 120
    iget-object v0, v5, Lׅ/s51;->A:Landroid/view/View;

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_8
    move-object v0, v2

    .line 124
    :goto_6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_9

    .line 129
    .line 130
    return-object v5

    .line 131
    :cond_9
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 132
    .line 133
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Lׅ/aj0;

    .line 136
    .line 137
    if-eqz v0, :cond_b

    .line 138
    .line 139
    invoke-virtual {v0}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    array-length v3, v0

    .line 144
    const/4 v4, 0x0

    .line 145
    :goto_7
    if-ge v4, v3, :cond_b

    .line 146
    .line 147
    aget-object v5, v0, v4

    .line 148
    .line 149
    if-eqz v5, :cond_a

    .line 150
    .line 151
    iget-boolean v6, v5, Lׅ/s51;->x:Z

    .line 152
    .line 153
    if-nez v6, :cond_a

    .line 154
    .line 155
    iget-object v6, v5, Lׅ/s51;->A:Landroid/view/View;

    .line 156
    .line 157
    if-ne v6, p1, :cond_a

    .line 158
    .line 159
    goto :goto_8

    .line 160
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_b
    move-object v5, v2

    .line 164
    :goto_8
    if-eqz v5, :cond_c

    .line 165
    .line 166
    return-object v5

    .line 167
    :cond_c
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 168
    .line 169
    iget-object v0, v0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v0, Lׅ/d82;

    .line 172
    .line 173
    if-eqz v0, :cond_e

    .line 174
    .line 175
    iget-object v0, v0, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v0, [Lׅ/s51;

    .line 178
    .line 179
    if-eqz v0, :cond_e

    .line 180
    .line 181
    array-length v3, v0

    .line 182
    :goto_9
    if-ge v1, v3, :cond_e

    .line 183
    .line 184
    aget-object v4, v0, v1

    .line 185
    .line 186
    if-eqz v4, :cond_d

    .line 187
    .line 188
    iget-boolean v5, v4, Lׅ/s51;->x:Z

    .line 189
    .line 190
    if-nez v5, :cond_d

    .line 191
    .line 192
    iget-object v5, v4, Lׅ/s51;->A:Landroid/view/View;

    .line 193
    .line 194
    if-ne v5, p1, :cond_d

    .line 195
    .line 196
    goto :goto_a

    .line 197
    :cond_d
    add-int/lit8 v1, v1, 0x1

    .line 198
    .line 199
    goto :goto_9

    .line 200
    :cond_e
    move-object v4, v2

    .line 201
    :goto_a
    if-eqz v4, :cond_f

    .line 202
    .line 203
    return-object v4

    .line 204
    :cond_f
    return-object v2
.end method

.method public final y(Lׅ/aj0;I)Lׅ/s51;
    .locals 8

    .line 1
    iget-object p1, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 2
    .line 3
    check-cast p1, Lׅ/ki0;

    .line 4
    .line 5
    iget-object v0, p1, Lׅ/ki0;->B:Lׅ/rt;

    .line 6
    .line 7
    iget v1, p1, Lׅ/ki0;->А:I

    .line 8
    .line 9
    iget v2, p1, Lׅ/ki0;->A:I

    .line 10
    .line 11
    if-lt p2, v1, :cond_0

    .line 12
    .line 13
    if-le p2, v2, :cond_3

    .line 14
    .line 15
    :cond_0
    if-ge p2, v1, :cond_1

    .line 16
    .line 17
    iput p2, p1, Lׅ/ki0;->А:I

    .line 18
    .line 19
    move v1, p2

    .line 20
    :cond_1
    if-le p2, v2, :cond_2

    .line 21
    .line 22
    iput p2, p1, Lׅ/ki0;->A:I

    .line 23
    .line 24
    move v2, p2

    .line 25
    :cond_2
    iget-object p1, v0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Lׅ/d82;

    .line 28
    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1, v1, v2}, Lׅ/d82;->Х(II)V

    .line 32
    .line 33
    .line 34
    :cond_3
    iget-object p1, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Lׅ/aj0;

    .line 37
    .line 38
    const-string v1, " me="

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    const-string v3, "PowerList.LayoutStateManagement"

    .line 42
    .line 43
    if-nez p1, :cond_4

    .line 44
    .line 45
    new-instance p1, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v0, "getItemAndBind !le pos="

    .line 48
    .line 49
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {v3, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-object v2

    .line 69
    :cond_4
    iget-object v4, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 70
    .line 71
    check-cast v4, Lׅ/ki0;

    .line 72
    .line 73
    iget v5, v4, Lׅ/ki0;->А:I

    .line 74
    .line 75
    if-lt p2, v5, :cond_9

    .line 76
    .line 77
    iget v6, v4, Lׅ/ki0;->A:I

    .line 78
    .line 79
    if-le p2, v6, :cond_5

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    iget-object v1, v0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v1, Lׅ/d82;

    .line 85
    .line 86
    if-nez v1, :cond_6

    .line 87
    .line 88
    new-instance p2, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const-string v0, "getItemAndBind !viewPool layoutEngine="

    .line 91
    .line 92
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {v3, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    return-object v2

    .line 106
    :cond_6
    invoke-virtual {v1, p2}, Lׅ/d82;->B(I)Lׅ/s51;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-object v2, v0, Lׅ/rt;->x:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v2, Lׅ/bh0;

    .line 113
    .line 114
    if-eqz v2, :cond_7

    .line 115
    .line 116
    invoke-interface {v2, p2}, Lׅ/bh0;->B(I)I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    goto :goto_0

    .line 121
    :cond_7
    move v2, p2

    .line 122
    :goto_0
    invoke-virtual {p0, v0, v2, p1}, Lׅ/ej0;->P(Lׅ/rt;ILׅ/s51;)Lׅ/s51;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    if-eqz v0, :cond_8

    .line 127
    .line 128
    if-eq v0, p1, :cond_8

    .line 129
    .line 130
    invoke-virtual {v1, p2, v0}, Lׅ/d82;->X(ILׅ/s51;)V

    .line 131
    .line 132
    .line 133
    :cond_8
    return-object v0

    .line 134
    :cond_9
    :goto_1
    iget v0, v4, Lׅ/ki0;->A:I

    .line 135
    .line 136
    const-string v4, " fvp="

    .line 137
    .line 138
    const-string v6, " lvp="

    .line 139
    .line 140
    const-string v7, "getItemAndBind bad pos="

    .line 141
    .line 142
    invoke-static {p2, v5, v7, v4, v6}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v0, " le="

    .line 150
    .line 151
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    return-object v2
.end method

.method public final А(ZZZ)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 7
    .line 8
    :goto_0
    iget-boolean v0, p1, Lׅ/rt;->A:Z

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p1, Lׅ/rt;->A:Z

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    :goto_1
    iget-object p1, p1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Lׅ/aj0;

    .line 20
    .line 21
    if-nez p1, :cond_2

    .line 22
    .line 23
    return-void

    .line 24
    :cond_2
    iget-object v1, p0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 25
    .line 26
    invoke-virtual {v1, p1, v0, p2, p3}, Lcom/maxmpz/widget/list/PowerList;->D(Lׅ/aj0;ZZZ)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final В(Lׅ/rt;Lׅ/aj0;IZZ)V
    .locals 7

    .line 1
    invoke-virtual {p0, p1, p3}, Lׅ/ej0;->Н(Lׅ/rt;I)Lׅ/s51;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lׅ/ej0;->х:F

    .line 8
    .line 9
    iget-boolean v2, p0, Lׅ/ej0;->y:Z

    .line 10
    .line 11
    iget v3, p1, Lׅ/rt;->B:I

    .line 12
    .line 13
    move-object v4, p2

    .line 14
    move v5, p4

    .line 15
    move v6, p5

    .line 16
    invoke-static/range {v0 .. v6}, Lׅ/yn1;->A(Lׅ/s51;FZILׅ/aj0;ZZ)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final К()Lׅ/aj0;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/aj0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/aj0;

    .line 14
    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object v0
.end method

.method public final Н(Lׅ/rt;I)Lׅ/s51;
    .locals 5

    .line 1
    iget-object v0, p1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/aj0;

    .line 4
    .line 5
    const-string v1, "PowerList.LayoutStateManagement"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance p1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v0, "!le pos="

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p2, " me="

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {v1, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-object v2

    .line 36
    :cond_0
    iget-object v3, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 37
    .line 38
    check-cast v3, Lׅ/ki0;

    .line 39
    .line 40
    iget v4, v3, Lׅ/ki0;->А:I

    .line 41
    .line 42
    if-lt p2, v4, :cond_4

    .line 43
    .line 44
    iget v3, v3, Lׅ/ki0;->A:I

    .line 45
    .line 46
    if-le p2, v3, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    iget-object p1, p1, Lׅ/rt;->х:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Lׅ/d82;

    .line 52
    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    new-instance p1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string p2, "!viewPool layoutEngine="

    .line 58
    .line 59
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {v1, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-object v2

    .line 73
    :cond_2
    invoke-virtual {p1, p2}, Lׅ/d82;->B(I)Lׅ/s51;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    iget-boolean p2, p1, Lׅ/s51;->x:Z

    .line 80
    .line 81
    if-eqz p2, :cond_3

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    return-object p1

    .line 85
    :cond_4
    :goto_0
    return-object v2
.end method

.method public final О(F)Z
    .locals 6

    .line 1
    iget v0, p0, Lׅ/ej0;->x:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_7

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    cmpg-float v2, p1, v0

    .line 8
    .line 9
    if-gez v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    cmpl-float v2, p1, v0

    .line 15
    .line 16
    if-lez v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move v0, p1

    .line 20
    :goto_0
    invoke-virtual {p0, v0}, Lׅ/ej0;->p(F)V

    .line 21
    .line 22
    .line 23
    iput p1, p0, Lׅ/ej0;->Х:F

    .line 24
    .line 25
    iget-object v2, p0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 26
    .line 27
    iget-object v3, v2, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 28
    .line 29
    const/4 v4, 0x1

    .line 30
    if-eqz v3, :cond_4

    .line 31
    .line 32
    cmpg-float v5, p1, v0

    .line 33
    .line 34
    if-nez v5, :cond_2

    .line 35
    .line 36
    iget-boolean p1, p0, Lׅ/ej0;->X:Z

    .line 37
    .line 38
    if-eqz p1, :cond_4

    .line 39
    .line 40
    invoke-virtual {p0, v4, v4}, Lׅ/ej0;->р(ZZ)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Lׅ/ql0;->K()V

    .line 44
    .line 45
    .line 46
    iput-boolean v1, p0, Lׅ/ej0;->X:Z

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    iget-boolean v5, p0, Lׅ/ej0;->X:Z

    .line 50
    .line 51
    if-nez v5, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0, v4, v4}, Lׅ/ej0;->р(ZZ)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, p1}, Lׅ/ql0;->Н(F)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    iput-boolean v5, p0, Lׅ/ej0;->X:Z

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    const/4 v1, 0x1

    .line 64
    :goto_1
    iget-boolean v5, p0, Lׅ/ej0;->X:Z

    .line 65
    .line 66
    if-eqz v5, :cond_5

    .line 67
    .line 68
    iget-boolean v5, p0, Lׅ/ej0;->y:Z

    .line 69
    .line 70
    invoke-virtual {v3, v0, p1, v5}, Lׅ/ql0;->К(FFZ)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    const/4 v1, 0x1

    .line 75
    :cond_5
    :goto_2
    if-eqz v1, :cond_6

    .line 76
    .line 77
    invoke-virtual {p0, v4, v4}, Lׅ/ej0;->р(ZZ)V

    .line 78
    .line 79
    .line 80
    :cond_6
    invoke-virtual {v2}, Lcom/maxmpz/widget/list/PowerList;->Q()V

    .line 81
    .line 82
    .line 83
    return v4

    .line 84
    :cond_7
    return v1
.end method

.method public final Р(Lׅ/aj0;Lׅ/s51;I)Z
    .locals 1

    .line 1
    if-gez p3, :cond_2

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 8
    .line 9
    check-cast p1, Lׅ/ki0;

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/ki0;->B:Lׅ/rt;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p3, p2}, Lׅ/ej0;->P(Lׅ/rt;ILׅ/s51;)Lׅ/s51;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public final Х(ZZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lׅ/aj0;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    xor-int/lit8 v4, p1, 0x1

    .line 13
    .line 14
    iget v5, p0, Lׅ/ej0;->x:I

    .line 15
    .line 16
    invoke-virtual {v2, v5, v4, v3}, Lׅ/aj0;->n(IZZ)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v2, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Lׅ/aj0;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget v5, p0, Lׅ/ej0;->x:I

    .line 27
    .line 28
    invoke-virtual {v2, v5, p1, v4}, Lׅ/aj0;->n(IZZ)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 v2, 0x0

    .line 32
    invoke-virtual {p0, v2}, Lׅ/ej0;->p(F)V

    .line 33
    .line 34
    .line 35
    iput v2, p0, Lׅ/ej0;->Х:F

    .line 36
    .line 37
    if-eqz p2, :cond_4

    .line 38
    .line 39
    iget-object v2, p0, Lׅ/ej0;->A:Lׅ/d82;

    .line 40
    .line 41
    iget-object v2, v2, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v2, [Lׅ/s51;

    .line 44
    .line 45
    array-length v5, v2

    .line 46
    const/4 v6, 0x0

    .line 47
    :goto_0
    if-ge v6, v5, :cond_4

    .line 48
    .line 49
    aget-object v7, v2, v6

    .line 50
    .line 51
    if-eqz v7, :cond_3

    .line 52
    .line 53
    iget-boolean v8, v7, Lׅ/s51;->x:Z

    .line 54
    .line 55
    if-nez v8, :cond_3

    .line 56
    .line 57
    invoke-virtual {v7, v4}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    if-eqz v8, :cond_2

    .line 62
    .line 63
    iget v9, v8, Lׅ/bj0;->K:I

    .line 64
    .line 65
    and-int/lit16 v9, v9, -0x81

    .line 66
    .line 67
    iput v9, v8, Lׅ/bj0;->K:I

    .line 68
    .line 69
    :cond_2
    invoke-virtual {v7, v3}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    if-eqz v7, :cond_3

    .line 74
    .line 75
    iget v8, v7, Lׅ/bj0;->K:I

    .line 76
    .line 77
    and-int/lit16 v8, v8, -0x81

    .line 78
    .line 79
    iput v8, v7, Lׅ/bj0;->K:I

    .line 80
    .line 81
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    iget v2, p0, Lׅ/ej0;->x:I

    .line 85
    .line 86
    const/4 v5, 0x3

    .line 87
    if-ne v2, v5, :cond_5

    .line 88
    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    iput-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 92
    .line 93
    iput-object v1, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 94
    .line 95
    if-nez p2, :cond_6

    .line 96
    .line 97
    invoke-static {v0, v3}, Lׅ/yn1;->x(Lׅ/rt;Z)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    invoke-virtual {p0, v0, p1}, Lׅ/ej0;->A(Lׅ/rt;Z)V

    .line 102
    .line 103
    .line 104
    const/4 p1, 0x0

    .line 105
    invoke-virtual {p0, p1}, Lׅ/ej0;->O(Lׅ/a61;)V

    .line 106
    .line 107
    .line 108
    :cond_6
    :goto_1
    invoke-virtual {p0, v4}, Lׅ/ej0;->о(I)V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public final о(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ej0;->A:Lׅ/d82;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    iput-boolean v1, v0, Lׅ/d82;->B:Z

    .line 9
    .line 10
    iput p1, p0, Lׅ/ej0;->x:I

    .line 11
    .line 12
    return-void
.end method

.method public final р(ZZ)V
    .locals 11

    .line 1
    iget-object v6, p0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    invoke-virtual {v6}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 11
    .line 12
    instance-of v2, v1, Lׅ/ki0;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    check-cast v1, Lׅ/ki0;

    .line 17
    .line 18
    :goto_0
    move-object v7, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    goto :goto_0

    .line 22
    :goto_1
    if-nez v7, :cond_2

    .line 23
    .line 24
    :cond_1
    move-object v0, v6

    .line 25
    goto :goto_3

    .line 26
    :cond_2
    iget-object v8, v7, Lׅ/ki0;->B:Lׅ/rt;

    .line 27
    .line 28
    iget v4, v8, Lׅ/rt;->А:I

    .line 29
    .line 30
    iget-object v1, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 31
    .line 32
    iget-object v1, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v9, v1

    .line 35
    check-cast v9, Lׅ/aj0;

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    iget v1, v7, Lׅ/p9;->В:I

    .line 40
    .line 41
    iget v2, v7, Lׅ/ki0;->А:I

    .line 42
    .line 43
    iget v3, v7, Lׅ/ki0;->A:I

    .line 44
    .line 45
    move-object v5, p0

    .line 46
    invoke-virtual/range {v0 .. v5}, Lׅ/aj0;->h(IIIILׅ/ej0;)V

    .line 47
    .line 48
    .line 49
    move-object v10, v0

    .line 50
    if-eq v9, v10, :cond_4

    .line 51
    .line 52
    if-eqz v9, :cond_4

    .line 53
    .line 54
    iget-object v0, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 55
    .line 56
    check-cast v0, Lׅ/ki0;

    .line 57
    .line 58
    iget-object v1, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 59
    .line 60
    iget v4, v1, Lׅ/rt;->А:I

    .line 61
    .line 62
    iget v1, v0, Lׅ/p9;->В:I

    .line 63
    .line 64
    iget v2, v0, Lׅ/ki0;->А:I

    .line 65
    .line 66
    iget v3, v0, Lׅ/ki0;->A:I

    .line 67
    .line 68
    move-object v5, p0

    .line 69
    move-object v0, v9

    .line 70
    invoke-virtual/range {v0 .. v5}, Lׅ/aj0;->h(IIIILׅ/ej0;)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    move-object v10, v0

    .line 75
    :cond_4
    :goto_2
    if-eqz p2, :cond_1

    .line 76
    .line 77
    invoke-virtual {p0}, Lׅ/ej0;->B()V

    .line 78
    .line 79
    .line 80
    iget v0, p0, Lׅ/ej0;->x:I

    .line 81
    .line 82
    if-nez v0, :cond_1

    .line 83
    .line 84
    iget v2, v7, Lׅ/p9;->В:I

    .line 85
    .line 86
    iget v3, v8, Lׅ/rt;->А:I

    .line 87
    .line 88
    const/4 v5, 0x0

    .line 89
    move-object v0, v6

    .line 90
    const/4 v6, 0x0

    .line 91
    const/4 v4, 0x0

    .line 92
    move-object v1, v10

    .line 93
    invoke-virtual/range {v0 .. v6}, Lcom/maxmpz/widget/list/PowerList;->g0(Lׅ/aj0;IIZFF)V

    .line 94
    .line 95
    .line 96
    :goto_3
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final у(Lׅ/aj0;I)Lׅ/s51;
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    return-object v1

    .line 6
    :cond_0
    iget-object v0, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 7
    .line 8
    instance-of v2, v0, Lׅ/ki0;

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    check-cast v0, Lׅ/ki0;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move-object v0, v1

    .line 16
    :goto_0
    if-nez v0, :cond_2

    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_2
    iget-object v2, v0, Lׅ/ki0;->B:Lׅ/rt;

    .line 20
    .line 21
    if-gez p2, :cond_3

    .line 22
    .line 23
    invoke-static {p1, p2}, Lׅ/s21;->С(Lׅ/aj0;I)Lׅ/s51;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_3
    iget p1, v0, Lׅ/ki0;->А:I

    .line 29
    .line 30
    iget v0, v0, Lׅ/ki0;->A:I

    .line 31
    .line 32
    if-gt p1, p2, :cond_4

    .line 33
    .line 34
    if-gt p2, v0, :cond_4

    .line 35
    .line 36
    invoke-virtual {p0, v2, p2}, Lׅ/ej0;->Н(Lׅ/rt;I)Lׅ/s51;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_4
    return-object v1
.end method

.method public final х(ZZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v1, v0

    .line 32
    check-cast v1, Lׅ/aj0;

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object v0, v1, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 37
    .line 38
    iget-object v8, v1, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 39
    .line 40
    iget v9, v0, Landroid/graphics/Rect;->left:I

    .line 41
    .line 42
    if-nez v9, :cond_0

    .line 43
    .line 44
    iget v9, v0, Landroid/graphics/Rect;->top:I

    .line 45
    .line 46
    if-nez v9, :cond_0

    .line 47
    .line 48
    iget v9, v0, Landroid/graphics/Rect;->right:I

    .line 49
    .line 50
    if-ne v9, v2, :cond_0

    .line 51
    .line 52
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 53
    .line 54
    if-ne v0, v3, :cond_0

    .line 55
    .line 56
    iget v0, v8, Landroid/graphics/Rect;->left:I

    .line 57
    .line 58
    if-ne v0, v4, :cond_0

    .line 59
    .line 60
    iget v0, v8, Landroid/graphics/Rect;->top:I

    .line 61
    .line 62
    if-ne v0, v5, :cond_0

    .line 63
    .line 64
    iget v0, v8, Landroid/graphics/Rect;->right:I

    .line 65
    .line 66
    if-ne v0, v6, :cond_0

    .line 67
    .line 68
    iget v0, v8, Landroid/graphics/Rect;->bottom:I

    .line 69
    .line 70
    if-eq v0, v7, :cond_1

    .line 71
    .line 72
    :cond_0
    invoke-virtual/range {v1 .. v7}, Lׅ/aj0;->s(IIIIII)V

    .line 73
    .line 74
    .line 75
    :cond_1
    iget-object v0, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 76
    .line 77
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 78
    .line 79
    move-object v1, v0

    .line 80
    check-cast v1, Lׅ/aj0;

    .line 81
    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    iget-object v0, v1, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 85
    .line 86
    iget-object v8, v1, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 87
    .line 88
    iget v9, v0, Landroid/graphics/Rect;->left:I

    .line 89
    .line 90
    if-nez v9, :cond_2

    .line 91
    .line 92
    iget v9, v0, Landroid/graphics/Rect;->top:I

    .line 93
    .line 94
    if-nez v9, :cond_2

    .line 95
    .line 96
    iget v9, v0, Landroid/graphics/Rect;->right:I

    .line 97
    .line 98
    if-ne v9, v2, :cond_2

    .line 99
    .line 100
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 101
    .line 102
    if-ne v0, v3, :cond_2

    .line 103
    .line 104
    iget v0, v8, Landroid/graphics/Rect;->left:I

    .line 105
    .line 106
    if-ne v0, v4, :cond_2

    .line 107
    .line 108
    iget v0, v8, Landroid/graphics/Rect;->top:I

    .line 109
    .line 110
    if-ne v0, v5, :cond_2

    .line 111
    .line 112
    iget v0, v8, Landroid/graphics/Rect;->right:I

    .line 113
    .line 114
    if-ne v0, v6, :cond_2

    .line 115
    .line 116
    iget v0, v8, Landroid/graphics/Rect;->bottom:I

    .line 117
    .line 118
    if-eq v0, v7, :cond_3

    .line 119
    .line 120
    :cond_2
    invoke-virtual/range {v1 .. v7}, Lׅ/aj0;->s(IIIIII)V

    .line 121
    .line 122
    .line 123
    :cond_3
    if-eqz p1, :cond_5

    .line 124
    .line 125
    iget-object v0, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 126
    .line 127
    const/4 v1, 0x0

    .line 128
    invoke-static {v0, v1}, Lׅ/yn1;->B(Lׅ/rt;Z)V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lׅ/ej0;->А:Lׅ/rt;

    .line 132
    .line 133
    iget-object v2, p0, Lׅ/ej0;->B:Lׅ/rt;

    .line 134
    .line 135
    iget-object v2, v2, Lׅ/rt;->х:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v2, Lׅ/d82;

    .line 138
    .line 139
    iget-object v3, v0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v3, Lׅ/d82;

    .line 142
    .line 143
    if-ne v2, v3, :cond_4

    .line 144
    .line 145
    const/4 v1, 0x1

    .line 146
    :cond_4
    invoke-static {v0, v1}, Lׅ/yn1;->B(Lׅ/rt;Z)V

    .line 147
    .line 148
    .line 149
    :cond_5
    if-nez p1, :cond_7

    .line 150
    .line 151
    if-eqz p2, :cond_6

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_6
    return-void

    .line 155
    :cond_7
    :goto_0
    invoke-virtual {p0, p1, p2}, Lׅ/ej0;->р(ZZ)V

    .line 156
    .line 157
    .line 158
    return-void
.end method
