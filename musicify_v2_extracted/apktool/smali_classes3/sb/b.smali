.class public final Lsb/b;
.super Ljk/p;
.source "MusicApp"


# instance fields
.field public final a:J

.field public b:J

.field public c:J

.field public d:J

.field public e:J

.field public f:J

.field public g:J

.field public h:J

.field public i:J

.field public j:J

.field public k:J

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljk/p;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lsb/b;->a:J

    .line 7
    .line 8
    iput-wide v0, p0, Lsb/b;->b:J

    .line 9
    .line 10
    iput-wide v0, p0, Lsb/b;->c:J

    .line 11
    .line 12
    iput-wide v0, p0, Lsb/b;->d:J

    .line 13
    .line 14
    iput-wide v0, p0, Lsb/b;->e:J

    .line 15
    .line 16
    iput-wide v0, p0, Lsb/b;->f:J

    .line 17
    .line 18
    iput-wide v0, p0, Lsb/b;->g:J

    .line 19
    .line 20
    iput-wide v0, p0, Lsb/b;->h:J

    .line 21
    .line 22
    iput-wide v0, p0, Lsb/b;->i:J

    .line 23
    .line 24
    iput-wide v0, p0, Lsb/b;->j:J

    .line 25
    .line 26
    iput-wide v0, p0, Lsb/b;->k:J

    .line 27
    .line 28
    const-string v0, ""

    .line 29
    .line 30
    iput-object v0, p0, Lsb/b;->l:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v0, p0, Lsb/b;->m:Ljava/lang/String;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a()Lpb/a;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lpb/a;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lsb/b;->l:Ljava/lang/String;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lsb/b;->m:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget-boolean v3, v0, Lsb/b;->n:Z

    .line 13
    .line 14
    move-object v6, v4

    .line 15
    iget-wide v4, v0, Lsb/b;->b:J

    .line 16
    .line 17
    move-object v8, v6

    .line 18
    iget-wide v6, v0, Lsb/b;->c:J

    .line 19
    .line 20
    move-object v10, v8

    .line 21
    iget-wide v8, v0, Lsb/b;->d:J

    .line 22
    .line 23
    move-object v12, v10

    .line 24
    iget-wide v10, v0, Lsb/b;->e:J

    .line 25
    .line 26
    move-object v14, v12

    .line 27
    iget-wide v12, v0, Lsb/b;->f:J

    .line 28
    .line 29
    move-object/from16 v16, v14

    .line 30
    .line 31
    iget-wide v14, v0, Lsb/b;->g:J

    .line 32
    .line 33
    move-object/from16 v17, v1

    .line 34
    .line 35
    move-object/from16 v18, v2

    .line 36
    .line 37
    iget-wide v1, v0, Lsb/b;->h:J

    .line 38
    .line 39
    move-wide/from16 v19, v1

    .line 40
    .line 41
    iget-wide v1, v0, Lsb/b;->i:J

    .line 42
    .line 43
    move-wide/from16 v21, v1

    .line 44
    .line 45
    iget-wide v1, v0, Lsb/b;->j:J

    .line 46
    .line 47
    move-wide/from16 v24, v1

    .line 48
    .line 49
    iget-wide v0, v0, Lsb/b;->k:J

    .line 50
    .line 51
    move-object/from16 v2, v18

    .line 52
    .line 53
    move-wide/from16 v26, v0

    .line 54
    .line 55
    move-object/from16 v0, v16

    .line 56
    .line 57
    move-object/from16 v1, v17

    .line 58
    .line 59
    move-wide/from16 v16, v19

    .line 60
    .line 61
    move-wide/from16 v18, v21

    .line 62
    .line 63
    move-wide/from16 v20, v24

    .line 64
    .line 65
    move-wide/from16 v22, v26

    .line 66
    .line 67
    invoke-direct/range {v0 .. v23}, Lpb/a;-><init>(Ljava/lang/String;Ljava/lang/String;ZJJJJJJJJJJ)V

    .line 68
    .line 69
    .line 70
    move-object/from16 v16, v0

    .line 71
    .line 72
    return-object v16
.end method

