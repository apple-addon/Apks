.class public Lic/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/e0$c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/apple/android/music/common/BaseViewModel;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/e0$c;"
    }
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/common/ActivityViewModel;

.field public final b:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

.field public final c:Lcom/apple/android/music/common/ActivityViewModel;

.field public final d:Lcom/apple/android/music/library2/LibraryViewModel;

.field public final e:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "owner"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    move-result-object v0

    .line 4
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v1

    .line 5
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object v2

    .line 6
    const-string v3, "factory"

    .line 7
    invoke-static {v1, v3, v0, v1, v2}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    move-result-object v0

    .line 8
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    move-result-object v1

    .line 9
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v2

    .line 10
    const-string v4, "Local and anonymous classes can not be ViewModels"

    if-eqz v2, :cond_2

    .line 11
    const-string v5, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 12
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 14
    iput-object v0, p0, Lic/a;->c:Lcom/apple/android/music/common/ActivityViewModel;

    .line 15
    iput-object v0, p0, Lic/a;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 16
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    move-result-object v0

    .line 17
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v1

    .line 18
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object v2

    .line 19
    invoke-static {v1, v3, v0, v1, v2}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    move-result-object v0

    .line 20
    const-class v1, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    move-result-object v1

    .line 21
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 22
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 23
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 25
    iput-object v0, p0, Lic/a;->b:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 26
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    move-result-object v0

    .line 27
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v1

    .line 28
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object p1

    .line 29
    invoke-static {v1, v3, v0, v1, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    move-result-object p1

    .line 30
    const-class v0, Lcom/apple/android/music/library2/LibraryViewModel;

    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    move-result-object v0

    .line 31
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 32
    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 33
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    move-result-object p1

    .line 34
    check-cast p1, Lcom/apple/android/music/library2/LibraryViewModel;

    iput-object p1, p0, Lic/a;->d:Lcom/apple/android/music/library2/LibraryViewModel;

    return-void

    .line 35
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 36
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 37
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public constructor <init>(Landroidx/fragment/app/t;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 0

    .line 38
    invoke-direct {p0, p1}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 39
    iput-object p2, p0, Lic/a;->e:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;)Landroidx/lifecycle/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/b0;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lic/a;->c:Lcom/apple/android/music/common/ActivityViewModel;

    .line 2
    .line 3
    iget-object v1, p0, Lic/a;->d:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 4
    .line 5
    iget-object v2, p0, Lic/a;->b:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 6
    .line 7
    iget-object v3, p0, Lic/a;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 8
    .line 9
    iget-object p0, p0, Lic/a;->e:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 10
    .line 11
    const-class v4, Lcom/apple/android/music/viewmodel/c;

    .line 12
    .line 13
    const-class v5, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 14
    .line 15
    const-class v6, Lcom/apple/android/music/viewmodel/a;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    :try_start_0
    const-class v7, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 20
    .line 21
    filled-new-array {v6, v6, v5, v4, v7}, [Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    invoke-virtual {p1, v7}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    filled-new-array {v3, v2, v1, v0, p0}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {v7, p0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Landroidx/lifecycle/b0;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    return-object p0

    .line 40
    :catch_0
    move-exception p0

    .line 41
    goto :goto_0

    .line 42
    :catch_1
    :cond_0
    :try_start_1
    filled-new-array {v6, v6, v5, v4}, [Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p1, p0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    filled-new-array {v3, v2, v1, v0}, [Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Landroidx/lifecycle/b0;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 59
    .line 60
    return-object p0

    .line 61
    :goto_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 62
    .line 63
    const-string v1, "Cannot create an instance of "

    .line 64
    .line 65
    invoke-static {p1, v1}, LHd/a;->c(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {v0, p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    throw v0
.end method
