.class public final LM9/l;
.super LO4/S;
.source "MusicApp"


# annotations
.annotation runtime LO4/S$b;
    value = "dialog"
.end annotation

.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LO4/S<",
        "Landroidx/navigation/fragment/b$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LM9/l;",
        "LO4/S;",
        "Landroidx/navigation/fragment/b$a;",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic h:I


# instance fields
.field public final c:Lcom/apple/android/music/common/MainContentActivity;

.field public final d:Landroidx/fragment/app/G;

.field public final e:Ljava/util/LinkedHashSet;

.field public final f:LM9/k;

.field public final g:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainContentActivity;Landroidx/fragment/app/G;)V
    .locals 1

    .line 1
    const-string v0, "fragmentManager"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LO4/S;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LM9/l;->c:Lcom/apple/android/music/common/MainContentActivity;

    .line 10
    .line 11
    iput-object p2, p0, LM9/l;->d:Landroidx/fragment/app/G;

    .line 12
    .line 13
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LM9/l;->e:Ljava/util/LinkedHashSet;

    .line 19
    .line 20
    new-instance p1, LM9/k;

    .line 21
    .line 22
    invoke-direct {p1, p0}, LM9/k;-><init>(LM9/l;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LM9/l;->f:LM9/k;

    .line 26
    .line 27
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, LM9/l;->g:Ljava/util/LinkedHashMap;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a()LO4/G;
    .locals 1

    .line 1
    new-instance v0, Landroidx/navigation/fragment/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO4/G;-><init>(LO4/S;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final d(Ljava/util/List;LO4/L;LO4/S$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LO4/s;",
            ">;",
            "LO4/L;",
            "LO4/S$a;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p2, p0, LM9/l;->d:Landroidx/fragment/app/G;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroidx/fragment/app/G;->Q()Z

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    if-eqz p3, :cond_2

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    check-cast p3, LO4/s;

    .line 25
    .line 26
    invoke-virtual {p0, p3}, LM9/l;->k(LO4/s;)Landroidx/fragment/app/DialogFragment;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p3, LO4/s;->f:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, p2, v1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v0, v0, LO4/U;->e:LQj/l0;

    .line 40
    .line 41
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 42
    .line 43
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Ljava/util/List;

    .line 48
    .line 49
    invoke-static {v0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, LO4/s;

    .line 54
    .line 55
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iget-object v1, v1, LO4/U;->f:LQj/l0;

    .line 60
    .line 61
    iget-object v1, v1, LQj/l0;->a:LQj/j0;

    .line 62
    .line 63
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Ljava/lang/Iterable;

    .line 68
    .line 69
    invoke-static {v1, v0}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2, p3}, LO4/U;->i(LO4/s;)V

    .line 78
    .line 79
    .line 80
    if-eqz v0, :cond_1

    .line 81
    .line 82
    if-nez v1, :cond_1

    .line 83
    .line 84
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    invoke-virtual {p3, v0}, LO4/U;->b(LO4/s;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    :goto_1
    return-void
.end method

.method public final e(LO4/w$a;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, LO4/S;->e(LO4/w$a;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, LO4/U;->e:LQj/l0;

    .line 5
    .line 6
    iget-object p1, p1, LQj/l0;->a:LQj/j0;

    .line 7
    .line 8
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, LM9/l;->d:Landroidx/fragment/app/G;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LO4/s;

    .line 31
    .line 32
    iget-object v2, v0, LO4/s;->f:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroidx/fragment/app/DialogFragment;

    .line 39
    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    iget-object v0, p0, LM9/l;->f:LM9/k;

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object v1, p0, LM9/l;->e:Ljava/util/LinkedHashSet;

    .line 55
    .line 56
    iget-object v0, v0, LO4/s;->f:Ljava/lang/String;

    .line 57
    .line 58
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    new-instance p1, LM9/j;

    .line 63
    .line 64
    invoke-direct {p1, p0}, LM9/j;-><init>(LM9/l;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, v1, Landroidx/fragment/app/G;->o:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final f(LO4/s;)V
    .locals 5

    .line 1
    iget-object v0, p0, LM9/l;->d:Landroidx/fragment/app/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, p0, LM9/l;->g:Ljava/util/LinkedHashMap;

    .line 11
    .line 12
    iget-object v2, p1, LO4/s;->f:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroidx/fragment/app/DialogFragment;

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    instance-of v3, v1, Landroidx/fragment/app/DialogFragment;

    .line 27
    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    check-cast v1, Landroidx/fragment/app/DialogFragment;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x0

    .line 34
    :cond_2
    :goto_0
    if-eqz v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iget-object v4, p0, LM9/l;->f:LM9/k;

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v1}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    invoke-virtual {p0, p1}, LM9/l;->k(LO4/s;)Landroidx/fragment/app/DialogFragment;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1, v0, v2}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0, p1}, LO4/U;->d(LO4/s;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final i(LO4/s;Z)V
    .locals 4

    .line 1
    iget-object v0, p0, LM9/l;->d:Landroidx/fragment/app/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v1, v1, LO4/U;->e:LQj/l0;

    .line 15
    .line 16
    iget-object v1, v1, LQj/l0;->a:LQj/j0;

    .line 17
    .line 18
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-interface {v1, v2, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Ljava/lang/Iterable;

    .line 37
    .line 38
    invoke-static {v1}, Lbi/v;->x0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, LO4/s;

    .line 57
    .line 58
    iget-object v3, v3, LO4/s;->f:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    if-eqz v3, :cond_1

    .line 65
    .line 66
    check-cast v3, Landroidx/fragment/app/DialogFragment;

    .line 67
    .line 68
    invoke-static {v3}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    invoke-virtual {p0, v2, p1, p2}, LM9/l;->l(ILO4/s;Z)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final k(LO4/s;)Landroidx/fragment/app/DialogFragment;
    .locals 5

    .line 1
    iget-object v0, p1, LO4/s;->b:LO4/G;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Landroidx/navigation/fragment/b$a;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/navigation/fragment/b$a;->u()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/16 v3, 0x2e

    .line 20
    .line 21
    iget-object v4, p0, LM9/l;->c:Lcom/apple/android/music/common/MainContentActivity;

    .line 22
    .line 23
    if-ne v2, v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v2, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :cond_0
    iget-object v2, p0, LM9/l;->d:Landroidx/fragment/app/G;

    .line 34
    .line 35
    invoke-virtual {v2}, Landroidx/fragment/app/G;->K()Landroidx/fragment/app/x;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v4}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v1}, Landroidx/fragment/app/x;->a(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "instantiate(...)"

    .line 47
    .line 48
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const-class v3, Landroidx/fragment/app/DialogFragment;

    .line 56
    .line 57
    invoke-virtual {v3, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_1

    .line 62
    .line 63
    check-cast v1, Landroidx/fragment/app/DialogFragment;

    .line 64
    .line 65
    iget-object v0, p1, LO4/s;->h:LR4/c;

    .line 66
    .line 67
    invoke-virtual {v0}, LR4/c;->a()Landroid/os/Bundle;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v1, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v2, p0, LM9/l;->f:LM9/k;

    .line 79
    .line 80
    invoke-virtual {v0, v2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, LM9/l;->g:Ljava/util/LinkedHashMap;

    .line 84
    .line 85
    iget-object p1, p1, LO4/s;->f:Ljava/lang/String;

    .line 86
    .line 87
    invoke-interface {p0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    return-object v1

    .line 91
    :cond_1
    invoke-virtual {v0}, Landroidx/navigation/fragment/b$a;->u()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    const-string p1, "Dialog destination "

    .line 96
    .line 97
    const-string v0, " is not an instance of DialogFragment"

    .line 98
    .line 99
    invoke-static {p1, p0, v0}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 104
    .line 105
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p1
.end method

.method public final l(ILO4/s;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LO4/U;->e:LQj/l0;

    .line 6
    .line 7
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 8
    .line 9
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/List;

    .line 14
    .line 15
    add-int/lit8 p1, p1, -0x1

    .line 16
    .line 17
    invoke-static {p1, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LO4/s;

    .line 22
    .line 23
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v0, v0, LO4/U;->f:LQj/l0;

    .line 28
    .line 29
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 30
    .line 31
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/lang/Iterable;

    .line 36
    .line 37
    invoke-static {v0, p1}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1, p2, p3}, LO4/U;->f(LO4/s;Z)V

    .line 46
    .line 47
    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    if-nez v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0, p1}, LO4/U;->b(LO4/s;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void
.end method
