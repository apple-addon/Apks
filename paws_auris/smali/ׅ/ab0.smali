.class public final Lׅ/ab0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/io/BufferedInputStream;

.field public final B:Lׅ/fu;

.field public final K:Ljava/lang/String;

.field public X:Ljava/lang/String;

.field public x:I

.field public y:Ljava/util/HashMap;

.field public final А:Ljava/io/OutputStream;

.field public final В:Lׅ/lk;

.field public К:Lׅ/zp;

.field public Н:Ljava/lang/String;

.field public Х:I

.field public у:Ljava/util/HashMap;

.field public х:I


# direct methods
.method public constructor <init>(Lׅ/lk;Lׅ/fu;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/net/InetAddress;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ab0;->В:Lׅ/lk;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ab0;->B:Lׅ/fu;

    .line 7
    .line 8
    new-instance p1, Ljava/io/BufferedInputStream;

    .line 9
    .line 10
    const/16 p2, 0x2000

    .line 11
    .line 12
    invoke-direct {p1, p3, p2}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lׅ/ab0;->A:Ljava/io/BufferedInputStream;

    .line 16
    .line 17
    iput-object p4, p0, Lׅ/ab0;->А:Ljava/io/OutputStream;

    .line 18
    .line 19
    invoke-virtual {p5}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p5}, Ljava/net/InetAddress;->isAnyLocalAddress()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p5}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    const-string p1, "127.0.0.1"

    .line 42
    .line 43
    :goto_1
    iput-object p1, p0, Lׅ/ab0;->K:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p5}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_3

    .line 50
    .line 51
    invoke-virtual {p5}, Ljava/net/InetAddress;->isAnyLocalAddress()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-virtual {p5}, Ljava/net/InetAddress;->getHostName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    :cond_3
    :goto_2
    new-instance p1, Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object p1, p0, Lׅ/ab0;->у:Ljava/util/HashMap;

    .line 71
    .line 72
    return-void
.end method

