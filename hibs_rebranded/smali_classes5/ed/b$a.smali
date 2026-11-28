.class public final Led/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LRc/p;
.implements LRc/A1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Led/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LRc/p<",
        "Lac/T0;",
        ">;",
        "LRc/A1;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$CancellableContinuationWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1#2:301\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$CancellableContinuationWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1#2:301\n*E\n"
    }
.end annotation


# instance fields
.field public final a:LRc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRc/q<",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/e;
    .end annotation
.end field

.field public final b:Ljava/lang/Object;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .annotation build Lxc/e;
    .end annotation
.end field

.field public final synthetic c:Led/b;


# direct methods
.method public constructor <init>(Led/b;LRc/q;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Led/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LRc/q;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/q<",
            "-",
            "Lac/T0;",
            ">;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Led/b$a;->c:Led/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Led/b$a;->a:LRc/q;

    .line 7
    .line 8
    iput-object p3, p0, Led/b$a;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic B(Ljava/lang/Object;Ljava/lang/Object;Lyc/l;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lac/T0;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Led/b$a;->e(Lac/T0;Ljava/lang/Object;Lyc/l;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public F()V
    .locals 1
    .annotation build LRc/H0;
    .end annotation

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LRc/q;->F()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic K(LRc/N;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lac/T0;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Led/b$a;->b(LRc/N;Lac/T0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public M(Lyc/l;)V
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
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LRc/q;->M(Lyc/l;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public S(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/H0;
    .end annotation

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LRc/q;->S(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a(Lac/T0;Lyc/l;)V
    .locals 2
    .param p1    # Lac/T0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lac/T0;",
            "Lyc/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lac/T0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Led/b;->v()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Led/b$a;->c:Led/b;

    .line 6
    .line 7
    iget-object v1, p0, Led/b$a;->b:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Led/b$a;->a:LRc/q;

    .line 13
    .line 14
    new-instance v0, Led/b$a$a;

    .line 15
    .line 16
    iget-object v1, p0, Led/b$a;->c:Led/b;

    .line 17
    .line 18
    invoke-direct {v0, v1, p0}, Led/b$a$a;-><init>(Led/b;Led/b$a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1, v0}, LRc/q;->n(Ljava/lang/Object;Lyc/l;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public b(LRc/N;Lac/T0;)V
    .locals 1
    .param p1    # LRc/N;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lac/T0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/B0;
    .end annotation

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LRc/q;->K(LRc/N;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Ljava/lang/Throwable;)Z
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LRc/q;->c(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(Lac/T0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lac/T0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build LRc/H0;
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LRc/q;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e(Lac/T0;Ljava/lang/Object;Lyc/l;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lac/T0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lac/T0;",
            "Ljava/lang/Object;",
            "Lyc/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object p3, p0, Led/b$a;->c:Led/b;

    .line 2
    .line 3
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 4
    .line 5
    new-instance v1, Led/b$a$b;

    .line 6
    .line 7
    invoke-direct {v1, p3, p0}, Led/b$a$b;-><init>(Led/b;Led/b$a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1, p2, v1}, LRc/q;->B(Ljava/lang/Object;Ljava/lang/Object;Lyc/l;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-static {}, Led/b;->v()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, Led/b$a;->c:Led/b;

    .line 21
    .line 22
    iget-object v0, p0, Led/b$a;->b:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {p2, p3, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-object p1
.end method

.method public f(LZc/S;I)V
    .locals 1
    .param p1    # LZc/S;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZc/S<",
            "*>;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LRc/q;->f(LZc/S;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getContext()Ljc/g;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LRc/q;->getContext()Ljc/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public isActive()Z
    .locals 1

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LRc/q;->isActive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isCancelled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LRc/q;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LRc/q;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lac/T0;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Led/b$a;->d(Lac/T0;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic n(Ljava/lang/Object;Lyc/l;)V
    .locals 0

    .line 1
    check-cast p1, Lac/T0;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Led/b$a;->a(Lac/T0;Lyc/l;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public r(Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/H0;
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LRc/q;->r(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LRc/q;->resumeWith(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public w(LRc/N;Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # LRc/N;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/B0;
    .end annotation

    .line 1
    iget-object v0, p0, Led/b$a;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LRc/q;->w(LRc/N;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
