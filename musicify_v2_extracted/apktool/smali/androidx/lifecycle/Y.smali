.class public final Landroidx/lifecycle/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/Y$a;
    }
.end annotation


# instance fields
.field public final a:Landroidx/lifecycle/D;

.field public final b:Landroid/os/Handler;

.field public c:Landroidx/lifecycle/Y$a;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/F;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/D;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Landroidx/lifecycle/D;-><init>(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/lifecycle/Y;->a:Landroidx/lifecycle/D;

    .line 10
    .line 11
    new-instance p1, Landroid/os/Handler;

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Landroidx/lifecycle/Y;->b:Landroid/os/Handler;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/u$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/Y;->c:Landroidx/lifecycle/Y$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/lifecycle/Y$a;->run()V

    .line 6
    .line 7
    .line 8
    :cond_0
    new-instance v0, Landroidx/lifecycle/Y$a;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/lifecycle/Y;->a:Landroidx/lifecycle/D;

    .line 11
    .line 12
    invoke-direct {v0, v1, p1}, Landroidx/lifecycle/Y$a;-><init>(Landroidx/lifecycle/D;Landroidx/lifecycle/u$a;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Landroidx/lifecycle/Y;->c:Landroidx/lifecycle/Y$a;

    .line 16
    .line 17
    iget-object p0, p0, Landroidx/lifecycle/Y;->b:Landroid/os/Handler;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method
