.class public abstract LUf/k;
.super Ljava/util/AbstractCollection;
.source "MusicApp"

# interfaces
.implements LUf/f0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LUf/k$b;,
        LUf/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/AbstractCollection<",
        "TE;>;",
        "LUf/f0<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public transient a:LUf/k$a;

.field public transient b:LUf/k$b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final add(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    check-cast p0, LUf/h;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0, p1}, LUf/h;->d(ILjava/lang/Object;)I

    .line 5
    .line 6
    .line 7
    return v0
.end method

.method public final addAll(Ljava/util/Collection;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TE;>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LUf/f0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_6

    .line 8
    .line 9
    check-cast p1, LUf/f0;

    .line 10
    .line 11
    instance-of v0, p1, LUf/h;

    .line 12
    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    check-cast p1, LUf/h;

    .line 16
    .line 17
    invoke-virtual {p1}, LUf/k;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_0
    iget-object v0, p1, LUf/h;->c:LUf/i0;

    .line 25
    .line 26
    iget v0, v0, LUf/i0;->c:I

    .line 27
    .line 28
    const/4 v2, -0x1

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    :cond_1
    move v1, v2

    .line 32
    :cond_2
    :goto_0
    if-ltz v1, :cond_5

    .line 33
    .line 34
    iget-object v0, p1, LUf/h;->c:LUf/i0;

    .line 35
    .line 36
    iget v3, v0, LUf/i0;->c:I

    .line 37
    .line 38
    invoke-static {v1, v3}, LF3/m;->s(II)V

    .line 39
    .line 40
    .line 41
    iget-object v0, v0, LUf/i0;->a:[Ljava/lang/Object;

    .line 42
    .line 43
    aget-object v0, v0, v1

    .line 44
    .line 45
    iget-object v3, p1, LUf/h;->c:LUf/i0;

    .line 46
    .line 47
    invoke-virtual {v3, v1}, LUf/i0;->c(I)I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    move-object v4, p0

    .line 52
    check-cast v4, LUf/h;

    .line 53
    .line 54
    invoke-virtual {v4, v3, v0}, LUf/h;->d(ILjava/lang/Object;)I

    .line 55
    .line 56
    .line 57
    iget-object v0, p1, LUf/h;->c:LUf/i0;

    .line 58
    .line 59
    add-int/lit8 v1, v1, 0x1

    .line 60
    .line 61
    iget v0, v0, LUf/i0;->c:I

    .line 62
    .line 63
    if-ge v1, v0, :cond_1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_4

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    invoke-interface {p1}, LUf/f0;->entrySet()Ljava/util/Set;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, LUf/f0$a;

    .line 92
    .line 93
    invoke-interface {v0}, LUf/f0$a;->a()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v0}, LUf/f0$a;->getCount()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    move-object v2, p0

    .line 102
    check-cast v2, LUf/h;

    .line 103
    .line 104
    invoke-virtual {v2, v0, v1}, LUf/h;->d(ILjava/lang/Object;)I

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    const/4 p0, 0x1

    .line 109
    return p0

    .line 110
    :cond_6
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_7

    .line 115
    .line 116
    :goto_2
    return v1

    .line 117
    :cond_7
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-static {p0, p1}, LUf/Q;->a(Ljava/util/Collection;Ljava/util/Iterator;)Z

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    return p0
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p0, LUf/h;

    .line 2
    .line 3
    iget-object p0, p0, LUf/h;->c:LUf/i0;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LUf/i0;->b(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-lez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final e0()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LUf/k;->a:LUf/k$a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LUf/k$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LUf/k$a;-><init>(LUf/k;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LUf/k;->a:LUf/k$a;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public final entrySet()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "LUf/f0$a<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LUf/k;->b:LUf/k$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LUf/k$b;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LUf/k$b;-><init>(LUf/k;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LUf/k;->b:LUf/k$b;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LUf/g0;->a(LUf/f0;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/k;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/AbstractSet;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/util/AbstractSet;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final isEmpty()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/k;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/AbstractCollection;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    check-cast p0, LUf/h;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0, p1}, LUf/h;->f(ILjava/lang/Object;)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    if-lez p0, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final removeAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LUf/f0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LUf/f0;

    .line 6
    .line 7
    invoke-interface {p1}, LUf/f0;->e0()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-virtual {p0}, LUf/k;->e0()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LUf/v0$c;

    .line 16
    .line 17
    invoke-static {p0, p1}, LUf/v0;->e(Ljava/util/Set;Ljava/util/Collection;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final retainAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LUf/f0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p1, LUf/f0;

    .line 9
    .line 10
    invoke-interface {p1}, LUf/f0;->e0()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :cond_0
    invoke-virtual {p0}, LUf/k;->e0()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LUf/v0$c;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LUf/v0$c;->retainAll(Ljava/util/Collection;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/k;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
