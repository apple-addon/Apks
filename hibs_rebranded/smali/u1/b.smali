.class public final synthetic Lu1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lu1/c;Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "_this",
            "runnable"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lu1/c;->c()Lu1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static b(Lu1/c;)LRc/N;
    .locals 0
    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-interface {p0}, Lu1/c;->c()Lu1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LRc/A0;->c(Ljava/util/concurrent/Executor;)LRc/N;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
