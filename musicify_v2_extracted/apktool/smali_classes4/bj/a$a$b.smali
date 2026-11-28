.class public final Lbj/a$a$b;
.super Lej/h$b;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbj/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/h$b<",
        "Lbj/a$a;",
        "Lbj/a$a$b;",
        ">;",
        "Lej/q;"
    }
.end annotation


# instance fields
.field public b:I

.field public c:I

.field public d:I


# virtual methods
.method public final bridge synthetic b(Lej/d;Lej/f;)Lej/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lbj/a$a$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lej/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbj/a$a$b;->f()Lbj/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lbj/a$a;->isInitialized()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Lej/v;

    .line 13
    .line 14
    invoke-direct {p0}, Lej/v;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final c()Lej/h$b;
    .locals 1

    .line 1
    new-instance v0, Lbj/a$a$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lej/h$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lbj/a$a$b;->f()Lbj/a$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Lbj/a$a$b;->g(Lbj/a$a;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    new-instance v0, Lbj/a$a$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lej/h$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lbj/a$a$b;->f()Lbj/a$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Lbj/a$a$b;->g(Lbj/a$a;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final bridge synthetic d0(Lej/d;Lej/f;)Lej/p$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lbj/a$a$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final bridge synthetic e(Lej/h;)Lej/h$b;
    .locals 0

    .line 1
    check-cast p1, Lbj/a$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lbj/a$a$b;->g(Lbj/a$a;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final f()Lbj/a$a;
    .locals 4

    .line 1
    new-instance v0, Lbj/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lbj/a$a;-><init>(Lbj/a$a$b;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lbj/a$a$b;->b:I

    .line 7
    .line 8
    and-int/lit8 v2, v1, 0x1

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v2, v3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v3, 0x0

    .line 15
    :goto_0
    iget v2, p0, Lbj/a$a$b;->c:I

    .line 16
    .line 17
    iput v2, v0, Lbj/a$a;->c:I

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    and-int/2addr v1, v2

    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    or-int/lit8 v3, v3, 0x2

    .line 24
    .line 25
    :cond_1
    iget p0, p0, Lbj/a$a$b;->d:I

    .line 26
    .line 27
    iput p0, v0, Lbj/a$a;->d:I

    .line 28
    .line 29
    iput v3, v0, Lbj/a$a;->b:I

    .line 30
    .line 31
    return-object v0
.end method

.method public final g(Lbj/a$a;)V
    .locals 4

    .line 1
    sget-object v0, Lbj/a$a;->g:Lbj/a$a;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lbj/a$a;->b:I

    .line 7
    .line 8
    and-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_1

    .line 12
    .line 13
    iget v1, p1, Lbj/a$a;->c:I

    .line 14
    .line 15
    iget v3, p0, Lbj/a$a$b;->b:I

    .line 16
    .line 17
    or-int/2addr v2, v3

    .line 18
    iput v2, p0, Lbj/a$a$b;->b:I

    .line 19
    .line 20
    iput v1, p0, Lbj/a$a$b;->c:I

    .line 21
    .line 22
    :cond_1
    const/4 v1, 0x2

    .line 23
    and-int/2addr v0, v1

    .line 24
    if-ne v0, v1, :cond_2

    .line 25
    .line 26
    iget v0, p1, Lbj/a$a;->d:I

    .line 27
    .line 28
    iget v2, p0, Lbj/a$a$b;->b:I

    .line 29
    .line 30
    or-int/2addr v1, v2

    .line 31
    iput v1, p0, Lbj/a$a$b;->b:I

    .line 32
    .line 33
    iput v0, p0, Lbj/a$a$b;->d:I

    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lej/h$b;->a:Lej/c;

    .line 36
    .line 37
    iget-object p1, p1, Lbj/a$a;->a:Lej/c;

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lej/c;->e(Lej/c;)Lej/c;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lej/h$b;->a:Lej/c;

    .line 44
    .line 45
    return-void
.end method

.method public final h(Lej/d;Lej/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 p2, 0x0

    .line 2
    :try_start_0
    sget-object v0, Lbj/a$a;->h:Lbj/a$a$a;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v0, Lbj/a$a;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lbj/a$a;-><init>(Lej/d;)V
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lbj/a$a$b;->g(Lbj/a$a;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    :try_start_1
    iget-object v0, p1, Lej/j;->a:Lej/p;

    .line 20
    .line 21
    check-cast v0, Lbj/a$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 24
    :catchall_1
    move-exception p1

    .line 25
    move-object p2, v0

    .line 26
    :goto_0
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lbj/a$a$b;->g(Lbj/a$a;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    throw p1
.end method
