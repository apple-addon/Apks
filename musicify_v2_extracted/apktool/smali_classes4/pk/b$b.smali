.class public final Lpk/b$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lwk/G;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lpk/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:Lwk/o;

.field public b:Z

.field public final synthetic c:Lpk/b;


# direct methods
.method public constructor <init>(Lpk/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpk/b$b;->c:Lpk/b;

    .line 5
    .line 6
    new-instance v0, Lwk/o;

    .line 7
    .line 8
    iget-object p1, p1, Lpk/b;->d:Lwk/B;

    .line 9
    .line 10
    iget-object p1, p1, Lwk/B;->a:Lwk/G;

    .line 11
    .line 12
    invoke-interface {p1}, Lwk/G;->q()Lwk/J;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Lwk/o;-><init>(Lwk/J;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lpk/b$b;->a:Lwk/o;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a0(Lwk/f;J)V
    .locals 4

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lpk/b$b;->b:Z

    .line 7
    .line 8
    const-string v1, "closed"

    .line 9
    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    cmp-long v0, p2, v2

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p0, p0, Lpk/b$b;->c:Lpk/b;

    .line 20
    .line 21
    iget-object v0, p0, Lpk/b;->d:Lwk/B;

    .line 22
    .line 23
    iget-boolean v2, v0, Lwk/B;->c:Z

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    iget-object v1, v0, Lwk/B;->b:Lwk/f;

    .line 28
    .line 29
    invoke-virtual {v1, p2, p3}, Lwk/f;->A0(J)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Lwk/B;->a()Lwk/g;

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lpk/b;->d:Lwk/B;

    .line 36
    .line 37
    const-string v0, "\r\n"

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1, p2, p3}, Lwk/B;->a0(Lwk/f;J)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0
.end method

.method public final declared-synchronized close()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lpk/b$b;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :try_start_1
    iput-boolean v0, p0, Lpk/b$b;->b:Z

    .line 10
    .line 11
    iget-object v0, p0, Lpk/b$b;->c:Lpk/b;

    .line 12
    .line 13
    iget-object v0, v0, Lpk/b;->d:Lwk/B;

    .line 14
    .line 15
    const-string v1, "0\r\n\r\n"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lpk/b$b;->c:Lpk/b;

    .line 21
    .line 22
    iget-object v1, p0, Lpk/b$b;->a:Lwk/o;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lpk/b;->i(Lpk/b;Lwk/o;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lpk/b$b;->c:Lpk/b;

    .line 28
    .line 29
    const/4 v1, 0x3

    .line 30
    iput v1, v0, Lpk/b;->e:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    throw v0
.end method

.method public final declared-synchronized flush()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lpk/b$b;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    iget-object v0, p0, Lpk/b$b;->c:Lpk/b;

    .line 9
    .line 10
    iget-object v0, v0, Lpk/b;->d:Lwk/B;

    .line 11
    .line 12
    invoke-virtual {v0}, Lwk/B;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 19
    throw v0
.end method

.method public final q()Lwk/J;
    .locals 0

    .line 1
    iget-object p0, p0, Lpk/b$b;->a:Lwk/o;

    .line 2
    .line 3
    return-object p0
.end method
