.class public LD7/o;
.super LD7/p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD7/o$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LD7/p;"
    }
.end annotation


# instance fields
.field public c:Ls7/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/h<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "TT;>;"
        }
    .end annotation
.end field

.field public e:LD7/o$a;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/os/Handler;JLs7/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Handler;",
            "J",
            "Ls7/h<",
            "Ljava/util/List<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p1, p2, p3}, LD7/p;-><init>(Landroid/os/Handler;J)V

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LD7/o;->d:Ljava/util/ArrayList;

    .line 7
    sget-object p1, LD7/o$a;->a:LD7/o$a;

    iput-object p1, p0, LD7/o;->e:LD7/o$a;

    .line 8
    iput-object p4, p0, LD7/o;->c:Ls7/h;

    return-void
.end method

.method public constructor <init>(Lr7/y;JLs7/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/y;",
            "J",
            "Ls7/h<",
            "Ljava/util/List<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, LD7/p;-><init>(Lr7/y;J)V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LD7/o;->d:Ljava/util/ArrayList;

    .line 3
    sget-object p1, LD7/o$a;->a:LD7/o$a;

    iput-object p1, p0, LD7/o;->e:LD7/o$a;

    .line 4
    iput-object p4, p0, LD7/o;->c:Ls7/h;

    return-void
.end method

.method public static synthetic c(LD7/o;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LD7/o;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LD7/o;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LD7/o;->e(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic e(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LD7/o;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LD7/o;->e:LD7/o$a;

    .line 7
    .line 8
    sget-object v0, LD7/o$a;->a:LD7/o$a;

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, LD7/p;->a:LD7/p$c;

    .line 13
    .line 14
    iget-object v0, p0, LD7/o;->f:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-interface {p1, v0}, LD7/p$c;->c(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, LD7/p;->a:LD7/p$c;

    .line 20
    .line 21
    new-instance v0, LD7/n;

    .line 22
    .line 23
    invoke-direct {v0, p0}, LD7/n;-><init>(LD7/o;)V

    .line 24
    .line 25
    .line 26
    iget-wide v1, p0, LD7/p;->b:J

    .line 27
    .line 28
    invoke-interface {p1, v0, v1, v2}, LD7/p$c;->b(Ljava/lang/Runnable;J)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, LD7/o;->f:Ljava/lang/Object;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object p1, p0, LD7/o;->f:Ljava/lang/Object;

    .line 36
    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, LD7/o;->g()V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, LD7/p;->a:LD7/p$c;

    .line 43
    .line 44
    new-instance v0, LD7/n;

    .line 45
    .line 46
    invoke-direct {v0, p0}, LD7/n;-><init>(LD7/o;)V

    .line 47
    .line 48
    .line 49
    iget-wide v1, p0, LD7/p;->b:J

    .line 50
    .line 51
    invoke-interface {p1, v0, v1, v2}, LD7/p$c;->b(Ljava/lang/Runnable;J)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, LD7/o;->f:Ljava/lang/Object;

    .line 56
    .line 57
    :cond_1
    :goto_0
    return-void
.end method

.method public declared-synchronized f(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LD7/p;->a:LD7/p$c;

    .line 3
    .line 4
    new-instance v1, LD7/m;

    .line 5
    .line 6
    invoke-direct {v1, p0, p1}, LD7/m;-><init>(LD7/o;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, LD7/p$c;->a(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0

    .line 16
    throw p1
.end method

.method public final g()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LD7/o;->f:Ljava/lang/Object;

    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    iget-object v1, p0, LD7/o;->d:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LD7/o;->d:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LD7/o;->c:Ls7/h;

    .line 17
    .line 18
    invoke-interface {v1, v0}, Ls7/h;->onResult(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public h(Ls7/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls7/h<",
            "Ljava/util/List<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LD7/o;->c:Ls7/h;

    .line 2
    .line 3
    return-void
.end method

.method public i(LD7/o$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD7/o;->e:LD7/o$a;

    .line 2
    .line 3
    return-void
.end method
