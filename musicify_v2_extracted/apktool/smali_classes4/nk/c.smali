.class public final Lnk/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnk/c$a;,
        Lnk/c$b;
    }
.end annotation


# instance fields
.field public final a:Lnk/e;

.field public final b:Ljk/p;

.field public final c:Lnk/d;

.field public final d:Lok/d;

.field public e:Z

.field public final f:Lnk/g;


# direct methods
.method public constructor <init>(Lnk/e;Ljk/p;Lnk/d;Lok/d;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventListener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "finder"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lnk/c;->a:Lnk/e;

    .line 20
    .line 21
    iput-object p2, p0, Lnk/c;->b:Ljk/p;

    .line 22
    .line 23
    iput-object p3, p0, Lnk/c;->c:Lnk/d;

    .line 24
    .line 25
    iput-object p4, p0, Lnk/c;->d:Lok/d;

    .line 26
    .line 27
    invoke-interface {p4}, Lok/d;->b()Lnk/g;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lnk/c;->f:Lnk/g;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a(JZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(JZZTE;)TE;"
        }
    .end annotation

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p5}, Lnk/c;->d(Ljava/io/IOException;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object v0, p0, Lnk/c;->b:Ljk/p;

    .line 7
    .line 8
    iget-object v1, p0, Lnk/c;->a:Lnk/e;

    .line 9
    .line 10
    if-eqz p4, :cond_2

    .line 11
    .line 12
    if-eqz p5, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v1, p5}, Ljk/p;->requestFailed(Ljk/e;Ljava/io/IOException;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-virtual {v0, v1, p1, p2}, Ljk/p;->requestBodyEnd(Ljk/e;J)V

    .line 19
    .line 20
    .line 21
    :cond_2
    :goto_0
    if-eqz p3, :cond_4

    .line 22
    .line 23
    if-eqz p5, :cond_3

    .line 24
    .line 25
    invoke-virtual {v0, v1, p5}, Ljk/p;->responseFailed(Ljk/e;Ljava/io/IOException;)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_3
    invoke-virtual {v0, v1, p1, p2}, Ljk/p;->responseBodyEnd(Ljk/e;J)V

    .line 30
    .line 31
    .line 32
    :cond_4
    :goto_1
    invoke-virtual {v1, p0, p4, p3, p5}, Lnk/e;->g(Lnk/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public final b(Ljk/D;)Lok/g;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lnk/c;->d:Lok/d;

    .line 2
    .line 3
    :try_start_0
    const-string v1, "Content-Type"

    .line 4
    .line 5
    invoke-static {v1, p1}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, p1}, Lok/d;->h(Ljk/D;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    invoke-interface {v0, p1}, Lok/d;->c(Ljk/D;)Lwk/I;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lnk/c$b;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1, v2, v3}, Lnk/c$b;-><init>(Lnk/c;Lwk/I;J)V

    .line 20
    .line 21
    .line 22
    new-instance p1, Lok/g;

    .line 23
    .line 24
    invoke-static {v0}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-direct {p1, v1, v2, v3, v0}, Lok/g;-><init>(Ljava/lang/String;JLwk/C;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    :catch_0
    move-exception p1

    .line 33
    iget-object v0, p0, Lnk/c;->b:Ljk/p;

    .line 34
    .line 35
    iget-object v1, p0, Lnk/c;->a:Lnk/e;

    .line 36
    .line 37
    invoke-virtual {v0, v1, p1}, Ljk/p;->responseFailed(Ljk/e;Ljava/io/IOException;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lnk/c;->d(Ljava/io/IOException;)V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method public final c(Z)Ljk/D$a;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lnk/c;->d:Lok/d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lok/d;->f(Z)Ljk/D$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iput-object p0, p1, Ljk/D$a;->m:Lnk/c;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    :cond_0
    return-object p1

    .line 12
    :catch_0
    move-exception p1

    .line 13
    iget-object v0, p0, Lnk/c;->b:Ljk/p;

    .line 14
    .line 15
    iget-object v1, p0, Lnk/c;->a:Lnk/e;

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, Ljk/p;->responseFailed(Ljk/e;Ljava/io/IOException;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lnk/c;->d(Ljava/io/IOException;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method public final d(Ljava/io/IOException;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lnk/c;->e:Z

    .line 3
    .line 4
    iget-object v1, p0, Lnk/c;->c:Lnk/d;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Lnk/d;->c(Ljava/io/IOException;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lnk/c;->d:Lok/d;

    .line 10
    .line 11
    invoke-interface {v1}, Lok/d;->b()Lnk/g;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object p0, p0, Lnk/c;->a:Lnk/e;

    .line 16
    .line 17
    monitor-enter v1

    .line 18
    :try_start_0
    const-string v2, "call"

    .line 19
    .line 20
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    instance-of v2, p1, Lqk/w;

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    move-object v2, p1

    .line 28
    check-cast v2, Lqk/w;

    .line 29
    .line 30
    iget-object v2, v2, Lqk/w;->a:Lqk/b;

    .line 31
    .line 32
    sget-object v3, Lqk/b;->REFUSED_STREAM:Lqk/b;

    .line 33
    .line 34
    if-ne v2, v3, :cond_0

    .line 35
    .line 36
    iget p0, v1, Lnk/g;->n:I

    .line 37
    .line 38
    add-int/2addr p0, v0

    .line 39
    iput p0, v1, Lnk/g;->n:I

    .line 40
    .line 41
    if-le p0, v0, :cond_5

    .line 42
    .line 43
    iput-boolean v0, v1, Lnk/g;->j:Z

    .line 44
    .line 45
    iget p0, v1, Lnk/g;->l:I

    .line 46
    .line 47
    add-int/2addr p0, v0

    .line 48
    iput p0, v1, Lnk/g;->l:I

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    goto :goto_2

    .line 53
    :cond_0
    check-cast p1, Lqk/w;

    .line 54
    .line 55
    iget-object p1, p1, Lqk/w;->a:Lqk/b;

    .line 56
    .line 57
    sget-object v2, Lqk/b;->CANCEL:Lqk/b;

    .line 58
    .line 59
    if-ne p1, v2, :cond_1

    .line 60
    .line 61
    iget-boolean p0, p0, Lnk/e;->H:Z

    .line 62
    .line 63
    if-nez p0, :cond_5

    .line 64
    .line 65
    :cond_1
    iput-boolean v0, v1, Lnk/g;->j:Z

    .line 66
    .line 67
    iget p0, v1, Lnk/g;->l:I

    .line 68
    .line 69
    add-int/2addr p0, v0

    .line 70
    iput p0, v1, Lnk/g;->l:I

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    iget-object v2, v1, Lnk/g;->g:Lqk/f;

    .line 74
    .line 75
    if-eqz v2, :cond_3

    .line 76
    .line 77
    move v2, v0

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    const/4 v2, 0x0

    .line 80
    :goto_0
    if-eqz v2, :cond_4

    .line 81
    .line 82
    instance-of v2, p1, Lqk/a;

    .line 83
    .line 84
    if-eqz v2, :cond_5

    .line 85
    .line 86
    :cond_4
    iput-boolean v0, v1, Lnk/g;->j:Z

    .line 87
    .line 88
    iget v2, v1, Lnk/g;->m:I

    .line 89
    .line 90
    if-nez v2, :cond_5

    .line 91
    .line 92
    iget-object p0, p0, Lnk/e;->a:Ljk/y;

    .line 93
    .line 94
    iget-object v2, v1, Lnk/g;->b:Ljk/G;

    .line 95
    .line 96
    invoke-static {p0, v2, p1}, Lnk/g;->d(Ljk/y;Ljk/G;Ljava/io/IOException;)V

    .line 97
    .line 98
    .line 99
    iget p0, v1, Lnk/g;->l:I

    .line 100
    .line 101
    add-int/2addr p0, v0

    .line 102
    iput p0, v1, Lnk/g;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    .line 104
    :cond_5
    :goto_1
    monitor-exit v1

    .line 105
    return-void

    .line 106
    :goto_2
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    throw p0
.end method
