.class public final Lcom/apple/mediaservices/amskit/network/HTTPResponse;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001b\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000c0\t\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0018H\u0096\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u001b\u0010&\u001a\u00020!8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R!\u0010,\u001a\u0008\u0012\u0004\u0012\u00020(0\'8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008)\u0010#\u001a\u0004\u0008*\u0010+R\u0017\u0010.\u001a\u00020-8\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101R\u001b\u00106\u001a\u0002028FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00083\u0010#\u001a\u0004\u00084\u00105R\u001b\u0010;\u001a\u0002078FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00088\u0010#\u001a\u0004\u00089\u0010:R\u001b\u0010>\u001a\u00020<8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008=\u0010#\u001a\u0004\u0008>\u0010?R\u001b\u0010A\u001a\u00020<8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008@\u0010#\u001a\u0004\u0008A\u0010?R\u001b\u0010C\u001a\u00020<8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008B\u0010#\u001a\u0004\u0008C\u0010?R\u001b\u0010E\u001a\u00020<8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008D\u0010#\u001a\u0004\u0008E\u0010?R\u001b\u0010J\u001a\u00020F8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008G\u0010#\u001a\u0004\u0008H\u0010I\u00a8\u0006K"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "Ljava/lang/AutoCloseable;",
        "Lkotlin/AutoCloseable;",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;",
        "native",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V",
        "",
        "key",
        "LFj/i;",
        "getHeader",
        "(Ljava/lang/String;)LFj/i;",
        "Lkotlin/Pair;",
        "getAllHeaders",
        "()LFj/i;",
        "Ljava/nio/ByteBuffer;",
        "getBodyAsByteBuffer",
        "()Ljava/nio/ByteBuffer;",
        "toString",
        "()Ljava/lang/String;",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "successfulStatusCodeOrError$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/AMSException;",
        "successfulStatusCodeOrError",
        "",
        "close",
        "()V",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;",
        "getNative$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "headers",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "",
        "body$delegate",
        "Lai/k;",
        "getBody",
        "()[B",
        "body",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "decodedObject$delegate",
        "getDecodedObject",
        "()Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "decodedObject",
        "",
        "bodySize",
        "J",
        "getBodySize",
        "()J",
        "Ljava/net/URL;",
        "url$delegate",
        "getUrl",
        "()Ljava/net/URL;",
        "url",
        "",
        "statusCode$delegate",
        "getStatusCode",
        "()I",
        "statusCode",
        "",
        "isStatusCodeRedirect$delegate",
        "isStatusCodeRedirect",
        "()Z",
        "isStatusCodeSuccessful$delegate",
        "isStatusCodeSuccessful",
        "isStatusCodeClientError$delegate",
        "isStatusCodeClientError",
        "isStatusCodeServerError$delegate",
        "isStatusCodeServerError",
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
        "metrics$delegate",
        "getMetrics",
        "()Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
        "metrics",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final body$delegate:Lai/k;

.field private final bodySize:J

.field private final decodedObject$delegate:Lai/k;

.field private final headers:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

.field private final isStatusCodeClientError$delegate:Lai/k;

.field private final isStatusCodeRedirect$delegate:Lai/k;

.field private final isStatusCodeServerError$delegate:Lai/k;

.field private final isStatusCodeSuccessful$delegate:Lai/k;

.field private final metrics$delegate:Lai/k;

.field private final native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

.field private final statusCode$delegate:Lai/k;

.field private final url$delegate:Lai/k;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V
    .locals 2

    .line 1
    const-string v0, "native"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getHeaders()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->headers:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 16
    .line 17
    new-instance v0, LK/b;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-direct {v0, p0, v1}, LK/b;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->body$delegate:Lai/k;

    .line 28
    .line 29
    new-instance v0, LCk/F;

    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    invoke-direct {v0, p0, v1}, LCk/F;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->decodedObject$delegate:Lai/k;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getBody()Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->size()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    int-to-long v0, p1

    .line 50
    iput-wide v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->bodySize:J

    .line 51
    .line 52
    new-instance p1, LCk/G;

    .line 53
    .line 54
    const/4 v0, 0x7

    .line 55
    invoke-direct {p1, p0, v0}, LCk/G;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->url$delegate:Lai/k;

    .line 63
    .line 64
    new-instance p1, LE5/a;

    .line 65
    .line 66
    const/16 v0, 0x8

    .line 67
    .line 68
    invoke-direct {p1, p0, v0}, LE5/a;-><init>(Ljava/lang/Object;I)V

    .line 69
    .line 70
    .line 71
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->statusCode$delegate:Lai/k;

    .line 76
    .line 77
    new-instance p1, LSa/o;

    .line 78
    .line 79
    const/16 v0, 0xa

    .line 80
    .line 81
    invoke-direct {p1, p0, v0}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeRedirect$delegate:Lai/k;

    .line 89
    .line 90
    new-instance p1, LSa/p;

    .line 91
    .line 92
    const/16 v0, 0x8

    .line 93
    .line 94
    invoke-direct {p1, p0, v0}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 95
    .line 96
    .line 97
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeSuccessful$delegate:Lai/k;

    .line 102
    .line 103
    new-instance p1, LCk/V;

    .line 104
    .line 105
    const/4 v0, 0x6

    .line 106
    invoke-direct {p1, p0, v0}, LCk/V;-><init>(Ljava/lang/Object;I)V

    .line 107
    .line 108
    .line 109
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeClientError$delegate:Lai/k;

    .line 114
    .line 115
    new-instance p1, LSa/r;

    .line 116
    .line 117
    invoke-direct {p1, p0, v0}, LSa/r;-><init>(Ljava/lang/Object;I)V

    .line 118
    .line 119
    .line 120
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeServerError$delegate:Lai/k;

    .line 125
    .line 126
    new-instance p1, LSa/s;

    .line 127
    .line 128
    const/4 v0, 0x5

    .line 129
    invoke-direct {p1, p0, v0}, LSa/s;-><init>(Ljava/lang/Object;I)V

    .line 130
    .line 131
    .line 132
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->metrics$delegate:Lai/k;

    .line 137
    .line 138
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeClientError_delegate$lambda$8(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->decodedObject_delegate$lambda$3(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final body_delegate$lambda$0(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getBody()Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->getData()[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)[B
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->body_delegate$lambda$0(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final decodedObject_delegate$lambda$3(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/ExpectedAnyMapReferenceWrapper;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v0, Lb0/A;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-direct {v0, v1}, Lb0/A;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private static final decodedObject_delegate$lambda$3$lambda$2(Lcom/apple/mediaservices/amskit/bindings/AnyMapReferenceWrapper;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AnyMapReferenceWrapper;->get()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->copy()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    :catchall_1
    move-exception v1

    .line 20
    invoke-static {p0, v0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    throw v1
.end method

.method public static synthetic h(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->metrics_delegate$lambda$10(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lcom/apple/mediaservices/amskit/bindings/AnyMapReferenceWrapper;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->decodedObject_delegate$lambda$3$lambda$2(Lcom/apple/mediaservices/amskit/bindings/AnyMapReferenceWrapper;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final isStatusCodeClientError_delegate$lambda$8(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getIsStatusCodeClientError()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static final isStatusCodeRedirect_delegate$lambda$6(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getIsStatusCodeRedirect()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static final isStatusCodeServerError_delegate$lambda$9(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getIsStatusCodeServerError()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static final isStatusCodeSuccessful_delegate$lambda$7(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getIsStatusCodeSuccessful()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static synthetic j(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->statusCode_delegate$lambda$5(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic k(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Ljava/net/URL;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->url_delegate$lambda$4(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeRedirect_delegate$lambda$6(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic m(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeServerError_delegate$lambda$9(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final metrics_delegate$lambda$10(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->Companion:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getMetrics()Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;->fromNative$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic n(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeSuccessful_delegate$lambda$7(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final statusCode_delegate$lambda$5(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getStatusCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static final url_delegate$lambda$4(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Ljava/net/URL;
    .locals 1

    .line 1
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getURL()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method


# virtual methods
.method public close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getAllHeaders()LFj/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->headers:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->asSequence()LFj/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getBody()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->body$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, [B

    .line 8
    .line 9
    return-object p0
.end method

.method public final getBodyAsByteBuffer()Ljava/nio/ByteBuffer;
    .locals 0
    .annotation build Lcom/apple/mediaservices/amskit/bindings/DangerousSharedMemoryApi;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->getBody()Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->getDataAsByteBuffer()Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getBodySize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->bodySize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->decodedObject$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getHeader(Ljava/lang/String;)LFj/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LFj/i<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->headers:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->asSequence(Ljava/lang/String;)LFj/i;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getMetrics()Lcom/apple/mediaservices/amskit/network/HTTPMetrics;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->metrics$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStatusCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->statusCode$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final getUrl()Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->url$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/net/URL;

    .line 8
    .line 9
    return-object p0
.end method

.method public final isStatusCodeClientError()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeClientError$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final isStatusCodeRedirect()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeRedirect$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final isStatusCodeServerError()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeServerError$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final isStatusCodeSuccessful()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeSuccessful$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final successfulStatusCodeOrError$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AMSException;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeSuccessful()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidResponse:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 10
    .line 11
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Network:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v3, "response contained error status code "

    .line 16
    .line 17
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 32
    .line 33
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getBody()[B

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string v4, "httpBody"

    .line 41
    .line 42
    invoke-virtual {v0, v4, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;[B)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 52
    .line 53
    const/16 v7, 0x18

    .line 54
    .line 55
    const/4 v8, 0x0

    .line 56
    const/4 v4, 0x0

    .line 57
    const/4 v5, 0x0

    .line 58
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 59
    .line 60
    .line 61
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->native:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ToStringAdaptor;->toString(Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
