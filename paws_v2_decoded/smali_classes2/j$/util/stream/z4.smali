.class public abstract Lj$/util/stream/z4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj$/util/stream/c5;


# instance fields
.field public final a:Lj$/util/stream/e5;


# direct methods
.method public constructor <init>(Lj$/util/stream/e5;)V
    .locals 0

    .line 279
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 280
    iput-object p1, p0, Lj$/util/stream/z4;->a:Lj$/util/stream/e5;

    return-void
.end method


# virtual methods
.method public final synthetic accept(D)V
    .locals 0

    invoke-static {}, Lj$/util/stream/p3;->D()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final synthetic accept(J)V
    .locals 0

    invoke-static {}, Lj$/util/stream/p3;->L()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Lj$/util/stream/p3;->H(Lj$/util/stream/c5;Ljava/lang/Object;)V

    return-void
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    invoke-static {p0, p1}, Lj$/com/android/tools/r8/a;->d(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Lj$/util/concurrent/s;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic andThen(Ljava/util/function/IntConsumer;)Ljava/util/function/IntConsumer;
    .locals 0

    invoke-static {p0, p1}, Lj$/com/android/tools/r8/a;->f(Ljava/util/function/IntConsumer;Ljava/util/function/IntConsumer;)Lj$/util/function/d;

    move-result-object p1

    return-object p1
.end method

.method public c(J)V
    .locals 1

    .line 285
    iget-object v0, p0, Lj$/util/stream/z4;->a:Lj$/util/stream/e5;

    invoke-interface {v0, p1, p2}, Lj$/util/stream/e5;->c(J)V

    return-void
.end method

.method public final synthetic d(Ljava/lang/Integer;)V
    .locals 0

    invoke-static {p0, p1}, Lj$/util/stream/p3;->G(Lj$/util/stream/c5;Ljava/lang/Integer;)V

    return-void
.end method

.method public e()Z
    .locals 1

    .line 295
    iget-object v0, p0, Lj$/util/stream/z4;->a:Lj$/util/stream/e5;

    invoke-interface {v0}, Lj$/util/stream/e5;->e()Z

    move-result v0

    return v0
.end method

.method public end()V
    .locals 1

    .line 290
    iget-object v0, p0, Lj$/util/stream/z4;->a:Lj$/util/stream/e5;

    invoke-interface {v0}, Lj$/util/stream/e5;->end()V

    return-void
.end method
