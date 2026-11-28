.class public final LKj/d;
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


# static fields
.field public static final c:LKj/d;


# instance fields
.field public final a:LKj/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKj/s<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LKj/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, LKj/s;->e:LKj/s;

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, LKj/d;-><init>(LKj/s;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LKj/d;->c:LKj/d;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(LKj/s;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKj/s<",
            "TK;TV;>;I)V"
        }
    .end annotation

    .line 1
    const-string v0, "node"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LKj/d;->a:LKj/s;

    .line 10
    .line 11
    iput p2, p0, LKj/d;->b:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final bridge synthetic S(Ljava/lang/String;LD7/u$a;)LJj/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LKj/d;->h(Ljava/lang/Object;Ljava/lang/Object;)LKj/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    new-instance v0, LKj/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKj/m;-><init>(LKj/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final c()Ljava/util/Set;
    .locals 1

    .line 1
    new-instance v0, LKj/o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKj/o;-><init>(LKj/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    iget-object p0, p0, LKj/d;->a:LKj/s;

    .line 11
    .line 12
    invoke-virtual {p0, v1, v0, p1}, LKj/s;->d(IILjava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget p0, p0, LKj/d;->b:I

    .line 2
    .line 3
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
    invoke-virtual {p0}, LKj/d;->d()I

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
    iget-object v1, p0, LKj/d;->a:LKj/s;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    check-cast p1, LLj/c;

    .line 32
    .line 33
    iget-object p0, p1, LLj/c;->c:LKj/d;

    .line 34
    .line 35
    iget-object p0, p0, LKj/d;->a:LKj/s;

    .line 36
    .line 37
    sget-object p1, LKj/d$a;->a:LKj/d$a;

    .line 38
    .line 39
    invoke-virtual {v1, p0, p1}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0

    .line 44
    :cond_3
    instance-of v0, v2, LLj/d;

    .line 45
    .line 46
    if-eqz v0, :cond_4

    .line 47
    .line 48
    check-cast p1, LLj/d;

    .line 49
    .line 50
    iget-object p0, p1, LLj/d;->d:LKj/e;

    .line 51
    .line 52
    iget-object p0, p0, LKj/e;->c:LKj/s;

    .line 53
    .line 54
    sget-object p1, LKj/d$b;->a:LKj/d$b;

    .line 55
    .line 56
    invoke-virtual {v1, p0, p1}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    return p0

    .line 61
    :cond_4
    instance-of v0, v2, LKj/d;

    .line 62
    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    check-cast p1, LKj/d;

    .line 66
    .line 67
    iget-object p0, p1, LKj/d;->a:LKj/s;

    .line 68
    .line 69
    sget-object p1, LKj/d$c;->a:LKj/d$c;

    .line 70
    .line 71
    invoke-virtual {v1, p0, p1}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    return p0

    .line 76
    :cond_5
    instance-of v0, v2, LKj/e;

    .line 77
    .line 78
    if-eqz v0, :cond_6

    .line 79
    .line 80
    check-cast p1, LKj/e;

    .line 81
    .line 82
    iget-object p0, p1, LKj/e;->c:LKj/s;

    .line 83
    .line 84
    sget-object p1, LKj/d$d;->a:LKj/d$d;

    .line 85
    .line 86
    invoke-virtual {v1, p0, p1}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    return p0

    .line 91
    :cond_6
    invoke-super {p0, p1}, Lbi/e;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    return p0
.end method

.method public final f()Ljava/util/Collection;
    .locals 1

    .line 1
    new-instance v0, LKj/q;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKj/q;-><init>(LKj/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    iget-object p0, p0, LKj/d;->a:LKj/s;

    .line 11
    .line 12
    invoke-virtual {p0, v1, v0, p1}, LKj/s;->h(IILjava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final h(Ljava/lang/Object;Ljava/lang/Object;)LKj/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)",
            "LKj/d<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    iget-object v2, p0, LKj/d;->a:LKj/s;

    .line 11
    .line 12
    invoke-virtual {v2, v1, v0, p1, p2}, LKj/s;->v(IILjava/lang/Object;Ljava/lang/Object;)LKj/s$a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    new-instance p2, LKj/d;

    .line 20
    .line 21
    iget-object v0, p1, LKj/s$a;->a:LKj/s;

    .line 22
    .line 23
    iget p1, p1, LKj/s$a;->b:I

    .line 24
    .line 25
    iget p0, p0, LKj/d;->b:I

    .line 26
    .line 27
    add-int/2addr p0, p1

    .line 28
    invoke-direct {p2, v0, p0}, LKj/d;-><init>(LKj/s;I)V

    .line 29
    .line 30
    .line 31
    return-object p2
.end method

.method public final r()LJj/a$a;
    .locals 1

    .line 1
    new-instance v0, LKj/e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKj/e;-><init>(LKj/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
