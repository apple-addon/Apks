.class public LXb/I;
.super LXb/c;
.source "SourceFile"


# static fields
.field public static final R4:I = 0x0

.field public static final R8:I = 0x3

.field public static final Sa:I = 0x5

.field public static final Ta:I = 0x2

.field public static final Ua:I = 0x4

.field public static final Va:I = 0x10

.field public static final Wa:I = 0x20

.field public static final Xa:I = 0x1

.field public static final Ya:I = 0x2

.field public static final ba:I = 0x4

.field public static final h5:I = 0x1

.field public static final h6:I = 0x2


# instance fields
.field public C2:I

.field public I2:I

.field public I4:I

.field public V2:I

.field public V3:B

.field public b4:I

.field public h3:I

.field public h4:I

.field public q3:J

.field public x2:I

.field public y2:I


# direct methods
.method public constructor <init>(Ljava/lang/String;IIIIILXb/y;)V
    .locals 0

    .line 1
    invoke-direct {p0, p7}, LXb/c;-><init>(LXb/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXb/y;->w:Ljava/lang/String;

    .line 5
    .line 6
    const/16 p1, -0x5e

    .line 7
    .line 8
    iput-byte p1, p0, LXb/y;->c:B

    .line 9
    .line 10
    or-int/lit16 p1, p3, 0x89

    .line 11
    .line 12
    iput p1, p0, LXb/I;->I4:I

    .line 13
    .line 14
    iput p5, p0, LXb/I;->y2:I

    .line 15
    .line 16
    iput p4, p0, LXb/I;->C2:I

    .line 17
    .line 18
    and-int/lit8 p1, p2, 0x40

    .line 19
    .line 20
    const/4 p3, 0x2

    .line 21
    const/4 p4, 0x3

    .line 22
    const/16 p5, 0x10

    .line 23
    .line 24
    const/16 p7, 0x40

    .line 25
    .line 26
    if-ne p1, p7, :cond_1

    .line 27
    .line 28
    and-int/lit8 p1, p2, 0x10

    .line 29
    .line 30
    if-ne p1, p5, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x5

    .line 33
    iput p1, p0, LXb/I;->I2:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p1, 0x4

    .line 37
    iput p1, p0, LXb/I;->I2:I

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    and-int/lit8 p1, p2, 0x10

    .line 41
    .line 42
    if-ne p1, p5, :cond_3

    .line 43
    .line 44
    const/16 p1, 0x20

    .line 45
    .line 46
    and-int/2addr p2, p1

    .line 47
    if-ne p2, p1, :cond_2

    .line 48
    .line 49
    iput p3, p0, LXb/I;->I2:I

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iput p4, p0, LXb/I;->I2:I

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const/4 p1, 0x1

    .line 56
    iput p1, p0, LXb/I;->I2:I

    .line 57
    .line 58
    :goto_0
    and-int/lit8 p1, p6, 0x1

    .line 59
    .line 60
    if-nez p1, :cond_4

    .line 61
    .line 62
    or-int/lit8 p1, p6, 0x40

    .line 63
    .line 64
    iput p1, p0, LXb/I;->V2:I

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    iput p6, p0, LXb/I;->V2:I

    .line 68
    .line 69
    :goto_1
    iput p3, p0, LXb/I;->h3:I

    .line 70
    .line 71
    iput-byte p4, p0, LXb/I;->V3:B

    .line 72
    .line 73
    return-void
.end method


# virtual methods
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
    .locals 3

    .line 1
    iget-object v0, p0, LXb/y;->w:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    iget-boolean v0, p0, LXb/y;->p:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LXb/y;->w:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    mul-int/lit8 v0, v0, 0x2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v0, p2

    .line 21
    :goto_0
    int-to-long v0, v0

    .line 22
    iget v2, p0, LXb/I;->b4:I

    .line 23
    .line 24
    invoke-static {v0, v1, p1, v2}, LXb/y;->v(J[BI)V

    .line 25
    .line 26
    .line 27
    return p2
.end method

.method public toString()Ljava/lang/String;
    .locals 7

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
    const-string v2, "SmbComNTCreateAndX["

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
    const-string v2, ",flags=0x"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, LXb/I;->h4:I

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ",rootDirectoryFid="

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v2, p0, LXb/I;->x2:I

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, ",desiredAccess=0x"

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget v2, p0, LXb/I;->I4:I

    .line 51
    .line 52
    const/4 v4, 0x4

    .line 53
    invoke-static {v2, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, ",allocationSize="

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-wide v5, p0, LXb/I;->q3:J

    .line 66
    .line 67
    invoke-virtual {v1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, ",extFileAttributes=0x"

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget v2, p0, LXb/I;->y2:I

    .line 76
    .line 77
    invoke-static {v2, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v2, ",shareAccess=0x"

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    iget v2, p0, LXb/I;->C2:I

    .line 90
    .line 91
    invoke-static {v2, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v2, ",createDisposition=0x"

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget v2, p0, LXb/I;->I2:I

    .line 104
    .line 105
    invoke-static {v2, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v2, ",createOptions=0x"

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    iget v2, p0, LXb/I;->V2:I

    .line 118
    .line 119
    const/16 v5, 0x8

    .line 120
    .line 121
    invoke-static {v2, v5}, LYb/e;->d(II)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v2, ",impersonationLevel=0x"

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    iget v2, p0, LXb/I;->h3:I

    .line 134
    .line 135
    invoke-static {v2, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string v2, ",securityFlags=0x"

    .line 143
    .line 144
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    iget-byte v2, p0, LXb/I;->V3:B

    .line 148
    .line 149
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v2, ",name="

    .line 157
    .line 158
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    iget-object v2, p0, LXb/y;->w:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v2, "]"

    .line 167
    .line 168
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    return-object v0
.end method

.method public y([BI)I
    .locals 3

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput-byte v1, p1, p2

    .line 5
    .line 6
    iput v0, p0, LXb/I;->b4:I

    .line 7
    .line 8
    add-int/lit8 v0, p2, 0x3

    .line 9
    .line 10
    iget v1, p0, LXb/I;->h4:I

    .line 11
    .line 12
    int-to-long v1, v1

    .line 13
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 14
    .line 15
    .line 16
    add-int/lit8 v0, p2, 0x7

    .line 17
    .line 18
    iget v1, p0, LXb/I;->x2:I

    .line 19
    .line 20
    int-to-long v1, v1

    .line 21
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v0, p2, 0xb

    .line 25
    .line 26
    iget v1, p0, LXb/I;->I4:I

    .line 27
    .line 28
    int-to-long v1, v1

    .line 29
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 30
    .line 31
    .line 32
    add-int/lit8 v0, p2, 0xf

    .line 33
    .line 34
    iget-wide v1, p0, LXb/I;->q3:J

    .line 35
    .line 36
    invoke-static {v1, v2, p1, v0}, LXb/y;->x(J[BI)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v0, p2, 0x17

    .line 40
    .line 41
    iget v1, p0, LXb/I;->y2:I

    .line 42
    .line 43
    int-to-long v1, v1

    .line 44
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 45
    .line 46
    .line 47
    add-int/lit8 v0, p2, 0x1b

    .line 48
    .line 49
    iget v1, p0, LXb/I;->C2:I

    .line 50
    .line 51
    int-to-long v1, v1

    .line 52
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v0, p2, 0x1f

    .line 56
    .line 57
    iget v1, p0, LXb/I;->I2:I

    .line 58
    .line 59
    int-to-long v1, v1

    .line 60
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v0, p2, 0x23

    .line 64
    .line 65
    iget v1, p0, LXb/I;->V2:I

    .line 66
    .line 67
    int-to-long v1, v1

    .line 68
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 69
    .line 70
    .line 71
    add-int/lit8 v0, p2, 0x27

    .line 72
    .line 73
    iget v1, p0, LXb/I;->h3:I

    .line 74
    .line 75
    int-to-long v1, v1

    .line 76
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 77
    .line 78
    .line 79
    add-int/lit8 v0, p2, 0x2b

    .line 80
    .line 81
    add-int/lit8 v1, p2, 0x2c

    .line 82
    .line 83
    iget-byte v2, p0, LXb/I;->V3:B

    .line 84
    .line 85
    aput-byte v2, p1, v0

    .line 86
    .line 87
    sub-int/2addr v1, p2

    .line 88
    return v1
.end method
