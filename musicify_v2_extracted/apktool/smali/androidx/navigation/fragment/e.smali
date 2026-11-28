.class public final synthetic Landroidx/navigation/fragment/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/fragment/app/K;


# instance fields
.field public final synthetic a:LO4/w$a;

.field public final synthetic b:Landroidx/navigation/fragment/FragmentNavigator;


# direct methods
.method public synthetic constructor <init>(LO4/w$a;Landroidx/navigation/fragment/FragmentNavigator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigation/fragment/e;->a:LO4/w$a;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/navigation/fragment/e;->b:Landroidx/navigation/fragment/FragmentNavigator;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Landroidx/fragment/app/G;Landroidx/fragment/app/o;)V
    .locals 4

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Landroidx/navigation/fragment/e;->a:LO4/w$a;

    .line 7
    .line 8
    iget-object v0, p1, LO4/U;->e:LQj/l0;

    .line 9
    .line 10
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 11
    .line 12
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    move-object v2, v1

    .line 37
    check-cast v2, LO4/s;

    .line 38
    .line 39
    iget-object v2, v2, LO4/s;->f:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 v1, 0x0

    .line 53
    :goto_0
    check-cast v1, LO4/s;

    .line 54
    .line 55
    iget-object p0, p0, Landroidx/navigation/fragment/e;->b:Landroidx/navigation/fragment/FragmentNavigator;

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    invoke-static {}, Landroidx/navigation/fragment/FragmentNavigator;->n()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {p2}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Landroidx/navigation/fragment/FragmentNavigator;->d:Landroidx/fragment/app/G;

    .line 73
    .line 74
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    :cond_2
    if-eqz v1, :cond_3

    .line 78
    .line 79
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v2, LY9/c;

    .line 84
    .line 85
    const/4 v3, 0x1

    .line 86
    invoke-direct {v2, p0, p2, v1, v3}, LY9/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 87
    .line 88
    .line 89
    new-instance v3, Landroidx/navigation/fragment/FragmentNavigator$sam$androidx_lifecycle_Observer$0;

    .line 90
    .line 91
    invoke-direct {v3, v2}, Landroidx/navigation/fragment/FragmentNavigator$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p2, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v2, p0, Landroidx/navigation/fragment/FragmentNavigator;->g:Landroidx/navigation/fragment/c;

    .line 102
    .line 103
    invoke-virtual {v0, v2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, p2, v1, p1}, Landroidx/navigation/fragment/FragmentNavigator;->l(Landroidx/fragment/app/o;LO4/s;LO4/w$a;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    return-void
.end method
