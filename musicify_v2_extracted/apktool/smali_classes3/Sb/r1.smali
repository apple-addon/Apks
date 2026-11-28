.class public final LSb/r1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/h;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;

.field public final synthetic b:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Lh/k;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic c:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Landroid/content/Intent;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic d:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Landroid/net/Uri;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Landroid/net/Uri;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/lang/String;Ljava/lang/String;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/o;",
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Lh/k;",
            ">;>;",
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Landroid/content/Intent;",
            ">;>;",
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Landroid/net/Uri;",
            ">;>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Landroid/net/Uri;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/r1;->a:Landroidx/fragment/app/o;

    .line 5
    .line 6
    iput-object p2, p0, LSb/r1;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    iput-object p3, p0, LSb/r1;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    iput-object p4, p0, LSb/r1;->d:Lkotlin/jvm/internal/F;

    .line 11
    .line 12
    iput-object p5, p0, LSb/r1;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LSb/r1;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LSb/r1;->g:Loi/l;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onCreate(Landroidx/lifecycle/C;)V
    .locals 7

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Li/c;

    .line 7
    .line 8
    invoke-direct {p1}, Li/a;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v0, LSb/o1;

    .line 12
    .line 13
    iget-object v1, p0, LSb/r1;->a:Landroidx/fragment/app/o;

    .line 14
    .line 15
    iget-object v2, p0, LSb/r1;->e:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v3, p0, LSb/r1;->c:Lkotlin/jvm/internal/F;

    .line 18
    .line 19
    iget-object v4, p0, LSb/r1;->f:Ljava/lang/String;

    .line 20
    .line 21
    invoke-direct {v0, v1, v2, v3, v4}, LSb/o1;-><init>(Landroidx/fragment/app/o;Ljava/lang/String;Lkotlin/jvm/internal/F;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p1, v0}, Landroidx/fragment/app/o;->registerForActivityResult(Li/a;Lh/b;)Lh/c;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "registerForActivityResult(...)"

    .line 29
    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, LSb/r1;->b:Lkotlin/jvm/internal/F;

    .line 34
    .line 35
    iput-object p1, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 36
    .line 37
    new-instance p1, Li/f;

    .line 38
    .line 39
    invoke-direct {p1}, Li/a;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v2, LJ4/Z;

    .line 43
    .line 44
    iget-object v5, p0, LSb/r1;->g:Loi/l;

    .line 45
    .line 46
    const/4 v6, 0x2

    .line 47
    invoke-direct {v2, v5, v6}, LJ4/Z;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p1, v2}, Landroidx/fragment/app/o;->registerForActivityResult(Li/a;Lh/b;)Lh/c;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 58
    .line 59
    new-instance p1, Li/h;

    .line 60
    .line 61
    invoke-direct {p1}, Li/a;-><init>()V

    .line 62
    .line 63
    .line 64
    new-instance v2, LSb/p1;

    .line 65
    .line 66
    invoke-direct {v2, v1, v3, v4}, LSb/p1;-><init>(Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, p1, v2}, Landroidx/fragment/app/o;->registerForActivityResult(Li/a;Lh/b;)Lh/c;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, LSb/r1;->d:Lkotlin/jvm/internal/F;

    .line 77
    .line 78
    iput-object p1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method
