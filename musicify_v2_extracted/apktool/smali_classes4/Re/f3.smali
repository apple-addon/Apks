.class public final LRe/f3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/k4;

.field public final synthetic b:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;LRe/k4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/f3;->a:LRe/k4;

    .line 5
    .line 6
    iput-object p1, p0, LRe/f3;->b:LRe/K2;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LRe/f3;->a:LRe/k4;

    .line 2
    .line 3
    iget-object p0, p0, LRe/f3;->b:LRe/K2;

    .line 4
    .line 5
    iget-object v1, p0, LRe/K2;->d:LRe/U;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "Failed to send measurementEnabled to service"

    .line 14
    .line 15
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    :try_start_0
    invoke-interface {v1, v0}, LRe/U;->V2(LRe/k4;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LRe/K2;->A()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catch_0
    move-exception v0

    .line 29
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string v1, "Failed to send measurementEnabled to the service"

    .line 34
    .line 35
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 36
    .line 37
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
