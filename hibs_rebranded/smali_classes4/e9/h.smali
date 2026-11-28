.class public final Le9/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le9/h$c;
    }
.end annotation


# static fields
.field public static final r:I = 0x14

.field public static final s:Lb9/B;


# instance fields
.field public final a:Lb9/w;

.field public final b:Le9/s;

.field public final c:Lb9/A;

.field public d:Le9/j;

.field public e:J

.field public f:Z

.field public final g:Z

.field public final h:Lb9/y;

.field public i:Lb9/y;

.field public j:Lb9/A;

.field public k:Lb9/A;

.field public l:Lokio/Sink;

.field public m:Lokio/BufferedSink;

.field public final n:Z

.field public final o:Z

.field public p:Le9/b;

.field public q:Le9/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Le9/h$a;

    .line 2
    .line 3
    invoke-direct {v0}, Le9/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Le9/h;->s:Lb9/B;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lb9/w;Lb9/y;ZZZLe9/s;Le9/o;Lb9/A;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Le9/h;->e:J

    .line 7
    .line 8
    iput-object p1, p0, Le9/h;->a:Lb9/w;

    .line 9
    .line 10
    iput-object p2, p0, Le9/h;->h:Lb9/y;

    .line 11
    .line 12
    iput-boolean p3, p0, Le9/h;->g:Z

    .line 13
    .line 14
    iput-boolean p4, p0, Le9/h;->n:Z

    .line 15
    .line 16
    iput-boolean p5, p0, Le9/h;->o:Z

    .line 17
    .line 18
    if-eqz p6, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p6, Le9/s;

    .line 22
    .line 23
    invoke-virtual {p1}, Lb9/w;->h()Lb9/k;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    invoke-static {p1, p2}, Le9/h;->i(Lb9/w;Lb9/y;)Lb9/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {p6, p3, p1}, Le9/s;-><init>(Lb9/k;Lb9/a;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    iput-object p6, p0, Le9/h;->b:Le9/s;

    .line 35
    .line 36
    iput-object p7, p0, Le9/h;->l:Lokio/Sink;

    .line 37
    .line 38
    iput-object p8, p0, Le9/h;->c:Lb9/A;

    .line 39
    .line 40
    return-void
.end method

.method public static D(Lb9/A;)Lb9/A;
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lb9/A;->k()Lb9/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lb9/A;->y()Lb9/A$b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, v0}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lb9/A$b;->m()Lb9/A;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :cond_0
    return-object p0
.end method

.method public static F(Lb9/A;Lb9/A;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Lb9/A;->o()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x130

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    invoke-virtual {p0}, Lb9/A;->s()Lb9/r;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "Last-Modified"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lb9/r;->c(Ljava/lang/String;)Ljava/util/Date;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lb9/A;->s()Lb9/r;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, v0}, Lb9/r;->c(Ljava/lang/String;)Ljava/util/Date;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 38
    .line 39
    .line 40
    move-result-wide p0

    .line 41
    cmp-long v3, v0, p0

    .line 42
    .line 43
    if-gez v3, :cond_1

    .line 44
    .line 45
    return v2

    .line 46
    :cond_1
    const/4 p0, 0x0

    .line 47
    return p0
.end method

