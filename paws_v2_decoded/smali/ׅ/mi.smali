.class public final Lׅ/mi;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/im1;
.implements Lׅ/zw1;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public A:Z

.field public final B:Lcom/maxmpz/widget/base/FastTextView;

.field public C:I

.field public final H:I

.field public K:I

.field public final O:I

.field public final P:Ljava/lang/String;

.field public X:Lcom/maxmpz/widget/MsgBus;

.field public final a:I

.field public b:J

.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:Lׅ/Н;

.field public final o:[I

.field public p:Z

.field public x:Lcom/maxmpz/widget/StateBus;

.field public y:I

.field public О:Z

.field public Р:I

.field public final С:Z

.field public о:Z

.field public final р:[Ljava/lang/CharSequence;

.field public final с:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/maxmpz/widget/base/FastTextView;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/mi;->X:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/mi;->x:Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    iput v0, p0, Lׅ/mi;->O:I

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    new-array v2, v1, [I

    .line 18
    .line 19
    iput-object v2, p0, Lׅ/mi;->o:[I

    .line 20
    .line 21
    const-wide/16 v2, 0x0

    .line 22
    .line 23
    iput-wide v2, p0, Lׅ/mi;->b:J

    .line 24
    .line 25
    new-instance v2, Lׅ/Н;

    .line 26
    .line 27
    const/16 v3, 0xd

    .line 28
    .line 29
    invoke-direct {v2, v3, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput-object v2, p0, Lׅ/mi;->e:Lׅ/Н;

    .line 33
    .line 34
    iput-object p5, p0, Lׅ/mi;->B:Lcom/maxmpz/widget/base/FastTextView;

    .line 35
    .line 36
    sget-object p5, Lׅ/m91;->p:[I

    .line 37
    .line 38
    invoke-virtual {p1, p2, p5, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    const/4 p3, 0x0

    .line 47
    const/4 p4, 0x0

    .line 48
    :goto_0
    if-ge p4, p2, :cond_f

    .line 49
    .line 50
    invoke-virtual {p1, p4}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 51
    .line 52
    .line 53
    move-result p5

    .line 54
    if-eqz p5, :cond_d

    .line 55
    .line 56
    const/4 v2, 0x3

    .line 57
    if-eq p5, v2, :cond_d

    .line 58
    .line 59
    const/4 v4, 0x4

    .line 60
    if-eq p5, v4, :cond_d

    .line 61
    .line 62
    const/4 v4, 0x5

    .line 63
    if-eq p5, v4, :cond_d

    .line 64
    .line 65
    const/4 v4, 0x6

    .line 66
    if-eq p5, v4, :cond_d

    .line 67
    .line 68
    const/4 v4, 0x7

    .line 69
    if-eq p5, v4, :cond_d

    .line 70
    .line 71
    const/16 v4, 0xe

    .line 72
    .line 73
    if-eq p5, v4, :cond_d

    .line 74
    .line 75
    const/16 v4, 0xf

    .line 76
    .line 77
    if-ne p5, v4, :cond_0

    .line 78
    .line 79
    goto/16 :goto_1

    .line 80
    .line 81
    :cond_0
    const/4 v4, 0x2

    .line 82
    if-ne p5, v4, :cond_1

    .line 83
    .line 84
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 85
    .line 86
    .line 87
    move-result p5

    .line 88
    iput p5, p0, Lׅ/mi;->y:I

    .line 89
    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :cond_1
    if-ne p5, v1, :cond_2

    .line 93
    .line 94
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 95
    .line 96
    .line 97
    move-result p5

    .line 98
    iput p5, p0, Lׅ/mi;->K:I

    .line 99
    .line 100
    goto/16 :goto_2

    .line 101
    .line 102
    :cond_2
    const/16 v4, 0x10

    .line 103
    .line 104
    if-ne p5, v4, :cond_3

    .line 105
    .line 106
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 107
    .line 108
    .line 109
    move-result p5

    .line 110
    iput p5, p0, Lׅ/mi;->H:I

    .line 111
    .line 112
    goto/16 :goto_2

    .line 113
    .line 114
    :cond_3
    const/16 v4, 0xa

    .line 115
    .line 116
    if-ne p5, v4, :cond_4

    .line 117
    .line 118
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 119
    .line 120
    .line 121
    move-result p5

    .line 122
    iput p5, p0, Lׅ/mi;->Р:I

    .line 123
    .line 124
    goto/16 :goto_2

    .line 125
    .line 126
    :cond_4
    const/16 v4, 0x9

    .line 127
    .line 128
    const/4 v5, 0x1

    .line 129
    if-ne p5, v4, :cond_6

    .line 130
    .line 131
    invoke-virtual {p1, p5}, Landroid/content/res/TypedArray;->getType(I)I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-ne v4, v2, :cond_5

    .line 136
    .line 137
    invoke-virtual {p1, p5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p5

    .line 141
    iput-object p5, p0, Lׅ/mi;->P:Ljava/lang/String;

    .line 142
    .line 143
    goto/16 :goto_2

    .line 144
    .line 145
    :cond_5
    if-ne v4, v5, :cond_e

    .line 146
    .line 147
    invoke-virtual {p1, p5}, Landroid/content/res/TypedArray;->getTextArray(I)[Ljava/lang/CharSequence;

    .line 148
    .line 149
    .line 150
    move-result-object p5

    .line 151
    iput-object p5, p0, Lׅ/mi;->р:[Ljava/lang/CharSequence;

    .line 152
    .line 153
    goto/16 :goto_2

    .line 154
    .line 155
    :cond_6
    const/16 v2, 0xb

    .line 156
    .line 157
    if-ne p5, v2, :cond_7

    .line 158
    .line 159
    invoke-virtual {p1, p5, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 160
    .line 161
    .line 162
    move-result p5

    .line 163
    iput p5, p0, Lׅ/mi;->O:I

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_7
    if-ne p5, v3, :cond_8

    .line 167
    .line 168
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 169
    .line 170
    .line 171
    move-result p5

    .line 172
    iput-boolean p5, p0, Lׅ/mi;->о:Z

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_8
    const/16 v2, 0xc

    .line 176
    .line 177
    if-ne p5, v2, :cond_9

    .line 178
    .line 179
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 180
    .line 181
    .line 182
    move-result p5

    .line 183
    if-eqz p5, :cond_e

    .line 184
    .line 185
    iput-boolean v5, p0, Lׅ/mi;->С:Z

    .line 186
    .line 187
    iget-object p5, p0, Lׅ/mi;->B:Lcom/maxmpz/widget/base/FastTextView;

    .line 188
    .line 189
    iget-object p5, p5, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 190
    .line 191
    invoke-static {p5}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p5

    .line 195
    iput-object p5, p0, Lׅ/mi;->c:Ljava/lang/String;

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_9
    const/16 v2, 0x11

    .line 199
    .line 200
    if-ne p5, v2, :cond_b

    .line 201
    .line 202
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 203
    .line 204
    .line 205
    move-result p5

    .line 206
    iput p5, p0, Lׅ/mi;->с:I

    .line 207
    .line 208
    if-eq p5, v5, :cond_e

    .line 209
    .line 210
    if-nez p5, :cond_a

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 214
    .line 215
    const-string p2, "bad stateType="

    .line 216
    .line 217
    const-string p3, " mView="

    .line 218
    .line 219
    invoke-static {p5, p2, p3}, Lׅ/hw1;->C(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    iget-object p3, p0, Lׅ/mi;->B:Lcom/maxmpz/widget/base/FastTextView;

    .line 224
    .line 225
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw p1

    .line 236
    :cond_b
    const/16 v2, 0x12

    .line 237
    .line 238
    if-ne p5, v2, :cond_c

    .line 239
    .line 240
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 241
    .line 242
    .line 243
    move-result p5

    .line 244
    iput p5, p0, Lׅ/mi;->a:I

    .line 245
    .line 246
    goto :goto_2

    .line 247
    :cond_c
    if-ne p5, v5, :cond_e

    .line 248
    .line 249
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 250
    .line 251
    .line 252
    move-result p5

    .line 253
    iput p5, p0, Lׅ/mi;->d:I

    .line 254
    .line 255
    goto :goto_2

    .line 256
    :cond_d
    :goto_1
    iget-object v2, p0, Lׅ/mi;->o:[I

    .line 257
    .line 258
    iget v4, p0, Lׅ/mi;->C:I

    .line 259
    .line 260
    add-int/lit8 v5, v4, 0x1

    .line 261
    .line 262
    iput v5, p0, Lׅ/mi;->C:I

    .line 263
    .line 264
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 265
    .line 266
    .line 267
    move-result p5

    .line 268
    aput p5, v2, v4

    .line 269
    .line 270
    :cond_e
    :goto_2
    add-int/lit8 p4, p4, 0x1

    .line 271
    .line 272
    goto/16 :goto_0

    .line 273
    .line 274
    :cond_f
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 275
    .line 276
    .line 277
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/mi;->e:Lׅ/Н;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/mi;->B:Lcom/maxmpz/widget/base/FastTextView;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, Lׅ/mi;->p:Z

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iput-boolean v2, p0, Lׅ/mi;->О:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lׅ/mi;->x:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    iget v3, p0, Lׅ/mi;->K:I

    .line 19
    .line 20
    iget v4, p0, Lׅ/mi;->H:I

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    if-nez v3, :cond_2

    .line 25
    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v2, 0x0

    .line 30
    goto/16 :goto_6

    .line 31
    .line 32
    :cond_2
    :goto_0
    const-string v7, ""

    .line 33
    .line 34
    iget v8, p0, Lׅ/mi;->с:I

    .line 35
    .line 36
    if-ne v8, v2, :cond_4

    .line 37
    .line 38
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v4, :cond_3

    .line 43
    .line 44
    invoke-interface {v0, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    move v10, v9

    .line 49
    move-object v9, v5

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move-object v9, v5

    .line 52
    :goto_1
    const/4 v10, 0x0

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    if-nez v8, :cond_8

    .line 55
    .line 56
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    if-eqz v4, :cond_6

    .line 61
    .line 62
    invoke-interface {v0, v4}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    if-eqz v5, :cond_5

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_5
    move-object v5, v7

    .line 70
    :cond_6
    :goto_2
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    if-eqz v9, :cond_7

    .line 75
    .line 76
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    .line 79
    move-result v9

    .line 80
    if-eqz v9, :cond_7

    .line 81
    .line 82
    iget-boolean v9, p0, Lׅ/mi;->С:Z

    .line 83
    .line 84
    if-eqz v9, :cond_7

    .line 85
    .line 86
    iget-object v3, p0, Lׅ/mi;->c:Ljava/lang/String;

    .line 87
    .line 88
    :cond_7
    move-object v9, v5

    .line 89
    const/4 v10, 0x0

    .line 90
    move-object v5, v3

    .line 91
    const/4 v3, 0x0

    .line 92
    goto :goto_3

    .line 93
    :cond_8
    new-instance v3, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    const-string v9, "BAD type="

    .line 96
    .line 97
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v9, " mView="

    .line 104
    .line 105
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    const-string v9, "BusStatusHelper"

    .line 116
    .line 117
    invoke-static {v9, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-object v9, v5

    .line 121
    const/4 v3, 0x0

    .line 122
    goto :goto_1

    .line 123
    :goto_3
    const/4 v11, 0x2

    .line 124
    iget-object v12, p0, Lׅ/mi;->P:Ljava/lang/String;

    .line 125
    .line 126
    if-ne v8, v2, :cond_c

    .line 127
    .line 128
    if-eqz v12, :cond_a

    .line 129
    .line 130
    if-nez v4, :cond_9

    .line 131
    .line 132
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-static {v3, v12}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    goto :goto_5

    .line 141
    :cond_9
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    new-array v5, v11, [Ljava/lang/Object;

    .line 150
    .line 151
    aput-object v3, v5, v6

    .line 152
    .line 153
    aput-object v4, v5, v2

    .line 154
    .line 155
    invoke-static {v12, v5}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    goto :goto_5

    .line 160
    :cond_a
    iget-object v5, p0, Lׅ/mi;->р:[Ljava/lang/CharSequence;

    .line 161
    .line 162
    if-eqz v5, :cond_e

    .line 163
    .line 164
    if-ltz v3, :cond_e

    .line 165
    .line 166
    array-length v8, v5

    .line 167
    if-ge v3, v8, :cond_e

    .line 168
    .line 169
    aget-object v5, v5, v3

    .line 170
    .line 171
    if-eqz v5, :cond_e

    .line 172
    .line 173
    invoke-interface {v5}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    const/16 v8, 0x25

    .line 178
    .line 179
    invoke-virtual {v5, v8}, Ljava/lang/String;->indexOf(I)I

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    const/4 v9, -0x1

    .line 184
    if-eq v8, v9, :cond_f

    .line 185
    .line 186
    if-nez v4, :cond_b

    .line 187
    .line 188
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    invoke-static {v3, v5}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    :goto_4
    move-object v5, v3

    .line 197
    goto :goto_5

    .line 198
    :cond_b
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    new-array v8, v11, [Ljava/lang/Object;

    .line 207
    .line 208
    aput-object v3, v8, v6

    .line 209
    .line 210
    aput-object v4, v8, v2

    .line 211
    .line 212
    invoke-static {v5, v8}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    goto :goto_4

    .line 217
    :cond_c
    if-nez v8, :cond_e

    .line 218
    .line 219
    if-eqz v12, :cond_f

    .line 220
    .line 221
    if-nez v4, :cond_d

    .line 222
    .line 223
    invoke-static {v5, v12}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    goto :goto_5

    .line 228
    :cond_d
    new-array v3, v11, [Ljava/lang/Object;

    .line 229
    .line 230
    aput-object v5, v3, v6

    .line 231
    .line 232
    aput-object v9, v3, v2

    .line 233
    .line 234
    invoke-static {v12, v3}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    goto :goto_5

    .line 239
    :cond_e
    move-object v5, v7

    .line 240
    :cond_f
    :goto_5
    if-eqz v5, :cond_10

    .line 241
    .line 242
    goto :goto_6

    .line 243
    :cond_10
    move-object v5, v7

    .line 244
    :goto_6
    iget v3, p0, Lׅ/mi;->d:I

    .line 245
    .line 246
    if-eqz v3, :cond_11

    .line 247
    .line 248
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 249
    .line 250
    .line 251
    move-result v3

    .line 252
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    .line 253
    .line 254
    .line 255
    :cond_11
    iget v3, p0, Lׅ/mi;->Р:I

    .line 256
    .line 257
    if-eqz v3, :cond_12

    .line 258
    .line 259
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 260
    .line 261
    .line 262
    move-result v6

    .line 263
    :cond_12
    invoke-virtual {v1}, Landroid/view/View;->isInLayout()Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-nez v0, :cond_13

    .line 268
    .line 269
    invoke-virtual {p0, v5, v6, v2}, Lׅ/mi;->А(Ljava/lang/String;IZ)V

    .line 270
    .line 271
    .line 272
    goto :goto_7

    .line 273
    :cond_13
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 274
    .line 275
    new-instance v1, Lׅ/li;

    .line 276
    .line 277
    invoke-direct {v1, p0, v5, v2, v6}, Lׅ/li;-><init>(Lׅ/mi;Ljava/lang/String;ZI)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0, v1}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 281
    .line 282
    .line 283
    :goto_7
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 284
    .line 285
    .line 286
    move-result-wide v0

    .line 287
    iput-wide v0, p0, Lׅ/mi;->b:J

    .line 288
    .line 289
    return-void
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/mi;->X:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, Lׅ/mi;->X:Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 13
    .line 14
    iput-object v0, p0, Lׅ/mi;->x:Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lׅ/mi;->y:I

    .line 18
    .line 19
    const-wide/16 v0, 0x0

    .line 20
    .line 21
    iput-wide v0, p0, Lׅ/mi;->b:J

    .line 22
    .line 23
    return-void
.end method

.method public final I0(Lׅ/nm1;IZ)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/mi;->O:I

    .line 2
    .line 3
    if-eq p2, p1, :cond_1

    .line 4
    .line 5
    iget-boolean p1, p0, Lׅ/mi;->о:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lׅ/mi;->p:Z

    .line 13
    .line 14
    return-void
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lׅ/mi;->о:Z

    .line 2
    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    iget p4, p0, Lׅ/mi;->O:I

    .line 7
    .line 8
    if-eq p4, p1, :cond_2

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    if-ne p3, p4, :cond_1

    .line 13
    .line 14
    :cond_0
    if-nez p2, :cond_2

    .line 15
    .line 16
    if-ne p3, p4, :cond_2

    .line 17
    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    iput-boolean p1, p0, Lׅ/mi;->p:Z

    .line 20
    .line 21
    iget-boolean p2, p0, Lׅ/mi;->О:Z

    .line 22
    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    iput-boolean p1, p0, Lׅ/mi;->О:Z

    .line 26
    .line 27
    invoke-virtual {p0}, Lׅ/mi;->A()V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public final S(I)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/mi;->y:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/mi;->B:Lcom/maxmpz/widget/base/FastTextView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lׅ/mi;->B()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput p1, p0, Lׅ/mi;->y:I

    .line 17
    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    const/4 v1, -0x1

    .line 21
    if-eq p1, v1, :cond_2

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lׅ/mi;->В()V

    .line 26
    .line 27
    .line 28
    iget-boolean p1, p0, Lׅ/mi;->A:Z

    .line 29
    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    :cond_1
    invoke-virtual {p0}, Lׅ/mi;->A()V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/mi;->y:I

    .line 2
    .line 3
    return v0
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/mi;->C:I

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    :goto_0
    if-ge p3, p1, :cond_3

    .line 5
    .line 6
    iget-object p4, p0, Lׅ/mi;->o:[I

    .line 7
    .line 8
    aget p4, p4, p3

    .line 9
    .line 10
    if-ne p2, p4, :cond_2

    .line 11
    .line 12
    iget p1, p0, Lׅ/mi;->a:I

    .line 13
    .line 14
    if-lez p1, :cond_1

    .line 15
    .line 16
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide p2

    .line 20
    iget-wide p4, p0, Lׅ/mi;->b:J

    .line 21
    .line 22
    sub-long/2addr p2, p4

    .line 23
    int-to-long p4, p1

    .line 24
    cmp-long p1, p2, p4

    .line 25
    .line 26
    if-ltz p1, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget-object p1, p0, Lׅ/mi;->B:Lcom/maxmpz/widget/base/FastTextView;

    .line 30
    .line 31
    iget-object p2, p0, Lׅ/mi;->e:Lׅ/Н;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2, p4, p5}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    :goto_1
    invoke-virtual {p0}, Lׅ/mi;->A()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    add-int/lit8 p3, p3, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    return-void
.end method

.method public final А(Ljava/lang/String;IZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/mi;->B:Lcom/maxmpz/widget/base/FastTextView;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {v0, p2}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception v1

    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v3, "FAIL iconRes=0x"

    .line 11
    .line 12
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    const-string v2, "BusStatusHelper"

    .line 27
    .line 28
    invoke-static {v2, p2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 29
    .line 30
    .line 31
    :goto_0
    if-eqz p3, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/mi;->X:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/mi;->B()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/mi;->B:Lcom/maxmpz/widget/base/FastTextView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget v1, p0, Lׅ/mi;->y:I

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lׅ/mi;->x:Lcom/maxmpz/widget/StateBus;

    .line 23
    .line 24
    iget v1, p0, Lׅ/mi;->C:I

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lׅ/mi;->X:Lcom/maxmpz/widget/MsgBus;

    .line 33
    .line 34
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method
