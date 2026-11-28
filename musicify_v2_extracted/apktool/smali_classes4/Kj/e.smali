.class public final LKj/e;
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
.field public a:LKj/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKj/d<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public b:LH1/n;

.field public c:LKj/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKj/s<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public e:I

.field public f:I


# direct methods
.method public constructor <init>(LKj/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKj/d<",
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
    iput-object p1, p0, LKj/e;->a:LKj/d;

    .line 10
    .line 11
    new-instance v0, LH1/n;

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-direct {v0, v1}, LH1/n;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LKj/e;->b:LH1/n;

    .line 18
    .line 19
    iget-object v0, p1, LKj/d;->a:LKj/s;

    .line 20
    .line 21
    iput-object v0, p0, LKj/e;->c:LKj/s;

    .line 22
    .line 23
    invoke-virtual {p1}, LKj/d;->d()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput p1, p0, LKj/e;->f:I

    .line 28
    .line 29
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
    new-instance v0, LKj/g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKj/g;-><init>(LKj/e;)V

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
    new-instance v0, LKj/i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKj/i;-><init>(LKj/e;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final bridge synthetic build()LJj/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LKj/e;->f()LKj/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final c()I
    .locals 0

    .line 1
    iget p0, p0, LKj/e;->f:I

    .line 2
    .line 3
    return p0
.end method

.method public final clear()V
    .locals 2

    .line 1
    sget-object v0, LKj/s;->e:LKj/s;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, LKj/e;->h(LKj/s;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, LKj/e;->i(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-object p0, p0, LKj/e;->c:LKj/s;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    invoke-virtual {p0, v1, v0, p1}, LKj/s;->d(IILjava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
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
    new-instance v0, LKj/k;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKj/k;-><init>(LKj/e;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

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
    iget v0, p0, LKj/e;->f:I

    .line 12
    .line 13
    move-object v1, p1

    .line 14
    check-cast v1, Ljava/util/Map;

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eq v0, v2, :cond_2

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_2
    instance-of v0, v1, LKj/d;

    .line 25
    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    iget-object p0, p0, LKj/e;->c:LKj/s;

    .line 29
    .line 30
    check-cast p1, LKj/d;

    .line 31
    .line 32
    iget-object p1, p1, LKj/d;->a:LKj/s;

    .line 33
    .line 34
    sget-object v0, LKj/e$a;->a:LKj/e$a;

    .line 35
    .line 36
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0

    .line 41
    :cond_3
    instance-of v0, v1, LKj/e;

    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    iget-object p0, p0, LKj/e;->c:LKj/s;

    .line 46
    .line 47
    check-cast p1, LKj/e;

    .line 48
    .line 49
    iget-object p1, p1, LKj/e;->c:LKj/s;

    .line 50
    .line 51
    sget-object v0, LKj/e$b;->a:LKj/e$b;

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    return p0

    .line 58
    :cond_4
    instance-of v0, v1, LLj/c;

    .line 59
    .line 60
    if-eqz v0, :cond_5

    .line 61
    .line 62
    iget-object p0, p0, LKj/e;->c:LKj/s;

    .line 63
    .line 64
    check-cast p1, LLj/c;

    .line 65
    .line 66
    iget-object p1, p1, LLj/c;->c:LKj/d;

    .line 67
    .line 68
    sget-object v0, LKj/e$c;->a:LKj/e$c;

    .line 69
    .line 70
    iget-object p1, p1, LKj/d;->a:LKj/s;

    .line 71
    .line 72
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    return p0

    .line 77
    :cond_5
    instance-of v0, v1, LLj/d;

    .line 78
    .line 79
    if-eqz v0, :cond_6

    .line 80
    .line 81
    iget-object p0, p0, LKj/e;->c:LKj/s;

    .line 82
    .line 83
    check-cast p1, LLj/d;

    .line 84
    .line 85
    iget-object p1, p1, LLj/d;->d:LKj/e;

    .line 86
    .line 87
    iget-object p1, p1, LKj/e;->c:LKj/s;

    .line 88
    .line 89
    sget-object v0, LKj/e$d;->a:LKj/e$d;

    .line 90
    .line 91
    invoke-virtual {p0, p1, v0}, LKj/s;->g(LKj/s;Loi/p;)Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    return p0

    .line 96
    :cond_6
    invoke-virtual {p0}, LKj/e;->c()I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-ne p1, v0, :cond_a

    .line 105
    .line 106
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_7
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    :cond_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_9

    .line 126
    .line 127
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Ljava/util/Map$Entry;

    .line 132
    .line 133
    invoke-static {p0, v0}, LMj/c;->a(Lbi/h;Ljava/util/Map$Entry;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_8

    .line 138
    .line 139
    :goto_0
    const/4 p0, 0x0

    .line 140
    return p0

    .line 141
    :cond_9
    :goto_1
    const/4 p0, 0x1

    .line 142
    return p0

    .line 143
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 144
    .line 145
    const-string p1, "Failed requirement."

    .line 146
    .line 147
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw p0
.end method

.method public final f()LKj/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LKj/d<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LKj/e;->a:LKj/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LKj/d;

    .line 6
    .line 7
    iget-object v1, p0, LKj/e;->c:LKj/s;

    .line 8
    .line 9
    invoke-virtual {p0}, LKj/e;->c()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-direct {v0, v1, v2}, LKj/d;-><init>(LKj/s;I)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LKj/e;->a:LKj/d;

    .line 17
    .line 18
    new-instance v1, LH1/n;

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    invoke-direct {v1, v2}, LH1/n;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, LKj/e;->b:LH1/n;

    .line 25
    .line 26
    :cond_0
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
    iget-object p0, p0, LKj/e;->c:LKj/s;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    invoke-virtual {p0, v1, v0, p1}, LKj/s;->h(IILjava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final h(LKj/s;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKj/s<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LKj/e;->c:LKj/s;

    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    iput-object p1, p0, LKj/e;->c:LKj/s;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, LKj/e;->a:LKj/d;

    .line 14
    .line 15
    :cond_0
    return-void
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

.method public final i(I)V
    .locals 0

    .line 1
    iput p1, p0, LKj/e;->f:I

    .line 2
    .line 3
    iget p1, p0, LKj/e;->e:I

    .line 4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, LKj/e;->e:I

    .line 8
    .line 9
    return-void
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LKj/e;->d:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v1, p0, LKj/e;->c:LKj/s;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    move v2, v0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_0

    .line 16
    :goto_1
    const/4 v5, 0x0

    .line 17
    move-object v6, p0

    .line 18
    move-object v3, p1

    .line 19
    move-object v4, p2

    .line 20
    invoke-virtual/range {v1 .. v6}, LKj/s;->m(ILjava/lang/Object;Ljava/lang/Object;ILKj/e;)LKj/s;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {v6, p0}, LKj/e;->h(LKj/s;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, v6, LKj/e;->d:Ljava/lang/Object;

    .line 28
    .line 29
    return-object p0
.end method

.method public final putAll(Ljava/util/Map;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "from"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_3

    .line 13
    :cond_0
    instance-of v0, p1, LKj/d;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    move-object v0, p1

    .line 19
    check-cast v0, LKj/d;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object v0, v1

    .line 23
    :goto_0
    if-nez v0, :cond_3

    .line 24
    .line 25
    instance-of v0, p1, LKj/e;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    move-object v0, p1

    .line 30
    check-cast v0, LKj/e;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    move-object v0, v1

    .line 34
    :goto_1
    if-eqz v0, :cond_4

    .line 35
    .line 36
    invoke-virtual {v0}, LKj/e;->f()LKj/d;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_2

    .line 41
    :cond_3
    move-object v1, v0

    .line 42
    :cond_4
    :goto_2
    if-eqz v1, :cond_6

    .line 43
    .line 44
    new-instance p1, LMj/a;

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-direct {p1, v0}, LMj/a;-><init>(I)V

    .line 48
    .line 49
    .line 50
    iget v2, p0, LKj/e;->f:I

    .line 51
    .line 52
    iget-object v3, p0, LKj/e;->c:LKj/s;

    .line 53
    .line 54
    iget-object v4, v1, LKj/d;->a:LKj/s;

    .line 55
    .line 56
    const-string v5, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"

    .line 57
    .line 58
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, v4, v0, p1, p0}, LKj/s;->n(LKj/s;ILMj/a;LKj/e;)LKj/s;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p0, v0}, LKj/e;->h(LKj/s;)V

    .line 66
    .line 67
    .line 68
    iget v0, v1, LKj/d;->b:I

    .line 69
    .line 70
    add-int/2addr v0, v2

    .line 71
    iget p1, p1, LMj/a;->a:I

    .line 72
    .line 73
    sub-int/2addr v0, p1

    .line 74
    if-eq v2, v0, :cond_5

    .line 75
    .line 76
    invoke-virtual {p0, v0}, LKj/e;->i(I)V

    .line 77
    .line 78
    .line 79
    :cond_5
    :goto_3
    return-void

    .line 80
    :cond_6
    invoke-super {p0, p1}, Ljava/util/AbstractMap;->putAll(Ljava/util/Map;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    sget-object v0, LKj/s;->e:LKj/s;

    const/4 v1, 0x0

    iput-object v1, p0, LKj/e;->d:Ljava/lang/Object;

    .line 2
    iget-object v1, p0, LKj/e;->c:LKj/s;

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    invoke-virtual {v1, v3, p1, v2, p0}, LKj/s;->o(ILjava/lang/Object;ILKj/e;)LKj/s;

    move-result-object p1

    if-nez p1, :cond_1

    const-string p1, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    move-object v0, p1

    :goto_1
    invoke-virtual {p0, v0}, LKj/e;->h(LKj/s;)V

    .line 3
    iget-object p0, p0, LKj/e;->d:Ljava/lang/Object;

    return-object p0
.end method

.method public final remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 9

    .line 4
    sget-object v0, LKj/s;->e:LKj/s;

    .line 5
    invoke-virtual {p0}, LKj/e;->c()I

    move-result v1

    .line 6
    iget-object v2, p0, LKj/e;->c:LKj/s;

    const/4 v8, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v8

    :goto_0
    const/4 v6, 0x0

    move-object v7, p0

    move-object v4, p1

    move-object v5, p2

    invoke-virtual/range {v2 .. v7}, LKj/s;->p(ILjava/lang/Object;Ljava/lang/Object;ILKj/e;)LKj/s;

    move-result-object p0

    if-nez p0, :cond_1

    const-string p0, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    move-object v0, p0

    :goto_1
    invoke-virtual {v7, v0}, LKj/e;->h(LKj/s;)V

    .line 7
    invoke-virtual {v7}, LKj/e;->c()I

    move-result p0

    if-eq v1, p0, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_2
    return v8
.end method
