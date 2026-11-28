.class public LA7/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA7/e;


# instance fields
.field public a:Lv7/B;

.field public b:J

.field public c:Lr7/A;

.field public d:LA7/d;

.field public e:Z

.field public f:Lr7/L;

.field public g:Ls7/j;

.field public h:Z

.field public i:Z

.field public j:I

.field public k:Ljava/lang/String;

.field public l:Ls7/a;


# direct methods
.method public constructor <init>(Lr7/A;LA7/d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lv7/B;

    .line 5
    .line 6
    invoke-direct {v0}, Lv7/B;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LA7/n;->a:Lv7/B;

    .line 10
    .line 11
    const-wide/16 v0, -0x1

    .line 12
    .line 13
    iput-wide v0, p0, LA7/n;->b:J

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, LA7/n;->e:Z

    .line 17
    .line 18
    const/16 v0, 0xc8

    .line 19
    .line 20
    iput v0, p0, LA7/n;->j:I

    .line 21
    .line 22
    const-string v0, "HTTP/1.1"

    .line 23
    .line 24
    iput-object v0, p0, LA7/n;->k:Ljava/lang/String;

    .line 25
    .line 26
    iput-object p1, p0, LA7/n;->c:Lr7/A;

    .line 27
    .line 28
    iput-object p2, p0, LA7/n;->d:LA7/d;

    .line 29
    .line 30
    sget-object p1, Lv7/I;->c:Lv7/I;

    .line 31
    .line 32
    invoke-virtual {p2}, LA7/d;->getHeaders()Lv7/B;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-static {p1, p2}, Lv7/E;->e(Lv7/I;Lv7/B;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    iget-object p1, p0, LA7/n;->a:Lv7/B;

    .line 43
    .line 44
    const-string p2, "Connection"

    .line 45
    .line 46
    const-string v0, "Keep-Alive"

    .line 47
    .line 48
    invoke-virtual {p1, p2, v0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public static synthetic d(LA7/n;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA7/n;->t(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LA7/n;Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA7/n;->z(Ljava/io/InputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LA7/n;Lr7/G;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LA7/n;->w(Lr7/G;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(LA7/n;Lv7/n;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LA7/n;->v(Lv7/n;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(LA7/n;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LA7/n;->s()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(LA7/n;ZLjava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LA7/n;->r(ZLjava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(LA7/n;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA7/n;->x(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(LA7/n;Ljava/io/InputStream;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LA7/n;->u(Ljava/io/InputStream;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LA7/n;->i:Z

    .line 3
    .line 4
    return-void
.end method

.method public E(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    return-void
.end method

.method public code()I
    .locals 1

    .line 2
    iget v0, p0, LA7/n;->j:I

    return v0
.end method

.method public code(I)LA7/e;
    .locals 0

    .line 1
    iput p1, p0, LA7/n;->j:I

    return-object p0
.end method

.method public end()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LA7/n;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LA7/n;->h:Z

    .line 8
    .line 9
    iget-boolean v0, p0, LA7/n;->e:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, LA7/n;->f:Lr7/L;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    if-nez v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, LA7/n;->a:Lv7/B;

    .line 21
    .line 22
    const-string v1, "Transfer-Encoding"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lv7/B;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    :cond_2
    iget-object v0, p0, LA7/n;->f:Lr7/L;

    .line 28
    .line 29
    instance-of v1, v0, Lz7/c;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-interface {v0}, Lr7/L;->end()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    iget-boolean v0, p0, LA7/n;->e:Z

    .line 38
    .line 39
    if-nez v0, :cond_5

    .line 40
    .line 41
    iget-object v0, p0, LA7/n;->d:LA7/d;

    .line 42
    .line 43
    invoke-virtual {v0}, LA7/d;->getMethod()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "HEAD"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_4

    .line 54
    .line 55
    const-string v0, "text/html"

    .line 56
    .line 57
    const-string v1, ""

    .line 58
    .line 59
    invoke-virtual {p0, v0, v1}, LA7/n;->send(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_4
    invoke-virtual {p0}, LA7/n;->writeHead()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, LA7/n;->D()V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_5
    invoke-virtual {p0}, LA7/n;->D()V

    .line 71
    .line 72
    .line 73
    :goto_0
    return-void
.end method

.method public getClosedCallback()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/n;->f:Lr7/L;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lr7/L;->getClosedCallback()Ls7/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, LA7/n;->l:Ls7/a;

    .line 11
    .line 12
    return-object v0
.end method

.method public getHeaders()Lv7/B;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/n;->a:Lv7/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHttpVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/n;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRequest()LA7/c;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/n;->d:LA7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/n;->c:Lr7/A;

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
    iget-object v0, p0, LA7/n;->c:Lr7/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWriteableCallback()Ls7/j;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/n;->f:Lr7/L;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lr7/L;->getWriteableCallback()Ls7/j;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, LA7/n;->g:Ls7/j;

    .line 11
    .line 12
    return-object v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, LA7/n;->f:Lr7/L;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lr7/L;->isOpen()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, LA7/n;->c:Lr7/A;

    .line 11
    .line 12
    invoke-interface {v0}, Lr7/L;->isOpen()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public onCompleted(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LA7/n;->end()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public proxy(Lv7/n;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Lv7/n;->code()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, LA7/n;->code(I)LA7/e;

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Lv7/n;->headers()Lv7/B;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "Transfer-Encoding"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lv7/B;->l(Ljava/lang/String;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    invoke-interface {p1}, Lv7/n;->headers()Lv7/B;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "Content-Encoding"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lv7/B;->l(Ljava/lang/String;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Lv7/n;->headers()Lv7/B;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "Connection"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lv7/B;->l(Ljava/lang/String;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LA7/n;->getHeaders()Lv7/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {p1}, Lv7/n;->headers()Lv7/B;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Lv7/B;->d(Lv7/B;)Lv7/B;

    .line 44
    .line 45
    .line 46
    invoke-interface {p1}, Lv7/n;->headers()Lv7/B;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-string v2, "close"

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 53
    .line 54
    .line 55
    new-instance v0, LA7/l;

    .line 56
    .line 57
    invoke-direct {v0, p0, p1}, LA7/l;-><init>(LA7/n;Lv7/n;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p1, p0, v0}, Lr7/b0;->i(Lr7/I;Lr7/L;Ls7/a;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public q()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-boolean v2, p0, LA7/n;->e:Z

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-boolean v1, p0, LA7/n;->e:Z

    .line 9
    .line 10
    iget-object v2, p0, LA7/n;->a:Lv7/B;

    .line 11
    .line 12
    const-string v3, "Transfer-Encoding"

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const-string v4, ""

    .line 19
    .line 20
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_1

    .line 25
    .line 26
    iget-object v4, p0, LA7/n;->a:Lv7/B;

    .line 27
    .line 28
    invoke-virtual {v4, v3}, Lv7/B;->l(Ljava/lang/String;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    :cond_1
    const-string v4, "Chunked"

    .line 32
    .line 33
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-nez v5, :cond_2

    .line 38
    .line 39
    if-nez v2, :cond_3

    .line 40
    .line 41
    :cond_2
    iget-object v2, p0, LA7/n;->a:Lv7/B;

    .line 42
    .line 43
    const-string v5, "Connection"

    .line 44
    .line 45
    invoke-virtual {v2, v5}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const-string v5, "close"

    .line 50
    .line 51
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_3

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    const/4 v2, 0x0

    .line 60
    :goto_0
    iget-wide v5, p0, LA7/n;->b:J

    .line 61
    .line 62
    const-wide/16 v7, 0x0

    .line 63
    .line 64
    cmp-long v9, v5, v7

    .line 65
    .line 66
    if-gez v9, :cond_4

    .line 67
    .line 68
    iget-object v5, p0, LA7/n;->a:Lv7/B;

    .line 69
    .line 70
    const-string v6, "Content-Length"

    .line 71
    .line 72
    invoke-virtual {v5, v6}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-nez v6, :cond_4

    .line 81
    .line 82
    invoke-static {v5}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 87
    .line 88
    .line 89
    move-result-wide v5

    .line 90
    iput-wide v5, p0, LA7/n;->b:J

    .line 91
    .line 92
    :cond_4
    iget-wide v5, p0, LA7/n;->b:J

    .line 93
    .line 94
    cmp-long v9, v5, v7

    .line 95
    .line 96
    if-gez v9, :cond_5

    .line 97
    .line 98
    if-eqz v2, :cond_5

    .line 99
    .line 100
    iget-object v2, p0, LA7/n;->a:Lv7/B;

    .line 101
    .line 102
    invoke-virtual {v2, v3, v4}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 103
    .line 104
    .line 105
    const/4 v2, 0x1

    .line 106
    goto :goto_1

    .line 107
    :cond_5
    const/4 v2, 0x0

    .line 108
    :goto_1
    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 109
    .line 110
    iget-object v4, p0, LA7/n;->k:Ljava/lang/String;

    .line 111
    .line 112
    iget v5, p0, LA7/n;->j:I

    .line 113
    .line 114
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    iget v6, p0, LA7/n;->j:I

    .line 119
    .line 120
    invoke-static {v6}, LA7/b;->E(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    const/4 v7, 0x3

    .line 125
    new-array v7, v7, [Ljava/lang/Object;

    .line 126
    .line 127
    aput-object v4, v7, v0

    .line 128
    .line 129
    aput-object v5, v7, v1

    .line 130
    .line 131
    const/4 v0, 0x2

    .line 132
    aput-object v6, v7, v0

    .line 133
    .line 134
    const-string v0, "%s %s %s"

    .line 135
    .line 136
    invoke-static {v3, v0, v7}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iget-object v1, p0, LA7/n;->a:Lv7/B;

    .line 141
    .line 142
    invoke-virtual {v1, v0}, Lv7/B;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iget-object v1, p0, LA7/n;->c:Lr7/A;

    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    new-instance v3, LA7/f;

    .line 153
    .line 154
    invoke-direct {v3, p0, v2}, LA7/f;-><init>(LA7/n;Z)V

    .line 155
    .line 156
    .line 157
    invoke-static {v1, v0, v3}, Lr7/b0;->n(Lr7/L;[BLs7/a;)V

    .line 158
    .line 159
    .line 160
    return-void
.end method

.method public final synthetic r(ZLjava/lang/Exception;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LA7/n;->E(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    .line 9
    new-instance p1, Lz7/c;

    .line 10
    .line 11
    iget-object p2, p0, LA7/n;->c:Lr7/A;

    .line 12
    .line 13
    invoke-direct {p1, p2}, Lz7/c;-><init>(Lr7/L;)V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-virtual {p1, p2}, Lr7/E;->q(I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LA7/n;->f:Lr7/L;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object p1, p0, LA7/n;->c:Lr7/A;

    .line 24
    .line 25
    iput-object p1, p0, LA7/n;->f:Lr7/L;

    .line 26
    .line 27
    :goto_0
    iget-object p1, p0, LA7/n;->f:Lr7/L;

    .line 28
    .line 29
    iget-object p2, p0, LA7/n;->l:Ls7/a;

    .line 30
    .line 31
    invoke-interface {p1, p2}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    iput-object p1, p0, LA7/n;->l:Ls7/a;

    .line 36
    .line 37
    iget-object p2, p0, LA7/n;->f:Lr7/L;

    .line 38
    .line 39
    iget-object v0, p0, LA7/n;->g:Ls7/j;

    .line 40
    .line 41
    invoke-interface {p2, v0}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LA7/n;->g:Ls7/j;

    .line 45
    .line 46
    iget-boolean p1, p0, LA7/n;->h:Z

    .line 47
    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, LA7/n;->end()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    invoke-virtual {p0}, LA7/n;->getServer()Lr7/y;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    new-instance p2, LA7/k;

    .line 59
    .line 60
    invoke-direct {p2, p0}, LA7/k;-><init>(LA7/n;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, p2}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public redirect(Ljava/lang/String;)V
    .locals 2

    .line 1
    const/16 v0, 0x12e

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA7/n;->code(I)LA7/e;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA7/n;->a:Lv7/B;

    .line 7
    .line 8
    const-string v1, "Location"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LA7/n;->end()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic s()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LA7/n;->getWriteableCallback()Ls7/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Ls7/j;->a()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public send(Ljava/lang/String;)V
    .locals 2

    .line 6
    iget-object v0, p0, LA7/n;->a:Lv7/B;

    const-string v1, "Content-Type"

    invoke-virtual {v0, v1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    .line 7
    const-string v0, "text/html; charset=utf-8"

    .line 8
    :cond_0
    invoke-virtual {p0, v0, p1}, LA7/n;->send(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public send(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 4
    :try_start_0
    const-string v0, "UTF-8"

    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p2

    invoke-virtual {p0, p1, p2}, LA7/n;->send(Ljava/lang/String;[B)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 5
    new-instance p2, Ljava/lang/AssertionError;

    invoke-direct {p2, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p2
.end method

.method public send(Ljava/lang/String;Ljava/nio/ByteBuffer;)V
    .locals 3

    .line 2
    new-instance v0, Lr7/G;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/nio/ByteBuffer;

    const/4 v2, 0x0

    aput-object p2, v1, v2

    invoke-direct {v0, v1}, Lr7/G;-><init>([Ljava/nio/ByteBuffer;)V

    invoke-virtual {p0, p1, v0}, LA7/n;->send(Ljava/lang/String;Lr7/G;)V

    return-void
.end method

.method public send(Ljava/lang/String;Lr7/G;)V
    .locals 2

    .line 3
    invoke-virtual {p0}, LA7/n;->getServer()Lr7/y;

    move-result-object v0

    new-instance v1, LA7/i;

    invoke-direct {v1, p0, p2, p1}, LA7/i;-><init>(LA7/n;Lr7/G;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    return-void
.end method

.method public send(Ljava/lang/String;[B)V
    .locals 1

    .line 1
    new-instance v0, Lr7/G;

    invoke-direct {v0, p2}, Lr7/G;-><init>([B)V

    invoke-virtual {p0, p1, v0}, LA7/n;->send(Ljava/lang/String;Lr7/G;)V

    return-void
.end method

.method public send(Lorg/json/JSONArray;)V
    .locals 1

    .line 10
    const-string v0, "application/json; charset=utf-8"

    invoke-virtual {p1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, LA7/n;->send(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public send(Lorg/json/JSONObject;)V
    .locals 1

    .line 9
    const-string v0, "application/json; charset=utf-8"

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, LA7/n;->send(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public sendBody(LB7/a;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LB7/a<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA7/n;->a:Lv7/B;

    .line 2
    .line 3
    invoke-interface {p1}, LB7/a;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "Content-Type"

    .line 8
    .line 9
    invoke-virtual {v0, v2, v1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 10
    .line 11
    .line 12
    new-instance v0, LA7/g;

    .line 13
    .line 14
    invoke-direct {v0, p0}, LA7/g;-><init>(LA7/n;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, p0, p2, v0}, LB7/a;->b(Lr7/L;Ljava/lang/Object;Ls7/a;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public sendFile(Ljava/io/File;)V
    .locals 4

    .line 1
    const-string v0, "Content-Type"

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LA7/n;->a:Lv7/B;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, LA7/n;->a:Lv7/B;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {v2}, LA7/s;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v0, v2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 22
    .line 23
    .line 24
    :cond_0
    new-instance v0, Ljava/io/FileInputStream;

    .line 25
    .line 26
    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 27
    .line 28
    .line 29
    new-instance v1, Ljava/io/BufferedInputStream;

    .line 30
    .line 31
    const v2, 0xfa00

    .line 32
    .line 33
    .line 34
    invoke-direct {v1, v0, v2}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    invoke-virtual {p0, v1, v2, v3}, LA7/n;->sendStream(Ljava/io/InputStream;J)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    const/16 p1, 0x194

    .line 46
    .line 47
    invoke-virtual {p0, p1}, LA7/n;->code(I)LA7/e;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, LA7/n;->end()V

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void
.end method

.method public sendStream(Ljava/io/InputStream;J)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const-wide/16 v4, 0x1

    .line 8
    .line 9
    sub-long v6, p2, v4

    .line 10
    .line 11
    iget-object v8, v0, LA7/n;->d:LA7/d;

    .line 12
    .line 13
    invoke-virtual {v8}, LA7/d;->getHeaders()Lv7/B;

    .line 14
    .line 15
    .line 16
    move-result-object v8

    .line 17
    const-string v9, "Range"

    .line 18
    .line 19
    invoke-virtual {v8, v9}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    const-string v9, "bytes"

    .line 24
    .line 25
    if-eqz v8, :cond_5

    .line 26
    .line 27
    const-string v12, "="

    .line 28
    .line 29
    invoke-virtual {v8, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    array-length v12, v8

    .line 34
    const/16 v13, 0x1a0

    .line 35
    .line 36
    const/4 v14, 0x2

    .line 37
    if-ne v12, v14, :cond_4

    .line 38
    .line 39
    aget-object v12, v8, v3

    .line 40
    .line 41
    invoke-virtual {v9, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v12

    .line 45
    if-nez v12, :cond_0

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_0
    aget-object v8, v8, v2

    .line 49
    .line 50
    const-string v12, "-"

    .line 51
    .line 52
    invoke-virtual {v8, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    :try_start_0
    array-length v12, v8

    .line 57
    if-gt v12, v14, :cond_3

    .line 58
    .line 59
    aget-object v12, v8, v3

    .line 60
    .line 61
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v12

    .line 65
    if-nez v12, :cond_1

    .line 66
    .line 67
    aget-object v12, v8, v3

    .line 68
    .line 69
    invoke-static {v12}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 70
    .line 71
    .line 72
    move-result-wide v15

    .line 73
    goto :goto_0

    .line 74
    :cond_1
    const-wide/16 v15, 0x0

    .line 75
    .line 76
    :goto_0
    array-length v12, v8

    .line 77
    if-ne v12, v14, :cond_2

    .line 78
    .line 79
    aget-object v12, v8, v2

    .line 80
    .line 81
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v12

    .line 85
    if-nez v12, :cond_2

    .line 86
    .line 87
    aget-object v6, v8, v2

    .line 88
    .line 89
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 90
    .line 91
    .line 92
    move-result-wide v6

    .line 93
    :cond_2
    const/16 v8, 0xce

    .line 94
    .line 95
    invoke-virtual {v0, v8}, LA7/n;->code(I)LA7/e;

    .line 96
    .line 97
    .line 98
    invoke-virtual/range {p0 .. p0}, LA7/n;->getHeaders()Lv7/B;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    const-string v12, "Content-Range"

    .line 103
    .line 104
    sget-object v10, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 105
    .line 106
    const-string v11, "bytes %d-%d/%d"

    .line 107
    .line 108
    const/4 v4, 0x3

    .line 109
    new-array v4, v4, [Ljava/lang/Object;

    .line 110
    .line 111
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    aput-object v5, v4, v3

    .line 116
    .line 117
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    aput-object v5, v4, v2

    .line 122
    .line 123
    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    aput-object v5, v4, v14

    .line 128
    .line 129
    invoke-static {v10, v11, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {v8, v12, v4}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 134
    .line 135
    .line 136
    move-wide v4, v15

    .line 137
    goto :goto_2

    .line 138
    :cond_3
    new-instance v1, LA7/w;

    .line 139
    .line 140
    invoke-direct {v1}, LA7/w;-><init>()V

    .line 141
    .line 142
    .line 143
    throw v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 144
    :catch_0
    invoke-virtual {v0, v13}, LA7/n;->code(I)LA7/e;

    .line 145
    .line 146
    .line 147
    invoke-virtual/range {p0 .. p0}, LA7/n;->end()V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_4
    :goto_1
    invoke-virtual {v0, v13}, LA7/n;->code(I)LA7/e;

    .line 152
    .line 153
    .line 154
    invoke-virtual/range {p0 .. p0}, LA7/n;->end()V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :cond_5
    const-wide/16 v4, 0x0

    .line 159
    .line 160
    :goto_2
    :try_start_1
    invoke-virtual {v1, v4, v5}, Ljava/io/InputStream;->skip(J)J

    .line 161
    .line 162
    .line 163
    move-result-wide v10

    .line 164
    cmp-long v8, v4, v10

    .line 165
    .line 166
    if-nez v8, :cond_8

    .line 167
    .line 168
    sub-long/2addr v6, v4

    .line 169
    const-wide/16 v4, 0x1

    .line 170
    .line 171
    add-long/2addr v6, v4

    .line 172
    iput-wide v6, v0, LA7/n;->b:J

    .line 173
    .line 174
    iget-object v4, v0, LA7/n;->a:Lv7/B;

    .line 175
    .line 176
    const-string v5, "Content-Length"

    .line 177
    .line 178
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    invoke-virtual {v4, v5, v6}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 183
    .line 184
    .line 185
    iget-object v4, v0, LA7/n;->a:Lv7/B;

    .line 186
    .line 187
    const-string v5, "Accept-Ranges"

    .line 188
    .line 189
    invoke-virtual {v4, v5, v9}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 190
    .line 191
    .line 192
    iget-object v4, v0, LA7/n;->d:LA7/d;

    .line 193
    .line 194
    invoke-virtual {v4}, LA7/d;->getMethod()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    const-string v5, "HEAD"

    .line 199
    .line 200
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    if-eqz v4, :cond_6

    .line 205
    .line 206
    invoke-virtual/range {p0 .. p0}, LA7/n;->writeHead()V

    .line 207
    .line 208
    .line 209
    invoke-virtual/range {p0 .. p0}, LA7/n;->D()V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :cond_6
    iget-wide v4, v0, LA7/n;->b:J

    .line 214
    .line 215
    const-wide/16 v6, 0x0

    .line 216
    .line 217
    cmp-long v8, v4, v6

    .line 218
    .line 219
    if-nez v8, :cond_7

    .line 220
    .line 221
    invoke-virtual/range {p0 .. p0}, LA7/n;->writeHead()V

    .line 222
    .line 223
    .line 224
    new-array v2, v2, [Ljava/io/Closeable;

    .line 225
    .line 226
    aput-object v1, v2, v3

    .line 227
    .line 228
    invoke-static {v2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual/range {p0 .. p0}, LA7/n;->D()V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_7
    invoke-virtual/range {p0 .. p0}, LA7/n;->getServer()Lr7/y;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    new-instance v3, LA7/m;

    .line 240
    .line 241
    invoke-direct {v3, v0, v1}, LA7/m;-><init>(LA7/n;Ljava/io/InputStream;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v2, v3}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_8
    new-instance v1, LA7/z;

    .line 249
    .line 250
    const-string v2, "skip failed to skip requested amount"

    .line 251
    .line 252
    invoke-direct {v1, v2}, LA7/z;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 256
    :catch_1
    const/16 v1, 0x1f4

    .line 257
    .line 258
    invoke-virtual {v0, v1}, LA7/n;->code(I)LA7/e;

    .line 259
    .line 260
    .line 261
    invoke-virtual/range {p0 .. p0}, LA7/n;->end()V

    .line 262
    .line 263
    .line 264
    :goto_3
    return-void
.end method

.method public setClosedCallback(Ls7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/n;->f:Lr7/L;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iput-object p1, p0, LA7/n;->l:Ls7/a;

    .line 10
    .line 11
    :goto_0
    return-void
.end method

.method public setContentType(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LA7/n;->a:Lv7/B;

    .line 2
    .line 3
    const-string v1, "Content-Type"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setHttpVersion(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/n;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSocket(Lr7/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/n;->c:Lr7/A;

    .line 2
    .line 3
    return-void
.end method

.method public setWriteableCallback(Ls7/j;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/n;->f:Lr7/L;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iput-object p1, p0, LA7/n;->g:Ls7/j;

    .line 10
    .line 11
    :goto_0
    return-void
.end method

.method public final synthetic t(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LA7/n;->D()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, LA7/n;->a:Lv7/B;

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
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 11
    .line 12
    iget-object v1, p0, LA7/n;->k:Ljava/lang/String;

    .line 13
    .line 14
    iget v2, p0, LA7/n;->j:I

    .line 15
    .line 16
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget v3, p0, LA7/n;->j:I

    .line 21
    .line 22
    invoke-static {v3}, LA7/b;->E(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const/4 v4, 0x3

    .line 27
    new-array v4, v4, [Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    aput-object v1, v4, v5

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    aput-object v2, v4, v1

    .line 34
    .line 35
    const/4 v1, 0x2

    .line 36
    aput-object v3, v4, v1

    .line 37
    .line 38
    const-string v1, "%s %s %s"

    .line 39
    .line 40
    invoke-static {v0, v1, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, LA7/n;->a:Lv7/B;

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Lv7/B;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0
.end method

.method public final synthetic u(Ljava/io/InputStream;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const/4 p2, 0x1

    .line 2
    new-array p2, p2, [Ljava/io/Closeable;

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    aput-object p1, p2, v0

    .line 6
    .line 7
    invoke-static {p2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LA7/n;->D()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final synthetic v(Lv7/n;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    new-instance p2, Ls7/a$a;

    .line 2
    .line 3
    invoke-direct {p2}, Ls7/a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p2}, Lr7/I;->L(Ls7/a;)V

    .line 7
    .line 8
    .line 9
    new-instance p2, Ls7/d$a;

    .line 10
    .line 11
    invoke-direct {p2}, Ls7/d$a;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p2}, Lr7/I;->m(Ls7/d;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, LA7/n;->end()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final synthetic w(Lr7/G;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    iput-wide v0, p0, LA7/n;->b:J

    .line 7
    .line 8
    iget-object v2, p0, LA7/n;->a:Lv7/B;

    .line 9
    .line 10
    const-string v3, "Content-Length"

    .line 11
    .line 12
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v2, v3, v0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 17
    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, LA7/n;->a:Lv7/B;

    .line 22
    .line 23
    const-string v1, "Content-Type"

    .line 24
    .line 25
    invoke-virtual {v0, v1, p2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 26
    .line 27
    .line 28
    :cond_0
    new-instance p2, LA7/h;

    .line 29
    .line 30
    invoke-direct {p2, p0}, LA7/h;-><init>(LA7/n;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0, p1, p2}, Lr7/b0;->m(Lr7/L;Lr7/G;Ls7/a;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public write(Lr7/G;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LA7/n;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LA7/n;->q()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    iget-object v0, p0, LA7/n;->f:Lr7/L;

    .line 16
    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    return-void

    .line 20
    :cond_2
    invoke-interface {v0, p1}, Lr7/L;->write(Lr7/G;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public writeHead()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LA7/n;->q()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic x(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LA7/n;->end()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic z(Ljava/io/InputStream;)V
    .locals 3

    .line 1
    iget-wide v0, p0, LA7/n;->b:J

    .line 2
    .line 3
    new-instance v2, LA7/j;

    .line 4
    .line 5
    invoke-direct {v2, p0, p1}, LA7/j;-><init>(LA7/n;Ljava/io/InputStream;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1, p0, v2}, Lr7/b0;->g(Ljava/io/InputStream;JLr7/L;Ls7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
