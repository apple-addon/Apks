.class public Ls1/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# instance fields
.field public final a:Li1/T;

.field public final b:Li1/q;


# direct methods
.method public constructor <init>(Li1/T;)V
    .locals 0
    .param p1    # Li1/T;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workManagerImpl"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls1/x;->a:Li1/T;

    .line 5
    .line 6
    new-instance p1, Li1/q;

    .line 7
    .line 8
    invoke-direct {p1}, Li1/q;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Ls1/x;->b:Li1/q;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public a()Lh1/x;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Ls1/x;->b:Li1/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Ls1/x;->a:Li1/T;

    .line 2
    .line 3
    invoke-virtual {v0}, Li1/T;->S()Landroidx/work/impl/WorkDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lr1/x;->b()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Ls1/x;->b:Li1/q;

    .line 15
    .line 16
    sget-object v1, Lh1/x;->a:Lh1/x$b$c;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Li1/q;->a(Lh1/x$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    iget-object v1, p0, Ls1/x;->b:Li1/q;

    .line 24
    .line 25
    new-instance v2, Lh1/x$b$a;

    .line 26
    .line 27
    invoke-direct {v2, v0}, Lh1/x$b$a;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Li1/q;->a(Lh1/x$b;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method
