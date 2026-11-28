.class public final LS0/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY0/f;
.implements LS0/p;


# instance fields
.field public final a:LY0/f;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/Executor;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:LS0/B0$g;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LY0/f;Ljava/util/concurrent/Executor;LS0/B0$g;)V
    .locals 1
    .param p1    # LY0/f;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # LS0/B0$g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "queryCallbackExecutor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "queryCallback"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LS0/l0;->a:LY0/f;

    .line 20
    .line 21
    iput-object p2, p0, LS0/l0;->b:Ljava/util/concurrent/Executor;

    .line 22
    .line 23
    iput-object p3, p0, LS0/l0;->c:LS0/B0$g;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, LS0/l0;->a:LY0/f;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/f;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g()LY0/f;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LS0/l0;->a:LY0/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public g2()LY0/e;
    .locals 4
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LS0/k0;

    .line 2
    .line 3
    invoke-virtual {p0}, LS0/l0;->g()LY0/f;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, LY0/f;->g2()LY0/e;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LS0/l0;->b:Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    iget-object v3, p0, LS0/l0;->c:LS0/B0$g;

    .line 14
    .line 15
    invoke-direct {v0, v1, v2, v3}, LS0/k0;-><init>(LY0/e;Ljava/util/concurrent/Executor;LS0/B0$g;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS0/l0;->a:LY0/f;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/f;->getDatabaseName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public l2()LY0/e;
    .locals 4
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LS0/k0;

    .line 2
    .line 3
    invoke-virtual {p0}, LS0/l0;->g()LY0/f;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, LY0/f;->l2()LY0/e;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LS0/l0;->b:Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    iget-object v3, p0, LS0/l0;->c:LS0/B0$g;

    .line 14
    .line 15
    invoke-direct {v0, v1, v2, v3}, LS0/k0;-><init>(LY0/e;Ljava/util/concurrent/Executor;LS0/B0$g;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 1
    .annotation build Lf/X;
        api = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, LS0/l0;->a:LY0/f;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LY0/f;->setWriteAheadLoggingEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
