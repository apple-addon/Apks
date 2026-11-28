.class public final Landroidx/lifecycle/x;
.super Landroidx/lifecycle/v;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final a:Landroidx/lifecycle/u;

.field public final b:Lei/e;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/u;Lei/e;)V
    .locals 1

    .line 1
    const-string v0, "coroutineContext"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/lifecycle/x;->a:Landroidx/lifecycle/u;

    .line 10
    .line 11
    iput-object p2, p0, Landroidx/lifecycle/x;->b:Lei/e;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object p1, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 18
    .line 19
    if-ne p0, p1, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    invoke-static {p2, p0}, LNj/u0;->e(Lei/e;Ljava/util/concurrent/CancellationException;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public final getCoroutineContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/lifecycle/x;->b:Lei/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/lifecycle/x;->a:Landroidx/lifecycle/u;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    sget-object v0, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-gtz p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iget-object p0, p0, Landroidx/lifecycle/x;->b:Lei/e;

    .line 20
    .line 21
    invoke-static {p0, p1}, LNj/u0;->e(Lei/e;Ljava/util/concurrent/CancellationException;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
