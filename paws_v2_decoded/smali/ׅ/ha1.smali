.class public final Lׅ/ha1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/vj1;


# instance fields
.field public final A:I

.field public final B:Lׅ/ea1;

.field public H:Lׅ/w41;

.field public final K:Lׅ/ca1;

.field public P:Lokhttp3/Route;

.field public final X:I

.field public final x:Z

.field public final y:Z

.field public final А:I

.field public final В:Lׅ/g02;

.field public final К:Lׅ/qj1;

.field public final Н:Z

.field public Р:Lׅ/wj1;

.field public final Х:I

.field public final р:Lkotlin/collections/ArrayDeque;

.field public final у:Lokhttp3/Address;

.field public final х:I


# direct methods
.method public constructor <init>(Lׅ/g02;Lׅ/ea1;IIIIIZZLokhttp3/Address;Lׅ/qj1;Lׅ/ca1;Lokhttp3/Request;)V
    .locals 1

    .line 1
    const-string v0, "taskRunner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "connectionPool"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "address"

    .line 12
    .line 13
    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "routeDatabase"

    .line 17
    .line 18
    invoke-static {p11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lׅ/ha1;->В:Lׅ/g02;

    .line 25
    .line 26
    iput-object p2, p0, Lׅ/ha1;->B:Lׅ/ea1;

    .line 27
    .line 28
    iput p3, p0, Lׅ/ha1;->А:I

    .line 29
    .line 30
    iput p4, p0, Lׅ/ha1;->A:I

    .line 31
    .line 32
    iput p5, p0, Lׅ/ha1;->х:I

    .line 33
    .line 34
    iput p6, p0, Lׅ/ha1;->Х:I

    .line 35
    .line 36
    iput p7, p0, Lׅ/ha1;->X:I

    .line 37
    .line 38
    iput-boolean p8, p0, Lׅ/ha1;->x:Z

    .line 39
    .line 40
    iput-boolean p9, p0, Lׅ/ha1;->y:Z

    .line 41
    .line 42
    iput-object p10, p0, Lׅ/ha1;->у:Lokhttp3/Address;

    .line 43
    .line 44
    iput-object p11, p0, Lׅ/ha1;->К:Lׅ/qj1;

    .line 45
    .line 46
    iput-object p12, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 47
    .line 48
    invoke-virtual {p13}, Lokhttp3/Request;->method()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string p2, "GET"

    .line 53
    .line 54
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    xor-int/lit8 p1, p1, 0x1

    .line 59
    .line 60
    iput-boolean p1, p0, Lׅ/ha1;->Н:Z

    .line 61
    .line 62
    new-instance p1, Lkotlin/collections/ArrayDeque;

    .line 63
    .line 64
    invoke-direct {p1}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lׅ/ha1;->р:Lkotlin/collections/ArrayDeque;

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public final A(Lokhttp3/Route;Ljava/util/ArrayList;)Lׅ/qn;
    .locals 17

    .line 1
    move-object/from16 v10, p0

    .line 2
    .line 3
    move-object/from16 v11, p1

    .line 4
    .line 5
    const-string v0, "route"

    .line 6
    .line 7
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v11}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lokhttp3/Address;->sslSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {v11}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lokhttp3/Address;->connectionSpecs()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Lokhttp3/ConnectionSpec;->CLEARTEXT:Lokhttp3/ConnectionSpec;

    .line 29
    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v11}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sget-object v1, Lׅ/o31;->В:Lׅ/o31;

    .line 49
    .line 50
    sget-object v1, Lׅ/o31;->В:Lׅ/o31;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Lׅ/o31;->y(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    new-instance v1, Ljava/net/UnknownServiceException;

    .line 60
    .line 61
    const-string v2, "CLEARTEXT communication to "

    .line 62
    .line 63
    const-string v3, " not permitted by network security policy"

    .line 64
    .line 65
    invoke-static {v2, v0, v3}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-direct {v1, v0}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v1

    .line 73
    :cond_1
    new-instance v0, Ljava/net/UnknownServiceException;

    .line 74
    .line 75
    const-string v1, "CLEARTEXT communication not enabled for client"

    .line 76
    .line 77
    invoke-direct {v0, v1}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v0

    .line 81
    :cond_2
    invoke-virtual {v11}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lokhttp3/Address;->protocols()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sget-object v1, Lokhttp3/Protocol;->H2_PRIOR_KNOWLEDGE:Lokhttp3/Protocol;

    .line 90
    .line 91
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_4

    .line 96
    .line 97
    :goto_0
    invoke-virtual {v11}, Lokhttp3/Route;->requiresTunnel()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    const/4 v1, 0x0

    .line 102
    if-eqz v0, :cond_3

    .line 103
    .line 104
    new-instance v0, Lokhttp3/Request$Builder;

    .line 105
    .line 106
    invoke-direct {v0}, Lokhttp3/Request$Builder;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v11}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {v0, v2}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const-string v2, "CONNECT"

    .line 122
    .line 123
    invoke-virtual {v0, v2, v1}, Lokhttp3/Request$Builder;->method(Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v11}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v1}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    const/4 v2, 0x1

    .line 136
    invoke-static {v1, v2}, Lׅ/vb2;->К(Lokhttp3/HttpUrl;Z)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const-string v2, "Host"

    .line 141
    .line 142
    invoke-virtual {v0, v2, v1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const-string v1, "Proxy-Connection"

    .line 147
    .line 148
    const-string v2, "Keep-Alive"

    .line 149
    .line 150
    invoke-virtual {v0, v1, v2}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    const-string v1, "User-Agent"

    .line 155
    .line 156
    const-string v2, "okhttp/5.3.2"

    .line 157
    .line 158
    invoke-virtual {v0, v1, v2}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    new-instance v1, Lokhttp3/Response$Builder;

    .line 167
    .line 168
    invoke-direct {v1}, Lokhttp3/Response$Builder;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v1, v0}, Lokhttp3/Response$Builder;->request(Lokhttp3/Request;)Lokhttp3/Response$Builder;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    sget-object v2, Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;

    .line 176
    .line 177
    invoke-virtual {v1, v2}, Lokhttp3/Response$Builder;->protocol(Lokhttp3/Protocol;)Lokhttp3/Response$Builder;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    const/16 v2, 0x197

    .line 182
    .line 183
    invoke-virtual {v1, v2}, Lokhttp3/Response$Builder;->code(I)Lokhttp3/Response$Builder;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    const-string v2, "Preemptive Authenticate"

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Lokhttp3/Response$Builder;->message(Ljava/lang/String;)Lokhttp3/Response$Builder;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    const-wide/16 v2, -0x1

    .line 194
    .line 195
    invoke-virtual {v1, v2, v3}, Lokhttp3/Response$Builder;->sentRequestAtMillis(J)Lokhttp3/Response$Builder;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v1, v2, v3}, Lokhttp3/Response$Builder;->receivedResponseAtMillis(J)Lokhttp3/Response$Builder;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    const-string v2, "Proxy-Authenticate"

    .line 204
    .line 205
    const-string v3, "OkHttp-Preemptive"

    .line 206
    .line 207
    invoke-virtual {v1, v2, v3}, Lokhttp3/Response$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Response$Builder;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {v1}, Lokhttp3/Response$Builder;->build()Lokhttp3/Response;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {v11}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-virtual {v2}, Lokhttp3/Address;->proxyAuthenticator()Lokhttp3/Authenticator;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-interface {v2, v11, v1}, Lokhttp3/Authenticator;->authenticate(Lokhttp3/Route;Lokhttp3/Response;)Lokhttp3/Request;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    if-nez v1, :cond_3

    .line 228
    .line 229
    move-object v1, v0

    .line 230
    :cond_3
    move-object v14, v1

    .line 231
    new-instance v0, Lׅ/qn;

    .line 232
    .line 233
    iget-object v1, v10, Lׅ/ha1;->В:Lׅ/g02;

    .line 234
    .line 235
    iget-object v2, v10, Lׅ/ha1;->B:Lׅ/ea1;

    .line 236
    .line 237
    iget v3, v10, Lׅ/ha1;->А:I

    .line 238
    .line 239
    iget v4, v10, Lׅ/ha1;->A:I

    .line 240
    .line 241
    iget v5, v10, Lׅ/ha1;->х:I

    .line 242
    .line 243
    iget v6, v10, Lׅ/ha1;->Х:I

    .line 244
    .line 245
    iget v7, v10, Lׅ/ha1;->X:I

    .line 246
    .line 247
    iget-boolean v8, v10, Lׅ/ha1;->x:Z

    .line 248
    .line 249
    iget-object v9, v10, Lׅ/ha1;->K:Lׅ/ca1;

    .line 250
    .line 251
    const/4 v15, -0x1

    .line 252
    const/16 v16, 0x0

    .line 253
    .line 254
    const/4 v13, 0x0

    .line 255
    move-object/from16 v12, p2

    .line 256
    .line 257
    invoke-direct/range {v0 .. v16}, Lׅ/qn;-><init>(Lׅ/g02;Lׅ/ea1;IIIIIZLׅ/ca1;Lׅ/ha1;Lokhttp3/Route;Ljava/util/List;ILokhttp3/Request;IZ)V

    .line 258
    .line 259
    .line 260
    return-object v0

    .line 261
    :cond_4
    new-instance v0, Ljava/net/UnknownServiceException;

    .line 262
    .line 263
    const-string v1, "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"

    .line 264
    .line 265
    invoke-direct {v0, v1}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    throw v0
