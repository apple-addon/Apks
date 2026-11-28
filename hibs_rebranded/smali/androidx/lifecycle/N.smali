.class public Landroidx/lifecycle/N;
.super Landroid/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/N$a;,
        Landroidx/lifecycle/N$b;,
        Landroidx/lifecycle/N$c;
    }
.end annotation

.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->c:Lf/c0$a;
    }
.end annotation


# static fields
.field public static final b:Landroidx/lifecycle/N$b;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final c:Ljava/lang/String; = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field public a:Landroidx/lifecycle/N$a;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/lifecycle/N$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/lifecycle/N$b;-><init>(Lzc/w;)V

    sput-object v0, Landroidx/lifecycle/N;->b:Landroidx/lifecycle/N$b;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Landroid/app/Activity;Landroidx/lifecycle/p$a;)V
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/p$a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/N;->b:Landroidx/lifecycle/N$b;

    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/N$b;->a(Landroid/app/Activity;Landroidx/lifecycle/p$a;)V

    return-void
.end method

.method public static final f(Landroid/app/Activity;)Landroidx/lifecycle/N;
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/h;
        name = "get"
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/N;->b:Landroidx/lifecycle/N$b;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/N$b;->b(Landroid/app/Activity;)Landroidx/lifecycle/N;

    move-result-object p0

    return-object p0
.end method

.method public static final g(Landroid/app/Activity;)V
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/N;->b:Landroidx/lifecycle/N$b;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/N$b;->d(Landroid/app/Activity;)V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/p$a;)V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Landroidx/lifecycle/N;->b:Landroidx/lifecycle/N$b;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "activity"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1, p1}, Landroidx/lifecycle/N$b;->a(Landroid/app/Activity;Landroidx/lifecycle/p$a;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final c(Landroidx/lifecycle/N$a;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Landroidx/lifecycle/N$a;->onCreate()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public final d(Landroidx/lifecycle/N$a;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Landroidx/lifecycle/N$a;->onResume()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public final e(Landroidx/lifecycle/N$a;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Landroidx/lifecycle/N$a;->onStart()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public final h(Landroidx/lifecycle/N$a;)V
    .locals 0
    .param p1    # Landroidx/lifecycle/N$a;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/N;->a:Landroidx/lifecycle/N$a;

    .line 2
    .line 3
    return-void
.end method

.method public onActivityCreated(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/app/Fragment;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Landroidx/lifecycle/N;->a:Landroidx/lifecycle/N$a;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroidx/lifecycle/N;->c(Landroidx/lifecycle/N$a;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Landroidx/lifecycle/p$a;->ON_CREATE:Landroidx/lifecycle/p$a;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/p$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Fragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroidx/lifecycle/p$a;->ON_DESTROY:Landroidx/lifecycle/p$a;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/p$a;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/lifecycle/N;->a:Landroidx/lifecycle/N$a;

    .line 11
    .line 12
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroidx/lifecycle/p$a;->ON_PAUSE:Landroidx/lifecycle/p$a;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/p$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/lifecycle/N;->a:Landroidx/lifecycle/N$a;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/lifecycle/N;->d(Landroidx/lifecycle/N$a;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Landroidx/lifecycle/p$a;->ON_RESUME:Landroidx/lifecycle/p$a;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/p$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/lifecycle/N;->a:Landroidx/lifecycle/N$a;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/lifecycle/N;->e(Landroidx/lifecycle/N$a;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Landroidx/lifecycle/p$a;->ON_START:Landroidx/lifecycle/p$a;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/p$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroidx/lifecycle/p$a;->ON_STOP:Landroidx/lifecycle/p$a;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/p$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
