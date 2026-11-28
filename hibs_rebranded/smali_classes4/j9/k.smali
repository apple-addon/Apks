.class public Lj9/k;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final p:[B


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/net/Socket;

.field public c:Z

.field public d:Z

.field public e:Ljava/io/PrintStream;

.field public f:Ljava/util/Properties;

.field public g:Ljava/lang/String;

.field public h:Z

.field public i:Lcom/sun/mail/util/TraceInputStream;

.field public volatile j:Lj9/o;

.field public k:Lcom/sun/mail/util/TraceOutputStream;

.field public volatile l:Ljava/io/DataOutputStream;

.field public m:I

.field public volatile n:Ljava/util/Vector;

.field public volatile o:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Lj9/k;->p:[B

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 1
        0xdt
        0xat
    .end array-data
.end method

.method public constructor <init>(Ljava/io/InputStream;Ljava/io/OutputStream;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lj9/k;->h:Z

    .line 22
    iput v0, p0, Lj9/k;->m:I

    const/4 v1, 0x0

    .line 23
    iput-object v1, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 24
    const-string v1, "localhost"

    iput-object v1, p0, Lj9/k;->a:Ljava/lang/String;

    .line 25
    iput-boolean p3, p0, Lj9/k;->c:Z

    .line 26
    iput-boolean v0, p0, Lj9/k;->d:Z

    .line 27
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    iput-object v0, p0, Lj9/k;->e:Ljava/io/PrintStream;

    .line 28
    new-instance v1, Lcom/sun/mail/util/TraceInputStream;

    invoke-direct {v1, p1, v0}, Lcom/sun/mail/util/TraceInputStream;-><init>(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    iput-object v1, p0, Lj9/k;->i:Lcom/sun/mail/util/TraceInputStream;

    .line 29
    invoke-virtual {v1, p3}, Lcom/sun/mail/util/TraceInputStream;->setTrace(Z)V

    .line 30
    iget-object p1, p0, Lj9/k;->i:Lcom/sun/mail/util/TraceInputStream;

    iget-boolean v1, p0, Lj9/k;->d:Z

    invoke-virtual {p1, v1}, Lcom/sun/mail/util/TraceInputStream;->setQuote(Z)V

    .line 31
    new-instance p1, Lj9/o;

    iget-object v1, p0, Lj9/k;->i:Lcom/sun/mail/util/TraceInputStream;

    invoke-direct {p1, v1}, Lj9/o;-><init>(Ljava/io/InputStream;)V

    iput-object p1, p0, Lj9/k;->j:Lj9/o;

    .line 32
    new-instance p1, Lcom/sun/mail/util/TraceOutputStream;

    invoke-direct {p1, p2, v0}, Lcom/sun/mail/util/TraceOutputStream;-><init>(Ljava/io/OutputStream;Ljava/io/OutputStream;)V

    iput-object p1, p0, Lj9/k;->k:Lcom/sun/mail/util/TraceOutputStream;

    .line 33
    invoke-virtual {p1, p3}, Lcom/sun/mail/util/TraceOutputStream;->setTrace(Z)V

    .line 34
    iget-object p1, p0, Lj9/k;->k:Lcom/sun/mail/util/TraceOutputStream;

    iget-boolean p2, p0, Lj9/k;->d:Z

    invoke-virtual {p1, p2}, Lcom/sun/mail/util/TraceOutputStream;->setQuote(Z)V

    .line 35
    new-instance p1, Ljava/io/DataOutputStream;

    new-instance p2, Ljava/io/BufferedOutputStream;

    iget-object p3, p0, Lj9/k;->k:Lcom/sun/mail/util/TraceOutputStream;

    invoke-direct {p2, p3}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    invoke-direct {p1, p2}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    iput-object p1, p0, Lj9/k;->l:Ljava/io/DataOutputStream;

    .line 36
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, p0, Lj9/k;->o:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZLjava/io/PrintStream;Ljava/util/Properties;Ljava/lang/String;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lj9/k;->h:Z

    .line 3
    iput v0, p0, Lj9/k;->m:I

    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 5
    :try_start_0
    iput-object p1, p0, Lj9/k;->a:Ljava/lang/String;

    .line 6
    iput-boolean p3, p0, Lj9/k;->c:Z

    .line 7
    iput-object p4, p0, Lj9/k;->e:Ljava/io/PrintStream;

    .line 8
    iput-object p5, p0, Lj9/k;->f:Ljava/util/Properties;

    .line 9
    iput-object p6, p0, Lj9/k;->g:Ljava/lang/String;

    .line 10
    invoke-static {p1, p2, p5, p6, p7}, Lcom/sun/mail/util/SocketFetcher;->getSocket(Ljava/lang/String;ILjava/util/Properties;Ljava/lang/String;Z)Ljava/net/Socket;

    move-result-object p1

    iput-object p1, p0, Lj9/k;->b:Ljava/net/Socket;

    .line 11
    const-string p1, "mail.debug.quote"

    invoke-virtual {p5, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x1

    if-eqz p1, :cond_0

    .line 12
    const-string p3, "true"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iput-boolean v0, p0, Lj9/k;->d:Z

    .line 13
    invoke-virtual {p0, p4}, Lj9/k;->i(Ljava/io/PrintStream;)V

    .line 14
    invoke-virtual {p0}, Lj9/k;->l()Lj9/m;

    move-result-object p1

    invoke-virtual {p0, p1}, Lj9/k;->k(Lj9/m;)V

    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p3

    iput-wide p3, p0, Lj9/k;->o:J

    .line 16
    iput-boolean p2, p0, Lj9/k;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 17
    :goto_1
    iget-boolean p2, p0, Lj9/k;->h:Z

    if-nez p2, :cond_1

    .line 18
    invoke-virtual {p0}, Lj9/k;->c()V

    .line 19
    :cond_1
    throw p1
.end method


# virtual methods
.method public declared-synchronized a(Lj9/n;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Ljava/util/Vector;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    iget-object v0, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :goto_1
    monitor-exit p0

    .line 24
    throw p1
.end method

.method public declared-synchronized b(Ljava/lang/String;Lj9/b;)[Lj9/m;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/Vector;

    .line 3
    .line 4
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    :try_start_1
    invoke-virtual {p0, p1, p2}, Lj9/k;->q(Ljava/lang/String;Lj9/b;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2
    :try_end_1
    .catch Lj9/i; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    const/4 p1, 0x0

    .line 14
    goto :goto_1

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_3

    .line 17
    :catch_0
    move-exception p1

    .line 18
    :try_start_2
    invoke-static {p1}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    const/4 p1, 0x1

    .line 26
    goto :goto_1

    .line 27
    :catch_1
    move-exception p1

    .line 28
    invoke-virtual {p1}, Lj9/l;->a()Lj9/m;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    :goto_1
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    new-array p1, p1, [Lj9/m;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    iput-wide v0, p0, Lj9/k;->o:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return-object p1

    .line 55
    :cond_1
    :try_start_3
    invoke-virtual {p0}, Lj9/k;->l()Lj9/m;

    .line 56
    .line 57
    .line 58
    move-result-object p2
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Lj9/l; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 59
    goto :goto_2

    .line 60
    :catch_2
    nop

    .line 61
    goto :goto_1

    .line 62
    :catch_3
    move-exception p2

    .line 63
    :try_start_4
    invoke-static {p2}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    :goto_2
    invoke-virtual {v0, p2}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, Lj9/m;->f()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_2

    .line 75
    .line 76
    const/4 p1, 0x1

    .line 77
    :cond_2
    invoke-virtual {p2}, Lj9/m;->k()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_0

    .line 82
    .line 83
    invoke-virtual {p2}, Lj9/m;->c()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 91
    if-eqz p2, :cond_0

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :goto_3
    monitor-exit p0

    .line 95
    throw p1
.end method

.method public declared-synchronized c()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lj9/k;->b:Ljava/net/Socket;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    :try_start_1
    invoke-virtual {v0}, Ljava/net/Socket;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    goto :goto_1

    .line 12
    :catch_0
    :goto_0
    const/4 v0, 0x0

    .line 13
    :try_start_2
    iput-object v0, p0, Lj9/k;->b:Ljava/net/Socket;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 14
    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :goto_1
    monitor-exit p0

    .line 18
    throw v0
.end method

.method public d()Lj9/o;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/k;->j:Lj9/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Ljava/io/OutputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/k;->l:Ljava/io/DataOutputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Lj9/e;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lj9/k;->c()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public g()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lj9/k;->o:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public h(Lj9/m;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lj9/m;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Lj9/m;->h()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    invoke-virtual {p1}, Lj9/m;->e()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p1}, Lj9/m;->f()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-virtual {p0}, Lj9/k;->c()V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lj9/g;

    .line 31
    .line 32
    invoke-direct {v0, p0, p1}, Lj9/g;-><init>(Lj9/k;Lj9/m;)V

    .line 33
    .line 34
    .line 35
    throw v0

    .line 36
    :cond_2
    new-instance v0, Lj9/d;

    .line 37
    .line 38
    invoke-direct {v0, p1}, Lj9/d;-><init>(Lj9/m;)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :cond_3
    new-instance v0, Lj9/f;

    .line 43
    .line 44
    invoke-direct {v0, p1}, Lj9/f;-><init>(Lj9/m;)V

    .line 45
    .line 46
    .line 47
    throw v0
.end method

.method public final i(Ljava/io/PrintStream;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/mail/util/TraceInputStream;

    .line 2
    .line 3
    iget-object v1, p0, Lj9/k;->b:Ljava/net/Socket;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1}, Lcom/sun/mail/util/TraceInputStream;-><init>(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lj9/k;->i:Lcom/sun/mail/util/TraceInputStream;

    .line 13
    .line 14
    iget-boolean v1, p0, Lj9/k;->c:Z

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/sun/mail/util/TraceInputStream;->setTrace(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lj9/k;->i:Lcom/sun/mail/util/TraceInputStream;

    .line 20
    .line 21
    iget-boolean v1, p0, Lj9/k;->d:Z

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/sun/mail/util/TraceInputStream;->setQuote(Z)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lj9/o;

    .line 27
    .line 28
    iget-object v1, p0, Lj9/k;->i:Lcom/sun/mail/util/TraceInputStream;

    .line 29
    .line 30
    invoke-direct {v0, v1}, Lj9/o;-><init>(Ljava/io/InputStream;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lj9/k;->j:Lj9/o;

    .line 34
    .line 35
    new-instance v0, Lcom/sun/mail/util/TraceOutputStream;

    .line 36
    .line 37
    iget-object v1, p0, Lj9/k;->b:Ljava/net/Socket;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-direct {v0, v1, p1}, Lcom/sun/mail/util/TraceOutputStream;-><init>(Ljava/io/OutputStream;Ljava/io/OutputStream;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lj9/k;->k:Lcom/sun/mail/util/TraceOutputStream;

    .line 47
    .line 48
    iget-boolean p1, p0, Lj9/k;->c:Z

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Lcom/sun/mail/util/TraceOutputStream;->setTrace(Z)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lj9/k;->k:Lcom/sun/mail/util/TraceOutputStream;

    .line 54
    .line 55
    iget-boolean v0, p0, Lj9/k;->d:Z

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Lcom/sun/mail/util/TraceOutputStream;->setQuote(Z)V

    .line 58
    .line 59
    .line 60
    new-instance p1, Ljava/io/DataOutputStream;

    .line 61
    .line 62
    new-instance v0, Ljava/io/BufferedOutputStream;

    .line 63
    .line 64
    iget-object v1, p0, Lj9/k;->k:Lcom/sun/mail/util/TraceOutputStream;

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 67
    .line 68
    .line 69
    invoke-direct {p1, v0}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lj9/k;->l:Ljava/io/DataOutputStream;

    .line 73
    .line 74
    return-void
.end method

.method public j([Lj9/m;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    array-length v2, p1

    .line 9
    if-lt v1, v2, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    aget-object v2, p1, v1

    .line 13
    .line 14
    if-nez v2, :cond_2

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_2
    iget-object v3, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_3

    .line 24
    .line 25
    return-void

    .line 26
    :cond_3
    new-array v4, v3, [Ljava/lang/Object;

    .line 27
    .line 28
    iget-object v5, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 29
    .line 30
    invoke-virtual {v5, v4}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    :goto_1
    if-lt v5, v3, :cond_4

    .line 35
    .line 36
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_4
    aget-object v6, v4, v5

    .line 40
    .line 41
    check-cast v6, Lj9/n;

    .line 42
    .line 43
    invoke-interface {v6, v2}, Lj9/n;->a(Lj9/m;)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v5, v5, 0x1

    .line 47
    .line 48
    goto :goto_1
.end method

.method public k(Lj9/m;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lj9/m;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Lj9/g;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Lj9/g;-><init>(Lj9/k;Lj9/m;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public l()Lj9/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lj9/m;-><init>(Lj9/k;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public declared-synchronized m(Lj9/n;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lj9/k;->n:Ljava/util/Vector;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :goto_1
    monitor-exit p0

    .line 17
    throw p1
.end method

.method public n(Ljava/lang/String;Lj9/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 6
    .line 7
    .line 8
    array-length p2, p1

    .line 9
    add-int/lit8 p2, p2, -0x1

    .line 10
    .line 11
    aget-object p1, p1, p2

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj9/k;->h(Lj9/m;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public declared-synchronized o(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0, p1, v0}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lj9/k;->b:Ljava/net/Socket;

    .line 7
    .line 8
    iget-object v0, p0, Lj9/k;->f:Ljava/util/Properties;

    .line 9
    .line 10
    iget-object v1, p0, Lj9/k;->g:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {p1, v0, v1}, Lcom/sun/mail/util/SocketFetcher;->startTLS(Ljava/net/Socket;Ljava/util/Properties;Ljava/lang/String;)Ljava/net/Socket;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lj9/k;->b:Ljava/net/Socket;

    .line 17
    .line 18
    iget-object p1, p0, Lj9/k;->e:Ljava/io/PrintStream;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lj9/k;->i(Ljava/io/PrintStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    monitor-exit p0

    .line 27
    throw p1
.end method

.method public declared-synchronized p()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    monitor-exit p0

    .line 3
    const/4 v0, 0x0

    .line 4
    return v0
.end method

.method public q(Ljava/lang/String;Lj9/b;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "A"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lj9/k;->m:I

    .line 9
    .line 10
    add-int/lit8 v2, v1, 0x1

    .line 11
    .line 12
    iput v2, p0, Lj9/k;->m:I

    .line 13
    .line 14
    const/16 v2, 0xa

    .line 15
    .line 16
    invoke-static {v1, v2}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lj9/k;->l:Ljava/io/DataOutputStream;

    .line 28
    .line 29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v3, " "

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {v1, p1}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    if-eqz p2, :cond_0

    .line 54
    .line 55
    iget-object p1, p0, Lj9/k;->l:Ljava/io/DataOutputStream;

    .line 56
    .line 57
    const/16 v1, 0x20

    .line 58
    .line 59
    invoke-virtual {p1, v1}, Ljava/io/DataOutputStream;->write(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, p0}, Lj9/b;->g(Lj9/k;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    iget-object p1, p0, Lj9/k;->l:Ljava/io/DataOutputStream;

    .line 66
    .line 67
    sget-object p2, Lj9/k;->p:[B

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Ljava/io/OutputStream;->write([B)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lj9/k;->l:Ljava/io/DataOutputStream;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/io/DataOutputStream;->flush()V

    .line 75
    .line 76
    .line 77
    return-object v0
.end method
