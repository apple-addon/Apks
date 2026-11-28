.class public final Landroidx/fragment/app/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/d0$b;

.field public final synthetic b:Landroidx/fragment/app/i;

.field public final synthetic c:Landroid/view/View;

.field public final synthetic d:Landroidx/fragment/app/i$a;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroidx/fragment/app/i$a;Landroidx/fragment/app/i;Landroidx/fragment/app/d0$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Landroidx/fragment/app/m;->a:Landroidx/fragment/app/d0$b;

    .line 5
    .line 6
    iput-object p3, p0, Landroidx/fragment/app/m;->b:Landroidx/fragment/app/i;

    .line 7
    .line 8
    iput-object p1, p0, Landroidx/fragment/app/m;->c:Landroid/view/View;

    .line 9
    .line 10
    iput-object p2, p0, Landroidx/fragment/app/m;->d:Landroidx/fragment/app/i$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 4

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Landroidx/fragment/app/m;->b:Landroidx/fragment/app/i;

    .line 7
    .line 8
    iget-object v0, p1, Landroidx/fragment/app/d0;->a:Landroid/view/ViewGroup;

    .line 9
    .line 10
    new-instance v1, Landroidx/fragment/app/l;

    .line 11
    .line 12
    iget-object v2, p0, Landroidx/fragment/app/m;->d:Landroidx/fragment/app/i$a;

    .line 13
    .line 14
    iget-object v3, p0, Landroidx/fragment/app/m;->c:Landroid/view/View;

    .line 15
    .line 16
    invoke-direct {v1, p1, v3, v2}, Landroidx/fragment/app/l;-><init>(Landroidx/fragment/app/i;Landroid/view/View;Landroidx/fragment/app/i$a;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x2

    .line 23
    invoke-static {p1}, Landroidx/fragment/app/G;->M(I)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    iget-object p0, p0, Landroidx/fragment/app/m;->a:Landroidx/fragment/app/d0$b;

    .line 30
    .line 31
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 0

    .line 1
    const-string p0, "animation"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x2

    .line 7
    invoke-static {p1}, Landroidx/fragment/app/G;->M(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/fragment/app/m;->a:Landroidx/fragment/app/d0$b;

    .line 14
    .line 15
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
