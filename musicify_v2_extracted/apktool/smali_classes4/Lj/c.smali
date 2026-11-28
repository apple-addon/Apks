.class public final LLj/c;
.super Lbi/e;
.source "MusicApp"

# interfaces
.implements LJj/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lbi/e<",
        "TK;TV;>;",
        "LJj/a<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:LKj/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKj/d<",
            "TK;",
            "LLj/a<",
            "TV;>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LKj/d;->c:LKj/d;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;LKj/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "LKj/d<",
            "TK;",
            "LLj/a<",
            "TV;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLj/c;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LLj/c;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LLj/c;->c:LKj/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final S(Ljava/lang/String;LD7/u$a;)LJj/a;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lbi/e;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LLj/c;->c:LKj/d;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance p0, LLj/a;

    .line 10
    .line 11
    invoke-direct {p0, p2}, LLj/a;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1, p0}, LKj/d;->h(Ljava/lang/Object;Ljava/lang/Object;)LKj/d;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance p2, LLj/c;

    .line 19
    .line 20
    invoke-direct {p2, p1, p1, p0}, LLj/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;LKj/d;)V

    .line 21
    .line 22
    .line 23
    return-object p2

    .line 24
    :cond_0
    invoke-virtual {v1, p1}, LKj/d;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, LLj/a;

    .line 29
    .line 30
    iget-object v2, p0, LLj/c;->b:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object v3, p0, LLj/c;->a:Ljava/lang/Object;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget-object v4, v0, LLj/a;->a:Ljava/lang/Object;

    .line 37
    .line 38
    if-ne v4, p2, :cond_1

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_1
    new-instance p0, LLj/a;

    .line 42
    .line 43
    iget-object v4, v0, LLj/a;->b:Ljava/lang/Object;

    .line 44
    .line 45
    iget-object v0, v0, LLj/a;->c:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-direct {p0, p2, v4, v0}, LLj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p1, p0}, LKj/d;->h(Ljava/lang/Object;Ljava/lang/Object;)LKj/d;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    new-instance p1, LLj/c;

    .line 55
    .line 56
    invoke-direct {p1, v3, v2, p0}, LLj/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;LKj/d;)V

    .line 57
    .line 58
    .line 59
    return-object p1

    .line 60
    :cond_2
    invoke-virtual {v1, v2}, LKj/d;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    check-cast p0, LLj/a;

    .line 68
    .line 69
    new-instance v0, LLj/a;

    .line 70
    .line 71
    iget-object v4, p0, LLj/a;->a:Ljava/lang/Object;

    .line 72
    .line 73
    iget-object p0, p0, LLj/a;->b:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-direct {v0, v4, p0, p1}, LLj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2, v0}, LKj/d;->h(Ljava/lang/Object;Ljava/lang/Object;)LKj/d;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    new-instance v0, LLj/a;

    .line 83
    .line 84
    invoke-direct {v0, p2, v2}, LLj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p1, v0}, LKj/d;->h(Ljava/lang/Object;Ljava/lang/Object;)LKj/d;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    new-instance p2, LLj/c;

    .line 92
    .line 93
    invoke-direct {p2, v3, p1, p0}, LLj/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;LKj/d;)V

    .line 94
    .line 95
    .line 96
    return-object p2
.end method

.method public final b()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LLj/l;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLj/l;-><init>(LLj/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final c()Ljava/util/Set;
    .locals 1

    .line 1
    new-instance v0, LLj/n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLj/n;-><init>(LLj/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LLj/c;->c:LKj/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LKj/d;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, LLj/c;->c:LKj/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbi/e;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Ljava/util/Map;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v1

    .line 11
    :cond_1
    invoke-virtual {p0}, LLj/c;->d()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    move-object v2, p1

    .line 16
    check-cast v2, Ljava/util/Map;

    .line 17
    .line 18
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eq v0, v3, :cond_2

    .line 23
    .line 24
    return v1

    .line 25
    :cond_2
    instance-of v0, v2, LLj/c;

    .line 26
    .line 27
    iget-object v1, p0, LLj/c;->c:LKj/d;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    iget-object p0, v1, LKj/d;->a:LKj/s;

    .line 32
    .line 33
    check-cast p1, LLj/c;

    .line 34
    .line 35
    iget-object p1, p1, LLj/c;->c:LKj/d;

    .line 36
    .line 37
    iget-object p1, p1, LKj/d;->a:LKj/s;

    .line 38
    .line 39
    sget-object v0, LLj/c$a;->a:LLj/c$a;

    .line 40
    .line 41
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0

    .line 46
    :cond_3
    instance-of v0, v2, LLj/d;

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    iget-object p0, v1, LKj/d;->a:LKj/s;

    .line 51
    .line 52
    check-cast p1, LLj/d;

    .line 53
    .line 54
    iget-object p1, p1, LLj/d;->d:LKj/e;

    .line 55
    .line 56
    iget-object p1, p1, LKj/e;->c:LKj/s;

    .line 57
    .line 58
    sget-object v0, LLj/c$b;->a:LLj/c$b;

    .line 59
    .line 60
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    return p0

    .line 65
    :cond_4
    instance-of v0, v2, LKj/d;

    .line 66
    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    iget-object p0, v1, LKj/d;->a:LKj/s;

    .line 70
    .line 71
    check-cast p1, LKj/d;

    .line 72
    .line 73
    iget-object p1, p1, LKj/d;->a:LKj/s;

    .line 74
    .line 75
    sget-object v0, LLj/c$c;->a:LLj/c$c;

    .line 76
    .line 77
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    return p0

    .line 82
    :cond_5
    instance-of v0, v2, LKj/e;

    .line 83
    .line 84
    if-eqz v0, :cond_6

    .line 85
    .line 86
    iget-object p0, v1, LKj/d;->a:LKj/s;

    .line 87
    .line 88
    check-cast p1, LKj/e;

    .line 89
    .line 90
    iget-object p1, p1, LKj/e;->c:LKj/s;

    .line 91
    .line 92
    sget-object v0, LLj/c$d;->a:LLj/c$d;

    .line 93
    .line 94
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    return p0

    .line 99
    :cond_6
    invoke-super {p0, p1}, Lbi/e;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    return p0
.end method

.method public final f()Ljava/util/Collection;
    .locals 1

    .line 1
    new-instance v0, LLj/q;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLj/q;-><init>(LLj/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LLj/c;->c:LKj/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LKj/d;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LLj/a;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LLj/a;->a:Ljava/lang/Object;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final r()LJj/a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJj/a$a<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LLj/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLj/d;-><init>(LLj/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
