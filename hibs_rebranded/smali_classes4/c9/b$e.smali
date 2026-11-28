.class public final Lc9/b$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc9/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# instance fields
.field public final a:Lc9/b$f;

.field public final b:[Z

.field public c:Z

.field public d:Z

.field public final synthetic e:Lc9/b;


# direct methods
.method public constructor <init>(Lc9/b;Lc9/b$f;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lc9/b$e;->e:Lc9/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lc9/b$e;->a:Lc9/b$f;

    .line 4
    invoke-static {p2}, Lc9/b$f;->h(Lc9/b$f;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lc9/b;->j(Lc9/b;)I

    move-result p1

    new-array p1, p1, [Z

    :goto_0
    iput-object p1, p0, Lc9/b$e;->b:[Z

    return-void
.end method

.method public synthetic constructor <init>(Lc9/b;Lc9/b$f;Lc9/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lc9/b$e;-><init>(Lc9/b;Lc9/b$f;)V

    return-void
.end method

.method public static synthetic c(Lc9/b$e;)Lc9/b$f;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/b$e;->a:Lc9/b$f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lc9/b$e;)[Z
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/b$e;->b:[Z

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lc9/b$e;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lc9/b$e;->c:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public a()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc9/b$e;->e:Lc9/b;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lc9/b$e;->e:Lc9/b;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v1, p0, v2}, Lc9/b;->p(Lc9/b;Lc9/b$e;Z)V

    .line 8
    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw v1
.end method

.method public b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lc9/b$e;->e:Lc9/b;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lc9/b$e;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    :try_start_1
    iget-object v1, p0, Lc9/b$e;->e:Lc9/b;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {v1, p0, v2}, Lc9/b;->p(Lc9/b;Lc9/b$e;Z)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :catch_0
    :cond_0
    :goto_0
    :try_start_2
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 20
    throw v1
.end method

.method public f()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc9/b$e;->e:Lc9/b;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lc9/b$e;->c:Z

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lc9/b$e;->e:Lc9/b;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-static {v1, p0, v3}, Lc9/b;->p(Lc9/b;Lc9/b$e;Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lc9/b$e;->e:Lc9/b;

    .line 16
    .line 17
    iget-object v3, p0, Lc9/b$e;->a:Lc9/b$f;

    .line 18
    .line 19
    invoke-static {v1, v3}, Lc9/b;->s(Lc9/b;Lc9/b$f;)Z

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-object v1, p0, Lc9/b$e;->e:Lc9/b;

    .line 26
    .line 27
    invoke-static {v1, p0, v2}, Lc9/b;->p(Lc9/b;Lc9/b$e;Z)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iput-boolean v2, p0, Lc9/b$e;->d:Z

    .line 31
    .line 32
    monitor-exit v0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw v1
.end method

.method public g(I)Lokio/Sink;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc9/b$e;->e:Lc9/b;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lc9/b$e;->a:Lc9/b$f;

    .line 5
    .line 6
    invoke-static {v1}, Lc9/b$f;->j(Lc9/b$f;)Lc9/b$e;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-ne v1, p0, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lc9/b$e;->a:Lc9/b$f;

    .line 13
    .line 14
    invoke-static {v1}, Lc9/b$f;->h(Lc9/b$f;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, Lc9/b$e;->b:[Z

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    aput-boolean v2, v1, p1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    iget-object v1, p0, Lc9/b$e;->a:Lc9/b$f;

    .line 29
    .line 30
    invoke-static {v1}, Lc9/b$f;->d(Lc9/b$f;)[Ljava/io/File;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    aget-object p1, v1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    :try_start_1
    iget-object v1, p0, Lc9/b$e;->e:Lc9/b;

    .line 37
    .line 38
    invoke-static {v1}, Lc9/b;->k(Lc9/b;)Lf9/a;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v1, p1}, Lf9/a;->sink(Ljava/io/File;)Lokio/Sink;

    .line 43
    .line 44
    .line 45
    move-result-object p1
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    :try_start_2
    new-instance v1, Lc9/b$e$a;

    .line 47
    .line 48
    invoke-direct {v1, p0, p1}, Lc9/b$e$a;-><init>(Lc9/b$e;Lokio/Sink;)V

    .line 49
    .line 50
    .line 51
    monitor-exit v0

    .line 52
    return-object v1

    .line 53
    :catch_0
    invoke-static {}, Lc9/b;->m()Lokio/Sink;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    monitor-exit v0

    .line 58
    return-object p1

    .line 59
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 66
    throw p1
.end method

.method public h(I)Lokio/Source;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc9/b$e;->e:Lc9/b;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lc9/b$e;->a:Lc9/b$f;

    .line 5
    .line 6
    invoke-static {v1}, Lc9/b$f;->j(Lc9/b$f;)Lc9/b$e;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-ne v1, p0, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lc9/b$e;->a:Lc9/b$f;

    .line 13
    .line 14
    invoke-static {v1}, Lc9/b$f;->h(Lc9/b$f;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    return-object v2

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    :try_start_1
    iget-object v1, p0, Lc9/b$e;->e:Lc9/b;

    .line 26
    .line 27
    invoke-static {v1}, Lc9/b;->k(Lc9/b;)Lf9/a;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v3, p0, Lc9/b$e;->a:Lc9/b$f;

    .line 32
    .line 33
    invoke-static {v3}, Lc9/b$f;->c(Lc9/b$f;)[Ljava/io/File;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    aget-object p1, v3, p1

    .line 38
    .line 39
    invoke-interface {v1, p1}, Lf9/a;->source(Ljava/io/File;)Lokio/Source;

    .line 40
    .line 41
    .line 42
    move-result-object p1
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    :try_start_2
    monitor-exit v0

    .line 44
    return-object p1

    .line 45
    :catch_0
    monitor-exit v0

    .line 46
    return-object v2

    .line 47
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p1

    .line 53
    :goto_0
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 54
    throw p1
.end method
