.class public LU3/d;
.super LG3/t;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lcom/fasterxml/jackson/core/B;

.field public c:LU3/e;

.field public d:LU3/b;

.field public e:LU3/e;

.field public f:LU3/c;

.field public g:LU3/a;

.field public h:LU3/f;

.field public i:LJ3/g;

.field public j:LW3/h;

.field public k:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field

.field public l:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "LS3/b;",
            ">;"
        }
    .end annotation
.end field

.field public m:LG3/z;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 5
    invoke-direct {p0}, LG3/t;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, LU3/d;->c:LU3/e;

    .line 7
    iput-object v0, p0, LU3/d;->d:LU3/b;

    .line 8
    iput-object v0, p0, LU3/d;->e:LU3/e;

    .line 9
    iput-object v0, p0, LU3/d;->f:LU3/c;

    .line 10
    iput-object v0, p0, LU3/d;->g:LU3/a;

    .line 11
    iput-object v0, p0, LU3/d;->h:LU3/f;

    .line 12
    iput-object v0, p0, LU3/d;->i:LJ3/g;

    .line 13
    iput-object v0, p0, LU3/d;->j:LW3/h;

    .line 14
    iput-object v0, p0, LU3/d;->k:Ljava/util/HashMap;

    .line 15
    iput-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 16
    iput-object v0, p0, LU3/d;->m:LG3/z;

    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-class v1, LU3/d;

    if-ne v0, v1, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "SimpleModule-"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    :goto_0
    iput-object v0, p0, LU3/d;->a:Ljava/lang/String;

    .line 20
    invoke-static {}, Lcom/fasterxml/jackson/core/B;->k()Lcom/fasterxml/jackson/core/B;

    move-result-object v0

    iput-object v0, p0, LU3/d;->b:Lcom/fasterxml/jackson/core/B;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/B;)V
    .locals 1

    .line 22
    invoke-direct {p0}, LG3/t;-><init>()V

    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, LU3/d;->c:LU3/e;

    .line 24
    iput-object v0, p0, LU3/d;->d:LU3/b;

    .line 25
    iput-object v0, p0, LU3/d;->e:LU3/e;

    .line 26
    iput-object v0, p0, LU3/d;->f:LU3/c;

    .line 27
    iput-object v0, p0, LU3/d;->g:LU3/a;

    .line 28
    iput-object v0, p0, LU3/d;->h:LU3/f;

    .line 29
    iput-object v0, p0, LU3/d;->i:LJ3/g;

    .line 30
    iput-object v0, p0, LU3/d;->j:LW3/h;

    .line 31
    iput-object v0, p0, LU3/d;->k:Ljava/util/HashMap;

    .line 32
    iput-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 33
    iput-object v0, p0, LU3/d;->m:LG3/z;

    .line 34
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/B;->b()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LU3/d;->a:Ljava/lang/String;

    .line 35
    iput-object p1, p0, LU3/d;->b:Lcom/fasterxml/jackson/core/B;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 21
    invoke-static {}, Lcom/fasterxml/jackson/core/B;->k()Lcom/fasterxml/jackson/core/B;

    move-result-object v0

    invoke-direct {p0, p1, v0}, LU3/d;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/B;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/B;)V
    .locals 1

    .line 36
    invoke-direct {p0}, LG3/t;-><init>()V

    const/4 v0, 0x0

    .line 37
    iput-object v0, p0, LU3/d;->c:LU3/e;

    .line 38
    iput-object v0, p0, LU3/d;->d:LU3/b;

    .line 39
    iput-object v0, p0, LU3/d;->e:LU3/e;

    .line 40
    iput-object v0, p0, LU3/d;->f:LU3/c;

    .line 41
    iput-object v0, p0, LU3/d;->g:LU3/a;

    .line 42
    iput-object v0, p0, LU3/d;->h:LU3/f;

    .line 43
    iput-object v0, p0, LU3/d;->i:LJ3/g;

    .line 44
    iput-object v0, p0, LU3/d;->j:LW3/h;

    .line 45
    iput-object v0, p0, LU3/d;->k:Ljava/util/HashMap;

    .line 46
    iput-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 47
    iput-object v0, p0, LU3/d;->m:LG3/z;

    .line 48
    iput-object p1, p0, LU3/d;->a:Ljava/lang/String;

    .line 49
    iput-object p2, p0, LU3/d;->b:Lcom/fasterxml/jackson/core/B;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/B;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/fasterxml/jackson/core/B;",
            "Ljava/util/List<",
            "LG3/o<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, p3}, LU3/d;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/B;Ljava/util/Map;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/B;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/fasterxml/jackson/core/B;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/k<",
            "*>;>;)V"
        }
    .end annotation

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, LU3/d;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/B;Ljava/util/Map;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/B;Ljava/util/Map;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/fasterxml/jackson/core/B;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/k<",
            "*>;>;",
            "Ljava/util/List<",
            "LG3/o<",
            "*>;>;)V"
        }
    .end annotation

    .line 50
    invoke-direct {p0}, LG3/t;-><init>()V

    const/4 v0, 0x0

    .line 51
    iput-object v0, p0, LU3/d;->c:LU3/e;

    .line 52
    iput-object v0, p0, LU3/d;->d:LU3/b;

    .line 53
    iput-object v0, p0, LU3/d;->e:LU3/e;

    .line 54
    iput-object v0, p0, LU3/d;->f:LU3/c;

    .line 55
    iput-object v0, p0, LU3/d;->g:LU3/a;

    .line 56
    iput-object v0, p0, LU3/d;->h:LU3/f;

    .line 57
    iput-object v0, p0, LU3/d;->i:LJ3/g;

    .line 58
    iput-object v0, p0, LU3/d;->j:LW3/h;

    .line 59
    iput-object v0, p0, LU3/d;->k:Ljava/util/HashMap;

    .line 60
    iput-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 61
    iput-object v0, p0, LU3/d;->m:LG3/z;

    .line 62
    iput-object p1, p0, LU3/d;->a:Ljava/lang/String;

    .line 63
    iput-object p2, p0, LU3/d;->b:Lcom/fasterxml/jackson/core/B;

    if-eqz p3, :cond_0

    .line 64
    new-instance p1, LU3/b;

    invoke-direct {p1, p3}, LU3/b;-><init>(Ljava/util/Map;)V

    iput-object p1, p0, LU3/d;->d:LU3/b;

    :cond_0
    if-eqz p4, :cond_1

    .line 65
    new-instance p1, LU3/e;

    invoke-direct {p1, p4}, LU3/e;-><init>(Ljava/util/List;)V

    iput-object p1, p0, LU3/d;->c:LU3/e;

    :cond_1
    return-void
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LU3/d;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LU3/d;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-super {p0}, LG3/t;->c()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public d(LG3/t$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, LU3/d;->c:LU3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, v0}, LG3/t$a;->f(LW3/s;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LU3/d;->d:LU3/b;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {p1, v0}, LG3/t$a;->q(LJ3/q;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, LU3/d;->e:LU3/e;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-interface {p1, v0}, LG3/t$a;->j(LW3/s;)V

    .line 20
    .line 21
    .line 22
    :cond_2
    iget-object v0, p0, LU3/d;->f:LU3/c;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-interface {p1, v0}, LG3/t$a;->g(LJ3/r;)V

    .line 27
    .line 28
    .line 29
    :cond_3
    iget-object v0, p0, LU3/d;->g:LU3/a;

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-interface {p1, v0}, LG3/t$a;->i(LG3/a;)V

    .line 34
    .line 35
    .line 36
    :cond_4
    iget-object v0, p0, LU3/d;->h:LU3/f;

    .line 37
    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    invoke-interface {p1, v0}, LG3/t$a;->o(LJ3/z;)V

    .line 41
    .line 42
    .line 43
    :cond_5
    iget-object v0, p0, LU3/d;->i:LJ3/g;

    .line 44
    .line 45
    if-eqz v0, :cond_6

    .line 46
    .line 47
    invoke-interface {p1, v0}, LG3/t$a;->c(LJ3/g;)V

    .line 48
    .line 49
    .line 50
    :cond_6
    iget-object v0, p0, LU3/d;->j:LW3/h;

    .line 51
    .line 52
    if-eqz v0, :cond_7

    .line 53
    .line 54
    invoke-interface {p1, v0}, LG3/t$a;->b(LW3/h;)V

    .line 55
    .line 56
    .line 57
    :cond_7
    iget-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 58
    .line 59
    if-eqz v0, :cond_8

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-lez v0, :cond_8

    .line 66
    .line 67
    iget-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    new-array v1, v1, [LS3/b;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, [LS3/b;

    .line 80
    .line 81
    invoke-interface {p1, v0}, LG3/t$a;->y([LS3/b;)V

    .line 82
    .line 83
    .line 84
    :cond_8
    iget-object v0, p0, LU3/d;->m:LG3/z;

    .line 85
    .line 86
    if-eqz v0, :cond_9

    .line 87
    .line 88
    invoke-interface {p1, v0}, LG3/t$a;->e(LG3/z;)V

    .line 89
    .line 90
    .line 91
    :cond_9
    iget-object v0, p0, LU3/d;->k:Ljava/util/HashMap;

    .line 92
    .line 93
    if-eqz v0, :cond_a

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_a

    .line 108
    .line 109
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, Ljava/util/Map$Entry;

    .line 114
    .line 115
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    check-cast v2, Ljava/lang/Class;

    .line 120
    .line 121
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Ljava/lang/Class;

    .line 126
    .line 127
    invoke-interface {p1, v2, v1}, LG3/t$a;->m(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_a
    return-void
.end method

.method public e(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    const-string v0, "Cannot pass `null` as %s"

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    new-array v1, v1, [Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aput-object p2, v1, v2

    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1
.end method

.method public f(Ljava/lang/Class;Ljava/lang/Class;)LU3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "+TT;>;)",
            "LU3/d;"
        }
    .end annotation

    .line 1
    const-string v0, "abstract type to map"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "concrete type to map to"

    .line 7
    .line 8
    invoke-virtual {p0, p2, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LU3/d;->g:LU3/a;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LU3/a;

    .line 16
    .line 17
    invoke-direct {v0}, LU3/a;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LU3/d;->g:LU3/a;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LU3/d;->g:LU3/a;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, LU3/a;->d(Ljava/lang/Class;Ljava/lang/Class;)LU3/a;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, LU3/d;->g:LU3/a;

    .line 29
    .line 30
    return-object p0
.end method

.method public g(Ljava/lang/Class;LG3/k;)LU3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "LG3/k<",
            "+TT;>;)",
            "LU3/d;"
        }
    .end annotation

    .line 1
    const-string v0, "type to register deserializer for"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "deserializer"

    .line 7
    .line 8
    invoke-virtual {p0, p2, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LU3/d;->d:LU3/b;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LU3/b;

    .line 16
    .line 17
    invoke-direct {v0}, LU3/b;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LU3/d;->d:LU3/b;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LU3/d;->d:LU3/b;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, LU3/b;->k(Ljava/lang/Class;LG3/k;)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public h(Ljava/lang/Class;LG3/p;)LU3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/p;",
            ")",
            "LU3/d;"
        }
    .end annotation

    .line 1
    const-string v0, "type to register key deserializer for"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key deserializer"

    .line 7
    .line 8
    invoke-virtual {p0, p2, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LU3/d;->f:LU3/c;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LU3/c;

    .line 16
    .line 17
    invoke-direct {v0}, LU3/c;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LU3/d;->f:LU3/c;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LU3/d;->f:LU3/c;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, LU3/c;->b(Ljava/lang/Class;LG3/p;)LU3/c;

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public i(Ljava/lang/Class;LG3/o;)LU3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+TT;>;",
            "LG3/o<",
            "TT;>;)",
            "LU3/d;"
        }
    .end annotation

    .line 1
    const-string v0, "type to register key serializer for"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key serializer"

    .line 7
    .line 8
    invoke-virtual {p0, p2, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LU3/d;->e:LU3/e;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LU3/e;

    .line 16
    .line 17
    invoke-direct {v0}, LU3/e;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LU3/d;->e:LU3/e;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LU3/d;->e:LU3/e;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, LU3/e;->k(Ljava/lang/Class;LG3/o;)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public j(LG3/o;)LU3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "*>;)",
            "LU3/d;"
        }
    .end annotation

    .line 1
    const-string v0, "serializer"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LU3/d;->c:LU3/e;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, LU3/e;

    .line 11
    .line 12
    invoke-direct {v0}, LU3/e;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LU3/d;->c:LU3/e;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LU3/d;->c:LU3/e;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, LU3/e;->j(LG3/o;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public k(Ljava/lang/Class;LG3/o;)LU3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+TT;>;",
            "LG3/o<",
            "TT;>;)",
            "LU3/d;"
        }
    .end annotation

    .line 1
    const-string v0, "type to register serializer for"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "serializer"

    .line 7
    .line 8
    invoke-virtual {p0, p2, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LU3/d;->c:LU3/e;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LU3/e;

    .line 16
    .line 17
    invoke-direct {v0}, LU3/e;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LU3/d;->c:LU3/e;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LU3/d;->c:LU3/e;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, LU3/e;->k(Ljava/lang/Class;LG3/o;)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public l(Ljava/lang/Class;LJ3/y;)LU3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LJ3/y;",
            ")",
            "LU3/d;"
        }
    .end annotation

    .line 1
    const-string v0, "class to register value instantiator for"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value instantiator"

    .line 7
    .line 8
    invoke-virtual {p0, p2, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LU3/d;->h:LU3/f;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LU3/f;

    .line 16
    .line 17
    invoke-direct {v0}, LU3/f;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LU3/d;->h:LU3/f;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LU3/d;->h:LU3/f;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, LU3/f;->b(Ljava/lang/Class;LJ3/y;)LU3/f;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, LU3/d;->h:LU3/f;

    .line 29
    .line 30
    return-object p0
.end method

.method public m(Ljava/util/Collection;)LU3/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/Class<",
            "*>;>;)",
            "LU3/d;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 11
    .line 12
    :cond_0
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/Class;

    .line 27
    .line 28
    const-string v1, "subtype to register"

    .line 29
    .line 30
    invoke-virtual {p0, v0, v1}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 34
    .line 35
    new-instance v2, LS3/b;

    .line 36
    .line 37
    invoke-direct {v2, v0}, LS3/b;-><init>(Ljava/lang/Class;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-object p0
.end method

.method public varargs n([LS3/b;)LU3/d;
    .locals 4

    .line 1
    iget-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 11
    .line 12
    :cond_0
    array-length v0, p1

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, v0, :cond_1

    .line 15
    .line 16
    aget-object v2, p1, v1

    .line 17
    .line 18
    const-string v3, "subtype to register"

    .line 19
    .line 20
    invoke-virtual {p0, v2, v3}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v3, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 24
    .line 25
    invoke-virtual {v3, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-object p0
.end method

.method public varargs o([Ljava/lang/Class;)LU3/d;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "*>;)",
            "LU3/d;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 11
    .line 12
    :cond_0
    array-length v0, p1

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, v0, :cond_1

    .line 15
    .line 16
    aget-object v2, p1, v1

    .line 17
    .line 18
    const-string v3, "subtype to register"

    .line 19
    .line 20
    invoke-virtual {p0, v2, v3}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v3, p0, LU3/d;->l:Ljava/util/LinkedHashSet;

    .line 24
    .line 25
    new-instance v4, LS3/b;

    .line 26
    .line 27
    invoke-direct {v4, v2}, LS3/b;-><init>(Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-object p0
.end method

.method public p(LU3/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU3/d;->g:LU3/a;

    .line 2
    .line 3
    return-void
.end method

.method public q(LJ3/g;)LU3/d;
    .locals 0

    .line 1
    iput-object p1, p0, LU3/d;->i:LJ3/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public r(LU3/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU3/d;->d:LU3/b;

    .line 2
    .line 3
    return-void
.end method

.method public s(LU3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU3/d;->f:LU3/c;

    .line 2
    .line 3
    return-void
.end method

.method public t(LU3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU3/d;->e:LU3/e;

    .line 2
    .line 3
    return-void
.end method

.method public u(Ljava/lang/Class;Ljava/lang/Class;)LU3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "LU3/d;"
        }
    .end annotation

    .line 1
    const-string v0, "target type"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mixin class"

    .line 7
    .line 8
    invoke-virtual {p0, p2, v0}, LU3/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LU3/d;->k:Ljava/util/HashMap;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LU3/d;->k:Ljava/util/HashMap;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LU3/d;->k:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public v(LG3/z;)LU3/d;
    .locals 0

    .line 1
    iput-object p1, p0, LU3/d;->m:LG3/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    iget-object v0, p0, LU3/d;->b:Lcom/fasterxml/jackson/core/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public w(LW3/h;)LU3/d;
    .locals 0

    .line 1
    iput-object p1, p0, LU3/d;->j:LW3/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public x(LU3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU3/d;->c:LU3/e;

    .line 2
    .line 3
    return-void
.end method

.method public y(LU3/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU3/d;->h:LU3/f;

    .line 2
    .line 3
    return-void
.end method
