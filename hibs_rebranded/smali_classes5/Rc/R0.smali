.class public final synthetic LRc/R0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LRc/p;Ljava/util/concurrent/Future;)V
    .locals 1
    .param p0    # LRc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljava/util/concurrent/Future;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/p<",
            "*>;",
            "Ljava/util/concurrent/Future<",
            "*>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LRc/l;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LRc/l;-><init>(Ljava/util/concurrent/Future;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LRc/p;->M(Lyc/l;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final b(LRc/M0;Ljava/util/concurrent/Future;)LRc/o0;
    .locals 1
    .param p0    # LRc/M0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljava/util/concurrent/Future;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/H0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/M0;",
            "Ljava/util/concurrent/Future<",
            "*>;)",
            "LRc/o0;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LRc/m;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LRc/m;-><init>(Ljava/util/concurrent/Future;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LRc/M0;->l1(Lyc/l;)LRc/o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
