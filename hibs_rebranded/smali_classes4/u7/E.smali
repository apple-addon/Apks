.class public Lu7/E;
.super Lu7/Y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lu7/Y<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/util/concurrent/ExecutorService;Lu7/D;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/ExecutorService;",
            "Lu7/D<",
            "TT;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Lu7/Y;-><init>()V

    .line 3
    new-instance v0, Lu7/E$a;

    invoke-direct {v0, p0, p2}, Lu7/E$a;-><init>(Lu7/E;Lu7/D;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void
.end method

.method public constructor <init>(Lu7/D;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/D<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "FutureThread"

    invoke-direct {p0, p1, v0}, Lu7/E;-><init>(Lu7/D;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lu7/D;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/D<",
            "TT;>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Lu7/Y;-><init>()V

    .line 5
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lu7/E$b;

    invoke-direct {v1, p0, p1}, Lu7/E$b;-><init>(Lu7/E;Lu7/D;)V

    invoke-direct {v0, v1, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method
