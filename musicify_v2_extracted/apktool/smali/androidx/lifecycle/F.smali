.class public Landroidx/lifecycle/F;
.super Landroid/app/Service;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/C;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/lifecycle/F;",
        "Landroid/app/Service;",
        "Landroidx/lifecycle/C;",
        "<init>",
        "()V",
        "lifecycle-service"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Landroidx/lifecycle/Y;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/Y;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Landroidx/lifecycle/Y;-><init>(Landroidx/lifecycle/F;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/lifecycle/F;->a:Landroidx/lifecycle/Y;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getLifecycle()Landroidx/lifecycle/u;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/lifecycle/F;->a:Landroidx/lifecycle/Y;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/lifecycle/Y;->a:Landroidx/lifecycle/D;

    .line 4
    .line 5
    return-object p0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    .line 1
    const-string v0, "intent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Landroidx/lifecycle/F;->a:Landroidx/lifecycle/Y;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object p1, Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/lifecycle/Y;->a(Landroidx/lifecycle/u$a;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public onCreate()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/F;->a:Landroidx/lifecycle/Y;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/u$a;->ON_CREATE:Landroidx/lifecycle/u$a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/Y;->a(Landroidx/lifecycle/u$a;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/F;->a:Landroidx/lifecycle/Y;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/u$a;->ON_STOP:Landroidx/lifecycle/u$a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/Y;->a(Landroidx/lifecycle/u$a;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroidx/lifecycle/Y;->a(Landroidx/lifecycle/u$a;)V

    .line 14
    .line 15
    .line 16
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onStart(Landroid/content/Intent;I)V
    .locals 2
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/F;->a:Landroidx/lifecycle/Y;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/Y;->a(Landroidx/lifecycle/u$a;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2}, Landroid/app/Service;->onStart(Landroid/content/Intent;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