.method public static synthetic a(Le9/h;)Le9/j;
    .locals 0

    .line 1
    iget-object p0, p0, Le9/h;->d:Le9/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Le9/h;Lb9/y;)Lb9/y;
    .locals 0

    .line 1
    iput-object p1, p0, Le9/h;->i:Lb9/y;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic c(Le9/h;)Lb9/A;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Le9/h;->u()Lb9/A;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static g(Lb9/r;Lb9/r;)Lb9/r;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lb9/r$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lb9/r$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lb9/r;->i()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v1, :cond_3

    .line 13
    .line 14
    invoke-virtual {p0, v3}, Lb9/r;->d(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {p0, v3}, Lb9/r;->k(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    const-string v6, "Warning"

    .line 23
    .line 24
    invoke-virtual {v6, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    if-eqz v6, :cond_0

    .line 29
    .line 30
    const-string v6, "1"

    .line 31
    .line 32
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    invoke-static {v4}, Le9/k;->h(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1, v4}, Lb9/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    if-nez v6, :cond_2

    .line 50
    .line 51
    :cond_1
    invoke-virtual {v0, v4, v5}, Lb9/r$b;->c(Ljava/lang/String;Ljava/lang/String;)Lb9/r$b;

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-virtual {p1}, Lb9/r;->i()I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    :goto_2
    if-ge v2, p0, :cond_6

    .line 62
    .line 63
    invoke-virtual {p1, v2}, Lb9/r;->d(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-string v3, "Content-Length"

    .line 68
    .line 69
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_4

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    invoke-static {v1}, Le9/k;->h(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_5

    .line 81
    .line 82
    invoke-virtual {p1, v2}, Lb9/r;->k(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v0, v1, v3}, Lb9/r$b;->c(Ljava/lang/String;Ljava/lang/String;)Lb9/r$b;

    .line 87
    .line 88
    .line 89
    :cond_5
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_6
    invoke-virtual {v0}, Lb9/r$b;->f()Lb9/r;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method public static i(Lb9/w;Lb9/y;)Lb9/a;
    .locals 14

    .line 1
    invoke-virtual {p1}, Lb9/y;->l()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lb9/w;->x()Ljavax/net/ssl/SSLSocketFactory;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lb9/w;->q()Ljavax/net/ssl/HostnameVerifier;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0}, Lb9/w;->f()Lb9/g;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    move-object v6, v0

    .line 20
    move-object v7, v1

    .line 21
    move-object v8, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    move-object v6, v0

    .line 25
    move-object v7, v6

    .line 26
    move-object v8, v7

    .line 27
    :goto_0
    new-instance v0, Lb9/a;

    .line 28
    .line 29
    invoke-virtual {p1}, Lb9/y;->k()Lb9/s;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Lb9/s;->u()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {p1}, Lb9/y;->k()Lb9/s;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lb9/s;->H()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {p0}, Lb9/w;->m()Lb9/o;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {p0}, Lb9/w;->w()Ljavax/net/SocketFactory;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {p0}, Lb9/w;->d()Lb9/b;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    invoke-virtual {p0}, Lb9/w;->s()Ljava/net/Proxy;

    .line 58
    .line 59
    .line 60
    move-result-object v10

    .line 61
    invoke-virtual {p0}, Lb9/w;->r()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v11

    .line 65
    invoke-virtual {p0}, Lb9/w;->i()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v12

    .line 69
    invoke-virtual {p0}, Lb9/w;->t()Ljava/net/ProxySelector;

    .line 70
    .line 71
    .line 72
    move-result-object v13

    .line 73
    move-object v1, v0

    .line 74
    invoke-direct/range {v1 .. v13}, Lb9/a;-><init>(Ljava/lang/String;ILb9/o;Ljavax/net/SocketFactory;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;Lb9/g;Lb9/b;Ljava/net/Proxy;Ljava/util/List;Ljava/util/List;Ljava/net/ProxySelector;)V

    .line 75
    .line 76
    .line 77
    return-object v0
.end method

.method public static p(Lb9/A;)Z
    .locals 8

    .line 1
    invoke-virtual {p0}, Lb9/A;->B()Lb9/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lb9/y;->m()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "HEAD"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    invoke-virtual {p0}, Lb9/A;->o()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v2, 0x64

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    if-lt v0, v2, :cond_1

    .line 27
    .line 28
    const/16 v2, 0xc8

    .line 29
    .line 30
    if-lt v0, v2, :cond_2

    .line 31
    .line 32
    :cond_1
    const/16 v2, 0xcc

    .line 33
    .line 34
    if-eq v0, v2, :cond_2

    .line 35
    .line 36
    const/16 v2, 0x130

    .line 37
    .line 38
    if-eq v0, v2, :cond_2

    .line 39
    .line 40
    return v3

    .line 41
    :cond_2
    invoke-static {p0}, Le9/k;->e(Lb9/A;)J

    .line 42
    .line 43
    .line 44
    move-result-wide v4

    .line 45
    const-wide/16 v6, -0x1

    .line 46
    .line 47
    cmp-long v0, v4, v6

    .line 48
    .line 49
    if-nez v0, :cond_4

    .line 50
    .line 51
    const-string v0, "Transfer-Encoding"

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lb9/A;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string v0, "chunked"

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_3

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    return v1

    .line 67
    :cond_4
    :goto_0
    return v3
.end method


# virtual methods
.method public A()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/h;->b:Le9/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Le9/s;->o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public B(Lb9/s;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Le9/h;->h:Lb9/y;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb9/y;->k()Lb9/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lb9/s;->u()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lb9/s;->u()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lb9/s;->H()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual {p1}, Lb9/s;->H()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-ne v1, v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lb9/s;->R()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1}, Lb9/s;->R()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 p1, 0x0

    .line 48
    :goto_0
    return p1
.end method

.method public C()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Le9/m;,
            Le9/p;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/h;->q:Le9/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Le9/h;->d:Le9/j;

    .line 7
    .line 8
    if-nez v0, :cond_a

    .line 9
    .line 10
    iget-object v0, p0, Le9/h;->h:Lb9/y;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Le9/h;->s(Lb9/y;)Lb9/y;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lc9/d;->b:Lc9/d;

    .line 17
    .line 18
    iget-object v2, p0, Le9/h;->a:Lb9/w;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lc9/d;->j(Lb9/w;)Lc9/e;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {v1, v0}, Lc9/e;->f(Lb9/y;)Lb9/A;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v2, 0x0

    .line 32
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    new-instance v5, Le9/c$b;

    .line 37
    .line 38
    invoke-direct {v5, v3, v4, v0, v2}, Le9/c$b;-><init>(JLb9/y;Lb9/A;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5}, Le9/c$b;->c()Le9/c;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    iput-object v3, p0, Le9/h;->q:Le9/c;

    .line 46
    .line 47
    iget-object v4, v3, Le9/c;->a:Lb9/y;

    .line 48
    .line 49
    iput-object v4, p0, Le9/h;->i:Lb9/y;

    .line 50
    .line 51
    iget-object v4, v3, Le9/c;->b:Lb9/A;

    .line 52
    .line 53
    iput-object v4, p0, Le9/h;->j:Lb9/A;

    .line 54
    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    invoke-interface {v1, v3}, Lc9/e;->b(Le9/c;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    if-eqz v2, :cond_3

    .line 61
    .line 62
    iget-object v1, p0, Le9/h;->j:Lb9/A;

    .line 63
    .line 64
    if-nez v1, :cond_3

    .line 65
    .line 66
    invoke-virtual {v2}, Lb9/A;->k()Lb9/B;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1}, Lc9/j;->c(Ljava/io/Closeable;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    iget-object v1, p0, Le9/h;->i:Lb9/y;

    .line 74
    .line 75
    if-eqz v1, :cond_7

    .line 76
    .line 77
    invoke-virtual {p0}, Le9/h;->h()Le9/j;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    iput-object v1, p0, Le9/h;->d:Le9/j;

    .line 82
    .line 83
    invoke-interface {v1, p0}, Le9/j;->f(Le9/h;)V

    .line 84
    .line 85
    .line 86
    iget-boolean v1, p0, Le9/h;->n:Z

    .line 87
    .line 88
    if-eqz v1, :cond_9

    .line 89
    .line 90
    iget-object v1, p0, Le9/h;->i:Lb9/y;

    .line 91
    .line 92
    invoke-virtual {p0, v1}, Le9/h;->t(Lb9/y;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_9

    .line 97
    .line 98
    iget-object v1, p0, Le9/h;->l:Lokio/Sink;

    .line 99
    .line 100
    if-nez v1, :cond_9

    .line 101
    .line 102
    invoke-static {v0}, Le9/k;->d(Lb9/y;)J

    .line 103
    .line 104
    .line 105
    move-result-wide v0

    .line 106
    iget-boolean v2, p0, Le9/h;->g:Z

    .line 107
    .line 108
    if-eqz v2, :cond_6

    .line 109
    .line 110
    const-wide/32 v2, 0x7fffffff

    .line 111
    .line 112
    .line 113
    cmp-long v4, v0, v2

    .line 114
    .line 115
    if-gtz v4, :cond_5

    .line 116
    .line 117
    const-wide/16 v2, -0x1

    .line 118
    .line 119
    cmp-long v4, v0, v2

    .line 120
    .line 121
    if-eqz v4, :cond_4

    .line 122
    .line 123
    iget-object v2, p0, Le9/h;->d:Le9/j;

    .line 124
    .line 125
    iget-object v3, p0, Le9/h;->i:Lb9/y;

    .line 126
    .line 127
    invoke-interface {v2, v3}, Le9/j;->c(Lb9/y;)V

    .line 128
    .line 129
    .line 130
    new-instance v2, Le9/o;

    .line 131
    .line 132
    long-to-int v1, v0

    .line 133
    invoke-direct {v2, v1}, Le9/o;-><init>(I)V

    .line 134
    .line 135
    .line 136
    iput-object v2, p0, Le9/h;->l:Lokio/Sink;

    .line 137
    .line 138
    goto/16 :goto_2

    .line 139
    .line 140
    :cond_4
    new-instance v0, Le9/o;

    .line 141
    .line 142
    invoke-direct {v0}, Le9/o;-><init>()V

    .line 143
    .line 144
    .line 145
    iput-object v0, p0, Le9/h;->l:Lokio/Sink;

    .line 146
    .line 147
    goto/16 :goto_2

    .line 148
    .line 149
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 150
    .line 151
    const-string v1, "Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2 GiB."

    .line 152
    .line 153
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw v0

    .line 157
    :cond_6
    iget-object v2, p0, Le9/h;->d:Le9/j;

    .line 158
    .line 159
    iget-object v3, p0, Le9/h;->i:Lb9/y;

    .line 160
    .line 161
    invoke-interface {v2, v3}, Le9/j;->c(Lb9/y;)V

    .line 162
    .line 163
    .line 164
    iget-object v2, p0, Le9/h;->d:Le9/j;

    .line 165
    .line 166
    iget-object v3, p0, Le9/h;->i:Lb9/y;

    .line 167
    .line 168
    invoke-interface {v2, v3, v0, v1}, Le9/j;->e(Lb9/y;J)Lokio/Sink;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    iput-object v0, p0, Le9/h;->l:Lokio/Sink;

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_7
    iget-object v0, p0, Le9/h;->j:Lb9/A;

    .line 176
    .line 177
    if-eqz v0, :cond_8

    .line 178
    .line 179
    invoke-virtual {v0}, Lb9/A;->y()Lb9/A$b;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    iget-object v1, p0, Le9/h;->h:Lb9/y;

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Lb9/A$b;->z(Lb9/y;)Lb9/A$b;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iget-object v1, p0, Le9/h;->c:Lb9/A;

    .line 190
    .line 191
    invoke-static {v1}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {v0, v1}, Lb9/A$b;->w(Lb9/A;)Lb9/A$b;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iget-object v1, p0, Le9/h;->j:Lb9/A;

    .line 200
    .line 201
    invoke-static {v1}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {v0, v1}, Lb9/A$b;->n(Lb9/A;)Lb9/A$b;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {v0}, Lb9/A$b;->m()Lb9/A;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    iput-object v0, p0, Le9/h;->k:Lb9/A;

    .line 214
    .line 215
    goto :goto_1

    .line 216
    :cond_8
    new-instance v0, Lb9/A$b;

    .line 217
    .line 218
    invoke-direct {v0}, Lb9/A$b;-><init>()V

    .line 219
    .line 220
    .line 221
    iget-object v1, p0, Le9/h;->h:Lb9/y;

    .line 222
    .line 223
    invoke-virtual {v0, v1}, Lb9/A$b;->z(Lb9/y;)Lb9/A$b;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iget-object v1, p0, Le9/h;->c:Lb9/A;

    .line 228
    .line 229
    invoke-static {v1}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-virtual {v0, v1}, Lb9/A$b;->w(Lb9/A;)Lb9/A$b;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    sget-object v1, Lb9/x;->c:Lb9/x;

    .line 238
    .line 239
    invoke-virtual {v0, v1}, Lb9/A$b;->x(Lb9/x;)Lb9/A$b;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    const/16 v1, 0x1f8

    .line 244
    .line 245
    invoke-virtual {v0, v1}, Lb9/A$b;->q(I)Lb9/A$b;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    const-string v1, "Unsatisfiable Request (only-if-cached)"

    .line 250
    .line 251
    invoke-virtual {v0, v1}, Lb9/A$b;->u(Ljava/lang/String;)Lb9/A$b;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    sget-object v1, Le9/h;->s:Lb9/B;

    .line 256
    .line 257
    invoke-virtual {v0, v1}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v0}, Lb9/A$b;->m()Lb9/A;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    iput-object v0, p0, Le9/h;->k:Lb9/A;

    .line 266
    .line 267
    :goto_1
    iget-object v0, p0, Le9/h;->k:Lb9/A;

    .line 268
    .line 269
    invoke-virtual {p0, v0}, Le9/h;->E(Lb9/A;)Lb9/A;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    iput-object v0, p0, Le9/h;->k:Lb9/A;

    .line 274
    .line 275
    :cond_9
    :goto_2
    return-void

    .line 276
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 277
    .line 278
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 279
    .line 280
    .line 281
    throw v0
.end method

.method public final E(Lb9/A;)Lb9/A;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Le9/h;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Le9/h;->k:Lb9/A;

    .line 6
    .line 7
    const-string v1, "Content-Encoding"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lb9/A;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "gzip"

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    new-instance v0, Lokio/GzipSource;

    .line 30
    .line 31
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Lb9/B;->s()Lokio/BufferedSource;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-direct {v0, v2}, Lokio/GzipSource;-><init>(Lokio/Source;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Lb9/A;->s()Lb9/r;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2}, Lb9/r;->f()Lb9/r$b;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2, v1}, Lb9/r$b;->i(Ljava/lang/String;)Lb9/r$b;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-string v2, "Content-Length"

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Lb9/r$b;->i(Ljava/lang/String;)Lb9/r$b;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1}, Lb9/r$b;->f()Lb9/r;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {p1}, Lb9/A;->y()Lb9/A$b;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1, v1}, Lb9/A$b;->t(Lb9/r;)Lb9/A$b;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v2, Le9/l;

    .line 73
    .line 74
    invoke-static {v0}, Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-direct {v2, v1, v0}, Le9/l;-><init>(Lb9/r;Lokio/BufferedSource;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v2}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Lb9/A$b;->m()Lb9/A;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    :cond_2
    :goto_0
    return-object p1
.end method

.method public G()V
    .locals 5

    .line 1
    iget-wide v0, p0, Le9/h;->e:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Le9/h;->e:J

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public final d(Le9/b;Lb9/A;)Lb9/A;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p2

    .line 4
    :cond_0
    invoke-interface {p1}, Le9/b;->body()Lokio/Sink;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return-object p2

    .line 11
    :cond_1
    invoke-virtual {p2}, Lb9/A;->k()Lb9/B;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lb9/B;->s()Lokio/BufferedSource;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0}, Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v2, Le9/h$b;

    .line 24
    .line 25
    invoke-direct {v2, p0, v1, p1, v0}, Le9/h$b;-><init>(Le9/h;Lokio/BufferedSource;Le9/b;Lokio/BufferedSink;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, Lb9/A;->y()Lb9/A$b;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Le9/l;

    .line 33
    .line 34
    invoke-virtual {p2}, Lb9/A;->s()Lb9/r;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {v2}, Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v0, p2, v1}, Le9/l;-><init>(Lb9/r;Lokio/BufferedSource;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lb9/A$b;->m()Lb9/A;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, Le9/h;->b:Le9/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Le9/s;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f()Le9/s;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/h;->m:Lokio/BufferedSink;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lc9/j;->c(Ljava/io/Closeable;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Le9/h;->l:Lokio/Sink;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, Lc9/j;->c(Ljava/io/Closeable;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    iget-object v0, p0, Le9/h;->k:Lb9/A;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0}, Lb9/A;->k()Lb9/B;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lc9/j;->c(Ljava/io/Closeable;)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    iget-object v0, p0, Le9/h;->b:Le9/s;

    .line 29
    .line 30
    invoke-virtual {v0}, Le9/s;->d()V

    .line 31
    .line 32
    .line 33
    :goto_1
    iget-object v0, p0, Le9/h;->b:Le9/s;

    .line 34
    .line 35
    return-object v0
.end method

.method public final h()Le9/j;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Le9/p;,
            Le9/m;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/h;->i:Lb9/y;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb9/y;->m()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "GET"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    xor-int/lit8 v6, v0, 0x1

    .line 14
    .line 15
    iget-object v1, p0, Le9/h;->b:Le9/s;

    .line 16
    .line 17
    iget-object v0, p0, Le9/h;->a:Lb9/w;

    .line 18
    .line 19
    invoke-virtual {v0}, Lb9/w;->g()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget-object v0, p0, Le9/h;->a:Lb9/w;

    .line 24
    .line 25
    invoke-virtual {v0}, Lb9/w;->u()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    iget-object v0, p0, Le9/h;->a:Lb9/w;

    .line 30
    .line 31
    invoke-virtual {v0}, Lb9/w;->y()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    iget-object v0, p0, Le9/h;->a:Lb9/w;

    .line 36
    .line 37
    invoke-virtual {v0}, Lb9/w;->v()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    invoke-virtual/range {v1 .. v6}, Le9/s;->k(IIIZZ)Le9/j;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method

.method public j()Lb9/y;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/h;->k:Lb9/A;

    .line 2
    .line 3
    if-eqz v0, :cond_e

    .line 4
    .line 5
    iget-object v0, p0, Le9/h;->b:Le9/s;

    .line 6
    .line 7
    invoke-virtual {v0}, Le9/s;->c()Lf9/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Lb9/j;->b()Lb9/C;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Lb9/C;->b()Ljava/net/Proxy;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    iget-object v0, p0, Le9/h;->a:Lb9/w;

    .line 28
    .line 29
    invoke-virtual {v0}, Lb9/w;->s()Ljava/net/Proxy;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_1
    iget-object v2, p0, Le9/h;->k:Lb9/A;

    .line 34
    .line 35
    invoke-virtual {v2}, Lb9/A;->o()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iget-object v3, p0, Le9/h;->h:Lb9/y;

    .line 40
    .line 41
    invoke-virtual {v3}, Lb9/y;->m()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    const/16 v4, 0x133

    .line 46
    .line 47
    const-string v5, "GET"

    .line 48
    .line 49
    if-eq v2, v4, :cond_5

    .line 50
    .line 51
    const/16 v4, 0x134

    .line 52
    .line 53
    if-eq v2, v4, :cond_5

    .line 54
    .line 55
    const/16 v4, 0x191

    .line 56
    .line 57
    if-eq v2, v4, :cond_4

    .line 58
    .line 59
    const/16 v4, 0x197

    .line 60
    .line 61
    if-eq v2, v4, :cond_2

    .line 62
    .line 63
    packed-switch v2, :pswitch_data_0

    .line 64
    .line 65
    .line 66
    return-object v1

    .line 67
    :cond_2
    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    sget-object v2, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    .line 72
    .line 73
    if-ne v1, v2, :cond_3

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    new-instance v0, Ljava/net/ProtocolException;

    .line 77
    .line 78
    const-string v1, "Received HTTP_PROXY_AUTH (407) code while not using proxy"

    .line 79
    .line 80
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :cond_4
    :goto_2
    iget-object v1, p0, Le9/h;->a:Lb9/w;

    .line 85
    .line 86
    invoke-virtual {v1}, Lb9/w;->d()Lb9/b;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    iget-object v2, p0, Le9/h;->k:Lb9/A;

    .line 91
    .line 92
    invoke-static {v1, v2, v0}, Le9/k;->j(Lb9/b;Lb9/A;Ljava/net/Proxy;)Lb9/y;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0

    .line 97
    :cond_5
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_6

    .line 102
    .line 103
    const-string v0, "HEAD"

    .line 104
    .line 105
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-nez v0, :cond_6

    .line 110
    .line 111
    return-object v1

    .line 112
    :cond_6
    :pswitch_0
    iget-object v0, p0, Le9/h;->a:Lb9/w;

    .line 113
    .line 114
    invoke-virtual {v0}, Lb9/w;->n()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_7

    .line 119
    .line 120
    return-object v1

    .line 121
    :cond_7
    iget-object v0, p0, Le9/h;->k:Lb9/A;

    .line 122
    .line 123
    const-string v2, "Location"

    .line 124
    .line 125
    invoke-virtual {v0, v2}, Lb9/A;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-nez v0, :cond_8

    .line 130
    .line 131
    return-object v1

    .line 132
    :cond_8
    iget-object v2, p0, Le9/h;->h:Lb9/y;

    .line 133
    .line 134
    invoke-virtual {v2}, Lb9/y;->k()Lb9/s;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v2, v0}, Lb9/s;->Q(Ljava/lang/String;)Lb9/s;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-nez v0, :cond_9

    .line 143
    .line 144
    return-object v1

    .line 145
    :cond_9
    invoke-virtual {v0}, Lb9/s;->R()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    iget-object v4, p0, Le9/h;->h:Lb9/y;

    .line 150
    .line 151
    invoke-virtual {v4}, Lb9/y;->k()Lb9/s;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-virtual {v4}, Lb9/s;->R()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    if-nez v2, :cond_a

    .line 164
    .line 165
    iget-object v2, p0, Le9/h;->a:Lb9/w;

    .line 166
    .line 167
    invoke-virtual {v2}, Lb9/w;->o()Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-nez v2, :cond_a

    .line 172
    .line 173
    return-object v1

    .line 174
    :cond_a
    iget-object v2, p0, Le9/h;->h:Lb9/y;

    .line 175
    .line 176
    invoke-virtual {v2}, Lb9/y;->n()Lb9/y$b;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-static {v3}, Le9/i;->b(Ljava/lang/String;)Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    if-eqz v4, :cond_c

    .line 185
    .line 186
    invoke-static {v3}, Le9/i;->c(Ljava/lang/String;)Z

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    if-eqz v4, :cond_b

    .line 191
    .line 192
    invoke-virtual {v2, v5, v1}, Lb9/y$b;->o(Ljava/lang/String;Lb9/z;)Lb9/y$b;

    .line 193
    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_b
    invoke-virtual {v2, v3, v1}, Lb9/y$b;->o(Ljava/lang/String;Lb9/z;)Lb9/y$b;

    .line 197
    .line 198
    .line 199
    :goto_3
    const-string v1, "Transfer-Encoding"

    .line 200
    .line 201
    invoke-virtual {v2, v1}, Lb9/y$b;->s(Ljava/lang/String;)Lb9/y$b;

    .line 202
    .line 203
    .line 204
    const-string v1, "Content-Length"

    .line 205
    .line 206
    invoke-virtual {v2, v1}, Lb9/y$b;->s(Ljava/lang/String;)Lb9/y$b;

    .line 207
    .line 208
    .line 209
    const-string v1, "Content-Type"

    .line 210
    .line 211
    invoke-virtual {v2, v1}, Lb9/y$b;->s(Ljava/lang/String;)Lb9/y$b;

    .line 212
    .line 213
    .line 214
    :cond_c
    invoke-virtual {p0, v0}, Le9/h;->B(Lb9/s;)Z

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    if-nez v1, :cond_d

    .line 219
    .line 220
    const-string v1, "Authorization"

    .line 221
    .line 222
    invoke-virtual {v2, v1}, Lb9/y$b;->s(Ljava/lang/String;)Lb9/y$b;

    .line 223
    .line 224
    .line 225
    :cond_d
    invoke-virtual {v2, v0}, Lb9/y$b;->u(Lb9/s;)Lb9/y$b;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {v0}, Lb9/y$b;->g()Lb9/y;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    return-object v0

    .line 234
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 235
    .line 236
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 237
    .line 238
    .line 239
    throw v0

    .line 240
    nop

    .line 241
    :pswitch_data_0
    .packed-switch 0x12c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public k()Lokio/BufferedSink;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/h;->m:Lokio/BufferedSink;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Le9/h;->n()Lokio/Sink;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-static {v0}, Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Le9/h;->m:Lokio/BufferedSink;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    :goto_0
    return-object v0
.end method

.method public l()Lb9/j;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/h;->b:Le9/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Le9/s;->c()Lf9/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m()Lb9/y;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/h;->h:Lb9/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Lokio/Sink;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/h;->q:Le9/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Le9/h;->l:Lokio/Sink;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public o()Lb9/A;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/h;->k:Lb9/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw v0
.end method

.method public q()Z
    .locals 1

    .line 1
    iget-object v0, p0, Le9/h;->k:Lb9/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public final r()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lc9/d;->b:Lc9/d;

    .line 2
    .line 3
    iget-object v1, p0, Le9/h;->a:Lb9/w;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lc9/d;->j(Lb9/w;)Lc9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Le9/h;->k:Lb9/A;

    .line 13
    .line 14
    iget-object v2, p0, Le9/h;->i:Lb9/y;

    .line 15
    .line 16
    invoke-static {v1, v2}, Le9/c;->a(Lb9/A;Lb9/y;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Le9/h;->i:Lb9/y;

    .line 23
    .line 24
    invoke-virtual {v1}, Lb9/y;->m()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Le9/i;->a(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    :try_start_0
    iget-object v1, p0, Le9/h;->i:Lb9/y;

    .line 35
    .line 36
    invoke-interface {v0, v1}, Lc9/e;->c(Lb9/y;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    :catch_0
    :cond_1
    return-void

    .line 40
    :cond_2
    iget-object v1, p0, Le9/h;->k:Lb9/A;

    .line 41
    .line 42
    invoke-static {v1}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v0, v1}, Lc9/e;->a(Lb9/A;)Le9/b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Le9/h;->p:Le9/b;

    .line 51
    .line 52
    return-void
.end method

.method public final s(Lb9/y;)Lb9/y;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lb9/y;->n()Lb9/y$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Host"

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Lb9/y;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lb9/y;->k()Lb9/s;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {v2}, Lc9/j;->j(Lb9/s;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v1, v2}, Lb9/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lb9/y$b;

    .line 22
    .line 23
    .line 24
    :cond_0
    const-string v1, "Connection"

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Lb9/y;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    const-string v2, "Keep-Alive"

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lb9/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lb9/y$b;

    .line 35
    .line 36
    .line 37
    :cond_1
    const-string v1, "Accept-Encoding"

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Lb9/y;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    if-nez v2, :cond_2

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    iput-boolean v2, p0, Le9/h;->f:Z

    .line 47
    .line 48
    const-string v2, "gzip"

    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Lb9/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lb9/y$b;

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object v1, p0, Le9/h;->a:Lb9/w;

    .line 54
    .line 55
    invoke-virtual {v1}, Lb9/w;->j()Ljava/net/CookieHandler;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    invoke-virtual {v0}, Lb9/y$b;->g()Lb9/y;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Lb9/y;->i()Lb9/r;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const/4 v3, 0x0

    .line 70
    invoke-static {v2, v3}, Le9/k;->l(Lb9/r;Ljava/lang/String;)Ljava/util/Map;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {p1}, Lb9/y;->p()Ljava/net/URI;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v1, v3, v2}, Ljava/net/CookieHandler;->get(Ljava/net/URI;Ljava/util/Map;)Ljava/util/Map;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v0, v1}, Le9/k;->a(Lb9/y$b;Ljava/util/Map;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    const-string v1, "User-Agent"

    .line 86
    .line 87
    invoke-virtual {p1, v1}, Lb9/y;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-nez p1, :cond_4

    .line 92
    .line 93
    invoke-static {}, Lc9/k;->a()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {v0, v1, p1}, Lb9/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lb9/y$b;

    .line 98
    .line 99
    .line 100
    :cond_4
    invoke-virtual {v0}, Lb9/y$b;->g()Lb9/y;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    return-object p1
.end method

.method public t(Lb9/y;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lb9/y;->m()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Le9/i;->b(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final u()Lb9/A;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/h;->d:Le9/j;

    .line 2
    .line 3
    invoke-interface {v0}, Le9/j;->finishRequest()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Le9/h;->d:Le9/j;

    .line 7
    .line 8
    invoke-interface {v0}, Le9/j;->a()Lb9/A$b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Le9/h;->i:Lb9/y;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lb9/A$b;->z(Lb9/y;)Lb9/A$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Le9/h;->b:Le9/s;

    .line 19
    .line 20
    invoke-virtual {v1}, Le9/s;->c()Lf9/b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lf9/b;->a()Lb9/q;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lb9/A$b;->r(Lb9/q;)Lb9/A$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Le9/k;->c:Ljava/lang/String;

    .line 33
    .line 34
    iget-wide v2, p0, Le9/h;->e:J

    .line 35
    .line 36
    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0, v1, v2}, Lb9/A$b;->s(Ljava/lang/String;Ljava/lang/String;)Lb9/A$b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v1, Le9/k;->d:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v1, v2}, Lb9/A$b;->s(Ljava/lang/String;Ljava/lang/String;)Lb9/A$b;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lb9/A$b;->m()Lb9/A;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-boolean v1, p0, Le9/h;->o:Z

    .line 63
    .line 64
    if-nez v1, :cond_0

    .line 65
    .line 66
    invoke-virtual {v0}, Lb9/A;->y()Lb9/A$b;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-object v2, p0, Le9/h;->d:Le9/j;

    .line 71
    .line 72
    invoke-interface {v2, v0}, Le9/j;->b(Lb9/A;)Lb9/B;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v1, v0}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Lb9/A$b;->m()Lb9/A;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    :cond_0
    invoke-virtual {v0}, Lb9/A;->B()Lb9/y;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const-string v2, "Connection"

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Lb9/y;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    const-string v3, "close"

    .line 95
    .line 96
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-nez v1, :cond_1

    .line 101
    .line 102
    invoke-virtual {v0, v2}, Lb9/A;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_2

    .line 111
    .line 112
    :cond_1
    iget-object v1, p0, Le9/h;->b:Le9/s;

    .line 113
    .line 114
    invoke-virtual {v1}, Le9/s;->l()V

    .line 115
    .line 116
    .line 117
    :cond_2
    return-object v0
.end method

.method public v()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/h;->k:Lb9/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Le9/h;->i:Lb9/y;

    .line 7
    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    iget-object v1, p0, Le9/h;->j:Lb9/A;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v1, "call sendRequest() first!"

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw v0

    .line 23
    :cond_2
    :goto_0
    if-nez v0, :cond_3

    .line 24
    .line 25
    return-void

    .line 26
    :cond_3
    iget-boolean v1, p0, Le9/h;->o:Z

    .line 27
    .line 28
    if-eqz v1, :cond_4

    .line 29
    .line 30
    iget-object v1, p0, Le9/h;->d:Le9/j;

    .line 31
    .line 32
    invoke-interface {v1, v0}, Le9/j;->c(Lb9/y;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Le9/h;->u()Lb9/A;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto/16 :goto_2

    .line 40
    .line 41
    :cond_4
    iget-boolean v1, p0, Le9/h;->n:Z

    .line 42
    .line 43
    if-nez v1, :cond_5

    .line 44
    .line 45
    new-instance v1, Le9/h$c;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-direct {v1, p0, v2, v0}, Le9/h$c;-><init>(Le9/h;ILb9/y;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Le9/h;->i:Lb9/y;

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Le9/h$c;->a(Lb9/y;)Lb9/A;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    goto :goto_2

    .line 58
    :cond_5
    iget-object v0, p0, Le9/h;->m:Lokio/BufferedSink;

    .line 59
    .line 60
    if-eqz v0, :cond_6

    .line 61
    .line 62
    invoke-interface {v0}, Lokio/BufferedSink;->buffer()Lokio/Buffer;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Lokio/Buffer;->size()J

    .line 67
    .line 68
    .line 69
    move-result-wide v0

    .line 70
    const-wide/16 v2, 0x0

    .line 71
    .line 72
    cmp-long v4, v0, v2

    .line 73
    .line 74
    if-lez v4, :cond_6

    .line 75
    .line 76
    iget-object v0, p0, Le9/h;->m:Lokio/BufferedSink;

    .line 77
    .line 78
    invoke-interface {v0}, Lokio/BufferedSink;->emit()Lokio/BufferedSink;

    .line 79
    .line 80
    .line 81
    :cond_6
    iget-wide v0, p0, Le9/h;->e:J

    .line 82
    .line 83
    const-wide/16 v2, -0x1

    .line 84
    .line 85
    cmp-long v4, v0, v2

    .line 86
    .line 87
    if-nez v4, :cond_8

    .line 88
    .line 89
    iget-object v0, p0, Le9/h;->i:Lb9/y;

    .line 90
    .line 91
    invoke-static {v0}, Le9/k;->d(Lb9/y;)J

    .line 92
    .line 93
    .line 94
    move-result-wide v0

    .line 95
    cmp-long v4, v0, v2

    .line 96
    .line 97
    if-nez v4, :cond_7

    .line 98
    .line 99
    iget-object v0, p0, Le9/h;->l:Lokio/Sink;

    .line 100
    .line 101
    instance-of v1, v0, Le9/o;

    .line 102
    .line 103
    if-eqz v1, :cond_7

    .line 104
    .line 105
    check-cast v0, Le9/o;

    .line 106
    .line 107
    invoke-virtual {v0}, Le9/o;->c()J

    .line 108
    .line 109
    .line 110
    move-result-wide v0

    .line 111
    iget-object v2, p0, Le9/h;->i:Lb9/y;

    .line 112
    .line 113
    invoke-virtual {v2}, Lb9/y;->n()Lb9/y$b;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    const-string v3, "Content-Length"

    .line 118
    .line 119
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v2, v3, v0}, Lb9/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lb9/y$b;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v0}, Lb9/y$b;->g()Lb9/y;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iput-object v0, p0, Le9/h;->i:Lb9/y;

    .line 132
    .line 133
    :cond_7
    iget-object v0, p0, Le9/h;->d:Le9/j;

    .line 134
    .line 135
    iget-object v1, p0, Le9/h;->i:Lb9/y;

    .line 136
    .line 137
    invoke-interface {v0, v1}, Le9/j;->c(Lb9/y;)V

    .line 138
    .line 139
    .line 140
    :cond_8
    iget-object v0, p0, Le9/h;->l:Lokio/Sink;

    .line 141
    .line 142
    if-eqz v0, :cond_a

    .line 143
    .line 144
    iget-object v1, p0, Le9/h;->m:Lokio/BufferedSink;

    .line 145
    .line 146
    if-eqz v1, :cond_9

    .line 147
    .line 148
    invoke-interface {v1}, Lokio/Sink;->close()V

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_9
    invoke-interface {v0}, Lokio/Sink;->close()V

    .line 153
    .line 154
    .line 155
    :goto_1
    iget-object v0, p0, Le9/h;->l:Lokio/Sink;

    .line 156
    .line 157
    instance-of v1, v0, Le9/o;

    .line 158
    .line 159
    if-eqz v1, :cond_a

    .line 160
    .line 161
    iget-object v1, p0, Le9/h;->d:Le9/j;

    .line 162
    .line 163
    check-cast v0, Le9/o;

    .line 164
    .line 165
    invoke-interface {v1, v0}, Le9/j;->d(Le9/o;)V

    .line 166
    .line 167
    .line 168
    :cond_a
    invoke-virtual {p0}, Le9/h;->u()Lb9/A;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    :goto_2
    invoke-virtual {v0}, Lb9/A;->s()Lb9/r;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {p0, v1}, Le9/h;->w(Lb9/r;)V

    .line 177
    .line 178
    .line 179
    iget-object v1, p0, Le9/h;->j:Lb9/A;

    .line 180
    .line 181
    if-eqz v1, :cond_c

    .line 182
    .line 183
    invoke-static {v1, v0}, Le9/h;->F(Lb9/A;Lb9/A;)Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    if-eqz v1, :cond_b

    .line 188
    .line 189
    iget-object v1, p0, Le9/h;->j:Lb9/A;

    .line 190
    .line 191
    invoke-virtual {v1}, Lb9/A;->y()Lb9/A$b;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    iget-object v2, p0, Le9/h;->h:Lb9/y;

    .line 196
    .line 197
    invoke-virtual {v1, v2}, Lb9/A$b;->z(Lb9/y;)Lb9/A$b;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    iget-object v2, p0, Le9/h;->c:Lb9/A;

    .line 202
    .line 203
    invoke-static {v2}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v1, v2}, Lb9/A$b;->w(Lb9/A;)Lb9/A$b;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    iget-object v2, p0, Le9/h;->j:Lb9/A;

    .line 212
    .line 213
    invoke-virtual {v2}, Lb9/A;->s()Lb9/r;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    invoke-virtual {v0}, Lb9/A;->s()Lb9/r;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-static {v2, v3}, Le9/h;->g(Lb9/r;Lb9/r;)Lb9/r;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-virtual {v1, v2}, Lb9/A$b;->t(Lb9/r;)Lb9/A$b;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    iget-object v2, p0, Le9/h;->j:Lb9/A;

    .line 230
    .line 231
    invoke-static {v2}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-virtual {v1, v2}, Lb9/A$b;->n(Lb9/A;)Lb9/A$b;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-static {v0}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-virtual {v1, v2}, Lb9/A$b;->v(Lb9/A;)Lb9/A$b;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {v1}, Lb9/A$b;->m()Lb9/A;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    iput-object v1, p0, Le9/h;->k:Lb9/A;

    .line 252
    .line 253
    invoke-virtual {v0}, Lb9/A;->k()Lb9/B;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v0}, Lb9/B;->close()V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p0}, Le9/h;->A()V

    .line 261
    .line 262
    .line 263
    sget-object v0, Lc9/d;->b:Lc9/d;

    .line 264
    .line 265
    iget-object v1, p0, Le9/h;->a:Lb9/w;

    .line 266
    .line 267
    invoke-virtual {v0, v1}, Lc9/d;->j(Lb9/w;)Lc9/e;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-interface {v0}, Lc9/e;->d()V

    .line 272
    .line 273
    .line 274
    iget-object v1, p0, Le9/h;->j:Lb9/A;

    .line 275
    .line 276
    iget-object v2, p0, Le9/h;->k:Lb9/A;

    .line 277
    .line 278
    invoke-static {v2}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    invoke-interface {v0, v1, v2}, Lc9/e;->e(Lb9/A;Lb9/A;)V

    .line 283
    .line 284
    .line 285
    iget-object v0, p0, Le9/h;->k:Lb9/A;

    .line 286
    .line 287
    invoke-virtual {p0, v0}, Le9/h;->E(Lb9/A;)Lb9/A;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    iput-object v0, p0, Le9/h;->k:Lb9/A;

    .line 292
    .line 293
    return-void

    .line 294
    :cond_b
    iget-object v1, p0, Le9/h;->j:Lb9/A;

    .line 295
    .line 296
    invoke-virtual {v1}, Lb9/A;->k()Lb9/B;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    invoke-static {v1}, Lc9/j;->c(Ljava/io/Closeable;)V

    .line 301
    .line 302
    .line 303
    :cond_c
    invoke-virtual {v0}, Lb9/A;->y()Lb9/A$b;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    iget-object v2, p0, Le9/h;->h:Lb9/y;

    .line 308
    .line 309
    invoke-virtual {v1, v2}, Lb9/A$b;->z(Lb9/y;)Lb9/A$b;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    iget-object v2, p0, Le9/h;->c:Lb9/A;

    .line 314
    .line 315
    invoke-static {v2}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    invoke-virtual {v1, v2}, Lb9/A$b;->w(Lb9/A;)Lb9/A$b;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    iget-object v2, p0, Le9/h;->j:Lb9/A;

    .line 324
    .line 325
    invoke-static {v2}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    invoke-virtual {v1, v2}, Lb9/A$b;->n(Lb9/A;)Lb9/A$b;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    invoke-static {v0}, Le9/h;->D(Lb9/A;)Lb9/A;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-virtual {v1, v0}, Lb9/A$b;->v(Lb9/A;)Lb9/A$b;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    invoke-virtual {v0}, Lb9/A$b;->m()Lb9/A;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    iput-object v0, p0, Le9/h;->k:Lb9/A;

    .line 346
    .line 347
    invoke-static {v0}, Le9/h;->p(Lb9/A;)Z

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    if-eqz v0, :cond_d

    .line 352
    .line 353
    invoke-virtual {p0}, Le9/h;->r()V

    .line 354
    .line 355
    .line 356
    iget-object v0, p0, Le9/h;->p:Le9/b;

    .line 357
    .line 358
    iget-object v1, p0, Le9/h;->k:Lb9/A;

    .line 359
    .line 360
    invoke-virtual {p0, v0, v1}, Le9/h;->d(Le9/b;Lb9/A;)Lb9/A;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    invoke-virtual {p0, v0}, Le9/h;->E(Lb9/A;)Lb9/A;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    iput-object v0, p0, Le9/h;->k:Lb9/A;

    .line 369
    .line 370
    :cond_d
    return-void
