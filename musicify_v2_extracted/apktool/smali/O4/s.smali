.class public final LO4/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/C;
.implements Landroidx/lifecycle/g0;
.implements Landroidx/lifecycle/q;
.implements Lk5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/s$a;
    }
.end annotation


# instance fields
.field public final a:LR4/e;

.field public b:LO4/G;

.field public final c:Landroid/os/Bundle;

.field public d:Landroidx/lifecycle/u$b;

.field public final e:LO4/P;

.field public final f:Ljava/lang/String;

.field public final g:Landroid/os/Bundle;

.field public final h:LR4/c;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(LR4/e;LO4/G;Landroid/os/Bundle;Landroidx/lifecycle/u$b;LO4/P;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO4/s;->a:LR4/e;

    .line 5
    .line 6
    iput-object p2, p0, LO4/s;->b:LO4/G;

    .line 7
    .line 8
    iput-object p3, p0, LO4/s;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    iput-object p4, p0, LO4/s;->d:Landroidx/lifecycle/u$b;

    .line 11
    .line 12
    iput-object p5, p0, LO4/s;->e:LO4/P;

    .line 13
    .line 14
    iput-object p6, p0, LO4/s;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LO4/s;->g:Landroid/os/Bundle;

    .line 17
    .line 18
    new-instance p1, LR4/c;

    .line 19
    .line 20
    invoke-direct {p1, p0}, LR4/c;-><init>(LO4/s;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LO4/s;->h:LR4/c;

    .line 24
    .line 25
    new-instance p1, LK/L0;

    .line 26
    .line 27
    const/4 p2, 0x1

    .line 28
    invoke-direct {p1, p0, p2}, LK/L0;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/u$b;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO4/s;->h:LR4/c;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LR4/c;->k:Landroidx/lifecycle/u$b;

    .line 12
    .line 13
    invoke-virtual {p0}, LR4/c;->b()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    instance-of v1, p1, LO4/s;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto/16 :goto_2

    .line 9
    .line 10
    :cond_0
    check-cast p1, LO4/s;

    .line 11
    .line 12
    iget-object v1, p1, LO4/s;->f:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v2, p0, LO4/s;->f:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_5

    .line 21
    .line 22
    iget-object v1, p0, LO4/s;->b:LO4/G;

    .line 23
    .line 24
    iget-object v2, p1, LO4/s;->b:LO4/G;

    .line 25
    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_5

    .line 31
    .line 32
    iget-object v1, p0, LO4/s;->h:LR4/c;

    .line 33
    .line 34
    iget-object v1, v1, LR4/c;->j:Landroidx/lifecycle/D;

    .line 35
    .line 36
    iget-object v2, p1, LO4/s;->h:LR4/c;

    .line 37
    .line 38
    iget-object v2, v2, LR4/c;->j:Landroidx/lifecycle/D;

    .line 39
    .line 40
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_5

    .line 45
    .line 46
    invoke-virtual {p0}, LO4/s;->getSavedStateRegistry()Lk5/c;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {p1}, LO4/s;->getSavedStateRegistry()Lk5/c;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_5

    .line 59
    .line 60
    iget-object p0, p0, LO4/s;->c:Landroid/os/Bundle;

    .line 61
    .line 62
    iget-object p1, p1, LO4/s;->c:Landroid/os/Bundle;

    .line 63
    .line 64
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_4

    .line 69
    .line 70
    if-eqz p0, :cond_5

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    if-eqz v1, :cond_5

    .line 77
    .line 78
    check-cast v1, Ljava/lang/Iterable;

    .line 79
    .line 80
    instance-of v2, v1, Ljava/util/Collection;

    .line 81
    .line 82
    if-eqz v2, :cond_1

    .line 83
    .line 84
    move-object v2, v1

    .line 85
    check-cast v2, Ljava/util/Collection;

    .line 86
    .line 87
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_1

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_1
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_4

    .line 103
    .line 104
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    check-cast v2, Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    if-eqz p1, :cond_3

    .line 115
    .line 116
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    goto :goto_0

    .line 121
    :cond_3
    const/4 v2, 0x0

    .line 122
    :goto_0
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-nez v2, :cond_2

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_4
    :goto_1
    const/4 p0, 0x1

    .line 130
    return p0

    .line 131
    :cond_5
    :goto_2
    return v0
.end method

.method public final getDefaultViewModelCreationExtras()Ls3/a;
    .locals 6

    .line 1
    iget-object v0, p0, LO4/s;->h:LR4/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, Ls3/d;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v2}, Ls3/d;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sget-object v3, Landroidx/lifecycle/U;->a:Landroidx/lifecycle/U$b;

    .line 13
    .line 14
    iget-object v4, v1, Ls3/a;->a:Ljava/util/LinkedHashMap;

    .line 15
    .line 16
    iget-object v5, v0, LR4/c;->a:LO4/s;

    .line 17
    .line 18
    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    sget-object v3, Landroidx/lifecycle/U;->b:Landroidx/lifecycle/U$c;

    .line 22
    .line 23
    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, LR4/c;->a()Landroid/os/Bundle;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    sget-object v3, Landroidx/lifecycle/U;->c:Landroidx/lifecycle/U$d;

    .line 33
    .line 34
    invoke-interface {v4, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object p0, p0, LO4/s;->a:LR4/e;

    .line 38
    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    iget-object p0, p0, LR4/e;->a:Landroid/content/Context;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    instance-of v0, p0, Landroid/app/Application;

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    check-cast p0, Landroid/app/Application;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    move-object p0, v2

    .line 55
    :goto_0
    if-eqz p0, :cond_2

    .line 56
    .line 57
    move-object v2, p0

    .line 58
    :cond_2
    if-eqz v2, :cond_3

    .line 59
    .line 60
    sget-object p0, Landroidx/lifecycle/e0$a;->d:Landroidx/lifecycle/e0$a$a;

    .line 61
    .line 62
    invoke-interface {v4, p0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    :cond_3
    return-object v1
.end method

.method public final getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;
    .locals 0

    .line 1
    iget-object p0, p0, LO4/s;->h:LR4/c;

    .line 2
    .line 3
    iget-object p0, p0, LR4/c;->l:Landroidx/lifecycle/W;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getLifecycle()Landroidx/lifecycle/u;
    .locals 0

    .line 1
    iget-object p0, p0, LO4/s;->h:LR4/c;

    .line 2
    .line 3
    iget-object p0, p0, LR4/c;->j:Landroidx/lifecycle/D;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getSavedStateRegistry()Lk5/c;
    .locals 0

    .line 1
    iget-object p0, p0, LO4/s;->h:LR4/c;

    .line 2
    .line 3
    iget-object p0, p0, LR4/c;->h:Lk5/d;

    .line 4
    .line 5
    iget-object p0, p0, Lk5/d;->b:Lk5/c;

    .line 6
    .line 7
    return-object p0
.end method

.method public final getViewModelStore()Landroidx/lifecycle/f0;
    .locals 2

    .line 1
    iget-object p0, p0, LO4/s;->h:LR4/c;

    .line 2
    .line 3
    iget-boolean v0, p0, LR4/c;->i:Z

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, LR4/c;->j:Landroidx/lifecycle/D;

    .line 8
    .line 9
    iget-object v0, v0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 10
    .line 11
    sget-object v1, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 12
    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, LR4/c;->e:LO4/P;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, LR4/c;->f:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v0, p0}, LO4/P;->getViewModelStore(Ljava/lang/String;)Landroidx/lifecycle/f0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v0, "You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph."

    .line 29
    .line 30
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v0, "You cannot access the NavBackStackEntry\'s ViewModels after the NavBackStackEntry is destroyed."

    .line 37
    .line 38
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v0, "You cannot access the NavBackStackEntry\'s ViewModels until it is added to the NavController\'s back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state)."

    .line 45
    .line 46
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, LO4/s;->f:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, LO4/s;->b:LO4/G;

    .line 10
    .line 11
    invoke-virtual {v1}, LO4/G;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    iget-object v0, p0, LO4/s;->c:Landroid/os/Bundle;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    check-cast v2, Ljava/lang/Iterable;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Ljava/lang/String;

    .line 43
    .line 44
    mul-int/lit8 v1, v1, 0x1f

    .line 45
    .line 46
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    if-eqz v3, :cond_0

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    const/4 v3, 0x0

    .line 58
    :goto_1
    add-int/2addr v1, v3

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    mul-int/lit8 v1, v1, 0x1f

    .line 61
    .line 62
    iget-object v0, p0, LO4/s;->h:LR4/c;

    .line 63
    .line 64
    iget-object v0, v0, LR4/c;->j:Landroidx/lifecycle/D;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    add-int/2addr v0, v1

    .line 71
    mul-int/lit8 v0, v0, 0x1f

    .line 72
    .line 73
    invoke-virtual {p0}, LO4/s;->getSavedStateRegistry()Lk5/c;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    add-int/2addr p0, v0

    .line 82
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LO4/s;->h:LR4/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LR4/c;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
