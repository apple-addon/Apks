.class public Lcom/microsoft/identity/common/adal/internal/JWSBuilder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;,
        Lcom/microsoft/identity/common/adal/internal/JWSBuilder$Claims;
    }
.end annotation


# static fields
.field private static final JWS_ALGORITHM:Ljava/lang/String; = "SHA256withRSA"

.field private static final JWS_HEADER_ALG:Ljava/lang/String; = "RS256"

.field private static final SECONDS_MS:J = 0x3e8L

.field private static final TAG:Ljava/lang/String; = "JWSBuilder"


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

.method private static sign(Ljava/security/interfaces/RSAPrivateKey;[B)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/ClientException;
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "SHA256withRSA"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljava/security/Signature;->initSign(Ljava/security/PrivateKey;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/security/Signature;->update([B)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/security/Signature;->sign()[B

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lcom/microsoft/identity/common/adal/internal/util/StringExtensions;->encodeBase64URLSafeString([B)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/security/SignatureException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-object p0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    goto :goto_0

    .line 24
    :catch_1
    move-exception p0

    .line 25
    goto :goto_1

    .line 26
    :catch_2
    move-exception p0

    .line 27
    goto :goto_2

    .line 28
    :catch_3
    move-exception p0

    .line 29
    goto :goto_3

    .line 30
    :goto_0
    new-instance p1, Lcom/microsoft/identity/common/exception/ClientException;

    .line 31
    .line 32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v1, "Unsupported RSA algorithm: "

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "no_such_algorithm"

    .line 54
    .line 55
    invoke-direct {p1, v1, v0, p0}, Lcom/microsoft/identity/common/exception/ClientException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :goto_1
    new-instance p1, Lcom/microsoft/identity/common/exception/ClientException;

    .line 60
    .line 61
    const-string v0, "unsupported_encoding"

    .line 62
    .line 63
    const-string v1, "Unsupported encoding"

    .line 64
    .line 65
    invoke-direct {p1, v0, v1, p0}, Lcom/microsoft/identity/common/exception/ClientException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    throw p1

    .line 69
    :goto_2
    new-instance p1, Lcom/microsoft/identity/common/exception/ClientException;

    .line 70
    .line 71
    new-instance v0, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string v1, "RSA signature exception: "

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v1, "Signature exception"

    .line 93
    .line 94
    invoke-direct {p1, v1, v0, p0}, Lcom/microsoft/identity/common/exception/ClientException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :goto_3
    new-instance p1, Lcom/microsoft/identity/common/exception/ClientException;

    .line 99
    .line 100
    new-instance v0, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v1, "Invalid private RSA key: "

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const-string v1, "Key Chain private key exception"

    .line 122
    .line 123
    invoke-direct {p1, v1, v0, p0}, Lcom/microsoft/identity/common/exception/ClientException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 124
    .line 125
    .line 126
    throw p1
.end method


# virtual methods
.method public generateSignedJWT(Ljava/lang/String;Ljava/lang/String;Ljava/security/interfaces/RSAPrivateKey;Ljava/security/interfaces/RSAPublicKey;Ljava/security/cert/X509Certificate;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/ClientException;
        }
    .end annotation

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    const-string v1, "UTF-8"

    .line 4
    .line 5
    invoke-static {p1}, Lcom/microsoft/identity/common/adal/internal/util/StringExtensions;->isNullOrBlank(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_3

    .line 10
    .line 11
    invoke-static {p2}, Lcom/microsoft/identity/common/adal/internal/util/StringExtensions;->isNullOrBlank(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_2

    .line 16
    .line 17
    if-eqz p3, :cond_1

    .line 18
    .line 19
    if-eqz p4, :cond_0

    .line 20
    .line 21
    new-instance p4, Lcom/google/gson/Gson;

    .line 22
    .line 23
    invoke-direct {p4}, Lcom/google/gson/Gson;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v2, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$Claims;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-direct {v2, p0, v3}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$Claims;-><init>(Lcom/microsoft/identity/common/adal/internal/JWSBuilder;Lcom/microsoft/identity/common/adal/internal/JWSBuilder$1;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v2, p1}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$Claims;->access$102(Lcom/microsoft/identity/common/adal/internal/JWSBuilder$Claims;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-static {v2, p2}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$Claims;->access$202(Lcom/microsoft/identity/common/adal/internal/JWSBuilder$Claims;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 39
    .line 40
    .line 41
    move-result-wide p1

    .line 42
    const-wide/16 v4, 0x3e8

    .line 43
    .line 44
    div-long/2addr p1, v4

    .line 45
    invoke-static {v2, p1, p2}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$Claims;->access$302(Lcom/microsoft/identity/common/adal/internal/JWSBuilder$Claims;J)J

    .line 46
    .line 47
    .line 48
    new-instance p1, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;

    .line 49
    .line 50
    invoke-direct {p1, p0, v3}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;-><init>(Lcom/microsoft/identity/common/adal/internal/JWSBuilder;Lcom/microsoft/identity/common/adal/internal/JWSBuilder$1;)V

    .line 51
    .line 52
    .line 53
    const-string p2, "RS256"

    .line 54
    .line 55
    invoke-static {p1, p2}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;->access$502(Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    const-string p2, "JWT"

    .line 59
    .line 60
    invoke-static {p1, p2}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;->access$602(Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    const/4 p2, 0x1

    .line 64
    :try_start_0
    new-array p2, p2, [Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {p1, p2}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;->access$702(Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;[Ljava/lang/String;)[Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-static {p1}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;->access$700(Lcom/microsoft/identity/common/adal/internal/JWSBuilder$JwsHeader;)[Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    new-instance v3, Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p5}, Ljava/security/cert/Certificate;->getEncoded()[B

    .line 76
    .line 77
    .line 78
    move-result-object p5

    .line 79
    const/4 v4, 0x2

    .line 80
    invoke-static {p5, v4}, Landroid/util/Base64;->encode([BI)[B

    .line 81
    .line 82
    .line 83
    move-result-object p5

    .line 84
    invoke-direct {v3, p5, v1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const/4 p5, 0x0

    .line 88
    aput-object v3, p2, p5

    .line 89
    .line 90
    invoke-virtual {p4, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p4, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    const-string p4, "JWSBuilder:generateSignedJWT"

    .line 99
    .line 100
    const-string p5, "Generate client certificate challenge response JWS Header. "

    .line 101
    .line 102
    invoke-static {p4, p5}, Lcom/microsoft/identity/common/internal/logging/Logger;->verbose(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    new-instance p4, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {p1}, Lcom/microsoft/identity/common/adal/internal/util/StringExtensions;->encodeBase64URLSafeString([B)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p2, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-static {p1}, Lcom/microsoft/identity/common/adal/internal/util/StringExtensions;->encodeBase64URLSafeString([B)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    invoke-static {p3, p2}, Lcom/microsoft/identity/common/adal/internal/JWSBuilder;->sign(Ljava/security/interfaces/RSAPrivateKey;[B)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p2
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 147
    new-instance p3, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    return-object p1

    .line 166
    :catch_0
    move-exception p1

    .line 167
    goto :goto_0

    .line 168
    :catch_1
    move-exception p1

    .line 169
    goto :goto_1

    .line 170
    :goto_0
    new-instance p2, Lcom/microsoft/identity/common/exception/ClientException;

    .line 171
    .line 172
    const-string p3, "Certificate encoding is not generated"

    .line 173
    .line 174
    const-string p4, "Certificate encoding error"

    .line 175
    .line 176
    invoke-direct {p2, p3, p4, p1}, Lcom/microsoft/identity/common/exception/ClientException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 177
    .line 178
    .line 179
    throw p2

    .line 180
    :goto_1
    new-instance p2, Lcom/microsoft/identity/common/exception/ClientException;

    .line 181
    .line 182
    const-string p3, "unsupported_encoding"

    .line 183
    .line 184
    const-string p4, "Unsupported encoding"

    .line 185
    .line 186
    invoke-direct {p2, p3, p4, p1}, Lcom/microsoft/identity/common/exception/ClientException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    throw p2

    .line 190
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 191
    .line 192
    const-string p2, "pubKey"

    .line 193
    .line 194
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw p1

    .line 198
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 199
    .line 200
    const-string p2, "privateKey"

    .line 201
    .line 202
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw p1

    .line 206
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 207
    .line 208
    const-string p2, "audience"

    .line 209
    .line 210
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw p1

    .line 214
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 215
    .line 216
    const-string p2, "nonce"

    .line 217
    .line 218
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw p1
.end method
