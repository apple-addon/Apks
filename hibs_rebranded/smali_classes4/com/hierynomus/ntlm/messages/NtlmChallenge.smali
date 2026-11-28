.class public Lcom/hierynomus/ntlm/messages/NtlmChallenge;
.super Lcom/hierynomus/ntlm/messages/NtlmPacket;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/slf4j/Logger;


# instance fields
.field private negotiateFlags:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;",
            ">;"
        }
    .end annotation
.end field

.field private rawTargetInfo:[B

.field private serverChallenge:[B

.field private targetInfo:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/hierynomus/ntlm/messages/AvId;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private targetInfoBufferOffset:I

.field private targetInfoLen:I

.field private targetName:Ljava/lang/String;

.field private targetNameBufferOffset:I

.field private targetNameLen:I

.field private version:Lcom/hierynomus/ntlm/messages/WindowsVersion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->logger:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hierynomus/ntlm/messages/NtlmPacket;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfo:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method private readTargetInfo(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfoLen:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfoBufferOffset:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos(I)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfoLen:I

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readRawBytes(I)[B

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->rawTargetInfo:[B

    .line 17
    .line 18
    iget v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfoBufferOffset:I

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos(I)V

    .line 21
    .line 22
    .line 23
    :goto_0
    :pswitch_0
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    int-to-long v1, v0

    .line 28
    const-class v3, Lcom/hierynomus/ntlm/messages/AvId;

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-static {v1, v2, v3, v4}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->valueOf(JLjava/lang/Class;Lcom/hierynomus/protocol/commons/EnumWithValue;)Lcom/hierynomus/protocol/commons/EnumWithValue;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lcom/hierynomus/ntlm/messages/AvId;

    .line 36
    .line 37
    sget-object v2, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->logger:Lorg/slf4j/Logger;

    .line 38
    .line 39
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v3, "NTLM channel contains {}({}) TargetInfo"

    .line 44
    .line 45
    invoke-interface {v2, v3, v1, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    sget-object v2, Lcom/hierynomus/ntlm/messages/NtlmChallenge$1;->$SwitchMap$com$hierynomus$ntlm$messages$AvId:[I

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    aget v2, v2, v3

    .line 59
    .line 60
    packed-switch v2, :pswitch_data_0

    .line 61
    .line 62
    .line 63
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    new-instance v0, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v2, "Encountered unhandled AvId: "

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p1

    .line 86
    :pswitch_1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfo:Ljava/util/Map;

    .line 87
    .line 88
    invoke-static {p1}, Lcom/hierynomus/msdtyp/MsDataTypes;->readFileTime(Lcom/hierynomus/protocol/commons/buffer/Buffer;)Lcom/hierynomus/msdtyp/FileTime;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :pswitch_2
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfo:Ljava/util/Map;

    .line 97
    .line 98
    sget-object v2, Lcom/hierynomus/protocol/commons/buffer/Endian;->LE:Lcom/hierynomus/protocol/commons/buffer/Endian;

    .line 99
    .line 100
    invoke-virtual {p1, v2}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32(Lcom/hierynomus/protocol/commons/buffer/Endian;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v2

    .line 104
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :pswitch_3
    iget-object v2, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfo:Ljava/util/Map;

    .line 113
    .line 114
    sget-object v3, Lcom/hierynomus/protocol/commons/Charsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 115
    .line 116
    div-int/lit8 v0, v0, 0x2

    .line 117
    .line 118
    invoke-virtual {p1, v3, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readString(Ljava/nio/charset/Charset;I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_0
    :pswitch_4
    return-void

    .line 127
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private readTargetInfoFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->negotiateFlags:Ljava/util/EnumSet;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;->NTLMSSP_NEGOTIATE_TARGET_INFO:Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfoLen:I

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32AsInt()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfoBufferOffset:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/16 v0, 0x8

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method private readTargetName(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetNameLen:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetNameBufferOffset:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos(I)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/hierynomus/protocol/commons/Charsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 11
    .line 12
    iget v1, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetNameLen:I

    .line 13
    .line 14
    div-int/lit8 v1, v1, 0x2

    .line 15
    .line 16
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readString(Ljava/nio/charset/Charset;I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetName:Ljava/lang/String;

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private readTargetNameFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetNameLen:I

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32AsInt()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetNameBufferOffset:I

    .line 16
    .line 17
    return-void
.end method

.method private readVersion(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->negotiateFlags:Ljava/util/EnumSet;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;->NTLMSSP_NEGOTIATE_VERSION:Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/hierynomus/ntlm/messages/WindowsVersion;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/hierynomus/ntlm/messages/WindowsVersion;->readFrom(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->version:Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 21
    .line 22
    sget-object v0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->logger:Lorg/slf4j/Logger;

    .line 23
    .line 24
    const-string v1, "Windows version = {}"

    .line 25
    .line 26
    invoke-interface {v0, v1, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/16 v0, 0x8

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method


# virtual methods
.method public getAvPairObject(Lcom/hierynomus/ntlm/messages/AvId;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfo:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getAvPairString(Lcom/hierynomus/ntlm/messages/AvId;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetInfo:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public getNegotiateFlags()Ljava/util/EnumSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/EnumSet<",
            "Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->negotiateFlags:Ljava/util/EnumSet;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerChallenge()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->serverChallenge:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getTargetInfo()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->rawTargetInfo:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getTargetName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->targetName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersion()Lcom/hierynomus/ntlm/messages/WindowsVersion;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->version:Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 2
    .line 3
    return-object v0
.end method

.method public read(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/hierynomus/protocol/commons/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    const/16 v1, 0x8

    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readString(Ljava/nio/charset/Charset;I)Ljava/lang/String;

    .line 3
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32()J

    .line 4
    invoke-direct {p0, p1}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->readTargetNameFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    .line 5
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32()J

    move-result-wide v2

    const-class v0, Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;

    invoke-static {v2, v3, v0}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->toEnumSet(JLjava/lang/Class;)Ljava/util/EnumSet;

    move-result-object v0

    iput-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->negotiateFlags:Ljava/util/EnumSet;

    .line 6
    invoke-virtual {p1, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readRawBytes(I)[B

    move-result-object v0

    iput-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->serverChallenge:[B

    .line 7
    invoke-virtual {p1, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 8
    invoke-direct {p0, p1}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->readTargetInfoFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    .line 9
    invoke-direct {p0, p1}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->readVersion(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    .line 10
    invoke-direct {p0, p1}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->readTargetName(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    .line 11
    invoke-direct {p0, p1}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->readTargetInfo(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    return-void
.end method

.method public bridge synthetic read(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    invoke-virtual {p0, p1}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->read(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    return-void
.end method