.method public final callEnd(Ljk/e;)V
    .locals 4

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lsb/b;->k:J

    .line 7
    .line 8
    iget-wide v2, p0, Lsb/b;->a:J

    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iput-wide v0, p0, Lsb/b;->k:J

    .line 19
    .line 20
    :cond_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p1, p1, Llb/a;->c:Lcom/apple/android/music/metrics/f;

    .line 25
    .line 26
    if-eqz p1, :cond_3

    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p0}, Lsb/b;->a()Lpb/a;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    iget-object v0, p1, Lcom/apple/android/music/metrics/f;->q:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    new-instance v0, Lcom/apple/android/music/figarometrics/events/LoadUrlEvent;

    .line 45
    .line 46
    invoke-direct {v0, p0}, Lcom/apple/android/music/figarometrics/events/LoadUrlEvent;-><init>(Lpb/a;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Lcom/apple/android/music/metrics/f;->e(Lcom/apple/android/music/figarometrics/events/Event;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    invoke-virtual {p1, v0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    :catch_0
    :cond_3
    return-void
.end method

.method public final callFailed(Ljk/e;Ljava/io/IOException;)V
    .locals 4

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "ioe"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-wide v0, p0, Lsb/b;->k:J

    .line 12
    .line 13
    iget-wide v2, p0, Lsb/b;->a:J

    .line 14
    .line 15
    cmp-long p1, v0, v2

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p0, Lsb/b;->k:J

    .line 24
    .line 25
    :cond_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p1, p1, Llb/a;->c:Lcom/apple/android/music/metrics/f;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p0}, Lsb/b;->a()Lpb/a;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    new-instance p2, Lcom/apple/android/music/figarometrics/events/LoadUrlEvent;

    .line 41
    .line 42
    invoke-direct {p2, p0}, Lcom/apple/android/music/figarometrics/events/LoadUrlEvent;-><init>(Lpb/a;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2}, Lcom/apple/android/music/metrics/f;->e(Lcom/apple/android/music/figarometrics/events/Event;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_1

    .line 50
    .line 51
    invoke-virtual {p1, p2}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    :catch_0
    :cond_2
    return-void
.end method

.method public final callStart(Ljk/e;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lsb/b;->b:J

    .line 11
    .line 12
    invoke-interface {p1}, Ljk/e;->u()Ljk/A;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v0, v0, Ljk/A;->a:Ljk/u;

    .line 17
    .line 18
    iget-object v0, v0, Ljk/u;->i:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v0, p0, Lsb/b;->l:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {p1}, Ljk/e;->u()Ljk/A;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p1, p1, Ljk/A;->b:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p1, p0, Lsb/b;->m:Ljava/lang/String;

    .line 29
    .line 30
    return-void
.end method

.method public final connectEnd(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;)V
    .locals 0

    .line 1
    const-string p4, "call"

    .line 2
    .line 3
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "inetSocketAddress"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "proxy"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    iput-wide p1, p0, Lsb/b;->f:J

    .line 21
    .line 22
    return-void
.end method

.method public final connectStart(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "inetSocketAddress"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "proxy"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    iput-wide p1, p0, Lsb/b;->e:J

    .line 21
    .line 22
    return-void
.end method

.method public final connectionAcquired(Ljk/e;Ljk/j;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "connection"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-wide p1, p0, Lsb/b;->e:J

    .line 12
    .line 13
    iget-wide v0, p0, Lsb/b;->a:J

    .line 14
    .line 15
    cmp-long p1, p1, v0

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    iput-boolean p1, p0, Lsb/b;->n:Z

    .line 23
    .line 24
    return-void
.end method

.method public final dnsEnd(Ljk/e;Ljava/lang/String;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljk/e;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Ljava/net/InetAddress;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "domainName"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "inetAddressList"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    iput-wide p1, p0, Lsb/b;->d:J

    .line 21
    .line 22
    return-void
.end method

.method public final dnsStart(Ljk/e;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "domainName"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    iput-wide p1, p0, Lsb/b;->c:J

    .line 16
    .line 17
    return-void
.end method

.method public final requestBodyStart(Ljk/e;)V
    .locals 4

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lsb/b;->i:J

    .line 7
    .line 8
    iget-wide v2, p0, Lsb/b;->a:J

    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iput-wide v0, p0, Lsb/b;->i:J

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final requestHeadersStart(Ljk/e;)V
    .locals 4

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lsb/b;->i:J

    .line 7
    .line 8
    iget-wide v2, p0, Lsb/b;->a:J

    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iput-wide v0, p0, Lsb/b;->i:J

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final responseBodyEnd(Ljk/e;J)V
    .locals 0

    .line 1
    const-string p2, "call"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    iput-wide p1, p0, Lsb/b;->k:J

    .line 11
    .line 12
    return-void
.end method

.method public final responseBodyStart(Ljk/e;)V
    .locals 4

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lsb/b;->j:J

    .line 7
    .line 8
    iget-wide v2, p0, Lsb/b;->a:J

    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iput-wide v0, p0, Lsb/b;->j:J

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final responseHeadersStart(Ljk/e;)V
    .locals 4

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lsb/b;->j:J

    .line 7
    .line 8
    iget-wide v2, p0, Lsb/b;->a:J

    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iput-wide v0, p0, Lsb/b;->j:J

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final secureConnectEnd(Ljk/e;Ljk/s;)V
    .locals 0

    .line 1
    const-string p2, "call"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    iput-wide p1, p0, Lsb/b;->h:J

    .line 11
    .line 12
    return-void
.end method

.method public final secureConnectStart(Ljk/e;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lsb/b;->g:J

    .line 11
    .line 12
    return-void
.end method
