.class public final Lj3/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/k0;


# instance fields
.field public final a:Lj3/G;

.field public final b:I

.field public final c:I

.field public final d:J

.field public final e:LQa/b;

.field public final f:Lz0/e;

.field public final g:Ljava/lang/Object;

.field public h:I

.field public j:J

.field public k:LNj/l;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lj3/G;)V
    .locals 3

    .line 1
    new-instance v0, LQa/b;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LQa/b;-><init>(I)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lj3/h;->a:Lj3/G;

    const/4 p1, 0x5

    .line 4
    iput p1, p0, Lj3/h;->b:I

    const/16 v1, 0x14

    .line 5
    iput v1, p0, Lj3/h;->c:I

    const-wide/16 v1, 0x1388

    .line 6
    iput-wide v1, p0, Lj3/h;->d:J

    .line 7
    iput-object v0, p0, Lj3/h;->e:LQa/b;

    .line 8
    new-instance v0, Lz0/e;

    new-instance v1, LSb/w1;

    const/16 v2, 0xa

    invoke-direct {v1, p0, v2}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v1}, Lz0/e;-><init>(Loi/a;)V

    iput-object v0, p0, Lj3/h;->f:Lz0/e;

    .line 9
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lj3/h;->g:Ljava/lang/Object;

    .line 10
    iput p1, p0, Lj3/h;->h:I

    return-void
.end method


# virtual methods
.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj3/h;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lj3/h;->k:LNj/l;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v1}, LNj/l;->q(Ljava/lang/Throwable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    :cond_0
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0

    .line 16
    throw p0
.end method

.method public final fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Loi/p<",
            "-TR;-",
            "Lei/e$a;",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final get(Lei/e$b;)Lei/e$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lei/e$a;",
            ">(",
            "Lei/e$b<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->a(Lei/e$a;Lei/e$b;)Lei/e$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final minusKey(Lei/e$b;)Lei/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e$b<",
            "*>;)",
            "Lei/e;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->b(Lei/e$a;Lei/e$b;)Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "Ljava/lang/Long;",
            "+TR;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lj3/h;->f:Lz0/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lz0/e;->o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final plus(Lei/e;)Lei/e;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
