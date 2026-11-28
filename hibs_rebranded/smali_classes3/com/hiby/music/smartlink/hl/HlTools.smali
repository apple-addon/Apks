.class public Lcom/hiby/music/smartlink/hl/HlTools;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static initDataList(IZ)[B
    .locals 2

    .line 1
    shr-int/lit8 v0, p0, 0x10

    .line 2
    .line 3
    const v1, 0xffff

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    and-int/2addr p0, v1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_0
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceScanControlIn(I)[B

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_1
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceDeviceConfigIn(I)[B

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :pswitch_2
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceMediaListInfoIn(I)[B

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_3
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceMediaControlIn(I)[B

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_4
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceMediaInfoIn(I)[B

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :pswitch_5
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceDeviceInfoIn(I)[B

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :pswitch_6
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceSdpIn(I)[B

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_0
    packed-switch v0, :pswitch_data_1

    .line 50
    .line 51
    .line 52
    :goto_0
    const/4 p0, 0x0

    .line 53
    return-object p0

    .line 54
    :pswitch_7
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceScanControlOut(I)[B

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :pswitch_8
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceDeviceConfigOut(I)[B

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :pswitch_9
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceMediaListInfoOut(I)[B

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :pswitch_a
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceMediaControlOut(I)[B

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :pswitch_b
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceMediaInfoOut(I)[B

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :pswitch_c
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceDeviceInfoOut(I)[B

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :pswitch_d
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/HlTools;->initServiceSdpOut(I)[B

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
    :pswitch_data_0
    .packed-switch 0xc500
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    :pswitch_data_1
    .packed-switch 0xc500
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch
.end method

.method private static initServiceDeviceConfigIn(I)[B
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    const/16 v1, 0x1401

    .line 3
    .line 4
    if-eq p0, v1, :cond_1

    .line 5
    .line 6
    const/16 v1, 0x1402

    .line 7
    .line 8
    if-eq p0, v1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-array p0, v0, [B

    .line 13
    .line 14
    fill-array-data p0, :array_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p0, 0x1

    .line 19
    new-array p0, p0, [B

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    aput-byte v0, p0, v1

    .line 23
    .line 24
    :goto_0
    return-object p0

    .line 25
    :array_0
    .array-data 1
        0x2t
        0x2t
    .end array-data
.end method

.method private static initServiceDeviceConfigOut(I)[B
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    const/16 v1, 0x1401

    .line 3
    .line 4
    const/16 v2, 0xf

    .line 5
    .line 6
    if-eq p0, v1, :cond_1

    .line 7
    .line 8
    const/16 v0, 0x1402

    .line 9
    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x1

    .line 15
    new-array p0, p0, [B

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    aput-byte v2, p0, v0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    new-array p0, v0, [B

    .line 22
    .line 23
    fill-array-data p0, :array_0

    .line 24
    .line 25
    .line 26
    :goto_0
    return-object p0

    .line 27
    :array_0
    .array-data 1
        0xft
        0x2t
    .end array-data
.end method

.method private static initServiceDeviceInfoIn(I)[B
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0xe

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_0

    .line 10
    :pswitch_0
    new-array p0, v1, [B

    .line 11
    .line 12
    aput-byte v2, p0, v0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_1
    new-array p0, v1, [B

    .line 16
    .line 17
    aput-byte v2, p0, v0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_2
    new-array p0, v1, [B

    .line 21
    .line 22
    aput-byte v2, p0, v0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_3
    new-array p0, v1, [B

    .line 26
    .line 27
    aput-byte v2, p0, v0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_4
    new-array p0, v1, [B

    .line 31
    .line 32
    aput-byte v2, p0, v0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_5
    new-array p0, v1, [B

    .line 36
    .line 37
    aput-byte v2, p0, v0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_6
    new-array p0, v1, [B

    .line 41
    .line 42
    aput-byte v2, p0, v0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :pswitch_7
    new-array p0, v1, [B

    .line 46
    .line 47
    aput-byte v2, p0, v0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_8
    new-array p0, v1, [B

    .line 51
    .line 52
    aput-byte v2, p0, v0

    .line 53
    .line 54
    :goto_0
    return-object p0

    .line 55
    :pswitch_data_0
    .packed-switch 0x1001
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static initServiceDeviceInfoOut(I)[B
    .locals 4

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x2

    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_0

    .line 10
    :pswitch_0
    new-array p0, v0, [B

    .line 11
    .line 12
    fill-array-data p0, :array_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_1
    new-array p0, v2, [B

    .line 17
    .line 18
    const/16 v0, 0xf

    .line 19
    .line 20
    aput-byte v0, p0, v1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :pswitch_2
    new-array p0, v2, [B

    .line 24
    .line 25
    aput-byte v3, p0, v1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_3
    new-array p0, v2, [B

    .line 29
    .line 30
    aput-byte v3, p0, v1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_4
    new-array p0, v2, [B

    .line 34
    .line 35
    aput-byte v3, p0, v1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :pswitch_5
    new-array p0, v2, [B

    .line 39
    .line 40
    aput-byte v3, p0, v1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_6
    new-array p0, v2, [B

    .line 44
    .line 45
    aput-byte v3, p0, v1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :pswitch_7
    new-array p0, v2, [B

    .line 49
    .line 50
    aput-byte v3, p0, v1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :pswitch_8
    new-array p0, v2, [B

    .line 54
    .line 55
    aput-byte v3, p0, v1

    .line 56
    .line 57
    :goto_0
    return-object p0

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x1001
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 60
    .line 61
    .line 62
    :array_0
    .array-data 1
        0xft
        0x4t
        0x4t
        0x4t
    .end array-data
.end method

.method private static initServiceMediaControlIn(I)[B
    .locals 6

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0xe

    .line 4
    .line 5
    const/4 v3, 0x3

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x2

    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :pswitch_0
    new-array p0, v5, [B

    .line 15
    .line 16
    fill-array-data p0, :array_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_1
    new-array p0, v5, [B

    .line 21
    .line 22
    fill-array-data p0, :array_1

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_2
    new-array p0, v5, [B

    .line 27
    .line 28
    fill-array-data p0, :array_2

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_3
    new-array p0, v1, [B

    .line 33
    .line 34
    aput-byte v5, p0, v4

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :pswitch_4
    new-array p0, v3, [B

    .line 38
    .line 39
    fill-array-data p0, :array_3

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_5
    new-array p0, v3, [B

    .line 44
    .line 45
    fill-array-data p0, :array_4

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :pswitch_6
    new-array p0, v0, [B

    .line 50
    .line 51
    fill-array-data p0, :array_5

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_7
    new-array p0, v3, [B

    .line 56
    .line 57
    fill-array-data p0, :array_6

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_8
    new-array p0, v5, [B

    .line 62
    .line 63
    fill-array-data p0, :array_7

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :pswitch_9
    new-array p0, v5, [B

    .line 68
    .line 69
    fill-array-data p0, :array_8

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_a
    new-array p0, v1, [B

    .line 74
    .line 75
    const/4 v0, 0x5

    .line 76
    aput-byte v0, p0, v4

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :pswitch_b
    new-array p0, v1, [B

    .line 80
    .line 81
    aput-byte v2, p0, v4

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :pswitch_c
    new-array p0, v1, [B

    .line 85
    .line 86
    aput-byte v2, p0, v4

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :pswitch_d
    new-array p0, v5, [B

    .line 90
    .line 91
    fill-array-data p0, :array_9

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :pswitch_e
    new-array p0, v1, [B

    .line 96
    .line 97
    aput-byte v3, p0, v4

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :pswitch_f
    new-array p0, v1, [B

    .line 101
    .line 102
    aput-byte v3, p0, v4

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :pswitch_10
    new-array p0, v1, [B

    .line 106
    .line 107
    aput-byte v3, p0, v4

    .line 108
    .line 109
    :goto_0
    return-object p0

    .line 110
    nop

    .line 111
    :pswitch_data_0
    .packed-switch 0x1201
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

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
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    :array_0
    .array-data 1
        0x4t
        0x4t
    .end array-data

    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    nop

    .line 155
    :array_1
    .array-data 1
        0x2t
        0x2t
    .end array-data

    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    nop

    .line 161
    :array_2
    .array-data 1
        0xct
        0x0t
    .end array-data

    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    nop

    .line 167
    :array_3
    .array-data 1
        0x2t
        0xct
        0x0t
    .end array-data

    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    :array_4
    .array-data 1
        0x2t
        0xct
        0x0t
    .end array-data

    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    :array_5
    .array-data 1
        0x2t
        0x2t
        0xct
        0x0t
    .end array-data

    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    :array_6
    .array-data 1
        0x2t
        0x2t
        0x2t
    .end array-data

    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    :array_7
    .array-data 1
        0x1t
        0x5t
    .end array-data

    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    nop

    .line 197
    :array_8
    .array-data 1
        0x2t
        0x5t
    .end array-data

    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    nop

    .line 203
    :array_9
    .array-data 1
        0x2t
        0x2t
    .end array-data
.end method

.method private static initServiceMediaControlOut(I)[B
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    const/16 v3, 0xf

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :pswitch_0
    new-array p0, v2, [B

    .line 12
    .line 13
    aput-byte v3, p0, v1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_1
    new-array p0, v2, [B

    .line 17
    .line 18
    aput-byte v3, p0, v1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_2
    new-array p0, v2, [B

    .line 22
    .line 23
    aput-byte v3, p0, v1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_3
    new-array p0, v2, [B

    .line 27
    .line 28
    aput-byte v3, p0, v1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_4
    new-array p0, v0, [B

    .line 32
    .line 33
    fill-array-data p0, :array_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :pswitch_5
    new-array p0, v0, [B

    .line 38
    .line 39
    fill-array-data p0, :array_1

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_6
    new-array p0, v2, [B

    .line 44
    .line 45
    aput-byte v3, p0, v1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :pswitch_7
    new-array p0, v2, [B

    .line 49
    .line 50
    aput-byte v3, p0, v1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :pswitch_8
    new-array p0, v2, [B

    .line 54
    .line 55
    aput-byte v3, p0, v1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :pswitch_9
    new-array p0, v2, [B

    .line 59
    .line 60
    aput-byte v3, p0, v1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :pswitch_a
    new-array p0, v2, [B

    .line 64
    .line 65
    aput-byte v3, p0, v1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :pswitch_b
    new-array p0, v2, [B

    .line 69
    .line 70
    aput-byte v3, p0, v1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_c
    new-array p0, v2, [B

    .line 74
    .line 75
    aput-byte v3, p0, v1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :pswitch_d
    new-array p0, v2, [B

    .line 79
    .line 80
    aput-byte v3, p0, v1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :pswitch_e
    new-array p0, v2, [B

    .line 84
    .line 85
    aput-byte v3, p0, v1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :pswitch_f
    new-array p0, v2, [B

    .line 89
    .line 90
    aput-byte v3, p0, v1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :pswitch_10
    new-array p0, v2, [B

    .line 94
    .line 95
    aput-byte v3, p0, v1

    .line 96
    .line 97
    :goto_0
    return-object p0

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x1201
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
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
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    :array_0
    .array-data 1
        0xft
        0xct
    .end array-data

    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    nop

    .line 143
    :array_1
    .array-data 1
        0xft
        0xct
    .end array-data
.end method

.method private static initServiceMediaInfoIn(I)[B
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0xe

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_0

    .line 10
    :pswitch_0
    new-array p0, v1, [B

    .line 11
    .line 12
    aput-byte v2, p0, v0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_1
    new-array p0, v1, [B

    .line 16
    .line 17
    aput-byte v2, p0, v0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_2
    new-array p0, v1, [B

    .line 21
    .line 22
    aput-byte v2, p0, v0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_3
    new-array p0, v1, [B

    .line 26
    .line 27
    aput-byte v2, p0, v0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_4
    new-array p0, v1, [B

    .line 31
    .line 32
    aput-byte v2, p0, v0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_5
    new-array p0, v1, [B

    .line 36
    .line 37
    aput-byte v2, p0, v0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_6
    new-array p0, v1, [B

    .line 41
    .line 42
    aput-byte v2, p0, v0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :pswitch_7
    new-array p0, v1, [B

    .line 46
    .line 47
    aput-byte v2, p0, v0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_8
    new-array p0, v1, [B

    .line 51
    .line 52
    aput-byte v2, p0, v0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_9
    new-array p0, v1, [B

    .line 56
    .line 57
    aput-byte v2, p0, v0

    .line 58
    .line 59
    :goto_0
    return-object p0

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x1101
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static initServiceMediaInfoOut(I)[B
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    const/16 v3, 0xf

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :pswitch_0
    new-array p0, v2, [B

    .line 12
    .line 13
    aput-byte v3, p0, v1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_1
    new-array p0, v0, [B

    .line 17
    .line 18
    fill-array-data p0, :array_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_2
    new-array p0, v2, [B

    .line 23
    .line 24
    const/16 v0, 0xa

    .line 25
    .line 26
    aput-byte v0, p0, v1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_3
    new-array p0, v0, [B

    .line 30
    .line 31
    fill-array-data p0, :array_1

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_4
    new-array p0, v2, [B

    .line 36
    .line 37
    aput-byte v0, p0, v1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_5
    new-array p0, v2, [B

    .line 41
    .line 42
    aput-byte v3, p0, v1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :pswitch_6
    new-array p0, v0, [B

    .line 46
    .line 47
    fill-array-data p0, :array_2

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :pswitch_7
    new-array p0, v2, [B

    .line 52
    .line 53
    aput-byte v3, p0, v1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :pswitch_8
    new-array p0, v2, [B

    .line 57
    .line 58
    aput-byte v3, p0, v1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_9
    new-array p0, v2, [B

    .line 62
    .line 63
    aput-byte v3, p0, v1

    .line 64
    .line 65
    :goto_0
    return-object p0

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x1101
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    :array_0
    .array-data 1
        0xft
        0x2t
    .end array-data

    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    nop

    .line 97
    :array_1
    .array-data 1
        0xft
        0x2t
    .end array-data

    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    nop

    .line 103
    :array_2
    .array-data 1
        0xft
        0x1t
    .end array-data
.end method

.method private static initServiceMediaListInfoIn(I)[B
    .locals 2

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :pswitch_0
    new-array p0, v1, [B

    .line 9
    .line 10
    fill-array-data p0, :array_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_1
    new-array p0, v1, [B

    .line 15
    .line 16
    fill-array-data p0, :array_1

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_2
    new-array p0, v0, [B

    .line 21
    .line 22
    fill-array-data p0, :array_2

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_3
    new-array p0, v0, [B

    .line 27
    .line 28
    fill-array-data p0, :array_3

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_4
    const/4 p0, 0x1

    .line 33
    new-array p0, p0, [B

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    aput-byte v1, p0, v0

    .line 37
    .line 38
    :goto_0
    return-object p0

    .line 39
    :pswitch_data_0
    .packed-switch 0x1301
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    :array_0
    .array-data 1
        0x2t
        0x2t
    .end array-data

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    nop

    .line 59
    :array_1
    .array-data 1
        0x2t
        0x2t
    .end array-data

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    nop

    .line 65
    :array_2
    .array-data 1
        0x2t
        0x5t
        0x5t
    .end array-data

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    :array_3
    .array-data 1
        0x2t
        0x5t
        0x5t
    .end array-data
.end method

.method private static initServiceMediaListInfoOut(I)[B
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    packed-switch p0, :pswitch_data_0

    .line 3
    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :pswitch_0
    new-array p0, v0, [B

    .line 8
    .line 9
    fill-array-data p0, :array_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_1
    new-array p0, v0, [B

    .line 14
    .line 15
    fill-array-data p0, :array_1

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_2
    new-array p0, v0, [B

    .line 20
    .line 21
    fill-array-data p0, :array_2

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_3
    new-array p0, v0, [B

    .line 26
    .line 27
    fill-array-data p0, :array_3

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_4
    const/4 p0, 0x1

    .line 32
    new-array p0, p0, [B

    .line 33
    .line 34
    const/16 v0, 0xf

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    aput-byte v0, p0, v1

    .line 38
    .line 39
    :goto_0
    return-object p0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x1301
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    :array_0
    .array-data 1
        0xft
        0xbt
    .end array-data

    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    nop

    .line 61
    :array_1
    .array-data 1
        0xft
        0xat
    .end array-data

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    nop

    .line 67
    :array_2
    .array-data 1
        0xft
        0x8t
    .end array-data

    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    nop

    .line 73
    :array_3
    .array-data 1
        0xft
        0x9t
    .end array-data
.end method

.method private static initServiceScanControlIn(I)[B
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x2

    .line 4
    packed-switch p0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    new-array p0, v1, [B

    .line 10
    .line 11
    const/16 v1, 0xe

    .line 12
    .line 13
    aput-byte v1, p0, v0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_1
    new-array p0, v1, [B

    .line 17
    .line 18
    aput-byte v2, p0, v0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_2
    new-array p0, v1, [B

    .line 22
    .line 23
    aput-byte v2, p0, v0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_3
    new-array p0, v1, [B

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    aput-byte v1, p0, v0

    .line 30
    .line 31
    :goto_0
    return-object p0

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x1501
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static initServiceScanControlOut(I)[B
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x2

    .line 4
    const/16 v3, 0xf

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :pswitch_0
    const/4 p0, 0x3

    .line 12
    new-array p0, p0, [B

    .line 13
    .line 14
    fill-array-data p0, :array_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :pswitch_1
    new-array p0, v1, [B

    .line 19
    .line 20
    aput-byte v3, p0, v0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :pswitch_2
    new-array p0, v1, [B

    .line 24
    .line 25
    aput-byte v3, p0, v0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_3
    new-array p0, v2, [B

    .line 29
    .line 30
    fill-array-data p0, :array_1

    .line 31
    .line 32
    .line 33
    :goto_0
    return-object p0

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x1501
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    :array_0
    .array-data 1
        0xft
        0x5t
        0x2t
    .end array-data

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    :array_1
    .array-data 1
        0xft
        0x2t
    .end array-data
.end method

.method private static initServiceSdpIn(I)[B
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x3

    .line 5
    if-eq p0, v3, :cond_4

    .line 6
    .line 7
    const/16 v0, 0xe

    .line 8
    .line 9
    const/4 v3, 0x4

    .line 10
    if-eq p0, v3, :cond_3

    .line 11
    .line 12
    const/4 v4, 0x5

    .line 13
    if-eq p0, v4, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x6

    .line 16
    if-eq p0, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x7

    .line 19
    if-eq p0, v0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-array p0, v2, [B

    .line 24
    .line 25
    const/16 v0, 0xd

    .line 26
    .line 27
    aput-byte v0, p0, v1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-array p0, v2, [B

    .line 31
    .line 32
    aput-byte v3, p0, v1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    new-array p0, v2, [B

    .line 36
    .line 37
    aput-byte v0, p0, v1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    new-array p0, v2, [B

    .line 41
    .line 42
    aput-byte v0, p0, v1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_4
    new-array p0, v0, [B

    .line 46
    .line 47
    fill-array-data p0, :array_0

    .line 48
    .line 49
    .line 50
    :goto_0
    return-object p0

    .line 51
    :array_0
    .array-data 1
        0x2t
        0x2t
    .end array-data
.end method

.method private static initServiceSdpOut(I)[B
    .locals 6

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    const/16 v3, 0xf

    .line 5
    .line 6
    if-eq p0, v0, :cond_4

    .line 7
    .line 8
    const/4 v4, 0x4

    .line 9
    if-eq p0, v4, :cond_3

    .line 10
    .line 11
    const/4 v4, 0x5

    .line 12
    const/4 v5, 0x6

    .line 13
    if-eq p0, v4, :cond_2

    .line 14
    .line 15
    const/4 v4, 0x7

    .line 16
    if-eq p0, v5, :cond_1

    .line 17
    .line 18
    if-eq p0, v4, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-array p0, v2, [B

    .line 23
    .line 24
    aput-byte v3, p0, v1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-array p0, v0, [B

    .line 28
    .line 29
    fill-array-data p0, :array_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 p0, 0x2

    .line 34
    new-array p0, p0, [B

    .line 35
    .line 36
    fill-array-data p0, :array_1

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    new-array p0, v2, [B

    .line 41
    .line 42
    aput-byte v3, p0, v1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_4
    new-array p0, v2, [B

    .line 46
    .line 47
    aput-byte v3, p0, v1

    .line 48
    .line 49
    :goto_0
    return-object p0

    .line 50
    nop

    .line 51
    :array_0
    .array-data 1
        0xft
        0x7t
        0x4t
    .end array-data

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    :array_1
    .array-data 1
        0xft
        0x6t
    .end array-data
.end method
