.class public Lv7/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv7/O;


# static fields
.field public static final k:Ljava/lang/String; = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"


# instance fields
.field public a:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lr7/G;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lr7/A;

.field public c:Lr7/E;

.field public d:Ljava/lang/String;

.field public e:Lv7/F;

.field public f:Ls7/a;

.field public g:Lv7/O$c;

.field public h:Ls7/d;

.field public i:Lv7/O$a;

.field public j:Lv7/O$b;


# direct methods
.method public constructor <init>(LA7/c;LA7/e;)V
    .locals 4

    .line 1
    invoke-interface {p1}, LA7/c;->getSocket()Lr7/A;

    move-result-object v0

    invoke-direct {p0, v0}, Lv7/W;-><init>(Lr7/A;)V

    .line 2
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    move-result-object v0

    const-string v1, "Sec-WebSocket-Key"

    invoke-virtual {v0, v1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 4
    invoke-static {v0}, Lv7/W;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    move-result-object v1

    const-string v2, "Origin"

    invoke-virtual {v1, v2}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    const/16 v1, 0x65

    .line 6
    invoke-interface {p2, v1}, LA7/e;->code(I)LA7/e;

    .line 7
    invoke-interface {p2}, LA7/e;->getHeaders()Lv7/B;

    move-result-object v1

    const-string v2, "WebSocket"

    const-string v3, "Upgrade"

    invoke-virtual {v1, v3, v2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 8
    invoke-interface {p2}, LA7/e;->getHeaders()Lv7/B;

    move-result-object v1

    const-string v2, "Connection"

    invoke-virtual {v1, v2, v3}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 9
    invoke-interface {p2}, LA7/e;->getHeaders()Lv7/B;

    move-result-object v1

    const-string v2, "Sec-WebSocket-Accept"

    invoke-virtual {v1, v2, v0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 10
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    move-result-object p1

    const-string v0, "Sec-WebSocket-Protocol"

    invoke-virtual {p1, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 11
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 12
    invoke-interface {p2}, LA7/e;->getHeaders()Lv7/B;

    move-result-object v1

    invoke-virtual {v1, v0, p1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 13
    :cond_0
    invoke-interface {p2}, LA7/e;->writeHead()V

    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1, p1}, Lv7/W;->T(ZZ)V

    return-void
.end method

.method public constructor <init>(Lr7/A;)V
    .locals 1

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, Lv7/W;->b:Lr7/A;

    .line 17
    new-instance v0, Lr7/E;

    invoke-direct {v0, p1}, Lr7/E;-><init>(Lr7/L;)V

    iput-object v0, p0, Lv7/W;->c:Lr7/E;

    return-void
.end method

.method public static synthetic G(Lv7/W;)Lv7/O$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lv7/W;->i:Lv7/O$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H(Lv7/W;)Lv7/O$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lv7/W;->j:Lv7/O$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static varargs M(Lv7/m;[Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lv7/m;->i()Lv7/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lv7/W;->U(Ljava/util/UUID;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x2

    .line 14
    invoke-static {v1, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "Sec-WebSocket-Version"

    .line 19
    .line 20
    const-string v3, "13"

    .line 21
    .line 22
    invoke-virtual {v0, v2, v3}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 23
    .line 24
    .line 25
    const-string v2, "Sec-WebSocket-Key"

    .line 26
    .line 27
    invoke-virtual {v0, v2, v1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 28
    .line 29
    .line 30
    const-string v1, "Sec-WebSocket-Extensions"

    .line 31
    .line 32
    const-string v2, "x-webkit-deflate-frame"

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 35
    .line 36
    .line 37
    const-string v1, "Connection"

    .line 38
    .line 39
    const-string v2, "Upgrade"

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 42
    .line 43
    .line 44
    const-string v1, "websocket"

    .line 45
    .line 46
    invoke-virtual {v0, v2, v1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 47
    .line 48
    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    array-length v1, p1

    .line 52
    const/4 v2, 0x0

    .line 53
    :goto_0
    if-ge v2, v1, :cond_0

    .line 54
    .line 55
    aget-object v3, p1, v2

    .line 56
    .line 57
    const-string v4, "Sec-WebSocket-Protocol"

    .line 58
    .line 59
    invoke-virtual {v0, v4, v3}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 60
    .line 61
    .line 62
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    const-string p1, "Pragma"

    .line 66
    .line 67
    const-string v1, "no-cache"

    .line 68
    .line 69
    invoke-virtual {v0, p1, v1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 70
    .line 71
    .line 72
    const-string p1, "Cache-Control"

    .line 73
    .line 74
    invoke-virtual {v0, p1, v1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lv7/m;->i()Lv7/B;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const-string v0, "User-Agent"

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_1

    .line 92
    .line 93
    invoke-virtual {p0}, Lv7/m;->i()Lv7/B;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const-string p1, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_8_2) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/27.0.1453.15 Safari/537.36"

    .line 98
    .line 99
    invoke-virtual {p0, v0, p1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 100
    .line 101
    .line 102
    :cond_1
    return-void
.end method

.method public static N(Lv7/B;Lv7/n;)Lv7/O;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-interface {p1}, Lv7/n;->code()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x65

    .line 10
    .line 11
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_1
    invoke-interface {p1}, Lv7/n;->headers()Lv7/B;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "Upgrade"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "websocket"

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_2
    invoke-interface {p1}, Lv7/n;->headers()Lv7/B;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v2, "Sec-WebSocket-Accept"

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-nez v1, :cond_3

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_3
    const-string v2, "Sec-WebSocket-Key"

    .line 47
    .line 48
    invoke-virtual {p0, v2}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    if-nez v2, :cond_4

    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_4
    new-instance v3, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v2, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"

    .line 64
    .line 65
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-static {v2}, Lv7/W;->s(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-nez v1, :cond_5

    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_5
    const-string v0, "Sec-WebSocket-Extensions"

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    const/4 v0, 0x1

    .line 94
    if-eqz p0, :cond_6

    .line 95
    .line 96
    const-string v1, "x-webkit-deflate-frame"

    .line 97
    .line 98
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-eqz p0, :cond_6

    .line 103
    .line 104
    const/4 p0, 0x1

    .line 105
    goto :goto_0

    .line 106
    :cond_6
    const/4 p0, 0x0

    .line 107
    :goto_0
    new-instance v1, Lv7/W;

    .line 108
    .line 109
    invoke-interface {p1}, Lv7/n;->x()Lr7/A;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-direct {v1, v2}, Lv7/W;-><init>(Lr7/A;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p1}, Lv7/n;->headers()Lv7/B;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const-string v2, "Sec-WebSocket-Protocol"

    .line 121
    .line 122
    invoke-virtual {p1, v2}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iput-object p1, v1, Lv7/W;->d:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v1, v0, p0}, Lv7/W;->T(ZZ)V

    .line 129
    .line 130
    .line 131
    return-object v1
.end method

.method public static U(Ljava/util/UUID;)[B
    .locals 7

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->asLongBuffer()Ljava/nio/LongBuffer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Ljava/util/UUID;->getMostSignificantBits()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-virtual {p0}, Ljava/util/UUID;->getLeastSignificantBits()J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    const/4 p0, 0x2

    .line 22
    new-array p0, p0, [J

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    aput-wide v2, p0, v6

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    aput-wide v4, p0, v2

    .line 29
    .line 30
    invoke-virtual {v1, p0}, Ljava/nio/LongBuffer;->put([J)Ljava/nio/LongBuffer;

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public static synthetic e(Lv7/W;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv7/W;->O(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lv7/W;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv7/W;->S(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lv7/W;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv7/W;->P(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic q(Lv7/W;[BII)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lv7/W;->R([BII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lv7/W;[B)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv7/W;->Q([B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static s(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    :try_start_0
    const-string v0, "SHA-1"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "iso-8859-1"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v1, v2, p0}, Ljava/security/MessageDigest;->update([BII)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 v0, 0x2

    .line 26
    invoke-static {p0, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    return-object p0

    .line 31
    :catch_0
    const/4 p0, 0x0

    .line 32
    return-object p0
.end method

.method public static synthetic t(Lv7/W;Lr7/G;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv7/W;->I(Lr7/G;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Lv7/W;)Lv7/O$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lv7/W;->g:Lv7/O$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z(Lv7/W;)Lr7/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lv7/W;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lv7/T;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lv7/T;-><init>(Lv7/W;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public B()Lv7/O$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->j:Lv7/O$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public C(Lv7/O$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/W;->g:Lv7/O$c;

    .line 2
    .line 3
    return-void
.end method

.method public final I(Lr7/G;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lv7/W;->a:Ljava/util/LinkedList;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {p0, p1}, Lr7/b0;->a(Lr7/I;Lr7/G;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Ljava/util/LinkedList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lv7/W;->a:Ljava/util/LinkedList;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lv7/W;->isPaused()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Lv7/W;->a:Ljava/util/LinkedList;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lr7/G;

    .line 38
    .line 39
    invoke-static {p0, p1}, Lr7/b0;->a(Lr7/I;Lr7/G;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-lez v0, :cond_1

    .line 47
    .line 48
    iget-object v0, p0, Lv7/W;->a:Ljava/util/LinkedList;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {v0, v1, p1}, Ljava/util/LinkedList;->add(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget-object p1, p0, Lv7/W;->a:Ljava/util/LinkedList;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/util/LinkedList;->size()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_3

    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    iput-object p1, p0, Lv7/W;->a:Ljava/util/LinkedList;

    .line 65
    .line 66
    :cond_3
    return-void
.end method

.method public J()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->c:Lr7/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/E;->l()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public K()Ls7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->h:Ls7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public L(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/W;->f:Ls7/a;

    .line 2
    .line 3
    return-void
.end method

.method public final synthetic O(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lv7/W;->c:Lr7/E;

    .line 2
    .line 3
    new-instance v1, Lr7/G;

    .line 4
    .line 5
    iget-object v2, p0, Lv7/W;->e:Lv7/F;

    .line 6
    .line 7
    invoke-virtual {v2, p1}, Lv7/F;->I(Ljava/lang/String;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v2, 0x1

    .line 16
    new-array v2, v2, [Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object p1, v2, v3

    .line 20
    .line 21
    invoke-direct {v1, v2}, Lr7/G;-><init>([Ljava/nio/ByteBuffer;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lr7/E;->write(Lr7/G;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final synthetic P(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lv7/W;->c:Lr7/E;

    .line 2
    .line 3
    new-instance v1, Lr7/G;

    .line 4
    .line 5
    iget-object v2, p0, Lv7/W;->e:Lv7/F;

    .line 6
    .line 7
    invoke-virtual {v2, p1}, Lv7/F;->J(Ljava/lang/String;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v2, 0x1

    .line 16
    new-array v2, v2, [Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object p1, v2, v3

    .line 20
    .line 21
    invoke-direct {v1, v2}, Lr7/G;-><init>([Ljava/nio/ByteBuffer;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lr7/E;->write(Lr7/G;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final synthetic Q([B)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/W;->c:Lr7/E;

    .line 2
    .line 3
    new-instance v1, Lr7/G;

    .line 4
    .line 5
    iget-object v2, p0, Lv7/W;->e:Lv7/F;

    .line 6
    .line 7
    invoke-virtual {v2, p1}, Lv7/F;->u([B)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v1, p1}, Lr7/G;-><init>([B)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lr7/E;->write(Lr7/G;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic R([BII)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/W;->c:Lr7/E;

    .line 2
    .line 3
    new-instance v1, Lr7/G;

    .line 4
    .line 5
    iget-object v2, p0, Lv7/W;->e:Lv7/F;

    .line 6
    .line 7
    invoke-virtual {v2, p1, p2, p3}, Lv7/F;->v([BII)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v1, p1}, Lr7/G;-><init>([B)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lr7/E;->write(Lr7/G;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic S(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/W;->c:Lr7/E;

    .line 2
    .line 3
    new-instance v1, Lr7/G;

    .line 4
    .line 5
    iget-object v2, p0, Lv7/W;->e:Lv7/F;

    .line 6
    .line 7
    invoke-virtual {v2, p1}, Lv7/F;->t(Ljava/lang/String;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v1, p1}, Lr7/G;-><init>([B)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lr7/E;->write(Lr7/G;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final T(ZZ)V
    .locals 2

    .line 1
    new-instance v0, Lv7/W$a;

    .line 2
    .line 3
    iget-object v1, p0, Lv7/W;->b:Lr7/A;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lv7/W$a;-><init>(Lv7/W;Lr7/I;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lv7/W;->e:Lv7/F;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lv7/F;->O(Z)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lv7/W;->e:Lv7/F;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lv7/F;->N(Z)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lv7/W;->b:Lr7/A;

    .line 19
    .line 20
    invoke-interface {p1}, Lr7/I;->isPaused()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lv7/W;->b:Lr7/A;

    .line 27
    .line 28
    invoke-interface {p1}, Lr7/I;->resume()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public a(Lv7/O$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/W;->i:Lv7/O$a;

    .line 2
    .line 3
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public end()V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/L;->end()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lv7/W;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lv7/Q;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lv7/Q;-><init>(Lv7/W;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public getClosedCallback()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/L;->getClosedCallback()Ls7/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getProtocol()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/A;->getServer()Lr7/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSocket()Lr7/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWriteableCallback()Ls7/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->c:Lr7/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/E;->getWriteableCallback()Ls7/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->f:Ls7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public isChunked()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/L;->isOpen()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isPaused()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->isPaused()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m(Ls7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/W;->h:Ls7/d;

    .line 2
    .line 3
    return-void
.end method

.method public n(Lv7/O$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/W;->j:Lv7/O$b;

    .line 2
    .line 3
    return-void
.end method

.method public o([B)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lv7/W;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lv7/S;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lv7/S;-><init>(Lv7/W;[B)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public p()Lv7/O$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->g:Lv7/O$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public pause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->pause()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public resume()V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->resume()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public send(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lv7/W;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lv7/U;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lv7/U;-><init>(Lv7/W;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setClosedCallback(Ls7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->b:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setWriteableCallback(Ls7/j;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/W;->c:Lr7/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lr7/E;->setWriteableCallback(Ls7/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public write(Lr7/G;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lr7/G;->p()[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lv7/W;->o([B)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public y([BII)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lv7/W;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lv7/V;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2, p3}, Lv7/V;-><init>(Lv7/W;[BII)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 11
    .line 12
    .line 13
    return-void
.end method
