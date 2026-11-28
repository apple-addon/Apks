.class public final Landroidx/fragment/app/t$a;
.super Landroidx/fragment/app/y;
.source "MusicApp"

# interfaces
.implements Ll2/b;
.implements Ll2/c;
.implements Lk2/r;
.implements Lk2/s;
.implements Landroidx/lifecycle/g0;
.implements Le/C;
.implements Lh/i;
.implements Lk5/e;
.implements Landroidx/fragment/app/K;
.implements Lx2/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/fragment/app/y<",
        "Landroidx/fragment/app/t;",
        ">;",
        "Ll2/b;",
        "Ll2/c;",
        "Lk2/r;",
        "Lk2/s;",
        "Landroidx/lifecycle/g0;",
        "Le/C;",
        "Lh/i;",
        "Lk5/e;",
        "Landroidx/fragment/app/K;",
        "Lx2/h;"
    }
.end annotation


# instance fields
.field public final synthetic e:Landroidx/fragment/app/t;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Landroidx/fragment/app/y;-><init>(Landroidx/fragment/app/t;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final D(Landroidx/fragment/app/E;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->D(Landroidx/fragment/app/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F(Lw2/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw2/a<",
            "Landroid/content/res/Configuration;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->F(Lw2/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final a(Lw2/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw2/a<",
            "Landroid/content/res/Configuration;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->a(Lw2/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Landroidx/fragment/app/G;Landroidx/fragment/app/o;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(I)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final d(Landroidx/fragment/app/E;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->d(Landroidx/fragment/app/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e()Lh/e;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    iget-object p0, p0, Le/i;->j:Le/i$e;

    .line 4
    .line 5
    return-object p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final g(Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    const-string v0, "  "

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, v1, p1, p2}, Landroidx/fragment/app/t;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final getLifecycle()Landroidx/lifecycle/u;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/fragment/app/t;->X:Landroidx/lifecycle/D;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getSavedStateRegistry()Lk5/c;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    iget-object p0, p0, Le/i;->d:Lk5/d;

    .line 4
    .line 5
    iget-object p0, p0, Lk5/d;->b:Lk5/c;

    .line 6
    .line 7
    return-object p0
.end method

.method public final getViewModelStore()Landroidx/lifecycle/f0;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final h(Landroidx/fragment/app/C;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->h(Landroidx/fragment/app/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final i()Landroidx/fragment/app/t;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j()Landroid/view/LayoutInflater;
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final k(Ljava/lang/String;)Z
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    const-string v1, "android.permission.POST_NOTIFICATIONS"

    .line 8
    .line 9
    invoke-static {v1, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    const/16 v1, 0x20

    .line 18
    .line 19
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 20
    .line 21
    if-lt v0, v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/app/Activity;->shouldShowRequestPermissionRationale(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    :cond_1
    const/16 v1, 0x1f

    .line 29
    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-class v1, Landroid/content/pm/PackageManager;

    .line 41
    .line 42
    const-string v2, "shouldShowRequestPermissionRationale"

    .line 43
    .line 44
    const-class v3, Ljava/lang/String;

    .line 45
    .line 46
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result p0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    goto :goto_0

    .line 69
    :catch_0
    invoke-virtual {p0, p1}, Landroid/app/Activity;->shouldShowRequestPermissionRationale(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    :goto_0
    return p0

    .line 74
    :cond_2
    invoke-virtual {p0, p1}, Landroid/app/Activity;->shouldShowRequestPermissionRationale(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    return p0
.end method

.method public final l()V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m0()Le/y;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Le/i;->m0()Le/y;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final n(Landroidx/fragment/app/G$c;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->n(Landroidx/fragment/app/G$c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final q(Landroidx/fragment/app/D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->q(Landroidx/fragment/app/D;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(Landroidx/fragment/app/D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->s(Landroidx/fragment/app/D;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y(Landroidx/fragment/app/C;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->y(Landroidx/fragment/app/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final z(Landroidx/fragment/app/G$c;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t$a;->e:Landroidx/fragment/app/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le/i;->z(Landroidx/fragment/app/G$c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
