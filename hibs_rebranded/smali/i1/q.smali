.class public Li1/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh1/x;


# annotations
.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# instance fields
.field public final c:Landroidx/lifecycle/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/G<",
            "Lh1/x$b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lt1/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt1/c<",
            "Lh1/x$b$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/G;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/lifecycle/G;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Li1/q;->c:Landroidx/lifecycle/G;

    .line 10
    .line 11
    invoke-static {}, Lt1/c;->u()Lt1/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Li1/q;->d:Lt1/c;

    .line 16
    .line 17
    sget-object v0, Lh1/x;->b:Lh1/x$b$b;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Li1/q;->a(Lh1/x$b;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public a(Lh1/x$b;)V
    .locals 1
    .param p1    # Lh1/x$b;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "state"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/q;->c:Landroidx/lifecycle/G;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/lifecycle/G;->o(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lh1/x$b$c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Li1/q;->d:Lt1/c;

    .line 11
    .line 12
    check-cast p1, Lh1/x$b$c;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lt1/c;->p(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    instance-of v0, p1, Lh1/x$b$a;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    check-cast p1, Lh1/x$b$a;

    .line 23
    .line 24
    iget-object v0, p0, Li1/q;->d:Lt1/c;

    .line 25
    .line 26
    invoke-virtual {p1}, Lh1/x$b$a;->a()Ljava/lang/Throwable;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p1}, Lt1/c;->q(Ljava/lang/Throwable;)Z

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    return-void
.end method

.method public getResult()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Lh1/x$b$c;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/q;->d:Lt1/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public getState()Landroidx/lifecycle/LiveData;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Lh1/x$b;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/q;->c:Landroidx/lifecycle/G;

    .line 2
    .line 3
    return-object v0
.end method
