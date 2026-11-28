.class public final LLj/d;
.super Lbi/h;
.source "MusicApp"

# interfaces
.implements LJj/a$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lbi/h<",
        "TK;TV;>;",
        "LJj/a$a<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public a:LLj/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LLj/c<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public final d:LKj/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKj/e<",
            "TK;",
            "LLj/a<",
            "TV;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LLj/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LLj/c<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "map"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/AbstractMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LLj/d;->a:LLj/c;

    .line 10
    .line 11
    iget-object v0, p1, LLj/c;->a:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object v0, p0, LLj/d;->b:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v0, p1, LLj/c;->b:Ljava/lang/Object;

    .line 16
    .line 17
    iput-object v0, p0, LLj/d;->c:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object p1, p1, LLj/c;->c:LKj/d;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    new-instance v0, LKj/e;

    .line 25
    .line 26
    invoke-direct {v0, p1}, LKj/e;-><init>(LKj/d;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LLj/d;->d:LKj/e;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Set;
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
    new-instance v0, LLj/e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLj/e;-><init>(LLj/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final b()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TK;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LLj/g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLj/g;-><init>(LLj/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final build()LJj/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJj/a<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLj/d;->a:LLj/c;

    .line 2
    .line 3
    iget-object v1, p0, LLj/d;->d:LKj/e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, v1, LKj/e;->a:LKj/d;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, v1, LKj/e;->a:LKj/d;

    .line 11
    .line 12
    invoke-virtual {v1}, LKj/e;->f()LKj/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, LLj/c;

    .line 17
    .line 18
    iget-object v2, p0, LLj/d;->b:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v3, p0, LLj/d;->c:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-direct {v1, v2, v3, v0}, LLj/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;LKj/d;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, LLj/d;->a:LLj/c;

    .line 26
    .line 27
    return-object v1
.end method

.method public final c()I
    .locals 0

    .line 1
    iget-object p0, p0, LLj/d;->d:LKj/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbi/h;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final clear()V
    .locals 2

    .line 1
    iget-object v0, p0, LLj/d;->d:LKj/e;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-object v1, p0, LLj/d;->a:LLj/c;

    .line 11
    .line 12
    :cond_0
    invoke-virtual {v0}, LKj/e;->clear()V

    .line 13
    .line 14
    .line 15
    sget-object v0, LMj/b;->a:LMj/b;

    .line 16
    .line 17
    iput-object v0, p0, LLj/d;->b:Ljava/lang/Object;

    .line 18
    .line 19
    iput-object v0, p0, LLj/d;->c:Ljava/lang/Object;

    .line 20
    .line 21
    return-void
.end method

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LLj/d;->d:LKj/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LKj/e;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final d()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "TV;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LLj/j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLj/j;-><init>(LLj/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Ljava/util/Map;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    iget-object v0, p0, LLj/d;->d:LKj/e;

    .line 12
    .line 13
    invoke-virtual {v0}, Lbi/h;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    move-object v2, p1

    .line 18
    check-cast v2, Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eq v1, v3, :cond_2

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :cond_2
    instance-of v1, v2, LLj/c;

    .line 29
    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    iget-object p0, v0, LKj/e;->c:LKj/s;

    .line 33
    .line 34
    check-cast p1, LLj/c;

    .line 35
    .line 36
    iget-object p1, p1, LLj/c;->c:LKj/d;

    .line 37
    .line 38
    sget-object v0, LLj/d$a;->a:LLj/d$a;

    .line 39
    .line 40
    iget-object p1, p1, LKj/d;->a:LKj/s;

    .line 41
    .line 42
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    return p0

    .line 47
    :cond_3
    instance-of v1, v2, LLj/d;

    .line 48
    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    iget-object p0, v0, LKj/e;->c:LKj/s;

    .line 52
    .line 53
    check-cast p1, LLj/d;

    .line 54
    .line 55
    iget-object p1, p1, LLj/d;->d:LKj/e;

    .line 56
    .line 57
    iget-object p1, p1, LKj/e;->c:LKj/s;

    .line 58
    .line 59
    sget-object v0, LLj/d$b;->a:LLj/d$b;

    .line 60
    .line 61
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0

    .line 66
    :cond_4
    instance-of v1, v2, LKj/d;

    .line 67
    .line 68
    if-eqz v1, :cond_5

    .line 69
    .line 70
    iget-object p0, v0, LKj/e;->c:LKj/s;

    .line 71
    .line 72
    check-cast p1, LKj/d;

    .line 73
    .line 74
    iget-object p1, p1, LKj/d;->a:LKj/s;

    .line 75
    .line 76
    sget-object v0, LLj/d$c;->a:LLj/d$c;

    .line 77
    .line 78
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    return p0

    .line 83
    :cond_5
    instance-of v1, v2, LKj/e;

    .line 84
    .line 85
    if-eqz v1, :cond_6

    .line 86
    .line 87
    iget-object p0, v0, LKj/e;->c:LKj/s;

    .line 88
    .line 89
    check-cast p1, LKj/e;

    .line 90
    .line 91
    iget-object p1, p1, LKj/e;->c:LKj/s;

    .line 92
    .line 93
    sget-object v0, LLj/d$d;->a:LLj/d$d;

    .line 94
    .line 95
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    return p0

    .line 100
    :cond_6
    invoke-virtual {p0}, LLj/d;->c()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-ne p1, v0, :cond_a

    .line 109
    .line 110
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_7

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_7
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    :cond_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_9

    .line 130
    .line 131
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Ljava/util/Map$Entry;

    .line 136
    .line 137
    invoke-static {p0, v0}, LMj/c;->a(Lbi/h;Ljava/util/Map$Entry;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_8

    .line 142
    .line 143
    :goto_0
    const/4 p0, 0x0

    .line 144
    return p0

    .line 145
    :cond_9
    :goto_1
    const/4 p0, 0x1

    .line 146
    return p0

    .line 147
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 148
    .line 149
    const-string p1, "Failed requirement."

    .line 150
    .line 151
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw p0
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
    iget-object p0, p0, LLj/d;->d:LKj/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LKj/e;->get(Ljava/lang/Object;)Ljava/lang/Object;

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

.method public final hashCode()I
    .locals 0

    .line 1
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLj/d;->d:LKj/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LKj/e;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LLj/a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    iget-object v3, v1, LLj/a;->a:Ljava/lang/Object;

    .line 13
    .line 14
    if-ne v3, p2, :cond_0

    .line 15
    .line 16
    return-object p2

    .line 17
    :cond_0
    iput-object v2, p0, LLj/d;->a:LLj/c;

    .line 18
    .line 19
    new-instance p0, LLj/a;

    .line 20
    .line 21
    iget-object v2, v1, LLj/a;->b:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v1, v1, LLj/a;->c:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-direct {p0, p2, v2, v1}, LLj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p1, p0}, LKj/e;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-object v3

    .line 32
    :cond_1
    iput-object v2, p0, LLj/d;->a:LLj/c;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    iput-object p1, p0, LLj/d;->b:Ljava/lang/Object;

    .line 41
    .line 42
    iput-object p1, p0, LLj/d;->c:Ljava/lang/Object;

    .line 43
    .line 44
    new-instance p0, LLj/a;

    .line 45
    .line 46
    invoke-direct {p0, p2}, LLj/a;-><init>(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p1, p0}, LKj/e;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    return-object v2

    .line 53
    :cond_2
    iget-object v1, p0, LLj/d;->c:Ljava/lang/Object;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, LKj/e;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    check-cast v3, LLj/a;

    .line 63
    .line 64
    new-instance v4, LLj/a;

    .line 65
    .line 66
    iget-object v5, v3, LLj/a;->a:Ljava/lang/Object;

    .line 67
    .line 68
    iget-object v3, v3, LLj/a;->b:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-direct {v4, v5, v3, p1}, LLj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1, v4}, LKj/e;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    new-instance v3, LLj/a;

    .line 77
    .line 78
    invoke-direct {v3, p2, v1}, LLj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, p1, v3}, LKj/e;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, LLj/d;->c:Ljava/lang/Object;

    .line 85
    .line 86
    return-object v2
.end method

.method public final remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLj/d;->d:LKj/e;

    invoke-virtual {v0, p1}, LKj/e;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LLj/a;

    const/4 v1, 0x0

    if-nez p1, :cond_0

    return-object v1

    .line 2
    :cond_0
    iput-object v1, p0, LLj/d;->a:LLj/c;

    .line 3
    sget-object v1, LMj/b;->a:LMj/b;

    iget-object v2, p1, LLj/a;->c:Ljava/lang/Object;

    iget-object v3, p1, LLj/a;->b:Ljava/lang/Object;

    if-eq v3, v1, :cond_1

    .line 4
    invoke-virtual {v0, v3}, LKj/e;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    check-cast v4, LLj/a;

    .line 5
    new-instance v5, LLj/a;

    iget-object v6, v4, LLj/a;->a:Ljava/lang/Object;

    iget-object v4, v4, LLj/a;->b:Ljava/lang/Object;

    invoke-direct {v5, v6, v4, v2}, LLj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    invoke-virtual {v0, v3, v5}, LKj/e;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 7
    :cond_1
    iput-object v2, p0, LLj/d;->b:Ljava/lang/Object;

    :goto_0
    if-eq v2, v1, :cond_2

    .line 8
    invoke-virtual {v0, v2}, LKj/e;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    check-cast p0, LLj/a;

    .line 9
    new-instance v1, LLj/a;

    iget-object v4, p0, LLj/a;->a:Ljava/lang/Object;

    iget-object p0, p0, LLj/a;->c:Ljava/lang/Object;

    invoke-direct {v1, v4, v3, p0}, LLj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v0, v2, v1}, LKj/e;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 11
    :cond_2
    iput-object v3, p0, LLj/d;->c:Ljava/lang/Object;

    .line 12
    :goto_1
    iget-object p0, p1, LLj/a;->a:Ljava/lang/Object;

    return-object p0
.end method

.method public final remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2

    .line 13
    iget-object v0, p0, LLj/d;->d:LKj/e;

    invoke-virtual {v0, p1}, LKj/e;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LLj/a;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 14
    :cond_0
    iget-object v0, v0, LLj/a;->a:Ljava/lang/Object;

    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    return v1

    .line 15
    :cond_1
    invoke-virtual {p0, p1}, LLj/d;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p0, 0x1

    return p0
.end method