.end method

.method public w(Lb9/r;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/h;->a:Lb9/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb9/w;->j()Ljava/net/CookieHandler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Le9/h;->h:Lb9/y;

    .line 10
    .line 11
    invoke-virtual {v1}, Lb9/y;->p()Ljava/net/URI;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {p1, v2}, Le9/k;->l(Lb9/r;Ljava/lang/String;)Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, v1, p1}, Ljava/net/CookieHandler;->put(Ljava/net/URI;Ljava/util/Map;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public x(Le9/p;)Le9/h;
    .locals 10

    .line 1
    iget-object v0, p0, Le9/h;->b:Le9/s;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Le9/s;->m(Le9/p;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    iget-object p1, p0, Le9/h;->a:Lb9/w;

    .line 12
    .line 13
    invoke-virtual {p1}, Lb9/w;->v()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    invoke-virtual {p0}, Le9/h;->f()Le9/s;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    new-instance p1, Le9/h;

    .line 25
    .line 26
    iget-object v2, p0, Le9/h;->a:Lb9/w;

    .line 27
    .line 28
    iget-object v3, p0, Le9/h;->h:Lb9/y;

    .line 29
    .line 30
    iget-boolean v4, p0, Le9/h;->g:Z

    .line 31
    .line 32
    iget-boolean v5, p0, Le9/h;->n:Z

    .line 33
    .line 34
    iget-boolean v6, p0, Le9/h;->o:Z

    .line 35
    .line 36
    iget-object v0, p0, Le9/h;->l:Lokio/Sink;

    .line 37
    .line 38
    move-object v8, v0

    .line 39
    check-cast v8, Le9/o;

    .line 40
    .line 41
    iget-object v9, p0, Le9/h;->c:Lb9/A;

    .line 42
    .line 43
    move-object v1, p1

    .line 44
    invoke-direct/range {v1 .. v9}, Le9/h;-><init>(Lb9/w;Lb9/y;ZZZLe9/s;Le9/o;Lb9/A;)V

    .line 45
    .line 46
    .line 47
    return-object p1
.end method

.method public y(Ljava/io/IOException;)Le9/h;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/h;->l:Lokio/Sink;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Le9/h;->z(Ljava/io/IOException;Lokio/Sink;)Le9/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public z(Ljava/io/IOException;Lokio/Sink;)Le9/h;
    .locals 10

    .line 1
    iget-object v0, p0, Le9/h;->b:Le9/s;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Le9/s;->n(Ljava/io/IOException;Lokio/Sink;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    iget-object p1, p0, Le9/h;->a:Lb9/w;

    .line 12
    .line 13
    invoke-virtual {p1}, Lb9/w;->v()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    invoke-virtual {p0}, Le9/h;->f()Le9/s;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    new-instance p1, Le9/h;

    .line 25
    .line 26
    iget-object v2, p0, Le9/h;->a:Lb9/w;

    .line 27
    .line 28
    iget-object v3, p0, Le9/h;->h:Lb9/y;

    .line 29
    .line 30
    iget-boolean v4, p0, Le9/h;->g:Z

    .line 31
    .line 32
    iget-boolean v5, p0, Le9/h;->n:Z

    .line 33
    .line 34
    iget-boolean v6, p0, Le9/h;->o:Z

    .line 35
    .line 36
    move-object v8, p2

    .line 37
    check-cast v8, Le9/o;

    .line 38
    .line 39
    iget-object v9, p0, Le9/h;->c:Lb9/A;

    .line 40
    .line 41
    move-object v1, p1

    .line 42
    invoke-direct/range {v1 .. v9}, Le9/h;-><init>(Lb9/w;Lb9/y;ZZZLe9/s;Le9/o;Lb9/A;)V

    .line 43
    .line 44
    .line 45
    return-object p1
.end method
