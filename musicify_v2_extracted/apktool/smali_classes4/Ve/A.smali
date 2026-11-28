.class public final LVe/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/g;
.implements LVe/f;
.implements LVe/d;
.implements LVe/B;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        "TContinuationResult:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LVe/g<",
        "TTContinuationResult;>;",
        "LVe/f;",
        "LVe/d;",
        "LVe/B;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:LVe/j;

.field public final c:LVe/F;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;LVe/j;LVe/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVe/A;->a:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    iput-object p2, p0, LVe/A;->b:LVe/j;

    .line 7
    .line 8
    iput-object p3, p0, LVe/A;->c:LVe/F;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LVe/k;)V
    .locals 1

    .line 1
    new-instance v0, LAk/u;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LAk/u;-><init>(LVe/A;LVe/k;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LVe/A;->a:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onCanceled()V
    .locals 0

    .line 1
    iget-object p0, p0, LVe/A;->c:LVe/F;

    .line 2
    .line 3
    invoke-virtual {p0}, LVe/F;->u()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onFailure(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iget-object p0, p0, LVe/A;->c:LVe/F;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTContinuationResult;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LVe/A;->c:LVe/F;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LVe/F;->r(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
