.class public Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;
.super Lcom/hierynomus/ntlm/messages/NtlmPacket;
.source "SourceFile"


# static fields
.field private static EMPTY:[B


# instance fields
.field private domainName:[B

.field private encryptedRandomSessionKey:[B

.field private lmResponse:[B

.field private mic:[B

.field private negotiateFlags:J

.field private ntResponse:[B

.field private useMic:Z

.field private userName:[B

.field private workstation:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    sput-object v0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->EMPTY:[B

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>([B[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;[BJZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hierynomus/ntlm/messages/NtlmPacket;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->ensureNotNull([B)[B

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->lmResponse:[B

    .line 9
    .line 10
    invoke-direct {p0, p2}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->ensureNotNull([B)[B

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->ntResponse:[B

    .line 15
    .line 16
    invoke-direct {p0, p3}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->ensureNotNull(Ljava/lang/String;)[B

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->userName:[B

    .line 21
    .line 22
    invoke-direct {p0, p4}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->ensureNotNull(Ljava/lang/String;)[B

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->domainName:[B

    .line 27
    .line 28
    invoke-direct {p0, p5}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->ensureNotNull(Ljava/lang/String;)[B

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->workstation:[B

    .line 33
    .line 34
    invoke-direct {p0, p6}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->ensureNotNull([B)[B

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->encryptedRandomSessionKey:[B

    .line 39
    .line 40
    iput-wide p7, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->negotiateFlags:J

    .line 41
    .line 42
    iput-boolean p9, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->useMic:Z

    .line 43
    .line 44
    return-void
.end method

.method private ensureNotNull(Ljava/lang/String;)[B
    .locals 0

    if-eqz p1, :cond_0

    .line 2
    invoke-static {p1}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->unicode(Ljava/lang/String;)[B

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->EMPTY:[B

    :goto_0
    return-object p1
.end method

.method private ensureNotNull([B)[B
    .locals 0

    if-eqz p1, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    sget-object p1, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->EMPTY:[B

    :goto_0
    return-object p1
.end method

.method private writeOffsettedByteArrayFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;[BI)I
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    sget-object p2, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->EMPTY:[B

    .line 5
    .line 6
    :goto_0
    array-length v0, p2

    .line 7
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 8
    .line 9
    .line 10
    array-length v0, p2

    .line 11
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 12
    .line 13
    .line 14
    int-to-long v0, p3

    .line 15
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 16
    .line 17
    .line 18
    array-length p1, p2

    .line 19
    add-int/2addr p3, p1

    .line 20
    return p3
.end method


# virtual methods
.method public getVersion()[B
    .locals 2

    .line 1
    new-instance v0, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/protocol/commons/buffer/Endian;->LE:Lcom/hierynomus/protocol/commons/buffer/Endian;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;-><init>(Lcom/hierynomus/protocol/commons/buffer/Endian;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    invoke-virtual {v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putByte(B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putByte(B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x1db0

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    new-array v1, v1, [B

    .line 23
    .line 24
    fill-array-data v1, :array_0

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 28
    .line 29
    .line 30
    const/16 v1, 0xf

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putByte(B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->getCompactData()[B

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0

    .line 40
    nop

    .line 41
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public setMic([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->mic:[B

    .line 2
    .line 3
    return-void
.end method

.method public write(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V
    .locals 1

    .line 2
    invoke-virtual {p0, p1}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->writeAutentificateMessage(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    .line 3
    iget-boolean v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->useMic:Z

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->mic:[B

    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->lmResponse:[B

    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 6
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->ntResponse:[B

    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 7
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->domainName:[B

    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 8
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->userName:[B

    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 9
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->workstation:[B

    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 10
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->encryptedRandomSessionKey:[B

    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    return-void
.end method

.method public bridge synthetic write(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    invoke-virtual {p0, p1}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->write(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    return-void
.end method

.method public writeAutentificateMessage(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V
    .locals 5

    .line 1
    const-string v0, "NTLMSSP\u0000"

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/protocol/commons/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 6
    .line 7
    .line 8
    const-wide/16 v0, 0x3

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 11
    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->useMic:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x50

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v0, 0x40

    .line 21
    .line 22
    :goto_0
    iget-wide v1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->negotiateFlags:J

    .line 23
    .line 24
    sget-object v3, Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;->NTLMSSP_NEGOTIATE_VERSION:Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;

    .line 25
    .line 26
    invoke-static {v1, v2, v3}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->isSet(JLcom/hierynomus/protocol/commons/EnumWithValue;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    add-int/lit8 v0, v0, 0x8

    .line 33
    .line 34
    :cond_1
    iget-object v1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->lmResponse:[B

    .line 35
    .line 36
    invoke-direct {p0, p1, v1, v0}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->writeOffsettedByteArrayFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;[BI)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget-object v1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->ntResponse:[B

    .line 41
    .line 42
    invoke-direct {p0, p1, v1, v0}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->writeOffsettedByteArrayFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;[BI)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-object v1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->domainName:[B

    .line 47
    .line 48
    invoke-direct {p0, p1, v1, v0}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->writeOffsettedByteArrayFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;[BI)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget-object v1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->userName:[B

    .line 53
    .line 54
    invoke-direct {p0, p1, v1, v0}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->writeOffsettedByteArrayFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;[BI)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget-object v1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->workstation:[B

    .line 59
    .line 60
    invoke-direct {p0, p1, v1, v0}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->writeOffsettedByteArrayFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;[BI)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iget-wide v1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->negotiateFlags:J

    .line 65
    .line 66
    sget-object v4, Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;->NTLMSSP_NEGOTIATE_KEY_EXCH:Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;

    .line 67
    .line 68
    invoke-static {v1, v2, v4}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->isSet(JLcom/hierynomus/protocol/commons/EnumWithValue;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    iget-object v1, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->encryptedRandomSessionKey:[B

    .line 75
    .line 76
    invoke-direct {p0, p1, v1, v0}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->writeOffsettedByteArrayFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;[BI)I

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    sget-object v1, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->EMPTY:[B

    .line 81
    .line 82
    invoke-direct {p0, p1, v1, v0}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->writeOffsettedByteArrayFields(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;[BI)I

    .line 83
    .line 84
    .line 85
    :goto_1
    iget-wide v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->negotiateFlags:J

    .line 86
    .line 87
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 88
    .line 89
    .line 90
    iget-wide v0, p0, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->negotiateFlags:J

    .line 91
    .line 92
    invoke-static {v0, v1, v3}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->isSet(JLcom/hierynomus/protocol/commons/EnumWithValue;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->getVersion()[B

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 103
    .line 104
    .line 105
    :cond_3
    return-void
.end method
