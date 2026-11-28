.class public Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;
    }
.end annotation


# instance fields
.field protected attachData:Ljava/lang/Object;

.field private chunkedTransfer:Z

.field private contentLength:J

.field private cookieHeaders:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private data:Ljava/io/InputStream;

.field private gzipUsage:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;

.field private final header:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private isTransporting:Z

.field private keepAlive:Z

.field private final lowerCaseHeader:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mimeType:Ljava/lang/String;

.field private requestMethod:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

.field private status:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;J)V
    .locals 7

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-wide v4, p4

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;JLjava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;JLjava/lang/Object;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$1;

    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$1;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;)V

    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->header:Ljava/util/Map;

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->lowerCaseHeader:Ljava/util/Map;

    .line 5
    sget-object v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;->DEFAULT:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;

    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->gzipUsage:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;

    .line 6
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->status:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;

    .line 7
    iput-object p2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->mimeType:Ljava/lang/String;

    const-wide/16 p1, 0x0

    const/4 v0, 0x0

    if-nez p3, :cond_0

    .line 8
    new-instance p3, Ljava/io/ByteArrayInputStream;

    new-array p4, v0, [B

    invoke-direct {p3, p4}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    iput-object p3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 9
    iput-wide p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->contentLength:J

    goto :goto_0

    .line 10
    :cond_0
    iput-object p3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 11
    iput-wide p4, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->contentLength:J

    .line 12
    :goto_0
    iget-wide p3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->contentLength:J

    const/4 p5, 0x1

    cmp-long v1, p3, p1

    if-gez v1, :cond_1

    const/4 v0, 0x1

    :cond_1
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->chunkedTransfer:Z

    .line 13
    iput-boolean p5, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->keepAlive:Z

    .line 14
    new-instance p1, Ljava/util/ArrayList;

    const/16 p2, 0xa

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->cookieHeaders:Ljava/util/List;

    .line 15
    iput-object p6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->attachData:Ljava/lang/Object;

    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->lowerCaseHeader:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static newChunkedResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 7

    .line 1
    new-instance v6, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 2
    .line 3
    const-wide/16 v4, -0x1

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v2, p1

    .line 8
    move-object v3, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;J)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public static newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;J)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 7

    .line 2
    new-instance v6, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-wide v4, p3

    invoke-direct/range {v0 .. v5}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;J)V

    return-object v6
.end method

.method public static newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;JLjava/lang/Object;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 8

    .line 3
    new-instance v7, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    move-object v0, v7

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-wide v4, p3

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;JLjava/lang/Object;)V

    return-object v7
.end method

