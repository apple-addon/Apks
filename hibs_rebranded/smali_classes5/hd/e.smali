.class public Lhd/e;
.super Lhd/b;
.source "SourceFile"

# interfaces
.implements Lid/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lhd/b<",
        "TT;",
        "Lld/c<",
        "TT;>;>;",
        "Lid/e<",
        "TT;",
        "Lld/c<",
        "TT;>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Ljd/a;

    invoke-direct {v0}, Ljd/a;-><init>()V

    .line 2
    invoke-static {}, Ljd/d$c;->a()Ljd/d$c;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljd/a;->f(Ljd/d;)Ljd/e;

    move-result-object v0

    .line 3
    invoke-static {}, Ljd/d$a;->a()Ljd/d$a;

    move-result-object v1

    invoke-interface {v0, v1}, Ljd/e;->f(Ljd/d;)Ljd/e;

    move-result-object v0

    .line 4
    invoke-static {}, Ljd/d$b;->a()Ljd/d$b;

    move-result-object v1

    invoke-interface {v0, v1}, Ljd/e;->f(Ljd/d;)Ljd/e;

    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lhd/e;-><init>(Ljd/e;)V

    return-void
.end method

.method public constructor <init>(Ljd/e;)V
    .locals 0

    .line 11
    invoke-direct {p0, p1}, Lhd/b;-><init>(Ljd/e;)V

    return-void
.end method

.method public constructor <init>(Lkd/a;)V
    .locals 2

    .line 6
    new-instance v0, Ljd/a;

    invoke-direct {v0}, Ljd/a;-><init>()V

    invoke-static {}, Ljd/d$c;->a()Ljd/d$c;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljd/a;->f(Ljd/d;)Ljd/e;

    move-result-object v0

    .line 7
    invoke-static {}, Ljd/d$a;->a()Ljd/d$a;

    move-result-object v1

    invoke-interface {v0, v1}, Ljd/e;->f(Ljd/d;)Ljd/e;

    move-result-object v0

    .line 8
    invoke-static {}, Ljd/d$b;->a()Ljd/d$b;

    move-result-object v1

    invoke-interface {v0, v1}, Ljd/e;->f(Ljd/d;)Ljd/e;

    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljd/e;->a(Lkd/a;)Ljd/a;

    move-result-object p1

    .line 10
    invoke-direct {p0, p1}, Lhd/b;-><init>(Ljd/e;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Lhd/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lhd/d;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lhd/a;->g(Ljava/lang/Object;)Lhd/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    invoke-interface {p1}, Lhd/d;->execute()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-object p1

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    :try_start_1
    new-instance v1, Lkd/e;

    .line 11
    .line 12
    invoke-direct {v1}, Lkd/e;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "Error during publication of message"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lkd/e;->i(Ljava/lang/String;)Lkd/e;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, Lkd/e;->f(Ljava/lang/Throwable;)Lkd/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lkd/e;->j(Lhd/d;)Lkd/e;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, Lhd/a;->j(Lkd/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 30
    .line 31
    .line 32
    :catchall_1
    return-object p1
.end method

.method public o(Ljava/lang/Object;)Lld/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lld/c<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lld/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lld/c;-><init>(Lhd/e;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public p(Ljava/lang/Object;)Lhd/d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lhd/d;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lhd/a;->g(Ljava/lang/Object;)Lhd/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lhd/b;->l(Lhd/f;)Lhd/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic post(Ljava/lang/Object;)Lld/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lhd/e;->o(Ljava/lang/Object;)Lld/c;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic post(Ljava/lang/Object;)Lld/b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lhd/e;->o(Ljava/lang/Object;)Lld/c;

    move-result-object p1

    return-object p1
.end method

.method public q(Ljava/lang/Object;JLjava/util/concurrent/TimeUnit;)Lhd/d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lhd/d;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lhd/a;->g(Ljava/lang/Object;)Lhd/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lhd/b;->m(Lhd/f;JLjava/util/concurrent/TimeUnit;)Lhd/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
