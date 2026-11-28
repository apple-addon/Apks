.class public final Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field public A:I

.field public B:I

.field public H:J

.field public K:J

.field public P:J

.field public X:I

.field public x:I

.field public y:I

.field public Р:J

.field public р:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/f52;

    .line 2
    .line 3
    const/16 v1, 0xf

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/f52;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "{mCodecConfig:{codecName:"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    const/16 v0, 0x2c

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    const/16 v2, 0x19

    .line 22
    .line 23
    invoke-static {p1, v0, v2, v1}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, -0x1

    .line 28
    if-eq v0, v1, :cond_2

    .line 29
    .line 30
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const/16 v1, 0x40

    .line 46
    .line 47
    if-ge v0, v1, :cond_2

    .line 48
    .line 49
    iput-object p1, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->р:Ljava/lang/String;

    .line 50
    .line 51
    :cond_2
    :goto_0
    return-void
.end method

.method public final describeContents()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 7
    .line 8
    iget v0, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 9
    .line 10
    iget v2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 11
    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    iget v0, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->A:I

    .line 15
    .line 16
    iget v2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->A:I

    .line 17
    .line 18
    if-ne v0, v2, :cond_0

    .line 19
    .line 20
    iget v0, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 21
    .line 22
    iget v2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 23
    .line 24
    if-ne v0, v2, :cond_0

    .line 25
    .line 26
    iget v0, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 27
    .line 28
    iget v2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 29
    .line 30
    if-ne v0, v2, :cond_0

    .line 31
    .line 32
    iget v0, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 33
    .line 34
    iget v2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 35
    .line 36
    if-ne v0, v2, :cond_0

    .line 37
    .line 38
    iget-wide v2, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->K:J

    .line 39
    .line 40
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->K:J

    .line 41
    .line 42
    cmp-long v0, v2, v4

    .line 43
    .line 44
    if-nez v0, :cond_0

    .line 45
    .line 46
    iget-wide v2, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->H:J

    .line 47
    .line 48
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->H:J

    .line 49
    .line 50
    cmp-long v0, v2, v4

    .line 51
    .line 52
    if-nez v0, :cond_0

    .line 53
    .line 54
    iget-wide v2, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->Р:J

    .line 55
    .line 56
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->Р:J

    .line 57
    .line 58
    cmp-long v0, v2, v4

    .line 59
    .line 60
    if-nez v0, :cond_0

    .line 61
    .line 62
    iget-wide v2, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->P:J

    .line 63
    .line 64
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->P:J

    .line 65
    .line 66
    cmp-long p1, v2, v4

    .line 67
    .line 68
    if-nez p1, :cond_0

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    return p1

    .line 72
    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 11

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->A:I

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget v2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 14
    .line 15
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget v3, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 20
    .line 21
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget v4, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 26
    .line 27
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    iget-wide v5, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->K:J

    .line 32
    .line 33
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    iget-wide v6, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->H:J

    .line 38
    .line 39
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    iget-wide v7, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->Р:J

    .line 44
    .line 45
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    iget-wide v8, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->P:J

    .line 50
    .line 51
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    const/16 v9, 0x9

    .line 56
    .line 57
    new-array v9, v9, [Ljava/lang/Object;

    .line 58
    .line 59
    const/4 v10, 0x0

    .line 60
    aput-object v0, v9, v10

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    aput-object v1, v9, v0

    .line 64
    .line 65
    const/4 v0, 0x2

    .line 66
    aput-object v2, v9, v0

    .line 67
    .line 68
    const/4 v0, 0x3

    .line 69
    aput-object v3, v9, v0

    .line 70
    .line 71
    const/4 v0, 0x4

    .line 72
    aput-object v4, v9, v0

    .line 73
    .line 74
    const/4 v0, 0x5

    .line 75
    aput-object v5, v9, v0

    .line 76
    .line 77
    const/4 v0, 0x6

    .line 78
    aput-object v6, v9, v0

    .line 79
    .line 80
    const/4 v0, 0x7

    .line 81
    aput-object v7, v9, v0

    .line 82
    .line 83
    const/16 v0, 0x8

    .line 84
    .line 85
    aput-object v8, v9, v0

    .line 86
    .line 87
    invoke-static {v9}, Lj$/util/Objects;->hash([Ljava/lang/Object;)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 4
    .line 5
    const-string v2, "NONE"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    move-object v4, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object v4, v3

    .line 13
    :goto_0
    const/4 v5, 0x1

    .line 14
    and-int/2addr v1, v5

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    const-string v1, "44100"

    .line 18
    .line 19
    invoke-static {v4, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    :cond_1
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 24
    .line 25
    and-int/lit8 v1, v1, 0x2

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    const-string v1, "48000"

    .line 30
    .line 31
    invoke-static {v4, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    :cond_2
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 36
    .line 37
    and-int/lit8 v1, v1, 0x4

    .line 38
    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    const-string v1, "88200"

    .line 42
    .line 43
    invoke-static {v4, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    :cond_3
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 48
    .line 49
    and-int/lit8 v1, v1, 0x8

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    const-string v1, "96000"

    .line 54
    .line 55
    invoke-static {v4, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    :cond_4
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 60
    .line 61
    and-int/lit8 v1, v1, 0x10

    .line 62
    .line 63
    if-eqz v1, :cond_5

    .line 64
    .line 65
    const-string v1, "176400"

    .line 66
    .line 67
    invoke-static {v4, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    :cond_5
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 72
    .line 73
    and-int/lit8 v1, v1, 0x20

    .line 74
    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    const-string v1, "192000"

    .line 78
    .line 79
    invoke-static {v4, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    :cond_6
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 84
    .line 85
    if-nez v1, :cond_7

    .line 86
    .line 87
    move-object v6, v2

    .line 88
    goto :goto_1

    .line 89
    :cond_7
    move-object v6, v3

    .line 90
    :goto_1
    and-int/2addr v1, v5

    .line 91
    if-eqz v1, :cond_8

    .line 92
    .line 93
    const-string v1, "16"

    .line 94
    .line 95
    invoke-static {v6, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    :cond_8
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 100
    .line 101
    and-int/lit8 v1, v1, 0x2

    .line 102
    .line 103
    if-eqz v1, :cond_9

    .line 104
    .line 105
    const-string v1, "24"

    .line 106
    .line 107
    invoke-static {v6, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    :cond_9
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 112
    .line 113
    and-int/lit8 v1, v1, 0x4

    .line 114
    .line 115
    if-eqz v1, :cond_a

    .line 116
    .line 117
    const-string v1, "32"

    .line 118
    .line 119
    invoke-static {v6, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    :cond_a
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 124
    .line 125
    if-nez v1, :cond_b

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_b
    move-object v2, v3

    .line 129
    :goto_2
    and-int/2addr v1, v5

    .line 130
    if-eqz v1, :cond_c

    .line 131
    .line 132
    const-string v1, "MONO"

    .line 133
    .line 134
    invoke-static {v2, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    :cond_c
    iget v1, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 139
    .line 140
    and-int/lit8 v1, v1, 0x2

    .line 141
    .line 142
    if-eqz v1, :cond_d

    .line 143
    .line 144
    const-string v1, "STEREO"

    .line 145
    .line 146
    invoke-static {v2, v1}, Lׅ/s11;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    :cond_d
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->В()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    iget v3, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 155
    .line 156
    iget v7, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->A:I

    .line 157
    .line 158
    iget v8, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 159
    .line 160
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    new-array v9, v5, [Ljava/lang/Object;

    .line 165
    .line 166
    const/4 v10, 0x0

    .line 167
    aput-object v8, v9, v10

    .line 168
    .line 169
    invoke-static {v9, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    const-string v9, "0x%x"

    .line 174
    .line 175
    invoke-static {v9, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    iget v11, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 180
    .line 181
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    new-array v12, v5, [Ljava/lang/Object;

    .line 186
    .line 187
    aput-object v11, v12, v10

    .line 188
    .line 189
    invoke-static {v12, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    invoke-static {v9, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v11

    .line 197
    iget v12, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 198
    .line 199
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v12

    .line 203
    new-array v13, v5, [Ljava/lang/Object;

    .line 204
    .line 205
    aput-object v12, v13, v10

    .line 206
    .line 207
    invoke-static {v13, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-static {v9, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    iget-wide v9, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->K:J

    .line 216
    .line 217
    iget-wide v12, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->H:J

    .line 218
    .line 219
    iget-wide v14, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->Р:J

    .line 220
    .line 221
    move-wide/from16 v16, v14

    .line 222
    .line 223
    iget-wide v14, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->P:J

    .line 224
    .line 225
    new-instance v0, Ljava/lang/StringBuilder;

    .line 226
    .line 227
    move-wide/from16 v18, v14

    .line 228
    .line 229
    const-string v14, "{codecName:"

    .line 230
    .line 231
    invoke-direct {v0, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    const-string v1, ",mCodecType:"

    .line 238
    .line 239
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    const-string v1, ",mCodecPriority:"

    .line 246
    .line 247
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    const-string v1, ",mSampleRate:"

    .line 254
    .line 255
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    const-string v1, "("

    .line 262
    .line 263
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    const-string v3, "),mBitsPerSample:"

    .line 267
    .line 268
    invoke-static {v0, v4, v3, v11, v1}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    const-string v3, "),mChannelMode:"

    .line 272
    .line 273
    invoke-static {v0, v6, v3, v5, v1}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    const-string v1, "),mCodecSpecific1:"

    .line 280
    .line 281
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    const-string v1, ",mCodecSpecific2:"

    .line 288
    .line 289
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    const-string v1, ",mCodecSpecific3:"

    .line 296
    .line 297
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    move-wide/from16 v1, v16

    .line 301
    .line 302
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    const-string v1, ",mCodecSpecific4:"

    .line 306
    .line 307
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    move-wide/from16 v1, v18

    .line 311
    .line 312
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    const-string v1, "}"

    .line 316
    .line 317
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    iget p2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->A:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget p2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget p2, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->K:J

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 29
    .line 30
    .line 31
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->H:J

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 34
    .line 35
    .line 36
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->Р:J

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 39
    .line 40
    .line 41
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->P:J

    .line 42
    .line 43
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final В()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->р:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget v0, p0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 7
    .line 8
    const v1, 0xf4240

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x1a

    .line 12
    .line 13
    const-string v3, "LHDC/HWA"

    .line 14
    .line 15
    if-eq v0, v1, :cond_6

    .line 16
    .line 17
    const-string v1, "LDAC"

    .line 18
    .line 19
    const-string v4, "SSC"

    .line 20
    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    packed-switch v0, :pswitch_data_1

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_0
    sget-boolean v1, Lׅ/p31;->x:Z

    .line 29
    .line 30
    if-eqz v1, :cond_7

    .line 31
    .line 32
    return-object v3

    .line 33
    :pswitch_1
    sget-boolean v1, Lׅ/p31;->В:Z

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    return-object v4

    .line 38
    :cond_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 39
    .line 40
    const/16 v2, 0x1d

    .line 41
    .line 42
    if-lt v1, v2, :cond_7

    .line 43
    .line 44
    const-string v0, "aptX TWS+"

    .line 45
    .line 46
    return-object v0

    .line 47
    :pswitch_2
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 52
    .line 53
    const/16 v1, 0x1c

    .line 54
    .line 55
    if-lt v0, v1, :cond_2

    .line 56
    .line 57
    return-object v4

    .line 58
    :cond_2
    const-string v0, "SSHD"

    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 62
    .line 63
    if-lt v0, v2, :cond_4

    .line 64
    .line 65
    sget-boolean v2, Lׅ/p31;->А:Z

    .line 66
    .line 67
    if-eqz v2, :cond_4

    .line 68
    .line 69
    return-object v3

    .line 70
    :cond_4
    const/16 v2, 0x21

    .line 71
    .line 72
    if-lt v0, v2, :cond_5

    .line 73
    .line 74
    const-string v0, "LC3"

    .line 75
    .line 76
    return-object v0

    .line 77
    :cond_5
    :pswitch_3
    return-object v1

    .line 78
    :pswitch_4
    const-string v0, "aptX HD"

    .line 79
    .line 80
    return-object v0

    .line 81
    :pswitch_5
    const-string v0, "aptX"

    .line 82
    .line 83
    return-object v0

    .line 84
    :pswitch_6
    const-string v0, "AAC"

    .line 85
    .line 86
    return-object v0

    .line 87
    :pswitch_7
    const-string v0, "SBC"

    .line 88
    .line 89
    return-object v0

    .line 90
    :cond_6
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 91
    .line 92
    if-lt v1, v2, :cond_7

    .line 93
    .line 94
    sget-boolean v1, Lׅ/p31;->А:Z

    .line 95
    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    return-object v3

    .line 99
    :cond_7
    :goto_0
    const-string v1, "Codec("

    .line 100
    .line 101
    const-string v2, ")"

    .line 102
    .line 103
    invoke-static {v0, v1, v2}, Lׅ/hw1;->y(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    return-object v0

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    :pswitch_data_1
    .packed-switch 0x9
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
