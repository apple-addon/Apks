.class public Ld9/d$h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld9/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public a:Ljava/net/Socket;

.field public b:Ljava/lang/String;

.field public c:Lokio/BufferedSource;

.field public d:Lokio/BufferedSink;

.field public e:Ld9/d$i;

.field public f:Lb9/x;

.field public g:Ld9/m;

.field public h:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ld9/d$i;->a:Ld9/d$i;

    .line 5
    .line 6
    iput-object v0, p0, Ld9/d$h;->e:Ld9/d$i;

    .line 7
    .line 8
    sget-object v0, Lb9/x;->d:Lb9/x;

    .line 9
    .line 10
    iput-object v0, p0, Ld9/d$h;->f:Lb9/x;

    .line 11
    .line 12
    sget-object v0, Ld9/m;->a:Ld9/m;

    .line 13
    .line 14
    iput-object v0, p0, Ld9/d$h;->g:Ld9/m;

    .line 15
    .line 16
    iput-boolean p1, p0, Ld9/d$h;->h:Z

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Ld9/d$h;)Lb9/x;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/d$h;->f:Lb9/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Ld9/d$h;)Ld9/m;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/d$h;->g:Ld9/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Ld9/d$h;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Ld9/d$h;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Ld9/d$h;)Ld9/d$i;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/d$h;->e:Ld9/d$i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Ld9/d$h;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/d$h;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Ld9/d$h;)Ljava/net/Socket;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/d$h;->a:Ljava/net/Socket;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(Ld9/d$h;)Lokio/BufferedSink;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/d$h;->d:Lokio/BufferedSink;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(Ld9/d$h;)Lokio/BufferedSource;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/d$h;->c:Lokio/BufferedSource;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public i()Ld9/d;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ld9/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ld9/d;-><init>(Ld9/d$h;Ld9/d$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public j(Ld9/d$i;)Ld9/d$h;
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/d$h;->e:Ld9/d$i;

    .line 2
    .line 3
    return-object p0
.end method

.method public k(Lb9/x;)Ld9/d$h;
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/d$h;->f:Lb9/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public l(Ld9/m;)Ld9/d$h;
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/d$h;->g:Ld9/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public m(Ljava/net/Socket;)Ld9/d$h;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/net/Socket;->getRemoteSocketAddress()Ljava/net/SocketAddress;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/net/InetSocketAddress;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1}, Lokio/Okio;->source(Ljava/net/Socket;)Lokio/Source;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {p1}, Lokio/Okio;->sink(Ljava/net/Socket;)Lokio/Sink;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v2}, Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {p0, p1, v0, v1, v2}, Ld9/d$h;->n(Ljava/net/Socket;Ljava/lang/String;Lokio/BufferedSource;Lokio/BufferedSink;)Ld9/d$h;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public n(Ljava/net/Socket;Ljava/lang/String;Lokio/BufferedSource;Lokio/BufferedSink;)Ld9/d$h;
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/d$h;->a:Ljava/net/Socket;

    .line 2
    .line 3
    iput-object p2, p0, Ld9/d$h;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Ld9/d$h;->c:Lokio/BufferedSource;

    .line 6
    .line 7
    iput-object p4, p0, Ld9/d$h;->d:Lokio/BufferedSink;

    .line 8
    .line 9
    return-object p0
.end method
