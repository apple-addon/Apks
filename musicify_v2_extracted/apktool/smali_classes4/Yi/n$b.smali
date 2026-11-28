.class public final LYi/n$b;
.super Lej/h$b;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYi/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/h$b<",
        "LYi/n;",
        "LYi/n$b;",
        ">;",
        "Lej/q;"
    }
.end annotation


# instance fields
.field public b:I

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LYi/n$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/h$b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, LYi/n$b;->c:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final bridge synthetic b(Lej/d;Lej/f;)Lej/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LYi/n$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lej/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LYi/n$b;->f()LYi/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LYi/n;->isInitialized()Z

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
    new-instance v0, LYi/n$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/n$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LYi/n$b;->f()LYi/n;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, LYi/n$b;->g(LYi/n;)V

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
    new-instance v0, LYi/n$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/n$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LYi/n$b;->f()LYi/n;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, LYi/n$b;->g(LYi/n;)V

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
    invoke-virtual {p0, p1, p2}, LYi/n$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final bridge synthetic e(Lej/h;)Lej/h$b;
    .locals 0

    .line 1
    check-cast p1, LYi/n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LYi/n$b;->g(LYi/n;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final f()LYi/n;
    .locals 3

    .line 1
    new-instance v0, LYi/n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LYi/n;-><init>(LYi/n$b;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, LYi/n$b;->b:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    and-int/2addr v1, v2

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, LYi/n$b;->c:Ljava/util/List;

    .line 13
    .line 14
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, LYi/n$b;->c:Ljava/util/List;

    .line 19
    .line 20
    iget v1, p0, LYi/n$b;->b:I

    .line 21
    .line 22
    and-int/lit8 v1, v1, -0x2

    .line 23
    .line 24
    iput v1, p0, LYi/n$b;->b:I

    .line 25
    .line 26
    :cond_0
    iget-object p0, p0, LYi/n$b;->c:Ljava/util/List;

    .line 27
    .line 28
    iput-object p0, v0, LYi/n;->b:Ljava/util/List;

    .line 29
    .line 30
    return-object v0
.end method

.method public final g(LYi/n;)V
    .locals 3

    .line 1
    sget-object v0, LYi/n;->e:LYi/n;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p1, LYi/n;->b:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    iget-object v0, p0, LYi/n$b;->c:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p1, LYi/n;->b:Ljava/util/List;

    .line 23
    .line 24
    iput-object v0, p0, LYi/n$b;->c:Ljava/util/List;

    .line 25
    .line 26
    iget v0, p0, LYi/n$b;->b:I

    .line 27
    .line 28
    and-int/lit8 v0, v0, -0x2

    .line 29
    .line 30
    iput v0, p0, LYi/n$b;->b:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget v0, p0, LYi/n$b;->b:I

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    and-int/2addr v0, v1

    .line 37
    if-eq v0, v1, :cond_2

    .line 38
    .line 39
    new-instance v0, Ljava/util/ArrayList;

    .line 40
    .line 41
    iget-object v2, p0, LYi/n$b;->c:Ljava/util/List;

    .line 42
    .line 43
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, LYi/n$b;->c:Ljava/util/List;

    .line 47
    .line 48
    iget v0, p0, LYi/n$b;->b:I

    .line 49
    .line 50
    or-int/2addr v0, v1

    .line 51
    iput v0, p0, LYi/n$b;->b:I

    .line 52
    .line 53
    :cond_2
    iget-object v0, p0, LYi/n$b;->c:Ljava/util/List;

    .line 54
    .line 55
    iget-object v1, p1, LYi/n;->b:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 58
    .line 59
    .line 60
    :cond_3
    :goto_0
    iget-object v0, p0, Lej/h$b;->a:Lej/c;

    .line 61
    .line 62
    iget-object p1, p1, LYi/n;->a:Lej/c;

    .line 63
    .line 64
    invoke-virtual {v0, p1}, Lej/c;->e(Lej/c;)Lej/c;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lej/h$b;->a:Lej/c;

    .line 69
    .line 70
    return-void
.end method

.method public final h(Lej/d;Lej/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, LYi/n;->f:LYi/n$a;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v1, LYi/n;

    .line 8
    .line 9
    invoke-direct {v1, p1, p2}, LYi/n;-><init>(Lej/d;Lej/f;)V
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, LYi/n$b;->g(LYi/n;)V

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
    iget-object p2, p1, Lej/j;->a:Lej/p;

    .line 20
    .line 21
    check-cast p2, LYi/n;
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
    move-object v0, p2

    .line 26
    :goto_0
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, v0}, LYi/n$b;->g(LYi/n;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    throw p1
.end method
