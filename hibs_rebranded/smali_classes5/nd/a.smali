.class public Lnd/a;
.super Lqd/a;
.source "SourceFile"

# interfaces
.implements Lnd/f;


# instance fields
.field public final b:Lnd/f;

.field public final c:Ljava/util/concurrent/ExecutorService;


# direct methods
.method public constructor <init>(Lnd/f;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lqd/b;->getContext()Lqd/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lqd/a;-><init>(Lqd/f;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lnd/a;->b:Lnd/f;

    .line 9
    .line 10
    invoke-interface {p1}, Lqd/b;->getContext()Lqd/f;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lqd/f;->b()Lhd/c;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "bus.handlers.async-executor"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lhd/c;->c(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/util/concurrent/ExecutorService;

    .line 25
    .line 26
    iput-object p1, p0, Lnd/a;->c:Ljava/util/concurrent/ExecutorService;

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic d(Lnd/a;)Lnd/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lnd/a;->b:Lnd/f;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public c(Ljava/lang/Object;Ljava/lang/Object;Lhd/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lnd/a;->c:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lnd/a$a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2, p3}, Lnd/a$a;-><init>(Lnd/a;Ljava/lang/Object;Ljava/lang/Object;Lhd/f;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
