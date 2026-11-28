.class public final Lt4/m;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Z

.field public final b:Ljava/lang/String;

.field public final c:LZ3/M$a;

.field public final d:I

.field public final e:[B


# direct methods
.method public constructor <init>(ZLjava/lang/String;I[BII[B)V
    .locals 7

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez p3, :cond_0

    .line 8
    .line 9
    move v3, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v3, v1

    .line 12
    :goto_0
    if-nez p7, :cond_1

    .line 13
    .line 14
    move v4, v2

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v4, v1

    .line 17
    :goto_1
    xor-int/2addr v3, v4

    .line 18
    invoke-static {v3}, LF3/m;->n(Z)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v4, "TrackEncryptionBox() isEncrypted: "

    .line 24
    .line 25
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v4, " schemeType: "

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v4, " perSampleIvSize: "

    .line 40
    .line 41
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v4, " keyIdSize: "

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    array-length v4, p4

    .line 53
    const-string v5, " defaultEncryptedBlocks: "

    .line 54
    .line 55
    const-string v6, " defaultClearBlocks: "

    .line 56
    .line 57
    invoke-static {v3, v4, v5, p5, v6}, LI3/d;->f(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, p6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v4, " defaultInitializationVector: "

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    if-eqz p7, :cond_2

    .line 69
    .line 70
    invoke-static {p7}, LC3/d0;->c0([B)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    const-string v4, "-1"

    .line 76
    .line 77
    :goto_2
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-static {v3}, LC3/x;->b(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iput-boolean p1, p0, Lt4/m;->a:Z

    .line 88
    .line 89
    iput-object p2, p0, Lt4/m;->b:Ljava/lang/String;

    .line 90
    .line 91
    iput p3, p0, Lt4/m;->d:I

    .line 92
    .line 93
    iput-object p7, p0, Lt4/m;->e:[B

    .line 94
    .line 95
    new-instance p1, LZ3/M$a;

    .line 96
    .line 97
    if-nez p2, :cond_3

    .line 98
    .line 99
    :goto_3
    :pswitch_0
    move v0, v2

    .line 100
    goto :goto_6

    .line 101
    :cond_3
    const/4 p3, -0x1

    .line 102
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 103
    .line 104
    .line 105
    move-result p7

    .line 106
    sparse-switch p7, :sswitch_data_0

    .line 107
    .line 108
    .line 109
    :goto_4
    move v1, p3

    .line 110
    goto :goto_5

    .line 111
    :sswitch_0
    const-string p7, "cens"

    .line 112
    .line 113
    invoke-virtual {p2, p7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p7

    .line 117
    if-nez p7, :cond_4

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_4
    const/4 v1, 0x3

    .line 121
    goto :goto_5

    .line 122
    :sswitch_1
    const-string p7, "cenc"

    .line 123
    .line 124
    invoke-virtual {p2, p7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p7

    .line 128
    if-nez p7, :cond_5

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_5
    move v1, v0

    .line 132
    goto :goto_5

    .line 133
    :sswitch_2
    const-string p7, "cbcs"

    .line 134
    .line 135
    invoke-virtual {p2, p7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result p7

    .line 139
    if-nez p7, :cond_6

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_6
    move v1, v2

    .line 143
    goto :goto_5

    .line 144
    :sswitch_3
    const-string p7, "cbc1"

    .line 145
    .line 146
    invoke-virtual {p2, p7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result p7

    .line 150
    if-nez p7, :cond_7

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_7
    :goto_5
    packed-switch v1, :pswitch_data_0

    .line 154
    .line 155
    .line 156
    new-instance p3, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    const-string p7, "Unsupported protection scheme type \'"

    .line 159
    .line 160
    invoke-direct {p3, p7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string p2, "\'. Assuming AES-CTR crypto mode."

    .line 167
    .line 168
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    invoke-static {p2}, LC3/x;->g(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    goto :goto_3

    .line 179
    :goto_6
    :pswitch_1
    invoke-direct {p1, v0, p4, p5, p6}, LZ3/M$a;-><init>(I[BII)V

    .line 180
    .line 181
    .line 182
    iput-object p1, p0, Lt4/m;->c:LZ3/M$a;

    .line 183
    .line 184
    return-void

    .line 185
    :sswitch_data_0
    .sparse-switch
        0x2e7ccd -> :sswitch_3
        0x2e7d0f -> :sswitch_2
        0x2e8997 -> :sswitch_1
        0x2e89a7 -> :sswitch_0
    .end sparse-switch

    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
