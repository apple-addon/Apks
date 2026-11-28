.class public final Lk/h$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final a:Lo/b$a;

.field public final synthetic b:Lk/h;


# direct methods
.method public constructor <init>(Lk/h;Lo/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk/h$d;->b:Lk/h;

    .line 5
    .line 6
    iput-object p2, p0, Lk/h$d;->a:Lo/b$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final G(Lo/b;Landroidx/appcompat/view/menu/f;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lk/h$d;->a:Lo/b$a;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lo/b$a;->G(Lo/b;Landroidx/appcompat/view/menu/f;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final M(Lo/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lk/h$d;->a:Lo/b$a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lo/b$a;->M(Lo/b;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lk/h$d;->b:Lk/h;

    .line 7
    .line 8
    iget-object v0, p1, Lk/h;->Y:Landroid/widget/PopupWindow;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p1, Lk/h;->x:Landroid/view/Window;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p1, Lk/h;->Z:Lk/k;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p1, Lk/h;->X:Landroidx/appcompat/widget/ActionBarContextView;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    iget-object v0, p1, Lk/h;->a0:Lx2/Q;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lx2/Q;->b()V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v0, p1, Lk/h;->X:Landroidx/appcompat/widget/ActionBarContextView;

    .line 35
    .line 36
    invoke-static {v0}, Lx2/E;->b(Landroid/view/View;)Lx2/Q;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Lx2/Q;->a(F)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p1, Lk/h;->a0:Lx2/Q;

    .line 45
    .line 46
    new-instance v1, Lk/h$d$a;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lk/h$d$a;-><init>(Lk/h$d;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lx2/Q;->d(Lx2/S;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    iget-object p0, p1, Lk/h;->H:Ljava/lang/Object;

    .line 55
    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    iget-object v0, p1, Lk/h;->W:Lo/b;

    .line 59
    .line 60
    invoke-interface {p0, v0}, Lk/e;->p(Lo/b;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    const/4 p0, 0x0

    .line 64
    iput-object p0, p1, Lk/h;->W:Lo/b;

    .line 65
    .line 66
    iget-object p0, p1, Lk/h;->d0:Landroid/view/ViewGroup;

    .line 67
    .line 68
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 69
    .line 70
    invoke-static {p0}, Lx2/E$c;->b(Landroid/view/View;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Lk/h;->O()V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final x(Lo/b;Landroidx/appcompat/view/menu/f;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lk/h$d;->b:Lk/h;

    .line 2
    .line 3
    iget-object v0, v0, Lk/h;->d0:Landroid/view/ViewGroup;

    .line 4
    .line 5
    sget-object v1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 6
    .line 7
    invoke-static {v0}, Lx2/E$c;->b(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lk/h$d;->a:Lo/b$a;

    .line 11
    .line 12
    invoke-interface {p0, p1, p2}, Lo/b$a;->x(Lo/b;Landroidx/appcompat/view/menu/f;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public final z0(Lo/b;Landroid/view/MenuItem;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lk/h$d;->a:Lo/b$a;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lo/b$a;->z0(Lo/b;Landroid/view/MenuItem;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
