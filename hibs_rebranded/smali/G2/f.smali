.class public LG2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG2/f$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Landroid/os/Handler;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LG2/f$a;

    invoke-direct {v0, p0, p1}, LG2/f$a;-><init>(LG2/f;Landroid/os/Handler;)V

    iput-object v0, p0, LG2/f;->a:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LG2/f;->a:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public a(LG2/m;LG2/o;Ljava/lang/Runnable;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/m<",
            "*>;",
            "LG2/o<",
            "*>;",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG2/m;->markDelivered()V

    .line 2
    .line 3
    .line 4
    const-string v0, "post-response"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, LG2/m;->addMarker(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LG2/f;->a:Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    new-instance v1, LG2/f$b;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1, p2, p3}, LG2/f$b;-><init>(LG2/f;LG2/m;LG2/o;Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public b(LG2/m;LG2/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/m<",
            "*>;",
            "LG2/o<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LG2/f;->a(LG2/m;LG2/o;Ljava/lang/Runnable;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public c(LG2/m;LG2/t;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/m<",
            "*>;",
            "LG2/t;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "post-error"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LG2/m;->addMarker(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, LG2/o;->a(LG2/t;)LG2/o;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-object v0, p0, LG2/f;->a:Ljava/util/concurrent/Executor;

    .line 11
    .line 12
    new-instance v1, LG2/f$b;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, p1, p2, v2}, LG2/f$b;-><init>(LG2/f;LG2/m;LG2/o;Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
