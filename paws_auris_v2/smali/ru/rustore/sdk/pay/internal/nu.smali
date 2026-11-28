.class public final Lru/rustore/sdk/pay/internal/nu;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/pq;

.field public final b:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/pq;Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "chainValidator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "logger"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/nu;->a:Lru/rustore/sdk/pay/internal/pq;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/nu;->b:Lru/rustore/sdk/pay/internal/r9;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
    .locals 9

    .line 1
    const-string v0, "handler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_3

    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    invoke-virtual {p2, v0}, Landroid/net/http/SslError;->hasError(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    const/4 v0, 0x2

    .line 16
    invoke-virtual {p2, v0}, Landroid/net/http/SslError;->hasError(I)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_3

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {p2, v1}, Landroid/net/http/SslError;->hasError(I)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_3

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {p2, v2}, Landroid/net/http/SslError;->hasError(I)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-virtual {p2, v3}, Landroid/net/http/SslError;->hasError(I)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_3

    .line 42
    .line 43
    const/4 v3, 0x5

    .line 44
    invoke-virtual {p2, v3}, Landroid/net/http/SslError;->hasError(I)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_3

    .line 49
    .line 50
    invoke-virtual {p2}, Landroid/net/http/SslError;->getCertificate()Landroid/net/http/SslCertificate;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-static {v3}, Landroid/net/http/SslCertificate;->saveState(Landroid/net/http/SslCertificate;)Landroid/os/Bundle;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const-string v4, "x509-certificate"

    .line 59
    .line 60
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    if-nez v3, :cond_0

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_0
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/nu;->a:Lru/rustore/sdk/pay/internal/pq;

    .line 68
    .line 69
    :try_start_0
    new-instance v5, Ljava/io/ByteArrayInputStream;

    .line 70
    .line 71
    invoke-direct {v5, v3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4, v5}, Lru/rustore/sdk/pay/internal/pq;->a(Ljava/io/ByteArrayInputStream;)Ljava/security/cert/X509Certificate;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/pq;->e:Lkotlin/Lazy;

    .line 79
    .line 80
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    check-cast v5, Ljava/util/List;

    .line 85
    .line 86
    if-eqz v5, :cond_1

    .line 87
    .line 88
    const/4 v6, 0x1

    .line 89
    goto :goto_0

    .line 90
    :cond_1
    const/4 v6, 0x0

    .line 91
    :goto_0
    if-eqz v6, :cond_2

    .line 92
    .line 93
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_2

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :catch_0
    nop

    .line 101
    goto :goto_1

    .line 102
    :cond_2
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    :catch_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    if-eqz v6, :cond_3

    .line 111
    .line 112
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    check-cast v6, Ljava/security/cert/X509Certificate;
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 117
    .line 118
    :try_start_1
    iget-object v7, v4, Lru/rustore/sdk/pay/internal/pq;->c:Lkotlin/Lazy;

    .line 119
    .line 120
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    check-cast v7, Ljava/security/cert/CertificateFactory;

    .line 125
    .line 126
    new-array v8, v0, [Ljava/security/cert/X509Certificate;

    .line 127
    .line 128
    aput-object v3, v8, v2

    .line 129
    .line 130
    aput-object v6, v8, v1

    .line 131
    .line 132
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->O([Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {v7, v6}, Ljava/security/cert/CertificateFactory;->generateCertPath(Ljava/util/List;)Ljava/security/cert/CertPath;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    new-instance v7, Ljava/security/cert/PKIXParameters;

    .line 141
    .line 142
    iget-object v8, v4, Lru/rustore/sdk/pay/internal/pq;->d:Lkotlin/Lazy;

    .line 143
    .line 144
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    check-cast v8, Ljava/util/Set;

    .line 149
    .line 150
    invoke-direct {v7, v8}, Ljava/security/cert/PKIXParameters;-><init>(Ljava/util/Set;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v7, v2}, Ljava/security/cert/PKIXParameters;->setRevocationEnabled(Z)V

    .line 154
    .line 155
    .line 156
    const-string v8, "PKIX"

    .line 157
    .line 158
    invoke-static {v8}, Ljava/security/cert/CertPathValidator;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertPathValidator;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    invoke-virtual {v8, v6, v7}, Ljava/security/cert/CertPathValidator;->validate(Ljava/security/cert/CertPath;Ljava/security/cert/CertPathParameters;)Ljava/security/cert/CertPathValidatorResult;
    :try_end_1
    .catch Ljava/security/GeneralSecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1}, Landroid/webkit/SslErrorHandler;->proceed()V

    .line 166
    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 170
    if-eqz p2, :cond_5

    .line 171
    .line 172
    invoke-virtual {p2}, Landroid/net/http/SslError;->getUrl()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    if-eqz v1, :cond_5

    .line 177
    .line 178
    :try_start_2
    new-instance v2, Ljava/net/URL;

    .line 179
    .line 180
    invoke-direct {v2, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 187
    goto :goto_2

    .line 188
    :catchall_0
    move-exception v1

    .line 189
    invoke-static {v1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    :goto_2
    instance-of v2, v1, Lkotlin/Result$Failure;

    .line 194
    .line 195
    if-eqz v2, :cond_4

    .line 196
    .line 197
    move-object v1, v0

    .line 198
    :cond_4
    check-cast v1, Ljava/lang/String;

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_5
    move-object v1, v0

    .line 202
    :goto_3
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/nu;->b:Lru/rustore/sdk/pay/internal/r9;

    .line 203
    .line 204
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 205
    .line 206
    new-instance v4, Ljava/lang/StringBuilder;

    .line 207
    .line 208
    const-string v5, "WebView ssl error cancelled: primaryError="

    .line 209
    .line 210
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    if-eqz p2, :cond_6

    .line 214
    .line 215
    invoke-virtual {p2}, Landroid/net/http/SslError;->getPrimaryError()I

    .line 216
    .line 217
    .line 218
    move-result p2

    .line 219
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    :cond_6
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    const-string p2, ", host="

    .line 227
    .line 228
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    invoke-direct {v3, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    iget-object p2, v2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 245
    .line 246
    invoke-static {p2, v3}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1}, Landroid/webkit/SslErrorHandler;->cancel()V

    .line 250
    .line 251
    .line 252
    :goto_4
    return-void
.end method
