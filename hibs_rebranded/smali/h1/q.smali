.class public final Lh1/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/common/util/concurrent/ListenableFuture;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/common/util/concurrent/ListenableFuture<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:LRc/M0;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Lt1/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt1/c<",
            "TR;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRc/M0;Lt1/c;)V
    .locals 1
    .param p1    # LRc/M0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lt1/c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/M0;",
            "Lt1/c<",
            "TR;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "job"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "underlying"

    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lh1/q;->a:LRc/M0;

    .line 4
    iput-object p2, p0, Lh1/q;->b:Lt1/c;

    .line 5
    new-instance p2, Lh1/q$a;

    invoke-direct {p2, p0}, Lh1/q$a;-><init>(Lh1/q;)V

    invoke-interface {p1, p2}, LRc/M0;->l1(Lyc/l;)LRc/o0;

    return-void
.end method

.method public synthetic constructor <init>(LRc/M0;Lt1/c;ILzc/w;)V
    .locals 0

    .line 6
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 7
    invoke-static {}, Lt1/c;->u()Lt1/c;

    move-result-object p2

    const-string p3, "create()"

    invoke-static {p2, p3}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2}, Lh1/q;-><init>(LRc/M0;Lt1/c;)V

    return-void
.end method

.method public static final synthetic a(Lh1/q;)Lt1/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lh1/q;->b:Lt1/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lh1/q;->b:Lt1/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lt1/a;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lh1/q;->b:Lt1/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lt1/c;->p(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public cancel(Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh1/q;->b:Lt1/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lt1/a;->cancel(Z)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TR;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lh1/q;->b:Lt1/c;

    invoke-virtual {v0}, Lt1/a;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TR;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lh1/q;->b:Lt1/c;

    invoke-virtual {v0, p1, p2, p3}, Lt1/a;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public isCancelled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh1/q;->b:Lt1/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lt1/a;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isDone()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh1/q;->b:Lt1/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lt1/a;->isDone()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
