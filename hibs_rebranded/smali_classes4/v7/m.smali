.class public Lv7/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final m:Ljava/lang/String; = "*/*"

.field public static final n:I = 0x7530


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Landroid/net/Uri;

.field public d:Lv7/B;

.field public e:Z

.field public f:Lw7/a;

.field public g:I

.field public h:Ljava/lang/String;

.field public i:I

.field public j:Ljava/lang/String;

.field public k:I

.field public l:J


# direct methods
.method public constructor <init>(Landroid/net/Uri;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lv7/m;-><init>(Landroid/net/Uri;Ljava/lang/String;Lv7/B;)V

    return-void
.end method

.method public constructor <init>(Landroid/net/Uri;Ljava/lang/String;Lv7/B;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "HTTP/1.1"

    iput-object v0, p0, Lv7/m;->a:Ljava/lang/String;

    .line 5
    new-instance v0, Lv7/B;

    invoke-direct {v0}, Lv7/B;-><init>()V

    iput-object v0, p0, Lv7/m;->d:Lv7/B;

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lv7/m;->e:Z

    const/16 v0, 0x7530

    .line 7
    iput v0, p0, Lv7/m;->g:I

    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lv7/m;->i:I

    .line 9
    iput-object p2, p0, Lv7/m;->b:Ljava/lang/String;

    .line 10
    iput-object p1, p0, Lv7/m;->c:Landroid/net/Uri;

    if-nez p3, :cond_0

    .line 11
    new-instance p2, Lv7/B;

    invoke-direct {p2}, Lv7/B;-><init>()V

    iput-object p2, p0, Lv7/m;->d:Lv7/B;

    goto :goto_0

    .line 12
    :cond_0
    iput-object p3, p0, Lv7/m;->d:Lv7/B;

    :goto_0
    if-nez p3, :cond_1

    .line 13
    iget-object p2, p0, Lv7/m;->d:Lv7/B;

    invoke-static {p2, p1}, Lv7/m;->E(Lv7/B;Landroid/net/Uri;)V

    :cond_1
    return-void
.end method

.method public static E(Lv7/B;Landroid/net/Uri;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Landroid/net/Uri;->getPort()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, -0x1

    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v0, ":"

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/net/Uri;->getPort()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_0
    if-eqz v0, :cond_1

    .line 39
    .line 40
    const-string p1, "Host"

    .line 41
    .line 42
    invoke-virtual {p0, p1, v0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 43
    .line 44
    .line 45
    :cond_1
    const-string p1, "User-Agent"

    .line 46
    .line 47
    invoke-static {}, Lv7/m;->g()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0, p1, v0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 52
    .line 53
    .line 54
    const-string p1, "Accept-Encoding"

    .line 55
    .line 56
    const-string v0, "gzip, deflate"

    .line 57
    .line 58
    invoke-virtual {p0, p1, v0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 59
    .line 60
    .line 61
    const-string p1, "Connection"

    .line 62
    .line 63
    const-string v0, "keep-alive"

    .line 64
    .line 65
    invoke-virtual {p0, p1, v0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 66
    .line 67
    .line 68
    const-string p1, "Accept"

    .line 69
    .line 70
    const-string v0, "*/*"

    .line 71
    .line 72
    invoke-virtual {p0, p1, v0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public static synthetic a(Lv7/m;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lv7/m;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lv7/m;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lv7/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static g()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "http.agent"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "Java"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "java.version"

    .line 21
    .line 22
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_0
    return-object v0
.end method


# virtual methods
.method public A(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/m;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, p0, Lv7/m;->k:I

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-le v1, v2, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {p0, p1}, Lv7/m;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public B(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/m;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, p0, Lv7/m;->k:I

    .line 7
    .line 8
    const/4 v2, 0x5

    .line 9
    if-le v1, v2, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {p0, p1}, Lv7/m;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public C(Lr7/c;)V
    .locals 0

    .line 1
    return-void
.end method

.method public D(Lw7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/m;->f:Lw7/a;

    .line 2
    .line 3
    return-void
.end method

.method public F(Z)Lv7/m;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lv7/m;->e:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public G(Ljava/lang/String;Ljava/lang/String;)Lv7/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv7/m;->i()Lv7/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public H(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/m;->j:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, Lv7/m;->k:I

    .line 4
    .line 5
    return-void
.end method

.method public I(Ljava/lang/String;)Lv7/m;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lv7/m;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lv7/m;->b:Ljava/lang/String;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string v0, "can\'t change method on a subclass of AsyncHttpRequest"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public J(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public K(I)Lv7/m;
    .locals 0

    .line 1
    iput p1, p0, Lv7/m;->g:I

    .line 2
    .line 3
    return-object p0
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;)Lv7/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv7/m;->i()Lv7/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public d()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lv7/m;->h:Ljava/lang/String;

    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lv7/m;->i:I

    .line 6
    .line 7
    return-void
.end method

.method public e(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/m;->h:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, Lv7/m;->i:I

    .line 4
    .line 5
    return-void
.end method

.method public f()Lw7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/m;->f:Lw7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lv7/m;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public i()Lv7/B;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/m;->d:Lv7/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Lv7/m;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public final k(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    iget-wide v0, p0, Lv7/m;->l:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iget-wide v2, p0, Lv7/m;->l:J

    .line 14
    .line 15
    sub-long v2, v0, v2

    .line 16
    .line 17
    :cond_0
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 18
    .line 19
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0}, Lv7/m;->t()Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/4 v3, 0x3

    .line 28
    new-array v3, v3, [Ljava/lang/Object;

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    aput-object v1, v3, v4

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    aput-object v2, v3, v1

    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    aput-object p1, v3, v1

    .line 38
    .line 39
    const-string p1, "(%d ms) %s: %s"

    .line 40
    .line 41
    invoke-static {v0, p1, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/m;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/m;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv7/m;->t()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/m;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()I
    .locals 1

    .line 1
    iget v0, p0, Lv7/m;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public q()Lv7/L;
    .locals 1

    .line 1
    new-instance v0, Lv7/m$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lv7/m$a;-><init>(Lv7/m;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()I
    .locals 1

    .line 1
    iget v0, p0, Lv7/m;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public t()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/m;->c:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lv7/m;->d:Lv7/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v1, p0, Lv7/m;->c:Landroid/net/Uri;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lv7/B;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public u()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public v(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/m;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, p0, Lv7/m;->k:I

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-le v1, v2, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {p0, p1}, Lv7/m;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public w(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/m;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, p0, Lv7/m;->k:I

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-le v1, v2, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {p0, p1}, Lv7/m;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lv7/m;->j:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p1, v0, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public x(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/m;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, p0, Lv7/m;->k:I

    .line 7
    .line 8
    const/4 v2, 0x6

    .line 9
    if-le v1, v2, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {p0, p1}, Lv7/m;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public y(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/m;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, p0, Lv7/m;->k:I

    .line 7
    .line 8
    const/4 v2, 0x6

    .line 9
    if-le v1, v2, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {p0, p1}, Lv7/m;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lv7/m;->j:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p1, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public z(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/m;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, p0, Lv7/m;->k:I

    .line 7
    .line 8
    const/4 v2, 0x4

    .line 9
    if-le v1, v2, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {p0, p1}, Lv7/m;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    return-void
.end method
