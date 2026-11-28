.class public abstract LRc/u0;
.super LRc/s0;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LRc/s0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract i3()Ljava/lang/Thread;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public k3(JLRc/t0$c;)V
    .locals 1
    .param p3    # LRc/t0$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    sget-object v0, LRc/Z;->i:LRc/Z;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LRc/t0;->u3(JLRc/t0$c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final l3()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LRc/u0;->i3()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v1, v0, :cond_1

    .line 10
    .line 11
    invoke-static {}, LRc/c;->b()LRc/b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1, v0}, LRc/b;->g(Ljava/lang/Thread;)V

    .line 18
    .line 19
    .line 20
    sget-object v1, Lac/T0;->a:Lac/T0;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method