.method public static A([BI)I
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    add-int/lit8 v2, v1, 0x1

    .line 4
    .line 5
    if-ge v2, p1, :cond_2

    .line 6
    .line 7
    aget-byte v3, p0, v1

    .line 8
    .line 9
    const/16 v4, 0xd

    .line 10
    .line 11
    const/16 v5, 0xa

    .line 12
    .line 13
    if-ne v3, v4, :cond_0

    .line 14
    .line 15
    aget-byte v6, p0, v2

    .line 16
    .line 17
    if-ne v6, v5, :cond_0

    .line 18
    .line 19
    add-int/lit8 v6, v1, 0x3

    .line 20
    .line 21
    if-ge v6, p1, :cond_0

    .line 22
    .line 23
    add-int/lit8 v7, v1, 0x2

    .line 24
    .line 25
    aget-byte v7, p0, v7

    .line 26
    .line 27
    if-ne v7, v4, :cond_0

    .line 28
    .line 29
    aget-byte v4, p0, v6

    .line 30
    .line 31
    if-ne v4, v5, :cond_0

    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x4

    .line 34
    .line 35
    return v1

    .line 36
    :cond_0
    if-ne v3, v5, :cond_1

    .line 37
    .line 38
    aget-byte v3, p0, v2

    .line 39
    .line 40
    if-ne v3, v5, :cond_1

    .line 41
    .line 42
    add-int/lit8 v1, v1, 0x2

    .line 43
    .line 44
    return v1

    .line 45
    :cond_1
    move v1, v2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    return v0
.end method

.method public static B(Ljava/lang/String;Ljava/util/Map;)V
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_2

    .line 4
    :cond_0
    new-instance v0, Ljava/util/StringTokenizer;

    .line 5
    .line 6
    const-string v1, "&"

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_3

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const/16 v1, 0x3d

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ltz v1, :cond_1

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v2}, Lׅ/lk;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, Lׅ/lk;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-static {p0}, Lׅ/lk;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const-string p0, ""

    .line 62
    .line 63
    :goto_1
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Ljava/util/List;

    .line 68
    .line 69
    if-nez v1, :cond_2

    .line 70
    .line 71
    new-instance v1, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    :cond_2
    invoke-interface {v1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_3
    :goto_2
    return-void
.end method


# virtual methods
.method public final А()V
    .locals 13

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    const-string v1, "text/plain"

    .line 4
    .line 5
    sget-object v2, Lׅ/ux1;->H:Lׅ/ux1;

    .line 6
    .line 7
    const-string v3, "NanoHttpd Shutdown"

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/ab0;->B:Lׅ/fu;

    .line 10
    .line 11
    iget-object v5, p0, Lׅ/ab0;->A:Ljava/io/BufferedInputStream;

    .line 12
    .line 13
    iget-object v6, p0, Lׅ/ab0;->А:Ljava/io/OutputStream;

    .line 14
    .line 15
    const/16 v7, 0x2000

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    :try_start_0
    new-array v9, v7, [B

    .line 19
    .line 20
    const/4 v10, 0x0

    .line 21
    iput v10, p0, Lׅ/ab0;->х:I

    .line 22
    .line 23
    iput v10, p0, Lׅ/ab0;->Х:I

    .line 24
    .line 25
    invoke-virtual {v5, v7}, Ljava/io/BufferedInputStream;->mark(I)V
    :try_end_0
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lׅ/ex0; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    :try_start_1
    invoke-virtual {v5, v9, v10, v7}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 29
    .line 30
    .line 31
    move-result v7
    :try_end_1
    .catch Ljavax/net/ssl/SSLException; {:try_start_1 .. :try_end_1} :catch_6
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Lׅ/ex0; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    const/4 v11, -0x1

    .line 33
    if-eq v7, v11, :cond_c

    .line 34
    .line 35
    :goto_0
    if-lez v7, :cond_1

    .line 36
    .line 37
    :try_start_2
    iget v11, p0, Lׅ/ab0;->Х:I

    .line 38
    .line 39
    add-int/2addr v11, v7

    .line 40
    iput v11, p0, Lׅ/ab0;->Х:I

    .line 41
    .line 42
    invoke-static {v9, v11}, Lׅ/ab0;->A([BI)I

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    iput v7, p0, Lׅ/ab0;->х:I

    .line 47
    .line 48
    if-lez v7, :cond_0

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    iget v7, p0, Lׅ/ab0;->Х:I

    .line 52
    .line 53
    rsub-int v11, v7, 0x2000

    .line 54
    .line 55
    invoke-virtual {v5, v9, v7, v11}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto/16 :goto_a

    .line 62
    .line 63
    :catch_0
    move-exception v0

    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :catch_1
    move-exception v0

    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :catch_2
    move-exception v0

    .line 70
    goto/16 :goto_6

    .line 71
    .line 72
    :catch_3
    move-exception v0

    .line 73
    goto/16 :goto_8

    .line 74
    .line 75
    :catch_4
    move-exception v0

    .line 76
    goto/16 :goto_9

    .line 77
    .line 78
    :cond_1
    :goto_1
    iget v7, p0, Lׅ/ab0;->х:I

    .line 79
    .line 80
    iget v11, p0, Lׅ/ab0;->Х:I

    .line 81
    .line 82
    if-ge v7, v11, :cond_2

    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/io/BufferedInputStream;->reset()V

    .line 85
    .line 86
    .line 87
    iget v7, p0, Lׅ/ab0;->х:I

    .line 88
    .line 89
    int-to-long v11, v7

    .line 90
    invoke-virtual {v5, v11, v12}, Ljava/io/BufferedInputStream;->skip(J)J

    .line 91
    .line 92
    .line 93
    :cond_2
    new-instance v5, Ljava/util/HashMap;

    .line 94
    .line 95
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 96
    .line 97
    .line 98
    iput-object v5, p0, Lׅ/ab0;->y:Ljava/util/HashMap;

    .line 99
    .line 100
    iget-object v5, p0, Lׅ/ab0;->у:Ljava/util/HashMap;

    .line 101
    .line 102
    if-nez v5, :cond_3

    .line 103
    .line 104
    new-instance v5, Ljava/util/HashMap;

    .line 105
    .line 106
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 107
    .line 108
    .line 109
    iput-object v5, p0, Lׅ/ab0;->у:Ljava/util/HashMap;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    invoke-virtual {v5}, Ljava/util/HashMap;->clear()V

    .line 113
    .line 114
    .line 115
    :goto_2
    new-instance v5, Ljava/io/BufferedReader;

    .line 116
    .line 117
    new-instance v7, Ljava/io/InputStreamReader;

    .line 118
    .line 119
    new-instance v11, Ljava/io/ByteArrayInputStream;

    .line 120
    .line 121
    iget v12, p0, Lׅ/ab0;->Х:I

    .line 122
    .line 123
    invoke-direct {v11, v9, v10, v12}, Ljava/io/ByteArrayInputStream;-><init>([BII)V

    .line 124
    .line 125
    .line 126
    invoke-direct {v7, v11}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 127
    .line 128
    .line 129
    invoke-direct {v5, v7}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 130
    .line 131
    .line 132
    new-instance v7, Ljava/util/HashMap;

    .line 133
    .line 134
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 135
    .line 136
    .line 137
    iget-object v9, p0, Lׅ/ab0;->y:Ljava/util/HashMap;

    .line 138
    .line 139
    iget-object v11, p0, Lׅ/ab0;->у:Ljava/util/HashMap;

    .line 140
    .line 141
    invoke-virtual {p0, v5, v7, v9, v11}, Lׅ/ab0;->В(Ljava/io/BufferedReader;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;)V
    :try_end_2
    .catch Ljava/net/SocketException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lׅ/ex0; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 142
    .line 143
    .line 144
    iget-object v5, p0, Lׅ/ab0;->K:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v5, :cond_4

    .line 147
    .line 148
    :try_start_3
    iget-object v9, p0, Lׅ/ab0;->у:Ljava/util/HashMap;

    .line 149
    .line 150
    const-string v11, "remote-addr"

    .line 151
    .line 152
    invoke-virtual {v9, v11, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    iget-object v9, p0, Lׅ/ab0;->у:Ljava/util/HashMap;

    .line 156
    .line 157
    const-string v11, "http-client-ip"

    .line 158
    .line 159
    invoke-virtual {v9, v11, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    :cond_4
    invoke-virtual {v7, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    check-cast v5, Ljava/lang/String;

    .line 167
    .line 168
    invoke-static {v5}, Lׅ/su0;->х(Ljava/lang/String;)I

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    iput v5, p0, Lׅ/ab0;->x:I

    .line 173
    .line 174
    if-eqz v5, :cond_b

    .line 175
    .line 176
    const-string v0, "uri"

    .line 177
    .line 178
    invoke-virtual {v7, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Ljava/lang/String;

    .line 183
    .line 184
    iput-object v0, p0, Lׅ/ab0;->X:Ljava/lang/String;

    .line 185
    .line 186
    new-instance v0, Lׅ/zp;

    .line 187
    .line 188
    iget-object v5, p0, Lׅ/ab0;->у:Ljava/util/HashMap;

    .line 189
    .line 190
    invoke-direct {v0, v5}, Lׅ/zp;-><init>(Ljava/util/HashMap;)V

    .line 191
    .line 192
    .line 193
    iput-object v0, p0, Lׅ/ab0;->К:Lׅ/zp;

    .line 194
    .line 195
    iget-object v0, p0, Lׅ/ab0;->у:Ljava/util/HashMap;

    .line 196
    .line 197
    const-string v5, "connection"

    .line 198
    .line 199
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    check-cast v0, Ljava/lang/String;

    .line 204
    .line 205
    const-string v5, "HTTP/1.1"

    .line 206
    .line 207
    iget-object v7, p0, Lׅ/ab0;->Н:Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    if-eqz v5, :cond_6

    .line 214
    .line 215
    if-eqz v0, :cond_5

    .line 216
    .line 217
    const-string v5, "(?i).*close.*"

    .line 218
    .line 219
    invoke-virtual {v0, v5}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    if-nez v0, :cond_6

    .line 224
    .line 225
    :cond_5
    const/4 v10, 0x1

    .line 226
    :cond_6
    iget-object v0, p0, Lׅ/ab0;->В:Lׅ/lk;

    .line 227
    .line 228
    invoke-virtual {v0, p0}, Lׅ/lk;->А(Lׅ/ab0;)Lׅ/ie1;

    .line 229
    .line 230
    .line 231
    move-result-object v8

    .line 232
    if-eqz v8, :cond_a

    .line 233
    .line 234
    iget-object v0, p0, Lׅ/ab0;->у:Ljava/util/HashMap;

    .line 235
    .line 236
    const-string v5, "accept-encoding"

    .line 237
    .line 238
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    check-cast v0, Ljava/lang/String;

    .line 243
    .line 244
    iget-object v5, p0, Lׅ/ab0;->К:Lׅ/zp;

    .line 245
    .line 246
    invoke-virtual {v5}, Lׅ/zp;->B()V

    .line 247
    .line 248
    .line 249
    iget v5, p0, Lׅ/ab0;->x:I

    .line 250
    .line 251
    invoke-virtual {v8, v5}, Lׅ/ie1;->у(I)V

    .line 252
    .line 253
    .line 254
    if-eqz v0, :cond_7

    .line 255
    .line 256
    const-string v5, "gzip"

    .line 257
    .line 258
    invoke-virtual {v0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-nez v0, :cond_8

    .line 263
    .line 264
    :cond_7
    const/4 v0, 0x3

    .line 265
    iput v0, v8, Lׅ/ie1;->p:I

    .line 266
    .line 267
    :cond_8
    invoke-virtual {v8, v10}, Lׅ/ie1;->y(Z)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v8, v6}, Lׅ/ie1;->х(Ljava/io/OutputStream;)V

    .line 271
    .line 272
    .line 273
    if-eqz v10, :cond_9

    .line 274
    .line 275
    invoke-virtual {v8}, Lׅ/ie1;->B()Z

    .line 276
    .line 277
    .line 278
    move-result v0
    :try_end_3
    .catch Ljava/net/SocketException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Lׅ/ex0; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 279
    if-nez v0, :cond_9

    .line 280
    .line 281
    invoke-static {v8}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v4}, Lׅ/fu;->х()V

    .line 285
    .line 286
    .line 287
    return-void

    .line 288
    :cond_9
    :try_start_4
    new-instance v0, Ljava/net/SocketException;

    .line 289
    .line 290
    invoke-direct {v0, v3}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw v0

    .line 294
    :cond_a
    new-instance v0, Lׅ/ex0;

    .line 295
    .line 296
    const-string v3, "SERVER INTERNAL ERROR: Serve() returned a null response."

    .line 297
    .line 298
    invoke-direct {v0, v2, v3}, Lׅ/ex0;-><init>(Lׅ/ux1;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    throw v0

    .line 302
    :cond_b
    new-instance v3, Lׅ/ex0;

    .line 303
    .line 304
    sget-object v5, Lׅ/ux1;->y:Lׅ/ux1;

    .line 305
    .line 306
    new-instance v9, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 309
    .line 310
    .line 311
    const-string v10, "BAD REQUEST: Syntax error. HTTP verb "

    .line 312
    .line 313
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v7, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    check-cast v0, Ljava/lang/String;

    .line 321
    .line 322
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    const-string v0, " unhandled."

    .line 326
    .line 327
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-direct {v3, v5, v0}, Lׅ/ex0;-><init>(Lׅ/ux1;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    throw v3

    .line 338
    :cond_c
    invoke-static {v5}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    invoke-static {v6}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    new-instance v0, Ljava/net/SocketException;

    .line 345
    .line 346
    invoke-direct {v0, v3}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw v0

    .line 350
    :catch_5
    invoke-static {v5}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    invoke-static {v6}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    new-instance v0, Ljava/net/SocketException;

    .line 357
    .line 358
    invoke-direct {v0, v3}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    throw v0

    .line 362
    :catch_6
    move-exception v0

    .line 363
    throw v0
    :try_end_4
    .catch Ljava/net/SocketException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Lׅ/ex0; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 364
    :goto_3
    :try_start_5
    invoke-virtual {v0}, Lׅ/ex0;->В()Lׅ/ux1;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    invoke-static {v2, v1, v0}, Lׅ/ie1;->А(Lׅ/ux1;Ljava/lang/String;Ljava/lang/String;)Lׅ/ie1;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    invoke-virtual {v0, v6}, Lׅ/ie1;->х(Ljava/io/OutputStream;)V

    .line 377
    .line 378
    .line 379
    invoke-static {v6}, Lׅ/lk;->A(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 380
    .line 381
    .line 382
    :goto_4
    invoke-static {v8}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v4}, Lׅ/fu;->х()V

    .line 386
    .line 387
    .line 388
    goto :goto_7

    .line 389
    :goto_5
    :try_start_6
    new-instance v3, Ljava/lang/StringBuilder;

    .line 390
    .line 391
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 392
    .line 393
    .line 394
    const-string v5, "SERVER INTERNAL ERROR: IOException: "

    .line 395
    .line 396
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    invoke-static {v2, v1, v0}, Lׅ/ie1;->А(Lׅ/ux1;Ljava/lang/String;Ljava/lang/String;)Lׅ/ie1;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-virtual {v0, v6}, Lׅ/ie1;->х(Ljava/io/OutputStream;)V

    .line 415
    .line 416
    .line 417
    invoke-static {v6}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    goto :goto_4

    .line 421
    :goto_6
    new-instance v3, Ljava/lang/StringBuilder;

    .line 422
    .line 423
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 424
    .line 425
    .line 426
    const-string v5, "SSL PROTOCOL FAILURE: "

    .line 427
    .line 428
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    invoke-static {v2, v1, v0}, Lׅ/ie1;->А(Lׅ/ux1;Ljava/lang/String;Ljava/lang/String;)Lׅ/ie1;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    invoke-virtual {v0, v6}, Lׅ/ie1;->х(Ljava/io/OutputStream;)V

    .line 447
    .line 448
    .line 449
    invoke-static {v6}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 450
    .line 451
    .line 452
    goto :goto_4

    .line 453
    :goto_7
    return-void

    .line 454
    :goto_8
    throw v0

    .line 455
    :goto_9
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 456
    :goto_a
    invoke-static {v8}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v4}, Lׅ/fu;->х()V

    .line 460
    .line 461
    .line 462
    throw v0
.end method

.method public final В(Ljava/io/BufferedReader;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;)V
    .locals 5

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v1, Ljava/util/StringTokenizer;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 14
    .line 15
    .line 16
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    sget-object v2, Lׅ/ux1;->y:Lׅ/ux1;

    .line 18
    .line 19
    if-eqz v0, :cond_6

    .line 20
    .line 21
    :try_start_1
    const-string v0, "method"

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p2, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_5

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/16 v2, 0x3f

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(I)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    const/4 v3, 0x0

    .line 47
    if-ltz v2, :cond_1

    .line 48
    .line 49
    add-int/lit8 v4, v2, 0x1

    .line 50
    .line 51
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-static {v4, p3}, Lׅ/ab0;->B(Ljava/lang/String;Ljava/util/Map;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-static {p3}, Lׅ/lk;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    goto :goto_0

    .line 67
    :catch_0
    move-exception p1

    .line 68
    goto :goto_3

    .line 69
    :cond_1
    invoke-static {v0}, Lׅ/lk;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    :goto_0
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, Lׅ/ab0;->Н:Ljava/lang/String;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    const-string v0, "HTTP/1.1"

    .line 87
    .line 88
    iput-object v0, p0, Lׅ/ab0;->Н:Ljava/lang/String;

    .line 89
    .line 90
    sget-object v0, Lׅ/lk;->O:Ljava/util/logging/Logger;

    .line 91
    .line 92
    sget-object v1, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 93
    .line 94
    const-string v2, "no protocol version specified, strange. Assuming HTTP/1.1."

    .line 95
    .line 96
    invoke-virtual {v0, v1, v2}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :goto_1
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    :goto_2
    if-eqz v0, :cond_4

    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-nez v1, :cond_4

    .line 114
    .line 115
    const/16 v1, 0x3a

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(I)I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-ltz v1, :cond_3

    .line 122
    .line 123
    invoke-virtual {v0, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 132
    .line 133
    invoke-virtual {v2, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    add-int/lit8 v1, v1, 0x1

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {p4, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    :cond_3
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    goto :goto_2

    .line 155
    :cond_4
    const-string p1, "uri"

    .line 156
    .line 157
    invoke-virtual {p2, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_5
    new-instance p1, Lׅ/ex0;

    .line 162
    .line 163
    const-string p2, "BAD REQUEST: Missing URI. Usage: GET /example/file.html"

    .line 164
    .line 165
    invoke-direct {p1, v2, p2}, Lׅ/ex0;-><init>(Lׅ/ux1;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw p1

    .line 169
    :cond_6
    new-instance p1, Lׅ/ex0;

    .line 170
    .line 171
    const-string p2, "BAD REQUEST: Syntax error. Usage: GET /example/file.html"

    .line 172
    .line 173
    invoke-direct {p1, v2, p2}, Lׅ/ex0;-><init>(Lׅ/ux1;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 177
    :goto_3
    new-instance p2, Lׅ/ex0;

    .line 178
    .line 179
    new-instance p3, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    const-string p4, "SERVER INTERNAL ERROR: IOException: "

    .line 182
    .line 183
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p4

    .line 190
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p3

    .line 197
    invoke-direct {p2, p3, p1}, Lׅ/ex0;-><init>(Ljava/lang/String;Ljava/io/IOException;)V

    .line 198
    .line 199
    .line 200
    throw p2
.end method
