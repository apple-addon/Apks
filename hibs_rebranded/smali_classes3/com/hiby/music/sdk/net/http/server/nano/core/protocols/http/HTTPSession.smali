.class public Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/IHTTPSession;


# static fields
.field public static final BUFSIZE:I = 0x2000

.field public static final MAX_HEADER_SIZE:I = 0x400

.field private static final MEMORY_STORE_LIMIT:I = 0x400

.field public static final POST_DATA:Ljava/lang/String; = "postData"

.field private static final REQUEST_BUFFER_LEN:I = 0x200

.field private static lastResponse:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;


# instance fields
.field private acceptSocket:Ljava/net/Socket;

.field private cookies:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/CookieHandler;

.field private headers:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

.field private final inputStream:Ljava/io/BufferedInputStream;

.field private method:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

.field private final outputStream:Ljava/io/OutputStream;

.field private parms:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private protocolVersion:Ljava/lang/String;

.field private queryParameterString:Ljava/lang/String;

.field private remoteIp:Ljava/lang/String;

.field private response:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

.field private rlen:I

.field private splitbyte:I

.field private final tempFileManager:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;

.field private uri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;Ljava/io/InputStream;Ljava/io/OutputStream;)V
    .locals 7

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/net/InetAddress;Ljava/net/Socket;)V

    return-void
.end method

.method public constructor <init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/net/InetAddress;)V
    .locals 7

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 2
    invoke-direct/range {v0 .. v6}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/net/InetAddress;Ljava/net/Socket;)V

    return-void
.end method

.method public constructor <init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/net/InetAddress;Ljava/net/Socket;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 5
    iput-object p2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->tempFileManager:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;

    .line 6
    new-instance p1, Ljava/io/BufferedInputStream;

    const/16 p2, 0x2000

    invoke-direct {p1, p3, p2}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 7
    iput-object p4, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 8
    invoke-virtual {p5}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {p5}, Ljava/net/InetAddress;->isAnyLocalAddress()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p5}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_1
    :goto_0
    const-string p1, "127.0.0.1"

    :goto_1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->remoteIp:Ljava/lang/String;

    .line 9
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 10
    iput-object p6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->acceptSocket:Ljava/net/Socket;

    return-void
.end method

