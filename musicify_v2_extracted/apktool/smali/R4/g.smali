.class public final synthetic LR4/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final synthetic a:LR4/m;


# direct methods
.method public synthetic constructor <init>(LR4/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR4/g;->a:LR4/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroidx/lifecycle/u$a;->a()Landroidx/lifecycle/u$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, LR4/g;->a:LR4/m;

    .line 6
    .line 7
    iput-object p1, p0, LR4/m;->q:Landroidx/lifecycle/u$b;

    .line 8
    .line 9
    iget-object p1, p0, LR4/m;->c:LO4/H;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LR4/m;->f:Lbi/l;

    .line 14
    .line 15
    invoke-static {p0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, LO4/s;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    iget-object p1, p1, LO4/s;->h:LR4/c;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Landroidx/lifecycle/u$a;->a()Landroidx/lifecycle/u$b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p1, LR4/c;->a:LO4/s;

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    const-string v2, "<set-?>"

    .line 53
    .line 54
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iput-object v0, v1, LO4/s;->d:Landroidx/lifecycle/u$b;

    .line 58
    .line 59
    invoke-virtual {p2}, Landroidx/lifecycle/u$a;->a()Landroidx/lifecycle/u$b;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p1, LR4/c;->d:Landroidx/lifecycle/u$b;

    .line 64
    .line 65
    invoke-virtual {p1}, LR4/c;->b()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    return-void
.end method
