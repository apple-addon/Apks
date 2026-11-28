.class public LXb/W;
.super LXb/c;
.source "SourceFile"


# static fields
.field public static final I4:Z

.field public static final h4:I


# instance fields
.field public C2:[B

.field public I2:I

.field public V2:I

.field public V3:LXb/q0;

.field public b4:Ljava/lang/Object;

.field public h3:Ljava/lang/String;

.field public q3:Ljava/lang/String;

.field public x2:[B

.field public y2:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "jcifs.smb.client.SessionSetupAndX.TreeConnectAndX"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput v0, LXb/W;->h4:I

    .line 9
    .line 10
    const-string v0, "jcifs.smb.client.disablePlainTextPasswords"

    .line 11
    .line 12
    invoke-static {v0, v1}, LPb/a;->b(Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    sput-boolean v0, LXb/W;->I4:Z

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(LXb/q0;LXb/y;Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, LXb/c;-><init>(LXb/y;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    iput-object p2, p0, LXb/W;->C2:[B

    .line 6
    .line 7
    const/16 p2, 0x73

    .line 8
    .line 9
    iput-byte p2, p0, LXb/y;->c:B

    .line 10
    .line 11
    iput-object p1, p0, LXb/W;->V3:LXb/q0;

    .line 12
    .line 13
    iput-object p3, p0, LXb/W;->b4:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object p2, p1, LXb/q0;->h:LXb/s0;

    .line 16
    .line 17
    iget v0, p2, LXb/s0;->D:I

    .line 18
    .line 19
    iput v0, p0, LXb/W;->I2:I

    .line 20
    .line 21
    iget v0, p2, LXb/s0;->C:I

    .line 22
    .line 23
    iput v0, p0, LXb/W;->V2:I

    .line 24
    .line 25
    iget-object p2, p2, LXb/s0;->v:LXb/s0$a;

    .line 26
    .line 27
    iget v1, p2, LXb/s0$a;->i:I

    .line 28
    .line 29
    const-string v2, "Unsupported credential type"

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-ne v1, v4, :cond_9

    .line 34
    .line 35
    instance-of v1, p3, LXb/v;

    .line 36
    .line 37
    if-eqz v1, :cond_7

    .line 38
    .line 39
    check-cast p3, LXb/v;

    .line 40
    .line 41
    sget-object v1, LXb/v;->q:LXb/v;

    .line 42
    .line 43
    if-ne p3, v1, :cond_0

    .line 44
    .line 45
    new-array p1, v3, [B

    .line 46
    .line 47
    iput-object p1, p0, LXb/W;->x2:[B

    .line 48
    .line 49
    new-array p1, v3, [B

    .line 50
    .line 51
    iput-object p1, p0, LXb/W;->y2:[B

    .line 52
    .line 53
    const p1, 0x7fffffff

    .line 54
    .line 55
    .line 56
    and-int/2addr p1, v0

    .line 57
    iput p1, p0, LXb/W;->V2:I

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    iget-boolean v0, p2, LXb/s0$a;->j:Z

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    iget-object p2, p2, LXb/s0$a;->r:[B

    .line 65
    .line 66
    invoke-virtual {p3, p2}, LXb/v;->c([B)[B

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    iput-object p2, p0, LXb/W;->x2:[B

    .line 71
    .line 72
    iget-object p1, p1, LXb/q0;->h:LXb/s0;

    .line 73
    .line 74
    iget-object p1, p1, LXb/s0;->v:LXb/s0$a;

    .line 75
    .line 76
    iget-object p1, p1, LXb/s0$a;->r:[B

    .line 77
    .line 78
    invoke-virtual {p3, p1}, LXb/v;->m([B)[B

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, LXb/W;->y2:[B

    .line 83
    .line 84
    iget-object p2, p0, LXb/W;->x2:[B

    .line 85
    .line 86
    array-length p2, p2

    .line 87
    if-nez p2, :cond_4

    .line 88
    .line 89
    array-length p1, p1

    .line 90
    if-eqz p1, :cond_1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 94
    .line 95
    const-string p2, "Null setup prohibited."

    .line 96
    .line 97
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_2
    sget-boolean p1, LXb/W;->I4:Z

    .line 102
    .line 103
    if-nez p1, :cond_6

    .line 104
    .line 105
    iget-boolean p1, p0, LXb/y;->p:Z

    .line 106
    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    invoke-virtual {p3}, LXb/v;->j()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-array p2, v3, [B

    .line 114
    .line 115
    iput-object p2, p0, LXb/W;->x2:[B

    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    add-int/2addr p2, v4

    .line 122
    mul-int/lit8 p2, p2, 0x2

    .line 123
    .line 124
    new-array p2, p2, [B

    .line 125
    .line 126
    iput-object p2, p0, LXb/W;->y2:[B

    .line 127
    .line 128
    invoke-virtual {p0, p1, p2, v3}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_3
    invoke-virtual {p3}, LXb/v;->j()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 137
    .line 138
    .line 139
    move-result p2

    .line 140
    add-int/2addr p2, v4

    .line 141
    mul-int/lit8 p2, p2, 0x2

    .line 142
    .line 143
    new-array p2, p2, [B

    .line 144
    .line 145
    iput-object p2, p0, LXb/W;->x2:[B

    .line 146
    .line 147
    new-array v0, v3, [B

    .line 148
    .line 149
    iput-object v0, p0, LXb/W;->y2:[B

    .line 150
    .line 151
    invoke-virtual {p0, p1, p2, v3}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 152
    .line 153
    .line 154
    :cond_4
    :goto_0
    iget-object p1, p3, LXb/v;->b:Ljava/lang/String;

    .line 155
    .line 156
    iput-object p1, p0, LXb/W;->h3:Ljava/lang/String;

    .line 157
    .line 158
    iget-boolean p2, p0, LXb/y;->p:Z

    .line 159
    .line 160
    if-eqz p2, :cond_5

    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    iput-object p1, p0, LXb/W;->h3:Ljava/lang/String;

    .line 167
    .line 168
    :cond_5
    iget-object p1, p3, LXb/v;->a:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    iput-object p1, p0, LXb/W;->q3:Ljava/lang/String;

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_6
    new-instance p1, Ljava/lang/RuntimeException;

    .line 178
    .line 179
    const-string p2, "Plain text passwords are disabled"

    .line 180
    .line 181
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw p1

    .line 185
    :cond_7
    instance-of p1, p3, [B

    .line 186
    .line 187
    if-eqz p1, :cond_8

    .line 188
    .line 189
    check-cast p3, [B

    .line 190
    .line 191
    iput-object p3, p0, LXb/W;->C2:[B

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_8
    new-instance p1, LXb/i0;

    .line 195
    .line 196
    invoke-direct {p1, v2}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw p1

    .line 200
    :cond_9
    if-nez v1, :cond_c

    .line 201
    .line 202
    instance-of p1, p3, LXb/v;

    .line 203
    .line 204
    if-eqz p1, :cond_b

    .line 205
    .line 206
    check-cast p3, LXb/v;

    .line 207
    .line 208
    new-array p1, v3, [B

    .line 209
    .line 210
    iput-object p1, p0, LXb/W;->x2:[B

    .line 211
    .line 212
    new-array p1, v3, [B

    .line 213
    .line 214
    iput-object p1, p0, LXb/W;->y2:[B

    .line 215
    .line 216
    iget-object p1, p3, LXb/v;->b:Ljava/lang/String;

    .line 217
    .line 218
    iput-object p1, p0, LXb/W;->h3:Ljava/lang/String;

    .line 219
    .line 220
    iget-boolean p2, p0, LXb/y;->p:Z

    .line 221
    .line 222
    if-eqz p2, :cond_a

    .line 223
    .line 224
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    iput-object p1, p0, LXb/W;->h3:Ljava/lang/String;

    .line 229
    .line 230
    :cond_a
    iget-object p1, p3, LXb/v;->a:Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    iput-object p1, p0, LXb/W;->q3:Ljava/lang/String;

    .line 237
    .line 238
    :goto_1
    return-void

    .line 239
    :cond_b
    new-instance p1, LXb/i0;

    .line 240
    .line 241
    invoke-direct {p1, v2}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw p1

    .line 245
    :cond_c
    new-instance p1, LXb/i0;

    .line 246
    .line 247
    const-string p2, "Unsupported"

    .line 248
    .line 249
    invoke-direct {p1, p2}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    throw p1
.end method


# virtual methods
.method public D(B)I
    .locals 1

    .line 1
    const/16 v0, 0x75

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget p1, LXb/W;->h4:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public d([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public k([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public t([BI)I
    .locals 4

    .line 1
    iget-object v0, p0, LXb/W;->C2:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    array-length v2, v0

    .line 7
    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LXb/W;->C2:[B

    .line 11
    .line 12
    array-length v0, v0

    .line 13
    add-int/2addr v0, p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, LXb/W;->x2:[B

    .line 16
    .line 17
    array-length v2, v0

    .line 18
    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LXb/W;->x2:[B

    .line 22
    .line 23
    array-length v0, v0

    .line 24
    add-int/2addr v0, p2

    .line 25
    iget-object v2, p0, LXb/W;->y2:[B

    .line 26
    .line 27
    array-length v3, v2

    .line 28
    invoke-static {v2, v1, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, LXb/W;->y2:[B

    .line 32
    .line 33
    array-length v1, v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    iget-object v1, p0, LXb/W;->h3:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, v1, p1, v0}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    add-int/2addr v0, v1

    .line 42
    iget-object v1, p0, LXb/W;->q3:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p0, v1, p1, v0}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    add-int/2addr v0, v1

    .line 49
    :goto_0
    iget-object v1, p0, LXb/W;->V3:LXb/q0;

    .line 50
    .line 51
    iget-object v1, v1, LXb/q0;->h:LXb/s0;

    .line 52
    .line 53
    sget-object v1, LXb/h0;->p6:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p0, v1, p1, v0}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    add-int/2addr v0, v1

    .line 60
    iget-object v1, p0, LXb/W;->V3:LXb/q0;

    .line 61
    .line 62
    iget-object v1, v1, LXb/q0;->h:LXb/s0;

    .line 63
    .line 64
    sget-object v1, LXb/h0;->q6:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {p0, v1, p1, v0}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    add-int/2addr v0, p1

    .line 71
    sub-int/2addr v0, p2

    .line 72
    return v0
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
    const-string v2, "SmbComSessionSetupAndX["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, LXb/c;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",snd_buf_size="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, LXb/W;->V3:LXb/q0;

    .line 26
    .line 27
    iget-object v2, v2, LXb/q0;->h:LXb/s0;

    .line 28
    .line 29
    iget v2, v2, LXb/s0;->y:I

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ",maxMpxCount="

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v2, p0, LXb/W;->V3:LXb/q0;

    .line 40
    .line 41
    iget-object v2, v2, LXb/q0;->h:LXb/s0;

    .line 42
    .line 43
    iget v2, v2, LXb/s0;->x:I

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v2, ",VC_NUMBER="

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, LXb/W;->V3:LXb/q0;

    .line 54
    .line 55
    iget-object v2, v2, LXb/q0;->h:LXb/s0;

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v2, ",sessionKey="

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget v2, p0, LXb/W;->I2:I

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v2, ",lmHash.length="

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, LXb/W;->x2:[B

    .line 77
    .line 78
    const/4 v3, 0x0

    .line 79
    if-nez v2, :cond_0

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    goto :goto_0

    .line 83
    :cond_0
    array-length v2, v2

    .line 84
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v2, ",ntHash.length="

    .line 88
    .line 89
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget-object v2, p0, LXb/W;->y2:[B

    .line 93
    .line 94
    if-nez v2, :cond_1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_1
    array-length v3, v2

    .line 98
    :goto_1
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v2, ",capabilities="

    .line 102
    .line 103
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    iget v2, p0, LXb/W;->V2:I

    .line 107
    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v2, ",accountName="

    .line 112
    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    iget-object v2, p0, LXb/W;->h3:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v2, ",primaryDomain="

    .line 122
    .line 123
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    iget-object v2, p0, LXb/W;->q3:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v2, ",NATIVE_OS="

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    iget-object v2, p0, LXb/W;->V3:LXb/q0;

    .line 137
    .line 138
    iget-object v2, v2, LXb/q0;->h:LXb/s0;

    .line 139
    .line 140
    sget-object v2, LXb/h0;->p6:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v2, ",NATIVE_LANMAN="

    .line 146
    .line 147
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    iget-object v2, p0, LXb/W;->V3:LXb/q0;

    .line 151
    .line 152
    iget-object v2, v2, LXb/q0;->h:LXb/s0;

    .line 153
    .line 154
    sget-object v2, LXb/h0;->q6:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    const-string v2, "]"

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    return-object v0
.end method

.method public y([BI)I
    .locals 4

    .line 1
    iget-object v0, p0, LXb/W;->V3:LXb/q0;

    .line 2
    .line 3
    iget-object v0, v0, LXb/q0;->h:LXb/s0;

    .line 4
    .line 5
    iget v0, v0, LXb/s0;->y:I

    .line 6
    .line 7
    int-to-long v0, v0

    .line 8
    invoke-static {v0, v1, p1, p2}, LXb/y;->v(J[BI)V

    .line 9
    .line 10
    .line 11
    add-int/lit8 v0, p2, 0x2

    .line 12
    .line 13
    iget-object v1, p0, LXb/W;->V3:LXb/q0;

    .line 14
    .line 15
    iget-object v1, v1, LXb/q0;->h:LXb/s0;

    .line 16
    .line 17
    iget v1, v1, LXb/s0;->x:I

    .line 18
    .line 19
    int-to-long v1, v1

    .line 20
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, p2, 0x4

    .line 24
    .line 25
    iget-object v1, p0, LXb/W;->V3:LXb/q0;

    .line 26
    .line 27
    iget-object v1, v1, LXb/q0;->h:LXb/s0;

    .line 28
    .line 29
    const-wide/16 v1, 0x1

    .line 30
    .line 31
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, p2, 0x6

    .line 35
    .line 36
    iget v1, p0, LXb/W;->I2:I

    .line 37
    .line 38
    int-to-long v1, v1

    .line 39
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v0, p2, 0xa

    .line 43
    .line 44
    iget-object v1, p0, LXb/W;->C2:[B

    .line 45
    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    array-length v1, v1

    .line 49
    int-to-long v1, v1

    .line 50
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 51
    .line 52
    .line 53
    add-int/lit8 v0, p2, 0xc

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object v1, p0, LXb/W;->x2:[B

    .line 57
    .line 58
    array-length v1, v1

    .line 59
    int-to-long v1, v1

    .line 60
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v0, p2, 0xc

    .line 64
    .line 65
    iget-object v1, p0, LXb/W;->y2:[B

    .line 66
    .line 67
    array-length v1, v1

    .line 68
    int-to-long v1, v1

    .line 69
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 70
    .line 71
    .line 72
    add-int/lit8 v0, p2, 0xe

    .line 73
    .line 74
    :goto_0
    add-int/lit8 v1, v0, 0x1

    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    aput-byte v2, p1, v0

    .line 78
    .line 79
    add-int/lit8 v3, v0, 0x2

    .line 80
    .line 81
    aput-byte v2, p1, v1

    .line 82
    .line 83
    add-int/lit8 v1, v0, 0x3

    .line 84
    .line 85
    aput-byte v2, p1, v3

    .line 86
    .line 87
    add-int/lit8 v3, v0, 0x4

    .line 88
    .line 89
    aput-byte v2, p1, v1

    .line 90
    .line 91
    iget v1, p0, LXb/W;->V2:I

    .line 92
    .line 93
    int-to-long v1, v1

    .line 94
    invoke-static {v1, v2, p1, v3}, LXb/y;->w(J[BI)V

    .line 95
    .line 96
    .line 97
    add-int/lit8 v0, v0, 0x8

    .line 98
    .line 99
    sub-int/2addr v0, p2

    .line 100
    return v0
.end method
