.class public Lcom/auraudio/music/qr/decoder/EqV1Decoder;
.super Lcom/auraudio/music/qr/QrManager$AbsDecoder;
.source "SourceFile"


# annotations
.annotation runtime Lcom/auraudio/music/qr/annotation/QrImpl;
    id = "hiby://plg_eq/v1/"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/qr/QrManager$AbsDecoder;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "hiby://plg_eq/v1/"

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
    .locals 10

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
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Base64;->decode(Ljava/lang/String;)[B

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 v0, 0x0

    .line 22
    aget-byte v1, p1, v0

    .line 23
    .line 24
    and-int/lit16 v1, v1, 0xff

    .line 25
    .line 26
    new-array v2, v1, [B

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    invoke-static {p1, v3, v2, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    add-int/2addr v3, v1

    .line 33
    add-int/lit8 v1, v1, 0x2

    .line 34
    .line 35
    aget-byte v3, p1, v3

    .line 36
    .line 37
    and-int/lit16 v3, v3, 0xff

    .line 38
    .line 39
    new-array v4, v3, [B

    .line 40
    .line 41
    invoke-static {p1, v1, v4, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 42
    .line 43
    .line 44
    add-int/2addr v1, v3

    .line 45
    add-int/lit8 v3, v1, 0x1

    .line 46
    .line 47
    aget-byte v1, p1, v1

    .line 48
    .line 49
    and-int/lit16 v1, v1, 0xff

    .line 50
    .line 51
    new-array v5, v1, [B

    .line 52
    .line 53
    invoke-static {p1, v3, v5, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 54
    .line 55
    .line 56
    add-int/2addr v3, v1

    .line 57
    add-int/lit8 v1, v3, 0x1

    .line 58
    .line 59
    aget-byte v3, p1, v3

    .line 60
    .line 61
    and-int/lit16 v3, v3, 0xff

    .line 62
    .line 63
    new-array v6, v3, [F

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    :goto_0
    if-ge v7, v3, :cond_0

    .line 67
    .line 68
    const/4 v8, 0x4

    .line 69
    new-array v9, v8, [B

    .line 70
    .line 71
    invoke-static {p1, v1, v9, v0, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 72
    .line 73
    .line 74
    add-int/2addr v1, v8

    .line 75
    invoke-static {v9}, Lcom/hiby/music/sdk/util/ByteUtil;->convertToFloat([B)F

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    aput v8, v6, v7

    .line 80
    .line 81
    add-int/lit8 v7, v7, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    new-instance p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 85
    .line 86
    invoke-direct {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v0, Ljava/lang/String;

    .line 90
    .line 91
    invoke-direct {v0, v2}, Ljava/lang/String;-><init>([B)V

    .line 92
    .line 93
    .line 94
    iput-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 95
    .line 96
    new-instance v0, Ljava/lang/String;

    .line 97
    .line 98
    invoke-direct {v0, v4}, Ljava/lang/String;-><init>([B)V

    .line 99
    .line 100
    .line 101
    iput-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 102
    .line 103
    new-instance v0, Ljava/lang/String;

    .line 104
    .line 105
    invoke-direct {v0, v5}, Ljava/lang/String;-><init>([B)V

    .line 106
    .line 107
    .line 108
    iput-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 109
    .line 110
    iput-object v6, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 111
    .line 112
    return-object p1

    .line 113
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 114
    .line 115
    const-string v0, "str is null"

    .line 116
    .line 117
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p1
.end method
