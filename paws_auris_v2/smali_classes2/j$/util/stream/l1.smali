.class public final Lj$/util/stream/l1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj$/util/stream/e5;


# instance fields
.field public a:Z

.field public b:Z

.field public final synthetic c:Lj$/util/stream/m1;

.field public final synthetic d:Ljava/util/function/Predicate;


# direct methods
.method public constructor <init>(Lj$/util/stream/m1;Ljava/util/function/Predicate;)V
    .locals 0

    .line 84
    iput-object p1, p0, Lj$/util/stream/l1;->c:Lj$/util/stream/m1;

    iput-object p2, p0, Lj$/util/stream/l1;->d:Ljava/util/function/Predicate;

    .line 256
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 0
    iget-boolean p1, p1, Lj$/util/stream/m1;->b:Z

    xor-int/lit8 p1, p1, 0x1

    .line 257
    iput-boolean p1, p0, Lj$/util/stream/l1;->b:Z

    return-void
.end method


# virtual methods
.method public synthetic accept(D)V
    .locals 0

    .line 0
    invoke-static {}, Lj$/util/stream/p3;->D()V

    const/4 p1, 0x0

    throw p1
.end method

.method public synthetic accept(I)V
    .locals 0

    .line 0
    invoke-static {}, Lj$/util/stream/p3;->K()V

    const/4 p1, 0x0

    throw p1
.end method

.method public synthetic accept(J)V
    .locals 0

    .line 0
    invoke-static {}, Lj$/util/stream/p3;->L()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 90
    iget-boolean v0, p0, Lj$/util/stream/l1;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lj$/util/stream/l1;->d:Ljava/util/function/Predicate;

    invoke-interface {v0, p1}, Ljava/util/function/Predicate;->test(Ljava/lang/Object;)Z

    move-result p1

    .line 0
    iget-object v0, p0, Lj$/util/stream/l1;->c:Lj$/util/stream/m1;

    iget-boolean v1, v0, Lj$/util/stream/m1;->a:Z

    if-ne p1, v1, :cond_0

    const/4 p1, 0x1

    .line 91
    iput-boolean p1, p0, Lj$/util/stream/l1;->a:Z

    .line 0
    iget-boolean p1, v0, Lj$/util/stream/m1;->b:Z

    .line 92
    iput-boolean p1, p0, Lj$/util/stream/l1;->b:Z

    :cond_0
    return-void
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    .line 0
    invoke-static {p0, p1}, Lj$/com/android/tools/r8/a;->d(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Lj$/util/concurrent/s;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic c(J)V
    .locals 0

    .line 0
    return-void
.end method

.method public final e()Z
    .locals 1

    .line 266
    iget-boolean v0, p0, Lj$/util/stream/l1;->a:Z

    return v0
.end method

.method public final synthetic end()V
    .locals 0

    .line 0
    return-void
.end method
