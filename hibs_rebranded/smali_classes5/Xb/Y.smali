.class public abstract LXb/Y;
.super LXb/y;
.source "SourceFile"

# interfaces
.implements Ljava/util/Enumeration;


# static fields
.field public static final Xa:I

.field public static final Ya:I = 0x3d

.field public static final Za:I = 0x33

.field public static final ab:I = 0x1

.field public static final bb:I = 0x2

.field public static final cb:I = 0x2

.field public static final db:I = 0xffff

.field public static final eb:B = 0x1t

.field public static final fb:B = 0x2t

.field public static final gb:B = 0x3t

.field public static final hb:B = 0x5t

.field public static final ib:B = 0x10t

.field public static final jb:B = 0x8t

.field public static final kb:I = 0x0

.field public static final lb:I = 0x68

.field public static final mb:I = 0xd7

.field public static final nb:B = 0x23t

.field public static final ob:B = 0x53t

.field public static final pb:B = 0x54t

.field public static final qb:B = 0x26t


# instance fields
.field public C2:I

.field public I2:I

.field public I4:I

.field public R4:I

.field public R8:B

.field public Sa:I

.field public Ta:B

.field public Ua:Ljava/lang/String;

.field public V1:I

.field public V2:I

.field public V3:I

.field public Va:I

