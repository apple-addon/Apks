.class public final Lrh/d;
.super Lrh/c;
.source "MusicApp"

# interfaces
.implements Lrh/h;


# virtual methods
.method public final a([B)[B
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lrh/d;->c([B)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/security/SignatureException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Loh/g; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    new-instance p1, Lwh/c;

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "Unable to convert signature to JOSE format. "

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-direct {p1, v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :catch_1
    move-exception p0

    .line 32
    new-instance p1, Lwh/c;

    .line 33
    .line 34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v1, "Unable to calculate signature using Elliptic Curve PrivateKey. "

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {p1, v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :catch_2
    move-exception p0

    .line 57
    new-instance p1, Lwh/c;

    .line 58
    .line 59
    new-instance v0, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    const-string v1, "Invalid Elliptic Curve PrivateKey. "

    .line 62
    .line 63
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-direct {p1, v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    throw p1
.end method

.method public final c([B)[B
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Loh/g;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lrh/g;->b:Ljava/security/Key;

    .line 2
    .line 3
    check-cast v0, Ljava/security/PrivateKey;

    .line 4
    .line 5
    invoke-virtual {p0}, Lrh/g;->b()Ljava/security/Signature;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, v0}, Ljava/security/Signature;->initSign(Ljava/security/PrivateKey;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, p1}, Ljava/security/Signature;->update([B)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/security/Signature;->sign()[B

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lrh/c$a;->a:[I

    .line 20
    .line 21
    iget-object p0, p0, Lrh/g;->a:Loh/h;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    aget v0, v0, v1

    .line 28
    .line 29
    const/4 v1, 0x3

    .line 30
    const/4 v2, 0x1

    .line 31
    const/4 v3, 0x2

    .line 32
    if-eq v0, v2, :cond_2

    .line 33
    .line 34
    if-eq v0, v3, :cond_1

    .line 35
    .line 36
    if-ne v0, v1, :cond_0

    .line 37
    .line 38
    const/16 p0, 0x84

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    new-instance p1, Loh/g;

    .line 42
    .line 43
    new-instance v0, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    const-string v1, "Unsupported Algorithm: "

    .line 46
    .line 47
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :cond_1
    const/16 p0, 0x60

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const/16 p0, 0x40

    .line 69
    .line 70
    :goto_0
    array-length v0, p1

    .line 71
    const/16 v4, 0x8

    .line 72
    .line 73
    const-string v5, "Invalid ECDSA signature format"

    .line 74
    .line 75
    if-lt v0, v4, :cond_8

    .line 76
    .line 77
    const/4 v0, 0x0

    .line 78
    aget-byte v0, p1, v0

    .line 79
    .line 80
    const/16 v4, 0x30

    .line 81
    .line 82
    if-ne v0, v4, :cond_8

    .line 83
    .line 84
    aget-byte v0, p1, v2

    .line 85
    .line 86
    if-lez v0, :cond_3

    .line 87
    .line 88
    move v1, v3

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    const/16 v2, -0x7f

    .line 91
    .line 92
    if-ne v0, v2, :cond_7

    .line 93
    .line 94
    :goto_1
    add-int/lit8 v0, v1, 0x1

    .line 95
    .line 96
    aget-byte v0, p1, v0

    .line 97
    .line 98
    move v2, v0

    .line 99
    :goto_2
    if-lez v2, :cond_4

    .line 100
    .line 101
    add-int/lit8 v4, v1, 0x2

    .line 102
    .line 103
    add-int/2addr v4, v0

    .line 104
    sub-int/2addr v4, v2

    .line 105
    aget-byte v4, p1, v4

    .line 106
    .line 107
    if-nez v4, :cond_4

    .line 108
    .line 109
    add-int/lit8 v2, v2, -0x1

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    add-int/lit8 v4, v1, 0x2

    .line 113
    .line 114
    add-int/2addr v4, v0

    .line 115
    add-int/lit8 v6, v4, 0x1

    .line 116
    .line 117
    aget-byte v6, p1, v6

    .line 118
    .line 119
    move v7, v6

    .line 120
    :goto_3
    if-lez v7, :cond_5

    .line 121
    .line 122
    add-int/lit8 v8, v4, 0x2

    .line 123
    .line 124
    add-int/2addr v8, v6

    .line 125
    sub-int/2addr v8, v7

    .line 126
    aget-byte v8, p1, v8

    .line 127
    .line 128
    if-nez v8, :cond_5

    .line 129
    .line 130
    add-int/lit8 v7, v7, -0x1

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_5
    invoke-static {v2, v7}, Ljava/lang/Math;->max(II)I

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    div-int/2addr p0, v3

    .line 138
    invoke-static {v8, p0}, Ljava/lang/Math;->max(II)I

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    add-int/lit8 v8, v1, -0x1

    .line 143
    .line 144
    aget-byte v8, p1, v8

    .line 145
    .line 146
    and-int/lit16 v8, v8, 0xff

    .line 147
    .line 148
    array-length v9, p1

    .line 149
    sub-int/2addr v9, v1

    .line 150
    if-ne v8, v9, :cond_6

    .line 151
    .line 152
    add-int/lit8 v0, v0, 0x4

    .line 153
    .line 154
    add-int/2addr v0, v6

    .line 155
    if-ne v8, v0, :cond_6

    .line 156
    .line 157
    aget-byte v0, p1, v1

    .line 158
    .line 159
    if-ne v0, v3, :cond_6

    .line 160
    .line 161
    aget-byte v0, p1, v4

    .line 162
    .line 163
    if-ne v0, v3, :cond_6

    .line 164
    .line 165
    mul-int/lit8 v0, p0, 0x2

    .line 166
    .line 167
    new-array v1, v0, [B

    .line 168
    .line 169
    sub-int v5, v4, v2

    .line 170
    .line 171
    sub-int/2addr p0, v2

    .line 172
    invoke-static {p1, v5, v1, p0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 173
    .line 174
    .line 175
    add-int/2addr v4, v3

    .line 176
    add-int/2addr v4, v6

    .line 177
    sub-int/2addr v4, v7

    .line 178
    sub-int/2addr v0, v7

    .line 179
    invoke-static {p1, v4, v1, v0, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 180
    .line 181
    .line 182
    return-object v1

    .line 183
    :cond_6
    new-instance p0, Loh/g;

    .line 184
    .line 185
    invoke-direct {p0, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    throw p0

    .line 189
    :cond_7
    new-instance p0, Loh/g;

    .line 190
    .line 191
    invoke-direct {p0, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    throw p0

    .line 195
    :cond_8
    new-instance p0, Loh/g;

    .line 196
    .line 197
    invoke-direct {p0, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw p0
.end method
