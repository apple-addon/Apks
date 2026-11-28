.class public abstract LLb/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldb/g<",
        "LLb/k;",
        ">;"
    }
.end annotation


# static fields
.field public static final i:Lorg/slf4j/Logger;


# instance fields
.field public final a:LLb/m0;

.field public final b:Ldb/w;

.field public final c:Ldb/F;

.field public final d:Ljava/lang/String;

.field public final e:I

.field public f:LLb/k;

.field public g:I

.field public h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/h;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/h;->i:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/m0;Ldb/F;Ljava/lang/String;Ldb/w;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LLb/h;->h:Z

    .line 6
    .line 7
    iput-object p2, p0, LLb/h;->c:Ldb/F;

    .line 8
    .line 9
    iput-object p3, p0, LLb/h;->d:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p4, p0, LLb/h;->b:Ldb/w;

    .line 12
    .line 13
    iput p5, p0, LLb/h;->e:I

    .line 14
    .line 15
    invoke-virtual {p1}, LLb/m0;->c()LLb/m0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, LLb/h;->a:LLb/m0;

    .line 20
    .line 21
    :try_start_0
    invoke-virtual {p0}, LLb/h;->D()LLb/k;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, LLb/h;->f:LLb/k;

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, LLb/h;->e()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    :goto_0
    return-void

    .line 36
    :goto_1
    invoke-virtual {p0}, LLb/h;->e()V

    .line 37
    .line 38
    .line 39
    throw p1
.end method


# virtual methods
.method public C()LLb/k;
    .locals 4

    .line 1
    iget-object v0, p0, LLb/h;->f:LLb/k;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0, v1}, LLb/h;->c(Z)LLb/k;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, LLb/h;->e()V

    .line 11
    .line 12
    .line 13
    return-object v0

    .line 14
    :catch_0
    move-exception v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iput-object v1, p0, LLb/h;->f:LLb/k;
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :goto_0
    sget-object v2, LLb/h;->i:Lorg/slf4j/Logger;

    .line 20
    .line 21
    const-string v3, "Enumeration failed"

    .line 22
    .line 23
    invoke-interface {v2, v3, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    iput-object v2, p0, LLb/h;->f:LLb/k;

    .line 28
    .line 29
    :try_start_1
    invoke-virtual {p0}, LLb/h;->e()V
    :try_end_1
    .catch Ldb/e; {:try_start_1 .. :try_end_1} :catch_1

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :catch_1
    sget-object v2, LLb/h;->i:Lorg/slf4j/Logger;

    .line 34
    .line 35
    const-string v3, "Failed to close enum"

    .line 36
    .line 37
    invoke-interface {v2, v3, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :goto_1
    return-object v0
.end method

.method public abstract D()LLb/k;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation
.end method

.method public final c(Z)LLb/k;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/h;->k()[LLb/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :cond_0
    iget v1, p0, LLb/h;->g:I

    .line 6
    .line 7
    array-length v2, v0

    .line 8
    if-ge v1, v2, :cond_1

    .line 9
    .line 10
    aget-object v2, v0, v1

    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    iput v1, p0, LLb/h;->g:I

    .line 15
    .line 16
    invoke-virtual {p0, v2}, LLb/h;->i(LLb/k;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    return-object v2

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    if-nez p1, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0}, LLb/h;->u()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_3

    .line 31
    .line 32
    invoke-virtual {p0}, LLb/h;->g()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, LLb/h;->e()V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    const/4 p1, 0x0

    .line 43
    iput p1, p0, LLb/h;->g:I

    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    invoke-virtual {p0, p1}, LLb/h;->c(Z)LLb/k;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_3
    return-object v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/h;->f:LLb/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LLb/h;->e()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public declared-synchronized e()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LLb/h;->h:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LLb/h;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :try_start_1
    invoke-virtual {p0}, LLb/h;->f()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 11
    .line 12
    .line 13
    :try_start_2
    iput-object v0, p0, LLb/h;->f:LLb/k;

    .line 14
    .line 15
    iget-object v0, p0, LLb/h;->a:LLb/m0;

    .line 16
    .line 17
    invoke-virtual {v0}, LLb/m0;->release()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :catchall_1
    move-exception v1

    .line 24
    iput-object v0, p0, LLb/h;->f:LLb/k;

    .line 25
    .line 26
    iget-object v0, p0, LLb/h;->a:LLb/m0;

    .line 27
    .line 28
    invoke-virtual {v0}, LLb/m0;->release()V

    .line 29
    .line 30
    .line 31
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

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

.method public abstract f()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation
.end method

.method public abstract g()Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation
.end method

.method public hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h;->f:LLb/k;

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

.method public final i(LLb/k;)Z
    .locals 4

    .line 1
    invoke-interface {p1}, LLb/k;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x3

    .line 10
    const/4 v2, 0x0

    .line 11
    if-ge v0, v1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget v1, LLb/P;->p:I

    .line 18
    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    sget v1, LLb/P;->q:I

    .line 22
    .line 23
    if-ne v0, v1, :cond_2

    .line 24
    .line 25
    :cond_0
    const-string v0, "."

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    const-string v0, ".."

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    :cond_1
    return v2

    .line 42
    :cond_2
    iget-object v0, p0, LLb/h;->b:Ldb/w;

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    if-nez v0, :cond_3

    .line 46
    .line 47
    return v1

    .line 48
    :cond_3
    :try_start_0
    iget-object v3, p0, LLb/h;->c:Ldb/F;

    .line 49
    .line 50
    invoke-interface {v0, v3, p1}, Ldb/w;->a(Ldb/F;Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result p1
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    if-nez p1, :cond_4

    .line 55
    .line 56
    return v2

    .line 57
    :cond_4
    return v1

    .line 58
    :catch_0
    move-exception p1

    .line 59
    sget-object v0, LLb/h;->i:Lorg/slf4j/Logger;

    .line 60
    .line 61
    const-string v1, "Failed to apply name filter"

    .line 62
    .line 63
    invoke-interface {v0, v1, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    return v2
.end method

.method public final j()Ldb/F;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h;->c:Ldb/F;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract k()[LLb/k;
.end method

.method public final m()I
    .locals 1

    .line 1
    iget v0, p0, LLb/h;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/h;->C()LLb/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final p()LLb/m0;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h;->a:LLb/m0;

    .line 2
    .line 3
    return-object v0
.end method

.method public remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "remove"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract u()Z
.end method
