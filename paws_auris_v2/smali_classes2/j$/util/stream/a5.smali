.class public abstract Lj$/util/stream/a5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj$/util/stream/d5;


# instance fields
.field public final a:Lj$/util/stream/e5;


# direct methods
.method public constructor <init>(Lj$/util/stream/e5;)V
    .locals 0

    .line 311
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 312
    iput-object p1, p0, Lj$/util/stream/a5;->a:Lj$/util/stream/e5;

    return-void
.end method


# virtual methods
.method public final synthetic accept(D)V
    .locals 0

    invoke-static {}, Lj$/util/stream/p3;->D()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final synthetic accept(I)V
    .locals 0

    invoke-static {}, Lj$/util/stream/p3;->K()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Lj$/util/stream/p3;->J(Lj$/util/stream/d5;Ljava/lang/Object;)V

    return-void
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    invoke-static {p0, p1}, Lj$/com/android/tools/r8/a;->d(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Lj$/util/concurrent/s;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic andThen(Ljava/util/function/LongConsumer;)Ljava/util/function/LongConsumer;
    .locals 0

    invoke-static {p0, p1}, Lj$/com/android/tools/r8/a;->g(Ljava/util/function/LongConsumer;Ljava/util/function/LongConsumer;)Lj$/util/function/f;

    move-result-object p1

    return-object p1
.end method

.method public c(J)V
    .locals 1

    .line 317
    iget-object v0, p0, Lj$/util/stream/a5;->a:Lj$/util/stream/e5;

    invoke-interface {v0, p1, p2}, Lj$/util/stream/e5;->c(J)V

    return-void
.end method

.method public e()Z
    .locals 1

    .line 327
    iget-object v0, p0, Lj$/util/stream/a5;->a:Lj$/util/stream/e5;

    invoke-interface {v0}, Lj$/util/stream/e5;->e()Z

    move-result v0

    return v0
.end method

.method public end()V
    .locals 1

    .line 322
    iget-object v0, p0, Lj$/util/stream/a5;->a:Lj$/util/stream/e5;

    invoke-interface {v0}, Lj$/util/stream/e5;->end()V

    return-void
.end method

.method public final synthetic k(Ljava/lang/Long;)V
    .locals 0

    invoke-static {p0, p1}, Lj$/util/stream/p3;->I(Lj$/util/stream/d5;Ljava/lang/Long;)V

    return-void
.end method
