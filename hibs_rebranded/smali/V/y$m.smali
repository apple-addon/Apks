.class public LV/y$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/LocationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "m"
.end annotation


# instance fields
.field public volatile a:LV/y$l;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(LV/y$l;Ljava/util/concurrent/Executor;)V
    .locals 0
    .param p1    # LV/y$l;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/y$m;->a:LV/y$l;

    .line 5
    .line 6
    iput-object p2, p0, LV/y$m;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(LV/y$m;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV/y$m;->l(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LV/y$m;Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LV/y$m;->m(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LV/y$m;Landroid/location/Location;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV/y$m;->i(Landroid/location/Location;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LV/y$m;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV/y$m;->j(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LV/y$m;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV/y$m;->k(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LV/y$m;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV/y$m;->h(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public g()LV/y$l;
    .locals 1

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    invoke-static {v0}, Lh0/s;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LV/y$l;

    .line 8
    .line 9
    return-object v0
.end method

.method public final synthetic h(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, LV/y$l;->b:LV/s;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LV/s;->onFlushComplete(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic i(Landroid/location/Location;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, LV/y$l;->b:LV/s;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Landroid/location/LocationListener;->onLocationChanged(Landroid/location/Location;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic j(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, LV/y$l;->b:LV/s;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LV/s;->onLocationChanged(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic k(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, LV/y$l;->b:LV/s;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LV/s;->onProviderDisabled(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic l(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, LV/y$l;->b:LV/s;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LV/s;->onProviderEnabled(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic m(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, LV/y$l;->b:LV/s;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, LV/s;->onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public n()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 3
    .line 4
    return-void
.end method

.method public onFlushComplete(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LV/y$m;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, LV/O;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LV/O;-><init>(LV/y$m;I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onLocationChanged(Landroid/location/Location;)V
    .locals 2
    .param p1    # Landroid/location/Location;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, LV/y$m;->b:Ljava/util/concurrent/Executor;

    new-instance v1, LV/N;

    invoke-direct {v1, p0, p1}, LV/N;-><init>(LV/y$m;Landroid/location/Location;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onLocationChanged(Ljava/util/List;)V
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/location/Location;",
            ">;)V"
        }
    .end annotation

    .line 3
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    if-nez v0, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LV/y$m;->b:Ljava/util/concurrent/Executor;

    new-instance v1, LV/M;

    invoke-direct {v1, p0, p1}, LV/M;-><init>(LV/y$m;Ljava/util/List;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onProviderDisabled(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LV/y$m;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, LV/L;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LV/L;-><init>(LV/y$m;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onProviderEnabled(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LV/y$m;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, LV/K;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LV/K;-><init>(LV/y$m;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, LV/y$m;->a:LV/y$l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LV/y$m;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, LV/P;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1, p2, p3}, LV/P;-><init>(LV/y$m;Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
