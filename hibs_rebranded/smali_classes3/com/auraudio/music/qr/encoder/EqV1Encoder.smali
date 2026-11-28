.class public Lcom/auraudio/music/qr/encoder/EqV1Encoder;
.super Lcom/auraudio/music/qr/QrManager$AbsEncoder;
.source "SourceFile"


# annotations
.annotation runtime Lcom/auraudio/music/qr/annotation/QrImpl;
    id = "hiby://plg_eq/v1/"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "hiby://plg_eq/v1/"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->id:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public generateContent([B)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->id:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Base64;->encode([B)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public toBytes(Ljava/lang/Object;)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-eqz p1, :cond_5

    .line 10
    .line 11
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const-string v2, ""

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    move-object v1, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 29
    .line 30
    :goto_1
    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    array-length v3, v1

    .line 35
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    move-object v1, v2

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 52
    .line 53
    :goto_2
    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    array-length v3, v1

    .line 58
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 62
    .line 63
    .line 64
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    iget-object v2, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 74
    .line 75
    :goto_3
    invoke-virtual {v2}, Ljava/lang/String;->getBytes()[B

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    array-length v2, v1

    .line 80
    invoke-virtual {v0, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 87
    .line 88
    array-length v1, p1

    .line 89
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 90
    .line 91
    .line 92
    array-length v1, p1

    .line 93
    const/4 v2, 0x0

    .line 94
    :goto_4
    if-ge v2, v1, :cond_4

    .line 95
    .line 96
    aget v3, p1, v2

    .line 97
    .line 98
    const/4 v4, 0x4

    .line 99
    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-virtual {v4, v3}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v0, v3}, Ljava/io/OutputStream;->write([B)V

    .line 112
    .line 113
    .line 114
    add-int/lit8 v2, v2, 0x1

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_4
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    return-object p1

    .line 125
    :cond_5
    new-instance p1, Ljava/lang/Exception;

    .line 126
    .line 127
    const-string v0, "eqData is null"

    .line 128
    .line 129
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p1
.end method
