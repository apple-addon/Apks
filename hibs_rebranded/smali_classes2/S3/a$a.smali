.class public LS3/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LS3/a$c;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LS3/a$b;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LS3/a$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LS3/a$c;)LS3/a$a;
    .locals 1

    .line 1
    iget-object v0, p0, LS3/a$a;->b:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LS3/a$a;->b:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LS3/a$a;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public b(LS3/a$c;)LS3/a$a;
    .locals 1

    .line 1
    iget-object v0, p0, LS3/a$a;->d:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LS3/a$a;->d:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LS3/a$a;->d:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public c(LS3/a$b;)LS3/a$a;
    .locals 1

    .line 1
    iget-object v0, p0, LS3/a$a;->c:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LS3/a$a;->c:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LS3/a$a;->c:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public d(Ljava/lang/Class;)LS3/a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LS3/a$a;"
        }
    .end annotation

    .line 1
    new-instance v0, LS3/a$a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LS3/a$a$a;-><init>(LS3/a$a;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LS3/a$a;->a(LS3/a$c;)LS3/a$a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public e(Ljava/lang/String;)LS3/a$a;
    .locals 1

    .line 1
    new-instance v0, LS3/a$a$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LS3/a$a$c;-><init>(LS3/a$a;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LS3/a$a;->a(LS3/a$c;)LS3/a$a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public f(Ljava/util/regex/Pattern;)LS3/a$a;
    .locals 1

    .line 1
    new-instance v0, LS3/a$a$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LS3/a$a$b;-><init>(LS3/a$a;Ljava/util/regex/Pattern;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LS3/a$a;->a(LS3/a$c;)LS3/a$a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public g(Ljava/lang/Class;)LS3/a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LS3/a$a;"
        }
    .end annotation

    .line 1
    new-instance v0, LS3/a$a$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LS3/a$a$d;-><init>(LS3/a$a;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LS3/a$a;->b(LS3/a$c;)LS3/a$a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public h(Ljava/lang/String;)LS3/a$a;
    .locals 1

    .line 1
    new-instance v0, LS3/a$a$f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LS3/a$a$f;-><init>(LS3/a$a;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LS3/a$a;->c(LS3/a$b;)LS3/a$a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public i(Ljava/util/regex/Pattern;)LS3/a$a;
    .locals 1

    .line 1
    new-instance v0, LS3/a$a$e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LS3/a$a$e;-><init>(LS3/a$a;Ljava/util/regex/Pattern;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LS3/a$a;->c(LS3/a$b;)LS3/a$a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public j()LS3/a$a;
    .locals 1

    .line 1
    new-instance v0, LS3/a$a$g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LS3/a$a$g;-><init>(LS3/a$a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LS3/a$a;->b(LS3/a$c;)LS3/a$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public k()LS3/a;
    .locals 7

    .line 1
    new-instance v0, LS3/a;

    .line 2
    .line 3
    iget-object v1, p0, LS3/a$a;->a:Ljava/util/Set;

    .line 4
    .line 5
    iget-object v2, p0, LS3/a$a;->b:Ljava/util/List;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    move-object v2, v4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-array v5, v3, [LS3/a$c;

    .line 14
    .line 15
    invoke-interface {v2, v5}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, [LS3/a$c;

    .line 20
    .line 21
    :goto_0
    iget-object v5, p0, LS3/a$a;->c:Ljava/util/List;

    .line 22
    .line 23
    if-nez v5, :cond_1

    .line 24
    .line 25
    move-object v5, v4

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    new-array v6, v3, [LS3/a$b;

    .line 28
    .line 29
    invoke-interface {v5, v6}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    check-cast v5, [LS3/a$b;

    .line 34
    .line 35
    :goto_1
    iget-object v6, p0, LS3/a$a;->d:Ljava/util/List;

    .line 36
    .line 37
    if-nez v6, :cond_2

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    new-array v3, v3, [LS3/a$c;

    .line 41
    .line 42
    invoke-interface {v6, v3}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    move-object v4, v3

    .line 47
    check-cast v4, [LS3/a$c;

    .line 48
    .line 49
    :goto_2
    invoke-direct {v0, v1, v2, v5, v4}, LS3/a;-><init>(Ljava/util/Set;[LS3/a$c;[LS3/a$b;[LS3/a$c;)V

    .line 50
    .line 51
    .line 52
    return-object v0
.end method

.method public l(Ljava/lang/Class;)LS3/a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LS3/a$a;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS3/a$a;->a:Ljava/util/Set;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LS3/a$a;->a:Ljava/util/Set;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LS3/a$a;->a:Ljava/util/Set;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method
