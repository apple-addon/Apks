.class public final Ljk/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/io/Flushable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljk/c$a;,
        Ljk/c$b;,
        Ljk/c$c;,
        Ljk/c$d;
    }
.end annotation


# instance fields
.field public final a:Llk/d;


# direct methods
.method public constructor <init>(Ljava/io/File;J)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Llk/d;

    .line 5
    .line 6
    sget-object v1, Lmk/d;->h:Lmk/d;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2, p3, v1}, Llk/d;-><init>(Ljava/io/File;JLmk/d;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Ljk/c;->a:Llk/d;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Ljk/A;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ljk/c;->a:Llk/d;

    .line 7
    .line 8
    iget-object p1, p1, Ljk/A;->a:Ljk/u;

    .line 9
    .line 10
    invoke-static {p1}, Ljk/c$b;->a(Ljk/u;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    const-string v0, "key"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Llk/d;->i()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Llk/d;->a()V

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, Llk/d;->r(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Llk/d;->h:Ljava/util/LinkedHashMap;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Llk/d$b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :cond_0
    :try_start_1
    invoke-virtual {p0, p1}, Llk/d;->o(Llk/d$b;)V

    .line 42
    .line 43
    .line 44
    iget-wide v0, p0, Llk/d;->f:J

    .line 45
    .line 46
    iget-wide v2, p0, Llk/d;->b:J

    .line 47
    .line 48
    cmp-long p1, v0, v2

    .line 49
    .line 50
    if-gtz p1, :cond_1

    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    iput-boolean p1, p0, Llk/d;->H:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    :goto_0
    monitor-exit p0

    .line 59
    return-void

    .line 60
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 61
    throw p1
.end method

.method public final close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Ljk/c;->a:Llk/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Llk/d;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final flush()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Ljk/c;->a:Llk/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Llk/d;->flush()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
