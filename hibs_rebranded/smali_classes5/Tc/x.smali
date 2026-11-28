.class public final LTc/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTc/d;


# annotations
.annotation build LRc/d1;
.end annotation

.annotation runtime Lac/k;
    level = .enum Lac/m;->a:Lac/m;
    message = "ConflatedBroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LTc/d<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final a:LTc/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTc/e<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 3
    new-instance v0, LTc/e;

    const/4 v1, -0x1

    invoke-direct {v0, v1}, LTc/e;-><init>(I)V

    invoke-direct {p0, v0}, LTc/x;-><init>(LTc/e;)V

    return-void
.end method

.method public constructor <init>(LTc/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTc/e<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LTc/x;->a:LTc/e;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, LTc/x;-><init>()V

    .line 5
    invoke-virtual {p0, p1}, LTc/x;->q(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A(Lyc/l;)V
    .locals 1
    .param p1    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lac/T0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LTc/j;->A(Lyc/l;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public E(Ljava/lang/Throwable;)Z
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LTc/e;->E(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public J()Z
    .locals 1

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LTc/e;->J()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LTc/e;->b(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public synthetic c(Ljava/lang/Throwable;)Z
    .locals 1
    .annotation runtime Lac/k;
        level = .enum Lac/m;->c:Lac/m;
        message = "Binary compatibility only"
    .end annotation

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LTc/j;->c(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final d()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LTc/e;->M1()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e(Ljava/util/concurrent/CancellationException;)V
    .locals 1
    .param p1    # Ljava/util/concurrent/CancellationException;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LTc/j;->e(Ljava/util/concurrent/CancellationException;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LTc/e;->O1()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h()Lcd/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcd/i<",
            "TE;",
            "LTc/G<",
            "TE;>;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LTc/j;->h()Lcd/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o()LTc/F;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LTc/F<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LTc/e;->o()LTc/F;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public offer(Ljava/lang/Object;)Z
    .locals 1
    .annotation runtime Lac/k;
        level = .enum Lac/m;->b:Lac/m;
        message = "Deprecated in the favour of \'trySend\' method"
        replaceWith = .subannotation Lac/c0;
            expression = "trySend(element).isSuccess"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LTc/j;->offer(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LTc/x;->a:LTc/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LTc/e;->q(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
