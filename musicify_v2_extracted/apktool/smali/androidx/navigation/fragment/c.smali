.class public final synthetic Landroidx/navigation/fragment/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final synthetic a:Landroidx/navigation/fragment/FragmentNavigator;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/fragment/FragmentNavigator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigation/fragment/c;->a:Landroidx/navigation/fragment/FragmentNavigator;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 5

    .line 1
    sget-object v0, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 2
    .line 3
    if-ne p2, v0, :cond_3

    .line 4
    .line 5
    move-object p2, p1

    .line 6
    check-cast p2, Landroidx/fragment/app/o;

    .line 7
    .line 8
    iget-object p0, p0, Landroidx/navigation/fragment/c;->a:Landroidx/navigation/fragment/FragmentNavigator;

    .line 9
    .line 10
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v0, v0, LO4/U;->f:LQj/l0;

    .line 15
    .line 16
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 17
    .line 18
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Iterable;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x0

    .line 29
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    move-object v3, v2

    .line 40
    check-cast v3, LO4/s;

    .line 41
    .line 42
    iget-object v3, v3, LO4/s;->f:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_0

    .line 53
    .line 54
    move-object v1, v2

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    check-cast v1, LO4/s;

    .line 57
    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    invoke-static {}, Landroidx/navigation/fragment/FragmentNavigator;->n()Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_2

    .line 65
    .line 66
    invoke-virtual {v1}, LO4/s;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    :cond_2
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0, v1}, LO4/U;->b(LO4/s;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method
