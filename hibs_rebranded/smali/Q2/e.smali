.class public LQ2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/a;


# static fields
.field public static final f:Ljava/lang/String; = "DiskLruCacheWrapper"

.field public static final g:I = 0x1

.field public static final h:I = 0x1

.field public static i:LQ2/e;


# instance fields
.field public final a:LQ2/c;

.field public final b:LQ2/l;

.field public final c:Ljava/io/File;

.field public final d:I

.field public e:LJ2/a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/io/File;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LQ2/c;

    .line 5
    .line 6
    invoke-direct {v0}, LQ2/c;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LQ2/e;->a:LQ2/c;

    .line 10
    .line 11
    iput-object p1, p0, LQ2/e;->c:Ljava/io/File;

    .line 12
    .line 13
    iput p2, p0, LQ2/e;->d:I

    .line 14
    .line 15
    new-instance p1, LQ2/l;

    .line 16
    .line 17
    invoke-direct {p1}, LQ2/l;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LQ2/e;->b:LQ2/l;

    .line 21
    .line 22
    return-void
.end method

.method public static declared-synchronized d(Ljava/io/File;I)LQ2/a;
    .locals 2

    .line 1
    const-class v0, LQ2/e;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LQ2/e;->i:LQ2/e;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, LQ2/e;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LQ2/e;-><init>(Ljava/io/File;I)V

    .line 11
    .line 12
    .line 13
    sput-object v1, LQ2/e;->i:LQ2/e;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object p0, LQ2/e;->i:LQ2/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object p0

    .line 22
    :goto_1
    monitor-exit v0

    .line 23
    throw p0
.end method


# virtual methods
.method public a(LM2/c;LQ2/a$b;)V
    .locals 3

    .line 1
    const-string v0, "DiskLruCacheWrapper"

    .line 2
    .line 3
    iget-object v1, p0, LQ2/e;->b:LQ2/l;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LQ2/l;->a(LM2/c;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LQ2/e;->a:LQ2/c;

    .line 10
    .line 11
    invoke-virtual {v2, p1}, LQ2/c;->a(LM2/c;)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p0}, LQ2/e;->e()LJ2/a;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2, v1}, LJ2/a;->H(Ljava/lang/String;)LJ2/a$b;

    .line 19
    .line 20
    .line 21
    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    :try_start_1
    invoke-virtual {v1, v2}, LJ2/a$b;->f(I)Ljava/io/File;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {p2, v2}, LQ2/a$b;->a(Ljava/io/File;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1}, LJ2/a$b;->e()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p2

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    :try_start_2
    invoke-virtual {v1}, LJ2/a$b;->b()V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :catchall_1
    move-exception p2

    .line 46
    goto :goto_5

    .line 47
    :catch_0
    move-exception p2

    .line 48
    goto :goto_3

    .line 49
    :goto_1
    invoke-virtual {v1}, LJ2/a$b;->b()V

    .line 50
    .line 51
    .line 52
    throw p2
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 53
    :cond_1
    :goto_2
    iget-object p2, p0, LQ2/e;->a:LQ2/c;

    .line 54
    .line 55
    invoke-virtual {p2, p1}, LQ2/c;->b(LM2/c;)V

    .line 56
    .line 57
    .line 58
    goto :goto_4

    .line 59
    :goto_3
    const/4 v1, 0x5

    .line 60
    :try_start_3
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_1

    .line 65
    .line 66
    const-string v1, "Unable to put to disk cache"

    .line 67
    .line 68
    invoke-static {v0, v1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :goto_4
    return-void

    .line 73
    :goto_5
    iget-object v0, p0, LQ2/e;->a:LQ2/c;

    .line 74
    .line 75
    invoke-virtual {v0, p1}, LQ2/c;->b(LM2/c;)V

    .line 76
    .line 77
    .line 78
    throw p2
.end method

.method public b(LM2/c;)Ljava/io/File;
    .locals 3

    .line 1
    iget-object v0, p0, LQ2/e;->b:LQ2/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQ2/l;->a(LM2/c;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    :try_start_0
    invoke-virtual {p0}, LQ2/e;->e()LJ2/a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, p1}, LJ2/a;->X(Ljava/lang/String;)LJ2/a$d;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v1}, LJ2/a$d;->b(I)Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p1

    .line 25
    const/4 v1, 0x5

    .line 26
    const-string v2, "DiskLruCacheWrapper"

    .line 27
    .line 28
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const-string v1, "Unable to get from disk cache"

    .line 35
    .line 36
    invoke-static {v2, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 37
    .line 38
    .line 39
    :cond_0
    :goto_0
    return-object v0
.end method

.method public c(LM2/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LQ2/e;->b:LQ2/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQ2/l;->a(LM2/c;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    :try_start_0
    invoke-virtual {p0}, LQ2/e;->e()LJ2/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, LJ2/a;->P0(Ljava/lang/String;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    const/4 v0, 0x5

    .line 17
    const-string v1, "DiskLruCacheWrapper"

    .line 18
    .line 19
    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const-string v0, "Unable to delete from disk cache"

    .line 26
    .line 27
    invoke-static {v1, v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 28
    .line 29
    .line 30
    :cond_0
    :goto_0
    return-void
.end method

.method public declared-synchronized clear()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LQ2/e;->e()LJ2/a;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, LJ2/a;->delete()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LQ2/e;->f()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_1

    .line 15
    :catch_0
    move-exception v0

    .line 16
    :try_start_1
    const-string v1, "DiskLruCacheWrapper"

    .line 17
    .line 18
    const/4 v2, 0x5

    .line 19
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const-string v1, "DiskLruCacheWrapper"

    .line 26
    .line 27
    const-string v2, "Unable to clear disk cache"

    .line 28
    .line 29
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    .line 31
    .line 32
    :cond_0
    :goto_0
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit p0

    .line 35
    throw v0
.end method

.method public final declared-synchronized e()LJ2/a;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LQ2/e;->e:LJ2/a;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, LQ2/e;->c:Ljava/io/File;

    .line 7
    .line 8
    iget v1, p0, LQ2/e;->d:I

    .line 9
    .line 10
    int-to-long v1, v1

    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-static {v0, v3, v3, v1, v2}, LJ2/a;->t0(Ljava/io/File;IIJ)LJ2/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, LQ2/e;->e:LJ2/a;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    iget-object v0, p0, LQ2/e;->e:LJ2/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-object v0

    .line 25
    :goto_1
    monitor-exit p0

    .line 26
    throw v0
.end method

.method public final declared-synchronized f()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, LQ2/e;->e:LJ2/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    monitor-exit p0

    .line 9
    throw v0
.end method
