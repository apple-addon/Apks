.class public final Lׅ/yk1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/wj0;
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final A:Lׅ/xk1;

.field public final B:Ljava/lang/String;

.field public X:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lׅ/xk1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/yk1;->B:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/yk1;->A:Lׅ/xk1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B(Lׅ/dl1;Lׅ/tj0;)V
    .locals 1

    .line 1
    const-string v0, "registry"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "lifecycle"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p0, Lׅ/yk1;->X:Z

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lׅ/yk1;->X:Z

    .line 17
    .line 18
    invoke-virtual {p2, p0}, Lׅ/tj0;->В(Lׅ/yj0;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lׅ/yk1;->A:Lׅ/xk1;

    .line 22
    .line 23
    iget-object p2, p2, Lׅ/xk1;->В:Lׅ/mm;

    .line 24
    .line 25
    iget-object p2, p2, Lׅ/mm;->y:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p2, Lׅ/an;

    .line 28
    .line 29
    iget-object v0, p0, Lׅ/yk1;->B:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Lׅ/dl1;->А(Ljava/lang/String;Lׅ/cl1;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string p2, "Already attached to lifecycleOwner"

    .line 38
    .line 39
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1
.end method

.method public final close()V
    .locals 0

    .line 1
    return-void
.end method

.method public final В(Lׅ/zj0;Lׅ/rj0;)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/rj0;->ON_DESTROY:Lׅ/rj0;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    iput-boolean p2, p0, Lׅ/yk1;->X:Z

    .line 7
    .line 8
    invoke-interface {p1}, Lׅ/zj0;->getLifecycle()Lׅ/tj0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, p0}, Lׅ/tj0;->B(Lׅ/yj0;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
