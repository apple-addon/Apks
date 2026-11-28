.class public Lcom/auraudio/music/qr/decoder/PeqV1Decoder;
.super Lcom/auraudio/music/qr/QrManager$AbsDecoder;
.source "SourceFile"


# annotations
.annotation runtime Lcom/auraudio/music/qr/annotation/QrImpl;
    id = "hiby://plg_peq/v1/"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/qr/QrManager$AbsDecoder;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "hiby://plg_peq/v1/"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->id:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public canDecode(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->id:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onDecoded(Ljava/lang/String;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->id:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Base64;->decode(Ljava/lang/String;)[B

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 v1, 0x0

    .line 27
    aget-byte v2, p1, v1

    .line 28
    .line 29
    and-int/lit16 v2, v2, 0xff

    .line 30
    .line 31
    new-array v3, v2, [B

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    invoke-static {p1, v4, v3, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 35
    .line 36
    .line 37
    add-int/2addr v4, v2

    .line 38
    new-instance v5, Ljava/lang/String;

    .line 39
    .line 40
    invoke-direct {v5, v3}, Ljava/lang/String;-><init>([B)V

    .line 41
    .line 42
    .line 43
    iput-object v5, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 44
    .line 45
    add-int/lit8 v2, v2, 0x2

    .line 46
    .line 47
    aget-byte v3, p1, v4

    .line 48
    .line 49
    and-int/lit16 v3, v3, 0xff

    .line 50
    .line 51
    new-array v4, v3, [B

    .line 52
    .line 53
    invoke-static {p1, v2, v4, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 54
    .line 55
    .line 56
    add-int/2addr v2, v3

    .line 57
    new-instance v3, Ljava/lang/String;

    .line 58
    .line 59
    invoke-direct {v3, v4}, Ljava/lang/String;-><init>([B)V

    .line 60
    .line 61
    .line 62
    iput-object v3, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 63
    .line 64
    add-int/lit8 v3, v2, 0x1

    .line 65
    .line 66
    aget-byte v2, p1, v2

    .line 67
    .line 68
    and-int/lit16 v2, v2, 0xff

    .line 69
    .line 70
    new-array v4, v2, [B

    .line 71
    .line 72
    invoke-static {p1, v3, v4, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 73
    .line 74
    .line 75
    add-int/2addr v3, v2

    .line 76
    new-instance v2, Ljava/lang/String;

    .line 77
    .line 78
    invoke-direct {v2, v4}, Ljava/lang/String;-><init>([B)V

    .line 79
    .line 80
    .line 81
    iput-object v2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 82
    .line 83
    const/4 v2, 0x4

    .line 84
    new-array v4, v2, [B

    .line 85
    .line 86
    invoke-static {p1, v3, v4, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 87
    .line 88
    .line 89
    add-int/2addr v3, v2

    .line 90
    invoke-static {v4}, Lcom/hiby/music/sdk/util/ByteUtil;->convertToFloat([B)F

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    float-to-double v4, v4

    .line 95
    iput-wide v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 96
    .line 97
    new-instance v4, Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 103
    .line 104
    const/4 v5, 0x0

    .line 105
    :goto_0
    const/16 v6, 0xa

    .line 106
    .line 107
    if-ge v5, v6, :cond_0

    .line 108
    .line 109
    new-instance v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 110
    .line 111
    invoke-direct {v6}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    add-int/lit8 v7, v3, 0x1

    .line 118
    .line 119
    aget-byte v8, p1, v3

    .line 120
    .line 121
    iput v8, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 122
    .line 123
    new-array v8, v2, [B

    .line 124
    .line 125
    invoke-static {p1, v7, v8, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 126
    .line 127
    .line 128
    add-int/lit8 v7, v3, 0x5

    .line 129
    .line 130
    invoke-static {v8}, Lcom/hiby/music/sdk/util/ByteUtil;->convertToFloat([B)F

    .line 131
    .line 132
    .line 133
    move-result v8

    .line 134
    float-to-double v8, v8

    .line 135
    iput-wide v8, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 136
    .line 137
    add-int/lit8 v8, v3, 0x6

    .line 138
    .line 139
    aget-byte v7, p1, v7

    .line 140
    .line 141
    iput v7, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 142
    .line 143
    new-array v7, v2, [B

    .line 144
    .line 145
    invoke-static {p1, v8, v7, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 146
    .line 147
    .line 148
    add-int/lit8 v8, v3, 0xa

    .line 149
    .line 150
    invoke-static {v7}, Lcom/hiby/music/sdk/util/ByteUtil;->convertToFloat([B)F

    .line 151
    .line 152
    .line 153
    move-result v7

    .line 154
    float-to-double v9, v7

    .line 155
    iput-wide v9, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 156
    .line 157
    new-array v7, v2, [B

    .line 158
    .line 159
    invoke-static {p1, v8, v7, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 160
    .line 161
    .line 162
    add-int/lit8 v3, v3, 0xe

    .line 163
    .line 164
    invoke-static {v7}, Lcom/hiby/music/sdk/util/ByteUtil;->convertToFloat([B)F

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    float-to-double v7, v7

    .line 169
    iput-wide v7, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 170
    .line 171
    add-int/lit8 v5, v5, 0x1

    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_0
    return-object v0

    .line 175
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 176
    .line 177
    const-string v0, "str is null"

    .line 178
    .line 179
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw p1
.end method