.method private decodeHeader(Ljava/io/BufferedReader;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/BufferedReader;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;
        }
    .end annotation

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

    .line 17
    if-eqz v0, :cond_6

    .line 18
    .line 19
    const-string v0, "method"

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {p2, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_5

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/16 v2, 0x3f

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(I)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x0

    .line 45
    if-ltz v2, :cond_1

    .line 46
    .line 47
    add-int/lit8 v4, v2, 0x1

    .line 48
    .line 49
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-direct {p0, v4, p3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->decodeParms(Ljava/lang/String;Ljava/util/Map;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    invoke-static {p3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->decodePercent(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    goto :goto_0

    .line 65
    :catch_0
    move-exception p1

    .line 66
    goto :goto_3

    .line 67
    :cond_1
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->decodePercent(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    :goto_0
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->protocolVersion:Ljava/lang/String;

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    const-string v0, "HTTP/1.1"

    .line 85
    .line 86
    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->protocolVersion:Ljava/lang/String;

    .line 87
    .line 88
    sget-object v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->LOG:Ljava/util/logging/Logger;

    .line 89
    .line 90
    sget-object v1, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 91
    .line 92
    const-string v2, "no protocol version specified, strange. Assuming HTTP/1.1."

    .line 93
    .line 94
    invoke-virtual {v0, v1, v2}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :goto_1
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    :goto_2
    if-eqz v0, :cond_4

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-nez v1, :cond_4

    .line 112
    .line 113
    const/16 v1, 0x3a

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(I)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-ltz v1, :cond_3

    .line 120
    .line 121
    invoke-virtual {v0, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 130
    .line 131
    invoke-virtual {v2, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    add-int/lit8 v1, v1, 0x1

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-interface {p4, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    :cond_3
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    goto :goto_2

    .line 153
    :cond_4
    const-string p1, "uri"

    .line 154
    .line 155
    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_5
    new-instance p1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 160
    .line 161
    sget-object p2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->BAD_REQUEST:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 162
    .line 163
    const-string p3, "BAD REQUEST: Missing URI. Usage: GET /example/file.html"

    .line 164
    .line 165
    invoke-direct {p1, p2, p3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw p1

    .line 169
    :cond_6
    new-instance p1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 170
    .line 171
    sget-object p2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->BAD_REQUEST:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 172
    .line 173
    const-string p3, "BAD REQUEST: Syntax error. Usage: GET /example/file.html"

    .line 174
    .line 175
    invoke-direct {p1, p2, p3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 179
    :goto_3
    new-instance p2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 180
    .line 181
    sget-object p3, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->INTERNAL_ERROR:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 182
    .line 183
    new-instance p4, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 186
    .line 187
    .line 188
    const-string v0, "SERVER INTERNAL ERROR: IOException: "

    .line 189
    .line 190
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p4

    .line 204
    invoke-direct {p2, p3, p4, p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 205
    .line 206
    .line 207
    throw p2
.end method

.method private decodeMultipartFormData(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;Ljava/nio/ByteBuffer;Ljava/util/Map;Ljava/util/Map;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;",
            "Ljava/nio/ByteBuffer;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getBoundary()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v4}, Ljava/lang/String;->getBytes()[B

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-direct {v1, v0, v4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->getBoundaryPositions(Ljava/nio/ByteBuffer;[B)[I

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    array-length v5, v4

    .line 22
    const/4 v6, 0x2

    .line 23
    if-lt v5, v6, :cond_10

    .line 24
    .line 25
    const/16 v5, 0x400

    .line 26
    .line 27
    new-array v7, v5, [B

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    :goto_0
    array-length v11, v4

    .line 33
    const/4 v12, 0x1

    .line 34
    sub-int/2addr v11, v12

    .line 35
    if-ge v9, v11, :cond_f

    .line 36
    .line 37
    aget v11, v4, v9

    .line 38
    .line 39
    invoke-virtual {v0, v11}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 40
    .line 41
    .line 42
    invoke-virtual/range {p2 .. p2}, Ljava/nio/Buffer;->remaining()I

    .line 43
    .line 44
    .line 45
    move-result v11

    .line 46
    if-ge v11, v5, :cond_0

    .line 47
    .line 48
    invoke-virtual/range {p2 .. p2}, Ljava/nio/Buffer;->remaining()I

    .line 49
    .line 50
    .line 51
    move-result v11

    .line 52
    goto :goto_1

    .line 53
    :catch_0
    move-exception v0

    .line 54
    goto/16 :goto_b

    .line 55
    .line 56
    :catch_1
    move-exception v0

    .line 57
    goto/16 :goto_c

    .line 58
    .line 59
    :cond_0
    const/16 v11, 0x400

    .line 60
    .line 61
    :goto_1
    invoke-virtual {v0, v7, v8, v11}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 62
    .line 63
    .line 64
    new-instance v13, Ljava/io/BufferedReader;

    .line 65
    .line 66
    new-instance v14, Ljava/io/InputStreamReader;

    .line 67
    .line 68
    new-instance v15, Ljava/io/ByteArrayInputStream;

    .line 69
    .line 70
    invoke-direct {v15, v7, v8, v11}, Ljava/io/ByteArrayInputStream;-><init>([BII)V

    .line 71
    .line 72
    .line 73
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getEncoding()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v16

    .line 77
    invoke-static/range {v16 .. v16}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    invoke-direct {v14, v15, v5}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 82
    .line 83
    .line 84
    invoke-direct {v13, v14, v11}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v13}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    if-eqz v5, :cond_e

    .line 92
    .line 93
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getBoundary()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v14

    .line 97
    invoke-virtual {v5, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_e

    .line 102
    .line 103
    invoke-virtual {v13}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    const/4 v14, 0x0

    .line 108
    move-object v15, v14

    .line 109
    move-object/from16 v16, v15

    .line 110
    .line 111
    const/16 v17, 0x2

    .line 112
    .line 113
    :goto_2
    if-eqz v5, :cond_7

    .line 114
    .line 115
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v18

    .line 119
    invoke-virtual/range {v18 .. v18}, Ljava/lang/String;->length()I

    .line 120
    .line 121
    .line 122
    move-result v18

    .line 123
    if-lez v18, :cond_7

    .line 124
    .line 125
    sget-object v8, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->CONTENT_DISPOSITION_PATTERN:Ljava/util/regex/Pattern;

    .line 126
    .line 127
    invoke-virtual {v8, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->matches()Z

    .line 132
    .line 133
    .line 134
    move-result v19

    .line 135
    if-eqz v19, :cond_5

    .line 136
    .line 137
    invoke-virtual {v8, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    sget-object v6, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->CONTENT_DISPOSITION_ATTRIBUTE_PATTERN:Ljava/util/regex/Pattern;

    .line 142
    .line 143
    invoke-virtual {v6, v8}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    :goto_3
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->find()Z

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-eqz v8, :cond_5

    .line 152
    .line 153
    invoke-virtual {v6, v12}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    const-string v12, "name"

    .line 158
    .line 159
    invoke-virtual {v12, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 160
    .line 161
    .line 162
    move-result v12

    .line 163
    if-eqz v12, :cond_1

    .line 164
    .line 165
    const/4 v12, 0x2

    .line 166
    invoke-virtual {v6, v12}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    :goto_4
    move-object v14, v8

    .line 171
    goto :goto_5

    .line 172
    :cond_1
    const-string v12, "filename"

    .line 173
    .line 174
    invoke-virtual {v12, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    if-eqz v8, :cond_4

    .line 179
    .line 180
    const/4 v8, 0x2

    .line 181
    invoke-virtual {v6, v8}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v12

    .line 185
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    if-nez v8, :cond_3

    .line 190
    .line 191
    if-lez v10, :cond_2

    .line 192
    .line 193
    new-instance v8, Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v8, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    add-int/lit8 v14, v10, 0x1

    .line 202
    .line 203
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v10

    .line 207
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    move-object v15, v12

    .line 215
    move v10, v14

    .line 216
    goto :goto_4

    .line 217
    :cond_2
    add-int/lit8 v10, v10, 0x1

    .line 218
    .line 219
    :cond_3
    move-object v15, v12

    .line 220
    :cond_4
    :goto_5
    const/4 v12, 0x1

    .line 221
    goto :goto_3

    .line 222
    :cond_5
    sget-object v6, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->CONTENT_TYPE_PATTERN:Ljava/util/regex/Pattern;

    .line 223
    .line 224
    invoke-virtual {v6, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    .line 229
    .line 230
    .line 231
    move-result v6

    .line 232
    if-eqz v6, :cond_6

    .line 233
    .line 234
    const/4 v12, 0x2

    .line 235
    invoke-virtual {v5, v12}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    move-object/from16 v16, v5

    .line 244
    .line 245
    goto :goto_6

    .line 246
    :cond_6
    const/4 v12, 0x2

    .line 247
    :goto_6
    invoke-virtual {v13}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v5

    .line 251
    add-int/lit8 v17, v17, 0x1

    .line 252
    .line 253
    const/4 v6, 0x2

    .line 254
    const/4 v8, 0x0

    .line 255
    const/4 v12, 0x1

    .line 256
    goto/16 :goto_2

    .line 257
    .line 258
    :cond_7
    const/4 v12, 0x2

    .line 259
    const/4 v5, 0x0

    .line 260
    :goto_7
    add-int/lit8 v6, v17, -0x1

    .line 261
    .line 262
    if-lez v17, :cond_8

    .line 263
    .line 264
    invoke-direct {v1, v7, v5}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->scipOverNewLine([BI)I

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    move/from16 v17, v6

    .line 269
    .line 270
    goto :goto_7

    .line 271
    :cond_8
    add-int/lit8 v11, v11, -0x4

    .line 272
    .line 273
    if-ge v5, v11, :cond_d

    .line 274
    .line 275
    aget v6, v4, v9

    .line 276
    .line 277
    add-int/2addr v6, v5

    .line 278
    add-int/lit8 v9, v9, 0x1

    .line 279
    .line 280
    aget v5, v4, v9

    .line 281
    .line 282
    add-int/lit8 v5, v5, -0x4

    .line 283
    .line 284
    invoke-virtual {v0, v6}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 285
    .line 286
    .line 287
    invoke-interface {v2, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    check-cast v8, Ljava/util/List;

    .line 292
    .line 293
    if-nez v8, :cond_9

    .line 294
    .line 295
    new-instance v8, Ljava/util/ArrayList;

    .line 296
    .line 297
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 298
    .line 299
    .line 300
    invoke-interface {v2, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    :cond_9
    if-nez v16, :cond_a

    .line 304
    .line 305
    sub-int/2addr v5, v6

    .line 306
    new-array v5, v5, [B

    .line 307
    .line 308
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 309
    .line 310
    .line 311
    new-instance v6, Ljava/lang/String;

    .line 312
    .line 313
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getEncoding()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v11

    .line 317
    invoke-direct {v6, v5, v11}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 318
    .line 319
    .line 320
    invoke-interface {v8, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    goto :goto_a

    .line 324
    :cond_a
    sub-int/2addr v5, v6

    .line 325
    invoke-direct {v1, v0, v6, v5, v15}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->saveTmpFile(Ljava/nio/ByteBuffer;IILjava/lang/String;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    invoke-interface {v3, v14}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v6

    .line 333
    if-nez v6, :cond_b

    .line 334
    .line 335
    invoke-interface {v3, v14, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    goto :goto_9

    .line 339
    :cond_b
    const/4 v6, 0x2

    .line 340
    :goto_8
    new-instance v11, Ljava/lang/StringBuilder;

    .line 341
    .line 342
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v11

    .line 355
    invoke-interface {v3, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v11

    .line 359
    if-eqz v11, :cond_c

    .line 360
    .line 361
    add-int/lit8 v6, v6, 0x1

    .line 362
    .line 363
    goto :goto_8

    .line 364
    :cond_c
    new-instance v11, Ljava/lang/StringBuilder;

    .line 365
    .line 366
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v6

    .line 379
    invoke-interface {v3, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    :goto_9
    invoke-interface {v8, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    :goto_a
    const/16 v5, 0x400

    .line 386
    .line 387
    const/4 v6, 0x2

    .line 388
    const/4 v8, 0x0

    .line 389
    goto/16 :goto_0

    .line 390
    .line 391
    :cond_d
    new-instance v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 392
    .line 393
    sget-object v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->INTERNAL_ERROR:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 394
    .line 395
    const-string v3, "Multipart header size exceeds MAX_HEADER_SIZE."

    .line 396
    .line 397
    invoke-direct {v0, v2, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    throw v0

    .line 401
    :cond_e
    new-instance v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 402
    .line 403
    sget-object v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->BAD_REQUEST:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 404
    .line 405
    const-string v3, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary."

    .line 406
    .line 407
    invoke-direct {v0, v2, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    throw v0

    .line 411
    :cond_f
    return-void

    .line 412
    :cond_10
    new-instance v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 413
    .line 414
    sget-object v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->BAD_REQUEST:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 415
    .line 416
    const-string v3, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings."

    .line 417
    .line 418
    invoke-direct {v0, v2, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    throw v0
    :try_end_0
    .catch Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 422
    :goto_b
    new-instance v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 423
    .line 424
    sget-object v3, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->INTERNAL_ERROR:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 425
    .line 426
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-direct {v2, v3, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    throw v2

    .line 434
    :goto_c
    throw v0
.end method

.method private decodeParms(Ljava/lang/String;Ljava/util/Map;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->queryParameterString:Ljava/lang/String;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->queryParameterString:Ljava/lang/String;

    .line 9
    .line 10
    new-instance v1, Ljava/util/StringTokenizer;

    .line 11
    .line 12
    const-string v2, "&"

    .line 13
    .line 14
    invoke-direct {v1, p1, v2}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_3

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/16 v2, 0x3d

    .line 28
    .line 29
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(I)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-ltz v2, :cond_1

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-static {v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->decodePercent(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    add-int/lit8 v2, v2, 0x1

    .line 49
    .line 50
    invoke-virtual {p1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->decodePercent(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-static {p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->decodePercent(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    move-object p1, v0

    .line 68
    :goto_1
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Ljava/util/List;

    .line 73
    .line 74
    if-nez v2, :cond_2

    .line 75
    .line 76
    new-instance v2, Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-interface {p2, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    :cond_2
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    return-void
.end method

.method private findHeaderEnd([BI)I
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
    if-ge v2, p2, :cond_2

    .line 6
    .line 7
    aget-byte v3, p1, v1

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
    aget-byte v6, p1, v2

    .line 16
    .line 17
    if-ne v6, v5, :cond_0

    .line 18
    .line 19
    add-int/lit8 v6, v1, 0x3

    .line 20
    .line 21
    if-ge v6, p2, :cond_0

    .line 22
    .line 23
    add-int/lit8 v7, v1, 0x2

    .line 24
    .line 25
    aget-byte v7, p1, v7

    .line 26
    .line 27
    if-ne v7, v4, :cond_0

    .line 28
    .line 29
    aget-byte v4, p1, v6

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
    aget-byte v3, p1, v2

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

.method private getBoundaryPositions(Ljava/nio/ByteBuffer;[B)[I
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [I

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    array-length v3, p2

    .line 9
    if-ge v2, v3, :cond_0

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_0
    array-length v2, p2

    .line 13
    add-int/lit16 v2, v2, 0x1000

    .line 14
    .line 15
    new-array v3, v2, [B

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v4, v2

    .line 29
    :goto_0
    invoke-virtual {p1, v3, v0, v4}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    .line 32
    array-length v5, p2

    .line 33
    sub-int/2addr v4, v5

    .line 34
    const/4 v5, 0x0

    .line 35
    :cond_2
    const/4 v6, 0x0

    .line 36
    :goto_1
    if-ge v6, v4, :cond_6

    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    :goto_2
    array-length v8, p2

    .line 40
    if-ge v7, v8, :cond_5

    .line 41
    .line 42
    add-int v8, v6, v7

    .line 43
    .line 44
    aget-byte v8, v3, v8

    .line 45
    .line 46
    aget-byte v9, p2, v7

    .line 47
    .line 48
    if-eq v8, v9, :cond_3

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    array-length v8, p2

    .line 52
    add-int/lit8 v8, v8, -0x1

    .line 53
    .line 54
    if-ne v7, v8, :cond_4

    .line 55
    .line 56
    array-length v8, v1

    .line 57
    add-int/lit8 v8, v8, 0x1

    .line 58
    .line 59
    new-array v8, v8, [I

    .line 60
    .line 61
    array-length v9, v1

    .line 62
    invoke-static {v1, v0, v8, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 63
    .line 64
    .line 65
    array-length v1, v1

    .line 66
    add-int v9, v5, v6

    .line 67
    .line 68
    aput v9, v8, v1

    .line 69
    .line 70
    move-object v1, v8

    .line 71
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_5
    :goto_3
    add-int/lit8 v6, v6, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_6
    add-int/2addr v5, v4

    .line 78
    array-length v4, p2

    .line 79
    sub-int v4, v2, v4

    .line 80
    .line 81
    array-length v6, p2

    .line 82
    invoke-static {v3, v4, v3, v0, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 83
    .line 84
    .line 85
    array-length v4, p2

    .line 86
    sub-int v4, v2, v4

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-ge v6, v4, :cond_7

    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    :cond_7
    array-length v6, p2

    .line 99
    invoke-virtual {p1, v3, v6, v4}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 100
    .line 101
    .line 102
    if-gtz v4, :cond_2

    .line 103
    .line 104
    return-object v1
.end method

.method private getTmpBucket()Ljava/io/RandomAccessFile;
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->tempFileManager:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;->createTempFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Ljava/io/RandomAccessFile;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v2, "rw"

    .line 15
    .line 16
    invoke-direct {v1, v0, v2}, Ljava/io/RandomAccessFile;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-object v1

    .line 20
    :catch_0
    move-exception v0

    .line 21
    new-instance v1, Ljava/lang/Error;

    .line 22
    .line 23
    invoke-direct {v1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    throw v1
.end method

.method private saveTmpFile(Ljava/nio/ByteBuffer;IILjava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    if-lez p3, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->tempFileManager:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;

    .line 5
    .line 6
    invoke-interface {v1, p4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;->createTempFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;

    .line 7
    .line 8
    .line 9
    move-result-object p4

    .line 10
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v1, Ljava/io/FileOutputStream;

    .line 15
    .line 16
    invoke-interface {p4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-direct {v1, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 21
    .line 22
    .line 23
    :try_start_1
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    add-int/2addr p2, p3

    .line 32
    invoke-virtual {v2, p2}, Ljava/nio/Buffer;->limit(I)Ljava/nio/Buffer;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, p1}, Ljava/nio/channels/FileChannel;->write(Ljava/nio/ByteBuffer;)I

    .line 40
    .line 41
    .line 42
    invoke-interface {p4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;->getName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    invoke-static {v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    move-object v0, v1

    .line 52
    goto :goto_1

    .line 53
    :catch_0
    move-exception p1

    .line 54
    move-object v0, v1

    .line 55
    goto :goto_0

    .line 56
    :catchall_1
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :catch_1
    move-exception p1

    .line 59
    :goto_0
    :try_start_2
    new-instance p2, Ljava/lang/Error;

    .line 60
    .line 61
    invoke-direct {p2, p1}, Ljava/lang/Error;-><init>(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    throw p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 65
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    throw p1

    .line 69
    :cond_0
    const-string p1, ""

    .line 70
    .line 71
    :goto_2
    return-object p1
.end method

.method private scipOverNewLine([BI)I
    .locals 2

    .line 1
    :goto_0
    aget-byte v0, p1, p2

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    add-int/lit8 p2, p2, 0x1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 11
    .line 12
    return p2
.end method


# virtual methods
.method public execute()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    const-string v1, "text/plain"

    .line 4
    .line 5
    const/16 v2, 0x2000

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    :try_start_0
    new-array v4, v2, [B

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    iput v5, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->splitbyte:I

    .line 12
    .line 13
    iput v5, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->rlen:I

    .line 14
    .line 15
    iget-object v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 16
    .line 17
    invoke-virtual {v6, v2}, Ljava/io/BufferedInputStream;->mark(I)V
    :try_end_0
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    :try_start_1
    iget-object v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 21
    .line 22
    invoke-virtual {v6, v4, v5, v2}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 23
    .line 24
    .line 25
    move-result v2
    :try_end_1
    .catch Ljavax/net/ssl/SSLException; {:try_start_1 .. :try_end_1} :catch_6
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    const/4 v6, -0x1

    .line 27
    if-eq v2, v6, :cond_d

    .line 28
    .line 29
    :goto_0
    if-lez v2, :cond_1

    .line 30
    .line 31
    :try_start_2
    iget v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->rlen:I

    .line 32
    .line 33
    add-int/2addr v6, v2

    .line 34
    iput v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->rlen:I

    .line 35
    .line 36
    invoke-direct {p0, v4, v6}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->findHeaderEnd([BI)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    iput v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->splitbyte:I

    .line 41
    .line 42
    if-lez v2, :cond_0

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_0
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 46
    .line 47
    iget v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->rlen:I

    .line 48
    .line 49
    rsub-int v7, v6, 0x2000

    .line 50
    .line 51
    invoke-virtual {v2, v4, v6, v7}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    goto/16 :goto_d

    .line 58
    .line 59
    :catch_0
    move-exception v0

    .line 60
    goto/16 :goto_7

    .line 61
    .line 62
    :catch_1
    move-exception v0

    .line 63
    goto/16 :goto_8

    .line 64
    .line 65
    :catch_2
    move-exception v0

    .line 66
    goto/16 :goto_9

    .line 67
    .line 68
    :catch_3
    move-exception v0

    .line 69
    goto/16 :goto_b

    .line 70
    .line 71
    :catch_4
    move-exception v0

    .line 72
    goto/16 :goto_c

    .line 73
    .line 74
    :cond_1
    :goto_1
    iget v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->splitbyte:I

    .line 75
    .line 76
    iget v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->rlen:I

    .line 77
    .line 78
    if-ge v2, v6, :cond_2

    .line 79
    .line 80
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/io/BufferedInputStream;->reset()V

    .line 83
    .line 84
    .line 85
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 86
    .line 87
    iget v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->splitbyte:I

    .line 88
    .line 89
    int-to-long v6, v6

    .line 90
    invoke-virtual {v2, v6, v7}, Ljava/io/BufferedInputStream;->skip(J)J

    .line 91
    .line 92
    .line 93
    :cond_2
    new-instance v2, Ljava/util/HashMap;

    .line 94
    .line 95
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 96
    .line 97
    .line 98
    iput-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->parms:Ljava/util/Map;

    .line 99
    .line 100
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 101
    .line 102
    if-nez v2, :cond_3

    .line 103
    .line 104
    new-instance v2, Ljava/util/HashMap;

    .line 105
    .line 106
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 107
    .line 108
    .line 109
    iput-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    invoke-interface {v2}, Ljava/util/Map;->clear()V

    .line 113
    .line 114
    .line 115
    :goto_2
    new-instance v2, Ljava/io/BufferedReader;

    .line 116
    .line 117
    new-instance v6, Ljava/io/InputStreamReader;

    .line 118
    .line 119
    new-instance v7, Ljava/io/ByteArrayInputStream;

    .line 120
    .line 121
    iget v8, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->rlen:I

    .line 122
    .line 123
    invoke-direct {v7, v4, v5, v8}, Ljava/io/ByteArrayInputStream;-><init>([BII)V

    .line 124
    .line 125
    .line 126
    invoke-direct {v6, v7}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 127
    .line 128
    .line 129
    invoke-direct {v2, v6}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 130
    .line 131
    .line 132
    new-instance v4, Ljava/util/HashMap;

    .line 133
    .line 134
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 135
    .line 136
    .line 137
    iget-object v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->parms:Ljava/util/Map;

    .line 138
    .line 139
    iget-object v7, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 140
    .line 141
    invoke-direct {p0, v2, v4, v6, v7}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->decodeHeader(Ljava/io/BufferedReader;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V

    .line 142
    .line 143
    .line 144
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->remoteIp:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v2, :cond_4

    .line 147
    .line 148
    iget-object v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 149
    .line 150
    const-string v7, "remote-addr"

    .line 151
    .line 152
    invoke-interface {v6, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 156
    .line 157
    const-string v6, "http-client-ip"

    .line 158
    .line 159
    iget-object v7, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->remoteIp:Ljava/lang/String;

    .line 160
    .line 161
    invoke-interface {v2, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    :cond_4
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    check-cast v2, Ljava/lang/String;

    .line 169
    .line 170
    invoke-static {v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;->lookup(Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    iput-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->method:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 175
    .line 176
    if-eqz v2, :cond_c

    .line 177
    .line 178
    const-string v0, "uri"

    .line 179
    .line 180
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Ljava/lang/String;

    .line 185
    .line 186
    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->uri:Ljava/lang/String;

    .line 187
    .line 188
    new-instance v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/CookieHandler;

    .line 189
    .line 190
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 191
    .line 192
    invoke-direct {v0, v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/CookieHandler;-><init>(Ljava/util/Map;)V

    .line 193
    .line 194
    .line 195
    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->cookies:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/CookieHandler;

    .line 196
    .line 197
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 198
    .line 199
    const-string v2, "connection"

    .line 200
    .line 201
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    check-cast v0, Ljava/lang/String;

    .line 206
    .line 207
    const-string v2, "HTTP/1.1"

    .line 208
    .line 209
    iget-object v4, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->protocolVersion:Ljava/lang/String;

    .line 210
    .line 211
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-eqz v2, :cond_6

    .line 216
    .line 217
    if-eqz v0, :cond_5

    .line 218
    .line 219
    const-string v2, "(?i).*close.*"

    .line 220
    .line 221
    invoke-virtual {v0, v2}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-nez v0, :cond_6

    .line 226
    .line 227
    :cond_5
    const/4 v0, 0x1

    .line 228
    goto :goto_3

    .line 229
    :cond_6
    const/4 v0, 0x0

    .line 230
    :goto_3
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 231
    .line 232
    invoke-virtual {v2, p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->handle(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/IHTTPSession;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    iput-object v3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->response:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 237
    .line 238
    sget-object v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->lastResponse:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 239
    .line 240
    if-eqz v2, :cond_7

    .line 241
    .line 242
    invoke-virtual {v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->breakTransporting()V

    .line 243
    .line 244
    .line 245
    :cond_7
    sput-object v3, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->lastResponse:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 246
    .line 247
    if-eqz v3, :cond_b

    .line 248
    .line 249
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 250
    .line 251
    const-string v4, "accept-encoding"

    .line 252
    .line 253
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    check-cast v2, Ljava/lang/String;

    .line 258
    .line 259
    iget-object v4, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->cookies:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/CookieHandler;

    .line 260
    .line 261
    invoke-virtual {v4, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/CookieHandler;->unloadQueue(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;)V

    .line 262
    .line 263
    .line 264
    iget-object v4, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->method:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 265
    .line 266
    invoke-virtual {v3, v4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->setRequestMethod(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;)V

    .line 267
    .line 268
    .line 269
    if-eqz v2, :cond_8

    .line 270
    .line 271
    const-string v4, "gzip"

    .line 272
    .line 273
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-nez v2, :cond_9

    .line 278
    .line 279
    :cond_8
    invoke-virtual {v3, v5}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->setUseGzip(Z)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 280
    .line 281
    .line 282
    :cond_9
    invoke-virtual {v3, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->setKeepAlive(Z)V

    .line 283
    .line 284
    .line 285
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 286
    .line 287
    invoke-virtual {v3, v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->send(Ljava/io/OutputStream;)V

    .line 288
    .line 289
    .line 290
    if-eqz v0, :cond_a

    .line 291
    .line 292
    invoke-virtual {v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->isCloseConnection()Z

    .line 293
    .line 294
    .line 295
    move-result v0
    :try_end_2
    .catch Ljava/net/SocketException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 296
    if-nez v0, :cond_a

    .line 297
    .line 298
    :goto_4
    invoke-static {v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->tempFileManager:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;

    .line 302
    .line 303
    invoke-interface {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;->clear()V

    .line 304
    .line 305
    .line 306
    goto/16 :goto_a

    .line 307
    .line 308
    :cond_a
    :try_start_3
    new-instance v0, Ljava/net/SocketException;

    .line 309
    .line 310
    const-string v2, "NanoHttpd Shutdown, !keepAlive || r.isCloseConnection()"

    .line 311
    .line 312
    invoke-direct {v0, v2}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    throw v0

    .line 316
    :cond_b
    new-instance v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 317
    .line 318
    sget-object v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->INTERNAL_ERROR:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 319
    .line 320
    const-string v4, "SERVER INTERNAL ERROR: Serve() returned a null response."

    .line 321
    .line 322
    invoke-direct {v0, v2, v4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    throw v0

    .line 326
    :cond_c
    new-instance v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 327
    .line 328
    sget-object v5, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->BAD_REQUEST:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 329
    .line 330
    new-instance v6, Ljava/lang/StringBuilder;

    .line 331
    .line 332
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 333
    .line 334
    .line 335
    const-string v7, "BAD REQUEST: Syntax error. HTTP verb "

    .line 336
    .line 337
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    check-cast v0, Ljava/lang/String;

    .line 345
    .line 346
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    const-string v0, " unhandled."

    .line 350
    .line 351
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    invoke-direct {v2, v5, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    throw v2

    .line 362
    :cond_d
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 363
    .line 364
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 368
    .line 369
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    new-instance v0, Ljava/net/SocketException;

    .line 373
    .line 374
    const-string v2, "NanoHttpd Shutdown, read==-1"

    .line 375
    .line 376
    invoke-direct {v0, v2}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    throw v0

    .line 380
    :catch_5
    move-exception v0

    .line 381
    goto :goto_5

    .line 382
    :catch_6
    move-exception v0

    .line 383
    goto :goto_6

    .line 384
    :goto_5
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 385
    .line 386
    invoke-static {v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 390
    .line 391
    invoke-static {v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    new-instance v2, Ljava/net/SocketException;

    .line 395
    .line 396
    new-instance v4, Ljava/lang/StringBuilder;

    .line 397
    .line 398
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 399
    .line 400
    .line 401
    const-string v5, "NanoHttpd Shutdown, IOException:"

    .line 402
    .line 403
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    invoke-direct {v2, v0}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    throw v2

    .line 421
    :goto_6
    const-string v2, "###SSLException###"

    .line 422
    .line 423
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    throw v0
    :try_end_3
    .catch Ljava/net/SocketException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 427
    :goto_7
    :try_start_4
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;->getStatus()Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 428
    .line 429
    .line 430
    move-result-object v2

    .line 431
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    invoke-static {v2, v1, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 440
    .line 441
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->send(Ljava/io/OutputStream;)V

    .line 442
    .line 443
    .line 444
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 445
    .line 446
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 447
    .line 448
    .line 449
    goto/16 :goto_4

    .line 450
    .line 451
    :goto_8
    sget-object v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->INTERNAL_ERROR:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 452
    .line 453
    new-instance v4, Ljava/lang/StringBuilder;

    .line 454
    .line 455
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 456
    .line 457
    .line 458
    const-string v5, "SERVER INTERNAL ERROR: IOException: "

    .line 459
    .line 460
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 461
    .line 462
    .line 463
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 468
    .line 469
    .line 470
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    invoke-static {v2, v1, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 479
    .line 480
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->send(Ljava/io/OutputStream;)V

    .line 481
    .line 482
    .line 483
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 484
    .line 485
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 486
    .line 487
    .line 488
    goto/16 :goto_4

    .line 489
    .line 490
    :goto_9
    sget-object v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->INTERNAL_ERROR:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 491
    .line 492
    new-instance v4, Ljava/lang/StringBuilder;

    .line 493
    .line 494
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 495
    .line 496
    .line 497
    const-string v5, "SSL PROTOCOL FAILURE: "

    .line 498
    .line 499
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    invoke-static {v2, v1, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 518
    .line 519
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->send(Ljava/io/OutputStream;)V

    .line 520
    .line 521
    .line 522
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 523
    .line 524
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 525
    .line 526
    .line 527
    goto/16 :goto_4

    .line 528
    .line 529
    :goto_a
    return-void

    .line 530
    :goto_b
    throw v0

    .line 531
    :goto_c
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 532
    :goto_d
    invoke-static {v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 533
    .line 534
    .line 535
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->tempFileManager:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;

    .line 536
    .line 537
    invoke-interface {v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;->clear()V

    .line 538
    .line 539
    .line 540
    throw v0
.end method

.method public getAcceptSocket()Ljava/net/Socket;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->acceptSocket:Ljava/net/Socket;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBodySize()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 2
    .line 3
    const-string v1, "content-length"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    return-wide v0

    .line 24
    :cond_0
    iget v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->splitbyte:I

    .line 25
    .line 26
    iget v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->rlen:I

    .line 27
    .line 28
    if-ge v0, v1, :cond_1

    .line 29
    .line 30
    sub-int/2addr v1, v0

    .line 31
    int-to-long v0, v1

    .line 32
    return-wide v0

    .line 33
    :cond_1
    const-wide/16 v0, 0x0

    .line 34
    .line 35
    return-wide v0
.end method

.method public getCookies()Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/CookieHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->cookies:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/CookieHandler;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getHeaders()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getInputStream()Ljava/io/InputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getMethod()Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->method:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOutputStream()Ljava/io/OutputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->outputStream:Ljava/io/OutputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getParameters()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->parms:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getParms()Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->parms:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/String;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->parms:Ljava/util/Map;

    .line 29
    .line 30
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Ljava/util/List;

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    return-object v0
.end method

.method public getQueryParameterString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->queryParameterString:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRemoteIpAddress()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->remoteIp:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResponse()Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->response:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getUri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public parseBody(Ljava/util/Map;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->getBodySize()J

    .line 7
    .line 8
    .line 9
    move-result-wide v3

    .line 10
    const-wide/16 v5, 0x400

    .line 11
    .line 12
    cmp-long v7, v3, v5

    .line 13
    .line 14
    if-gez v7, :cond_0

    .line 15
    .line 16
    new-instance v5, Ljava/io/ByteArrayOutputStream;

    .line 17
    .line 18
    invoke-direct {v5}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v6, Ljava/io/DataOutputStream;

    .line 22
    .line 23
    invoke-direct {v6, v5}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 24
    .line 25
    .line 26
    move-object v7, v6

    .line 27
    move-object v6, v2

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_0
    invoke-direct/range {p0 .. p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->getTmpBucket()Ljava/io/RandomAccessFile;

    .line 33
    .line 34
    .line 35
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    move-object v5, v2

    .line 37
    move-object v7, v6

    .line 38
    :goto_0
    const/16 v8, 0x200

    .line 39
    .line 40
    :try_start_1
    new-array v8, v8, [B

    .line 41
    .line 42
    :cond_1
    :goto_1
    iget v9, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->rlen:I

    .line 43
    .line 44
    const-wide/16 v10, 0x0

    .line 45
    .line 46
    const/4 v12, 0x0

    .line 47
    if-ltz v9, :cond_2

    .line 48
    .line 49
    cmp-long v9, v3, v10

    .line 50
    .line 51
    if-lez v9, :cond_2

    .line 52
    .line 53
    iget-object v9, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->inputStream:Ljava/io/BufferedInputStream;

    .line 54
    .line 55
    const-wide/16 v10, 0x200

    .line 56
    .line 57
    invoke-static {v3, v4, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 58
    .line 59
    .line 60
    move-result-wide v10

    .line 61
    long-to-int v11, v10

    .line 62
    invoke-virtual {v9, v8, v12, v11}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    iput v9, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->rlen:I

    .line 67
    .line 68
    int-to-long v10, v9

    .line 69
    sub-long/2addr v3, v10

    .line 70
    if-lez v9, :cond_1

    .line 71
    .line 72
    invoke-interface {v7, v8, v12, v9}, Ljava/io/DataOutput;->write([BII)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catchall_1
    move-exception v0

    .line 77
    move-object v2, v6

    .line 78
    goto/16 :goto_4

    .line 79
    .line 80
    :cond_2
    if-eqz v5, :cond_3

    .line 81
    .line 82
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    invoke-static {v3, v12, v4}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    invoke-virtual {v6}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 96
    .line 97
    .line 98
    move-result-object v13

    .line 99
    sget-object v14, Ljava/nio/channels/FileChannel$MapMode;->READ_ONLY:Ljava/nio/channels/FileChannel$MapMode;

    .line 100
    .line 101
    invoke-virtual {v6}, Ljava/io/RandomAccessFile;->length()J

    .line 102
    .line 103
    .line 104
    move-result-wide v17

    .line 105
    const-wide/16 v15, 0x0

    .line 106
    .line 107
    invoke-virtual/range {v13 .. v18}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v6, v10, v11}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 112
    .line 113
    .line 114
    :goto_2
    sget-object v4, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;->POST:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 115
    .line 116
    iget-object v5, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->method:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 117
    .line 118
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_7

    .line 123
    .line 124
    new-instance v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;

    .line 125
    .line 126
    iget-object v4, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->headers:Ljava/util/Map;

    .line 127
    .line 128
    const-string v5, "content-type"

    .line 129
    .line 130
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    check-cast v4, Ljava/lang/String;

    .line 135
    .line 136
    invoke-direct {v2, v4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->isMultipart()Z

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    if-eqz v4, :cond_5

    .line 144
    .line 145
    invoke-virtual {v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getBoundary()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    if-eqz v4, :cond_4

    .line 150
    .line 151
    iget-object v4, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->parms:Ljava/util/Map;

    .line 152
    .line 153
    invoke-direct {v1, v2, v3, v4, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->decodeMultipartFormData(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;Ljava/nio/ByteBuffer;Ljava/util/Map;Ljava/util/Map;)V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_4
    new-instance v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;

    .line 158
    .line 159
    sget-object v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->BAD_REQUEST:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 160
    .line 161
    const-string v3, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html"

    .line 162
    .line 163
    invoke-direct {v0, v2, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$ResponseException;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw v0

    .line 167
    :cond_5
    invoke-virtual {v3}, Ljava/nio/Buffer;->remaining()I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    new-array v4, v4, [B

    .line 172
    .line 173
    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 174
    .line 175
    .line 176
    new-instance v3, Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getEncoding()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    invoke-direct {v3, v4, v5}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    const-string v4, "application/x-www-form-urlencoded"

    .line 190
    .line 191
    invoke-virtual {v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getContentType()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    if-eqz v2, :cond_6

    .line 200
    .line 201
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->parms:Ljava/util/Map;

    .line 202
    .line 203
    invoke-direct {v1, v3, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->decodeParms(Ljava/lang/String;Ljava/util/Map;)V

    .line 204
    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_6
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    if-eqz v2, :cond_8

    .line 212
    .line 213
    const-string v2, "postData"

    .line 214
    .line 215
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_7
    sget-object v4, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;->PUT:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 220
    .line 221
    iget-object v5, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->method:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 222
    .line 223
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    if-eqz v4, :cond_8

    .line 228
    .line 229
    const-string v4, "content"

    .line 230
    .line 231
    invoke-virtual {v3}, Ljava/nio/Buffer;->limit()I

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    invoke-direct {v1, v3, v12, v5, v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->saveTmpFile(Ljava/nio/ByteBuffer;IILjava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-interface {v0, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 240
    .line 241
    .line 242
    :cond_8
    :goto_3
    invoke-static {v6}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :goto_4
    invoke-static {v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    throw v0
.end method
