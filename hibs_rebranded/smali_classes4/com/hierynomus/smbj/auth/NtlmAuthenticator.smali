.class public Lcom/hierynomus/smbj/auth/NtlmAuthenticator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/smbj/auth/Authenticator;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hierynomus/smbj/auth/NtlmAuthenticator$Factory;
    }
.end annotation


# static fields
.field private static final NTLMSSP:Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;

.field private static final logger:Lorg/slf4j/Logger;


# instance fields
.field private completed:Z

.field private initialized:Z

.field private random:Ljava/util/Random;

.field private securityProvider:Lcom/hierynomus/security/SecurityProvider;

.field private workStationName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->logger:Lorg/slf4j/Logger;

    .line 8
    .line 9
    new-instance v0, Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;

    .line 10
    .line 11
    const-string v1, "1.3.6.1.4.1.311.2.2.10"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->NTLMSSP:Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->initialized:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->completed:Z

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic access$000()Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;
    .locals 1

    .line 1
    sget-object v0, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->NTLMSSP:Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;

    .line 2
    .line 3
    return-object v0
.end method

.method private negTokenInit(Lcom/hierynomus/ntlm/messages/NtlmNegotiate;)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/spnego/SpnegoException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/hierynomus/spnego/NegTokenInit;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hierynomus/spnego/NegTokenInit;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->NTLMSSP:Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/hierynomus/spnego/NegTokenInit;->addSupportedMech(Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    .line 12
    .line 13
    sget-object v2, Lcom/hierynomus/protocol/commons/buffer/Endian;->LE:Lcom/hierynomus/protocol/commons/buffer/Endian;

    .line 14
    .line 15
    invoke-direct {v1, v2}, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;-><init>(Lcom/hierynomus/protocol/commons/buffer/Endian;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v1}, Lcom/hierynomus/ntlm/messages/NtlmNegotiate;->write(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->getCompactData()[B

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Lcom/hierynomus/spnego/NegTokenInit;->setMechToken([B)V

    .line 26
    .line 27
    .line 28
    new-instance p1, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    .line 29
    .line 30
    invoke-direct {p1, v2}, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;-><init>(Lcom/hierynomus/protocol/commons/buffer/Endian;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lcom/hierynomus/spnego/NegTokenInit;->write(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->getCompactData()[B

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method private negTokenTarg(Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;[B)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/spnego/SpnegoException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/hierynomus/spnego/NegTokenTarg;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hierynomus/spnego/NegTokenTarg;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, Lcom/hierynomus/spnego/NegTokenTarg;->setResponseToken([B)V

    .line 7
    .line 8
    .line 9
    new-instance p2, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    .line 10
    .line 11
    sget-object v1, Lcom/hierynomus/protocol/commons/buffer/Endian;->LE:Lcom/hierynomus/protocol/commons/buffer/Endian;

    .line 12
    .line 13
    invoke-direct {p2, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;-><init>(Lcom/hierynomus/protocol/commons/buffer/Endian;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->write(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->getCompactData()[B

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Lcom/hierynomus/spnego/NegTokenTarg;->setResponseToken([B)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    .line 27
    .line 28
    invoke-direct {p1, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;-><init>(Lcom/hierynomus/protocol/commons/buffer/Endian;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1}, Lcom/hierynomus/spnego/NegTokenTarg;->write(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->getCompactData()[B

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method


# virtual methods
.method public authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)Lcom/hierynomus/smbj/auth/AuthenticateResponse;
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    :try_start_0
    new-instance v0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;

    .line 4
    .line 5
    invoke-direct {v0}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-boolean v2, v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->completed:Z

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-boolean v2, v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->initialized:Z

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    sget-object v2, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->logger:Lorg/slf4j/Logger;

    .line 20
    .line 21
    const-string v4, "Initialized Authentication of {} using NTLM"

    .line 22
    .line 23
    invoke-virtual/range {p1 .. p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getUsername()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-interface {v2, v4, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Lcom/hierynomus/ntlm/messages/NtlmNegotiate;

    .line 31
    .line 32
    invoke-direct {v2}, Lcom/hierynomus/ntlm/messages/NtlmNegotiate;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-boolean v3, v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->initialized:Z

    .line 36
    .line 37
    invoke-direct {v1, v2}, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->negTokenInit(Lcom/hierynomus/ntlm/messages/NtlmNegotiate;)[B

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->setNegToken([B)V

    .line 42
    .line 43
    .line 44
    return-object v0

    .line 45
    :catch_0
    move-exception v0

    .line 46
    goto/16 :goto_1

    .line 47
    .line 48
    :cond_1
    sget-object v2, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->logger:Lorg/slf4j/Logger;

    .line 49
    .line 50
    const-string v4, "Received token: {}"

    .line 51
    .line 52
    invoke-static/range {p2 .. p2}, Lcom/hierynomus/protocol/commons/ByteArrayUtils;->printHex([B)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-interface {v2, v4, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance v4, Lcom/hierynomus/ntlm/functions/NtlmFunctions;

    .line 60
    .line 61
    iget-object v5, v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->random:Ljava/util/Random;

    .line 62
    .line 63
    iget-object v6, v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 64
    .line 65
    invoke-direct {v4, v5, v6}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;-><init>(Ljava/util/Random;Lcom/hierynomus/security/SecurityProvider;)V

    .line 66
    .line 67
    .line 68
    new-instance v5, Lcom/hierynomus/spnego/NegTokenTarg;

    .line 69
    .line 70
    invoke-direct {v5}, Lcom/hierynomus/spnego/NegTokenTarg;-><init>()V

    .line 71
    .line 72
    .line 73
    move-object/from16 v6, p2

    .line 74
    .line 75
    invoke-virtual {v5, v6}, Lcom/hierynomus/spnego/NegTokenTarg;->read([B)Lcom/hierynomus/spnego/NegTokenTarg;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-virtual {v5}, Lcom/hierynomus/spnego/NegTokenTarg;->getNegotiationResult()Ljava/math/BigInteger;

    .line 80
    .line 81
    .line 82
    new-instance v6, Lcom/hierynomus/ntlm/messages/NtlmChallenge;

    .line 83
    .line 84
    invoke-direct {v6}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;-><init>()V
    :try_end_0
    .catch Lcom/hierynomus/spnego/SpnegoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 85
    .line 86
    .line 87
    :try_start_1
    new-instance v7, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    .line 88
    .line 89
    invoke-virtual {v5}, Lcom/hierynomus/spnego/NegTokenTarg;->getResponseToken()[B

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    sget-object v9, Lcom/hierynomus/protocol/commons/buffer/Endian;->LE:Lcom/hierynomus/protocol/commons/buffer/Endian;

    .line 94
    .line 95
    invoke-direct {v7, v8, v9}, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;-><init>([BLcom/hierynomus/protocol/commons/buffer/Endian;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v6, v7}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->read(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V
    :try_end_1
    .catch Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/hierynomus/spnego/SpnegoException; {:try_start_1 .. :try_end_1} :catch_0

    .line 99
    .line 100
    .line 101
    :try_start_2
    const-string v7, "Received NTLM challenge from: {}"

    .line 102
    .line 103
    invoke-virtual {v6}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->getTargetName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    invoke-interface {v2, v7, v8}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->getVersion()Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->setWindowsVersion(Lcom/hierynomus/ntlm/messages/WindowsVersion;)V

    .line 115
    .line 116
    .line 117
    sget-object v2, Lcom/hierynomus/ntlm/messages/AvId;->MsvAvNbComputerName:Lcom/hierynomus/ntlm/messages/AvId;

    .line 118
    .line 119
    invoke-virtual {v6, v2}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->getAvPairString(Lcom/hierynomus/ntlm/messages/AvId;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->setNetBiosName(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v6}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->getServerChallenge()[B

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual/range {p1 .. p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getPassword()[C

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    invoke-static {v7}, Ljava/lang/String;->valueOf([C)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    invoke-virtual/range {p1 .. p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getUsername()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    invoke-virtual/range {p1 .. p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getDomain()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    invoke-virtual {v4, v7, v8, v10}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->NTOWFv2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    invoke-virtual {v6}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->getTargetInfo()[B

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    invoke-virtual {v4, v8}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->getNTLMv2ClientChallenge([B)[B

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    invoke-virtual {v4, v7, v2, v8}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->getNTLMv2Response([B[B[B)[B

    .line 159
    .line 160
    .line 161
    move-result-object v12

    .line 162
    new-array v2, v3, [[B

    .line 163
    .line 164
    const/16 v8, 0x10

    .line 165
    .line 166
    const/4 v15, 0x0

    .line 167
    invoke-static {v12, v15, v8}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    aput-object v10, v2, v15

    .line 172
    .line 173
    invoke-virtual {v4, v7, v2}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->hmac_md5([B[[B)[B

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v6}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->getNegotiateFlags()Ljava/util/EnumSet;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    sget-object v10, Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;->NTLMSSP_NEGOTIATE_KEY_EXCH:Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;

    .line 182
    .line 183
    invoke-virtual {v7, v10}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v10

    .line 187
    if-eqz v10, :cond_3

    .line 188
    .line 189
    sget-object v10, Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;->NTLMSSP_NEGOTIATE_SIGN:Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;

    .line 190
    .line 191
    invoke-virtual {v7, v10}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v10

    .line 195
    if-nez v10, :cond_2

    .line 196
    .line 197
    sget-object v10, Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;->NTLMSSP_NEGOTIATE_SEAL:Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;

    .line 198
    .line 199
    invoke-virtual {v7, v10}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v10

    .line 203
    if-nez v10, :cond_2

    .line 204
    .line 205
    sget-object v10, Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;->NTLMSSP_NEGOTIATE_ALWAYS_SIGN:Lcom/hierynomus/ntlm/messages/NtlmNegotiateFlag;

    .line 206
    .line 207
    invoke-virtual {v7, v10}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v10

    .line 211
    if-eqz v10, :cond_3

    .line 212
    .line 213
    :cond_2
    new-array v8, v8, [B

    .line 214
    .line 215
    iget-object v10, v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->random:Ljava/util/Random;

    .line 216
    .line 217
    invoke-virtual {v10, v8}, Ljava/util/Random;->nextBytes([B)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4, v2, v8}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->encryptRc4([B[B)[B

    .line 221
    .line 222
    .line 223
    move-result-object v10

    .line 224
    invoke-virtual {v0, v8}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->setSigningKey([B)V

    .line 225
    .line 226
    .line 227
    move-object/from16 v16, v10

    .line 228
    .line 229
    goto :goto_0

    .line 230
    :cond_3
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->setSigningKey([B)V

    .line 231
    .line 232
    .line 233
    move-object/from16 v16, v2

    .line 234
    .line 235
    :goto_0
    iput-boolean v3, v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->completed:Z

    .line 236
    .line 237
    sget-object v8, Lcom/hierynomus/ntlm/messages/AvId;->MsvAvFlags:Lcom/hierynomus/ntlm/messages/AvId;

    .line 238
    .line 239
    invoke-virtual {v6, v8}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->getAvPairObject(Lcom/hierynomus/ntlm/messages/AvId;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    instance-of v10, v8, Ljava/lang/Long;

    .line 244
    .line 245
    if-eqz v10, :cond_4

    .line 246
    .line 247
    check-cast v8, Ljava/lang/Long;

    .line 248
    .line 249
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 250
    .line 251
    .line 252
    move-result-wide v10

    .line 253
    const-wide/16 v13, 0x2

    .line 254
    .line 255
    and-long/2addr v10, v13

    .line 256
    const-wide/16 v13, 0x0

    .line 257
    .line 258
    cmp-long v8, v10, v13

    .line 259
    .line 260
    if-lez v8, :cond_4

    .line 261
    .line 262
    new-instance v8, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;

    .line 263
    .line 264
    new-array v11, v15, [B

    .line 265
    .line 266
    invoke-virtual/range {p1 .. p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getUsername()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v13

    .line 270
    invoke-virtual/range {p1 .. p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getDomain()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v14

    .line 274
    iget-object v10, v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->workStationName:Ljava/lang/String;

    .line 275
    .line 276
    invoke-static {v7}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->toLong(Ljava/util/Collection;)J

    .line 277
    .line 278
    .line 279
    move-result-wide v17

    .line 280
    const/16 v19, 0x1

    .line 281
    .line 282
    move-object v7, v10

    .line 283
    move-object v10, v8

    .line 284
    move-object v15, v7

    .line 285
    invoke-direct/range {v10 .. v19}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;-><init>([B[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;[BJZ)V

    .line 286
    .line 287
    .line 288
    new-instance v7, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    .line 289
    .line 290
    invoke-direct {v7, v9}, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;-><init>(Lcom/hierynomus/protocol/commons/buffer/Endian;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v5}, Lcom/hierynomus/spnego/NegTokenTarg;->getResponseToken()[B

    .line 294
    .line 295
    .line 296
    move-result-object v9

    .line 297
    invoke-virtual {v7, v9}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v6}, Lcom/hierynomus/ntlm/messages/NtlmChallenge;->getServerChallenge()[B

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    invoke-virtual {v7, v6}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v8, v7}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->writeAutentificateMessage(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)V

    .line 308
    .line 309
    .line 310
    new-array v3, v3, [[B

    .line 311
    .line 312
    invoke-virtual {v7}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->getCompactData()[B

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    const/4 v9, 0x0

    .line 317
    aput-object v6, v3, v9

    .line 318
    .line 319
    invoke-virtual {v4, v2, v3}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->hmac_md5([B[[B)[B

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-virtual {v8, v2}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;->setMic([B)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v5}, Lcom/hierynomus/spnego/NegTokenTarg;->getResponseToken()[B

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    invoke-direct {v1, v8, v2}, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->negTokenTarg(Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;[B)[B

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->setNegToken([B)V

    .line 335
    .line 336
    .line 337
    return-object v0

    .line 338
    :cond_4
    const/4 v9, 0x0

    .line 339
    new-instance v2, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;

    .line 340
    .line 341
    new-array v11, v9, [B

    .line 342
    .line 343
    invoke-virtual/range {p1 .. p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getUsername()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v13

    .line 347
    invoke-virtual/range {p1 .. p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getDomain()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v14

    .line 351
    iget-object v15, v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->workStationName:Ljava/lang/String;

    .line 352
    .line 353
    invoke-static {v7}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->toLong(Ljava/util/Collection;)J

    .line 354
    .line 355
    .line 356
    move-result-wide v17

    .line 357
    const/16 v19, 0x0

    .line 358
    .line 359
    move-object v10, v2

    .line 360
    invoke-direct/range {v10 .. v19}, Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;-><init>([B[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;[BJZ)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v5}, Lcom/hierynomus/spnego/NegTokenTarg;->getResponseToken()[B

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    invoke-direct {v1, v2, v3}, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->negTokenTarg(Lcom/hierynomus/ntlm/messages/NtlmAuthenticate;[B)[B

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->setNegToken([B)V

    .line 372
    .line 373
    .line 374
    return-object v0

    .line 375
    :catch_1
    move-exception v0

    .line 376
    new-instance v2, Ljava/io/IOException;

    .line 377
    .line 378
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 379
    .line 380
    .line 381
    throw v2
    :try_end_2
    .catch Lcom/hierynomus/spnego/SpnegoException; {:try_start_2 .. :try_end_2} :catch_0

    .line 382
    :goto_1
    new-instance v2, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    .line 383
    .line 384
    invoke-direct {v2, v0}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 385
    .line 386
    .line 387
    throw v2
.end method

.method public init(Lcom/hierynomus/smbj/SmbConfig;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/smbj/SmbConfig;->getSecurityProvider()Lcom/hierynomus/security/SecurityProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/hierynomus/smbj/SmbConfig;->getRandomProvider()Ljava/util/Random;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->random:Ljava/util/Random;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/hierynomus/smbj/SmbConfig;->getWorkStationName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/hierynomus/smbj/auth/NtlmAuthenticator;->workStationName:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public supports(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-class v0, Lcom/hierynomus/smbj/auth/AuthenticationContext;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
