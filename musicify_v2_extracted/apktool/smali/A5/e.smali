.class public final LA5/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final synthetic a:Landroid/os/Handler;

.field public final synthetic b:LA5/d;


# direct methods
.method public constructor <init>(Landroid/os/Handler;LA5/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA5/e;->a:Landroid/os/Handler;

    .line 5
    .line 6
    iput-object p2, p0, LA5/e;->b:LA5/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 1

    .line 1
    sget-object v0, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    iget-object p2, p0, LA5/e;->a:Landroid/os/Handler;

    .line 6
    .line 7
    iget-object v0, p0, LA5/e;->b:LA5/d;

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
