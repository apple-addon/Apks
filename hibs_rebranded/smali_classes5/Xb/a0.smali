.class public LXb/a0;
.super LXb/c;
.source "SourceFile"


# static fields
.field public static V3:[B

.field public static final q3:Z


# instance fields
.field public C2:Ljava/lang/String;

.field public I2:[B

.field public V2:I

.field public h3:Ljava/lang/String;

.field public x2:LXb/q0;

.field public y2:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "jcifs.smb.client.disablePlainTextPasswords"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, LPb/a;->b(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput-boolean v0, LXb/a0;->q3:Z

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    const/16 v1, 0x9

    .line 12
    .line 13
    new-array v1, v1, [B

    .line 14
    .line 15
    fill-array-data v1, :array_0

    .line 16
    .line 17
    .line 18
    sput-object v1, LXb/a0;->V3:[B

    .line 19
    .line 20
    const-string v1, "jcifs.smb.client.TreeConnectAndX.CheckDirectory"

    .line 21
    .line 22
    invoke-static {v1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    sget-object v2, LXb/a0;->V3:[B

    .line 29
    .line 30
    invoke-static {v1}, Ljava/lang/Byte;->parseByte(Ljava/lang/String;)B

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    aput-byte v1, v2, v0

    .line 35
    .line 36
    :cond_0
    const-string v0, "jcifs.smb.client.TreeConnectAndX.CreateDirectory"

    .line 37
    .line 38
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    sget-object v1, LXb/a0;->V3:[B

    .line 45
    .line 46
    const/4 v2, 0x2

    .line 47
    invoke-static {v0}, Ljava/lang/Byte;->parseByte(Ljava/lang/String;)B

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    aput-byte v0, v1, v2

    .line 52
    .line 53
    :cond_1
    const-string v0, "jcifs.smb.client.TreeConnectAndX.Delete"

    .line 54
    .line 55
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    sget-object v1, LXb/a0;->V3:[B

    .line 62
    .line 63
    const/4 v2, 0x3

    .line 64
    invoke-static {v0}, Ljava/lang/Byte;->parseByte(Ljava/lang/String;)B

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    aput-byte v0, v1, v2

    .line 69
    .line 70
    :cond_2
    const-string v0, "jcifs.smb.client.TreeConnectAndX.DeleteDirectory"

    .line 71
    .line 72
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    sget-object v1, LXb/a0;->V3:[B

    .line 79
    .line 80
    const/4 v2, 0x4

    .line 81
    invoke-static {v0}, Ljava/lang/Byte;->parseByte(Ljava/lang/String;)B

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    aput-byte v0, v1, v2

    .line 86
    .line 87
    :cond_3
    const-string v0, "jcifs.smb.client.TreeConnectAndX.OpenAndX"

    .line 88
    .line 89
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    sget-object v1, LXb/a0;->V3:[B

    .line 96
    .line 97
    const/4 v2, 0x5

    .line 98
    invoke-static {v0}, Ljava/lang/Byte;->parseByte(Ljava/lang/String;)B

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    aput-byte v0, v1, v2

    .line 103
    .line 104
    :cond_4
    const-string v0, "jcifs.smb.client.TreeConnectAndX.Rename"

    .line 105
    .line 106
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_5

    .line 111
    .line 112
    sget-object v1, LXb/a0;->V3:[B

    .line 113
    .line 114
    const/4 v2, 0x6

    .line 115
    invoke-static {v0}, Ljava/lang/Byte;->parseByte(Ljava/lang/String;)B

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    aput-byte v0, v1, v2

    .line 120
    .line 121
    :cond_5
    const-string v0, "jcifs.smb.client.TreeConnectAndX.Transaction"

    .line 122
    .line 123
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    if-eqz v0, :cond_6

    .line 128
    .line 129
    sget-object v1, LXb/a0;->V3:[B

    .line 130
    .line 131
    const/4 v2, 0x7

    .line 132
    invoke-static {v0}, Ljava/lang/Byte;->parseByte(Ljava/lang/String;)B

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    aput-byte v0, v1, v2

    .line 137
    .line 138
    :cond_6
    const-string v0, "jcifs.smb.client.TreeConnectAndX.QueryInformation"

    .line 139
    .line 140
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_7

    .line 145
    .line 146
    sget-object v1, LXb/a0;->V3:[B

    .line 147
    .line 148
    const/16 v2, 0x8

    .line 149
    .line 150
    invoke-static {v0}, Ljava/lang/Byte;->parseByte(Ljava/lang/String;)B

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    aput-byte v0, v1, v2

    .line 155
    .line 156
    :cond_7
    return-void

    .line 157
    :array_0
    .array-data 1
        0x1t
        0x1t
        0x1t
        0x1t
        0x1t
        0x1t
        0x1t
        0x1t
        0x0t
    .end array-data
.end method

.method public constructor <init>(LXb/q0;Ljava/lang/String;Ljava/lang/String;LXb/y;)V
    .locals 0

    .line 1
    invoke-direct {p0, p4}, LXb/c;-><init>(LXb/y;)V

    .line 2
    .line 3
    .line 4
    const/4 p4, 0x0

    .line 5
    iput-boolean p4, p0, LXb/a0;->y2:Z

    .line 6
    .line 7
    iput-object p1, p0, LXb/a0;->x2:LXb/q0;

    .line 8
    .line 9
    iput-object p2, p0, LXb/a0;->h3:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p3, p0, LXb/a0;->C2:Ljava/lang/String;

    .line 12
    .line 13
    const/16 p1, 0x75

    .line 14
    .line 15
    iput-byte p1, p0, LXb/y;->c:B

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public D(B)I
    .locals 3

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    if-eqz p1, :cond_7

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_6

    .line 7
    .line 8
    const/4 v0, 0x6

    .line 9
    if-eq p1, v0, :cond_5

    .line 10
    .line 11
    const/4 v1, 0x7

    .line 12
    if-eq p1, v1, :cond_4

    .line 13
    .line 14
    const/16 v0, 0x8

    .line 15
    .line 16
    if-eq p1, v0, :cond_3

    .line 17
    .line 18
    const/16 v0, 0x10

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-eq p1, v0, :cond_2

    .line 22
    .line 23
    const/16 v0, 0x25

    .line 24
    .line 25
    if-eq p1, v0, :cond_1

    .line 26
    .line 27
    const/16 v0, 0x2d

    .line 28
    .line 29
    if-eq p1, v0, :cond_0

    .line 30
    .line 31
    return v2

    .line 32
    :cond_0
    sget-object p1, LXb/a0;->V3:[B

    .line 33
    .line 34
    const/4 v0, 0x5

    .line 35
    aget-byte p1, p1, v0

    .line 36
    .line 37
    return p1

    .line 38
    :cond_1
    sget-object p1, LXb/a0;->V3:[B

    .line 39
    .line 40
    aget-byte p1, p1, v1

    .line 41
    .line 42
    return p1

    .line 43
    :cond_2
    sget-object p1, LXb/a0;->V3:[B

    .line 44
    .line 45
    aget-byte p1, p1, v2

    .line 46
    .line 47
    return p1

    .line 48
    :cond_3
    sget-object p1, LXb/a0;->V3:[B

    .line 49
    .line 50
    aget-byte p1, p1, v0

    .line 51
    .line 52
    return p1

    .line 53
    :cond_4
    sget-object p1, LXb/a0;->V3:[B

    .line 54
    .line 55
    aget-byte p1, p1, v0

    .line 56
    .line 57
    return p1

    .line 58
    :cond_5
    sget-object p1, LXb/a0;->V3:[B

    .line 59
    .line 60
    const/4 v0, 0x3

    .line 61
    aget-byte p1, p1, v0

    .line 62
    .line 63
    return p1

    .line 64
    :cond_6
    sget-object p1, LXb/a0;->V3:[B

    .line 65
    .line 66
    const/4 v0, 0x4

    .line 67
    aget-byte p1, p1, v0

    .line 68
    .line 69
    return p1

    .line 70
    :cond_7
    sget-object p1, LXb/a0;->V3:[B

    .line 71
    .line 72
    const/4 v0, 0x2

    .line 73
    aget-byte p1, p1, v0

    .line 74
    .line 75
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
    iget-object v0, p0, LXb/a0;->x2:LXb/q0;

    .line 2
    .line 3
    iget-object v1, v0, LXb/q0;->h:LXb/s0;

    .line 4
    .line 5
    iget-object v1, v1, LXb/s0;->v:LXb/s0$a;

    .line 6
    .line 7
    iget v1, v1, LXb/s0$a;->i:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    iget-object v0, v0, LXb/q0;->i:LXb/v;

    .line 13
    .line 14
    iget-boolean v1, v0, LXb/v;->f:Z

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, LXb/v;->c:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-lez v0, :cond_1

    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, LXb/a0;->I2:[B

    .line 27
    .line 28
    iget v1, p0, LXb/a0;->V2:I

    .line 29
    .line 30
    invoke-static {v0, v2, p1, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 31
    .line 32
    .line 33
    iget v0, p0, LXb/a0;->V2:I

    .line 34
    .line 35
    add-int/2addr v0, p2

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    add-int/lit8 v0, p2, 0x1

    .line 38
    .line 39
    aput-byte v2, p1, p2

    .line 40
    .line 41
    :goto_0
    iget-object v1, p0, LXb/a0;->h3:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p0, v1, p1, v0}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int/2addr v0, v1

    .line 48
    :try_start_0
    iget-object v1, p0, LXb/a0;->C2:Ljava/lang/String;

    .line 49
    .line 50
    const-string v3, "ASCII"

    .line 51
    .line 52
    invoke-virtual {v1, v3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget-object v3, p0, LXb/a0;->C2:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    invoke-static {v1, v2, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, LXb/a0;->C2:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    add-int/2addr v0, v1

    .line 72
    add-int/lit8 v1, v0, 0x1

    .line 73
    .line 74
    aput-byte v2, p1, v0

    .line 75
    .line 76
    sub-int/2addr v1, p2

    .line 77
    return v1

    .line 78
    :catch_0
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 5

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
    const-string v2, "SmbComTreeConnectAndX["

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
    const-string v2, ",disconnectTid="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-boolean v2, p0, LXb/a0;->y2:Z

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",passwordLength="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, LXb/a0;->V2:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",password="

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, LXb/a0;->I2:[B

    .line 46
    .line 47
    iget v3, p0, LXb/a0;->V2:I

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-static {v2, v3, v4}, LYb/e;->f([BII)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, ",path="

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, LXb/a0;->h3:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v2, ",service="

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, LXb/a0;->C2:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v2, "]"

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return-object v0
.end method

.method public y([BI)I
    .locals 5

    .line 1
    iget-object v0, p0, LXb/a0;->x2:LXb/q0;

    .line 2
    .line 3
    iget-object v1, v0, LXb/q0;->h:LXb/s0;

    .line 4
    .line 5
    iget-object v1, v1, LXb/s0;->v:LXb/s0$a;

    .line 6
    .line 7
    iget v1, v1, LXb/s0$a;->i:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-nez v1, :cond_3

    .line 12
    .line 13
    iget-object v0, v0, LXb/q0;->i:LXb/v;

    .line 14
    .line 15
    iget-boolean v1, v0, LXb/v;->f:Z

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    iget-object v0, v0, LXb/v;->c:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-lez v0, :cond_3

    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, LXb/a0;->x2:LXb/q0;

    .line 28
    .line 29
    iget-object v1, v0, LXb/q0;->h:LXb/s0;

    .line 30
    .line 31
    iget-object v1, v1, LXb/s0;->v:LXb/s0$a;

    .line 32
    .line 33
    iget-boolean v4, v1, LXb/s0$a;->j:Z

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    iget-object v0, v0, LXb/q0;->i:LXb/v;

    .line 38
    .line 39
    iget-object v1, v1, LXb/s0$a;->r:[B

    .line 40
    .line 41
    invoke-virtual {v0, v1}, LXb/v;->c([B)[B

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, LXb/a0;->I2:[B

    .line 46
    .line 47
    array-length v0, v0

    .line 48
    iput v0, p0, LXb/a0;->V2:I

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    sget-boolean v1, LXb/a0;->q3:Z

    .line 52
    .line 53
    if-nez v1, :cond_2

    .line 54
    .line 55
    iget-object v0, v0, LXb/q0;->i:LXb/v;

    .line 56
    .line 57
    iget-object v0, v0, LXb/v;->c:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    add-int/2addr v0, v3

    .line 64
    mul-int/lit8 v0, v0, 0x2

    .line 65
    .line 66
    new-array v0, v0, [B

    .line 67
    .line 68
    iput-object v0, p0, LXb/a0;->I2:[B

    .line 69
    .line 70
    iget-object v1, p0, LXb/a0;->x2:LXb/q0;

    .line 71
    .line 72
    iget-object v1, v1, LXb/q0;->i:LXb/v;

    .line 73
    .line 74
    iget-object v1, v1, LXb/v;->c:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {p0, v1, v0, v2}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    iput v0, p0, LXb/a0;->V2:I

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 84
    .line 85
    const-string p2, "Plain text passwords are disabled"

    .line 86
    .line 87
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1

    .line 91
    :cond_3
    iput v3, p0, LXb/a0;->V2:I

    .line 92
    .line 93
    :goto_0
    add-int/lit8 v0, p2, 0x1

    .line 94
    .line 95
    iget-boolean v1, p0, LXb/a0;->y2:Z

    .line 96
    .line 97
    aput-byte v1, p1, p2

    .line 98
    .line 99
    add-int/lit8 p2, p2, 0x2

    .line 100
    .line 101
    aput-byte v2, p1, v0

    .line 102
    .line 103
    iget v0, p0, LXb/a0;->V2:I

    .line 104
    .line 105
    int-to-long v0, v0

    .line 106
    invoke-static {v0, v1, p1, p2}, LXb/y;->v(J[BI)V

    .line 107
    .line 108
    .line 109
    const/4 p1, 0x4

    .line 110
    return p1
.end method
