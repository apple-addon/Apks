.class public final LDi/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final a:LDi/t;


# direct methods
.method public constructor <init>(LDi/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LDi/n;->a:LDi/t;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v0, "<destruct>"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/String;

    .line 19
    .line 20
    iget-object p0, p0, LDi/n;->a:LDi/t;

    .line 21
    .line 22
    iget-object p0, p0, LDi/t;->a:LHi/N;

    .line 23
    .line 24
    const-string v1, "\'"

    .line 25
    .line 26
    const-string v2, "()\' member of List is redundant in Kotlin and might be removed soon. Please use \'"

    .line 27
    .line 28
    const-string v3, "()\' stdlib extension instead"

    .line 29
    .line 30
    invoke-static {v1, v0, v2, p1, v3}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "()"

    .line 35
    .line 36
    invoke-static {p1, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string v1, "HIDDEN"

    .line 41
    .line 42
    iget-object p0, p0, LHi/N;->d:LBi/m;

    .line 43
    .line 44
    invoke-static {p0, v0, p1, v1}, LFi/f;->a(LBi/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LFi/k;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_0

    .line 57
    .line 58
    sget-object p0, LFi/g$a;->a:LFi/g$a$a;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_0
    new-instance p1, LFi/h;

    .line 62
    .line 63
    invoke-direct {p1, p0}, LFi/h;-><init>(Ljava/util/List;)V

    .line 64
    .line 65
    .line 66
    return-object p1
.end method
