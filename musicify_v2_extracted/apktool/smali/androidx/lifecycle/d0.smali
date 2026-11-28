.class public final Landroidx/lifecycle/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lai/k;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<VM:",
        "Landroidx/lifecycle/b0;",
        ">",
        "Ljava/lang/Object;",
        "Lai/k<",
        "TVM;>;"
    }
.end annotation


# instance fields
.field public final a:Lvi/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lvi/d<",
            "TVM;>;"
        }
    .end annotation
.end field

.field public final b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Landroidx/lifecycle/f0;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Landroidx/lifecycle/e0$c;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ls3/a;",
            ">;"
        }
    .end annotation
.end field

.field public e:Landroidx/lifecycle/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TVM;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvi/d<",
            "TVM;>;",
            "Loi/a<",
            "+",
            "Landroidx/lifecycle/f0;",
            ">;",
            "Loi/a<",
            "+",
            "Landroidx/lifecycle/e0$c;",
            ">;",
            "Loi/a<",
            "+",
            "Ls3/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "viewModelClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/lifecycle/d0;->a:Lvi/d;

    .line 10
    .line 11
    iput-object p2, p0, Landroidx/lifecycle/d0;->b:Loi/a;

    .line 12
    .line 13
    iput-object p3, p0, Landroidx/lifecycle/d0;->c:Loi/a;

    .line 14
    .line 15
    iput-object p4, p0, Landroidx/lifecycle/d0;->d:Loi/a;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/d0;->e:Landroidx/lifecycle/b0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/lifecycle/d0;->b:Loi/a;

    .line 6
    .line 7
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/lifecycle/f0;

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/lifecycle/d0;->c:Loi/a;

    .line 14
    .line 15
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/lifecycle/e0$c;

    .line 20
    .line 21
    iget-object v2, p0, Landroidx/lifecycle/d0;->d:Loi/a;

    .line 22
    .line 23
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ls3/a;

    .line 28
    .line 29
    const-string v3, "store"

    .line 30
    .line 31
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v3, "factory"

    .line 35
    .line 36
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v3, "extras"

    .line 40
    .line 41
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Landroidx/lifecycle/e0;

    .line 45
    .line 46
    invoke-direct {v3, v0, v1, v2}, Landroidx/lifecycle/e0;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Landroidx/lifecycle/d0;->a:Lvi/d;

    .line 50
    .line 51
    invoke-virtual {v3, v0}, Landroidx/lifecycle/e0;->b(Lvi/d;)Landroidx/lifecycle/b0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Landroidx/lifecycle/d0;->e:Landroidx/lifecycle/b0;

    .line 56
    .line 57
    :cond_0
    return-object v0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/lifecycle/d0;->e:Landroidx/lifecycle/b0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method
