.class public final Lׅ/k51;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/auris/widget/StateBus;
.implements Lcom/auris/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lcom/auris/widget/MsgBus;

.field public final B:Lcom/auris/audioplayer/Application;

.field public C:Lׅ/cv0;

.field public H:I

.field public K:Ljava/lang/String;

.field public O:Ljava/nio/ByteBuffer;

.field public P:I

.field public final X:Lcom/auris/widget/MsgBus;

.field public a:I

.field public b:J

.field public c:I

.field public d:Z

.field public e:I

.field public f:I

.field public g:Ljava/lang/String;

.field public final h:Lׅ/kt0;

.field public i:Lׅ/q01;

.field public j:Lׅ/q01;

.field public k:Lׅ/q01;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:I

.field public o:Lׅ/s01;

.field public p:Z

.field public q:Lׅ/t01;

.field public x:I

.field public y:Lׅ/z22;

.field public О:Z

.field public Р:I

.field public С:I

.field public о:Lׅ/p41;

.field public р:I

.field public с:J


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/Application;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/sy0;->В:Ljava/nio/ByteBuffer;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/k51;->O:Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    sget-object v0, Lׅ/p41;->О:Lׅ/p41;

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 11
    .line 12
    sget-object v0, Lׅ/s01;->А:Lׅ/s01;

    .line 13
    .line 14
    iput-object v0, p0, Lׅ/k51;->o:Lׅ/s01;

    .line 15
    .line 16
    const-string v0, ""

    .line 17
    .line 18
    iput-object v0, p0, Lׅ/k51;->l:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v0, p0, Lׅ/k51;->m:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p1, p0, Lׅ/k51;->B:Lcom/auris/audioplayer/Application;

    .line 23
    .line 24
    new-instance v0, Lׅ/kt0;

    .line 25
    .line 26
    invoke-direct {v0, p1}, Lׅ/kt0;-><init>(Lcom/auris/audioplayer/Application;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lׅ/k51;->h:Lׅ/kt0;

    .line 30
    .line 31
    const v0, 0x7f0d0033

    .line 32
    .line 33
    .line 34
    invoke-static {p1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lׅ/k51;->A:Lcom/auris/widget/MsgBus;

    .line 39
    .line 40
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 41
    .line 42
    .line 43
    const v0, 0x7f0d0034

    .line 44
    .line 45
    .line 46
    invoke-static {p1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lׅ/k51;->X:Lcom/auris/widget/MsgBus;

    .line 51
    .line 52
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 53
    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public final B()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/t01;->X:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/t01;->X:Ljava/lang/String;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lׅ/k51;->В()Lׅ/q01;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, v0, Lׅ/q01;->B:Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    return-object v0
.end method

.method public final getBooleanState(I)Z
    .locals 5

    .line 1
    const v0, 0x7f0d00a0

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, Lׅ/k51;->p:Z

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    const v0, 0x7f0d00a1

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget-boolean p1, p0, Lׅ/k51;->О:Z

    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    const v0, 0x7f0d03d4

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x1

    .line 22
    if-ne p1, v0, :cond_2

    .line 23
    .line 24
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 25
    .line 26
    sget-object v0, Lׅ/p41;->О:Lׅ/p41;

    .line 27
    .line 28
    if-eq p1, v0, :cond_11

    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_2
    const v0, 0x7f0d0710

    .line 33
    .line 34
    .line 35
    if-ne p1, v0, :cond_4

    .line 36
    .line 37
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 38
    .line 39
    if-eqz p1, :cond_11

    .line 40
    .line 41
    iget v0, p1, Lׅ/z22;->d:I

    .line 42
    .line 43
    sget-object v3, Lׅ/l50;->Р:Lׅ/cc0;

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, Lׅ/cc0;->А(I)Lׅ/l50;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    iget-boolean v0, v0, Lׅ/l50;->x:Z

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    const/4 v0, 0x0

    .line 58
    :goto_0
    if-eqz v0, :cond_11

    .line 59
    .line 60
    iget-object p1, p1, Lׅ/z22;->у:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p1}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_11

    .line 67
    .line 68
    goto/16 :goto_1

    .line 69
    .line 70
    :cond_4
    const v0, 0x7f0d070c

    .line 71
    .line 72
    .line 73
    if-ne p1, v0, :cond_5

    .line 74
    .line 75
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 76
    .line 77
    if-eqz p1, :cond_11

    .line 78
    .line 79
    iget-boolean p1, p1, Lׅ/z22;->j:Z

    .line 80
    .line 81
    if-eqz p1, :cond_11

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :cond_5
    const v0, 0x7f0d070d

    .line 86
    .line 87
    .line 88
    if-ne p1, v0, :cond_6

    .line 89
    .line 90
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 91
    .line 92
    if-eqz p1, :cond_11

    .line 93
    .line 94
    iget p1, p1, Lׅ/z22;->d:I

    .line 95
    .line 96
    invoke-static {p1}, Lׅ/u31;->g(I)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_11

    .line 101
    .line 102
    goto/16 :goto_1

    .line 103
    .line 104
    :cond_6
    const v0, 0x7f0d00c3

    .line 105
    .line 106
    .line 107
    if-ne p1, v0, :cond_7

    .line 108
    .line 109
    iget p1, p0, Lׅ/k51;->a:I

    .line 110
    .line 111
    if-eqz p1, :cond_11

    .line 112
    .line 113
    goto/16 :goto_1

    .line 114
    .line 115
    :cond_7
    const v0, 0x7f0d04dd

    .line 116
    .line 117
    .line 118
    if-ne p1, v0, :cond_8

    .line 119
    .line 120
    iget-boolean p1, p0, Lׅ/k51;->d:Z

    .line 121
    .line 122
    return p1

    .line 123
    :cond_8
    const v0, 0x7f0d00ac

    .line 124
    .line 125
    .line 126
    if-ne p1, v0, :cond_9

    .line 127
    .line 128
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 129
    .line 130
    if-eqz p1, :cond_11

    .line 131
    .line 132
    iget-boolean p1, p1, Lׅ/z22;->b:Z

    .line 133
    .line 134
    return p1

    .line 135
    :cond_9
    const v0, 0x7f0d00ad

    .line 136
    .line 137
    .line 138
    if-ne p1, v0, :cond_a

    .line 139
    .line 140
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 141
    .line 142
    if-eqz p1, :cond_f

    .line 143
    .line 144
    iget-boolean p1, p1, Lׅ/z22;->b:Z

    .line 145
    .line 146
    xor-int/2addr p1, v2

    .line 147
    return p1

    .line 148
    :cond_a
    const v0, 0x7f0d07b1

    .line 149
    .line 150
    .line 151
    if-ne p1, v0, :cond_b

    .line 152
    .line 153
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 154
    .line 155
    if-eqz p1, :cond_11

    .line 156
    .line 157
    invoke-virtual {p1}, Lׅ/z22;->O()Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_11

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_b
    const v0, 0x7f0d03d7

    .line 165
    .line 166
    .line 167
    if-ne p1, v0, :cond_c

    .line 168
    .line 169
    sget-object p1, Lׅ/c40;->b:Lׅ/xu1;

    .line 170
    .line 171
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 172
    .line 173
    if-eqz p1, :cond_11

    .line 174
    .line 175
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 176
    .line 177
    if-eqz p1, :cond_11

    .line 178
    .line 179
    invoke-virtual {p1}, Lׅ/z22;->Н()I

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    sget-object v3, Lׅ/b40;->l1:Lׅ/av1;

    .line 184
    .line 185
    iget v3, v3, Lׅ/qg0;->А:I

    .line 186
    .line 187
    const v4, 0xea60

    .line 188
    .line 189
    .line 190
    mul-int v3, v3, v4

    .line 191
    .line 192
    if-gt v0, v3, :cond_f

    .line 193
    .line 194
    iget-object p1, p1, Lׅ/z22;->Y:Lׅ/tf1;

    .line 195
    .line 196
    instance-of p1, p1, Lׅ/hi1;

    .line 197
    .line 198
    if-eqz p1, :cond_11

    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_c
    const v0, 0x7f0d00bd

    .line 202
    .line 203
    .line 204
    if-ne p1, v0, :cond_d

    .line 205
    .line 206
    invoke-virtual {p0}, Lׅ/k51;->B()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    xor-int/2addr p1, v2

    .line 215
    return p1

    .line 216
    :cond_d
    const v0, 0x7f0d074b

    .line 217
    .line 218
    .line 219
    if-ne p1, v0, :cond_e

    .line 220
    .line 221
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 222
    .line 223
    if-eqz p1, :cond_11

    .line 224
    .line 225
    invoke-virtual {p1}, Lׅ/z22;->р()Z

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    if-eqz p1, :cond_11

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_e
    const v0, 0x7f0d074c

    .line 233
    .line 234
    .line 235
    if-ne p1, v0, :cond_10

    .line 236
    .line 237
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 238
    .line 239
    if-eqz p1, :cond_11

    .line 240
    .line 241
    invoke-virtual {p1}, Lׅ/z22;->о()Z

    .line 242
    .line 243
    .line 244
    move-result p1

    .line 245
    if-eqz p1, :cond_11

    .line 246
    .line 247
    :cond_f
    :goto_1
    return v2

    .line 248
    :cond_10
    const v0, 0x7f0d0783

    .line 249
    .line 250
    .line 251
    if-ne p1, v0, :cond_11

    .line 252
    .line 253
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 254
    .line 255
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 256
    .line 257
    iget-boolean p1, p1, Lׅ/t01;->х:Z

    .line 258
    .line 259
    return p1

    .line 260
    :cond_11
    return v1
.end method

.method public final getFloatState(I)F
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getIntState(I)I
    .locals 3

    .line 1
    const v0, 0x7f0d00a7

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget p1, p0, Lׅ/k51;->x:I

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    const v0, 0x7f0d00a9

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget p1, p0, Lׅ/k51;->Р:I

    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    const v0, 0x7f0d00a8

    .line 18
    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    iget p1, p0, Lׅ/k51;->H:I

    .line 23
    .line 24
    return p1

    .line 25
    :cond_2
    const v0, 0x7f0d00aa

    .line 26
    .line 27
    .line 28
    if-ne p1, v0, :cond_3

    .line 29
    .line 30
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 31
    .line 32
    if-eqz p1, :cond_15

    .line 33
    .line 34
    iget-object v0, p0, Lׅ/k51;->O:Ljava/nio/ByteBuffer;

    .line 35
    .line 36
    const/4 v1, 0x4

    .line 37
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/16 v2, 0x8

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iget v2, p1, Lׅ/z22;->c0:I

    .line 48
    .line 49
    if-ne v0, v2, :cond_15

    .line 50
    .line 51
    iget p1, p1, Lׅ/z22;->f:I

    .line 52
    .line 53
    sub-int/2addr v1, p1

    .line 54
    return v1

    .line 55
    :cond_3
    const v0, 0x7f0d00a3

    .line 56
    .line 57
    .line 58
    if-ne p1, v0, :cond_4

    .line 59
    .line 60
    iget p1, p0, Lׅ/k51;->P:I

    .line 61
    .line 62
    return p1

    .line 63
    :cond_4
    const v0, 0x7f0d00ab

    .line 64
    .line 65
    .line 66
    if-ne p1, v0, :cond_5

    .line 67
    .line 68
    iget p1, p0, Lׅ/k51;->р:I

    .line 69
    .line 70
    return p1

    .line 71
    :cond_5
    const v0, 0x7f0d0700

    .line 72
    .line 73
    .line 74
    if-ne p1, v0, :cond_6

    .line 75
    .line 76
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 77
    .line 78
    if-eqz p1, :cond_2d

    .line 79
    .line 80
    iget p1, p1, Lׅ/z22;->С:I

    .line 81
    .line 82
    return p1

    .line 83
    :cond_6
    const v0, 0x7f0d00ae

    .line 84
    .line 85
    .line 86
    if-ne p1, v0, :cond_7

    .line 87
    .line 88
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 89
    .line 90
    iget p1, p1, Lׅ/p41;->Х:I

    .line 91
    .line 92
    return p1

    .line 93
    :cond_7
    const v0, 0x7f0d0796

    .line 94
    .line 95
    .line 96
    if-ne p1, v0, :cond_8

    .line 97
    .line 98
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 99
    .line 100
    iget p1, p1, Lׅ/p41;->X:I

    .line 101
    .line 102
    return p1

    .line 103
    :cond_8
    const v0, 0x7f0d00b0

    .line 104
    .line 105
    .line 106
    if-ne p1, v0, :cond_9

    .line 107
    .line 108
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 109
    .line 110
    iget p1, p1, Lׅ/p41;->A:I

    .line 111
    .line 112
    return p1

    .line 113
    :cond_9
    const v0, 0x7f0d00b1

    .line 114
    .line 115
    .line 116
    if-ne p1, v0, :cond_a

    .line 117
    .line 118
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 119
    .line 120
    iget p1, p1, Lׅ/p41;->х:I

    .line 121
    .line 122
    return p1

    .line 123
    :cond_a
    const v0, 0x7f0d00b4

    .line 124
    .line 125
    .line 126
    if-ne p1, v0, :cond_b

    .line 127
    .line 128
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 129
    .line 130
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 131
    .line 132
    iget-object p1, p1, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 133
    .line 134
    iget p1, p1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 135
    .line 136
    return p1

    .line 137
    :cond_b
    const v0, 0x7f0d04ff

    .line 138
    .line 139
    .line 140
    if-ne p1, v0, :cond_c

    .line 141
    .line 142
    iget-object p1, p0, Lׅ/k51;->o:Lׅ/s01;

    .line 143
    .line 144
    iget-object p1, p1, Lׅ/s01;->В:Lׅ/v01;

    .line 145
    .line 146
    iget-boolean v0, p1, Lׅ/v01;->B:Z

    .line 147
    .line 148
    if-eqz v0, :cond_2d

    .line 149
    .line 150
    iget p1, p1, Lׅ/v01;->В:I

    .line 151
    .line 152
    return p1

    .line 153
    :cond_c
    const v0, 0x7f0d00b8

    .line 154
    .line 155
    .line 156
    if-ne p1, v0, :cond_d

    .line 157
    .line 158
    iget-object p1, p0, Lׅ/k51;->o:Lׅ/s01;

    .line 159
    .line 160
    iget-object p1, p1, Lׅ/s01;->В:Lׅ/v01;

    .line 161
    .line 162
    iget p1, p1, Lׅ/v01;->В:I

    .line 163
    .line 164
    return p1

    .line 165
    :cond_d
    const v0, 0x7f0d079c

    .line 166
    .line 167
    .line 168
    if-ne p1, v0, :cond_e

    .line 169
    .line 170
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 171
    .line 172
    iget p1, p1, Lׅ/p41;->x:I

    .line 173
    .line 174
    return p1

    .line 175
    :cond_e
    const v0, 0x7f0d079a

    .line 176
    .line 177
    .line 178
    if-ne p1, v0, :cond_f

    .line 179
    .line 180
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 181
    .line 182
    iget p1, p1, Lׅ/p41;->y:I

    .line 183
    .line 184
    invoke-static {p1}, Lׅ/cy0;->р(I)I

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    return p1

    .line 189
    :cond_f
    const v0, 0x7f0d079b

    .line 190
    .line 191
    .line 192
    if-ne p1, v0, :cond_10

    .line 193
    .line 194
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 195
    .line 196
    iget p1, p1, Lׅ/p41;->y:I

    .line 197
    .line 198
    return p1

    .line 199
    :cond_10
    const v0, 0x7f0d0786

    .line 200
    .line 201
    .line 202
    if-ne p1, v0, :cond_11

    .line 203
    .line 204
    invoke-virtual {p0}, Lׅ/k51;->В()Lׅ/q01;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    if-eqz p1, :cond_2d

    .line 209
    .line 210
    iget p1, p1, Lׅ/q01;->Х:I

    .line 211
    .line 212
    return p1

    .line 213
    :cond_11
    const v0, 0x7f0d00b3

    .line 214
    .line 215
    .line 216
    if-ne p1, v0, :cond_12

    .line 217
    .line 218
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 219
    .line 220
    iget p1, p1, Lׅ/p41;->y:I

    .line 221
    .line 222
    return p1

    .line 223
    :cond_12
    const v0, 0x7f0d04fe

    .line 224
    .line 225
    .line 226
    if-ne p1, v0, :cond_13

    .line 227
    .line 228
    iget-object p1, p0, Lׅ/k51;->o:Lׅ/s01;

    .line 229
    .line 230
    iget-object p1, p1, Lׅ/s01;->В:Lׅ/v01;

    .line 231
    .line 232
    iget-boolean v0, p1, Lׅ/v01;->A:Z

    .line 233
    .line 234
    if-eqz v0, :cond_15

    .line 235
    .line 236
    iget p1, p1, Lׅ/v01;->А:I

    .line 237
    .line 238
    return p1

    .line 239
    :cond_13
    const v0, 0x7f0d04fd

    .line 240
    .line 241
    .line 242
    if-ne p1, v0, :cond_14

    .line 243
    .line 244
    iget-object p1, p0, Lׅ/k51;->o:Lׅ/s01;

    .line 245
    .line 246
    iget-object p1, p1, Lׅ/s01;->В:Lׅ/v01;

    .line 247
    .line 248
    iget p1, p1, Lׅ/v01;->А:I

    .line 249
    .line 250
    return p1

    .line 251
    :cond_14
    const v0, 0x7f0d0785

    .line 252
    .line 253
    .line 254
    if-ne p1, v0, :cond_18

    .line 255
    .line 256
    invoke-virtual {p0}, Lׅ/k51;->В()Lׅ/q01;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    if-nez p1, :cond_16

    .line 261
    .line 262
    :cond_15
    const/4 p1, -0x1

    .line 263
    return p1

    .line 264
    :cond_16
    iget v0, p1, Lׅ/q01;->X:I

    .line 265
    .line 266
    invoke-static {v0}, Lׅ/cy0;->a(I)Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    if-eqz v1, :cond_17

    .line 271
    .line 272
    return v0

    .line 273
    :cond_17
    iget p1, p1, Lׅ/q01;->x:I

    .line 274
    .line 275
    invoke-static {p1}, Lׅ/cy0;->o(I)I

    .line 276
    .line 277
    .line 278
    move-result p1

    .line 279
    return p1

    .line 280
    :cond_18
    const v0, 0x7f0d00b9

    .line 281
    .line 282
    .line 283
    if-ne p1, v0, :cond_19

    .line 284
    .line 285
    iget-object p1, p0, Lׅ/k51;->o:Lׅ/s01;

    .line 286
    .line 287
    iget p1, p1, Lׅ/s01;->B:I

    .line 288
    .line 289
    return p1

    .line 290
    :cond_19
    const v0, 0x7f0d04fc

    .line 291
    .line 292
    .line 293
    if-ne p1, v0, :cond_1a

    .line 294
    .line 295
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 296
    .line 297
    iget p1, p1, Lׅ/p41;->y:I

    .line 298
    .line 299
    invoke-static {p1}, Lׅ/cy0;->р(I)I

    .line 300
    .line 301
    .line 302
    move-result p1

    .line 303
    return p1

    .line 304
    :cond_1a
    const v0, 0x7f0d00af

    .line 305
    .line 306
    .line 307
    if-ne p1, v0, :cond_1b

    .line 308
    .line 309
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 310
    .line 311
    iget p1, p1, Lׅ/p41;->А:I

    .line 312
    .line 313
    return p1

    .line 314
    :cond_1b
    const v0, 0x7f0d00ba

    .line 315
    .line 316
    .line 317
    if-ne p1, v0, :cond_1c

    .line 318
    .line 319
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 320
    .line 321
    iget p1, p1, Lׅ/p41;->К:I

    .line 322
    .line 323
    return p1

    .line 324
    :cond_1c
    const v0, 0x7f0d06d2

    .line 325
    .line 326
    .line 327
    if-ne p1, v0, :cond_1d

    .line 328
    .line 329
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 330
    .line 331
    iget p1, p1, Lׅ/p41;->K:I

    .line 332
    .line 333
    return p1

    .line 334
    :cond_1d
    const v0, 0x7f0d06d4

    .line 335
    .line 336
    .line 337
    if-ne p1, v0, :cond_1e

    .line 338
    .line 339
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 340
    .line 341
    iget v0, p1, Lׅ/p41;->К:I

    .line 342
    .line 343
    iget v1, p1, Lׅ/p41;->А:I

    .line 344
    .line 345
    add-int/2addr v0, v1

    .line 346
    iget p1, p1, Lׅ/p41;->K:I

    .line 347
    .line 348
    add-int/2addr v0, p1

    .line 349
    return v0

    .line 350
    :cond_1e
    const v0, 0x7f0d00bb

    .line 351
    .line 352
    .line 353
    if-ne p1, v0, :cond_1f

    .line 354
    .line 355
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 356
    .line 357
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 358
    .line 359
    iget p1, p1, Lׅ/t01;->B:I

    .line 360
    .line 361
    return p1

    .line 362
    :cond_1f
    const v0, 0x7f0d0223

    .line 363
    .line 364
    .line 365
    if-ne p1, v0, :cond_20

    .line 366
    .line 367
    iget p1, p0, Lׅ/k51;->С:I

    .line 368
    .line 369
    return p1

    .line 370
    :cond_20
    const v0, 0x7f0d00c6

    .line 371
    .line 372
    .line 373
    if-ne p1, v0, :cond_21

    .line 374
    .line 375
    iget p1, p0, Lׅ/k51;->c:I

    .line 376
    .line 377
    return p1

    .line 378
    :cond_21
    const v0, 0x7f0d00c8

    .line 379
    .line 380
    .line 381
    if-ne p1, v0, :cond_22

    .line 382
    .line 383
    iget-object p1, p0, Lׅ/k51;->C:Lׅ/cv0;

    .line 384
    .line 385
    if-eqz p1, :cond_2d

    .line 386
    .line 387
    iget p1, p1, Lׅ/cv0;->Н:I

    .line 388
    .line 389
    return p1

    .line 390
    :cond_22
    const v0, 0x7f0d00c9

    .line 391
    .line 392
    .line 393
    const/4 v1, 0x2

    .line 394
    if-ne p1, v0, :cond_24

    .line 395
    .line 396
    iget-object p1, p0, Lׅ/k51;->C:Lׅ/cv0;

    .line 397
    .line 398
    if-eqz p1, :cond_23

    .line 399
    .line 400
    iget p1, p1, Lׅ/cv0;->H:I

    .line 401
    .line 402
    return p1

    .line 403
    :cond_23
    return v1

    .line 404
    :cond_24
    const v0, 0x7f0d00a5

    .line 405
    .line 406
    .line 407
    if-ne p1, v0, :cond_2a

    .line 408
    .line 409
    sget-object p1, Lׅ/c40;->C:Lׅ/ti0;

    .line 410
    .line 411
    iget p1, p1, Lׅ/qg0;->А:I

    .line 412
    .line 413
    const v0, 0x7f0d00bf

    .line 414
    .line 415
    .line 416
    if-ne p1, v0, :cond_25

    .line 417
    .line 418
    iget p1, p0, Lׅ/k51;->e:I

    .line 419
    .line 420
    return p1

    .line 421
    :cond_25
    const v0, 0x7f0d00c1

    .line 422
    .line 423
    .line 424
    iget-object v1, p0, Lׅ/k51;->B:Lcom/auris/audioplayer/Application;

    .line 425
    .line 426
    if-ne p1, v0, :cond_26

    .line 427
    .line 428
    const p1, 0x7f0100df

    .line 429
    .line 430
    .line 431
    invoke-static {v1, p1}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 432
    .line 433
    .line 434
    move-result p1

    .line 435
    return p1

    .line 436
    :cond_26
    const v0, 0x7f0d00c0

    .line 437
    .line 438
    .line 439
    if-ne p1, v0, :cond_27

    .line 440
    .line 441
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 442
    .line 443
    if-eqz p1, :cond_2d

    .line 444
    .line 445
    iget p1, p1, Lׅ/z22;->H:I

    .line 446
    .line 447
    return p1

    .line 448
    :cond_27
    const v0, 0x7f0d00c2

    .line 449
    .line 450
    .line 451
    if-ne p1, v0, :cond_28

    .line 452
    .line 453
    const p1, 0x7f010155

    .line 454
    .line 455
    .line 456
    invoke-static {v1, p1}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 457
    .line 458
    .line 459
    move-result p1

    .line 460
    return p1

    .line 461
    :cond_28
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 462
    .line 463
    if-eqz p1, :cond_2d

    .line 464
    .line 465
    iget-object v0, p1, Lׅ/z22;->I:Ljava/lang/String;

    .line 466
    .line 467
    if-nez v0, :cond_2d

    .line 468
    .line 469
    iget-object p1, p1, Lׅ/z22;->e0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 470
    .line 471
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 472
    .line 473
    .line 474
    move-result p1

    .line 475
    and-int/lit16 p1, p1, 0x80

    .line 476
    .line 477
    const-string v0, "drawable"

    .line 478
    .line 479
    if-eqz p1, :cond_29

    .line 480
    .line 481
    const-class p1, Lcom/auris/app/base/BaseApplication;

    .line 482
    .line 483
    invoke-static {v1, p1}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 484
    .line 485
    .line 486
    move-result-object p1

    .line 487
    check-cast p1, Lcom/auris/app/base/BaseApplication;

    .line 488
    .line 489
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object p1

    .line 493
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    const-string v2, "question_circle_12dp"

    .line 498
    .line 499
    invoke-virtual {v1, v2, v0, p1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 500
    .line 501
    .line 502
    move-result p1

    .line 503
    return p1

    .line 504
    :cond_29
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 505
    .line 506
    .line 507
    move-result-object p1

    .line 508
    const-string v1, "progress_small_material"

    .line 509
    .line 510
    const-string v2, "android"

    .line 511
    .line 512
    invoke-virtual {p1, v1, v0, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 513
    .line 514
    .line 515
    move-result p1

    .line 516
    return p1

    .line 517
    :cond_2a
    const v0, 0x7f0d00c3

    .line 518
    .line 519
    .line 520
    if-ne p1, v0, :cond_2b

    .line 521
    .line 522
    iget p1, p0, Lׅ/k51;->a:I

    .line 523
    .line 524
    return p1

    .line 525
    :cond_2b
    const v0, 0x7f0d0423

    .line 526
    .line 527
    .line 528
    if-ne p1, v0, :cond_2c

    .line 529
    .line 530
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 531
    .line 532
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 533
    .line 534
    iget p1, p1, Lׅ/t01;->B:I

    .line 535
    .line 536
    if-ne p1, v1, :cond_2d

    .line 537
    .line 538
    iget p1, p0, Lׅ/k51;->n:I

    .line 539
    .line 540
    return p1

    .line 541
    :cond_2c
    const v0, 0x7f0d06d3

    .line 542
    .line 543
    .line 544
    if-ne p1, v0, :cond_2d

    .line 545
    .line 546
    iget p1, p0, Lׅ/k51;->e:I

    .line 547
    .line 548
    return p1

    .line 549
    :cond_2d
    const/4 p1, 0x0

    .line 550
    return p1
.end method

.method public final getLongState(I)J
    .locals 2

    .line 1
    const v0, 0x7f0d00b2

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 7
    .line 8
    iget-wide v0, p1, Lׅ/p41;->В:J

    .line 9
    .line 10
    return-wide v0

    .line 11
    :cond_0
    const v0, 0x7f0d00c7

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_1

    .line 15
    .line 16
    iget-wide v0, p0, Lׅ/k51;->с:J

    .line 17
    .line 18
    return-wide v0

    .line 19
    :cond_1
    const v0, 0x7f0d00c3

    .line 20
    .line 21
    .line 22
    if-ne p1, v0, :cond_2

    .line 23
    .line 24
    iget-wide v0, p0, Lׅ/k51;->b:J

    .line 25
    .line 26
    return-wide v0

    .line 27
    :cond_2
    const-wide/16 v0, 0x0

    .line 28
    .line 29
    return-wide v0
.end method

.method public final getObjectState(I)Ljava/lang/Object;
    .locals 1

    .line 1
    const v0, 0x7f0d00a2

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    const v0, 0x7f0d00c4

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, Lׅ/k51;->C:Lׅ/cv0;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_1
    const v0, 0x7f0d0315

    .line 18
    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    iget-object p1, p0, Lׅ/k51;->h:Lׅ/kt0;

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_2
    const v0, 0x7f0d038a

    .line 26
    .line 27
    .line 28
    if-ne p1, v0, :cond_3

    .line 29
    .line 30
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 31
    .line 32
    return-object p1

    .line 33
    :cond_3
    const v0, 0x7f0d02d9

    .line 34
    .line 35
    .line 36
    if-ne p1, v0, :cond_4

    .line 37
    .line 38
    invoke-virtual {p0}, Lׅ/k51;->В()Lׅ/q01;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_4
    const v0, 0x7f0d0797

    .line 44
    .line 45
    .line 46
    if-ne p1, v0, :cond_5

    .line 47
    .line 48
    iget-object p1, p0, Lׅ/k51;->q:Lׅ/t01;

    .line 49
    .line 50
    return-object p1

    .line 51
    :cond_5
    const v0, 0x7f0d0795

    .line 52
    .line 53
    .line 54
    if-ne p1, v0, :cond_6

    .line 55
    .line 56
    iget-object p1, p0, Lׅ/k51;->O:Ljava/nio/ByteBuffer;

    .line 57
    .line 58
    return-object p1

    .line 59
    :cond_6
    const/4 p1, 0x0

    .line 60
    return-object p1
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    const v0, 0x7f0d0033

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final getStateMsgBus()Lcom/auris/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/k51;->A:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 7

    .line 1
    const v0, 0x7f0d00b5

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 7
    .line 8
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->name:Ljava/lang/String;

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    const v0, 0x7f0d00b6

    .line 16
    .line 17
    .line 18
    if-ne p1, v0, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 21
    .line 22
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 25
    .line 26
    iget-object p1, p1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    const v0, 0x7f0d00b7

    .line 30
    .line 31
    .line 32
    if-ne p1, v0, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 35
    .line 36
    iget-object p1, p1, Lׅ/p41;->у:Ljava/lang/String;

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_2
    const v0, 0x7f0d00bb

    .line 40
    .line 41
    .line 42
    if-ne p1, v0, :cond_3

    .line 43
    .line 44
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 45
    .line 46
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 47
    .line 48
    iget-object p1, p1, Lׅ/t01;->Х:Ljava/lang/String;

    .line 49
    .line 50
    return-object p1

    .line 51
    :cond_3
    const v0, 0x7f0d00bd

    .line 52
    .line 53
    .line 54
    if-ne p1, v0, :cond_4

    .line 55
    .line 56
    invoke-virtual {p0}, Lׅ/k51;->B()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1

    .line 61
    :cond_4
    const v0, 0x7f0d0782

    .line 62
    .line 63
    .line 64
    if-ne p1, v0, :cond_5

    .line 65
    .line 66
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 67
    .line 68
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 69
    .line 70
    iget-object p1, p1, Lׅ/t01;->x:Ljava/lang/String;

    .line 71
    .line 72
    return-object p1

    .line 73
    :cond_5
    const v0, 0x7f0d0784

    .line 74
    .line 75
    .line 76
    if-ne p1, v0, :cond_6

    .line 77
    .line 78
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 79
    .line 80
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 81
    .line 82
    iget-object p1, p1, Lׅ/t01;->А:Ljava/lang/String;

    .line 83
    .line 84
    return-object p1

    .line 85
    :cond_6
    const v0, 0x7f0d02d9

    .line 86
    .line 87
    .line 88
    if-ne p1, v0, :cond_7

    .line 89
    .line 90
    invoke-virtual {p0}, Lׅ/k51;->В()Lׅ/q01;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_1c

    .line 95
    .line 96
    iget-object p1, p1, Lׅ/q01;->A:Ljava/lang/String;

    .line 97
    .line 98
    return-object p1

    .line 99
    :cond_7
    const v0, 0x7f0d00be

    .line 100
    .line 101
    .line 102
    if-ne p1, v0, :cond_8

    .line 103
    .line 104
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 105
    .line 106
    if-eqz p1, :cond_1c

    .line 107
    .line 108
    iget-object p1, p1, Lׅ/z22;->I:Ljava/lang/String;

    .line 109
    .line 110
    return-object p1

    .line 111
    :cond_8
    const v0, 0x7f0d00c2

    .line 112
    .line 113
    .line 114
    if-ne p1, v0, :cond_9

    .line 115
    .line 116
    iget-object p1, p0, Lׅ/k51;->K:Ljava/lang/String;

    .line 117
    .line 118
    return-object p1

    .line 119
    :cond_9
    const v1, 0x7f0d00a4

    .line 120
    .line 121
    .line 122
    iget-object v2, p0, Lׅ/k51;->B:Lcom/auris/audioplayer/Application;

    .line 123
    .line 124
    const/4 v3, 0x1

    .line 125
    const v4, 0x7f0d00bf

    .line 126
    .line 127
    .line 128
    if-ne p1, v1, :cond_14

    .line 129
    .line 130
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 131
    .line 132
    sget-object v1, Lׅ/c40;->C:Lׅ/ti0;

    .line 133
    .line 134
    iget v1, v1, Lׅ/qg0;->А:I

    .line 135
    .line 136
    if-ne v1, v4, :cond_a

    .line 137
    .line 138
    iget-object p1, p0, Lׅ/k51;->l:Ljava/lang/String;

    .line 139
    .line 140
    return-object p1

    .line 141
    :cond_a
    const v4, 0x7f0d00c1

    .line 142
    .line 143
    .line 144
    if-ne v1, v4, :cond_11

    .line 145
    .line 146
    if-eqz p1, :cond_1c

    .line 147
    .line 148
    iget-object v0, p1, Lׅ/z22;->у:Ljava/lang/String;

    .line 149
    .line 150
    iget p1, p1, Lׅ/z22;->d:I

    .line 151
    .line 152
    invoke-static {p1}, Lׅ/u31;->g(I)Z

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    if-eqz p1, :cond_b

    .line 157
    .line 158
    return-object v0

    .line 159
    :cond_b
    const/4 p1, 0x6

    .line 160
    const/16 v1, 0x2f

    .line 161
    .line 162
    const/4 v2, 0x0

    .line 163
    invoke-static {v0, v1, v2, p1}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-gtz p1, :cond_c

    .line 168
    .line 169
    const-string p1, "/"

    .line 170
    .line 171
    return-object p1

    .line 172
    :cond_c
    add-int/lit8 v4, p1, -0x1

    .line 173
    .line 174
    const/4 v5, 0x4

    .line 175
    invoke-static {v0, v1, v4, v5}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    const/4 v6, -0x1

    .line 180
    if-ne v4, v6, :cond_d

    .line 181
    .line 182
    invoke-virtual {v0, v2, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    return-object p1

    .line 187
    :cond_d
    if-nez v4, :cond_e

    .line 188
    .line 189
    invoke-virtual {v0, v3, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    return-object p1

    .line 194
    :cond_e
    sub-int/2addr v4, v3

    .line 195
    invoke-static {v0, v1, v4, v5}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-ne v1, v6, :cond_f

    .line 200
    .line 201
    invoke-virtual {v0, v2, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    return-object p1

    .line 206
    :cond_f
    if-nez v1, :cond_10

    .line 207
    .line 208
    invoke-virtual {v0, v3, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    return-object p1

    .line 213
    :cond_10
    add-int/2addr v1, v3

    .line 214
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    return-object p1

    .line 219
    :cond_11
    const v3, 0x7f0d00c0

    .line 220
    .line 221
    .line 222
    if-ne v1, v3, :cond_12

    .line 223
    .line 224
    if-eqz p1, :cond_1c

    .line 225
    .line 226
    new-instance v0, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 229
    .line 230
    .line 231
    iget-object v1, p1, Lׅ/z22;->Н:Ljava/lang/String;

    .line 232
    .line 233
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const-string v1, " - "

    .line 237
    .line 238
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {p1}, Lׅ/z22;->Х()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    return-object p1

    .line 253
    :cond_12
    if-ne v1, v0, :cond_13

    .line 254
    .line 255
    iget-object p1, p0, Lׅ/k51;->K:Ljava/lang/String;

    .line 256
    .line 257
    return-object p1

    .line 258
    :cond_13
    if-eqz p1, :cond_1c

    .line 259
    .line 260
    const v0, 0x7f08017e

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    invoke-virtual {p1, v0}, Lׅ/z22;->H(Ljava/lang/String;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    return-object p1

    .line 272
    :cond_14
    const v0, 0x7f0d070a

    .line 273
    .line 274
    .line 275
    if-ne p1, v0, :cond_15

    .line 276
    .line 277
    iget-object p1, p0, Lׅ/k51;->m:Ljava/lang/String;

    .line 278
    .line 279
    return-object p1

    .line 280
    :cond_15
    const v0, 0x7f0d0152

    .line 281
    .line 282
    .line 283
    if-ne p1, v0, :cond_17

    .line 284
    .line 285
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 286
    .line 287
    if-eqz p1, :cond_16

    .line 288
    .line 289
    invoke-virtual {p1}, Lׅ/z22;->Х()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    return-object p1

    .line 294
    :cond_16
    const-string p1, "- / -"

    .line 295
    .line 296
    return-object p1

    .line 297
    :cond_17
    const v0, 0x7f0d00a6

    .line 298
    .line 299
    .line 300
    if-ne p1, v0, :cond_1b

    .line 301
    .line 302
    iget-object p1, p0, Lׅ/k51;->y:Lׅ/z22;

    .line 303
    .line 304
    if-eqz p1, :cond_1c

    .line 305
    .line 306
    iget-object v0, p1, Lׅ/z22;->Y:Lׅ/tf1;

    .line 307
    .line 308
    instance-of v0, v0, Lׅ/ui1;

    .line 309
    .line 310
    if-eqz v0, :cond_18

    .line 311
    .line 312
    new-instance v0, Ljava/lang/StringBuilder;

    .line 313
    .line 314
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 315
    .line 316
    .line 317
    iget p1, p1, Lׅ/z22;->y:I

    .line 318
    .line 319
    add-int/2addr p1, v3

    .line 320
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    const-string p1, " / "

    .line 324
    .line 325
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    iget p1, p0, Lׅ/k51;->f:I

    .line 329
    .line 330
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    return-object p1

    .line 338
    :cond_18
    iget-object p1, p0, Lׅ/k51;->g:Ljava/lang/String;

    .line 339
    .line 340
    if-nez p1, :cond_1a

    .line 341
    .line 342
    const p1, 0x7f080005

    .line 343
    .line 344
    .line 345
    invoke-virtual {v2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    if-eqz p1, :cond_19

    .line 350
    .line 351
    goto :goto_0

    .line 352
    :cond_19
    const-string p1, ""

    .line 353
    .line 354
    :goto_0
    iput-object p1, p0, Lׅ/k51;->g:Ljava/lang/String;

    .line 355
    .line 356
    :cond_1a
    iget-object p1, p0, Lׅ/k51;->g:Ljava/lang/String;

    .line 357
    .line 358
    return-object p1

    .line 359
    :cond_1b
    if-ne p1, v4, :cond_1c

    .line 360
    .line 361
    iget-object p1, p0, Lׅ/k51;->l:Ljava/lang/String;

    .line 362
    .line 363
    return-object p1

    .line 364
    :cond_1c
    const/4 p1, 0x0

    .line 365
    return-object p1
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 7

    .line 1
    const p1, 0x7f0d00e3

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_4

    .line 5
    .line 6
    sget-object p1, Lׅ/c40;->C:Lׅ/ti0;

    .line 7
    .line 8
    iget p2, p1, Lׅ/qg0;->А:I

    .line 9
    .line 10
    const p3, 0x7f0d00c0

    .line 11
    .line 12
    .line 13
    const p4, 0x7f0d00bf

    .line 14
    .line 15
    .line 16
    if-ne p2, p4, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1, p3}, Lׅ/qg0;->у(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const p5, 0x7f0d00c1

    .line 23
    .line 24
    .line 25
    if-ne p2, p3, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, p5}, Lׅ/qg0;->у(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const p3, 0x7f0d00c2

    .line 32
    .line 33
    .line 34
    if-ne p2, p5, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1, p3}, Lׅ/qg0;->у(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    if-ne p2, p3, :cond_3

    .line 41
    .line 42
    const p2, 0x7f0d00be

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2}, Lׅ/qg0;->у(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-virtual {p1, p4}, Lׅ/qg0;->у(I)V

    .line 50
    .line 51
    .line 52
    :goto_0
    const/4 v4, 0x0

    .line 53
    const/4 v5, 0x0

    .line 54
    iget-object v0, p0, Lׅ/k51;->A:Lcom/auris/widget/MsgBus;

    .line 55
    .line 56
    const v2, 0x7f0d009d

    .line 57
    .line 58
    .line 59
    const/4 v3, 0x0

    .line 60
    move-object v1, p0

    .line 61
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_4
    move-object v1, p0

    .line 66
    const p1, 0x7f0d008e

    .line 67
    .line 68
    .line 69
    const/4 v0, 0x1

    .line 70
    if-ne p2, p1, :cond_5

    .line 71
    .line 72
    iput-boolean v0, v1, Lׅ/k51;->p:Z

    .line 73
    .line 74
    return-void

    .line 75
    :cond_5
    const p1, 0x7f0d0090

    .line 76
    .line 77
    .line 78
    if-ne p2, p1, :cond_6

    .line 79
    .line 80
    iput-boolean v0, v1, Lׅ/k51;->О:Z

    .line 81
    .line 82
    return-void

    .line 83
    :cond_6
    const p1, 0x7f0d0091

    .line 84
    .line 85
    .line 86
    const-wide/16 v2, 0x0

    .line 87
    .line 88
    const/4 v4, 0x0

    .line 89
    if-ne p2, p1, :cond_7

    .line 90
    .line 91
    iput-wide v2, v1, Lׅ/k51;->с:J

    .line 92
    .line 93
    iput-boolean v4, v1, Lׅ/k51;->О:Z

    .line 94
    .line 95
    iput-boolean v4, v1, Lׅ/k51;->p:Z

    .line 96
    .line 97
    sget-object p1, Lׅ/p41;->О:Lׅ/p41;

    .line 98
    .line 99
    iput-object p1, v1, Lׅ/k51;->о:Lׅ/p41;

    .line 100
    .line 101
    return-void

    .line 102
    :cond_7
    const p1, 0x7f0d0092

    .line 103
    .line 104
    .line 105
    iget-object v5, v1, Lׅ/k51;->B:Lcom/auris/audioplayer/Application;

    .line 106
    .line 107
    if-ne p2, p1, :cond_9

    .line 108
    .line 109
    instance-of p1, p5, Lׅ/q41;

    .line 110
    .line 111
    if-eqz p1, :cond_2a

    .line 112
    .line 113
    check-cast p5, Lׅ/q41;

    .line 114
    .line 115
    iget-object p1, p5, Lׅ/q41;->В:Ljava/nio/ByteBuffer;

    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    const/16 p3, 0x10

    .line 122
    .line 123
    if-lt p2, p3, :cond_8

    .line 124
    .line 125
    iput-object p1, v1, Lׅ/k51;->O:Ljava/nio/ByteBuffer;

    .line 126
    .line 127
    :cond_8
    iget-object p1, p5, Lׅ/q41;->B:Lׅ/p41;

    .line 128
    .line 129
    iput-object p1, v1, Lׅ/k51;->о:Lׅ/p41;

    .line 130
    .line 131
    iget-object p2, p5, Lׅ/q41;->А:Lׅ/s01;

    .line 132
    .line 133
    iput-object p2, v1, Lׅ/k51;->o:Lׅ/s01;

    .line 134
    .line 135
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 136
    .line 137
    iget p1, p1, Lׅ/t01;->B:I

    .line 138
    .line 139
    invoke-static {v5, p1}, Lׅ/i21;->К(Landroid/content/Context;I)I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    iput p1, v1, Lׅ/k51;->e:I

    .line 144
    .line 145
    iget-object p1, v1, Lׅ/k51;->о:Lׅ/p41;

    .line 146
    .line 147
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 148
    .line 149
    iget p1, p1, Lׅ/t01;->B:I

    .line 150
    .line 151
    invoke-virtual {p0, p1}, Lׅ/k51;->А(I)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_9
    const p1, 0x7f0d0093

    .line 156
    .line 157
    .line 158
    if-ne p2, p1, :cond_a

    .line 159
    .line 160
    iput-wide v2, v1, Lׅ/k51;->с:J

    .line 161
    .line 162
    sget-object p1, Lׅ/sy0;->В:Ljava/nio/ByteBuffer;

    .line 163
    .line 164
    iput-object p1, v1, Lׅ/k51;->O:Ljava/nio/ByteBuffer;

    .line 165
    .line 166
    return-void

    .line 167
    :cond_a
    const p1, 0x7f0d0683

    .line 168
    .line 169
    .line 170
    const/4 v6, 0x0

    .line 171
    if-ne p2, p1, :cond_c

    .line 172
    .line 173
    instance-of p1, p5, Lׅ/t01;

    .line 174
    .line 175
    if-eqz p1, :cond_b

    .line 176
    .line 177
    move-object v6, p5

    .line 178
    check-cast v6, Lׅ/t01;

    .line 179
    .line 180
    :cond_b
    iput-object v6, v1, Lׅ/k51;->q:Lׅ/t01;

    .line 181
    .line 182
    return-void

    .line 183
    :cond_c
    const p1, 0x7f0d0097

    .line 184
    .line 185
    .line 186
    if-ne p2, p1, :cond_d

    .line 187
    .line 188
    iput p3, v1, Lׅ/k51;->x:I

    .line 189
    .line 190
    return-void

    .line 191
    :cond_d
    const p1, 0x7f0d0098

    .line 192
    .line 193
    .line 194
    if-ne p2, p1, :cond_e

    .line 195
    .line 196
    iput p3, v1, Lׅ/k51;->x:I

    .line 197
    .line 198
    return-void

    .line 199
    :cond_e
    const p1, 0x7f0d0096

    .line 200
    .line 201
    .line 202
    if-ne p2, p1, :cond_f

    .line 203
    .line 204
    instance-of p1, p5, Lׅ/z22;

    .line 205
    .line 206
    if-eqz p1, :cond_2a

    .line 207
    .line 208
    check-cast p5, Lׅ/z22;

    .line 209
    .line 210
    iput-object p5, v1, Lׅ/k51;->y:Lׅ/z22;

    .line 211
    .line 212
    iget-object p1, p5, Lׅ/z22;->c:Ljava/lang/String;

    .line 213
    .line 214
    iput-object p1, v1, Lׅ/k51;->K:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {p5}, Lׅ/z22;->Н()I

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    iput p1, v1, Lׅ/k51;->P:I

    .line 221
    .line 222
    iget p1, p5, Lׅ/z22;->X:I

    .line 223
    .line 224
    iput p1, v1, Lׅ/k51;->р:I

    .line 225
    .line 226
    return-void

    .line 227
    :cond_f
    const p1, 0x7f0d009a

    .line 228
    .line 229
    .line 230
    if-ne p2, p1, :cond_10

    .line 231
    .line 232
    iput p3, v1, Lׅ/k51;->Р:I

    .line 233
    .line 234
    instance-of p1, p5, Ljava/lang/String;

    .line 235
    .line 236
    if-eqz p1, :cond_2a

    .line 237
    .line 238
    check-cast p5, Ljava/lang/String;

    .line 239
    .line 240
    iput-object p5, v1, Lׅ/k51;->K:Ljava/lang/String;

    .line 241
    .line 242
    return-void

    .line 243
    :cond_10
    const p1, 0x7f0d009b

    .line 244
    .line 245
    .line 246
    if-ne p2, p1, :cond_11

    .line 247
    .line 248
    iput p3, v1, Lׅ/k51;->H:I

    .line 249
    .line 250
    return-void

    .line 251
    :cond_11
    const p1, 0x7f0d0094

    .line 252
    .line 253
    .line 254
    if-ne p2, p1, :cond_12

    .line 255
    .line 256
    int-to-long p1, p3

    .line 257
    int-to-long p3, p4

    .line 258
    const/16 p5, 0x20

    .line 259
    .line 260
    shl-long/2addr p3, p5

    .line 261
    or-long/2addr p1, p3

    .line 262
    iput-wide p1, v1, Lׅ/k51;->с:J

    .line 263
    .line 264
    return-void

    .line 265
    :cond_12
    const p1, 0x7f0d0095

    .line 266
    .line 267
    .line 268
    if-ne p2, p1, :cond_13

    .line 269
    .line 270
    instance-of p1, p5, Lׅ/cv0;

    .line 271
    .line 272
    if-eqz p1, :cond_2a

    .line 273
    .line 274
    check-cast p5, Lׅ/cv0;

    .line 275
    .line 276
    iput-object p5, v1, Lׅ/k51;->C:Lׅ/cv0;

    .line 277
    .line 278
    return-void

    .line 279
    :cond_13
    const p1, 0x7f0d0099

    .line 280
    .line 281
    .line 282
    if-ne p2, p1, :cond_14

    .line 283
    .line 284
    goto/16 :goto_6

    .line 285
    .line 286
    :cond_14
    const p1, 0x7f0d009c

    .line 287
    .line 288
    .line 289
    if-ne p2, p1, :cond_17

    .line 290
    .line 291
    iput p3, v1, Lׅ/k51;->a:I

    .line 292
    .line 293
    if-eqz p5, :cond_15

    .line 294
    .line 295
    check-cast p5, Ljava/lang/Long;

    .line 296
    .line 297
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    .line 298
    .line 299
    .line 300
    move-result-wide v2

    .line 301
    :cond_15
    iput-wide v2, v1, Lׅ/k51;->b:J

    .line 302
    .line 303
    if-ne p4, v0, :cond_16

    .line 304
    .line 305
    goto :goto_1

    .line 306
    :cond_16
    const/4 v0, 0x0

    .line 307
    :goto_1
    iput-boolean v0, v1, Lׅ/k51;->d:Z

    .line 308
    .line 309
    return-void

    .line 310
    :cond_17
    const p1, 0x7f0d00ec

    .line 311
    .line 312
    .line 313
    if-ne p2, p1, :cond_1d

    .line 314
    .line 315
    if-ne p3, v0, :cond_18

    .line 316
    .line 317
    const/4 p1, 0x1

    .line 318
    goto :goto_2

    .line 319
    :cond_18
    const/4 p1, 0x0

    .line 320
    :goto_2
    if-ne p4, v0, :cond_19

    .line 321
    .line 322
    const/4 v4, 0x1

    .line 323
    :cond_19
    if-eqz p1, :cond_1b

    .line 324
    .line 325
    if-eqz v4, :cond_1a

    .line 326
    .line 327
    iget p1, v1, Lׅ/k51;->С:I

    .line 328
    .line 329
    add-int/2addr p1, v0

    .line 330
    iput p1, v1, Lׅ/k51;->С:I

    .line 331
    .line 332
    goto :goto_3

    .line 333
    :cond_1a
    iget p1, v1, Lׅ/k51;->С:I

    .line 334
    .line 335
    if-lez p1, :cond_1b

    .line 336
    .line 337
    sub-int/2addr p1, v0

    .line 338
    iput p1, v1, Lׅ/k51;->С:I

    .line 339
    .line 340
    :cond_1b
    :goto_3
    if-eqz v4, :cond_1c

    .line 341
    .line 342
    iget p1, v1, Lׅ/k51;->c:I

    .line 343
    .line 344
    add-int/2addr p1, v0

    .line 345
    iput p1, v1, Lׅ/k51;->c:I

    .line 346
    .line 347
    return-void

    .line 348
    :cond_1c
    iget p1, v1, Lׅ/k51;->c:I

    .line 349
    .line 350
    if-lez p1, :cond_2a

    .line 351
    .line 352
    sub-int/2addr p1, v0

    .line 353
    iput p1, v1, Lׅ/k51;->c:I

    .line 354
    .line 355
    return-void

    .line 356
    :cond_1d
    const p1, 0x7f0d009f

    .line 357
    .line 358
    .line 359
    if-ne p2, p1, :cond_20

    .line 360
    .line 361
    iput p4, v1, Lׅ/k51;->f:I

    .line 362
    .line 363
    if-nez p4, :cond_1f

    .line 364
    .line 365
    const p1, 0x7f080005

    .line 366
    .line 367
    .line 368
    invoke-virtual {v5, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object p1

    .line 372
    if-eqz p1, :cond_1e

    .line 373
    .line 374
    goto :goto_4

    .line 375
    :cond_1e
    const-string p1, ""

    .line 376
    .line 377
    :goto_4
    iput-object p1, v1, Lׅ/k51;->g:Ljava/lang/String;

    .line 378
    .line 379
    return-void

    .line 380
    :cond_1f
    new-instance p1, Ljava/lang/StringBuilder;

    .line 381
    .line 382
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 383
    .line 384
    .line 385
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    const-string p2, " / "

    .line 389
    .line 390
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object p1

    .line 400
    iput-object p1, v1, Lׅ/k51;->g:Ljava/lang/String;

    .line 401
    .line 402
    return-void

    .line 403
    :cond_20
    const p1, 0x7f0d02c8

    .line 404
    .line 405
    .line 406
    if-ne p2, p1, :cond_28

    .line 407
    .line 408
    instance-of p1, p5, Lׅ/q01;

    .line 409
    .line 410
    const/4 p2, 0x5

    .line 411
    const/4 p4, 0x3

    .line 412
    const/4 v0, 0x2

    .line 413
    if-eqz p1, :cond_24

    .line 414
    .line 415
    check-cast p5, Lׅ/q01;

    .line 416
    .line 417
    if-eq p3, v0, :cond_23

    .line 418
    .line 419
    if-eq p3, p4, :cond_22

    .line 420
    .line 421
    if-eq p3, p2, :cond_21

    .line 422
    .line 423
    goto :goto_5

    .line 424
    :cond_21
    iput-object p5, v1, Lׅ/k51;->j:Lׅ/q01;

    .line 425
    .line 426
    goto :goto_5

    .line 427
    :cond_22
    iput-object p5, v1, Lׅ/k51;->k:Lׅ/q01;

    .line 428
    .line 429
    goto :goto_5

    .line 430
    :cond_23
    iput-object p5, v1, Lׅ/k51;->i:Lׅ/q01;

    .line 431
    .line 432
    goto :goto_5

    .line 433
    :cond_24
    if-eq p3, v0, :cond_27

    .line 434
    .line 435
    if-eq p3, p4, :cond_26

    .line 436
    .line 437
    if-eq p3, p2, :cond_25

    .line 438
    .line 439
    goto :goto_5

    .line 440
    :cond_25
    iput-object v6, v1, Lׅ/k51;->j:Lׅ/q01;

    .line 441
    .line 442
    goto :goto_5

    .line 443
    :cond_26
    iput-object v6, v1, Lׅ/k51;->k:Lׅ/q01;

    .line 444
    .line 445
    goto :goto_5

    .line 446
    :cond_27
    iput-object v6, v1, Lׅ/k51;->i:Lׅ/q01;

    .line 447
    .line 448
    :goto_5
    invoke-virtual {p0, p3}, Lׅ/k51;->А(I)V

    .line 449
    .line 450
    .line 451
    return-void

    .line 452
    :cond_28
    const p1, 0x7f0d04f1

    .line 453
    .line 454
    .line 455
    if-ne p2, p1, :cond_29

    .line 456
    .line 457
    instance-of p1, p5, Lׅ/s01;

    .line 458
    .line 459
    if-eqz p1, :cond_2a

    .line 460
    .line 461
    check-cast p5, Lׅ/s01;

    .line 462
    .line 463
    iput-object p5, v1, Lׅ/k51;->o:Lׅ/s01;

    .line 464
    .line 465
    invoke-virtual {p0, p3}, Lׅ/k51;->А(I)V

    .line 466
    .line 467
    .line 468
    return-void

    .line 469
    :cond_29
    const p1, 0x7f0d0423

    .line 470
    .line 471
    .line 472
    if-ne p2, p1, :cond_2a

    .line 473
    .line 474
    iput p3, v1, Lׅ/k51;->n:I

    .line 475
    .line 476
    :cond_2a
    :goto_6
    return-void
.end method

.method public final А(I)V
    .locals 7

    .line 1
    invoke-static {p1}, Lׅ/su0;->Н(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_16

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 8
    .line 9
    sget-object v1, Lׅ/p41;->О:Lׅ/p41;

    .line 10
    .line 11
    if-eq v0, v1, :cond_16

    .line 12
    .line 13
    iget-object v1, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 14
    .line 15
    iget v1, v1, Lׅ/t01;->B:I

    .line 16
    .line 17
    if-ne p1, v1, :cond_16

    .line 18
    .line 19
    invoke-virtual {p0}, Lׅ/k51;->В()Lׅ/q01;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v1, p0, Lׅ/k51;->o:Lׅ/s01;

    .line 24
    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    iget-object v0, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 31
    .line 32
    iget v3, v0, Lׅ/t01;->B:I

    .line 33
    .line 34
    iget-object v4, v0, Lׅ/t01;->X:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v5, 0x2

    .line 37
    if-eq v3, v5, :cond_0

    .line 38
    .line 39
    const/4 v5, 0x3

    .line 40
    if-eq v3, v5, :cond_0

    .line 41
    .line 42
    const/4 v5, 0x5

    .line 43
    if-ne v3, v5, :cond_2

    .line 44
    .line 45
    :cond_0
    if-eqz v4, :cond_2

    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    :goto_0
    if-eqz p1, :cond_4

    .line 59
    .line 60
    iget-object v3, p1, Lׅ/q01;->B:Ljava/lang/String;

    .line 61
    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-nez v4, :cond_3

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    :goto_1
    iget-object v0, v0, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 76
    .line 77
    iget-object v0, v0, Lcom/auris/audioplayer/plugin/NativePluginInfo;->name:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    :goto_2
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    const/16 v3, 0x1a

    .line 87
    .line 88
    const-string v4, "\u2026"

    .line 89
    .line 90
    if-le v0, v3, :cond_8

    .line 91
    .line 92
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 93
    .line 94
    .line 95
    const/16 v0, 0x19

    .line 96
    .line 97
    const/16 v3, 0x19

    .line 98
    .line 99
    :goto_3
    const/16 v5, 0xd

    .line 100
    .line 101
    if-le v3, v5, :cond_6

    .line 102
    .line 103
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    invoke-static {v5}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    if-nez v6, :cond_5

    .line 112
    .line 113
    invoke-static {v5}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_5

    .line 118
    .line 119
    add-int/lit8 v3, v3, -0x1

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_5
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 123
    .line 124
    .line 125
    add-int/lit8 v3, v3, -0x1

    .line 126
    .line 127
    const/4 v5, 0x1

    .line 128
    goto :goto_4

    .line 129
    :cond_6
    const/4 v5, 0x0

    .line 130
    :goto_4
    if-eqz v5, :cond_7

    .line 131
    .line 132
    :goto_5
    if-ltz v3, :cond_8

    .line 133
    .line 134
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_8

    .line 143
    .line 144
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 145
    .line 146
    .line 147
    add-int/lit8 v3, v3, -0x1

    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_7
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    :cond_8
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-nez v0, :cond_9

    .line 161
    .line 162
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    :cond_9
    const-string v0, "  "

    .line 166
    .line 167
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    if-eqz p1, :cond_b

    .line 171
    .line 172
    iget-object v3, p1, Lׅ/q01;->х:Ljava/lang/String;

    .line 173
    .line 174
    if-eqz v3, :cond_b

    .line 175
    .line 176
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    if-nez v4, :cond_a

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_a
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    :cond_b
    :goto_6
    if-eqz p1, :cond_f

    .line 190
    .line 191
    iget v3, p1, Lׅ/q01;->x:I

    .line 192
    .line 193
    iget v4, p1, Lׅ/q01;->X:I

    .line 194
    .line 195
    invoke-static {v4}, Lׅ/cy0;->a(I)Z

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    if-eqz v5, :cond_c

    .line 200
    .line 201
    invoke-static {v4}, Lׅ/cy0;->р(I)I

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    if-eqz v4, :cond_c

    .line 206
    .line 207
    goto :goto_7

    .line 208
    :cond_c
    move v4, v3

    .line 209
    :goto_7
    if-lez v4, :cond_d

    .line 210
    .line 211
    move v3, v4

    .line 212
    goto :goto_8

    .line 213
    :cond_d
    if-lez v3, :cond_e

    .line 214
    .line 215
    goto :goto_8

    .line 216
    :cond_e
    iget v3, v1, Lׅ/s01;->B:I

    .line 217
    .line 218
    goto :goto_8

    .line 219
    :cond_f
    iget v3, v1, Lׅ/s01;->B:I

    .line 220
    .line 221
    :goto_8
    if-eqz p1, :cond_10

    .line 222
    .line 223
    iget p1, p1, Lׅ/q01;->Х:I

    .line 224
    .line 225
    invoke-static {p1}, Lׅ/u31;->f(I)Z

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    if-eqz v4, :cond_10

    .line 230
    .line 231
    goto :goto_9

    .line 232
    :cond_10
    iget-object p1, v1, Lׅ/s01;->В:Lׅ/v01;

    .line 233
    .line 234
    iget p1, p1, Lׅ/v01;->В:I

    .line 235
    .line 236
    :goto_9
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    const/16 v1, 0x20

    .line 240
    .line 241
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    const v1, 0x7f0800b7

    .line 245
    .line 246
    .line 247
    iget-object v3, p0, Lׅ/k51;->B:Lcom/auris/audioplayer/Application;

    .line 248
    .line 249
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    const v0, 0x7f0802d1

    .line 260
    .line 261
    .line 262
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    const/16 v1, 0x38

    .line 267
    .line 268
    invoke-static {v0, p1, v1}, Lׅ/u31;->p(Ljava/lang/String;II)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    iput-object p1, p0, Lׅ/k51;->l:Ljava/lang/String;

    .line 280
    .line 281
    iget-object p1, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 282
    .line 283
    invoke-virtual {p0}, Lׅ/k51;->В()Lׅ/q01;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    iget-object v1, p0, Lׅ/k51;->o:Lׅ/s01;

    .line 288
    .line 289
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 290
    .line 291
    .line 292
    if-eqz v0, :cond_14

    .line 293
    .line 294
    iget p1, v0, Lׅ/q01;->x:I

    .line 295
    .line 296
    iget v2, v0, Lׅ/q01;->X:I

    .line 297
    .line 298
    invoke-static {v2}, Lׅ/cy0;->a(I)Z

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    if-eqz v3, :cond_11

    .line 303
    .line 304
    invoke-static {v2}, Lׅ/cy0;->р(I)I

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    if-eqz v2, :cond_11

    .line 309
    .line 310
    goto :goto_a

    .line 311
    :cond_11
    move v2, p1

    .line 312
    :goto_a
    if-lez v2, :cond_12

    .line 313
    .line 314
    move p1, v2

    .line 315
    goto :goto_b

    .line 316
    :cond_12
    if-lez p1, :cond_13

    .line 317
    .line 318
    goto :goto_b

    .line 319
    :cond_13
    iget p1, v1, Lׅ/s01;->B:I

    .line 320
    .line 321
    goto :goto_b

    .line 322
    :cond_14
    iget p1, v1, Lׅ/s01;->B:I

    .line 323
    .line 324
    :goto_b
    if-eqz v0, :cond_15

    .line 325
    .line 326
    iget v0, v0, Lׅ/q01;->Х:I

    .line 327
    .line 328
    invoke-static {v0}, Lׅ/u31;->f(I)Z

    .line 329
    .line 330
    .line 331
    move-result v2

    .line 332
    if-eqz v2, :cond_15

    .line 333
    .line 334
    goto :goto_c

    .line 335
    :cond_15
    iget-object v0, v1, Lׅ/s01;->В:Lׅ/v01;

    .line 336
    .line 337
    iget v0, v0, Lׅ/v01;->В:I

    .line 338
    .line 339
    :goto_c
    const/4 v1, 0x0

    .line 340
    const/16 v2, 0x3e

    .line 341
    .line 342
    invoke-static {v1, v0, v2}, Lׅ/u31;->p(Ljava/lang/String;II)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    new-instance v1, Ljava/lang/StringBuilder;

    .line 347
    .line 348
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    const-string p1, "/"

    .line 355
    .line 356
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object p1

    .line 366
    iput-object p1, p0, Lׅ/k51;->m:Ljava/lang/String;

    .line 367
    .line 368
    :cond_16
    return-void
.end method

.method public final В()Lׅ/q01;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/k51;->о:Lׅ/p41;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/p41;->Н:Lׅ/t01;

    .line 4
    .line 5
    iget v0, v0, Lׅ/t01;->B:I

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x5

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    return-object v0

    .line 18
    :cond_0
    iget-object v0, p0, Lׅ/k51;->j:Lׅ/q01;

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_1
    iget-object v0, p0, Lׅ/k51;->k:Lׅ/q01;

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_2
    iget-object v0, p0, Lׅ/k51;->i:Lׅ/q01;

    .line 25
    .line 26
    return-object v0
.end method