.field public Wa:[B

.field public b2:I

.field public b4:I

.field public ba:I

.field public g2:I

.field public h2:I

.field public h3:I

.field public h4:I

.field public h5:I

.field public h6:I

.field public p2:Z

.field public q2:Z

.field public q3:I

.field public x2:I

.field public y2:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "jcifs.smb.client.transaction_buf_size"

    .line 2
    .line 3
    const v1, 0xffff

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    add-int/lit16 v0, v0, -0x200

    .line 11
    .line 12
    sput v0, LXb/Y;->Xa:I

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, LXb/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LXb/Y;->V1:I

    .line 6
    .line 7
    iput v0, p0, LXb/Y;->g2:I

    .line 8
    .line 9
    iput v0, p0, LXb/Y;->h2:I

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, LXb/Y;->p2:Z

    .line 13
    .line 14
    iput-boolean v1, p0, LXb/Y;->q2:Z

    .line 15
    .line 16
    sget v2, LXb/Y;->Xa:I

    .line 17
    .line 18
    iput v2, p0, LXb/Y;->h6:I

    .line 19
    .line 20
    iput v0, p0, LXb/Y;->ba:I

    .line 21
    .line 22
    iput v1, p0, LXb/Y;->Sa:I

    .line 23
    .line 24
    const-string v0, ""

    .line 25
    .line 26
    iput-object v0, p0, LXb/Y;->Ua:Ljava/lang/String;

    .line 27
    .line 28
    const/16 v0, 0x400

    .line 29
    .line 30
    iput v0, p0, LXb/Y;->h5:I

    .line 31
    .line 32
    const/16 v0, 0x3d

    .line 33
    .line 34
    iput v0, p0, LXb/Y;->C2:I

    .line 35
    .line 36
    const/16 v0, 0x33

    .line 37
    .line 38
    iput v0, p0, LXb/Y;->I2:I

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public abstract D([BII)I
.end method

.method public abstract E([BII)I
.end method

.method public abstract F([BII)I
.end method

.method public G(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LXb/Y;->r()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract H([BI)I
.end method

.method public abstract I([BI)I
.end method

.method public abstract J([BI)I
.end method

.method public d([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public hasMoreElements()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LXb/Y;->p2:Z

    .line 2
    .line 3
    return v0
.end method

.method public k([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public nextElement()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-boolean v0, p0, LXb/Y;->q2:Z

    .line 2
    .line 3
    const/16 v1, -0x60

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    iput-boolean v2, p0, LXb/Y;->q2:Z

    .line 9
    .line 10
    iget v0, p0, LXb/Y;->C2:I

    .line 11
    .line 12
    iget v3, p0, LXb/Y;->Sa:I

    .line 13
    .line 14
    mul-int/lit8 v3, v3, 0x2

    .line 15
    .line 16
    add-int/2addr v0, v3

    .line 17
    add-int/lit8 v3, v0, 0x2

    .line 18
    .line 19
    iput v3, p0, LXb/Y;->h3:I

    .line 20
    .line 21
    iget-byte v3, p0, LXb/y;->c:B

    .line 22
    .line 23
    if-eq v3, v1, :cond_0

    .line 24
    .line 25
    const/16 v0, 0x25

    .line 26
    .line 27
    if-ne v3, v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, LXb/y;->c()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    iget v0, p0, LXb/Y;->h3:I

    .line 36
    .line 37
    iget-object v1, p0, LXb/Y;->Ua:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0, v1, v0}, LXb/y;->s(Ljava/lang/String;I)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    add-int/2addr v0, v1

    .line 44
    iput v0, p0, LXb/Y;->h3:I

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    if-ne v3, v1, :cond_1

    .line 48
    .line 49
    add-int/lit8 v0, v0, 0x4

    .line 50
    .line 51
    iput v0, p0, LXb/Y;->h3:I

    .line 52
    .line 53
    :cond_1
    :goto_0
    iget v0, p0, LXb/Y;->h3:I

    .line 54
    .line 55
    rem-int/lit8 v1, v0, 0x2

    .line 56
    .line 57
    iput v1, p0, LXb/Y;->g2:I

    .line 58
    .line 59
    if-nez v1, :cond_2

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    rsub-int/lit8 v1, v1, 0x2

    .line 64
    .line 65
    :goto_1
    iput v1, p0, LXb/Y;->g2:I

    .line 66
    .line 67
    add-int/2addr v0, v1

    .line 68
    iput v0, p0, LXb/Y;->h3:I

    .line 69
    .line 70
    iget-object v0, p0, LXb/Y;->Wa:[B

    .line 71
    .line 72
    iget v1, p0, LXb/Y;->x2:I

    .line 73
    .line 74
    invoke-virtual {p0, v0, v1}, LXb/Y;->I([BI)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput v0, p0, LXb/Y;->I4:I

    .line 79
    .line 80
    iput v0, p0, LXb/Y;->y2:I

    .line 81
    .line 82
    iget v1, p0, LXb/Y;->Va:I

    .line 83
    .line 84
    iget v3, p0, LXb/Y;->h3:I

    .line 85
    .line 86
    sub-int/2addr v1, v3

    .line 87
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    iput v0, p0, LXb/Y;->V2:I

    .line 92
    .line 93
    sub-int/2addr v1, v0

    .line 94
    iget v3, p0, LXb/Y;->h3:I

    .line 95
    .line 96
    add-int/2addr v3, v0

    .line 97
    iput v3, p0, LXb/Y;->b4:I

    .line 98
    .line 99
    rem-int/lit8 v0, v3, 0x2

    .line 100
    .line 101
    iput v0, p0, LXb/Y;->h2:I

    .line 102
    .line 103
    if-nez v0, :cond_3

    .line 104
    .line 105
    const/4 v0, 0x0

    .line 106
    goto :goto_2

    .line 107
    :cond_3
    rsub-int/lit8 v0, v0, 0x2

    .line 108
    .line 109
    :goto_2
    iput v0, p0, LXb/Y;->h2:I

    .line 110
    .line 111
    add-int/2addr v3, v0

    .line 112
    iput v3, p0, LXb/Y;->b4:I

    .line 113
    .line 114
    iget-object v0, p0, LXb/Y;->Wa:[B

    .line 115
    .line 116
    iget v3, p0, LXb/Y;->y2:I

    .line 117
    .line 118
    invoke-virtual {p0, v0, v3}, LXb/Y;->H([BI)I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    iput v0, p0, LXb/Y;->R4:I

    .line 123
    .line 124
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    iput v0, p0, LXb/Y;->V3:I

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_4
    iget-byte v0, p0, LXb/y;->c:B

    .line 132
    .line 133
    if-eq v0, v1, :cond_5

    .line 134
    .line 135
    const/16 v0, 0x26

    .line 136
    .line 137
    iput-byte v0, p0, LXb/y;->c:B

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_5
    const/16 v0, -0x5f

    .line 141
    .line 142
    iput-byte v0, p0, LXb/y;->c:B

    .line 143
    .line 144
    :goto_3
    const/16 v0, 0x33

    .line 145
    .line 146
    iput v0, p0, LXb/Y;->h3:I

    .line 147
    .line 148
    iget v1, p0, LXb/Y;->I4:I

    .line 149
    .line 150
    iget v3, p0, LXb/Y;->q3:I

    .line 151
    .line 152
    sub-int v4, v1, v3

    .line 153
    .line 154
    if-lez v4, :cond_7

    .line 155
    .line 156
    const/16 v4, 0x33

    .line 157
    .line 158
    rem-int/lit8 v4, v4, 0x2

    .line 159
    .line 160
    iput v4, p0, LXb/Y;->g2:I

    .line 161
    .line 162
    if-nez v4, :cond_6

    .line 163
    .line 164
    const/4 v4, 0x0

    .line 165
    goto :goto_4

    .line 166
    :cond_6
    rsub-int/lit8 v4, v4, 0x2

    .line 167
    .line 168
    :goto_4
    iput v4, p0, LXb/Y;->g2:I

    .line 169
    .line 170
    add-int/2addr v0, v4

    .line 171
    iput v0, p0, LXb/Y;->h3:I

    .line 172
    .line 173
    :cond_7
    iget v0, p0, LXb/Y;->V2:I

    .line 174
    .line 175
    add-int/2addr v3, v0

    .line 176
    iput v3, p0, LXb/Y;->q3:I

    .line 177
    .line 178
    iget v0, p0, LXb/Y;->Va:I

    .line 179
    .line 180
    iget v4, p0, LXb/Y;->h3:I

    .line 181
    .line 182
    sub-int/2addr v0, v4

    .line 183
    iget v4, p0, LXb/Y;->g2:I

    .line 184
    .line 185
    sub-int/2addr v0, v4

    .line 186
    sub-int/2addr v1, v3

    .line 187
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    iput v1, p0, LXb/Y;->V2:I

    .line 192
    .line 193
    sub-int/2addr v0, v1

    .line 194
    iget v3, p0, LXb/Y;->h3:I

    .line 195
    .line 196
    add-int/2addr v3, v1

    .line 197
    iput v3, p0, LXb/Y;->b4:I

    .line 198
    .line 199
    rem-int/lit8 v1, v3, 0x2

    .line 200
    .line 201
    iput v1, p0, LXb/Y;->h2:I

    .line 202
    .line 203
    if-nez v1, :cond_8

    .line 204
    .line 205
    const/4 v1, 0x0

    .line 206
    goto :goto_5

    .line 207
    :cond_8
    rsub-int/lit8 v1, v1, 0x2

    .line 208
    .line 209
    :goto_5
    iput v1, p0, LXb/Y;->h2:I

    .line 210
    .line 211
    add-int/2addr v3, v1

    .line 212
    iput v3, p0, LXb/Y;->b4:I

    .line 213
    .line 214
    iget v3, p0, LXb/Y;->h4:I

    .line 215
    .line 216
    iget v4, p0, LXb/Y;->V3:I

    .line 217
    .line 218
    add-int/2addr v3, v4

    .line 219
    iput v3, p0, LXb/Y;->h4:I

    .line 220
    .line 221
    sub-int/2addr v0, v1

    .line 222
    iget v1, p0, LXb/Y;->R4:I

    .line 223
    .line 224
    sub-int/2addr v1, v3

    .line 225
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    iput v0, p0, LXb/Y;->V3:I

    .line 230
    .line 231
    :goto_6
    iget v0, p0, LXb/Y;->q3:I

    .line 232
    .line 233
    iget v1, p0, LXb/Y;->V2:I

    .line 234
    .line 235
    add-int/2addr v0, v1

    .line 236
    iget v1, p0, LXb/Y;->I4:I

    .line 237
    .line 238
    if-lt v0, v1, :cond_9

    .line 239
    .line 240
    iget v0, p0, LXb/Y;->h4:I

    .line 241
    .line 242
    iget v1, p0, LXb/Y;->V3:I

    .line 243
    .line 244
    add-int/2addr v0, v1

    .line 245
    iget v1, p0, LXb/Y;->R4:I

    .line 246
    .line 247
    if-lt v0, v1, :cond_9

    .line 248
    .line 249
    iput-boolean v2, p0, LXb/Y;->p2:Z

    .line 250
    .line 251
    :cond_9
    return-object p0
.end method

.method public r()V
    .locals 1

    .line 1
    invoke-super {p0}, LXb/y;->r()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LXb/Y;->p2:Z

    .line 6
    .line 7
    iput-boolean v0, p0, LXb/Y;->q2:Z

    .line 8
    .line 9
    return-void
.end method

.method public t([BI)I
    .locals 5

    .line 1
    iget v0, p0, LXb/Y;->g2:I

    .line 2
    .line 3
    iget-byte v1, p0, LXb/y;->c:B

    .line 4
    .line 5
    const/16 v2, 0x25

    .line 6
    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LXb/y;->c()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, LXb/Y;->Ua:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p0, v1, p1, p2}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    add-int/2addr v1, p2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v1, p2

    .line 24
    :goto_0
    iget v2, p0, LXb/Y;->V2:I

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    if-lez v2, :cond_2

    .line 28
    .line 29
    :goto_1
    add-int/lit8 v2, v0, -0x1

    .line 30
    .line 31
    if-lez v0, :cond_1

    .line 32
    .line 33
    add-int/lit8 v0, v1, 0x1

    .line 34
    .line 35
    aput-byte v3, p1, v1

    .line 36
    .line 37
    move v1, v0

    .line 38
    move v0, v2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    iget-object v0, p0, LXb/Y;->Wa:[B

    .line 41
    .line 42
    iget v2, p0, LXb/Y;->x2:I

    .line 43
    .line 44
    iget v4, p0, LXb/Y;->V2:I

    .line 45
    .line 46
    invoke-static {v0, v2, p1, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 47
    .line 48
    .line 49
    iget v0, p0, LXb/Y;->V2:I

    .line 50
    .line 51
    add-int/2addr v1, v0

    .line 52
    :cond_2
    iget v0, p0, LXb/Y;->V3:I

    .line 53
    .line 54
    if-lez v0, :cond_4

    .line 55
    .line 56
    iget v0, p0, LXb/Y;->h2:I

    .line 57
    .line 58
    :goto_2
    add-int/lit8 v2, v0, -0x1

    .line 59
    .line 60
    if-lez v0, :cond_3

    .line 61
    .line 62
    add-int/lit8 v0, v1, 0x1

    .line 63
    .line 64
    aput-byte v3, p1, v1

    .line 65
    .line 66
    move v1, v0

    .line 67
    move v0, v2

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    iget-object v0, p0, LXb/Y;->Wa:[B

    .line 70
    .line 71
    iget v2, p0, LXb/Y;->y2:I

    .line 72
    .line 73
    iget v3, p0, LXb/Y;->V3:I

    .line 74
    .line 75
    invoke-static {v0, v2, p1, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 76
    .line 77
    .line 78
    iget p1, p0, LXb/Y;->y2:I

    .line 79
    .line 80
    iget v0, p0, LXb/Y;->V3:I

    .line 81
    .line 82
    add-int/2addr p1, v0

    .line 83
    iput p1, p0, LXb/Y;->y2:I

    .line 84
    .line 85
    add-int/2addr v1, v0

    .line 86
    :cond_4
    sub-int/2addr v1, p2

    .line 87
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, LXb/y;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, ",totalParameterCount="

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget v2, p0, LXb/Y;->I4:I

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v2, ",totalDataCount="

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget v2, p0, LXb/Y;->R4:I

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ",maxParameterCount="

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v2, p0, LXb/Y;->h5:I

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, ",maxDataCount="

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget v2, p0, LXb/Y;->h6:I

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, ",maxSetupCount="

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget-byte v2, p0, LXb/Y;->R8:B

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v2, ",flags=0x"

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget v2, p0, LXb/Y;->V1:I

    .line 71
    .line 72
    const/4 v3, 0x2

    .line 73
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, ",timeout="

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget v2, p0, LXb/Y;->ba:I

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v2, ",parameterCount="

    .line 91
    .line 92
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget v2, p0, LXb/Y;->V2:I

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v2, ",parameterOffset="

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget v2, p0, LXb/Y;->h3:I

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v2, ",parameterDisplacement="

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget v2, p0, LXb/Y;->q3:I

    .line 116
    .line 117
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v2, ",dataCount="

    .line 121
    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    iget v2, p0, LXb/Y;->V3:I

    .line 126
    .line 127
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v2, ",dataOffset="

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget v2, p0, LXb/Y;->b4:I

    .line 136
    .line 137
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v2, ",dataDisplacement="

    .line 141
    .line 142
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    iget v2, p0, LXb/Y;->h4:I

    .line 146
    .line 147
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const-string v2, ",setupCount="

    .line 151
    .line 152
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    iget v2, p0, LXb/Y;->Sa:I

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string v2, ",pad="

    .line 161
    .line 162
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    iget v2, p0, LXb/Y;->g2:I

    .line 166
    .line 167
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v2, ",pad1="

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    iget v2, p0, LXb/Y;->h2:I

    .line 176
    .line 177
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    return-object v0
.end method

.method public y([BI)I
    .locals 6

    .line 1
    iget v0, p0, LXb/Y;->I4:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LXb/y;->v(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    iget v1, p0, LXb/Y;->R4:I

    .line 10
    .line 11
    int-to-long v1, v1

    .line 12
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x4

    .line 16
    .line 17
    iget-byte v1, p0, LXb/y;->c:B

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const/16 v3, 0x26

    .line 21
    .line 22
    if-eq v1, v3, :cond_0

    .line 23
    .line 24
    iget v1, p0, LXb/Y;->h5:I

    .line 25
    .line 26
    int-to-long v4, v1

    .line 27
    invoke-static {v4, v5, p1, v0}, LXb/y;->v(J[BI)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v0, p2, 0x6

    .line 31
    .line 32
    iget v1, p0, LXb/Y;->h6:I

    .line 33
    .line 34
    int-to-long v4, v1

    .line 35
    invoke-static {v4, v5, p1, v0}, LXb/y;->v(J[BI)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, p2, 0x8

    .line 39
    .line 40
    add-int/lit8 v1, p2, 0x9

    .line 41
    .line 42
    iget-byte v4, p0, LXb/Y;->R8:B

    .line 43
    .line 44
    aput-byte v4, p1, v0

    .line 45
    .line 46
    add-int/lit8 v0, p2, 0xa

    .line 47
    .line 48
    aput-byte v2, p1, v1

    .line 49
    .line 50
    iget v1, p0, LXb/Y;->V1:I

    .line 51
    .line 52
    int-to-long v4, v1

    .line 53
    invoke-static {v4, v5, p1, v0}, LXb/y;->v(J[BI)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v0, p2, 0xc

    .line 57
    .line 58
    iget v1, p0, LXb/Y;->ba:I

    .line 59
    .line 60
    int-to-long v4, v1

    .line 61
    invoke-static {v4, v5, p1, v0}, LXb/y;->w(J[BI)V

    .line 62
    .line 63
    .line 64
    add-int/lit8 v0, p2, 0x10

    .line 65
    .line 66
    add-int/lit8 v1, p2, 0x11

    .line 67
    .line 68
    aput-byte v2, p1, v0

    .line 69
    .line 70
    add-int/lit8 v0, p2, 0x12

    .line 71
    .line 72
    aput-byte v2, p1, v1

    .line 73
    .line 74
    :cond_0
    iget v1, p0, LXb/Y;->V2:I

    .line 75
    .line 76
    int-to-long v4, v1

    .line 77
    invoke-static {v4, v5, p1, v0}, LXb/y;->v(J[BI)V

    .line 78
    .line 79
    .line 80
    add-int/lit8 v1, v0, 0x2

    .line 81
    .line 82
    iget v4, p0, LXb/Y;->h3:I

    .line 83
    .line 84
    int-to-long v4, v4

    .line 85
    invoke-static {v4, v5, p1, v1}, LXb/y;->v(J[BI)V

    .line 86
    .line 87
    .line 88
    add-int/lit8 v1, v0, 0x4

    .line 89
    .line 90
    iget-byte v4, p0, LXb/y;->c:B

    .line 91
    .line 92
    if-ne v4, v3, :cond_1

    .line 93
    .line 94
    iget v4, p0, LXb/Y;->q3:I

    .line 95
    .line 96
    int-to-long v4, v4

    .line 97
    invoke-static {v4, v5, p1, v1}, LXb/y;->v(J[BI)V

    .line 98
    .line 99
    .line 100
    add-int/lit8 v1, v0, 0x6

    .line 101
    .line 102
    :cond_1
    iget v0, p0, LXb/Y;->V3:I

    .line 103
    .line 104
    int-to-long v4, v0

    .line 105
    invoke-static {v4, v5, p1, v1}, LXb/y;->v(J[BI)V

    .line 106
    .line 107
    .line 108
    add-int/lit8 v0, v1, 0x2

    .line 109
    .line 110
    iget v4, p0, LXb/Y;->V3:I

    .line 111
    .line 112
    if-nez v4, :cond_2

    .line 113
    .line 114
    const/4 v4, 0x0

    .line 115
    goto :goto_0

    .line 116
    :cond_2
    iget v4, p0, LXb/Y;->b4:I

    .line 117
    .line 118
    :goto_0
    int-to-long v4, v4

    .line 119
    invoke-static {v4, v5, p1, v0}, LXb/y;->v(J[BI)V

    .line 120
    .line 121
    .line 122
    add-int/lit8 v0, v1, 0x4

    .line 123
    .line 124
    iget-byte v4, p0, LXb/y;->c:B

    .line 125
    .line 126
    if-ne v4, v3, :cond_3

    .line 127
    .line 128
    iget v2, p0, LXb/Y;->h4:I

    .line 129
    .line 130
    int-to-long v2, v2

    .line 131
    invoke-static {v2, v3, p1, v0}, LXb/y;->v(J[BI)V

    .line 132
    .line 133
    .line 134
    add-int/lit8 v1, v1, 0x6

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_3
    add-int/lit8 v3, v1, 0x5

    .line 138
    .line 139
    iget v4, p0, LXb/Y;->Sa:I

    .line 140
    .line 141
    int-to-byte v4, v4

    .line 142
    aput-byte v4, p1, v0

    .line 143
    .line 144
    add-int/lit8 v1, v1, 0x6

    .line 145
    .line 146
    aput-byte v2, p1, v3

    .line 147
    .line 148
    invoke-virtual {p0, p1, v1}, LXb/Y;->J([BI)I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    add-int/2addr v1, p1

    .line 153
    :goto_1
    sub-int/2addr v1, p2

    .line 154
    return v1
.end method