.end method

.method public final B()Lׅ/uj1;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ca1;->р:Lׅ/da1;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    :goto_0
    move-object v2, v1

    .line 9
    goto :goto_3

    .line 10
    :cond_0
    iget-boolean v2, p0, Lׅ/ha1;->Н:Z

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lׅ/da1;->y(Z)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    monitor-enter v0

    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    :try_start_0
    iput-boolean v2, v0, Lׅ/da1;->K:Z

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 23
    .line 24
    invoke-virtual {v2}, Lׅ/ca1;->x()Ljava/net/Socket;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    goto :goto_2

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_1
    iget-boolean v2, v0, Lׅ/da1;->K:Z

    .line 33
    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    iget-object v2, v0, Lׅ/da1;->А:Lokhttp3/Route;

    .line 37
    .line 38
    invoke-virtual {v2}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p0, v2}, Lׅ/ha1;->Х(Lokhttp3/HttpUrl;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move-object v2, v1

    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_1
    iget-object v2, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 56
    .line 57
    invoke-virtual {v2}, Lׅ/ca1;->x()Ljava/net/Socket;

    .line 58
    .line 59
    .line 60
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    :goto_2
    monitor-exit v0

    .line 62
    iget-object v3, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 63
    .line 64
    iget-object v3, v3, Lׅ/ca1;->р:Lׅ/da1;

    .line 65
    .line 66
    if-eqz v3, :cond_5

    .line 67
    .line 68
    if-nez v2, :cond_4

    .line 69
    .line 70
    new-instance v2, Lׅ/xi1;

    .line 71
    .line 72
    invoke-direct {v2, v0}, Lׅ/xi1;-><init>(Lׅ/da1;)V

    .line 73
    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 77
    .line 78
    const-string v1, "Check failed."

    .line 79
    .line 80
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :cond_5
    if-eqz v2, :cond_6

    .line 85
    .line 86
    invoke-static {v2}, Lׅ/vb2;->A(Ljava/net/Socket;)V

    .line 87
    .line 88
    .line 89
    :cond_6
    iget-object v2, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 90
    .line 91
    iget-object v3, v2, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 92
    .line 93
    invoke-virtual {v3, v2, v0}, Lokhttp3/EventListener;->connectionReleased(Lokhttp3/Call;Lokhttp3/Connection;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :goto_3
    if-eqz v2, :cond_7

    .line 98
    .line 99
    return-object v2

    .line 100
    :cond_7
    invoke-virtual {p0, v1, v1}, Lׅ/ha1;->х(Lׅ/qn;Ljava/util/List;)Lׅ/xi1;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-eqz v0, :cond_8

    .line 105
    .line 106
    return-object v0

    .line 107
    :cond_8
    iget-object v0, p0, Lׅ/ha1;->р:Lkotlin/collections/ArrayDeque;

    .line 108
    .line 109
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-nez v0, :cond_9

    .line 114
    .line 115
    iget-object v0, p0, Lׅ/ha1;->р:Lkotlin/collections/ArrayDeque;

    .line 116
    .line 117
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lׅ/uj1;

    .line 122
    .line 123
    return-object v0

    .line 124
    :cond_9
    invoke-virtual {p0}, Lׅ/ha1;->А()Lׅ/qn;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object v1, v0, Lׅ/qn;->K:Ljava/util/List;

    .line 129
    .line 130
    invoke-virtual {p0, v0, v1}, Lׅ/ha1;->х(Lׅ/qn;Ljava/util/List;)Lׅ/xi1;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    if-eqz v1, :cond_a

    .line 135
    .line 136
    return-object v1

    .line 137
    :cond_a
    return-object v0

    .line 138
    :goto_4
    monitor-exit v0

    .line 139
    throw v1
.end method

.method public final А()Lׅ/qn;
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/ha1;->P:Lokhttp3/Route;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-object v1, p0, Lׅ/ha1;->P:Lokhttp3/Route;

    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, Lׅ/ha1;->A(Lokhttp3/Route;Ljava/util/ArrayList;)Lׅ/qn;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/ha1;->H:Lׅ/w41;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget v2, v0, Lׅ/w41;->B:I

    .line 18
    .line 19
    iget-object v3, v0, Lׅ/w41;->В:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-ge v2, v3, :cond_2

    .line 26
    .line 27
    iget v2, v0, Lׅ/w41;->B:I

    .line 28
    .line 29
    iget-object v3, v0, Lׅ/w41;->В:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-ge v2, v4, :cond_1

    .line 36
    .line 37
    iget v2, v0, Lׅ/w41;->B:I

    .line 38
    .line 39
    add-int/lit8 v4, v2, 0x1

    .line 40
    .line 41
    iput v4, v0, Lׅ/w41;->B:I

    .line 42
    .line 43
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lokhttp3/Route;

    .line 48
    .line 49
    invoke-virtual {p0, v0, v1}, Lׅ/ha1;->A(Lokhttp3/Route;Ljava/util/ArrayList;)Lׅ/qn;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    return-object v0

    .line 54
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_2
    iget-object v0, p0, Lׅ/ha1;->Р:Lׅ/wj1;

    .line 61
    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    new-instance v0, Lׅ/wj1;

    .line 65
    .line 66
    iget-object v1, p0, Lׅ/ha1;->у:Lokhttp3/Address;

    .line 67
    .line 68
    iget-object v2, p0, Lׅ/ha1;->К:Lׅ/qj1;

    .line 69
    .line 70
    iget-object v3, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 71
    .line 72
    iget-boolean v4, p0, Lׅ/ha1;->y:Z

    .line 73
    .line 74
    invoke-direct {v0, v1, v2, v3, v4}, Lׅ/wj1;-><init>(Lokhttp3/Address;Lׅ/qj1;Lׅ/ca1;Z)V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lׅ/ha1;->Р:Lׅ/wj1;

    .line 78
    .line 79
    :cond_3
    invoke-virtual {v0}, Lׅ/wj1;->В()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_1f

    .line 84
    .line 85
    invoke-virtual {v0}, Lׅ/wj1;->В()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_1e

    .line 90
    .line 91
    new-instance v1, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    :cond_4
    iget v2, v0, Lׅ/wj1;->Х:I

    .line 97
    .line 98
    iget-object v3, v0, Lׅ/wj1;->х:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-ge v2, v3, :cond_1a

    .line 105
    .line 106
    iget-object v2, v0, Lׅ/wj1;->В:Lokhttp3/Address;

    .line 107
    .line 108
    const-string v3, "No route to "

    .line 109
    .line 110
    iget v4, v0, Lׅ/wj1;->Х:I

    .line 111
    .line 112
    iget-object v5, v0, Lׅ/wj1;->х:Ljava/util/List;

    .line 113
    .line 114
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-ge v4, v5, :cond_19

    .line 119
    .line 120
    iget-object v4, v0, Lׅ/wj1;->х:Ljava/util/List;

    .line 121
    .line 122
    iget v5, v0, Lׅ/wj1;->Х:I

    .line 123
    .line 124
    add-int/lit8 v6, v5, 0x1

    .line 125
    .line 126
    iput v6, v0, Lׅ/wj1;->Х:I

    .line 127
    .line 128
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    check-cast v4, Ljava/net/Proxy;

    .line 133
    .line 134
    iget-object v5, v0, Lׅ/wj1;->А:Lׅ/ca1;

    .line 135
    .line 136
    new-instance v6, Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 139
    .line 140
    .line 141
    iput-object v6, v0, Lׅ/wj1;->X:Ljava/lang/Object;

    .line 142
    .line 143
    invoke-virtual {v4}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    sget-object v8, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 148
    .line 149
    if-eq v7, v8, :cond_8

    .line 150
    .line 151
    invoke-virtual {v4}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    sget-object v8, Ljava/net/Proxy$Type;->SOCKS:Ljava/net/Proxy$Type;

    .line 156
    .line 157
    if-ne v7, v8, :cond_5

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_5
    invoke-virtual {v4}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    instance-of v8, v7, Ljava/net/InetSocketAddress;

    .line 165
    .line 166
    if-eqz v8, :cond_7

    .line 167
    .line 168
    check-cast v7, Ljava/net/InetSocketAddress;

    .line 169
    .line 170
    invoke-virtual {v7}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    if-nez v8, :cond_6

    .line 175
    .line 176
    invoke-virtual {v7}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    goto :goto_0

    .line 181
    :cond_6
    invoke-virtual {v8}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    :goto_0
    invoke-virtual {v7}, Ljava/net/InetSocketAddress;->getPort()I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    goto :goto_2

    .line 190
    :cond_7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    const-string v1, "Proxy.address() is not an InetSocketAddress: "

    .line 193
    .line 194
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw v1

    .line 218
    :cond_8
    :goto_1
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    invoke-virtual {v7}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    invoke-virtual {v7}, Lokhttp3/HttpUrl;->port()I

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    :goto_2
    const/4 v9, 0x1

    .line 235
    if-gt v9, v7, :cond_18

    .line 236
    .line 237
    const/high16 v9, 0x10000

    .line 238
    .line 239
    if-ge v7, v9, :cond_18

    .line 240
    .line 241
    invoke-virtual {v4}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    sget-object v9, Ljava/net/Proxy$Type;->SOCKS:Ljava/net/Proxy$Type;

    .line 246
    .line 247
    if-ne v3, v9, :cond_9

    .line 248
    .line 249
    invoke-static {v8, v7}, Ljava/net/InetSocketAddress;->createUnresolved(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    goto/16 :goto_9

    .line 257
    .line 258
    :cond_9
    sget-object v3, Lׅ/rb2;->В:Lkotlin/text/Regex;

    .line 259
    .line 260
    const-string v3, "<this>"

    .line 261
    .line 262
    invoke-static {v8, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    sget-object v3, Lׅ/rb2;->В:Lkotlin/text/Regex;

    .line 266
    .line 267
    invoke-virtual {v3, v8}, Lkotlin/text/Regex;->matches(Ljava/lang/String;)Z

    .line 268
    .line 269
    .line 270
    move-result v3

    .line 271
    if-eqz v3, :cond_a

    .line 272
    .line 273
    invoke-static {v8}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    goto :goto_3

    .line 282
    :cond_a
    iget-object v3, v5, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 283
    .line 284
    invoke-virtual {v3, v5, v8}, Lokhttp3/EventListener;->dnsStart(Lokhttp3/Call;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2}, Lokhttp3/Address;->dns()Lokhttp3/Dns;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    invoke-interface {v3, v8}, Lokhttp3/Dns;->lookup(Ljava/lang/String;)Ljava/util/List;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 296
    .line 297
    .line 298
    move-result v9

    .line 299
    if-nez v9, :cond_17

    .line 300
    .line 301
    iget-object v2, v5, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 302
    .line 303
    invoke-virtual {v2, v5, v8, v3}, Lokhttp3/EventListener;->dnsEnd(Lokhttp3/Call;Ljava/lang/String;Ljava/util/List;)V

    .line 304
    .line 305
    .line 306
    move-object v2, v3

    .line 307
    :goto_3
    iget-boolean v3, v0, Lׅ/wj1;->A:Z

    .line 308
    .line 309
    if-eqz v3, :cond_13

    .line 310
    .line 311
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 312
    .line 313
    .line 314
    move-result v3

    .line 315
    const/4 v5, 0x2

    .line 316
    if-ge v3, v5, :cond_b

    .line 317
    .line 318
    goto/16 :goto_7

    .line 319
    .line 320
    :cond_b
    new-instance v3, Ljava/util/ArrayList;

    .line 321
    .line 322
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 323
    .line 324
    .line 325
    new-instance v5, Ljava/util/ArrayList;

    .line 326
    .line 327
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 328
    .line 329
    .line 330
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 331
    .line 332
    .line 333
    move-result-object v8

    .line 334
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 335
    .line 336
    .line 337
    move-result v9

    .line 338
    if-eqz v9, :cond_d

    .line 339
    .line 340
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v9

    .line 344
    move-object v10, v9

    .line 345
    check-cast v10, Ljava/net/InetAddress;

    .line 346
    .line 347
    instance-of v10, v10, Ljava/net/Inet6Address;

    .line 348
    .line 349
    if-eqz v10, :cond_c

    .line 350
    .line 351
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    goto :goto_4

    .line 355
    :cond_c
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    goto :goto_4

    .line 359
    :cond_d
    new-instance v8, Lkotlin/Pair;

    .line 360
    .line 361
    invoke-direct {v8, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    check-cast v3, Ljava/util/List;

    .line 369
    .line 370
    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v5

    .line 374
    check-cast v5, Ljava/util/List;

    .line 375
    .line 376
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 377
    .line 378
    .line 379
    move-result v8

    .line 380
    if-nez v8, :cond_13

    .line 381
    .line 382
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 383
    .line 384
    .line 385
    move-result v8

    .line 386
    if-eqz v8, :cond_e

    .line 387
    .line 388
    goto :goto_7

    .line 389
    :cond_e
    sget-object v2, Lׅ/tb2;->В:[B

    .line 390
    .line 391
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 392
    .line 393
    .line 394
    move-result-object v3

    .line 395
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 396
    .line 397
    .line 398
    move-result-object v5

    .line 399
    invoke-static {}, Lkotlin/collections/CollectionsKt;->у()Lkotlin/collections/builders/ListBuilder;

    .line 400
    .line 401
    .line 402
    move-result-object v8

    .line 403
    :cond_f
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    if-nez v2, :cond_11

    .line 408
    .line 409
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    if-eqz v2, :cond_10

    .line 414
    .line 415
    goto :goto_6

    .line 416
    :cond_10
    invoke-virtual {v8}, Lkotlin/collections/builders/ListBuilder;->build()Lkotlin/collections/builders/ListBuilder;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    goto :goto_7

    .line 421
    :cond_11
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    if-eqz v2, :cond_12

    .line 426
    .line 427
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v2

    .line 431
    invoke-virtual {v8, v2}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    :cond_12
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 435
    .line 436
    .line 437
    move-result v2

    .line 438
    if-eqz v2, :cond_f

    .line 439
    .line 440
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    invoke-virtual {v8, v2}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    goto :goto_5

    .line 448
    :cond_13
    :goto_7
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 453
    .line 454
    .line 455
    move-result v3

    .line 456
    if-eqz v3, :cond_14

    .line 457
    .line 458
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v3

    .line 462
    check-cast v3, Ljava/net/InetAddress;

    .line 463
    .line 464
    new-instance v5, Ljava/net/InetSocketAddress;

    .line 465
    .line 466
    invoke-direct {v5, v3, v7}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    goto :goto_8

    .line 473
    :cond_14
    :goto_9
    iget-object v2, v0, Lׅ/wj1;->X:Ljava/lang/Object;

    .line 474
    .line 475
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 480
    .line 481
    .line 482
    move-result v3

    .line 483
    if-eqz v3, :cond_16

    .line 484
    .line 485
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    check-cast v3, Ljava/net/InetSocketAddress;

    .line 490
    .line 491
    new-instance v5, Lokhttp3/Route;

    .line 492
    .line 493
    iget-object v6, v0, Lׅ/wj1;->В:Lokhttp3/Address;

    .line 494
    .line 495
    invoke-direct {v5, v6, v4, v3}, Lokhttp3/Route;-><init>(Lokhttp3/Address;Ljava/net/Proxy;Ljava/net/InetSocketAddress;)V

    .line 496
    .line 497
    .line 498
    iget-object v3, v0, Lׅ/wj1;->B:Lׅ/qj1;

    .line 499
    .line 500
    monitor-enter v3

    .line 501
    :try_start_0
    iget-object v6, v3, Lׅ/qj1;->В:Ljava/util/LinkedHashSet;

    .line 502
    .line 503
    invoke-interface {v6, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 507
    monitor-exit v3

    .line 508
    if-eqz v6, :cond_15

    .line 509
    .line 510
    iget-object v3, v0, Lׅ/wj1;->x:Ljava/util/ArrayList;

    .line 511
    .line 512
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    goto :goto_a

    .line 516
    :cond_15
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    goto :goto_a

    .line 520
    :catchall_0
    move-exception v0

    .line 521
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 522
    throw v0

    .line 523
    :cond_16
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 524
    .line 525
    .line 526
    move-result v2

    .line 527
    if-nez v2, :cond_4

    .line 528
    .line 529
    goto :goto_b

    .line 530
    :cond_17
    new-instance v0, Ljava/net/UnknownHostException;

    .line 531
    .line 532
    new-instance v1, Ljava/lang/StringBuilder;

    .line 533
    .line 534
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v2}, Lokhttp3/Address;->dns()Lokhttp3/Dns;

    .line 538
    .line 539
    .line 540
    move-result-object v2

    .line 541
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    const-string v2, " returned no addresses for "

    .line 545
    .line 546
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 547
    .line 548
    .line 549
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v1

    .line 556
    invoke-direct {v0, v1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    throw v0

    .line 560
    :cond_18
    new-instance v0, Ljava/net/SocketException;

    .line 561
    .line 562
    new-instance v1, Ljava/lang/StringBuilder;

    .line 563
    .line 564
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 568
    .line 569
    .line 570
    const/16 v2, 0x3a

    .line 571
    .line 572
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 573
    .line 574
    .line 575
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 576
    .line 577
    .line 578
    const-string v2, "; port is out of range"

    .line 579
    .line 580
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 581
    .line 582
    .line 583
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v1

    .line 587
    invoke-direct {v0, v1}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    throw v0

    .line 591
    :cond_19
    new-instance v1, Ljava/net/SocketException;

    .line 592
    .line 593
    new-instance v4, Ljava/lang/StringBuilder;

    .line 594
    .line 595
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    const-string v2, "; exhausted proxy configurations: "

    .line 610
    .line 611
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 612
    .line 613
    .line 614
    iget-object v0, v0, Lׅ/wj1;->х:Ljava/util/List;

    .line 615
    .line 616
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 617
    .line 618
    .line 619
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v0

    .line 623
    invoke-direct {v1, v0}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    throw v1

    .line 627
    :cond_1a
    :goto_b
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 628
    .line 629
    .line 630
    move-result v2

    .line 631
    if-eqz v2, :cond_1b

    .line 632
    .line 633
    iget-object v2, v0, Lׅ/wj1;->x:Ljava/util/ArrayList;

    .line 634
    .line 635
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->А(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 636
    .line 637
    .line 638
    iget-object v0, v0, Lׅ/wj1;->x:Ljava/util/ArrayList;

    .line 639
    .line 640
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 641
    .line 642
    .line 643
    :cond_1b
    new-instance v0, Lׅ/w41;

    .line 644
    .line 645
    invoke-direct {v0, v1}, Lׅ/w41;-><init>(Ljava/util/ArrayList;)V

    .line 646
    .line 647
    .line 648
    iput-object v0, p0, Lׅ/ha1;->H:Lׅ/w41;

    .line 649
    .line 650
    iget-object v2, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 651
    .line 652
    iget-boolean v2, v2, Lׅ/ca1;->c:Z

    .line 653
    .line 654
    if-nez v2, :cond_1d

    .line 655
    .line 656
    iget v2, v0, Lׅ/w41;->B:I

    .line 657
    .line 658
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 659
    .line 660
    .line 661
    move-result v3

    .line 662
    if-ge v2, v3, :cond_1c

    .line 663
    .line 664
    iget v2, v0, Lׅ/w41;->B:I

    .line 665
    .line 666
    add-int/lit8 v3, v2, 0x1

    .line 667
    .line 668
    iput v3, v0, Lׅ/w41;->B:I

    .line 669
    .line 670
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    check-cast v0, Lokhttp3/Route;

    .line 675
    .line 676
    invoke-virtual {p0, v0, v1}, Lׅ/ha1;->A(Lokhttp3/Route;Ljava/util/ArrayList;)Lׅ/qn;

    .line 677
    .line 678
    .line 679
    move-result-object v0

    .line 680
    return-object v0

    .line 681
    :cond_1c
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 682
    .line 683
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 684
    .line 685
    .line 686
    throw v0

    .line 687
    :cond_1d
    new-instance v0, Ljava/io/IOException;

    .line 688
    .line 689
    const-string v1, "Canceled"

    .line 690
    .line 691
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    throw v0

    .line 695
    :cond_1e
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 696
    .line 697
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 698
    .line 699
    .line 700
    throw v0

    .line 701
    :cond_1f
    new-instance v0, Ljava/io/IOException;

    .line 702
    .line 703
    const-string v1, "exhausted all routes"

    .line 704
    .line 705
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 706
    .line 707
    .line 708
    throw v0
.end method

.method public final В(Lׅ/da1;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ha1;->р:Lkotlin/collections/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/ha1;->P:Lokhttp3/Route;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    if-eqz p1, :cond_5

    .line 17
    .line 18
    monitor-enter p1

    .line 19
    :try_start_0
    iget v0, p1, Lׅ/da1;->H:I

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    iget-boolean v0, p1, Lׅ/da1;->K:Z

    .line 26
    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_3
    iget-object v0, p1, Lׅ/da1;->А:Lokhttp3/Route;

    .line 31
    .line 32
    invoke-virtual {v0}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v3, p0, Lׅ/ha1;->у:Lokhttp3/Address;

    .line 41
    .line 42
    invoke-virtual {v3}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-static {v0, v3}, Lׅ/vb2;->В(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_4

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    iget-object v2, p1, Lׅ/da1;->А:Lokhttp3/Route;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    :goto_0
    monitor-exit p1

    .line 56
    if-eqz v2, :cond_5

    .line 57
    .line 58
    iput-object v2, p0, Lׅ/ha1;->P:Lokhttp3/Route;

    .line 59
    .line 60
    return v1

    .line 61
    :catchall_0
    move-exception v0

    .line 62
    monitor-exit p1

    .line 63
    throw v0

    .line 64
    :cond_5
    iget-object p1, p0, Lׅ/ha1;->H:Lׅ/w41;

    .line 65
    .line 66
    if-eqz p1, :cond_6

    .line 67
    .line 68
    iget v0, p1, Lׅ/w41;->B:I

    .line 69
    .line 70
    iget-object p1, p1, Lׅ/w41;->В:Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-ge v0, p1, :cond_6

    .line 77
    .line 78
    return v1

    .line 79
    :cond_6
    iget-object p1, p0, Lׅ/ha1;->Р:Lׅ/wj1;

    .line 80
    .line 81
    if-nez p1, :cond_7

    .line 82
    .line 83
    :goto_1
    return v1

    .line 84
    :cond_7
    invoke-virtual {p1}, Lׅ/wj1;->В()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    return p1
.end method

.method public final Х(Lokhttp3/HttpUrl;)Z
    .locals 3

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ha1;->у:Lokhttp3/Address;

    .line 7
    .line 8
    invoke-virtual {v0}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1}, Lokhttp3/HttpUrl;->port()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0}, Lokhttp3/HttpUrl;->port()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-ne v1, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method public final х(Lׅ/qn;Ljava/util/List;)Lׅ/xi1;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ha1;->B:Lׅ/ea1;

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/ha1;->Н:Z

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/ha1;->у:Lokhttp3/Address;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/qn;->A()Z

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    const/4 v6, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v6, 0x0

    .line 22
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const-string v7, "address"

    .line 26
    .line 27
    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, v0, Lׅ/ea1;->Х:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    const/4 v8, 0x0

    .line 41
    if-eqz v7, :cond_6

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    check-cast v7, Lׅ/da1;

    .line 48
    .line 49
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    monitor-enter v7

    .line 53
    if-eqz v6, :cond_3

    .line 54
    .line 55
    :try_start_0
    iget-object v9, v7, Lׅ/da1;->К:Lׅ/ac0;

    .line 56
    .line 57
    if-eqz v9, :cond_2

    .line 58
    .line 59
    const/4 v9, 0x1

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/4 v9, 0x0

    .line 62
    :goto_2
    if-nez v9, :cond_3

    .line 63
    .line 64
    :goto_3
    const/4 v9, 0x0

    .line 65
    goto :goto_4

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    goto :goto_5

    .line 68
    :cond_3
    invoke-virtual {v7, v2, p2}, Lׅ/da1;->Х(Lokhttp3/Address;Ljava/util/List;)Z

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    if-nez v9, :cond_4

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    invoke-virtual {v3, v7}, Lׅ/ca1;->B(Lׅ/da1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    const/4 v9, 0x1

    .line 79
    :goto_4
    monitor-exit v7

    .line 80
    if-eqz v9, :cond_1

    .line 81
    .line 82
    invoke-virtual {v7, v1}, Lׅ/da1;->y(Z)Z

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    if-eqz v9, :cond_5

    .line 87
    .line 88
    goto :goto_6

    .line 89
    :cond_5
    monitor-enter v7

    .line 90
    :try_start_1
    iput-boolean v5, v7, Lׅ/da1;->K:Z

    .line 91
    .line 92
    invoke-virtual {v3}, Lׅ/ca1;->x()Ljava/net/Socket;

    .line 93
    .line 94
    .line 95
    move-result-object v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 96
    monitor-exit v7

    .line 97
    if-eqz v8, :cond_1

    .line 98
    .line 99
    invoke-static {v8}, Lׅ/vb2;->A(Ljava/net/Socket;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :catchall_1
    move-exception p1

    .line 104
    monitor-exit v7

    .line 105
    throw p1

    .line 106
    :goto_5
    monitor-exit v7

    .line 107
    throw p1

    .line 108
    :cond_6
    move-object v7, v8

    .line 109
    :goto_6
    if-nez v7, :cond_7

    .line 110
    .line 111
    return-object v8

    .line 112
    :cond_7
    if-eqz p1, :cond_8

    .line 113
    .line 114
    iget-object p2, p1, Lׅ/qn;->К:Lokhttp3/Route;

    .line 115
    .line 116
    iput-object p2, p0, Lׅ/ha1;->P:Lokhttp3/Route;

    .line 117
    .line 118
    iget-object p1, p1, Lׅ/qn;->О:Ljava/net/Socket;

    .line 119
    .line 120
    if-eqz p1, :cond_8

    .line 121
    .line 122
    invoke-static {p1}, Lׅ/vb2;->A(Ljava/net/Socket;)V

    .line 123
    .line 124
    .line 125
    :cond_8
    iget-object p1, p0, Lׅ/ha1;->K:Lׅ/ca1;

    .line 126
    .line 127
    iget-object p2, p1, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 128
    .line 129
    invoke-virtual {p2, p1, v7}, Lokhttp3/EventListener;->connectionAcquired(Lokhttp3/Call;Lokhttp3/Connection;)V

    .line 130
    .line 131
    .line 132
    new-instance p1, Lׅ/xi1;

    .line 133
    .line 134
    invoke-direct {p1, v7}, Lׅ/xi1;-><init>(Lׅ/da1;)V

    .line 135
    .line 136
    .line 137
    return-object p1
.end method
