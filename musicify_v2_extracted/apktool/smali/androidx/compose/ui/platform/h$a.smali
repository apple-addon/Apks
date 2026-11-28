.class public final Landroidx/compose/ui/platform/h$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/h;->c(Loi/p;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Landroidx/compose/ui/platform/a$b;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/compose/ui/platform/h;

.field public final synthetic b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/h;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/h;",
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
    iput-object p1, p0, Landroidx/compose/ui/platform/h$a;->a:Landroidx/compose/ui/platform/h;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/h$a;->b:Loi/p;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Landroidx/compose/ui/platform/a$b;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/compose/ui/platform/h$a;->a:Landroidx/compose/ui/platform/h;

    .line 4
    .line 5
    iget-boolean v1, v0, Landroidx/compose/ui/platform/h;->c:Z

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    iget-object p1, p1, Landroidx/compose/ui/platform/a$b;->a:Landroidx/lifecycle/C;

    .line 10
    .line 11
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p0, p0, Landroidx/compose/ui/platform/h$a;->b:Loi/p;

    .line 16
    .line 17
    iput-object p0, v0, Landroidx/compose/ui/platform/h;->e:Loi/p;

    .line 18
    .line 19
    iget-object v1, v0, Landroidx/compose/ui/platform/h;->d:Landroidx/lifecycle/u;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    iput-object p1, v0, Landroidx/compose/ui/platform/h;->d:Landroidx/lifecycle/u;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p1}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    sget-object v1, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    new-instance p1, Landroidx/compose/ui/platform/g;

    .line 42
    .line 43
    invoke-direct {p1, v0, p0}, Landroidx/compose/ui/platform/g;-><init>(Landroidx/compose/ui/platform/h;Loi/p;)V

    .line 44
    .line 45
    .line 46
    new-instance p0, LH0/h;

    .line 47
    .line 48
    const v1, 0x4f523a4f

    .line 49
    .line 50
    .line 51
    const/4 v2, 0x1

    .line 52
    invoke-direct {p0, v1, p1, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 53
    .line 54
    .line 55
    iget-object p1, v0, Landroidx/compose/ui/platform/h;->b:Lz0/A;

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Lz0/A;->c(Loi/p;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0
.end method
