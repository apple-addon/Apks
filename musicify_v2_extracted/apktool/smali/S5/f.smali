.class public abstract LS5/f;
.super LS5/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LS5/i<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final f:LS5/e;


# direct methods
.method public constructor <init>(Landroid/content/Context;LV5/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LS5/i;-><init>(Landroid/content/Context;LV5/c;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LS5/e;

    .line 5
    .line 6
    invoke-direct {p1, p0}, LS5/e;-><init>(LS5/f;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LS5/f;->f:LS5/e;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 2

    .line 1
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, LS5/g;->a:I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LS5/f;->e()Landroid/content/IntentFilter;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LS5/i;->b:Landroid/content/Context;

    .line 15
    .line 16
    iget-object p0, p0, LS5/f;->f:LS5/e;

    .line 17
    .line 18
    invoke-virtual {v1, p0, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, LS5/g;->a:I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LS5/f;->f:LS5/e;

    .line 11
    .line 12
    iget-object p0, p0, LS5/i;->b:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public abstract e()Landroid/content/IntentFilter;
.end method

.method public abstract f(Landroid/content/Intent;)V
.end method
