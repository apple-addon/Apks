.class public final Landroidx/compose/ui/platform/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/w;
.implements Landroidx/lifecycle/A;


# instance fields
.field public final a:Landroidx/compose/ui/platform/a;

.field public final b:Lz0/A;

.field public c:Z

.field public d:Landroidx/lifecycle/u;

.field public e:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a;Lz0/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/h;->a:Landroidx/compose/ui/platform/a;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/compose/ui/platform/h;->b:Lz0/A;

    .line 7
    .line 8
    sget-object p1, Lp1/n0;->a:LH0/h;

    .line 9
    .line 10
    iput-object p1, p0, Landroidx/compose/ui/platform/h;->e:Loi/p;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(Loi/p;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/compose/ui/platform/h$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/platform/h$a;-><init>(Landroidx/compose/ui/platform/h;Loi/p;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Landroidx/compose/ui/platform/h;->a:Landroidx/compose/ui/platform/a;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/a;->setOnViewTreeOwnersAvailable(Loi/l;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final dispose()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/h;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/platform/h;->c:Z

    .line 7
    .line 8
    iget-object v0, p0, Landroidx/compose/ui/platform/h;->a:Landroidx/compose/ui/platform/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/a;->getView()Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f0a0b87

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Landroidx/compose/ui/platform/h;->d:Landroidx/lifecycle/u;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p0, p0, Landroidx/compose/ui/platform/h;->b:Lz0/A;

    .line 29
    .line 30
    invoke-virtual {p0}, Lz0/A;->dispose()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 0

    .line 1
    sget-object p1, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/platform/h;->dispose()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    sget-object p1, Landroidx/lifecycle/u$a;->ON_CREATE:Landroidx/lifecycle/u$a;

    .line 10
    .line 11
    if-ne p2, p1, :cond_1

    .line 12
    .line 13
    iget-boolean p1, p0, Landroidx/compose/ui/platform/h;->c:Z

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Landroidx/compose/ui/platform/h;->e:Loi/p;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/h;->c(Loi/p;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method