.method public static newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-static {p0, p1, p2, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    move-result-object p0

    return-object p0
.end method

.method public static newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 7

    .line 5
    new-instance v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;

    invoke-direct {v0, p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x0

    if-nez p2, :cond_0

    .line 6
    new-instance p2, Ljava/io/ByteArrayInputStream;

    new-array p3, v1, [B

    invoke-direct {p2, p3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    const-wide/16 v0, 0x0

    invoke-static {p0, p1, p2, v0, v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;J)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    move-result-object p0

    return-object p0

    .line 7
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getEncoding()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object p1

    invoke-virtual {p1}, Ljava/nio/charset/Charset;->newEncoder()Ljava/nio/charset/CharsetEncoder;

    move-result-object p1

    .line 8
    invoke-virtual {p1, p2}, Ljava/nio/charset/CharsetEncoder;->canEncode(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    .line 9
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->tryUTF8()Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;

    move-result-object v0

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 10
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getEncoding()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 11
    :goto_1
    sget-object p2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->LOG:Ljava/util/logging/Logger;

    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    const-string v3, "encoding problem, responding nothing"

    invoke-virtual {p2, v2, v3, p1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    new-array p1, v1, [B

    .line 13
    :goto_2
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getContentTypeHeader()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/io/ByteArrayInputStream;

    invoke-direct {v3, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    array-length p1, p1

    int-to-long v4, p1

    move-object v1, p0

    move-object v6, p3

    invoke-static/range {v1 .. v6}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;JLjava/lang/Object;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    move-result-object p0

    return-object p0
.end method

.method public static newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;[B)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 3

    .line 1
    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-direct {v0, p2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    array-length p2, p2

    int-to-long v1, p2

    invoke-static {p0, p1, v0, v1, v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;J)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    move-result-object p0

    return-object p0
.end method

.method public static newFixedLengthResponse(Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 2

    .line 14
    sget-object v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->OK:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    const-string v1, "text/html"

    invoke-static {v0, v1, p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->newFixedLengthResponse(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    move-result-object p0

    return-object p0
.end method

.method public static printHeader(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, ": "

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0, p2}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string p1, "\r\n"

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private sendBody(Ljava/io/OutputStream;J)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-wide/32 v2, 0x800000

    .line 4
    .line 5
    .line 6
    long-to-int v0, v2

    .line 7
    new-array v0, v0, [B

    .line 8
    .line 9
    const-wide/16 v4, -0x1

    .line 10
    .line 11
    const/4 v6, 0x1

    .line 12
    const/4 v7, 0x0

    .line 13
    cmp-long v8, p2, v4

    .line 14
    .line 15
    if-nez v8, :cond_0

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v4, 0x0

    .line 20
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    iput-boolean v6, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->isTransporting:Z

    .line 24
    .line 25
    const-wide/16 v5, 0x0

    .line 26
    .line 27
    move-wide/from16 v8, p2

    .line 28
    .line 29
    move-wide v10, v5

    .line 30
    :cond_1
    :goto_1
    cmp-long v12, v8, v5

    .line 31
    .line 32
    if-gtz v12, :cond_2

    .line 33
    .line 34
    if-eqz v4, :cond_6

    .line 35
    .line 36
    :cond_2
    iget-boolean v12, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->isTransporting:Z

    .line 37
    .line 38
    if-eqz v12, :cond_6

    .line 39
    .line 40
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 41
    .line 42
    .line 43
    if-eqz v4, :cond_3

    .line 44
    .line 45
    move-wide v12, v2

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    invoke-static {v8, v9, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 48
    .line 49
    .line 50
    move-result-wide v12

    .line 51
    :goto_2
    iget-object v14, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 52
    .line 53
    long-to-int v13, v12

    .line 54
    invoke-virtual {v14, v0, v7, v13}, Ljava/io/InputStream;->read([BII)I

    .line 55
    .line 56
    .line 57
    move-result v12

    .line 58
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    if-gtz v12, :cond_4

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    int-to-long v13, v12

    .line 65
    :try_start_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 66
    .line 67
    .line 68
    move-object/from16 v15, p1

    .line 69
    .line 70
    invoke-virtual {v15, v0, v7, v12}, Ljava/io/OutputStream;->write([BII)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 74
    .line 75
    .line 76
    if-nez v4, :cond_5

    .line 77
    .line 78
    sub-long/2addr v8, v13

    .line 79
    :cond_5
    :try_start_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 80
    .line 81
    .line 82
    move-result-wide v12

    .line 83
    sub-long/2addr v12, v10

    .line 84
    const-wide/16 v16, 0x7d0

    .line 85
    .line 86
    cmp-long v14, v12, v16

    .line 87
    .line 88
    if-ltz v14, :cond_1

    .line 89
    .line 90
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 91
    .line 92
    .line 93
    move-result-wide v10

    .line 94
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :catch_0
    move-exception v0

    .line 99
    goto :goto_4

    .line 100
    :catch_1
    move-exception v0

    .line 101
    iget-object v2, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 102
    .line 103
    if-eqz v2, :cond_7

    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_6
    :goto_3
    const/4 v0, 0x0

    .line 110
    :cond_7
    :goto_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 111
    .line 112
    .line 113
    if-nez v0, :cond_8

    .line 114
    .line 115
    return-void

    .line 116
    :cond_8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v3, "###err:"

    .line 122
    .line 123
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    new-instance v2, Ljava/lang/RuntimeException;

    .line 141
    .line 142
    invoke-direct {v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 143
    .line 144
    .line 145
    throw v2
.end method

.method private sendBodyWithCorrectEncoding(Ljava/io/OutputStream;J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->useGzipWhenAccepted()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    :try_start_0
    new-instance p2, Ljava/util/zip/GZIPOutputStream;

    .line 8
    .line 9
    invoke-direct {p2, p1}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    nop

    .line 14
    iget-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p2, 0x0

    .line 22
    :goto_0
    if-eqz p2, :cond_2

    .line 23
    .line 24
    const-wide/16 v0, -0x1

    .line 25
    .line 26
    invoke-direct {p0, p2, v0, v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->sendBody(Ljava/io/OutputStream;J)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/util/zip/GZIPOutputStream;->finish()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->sendBody(Ljava/io/OutputStream;J)V

    .line 34
    .line 35
    .line 36
    :cond_2
    :goto_1
    return-void
.end method

.method private sendBodyWithCorrectTransferAndEncoding(Ljava/io/OutputStream;J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->requestMethod:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;->HEAD:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->chunkedTransfer:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance p2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/ChunkedOutputStream;

    .line 12
    .line 13
    invoke-direct {p2, p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/ChunkedOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 14
    .line 15
    .line 16
    const-wide/16 v0, -0x1

    .line 17
    .line 18
    invoke-direct {p0, p2, v0, v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->sendBodyWithCorrectEncoding(Ljava/io/OutputStream;J)V

    .line 19
    .line 20
    .line 21
    :try_start_0
    invoke-virtual {p2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/ChunkedOutputStream;->finish()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    iget-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->sendBodyWithCorrectEncoding(Ljava/io/OutputStream;J)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public addCookieHeader(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->cookieHeaders:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->header:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public breakTransporting()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->isTransporting:Z

    .line 3
    .line 4
    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public closeConnection(Z)V
    .locals 2

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->header:Ljava/util/Map;

    .line 6
    .line 7
    const-string v1, "close"

    .line 8
    .line 9
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->header:Ljava/util/Map;

    .line 14
    .line 15
    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public getCookieHeaders()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->cookieHeaders:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getData()Ljava/io/InputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHeader(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->lowerCaseHeader:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public getMimeType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->mimeType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRequestMethod()Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->requestMethod:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatus()Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->status:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;

    .line 2
    .line 3
    return-object v0
.end method

.method public isCloseConnection()Z
    .locals 2

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "close"

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public send(Ljava/io/OutputStream;)V
    .locals 7

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "E, d MMM yyyy HH:mm:ss \'GMT\'"

    .line 4
    .line 5
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "GMT"

    .line 11
    .line 12
    invoke-static {v1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 17
    .line 18
    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->status:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;

    .line 20
    .line 21
    if-eqz v1, :cond_b

    .line 22
    .line 23
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v2, Ljava/io/PrintWriter;

    .line 29
    .line 30
    new-instance v3, Ljava/io/BufferedWriter;

    .line 31
    .line 32
    new-instance v4, Ljava/io/OutputStreamWriter;

    .line 33
    .line 34
    new-instance v5, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;

    .line 35
    .line 36
    iget-object v6, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->mimeType:Ljava/lang/String;

    .line 37
    .line 38
    invoke-direct {v5, v6}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/content/ContentType;->getEncoding()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-direct {v4, v1, v5}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {v3, v4}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 49
    .line 50
    .line 51
    const/4 v4, 0x0

    .line 52
    invoke-direct {v2, v3, v4}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;Z)V

    .line 53
    .line 54
    .line 55
    const-string v3, "HTTP/1.1 "

    .line 56
    .line 57
    invoke-virtual {v2, v3}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    iget-object v5, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->status:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;

    .line 62
    .line 63
    invoke-interface {v5}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;->getDescription()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {v3, v5}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const-string v5, " \r\n"

    .line 72
    .line 73
    invoke-virtual {v3, v5}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 74
    .line 75
    .line 76
    iget-object v3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->mimeType:Ljava/lang/String;

    .line 77
    .line 78
    if-eqz v3, :cond_0

    .line 79
    .line 80
    const-string v5, "Content-Type"

    .line 81
    .line 82
    invoke-static {v2, v5, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->printHeader(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :catch_0
    move-exception p1

    .line 87
    goto/16 :goto_6

    .line 88
    .line 89
    :cond_0
    :goto_0
    const-string v3, "date"

    .line 90
    .line 91
    invoke-virtual {p0, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    if-nez v3, :cond_1

    .line 96
    .line 97
    const-string v3, "Date"

    .line 98
    .line 99
    new-instance v5, Ljava/util/Date;

    .line 100
    .line 101
    invoke-direct {v5}, Ljava/util/Date;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v5}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v2, v3, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->printHeader(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->header:Ljava/util/Map;

    .line 112
    .line 113
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    if-eqz v3, :cond_2

    .line 126
    .line 127
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    check-cast v3, Ljava/util/Map$Entry;

    .line 132
    .line 133
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    check-cast v5, Ljava/lang/String;

    .line 138
    .line 139
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    check-cast v3, Ljava/lang/String;

    .line 144
    .line 145
    invoke-static {v2, v5, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->printHeader(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->cookieHeaders:Ljava/util/List;

    .line 150
    .line 151
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-eqz v3, :cond_3

    .line 160
    .line 161
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    check-cast v3, Ljava/lang/String;

    .line 166
    .line 167
    const-string v5, "Set-Cookie"

    .line 168
    .line 169
    invoke-static {v2, v5, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->printHeader(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_3
    const-string v0, "connection"

    .line 174
    .line 175
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    if-nez v0, :cond_5

    .line 180
    .line 181
    const-string v0, "Connection"

    .line 182
    .line 183
    iget-boolean v3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->keepAlive:Z

    .line 184
    .line 185
    if-eqz v3, :cond_4

    .line 186
    .line 187
    const-string v3, "Keep-Alive"

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_4
    const-string v3, "close"

    .line 191
    .line 192
    :goto_3
    invoke-static {v2, v0, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->printHeader(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    :cond_5
    const-string v0, "content-length"

    .line 196
    .line 197
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    if-eqz v0, :cond_6

    .line 202
    .line 203
    invoke-virtual {p0, v4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->setUseGzip(Z)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    .line 204
    .line 205
    .line 206
    :cond_6
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->useGzipWhenAccepted()Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-eqz v0, :cond_7

    .line 211
    .line 212
    const-string v0, "Content-Encoding"

    .line 213
    .line 214
    const-string v3, "gzip"

    .line 215
    .line 216
    invoke-static {v2, v0, v3}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->printHeader(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    const/4 v0, 0x1

    .line 220
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->setChunkedTransfer(Z)V

    .line 221
    .line 222
    .line 223
    :cond_7
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 224
    .line 225
    if-eqz v0, :cond_8

    .line 226
    .line 227
    iget-wide v3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->contentLength:J

    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_8
    const-wide/16 v3, 0x0

    .line 231
    .line 232
    :goto_4
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->requestMethod:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 233
    .line 234
    sget-object v5, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;->HEAD:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 235
    .line 236
    if-eq v0, v5, :cond_9

    .line 237
    .line 238
    iget-boolean v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->chunkedTransfer:Z

    .line 239
    .line 240
    if-eqz v0, :cond_9

    .line 241
    .line 242
    const-string v0, "Transfer-Encoding"

    .line 243
    .line 244
    const-string v5, "chunked"

    .line 245
    .line 246
    invoke-static {v2, v0, v5}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->printHeader(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    goto :goto_5

    .line 250
    :cond_9
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->useGzipWhenAccepted()Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-nez v0, :cond_a

    .line 255
    .line 256
    invoke-virtual {p0, v2, v3, v4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->sendContentLengthHeaderIfNotAlreadyPresent(Ljava/io/PrintWriter;J)J

    .line 257
    .line 258
    .line 259
    move-result-wide v3

    .line 260
    :cond_a
    :goto_5
    const-string v0, "\r\n"

    .line 261
    .line 262
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v2}, Ljava/io/PrintWriter;->flush()V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {p1, v0}, Ljava/io/OutputStream;->write([B)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 276
    .line 277
    .line 278
    invoke-direct {p0, p1, v3, v4}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->sendBodyWithCorrectTransferAndEncoding(Ljava/io/OutputStream;J)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 282
    .line 283
    .line 284
    iget-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 285
    .line 286
    invoke-static {p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    goto :goto_7

    .line 290
    :cond_b
    new-instance p1, Ljava/lang/Error;

    .line 291
    .line 292
    const-string v0, "sendResponse(): Status can\'t be null."

    .line 293
    .line 294
    invoke-direct {p1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 298
    :goto_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 299
    .line 300
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 301
    .line 302
    .line 303
    const-string v1, "Could not send response to the client, err->"

    .line 304
    .line 305
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    :goto_7
    return-void
.end method

.method public sendContentLengthHeaderIfNotAlreadyPresent(Ljava/io/PrintWriter;J)J
    .locals 3

    .line 1
    const-string v0, "content-length"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p2
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    goto :goto_0

    .line 14
    :catch_0
    sget-object p1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->LOG:Ljava/util/logging/Logger;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v2, "content-length was no number "

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, Ljava/util/logging/Logger;->severe(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v1, "Content-Length: "

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, "\r\n"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-wide p2
.end method

.method public setChunkedTransfer(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->chunkedTransfer:Z

    .line 2
    .line 3
    return-void
.end method

.method public setData(Ljava/io/InputStream;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->data:Ljava/io/InputStream;

    .line 2
    .line 3
    return-void
.end method

.method public setKeepAlive(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->keepAlive:Z

    .line 2
    .line 3
    return-void
.end method

.method public setMimeType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->mimeType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRequestMethod(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->requestMethod:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/request/Method;

    .line 2
    .line 3
    return-void
.end method

.method public setStatus(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->status:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;

    .line 2
    .line 3
    return-void
.end method

.method public setUseGzip(Z)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;->ALWAYS:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;->NEVER:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;

    .line 7
    .line 8
    :goto_0
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->gzipUsage:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;

    .line 9
    .line 10
    return-object p0
.end method

.method public useGzipWhenAccepted()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->gzipUsage:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;->DEFAULT:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-ne v0, v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->getMimeType()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->getMimeType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "text/"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;->getMimeType()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "/json"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    :cond_0
    const/4 v2, 0x1

    .line 48
    :cond_1
    return v2

    .line 49
    :cond_2
    sget-object v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;->ALWAYS:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response$GzipUsage;

    .line 50
    .line 51
    if-ne v0, v1, :cond_3

    .line 52
    .line 53
    const/4 v2, 0x1

    .line 54
    :cond_3
    return v2
.end method
