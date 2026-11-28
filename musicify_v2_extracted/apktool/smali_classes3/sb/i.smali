.class public final Lsb/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/f;


# instance fields
.field public final synthetic a:LNj/l;

.field public final synthetic b:Ljava/lang/Throwable;

.field public final synthetic c:Lcom/apple/android/music/storeapi/modelprivate/Request;

.field public final synthetic d:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "[B>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LNj/l;Ljava/lang/Throwable;Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsb/i;->a:LNj/l;

    .line 5
    .line 6
    iput-object p2, p0, Lsb/i;->b:Ljava/lang/Throwable;

    .line 7
    .line 8
    iput-object p3, p0, Lsb/i;->c:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 9
    .line 10
    iput-object p4, p0, Lsb/i;->d:Lkotlin/jvm/internal/F;

    .line 11
    .line 12
    iput-object p5, p0, Lsb/i;->e:Lkotlin/jvm/internal/F;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onFailure(Ljk/e;Ljava/io/IOException;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljk/e;->u()Ljk/A;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, Ljk/A;->a:Ljk/u;

    .line 11
    .line 12
    invoke-static {p2}, LL0/a;->w(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lsb/i;->a:LNj/l;

    .line 16
    .line 17
    invoke-virtual {v0}, LNj/l;->isActive()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-interface {p1}, Ljk/e;->u()Ljk/A;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    iget-object p0, p0, Ljk/A;->a:Ljk/u;

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    instance-of p1, p2, Ljava/net/UnknownHostException;

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    instance-of p1, p2, Ljava/net/ConnectException;

    .line 35
    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    instance-of p1, p2, Ljava/net/SocketException;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    :cond_1
    new-instance p1, Lrb/a;

    .line 43
    .line 44
    const-string v1, "Network unavailable"

    .line 45
    .line 46
    invoke-direct {p1, v1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    move-object p2, p1

    .line 50
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v1, "getStackTrace(...)"

    .line 55
    .line 56
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Lsb/i;->b:Ljava/lang/Throwable;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1, p0}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, [Ljava/lang/StackTraceElement;

    .line 73
    .line 74
    invoke-virtual {p2, p0}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p2}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {v0, p0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final onResponse(Ljk/e;Ljk/D;)V
    .locals 5

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lsb/i;->a:LNj/l;

    .line 7
    .line 8
    invoke-virtual {v0}, LNj/l;->isActive()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, p2, Ljk/D;->g:Ljk/F;

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljk/e;->u()Ljk/A;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget-object p0, p0, Ljk/A;->a:Ljk/u;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v2}, Ljk/F;->close()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :cond_1
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v2}, Ljk/F;->a()Ljava/io/InputStream;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p1, 0x0

    .line 36
    :goto_0
    const-string v1, "content-encoding"

    .line 37
    .line 38
    invoke-static {v1, p2}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const/4 v2, 0x0

    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    const-string v3, "gzip"

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    move v1, v2

    .line 53
    :goto_1
    iget-object v3, p0, Lsb/i;->c:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 54
    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getMethod()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Head:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 62
    .line 63
    if-eq v1, v4, :cond_4

    .line 64
    .line 65
    new-instance v1, Ljava/util/zip/GZIPInputStream;

    .line 66
    .line 67
    invoke-direct {v1, p1}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V

    .line 68
    .line 69
    .line 70
    move-object p1, v1

    .line 71
    :cond_4
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getStreamMode()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    if-nez p1, :cond_5

    .line 78
    .line 79
    new-instance p1, Ljava/io/ByteArrayInputStream;

    .line 80
    .line 81
    new-array v1, v2, [B

    .line 82
    .line 83
    invoke-direct {p1, v1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 84
    .line 85
    .line 86
    :cond_5
    iget-object p0, p0, Lsb/i;->d:Lkotlin/jvm/internal/F;

    .line 87
    .line 88
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_6
    invoke-static {p1}, LE/a;->o(Ljava/io/InputStream;)[B

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-nez p1, :cond_7

    .line 96
    .line 97
    new-array p1, v2, [B

    .line 98
    .line 99
    :cond_7
    iget-object p0, p0, Lsb/i;->e:Lkotlin/jvm/internal/F;

    .line 100
    .line 101
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 102
    .line 103
    :goto_2
    invoke-virtual {v0, p2}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-void
.end method
