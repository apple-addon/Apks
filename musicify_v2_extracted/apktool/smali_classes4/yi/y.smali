.class public final Lyi/y;
.super Lyi/E;
.source "MusicApp"

# interfaces
.implements Lvi/d;
.implements Lyi/A;
.implements Lyi/g0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyi/y$a;,
        Lyi/y$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lyi/E;",
        "Lvi/d<",
        "TT;>;",
        "Lyi/A;",
        "Lyi/g0;"
    }
.end annotation


# static fields
.field public static final synthetic d:I


# instance fields
.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "jClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lyi/E;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lyi/y;->b:Ljava/lang/Class;

    .line 10
    .line 11
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    .line 12
    .line 13
    new-instance v0, Lyi/q;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lyi/q;-><init>(Lyi/y;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lyi/y;->c:Ljava/lang/Object;

    .line 23
    .line 24
    return-void
.end method

.method public static z(Ldj/b;LJi/j;)LHi/q;
    .locals 7

    .line 1
    new-instance v0, LHi/q;

    .line 2
    .line 3
    new-instance v1, LHi/u;

    .line 4
    .line 5
    iget-object p1, p1, LJi/j;->a:Lqj/l;

    .line 6
    .line 7
    iget-object v2, p1, Lqj/l;->b:LEi/D;

    .line 8
    .line 9
    iget-object v3, p0, Ldj/b;->a:Ldj/c;

    .line 10
    .line 11
    invoke-direct {v1, v2, v3}, LHi/u;-><init>(LEi/D;Ldj/c;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ldj/b;->f()Ldj/f;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget-object v3, LEi/B;->FINAL:LEi/B;

    .line 19
    .line 20
    sget-object v4, LEi/f;->CLASS:LEi/f;

    .line 21
    .line 22
    iget-object p0, p1, Lqj/l;->b:LEi/D;

    .line 23
    .line 24
    invoke-interface {p0}, LEi/D;->j()LBi/m;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string v5, "Any"

    .line 29
    .line 30
    invoke-virtual {p0, v5}, LBi/m;->k(Ljava/lang/String;)LEi/e;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-interface {p0}, LEi/e;->m()Luj/H;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    move-object v5, p0

    .line 43
    check-cast v5, Ljava/util/Collection;

    .line 44
    .line 45
    iget-object v6, p1, Lqj/l;->a:Ltj/c;

    .line 46
    .line 47
    invoke-direct/range {v0 .. v6}, LHi/q;-><init>(LEi/k;Ldj/f;LEi/B;LEi/f;Ljava/util/Collection;Ltj/c;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, Lyi/z;

    .line 51
    .line 52
    invoke-direct {p0, v6, v0}, Lnj/g;-><init>(Ltj/c;LHi/d;)V

    .line 53
    .line 54
    .line 55
    sget-object p1, Lbi/z;->a:Lbi/z;

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    invoke-virtual {v0, p0, p1, v1}, LHi/q;->U(Lnj/l;Ljava/util/Set;LHi/o;)V

    .line 59
    .line 60
    .line 61
    return-object v0
.end method


# virtual methods
.method public final A()Ldj/b;
    .locals 2

    .line 1
    sget-object v0, Lyi/n0;->a:Ldj/b;

    .line 2
    .line 3
    iget-object p0, p0, Lyi/y;->b:Ljava/lang/Class;

    .line 4
    .line 5
    const-string v0, "klass"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "getComponentType(...)"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Llj/c;->g(Ljava/lang/String;)Llj/c;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Llj/c;->p()LBi/p;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    :cond_0
    if-eqz v1, :cond_1

    .line 45
    .line 46
    new-instance p0, Ldj/b;

    .line 47
    .line 48
    sget-object v0, LBi/s;->l:Ldj/c;

    .line 49
    .line 50
    invoke-virtual {v1}, LBi/p;->n()Ldj/f;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-direct {p0, v0, v1}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 55
    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_1
    sget-object p0, LBi/s$a;->g:Ldj/d;

    .line 59
    .line 60
    invoke-virtual {p0}, Ldj/d;->g()Ldj/c;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    new-instance v0, Ldj/b;

    .line 65
    .line 66
    invoke-virtual {p0}, Ldj/c;->b()Ldj/c;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 71
    .line 72
    invoke-virtual {p0}, Ldj/d;->f()Ldj/f;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-direct {v0, v1, p0}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 77
    .line 78
    .line 79
    return-object v0

    .line 80
    :cond_2
    sget-object v0, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 81
    .line 82
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    sget-object p0, Lyi/n0;->a:Ldj/b;

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {v0}, Llj/c;->g(Ljava/lang/String;)Llj/c;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Llj/c;->p()LBi/p;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    :cond_4
    if-eqz v1, :cond_5

    .line 110
    .line 111
    new-instance p0, Ldj/b;

    .line 112
    .line 113
    sget-object v0, LBi/s;->l:Ldj/c;

    .line 114
    .line 115
    invoke-virtual {v1}, LBi/p;->p()Ldj/f;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-direct {p0, v0, v1}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 120
    .line 121
    .line 122
    return-object p0

    .line 123
    :cond_5
    invoke-static {p0}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    iget-boolean v0, p0, Ldj/b;->c:Z

    .line 128
    .line 129
    if-nez v0, :cond_6

    .line 130
    .line 131
    sget-object v0, LDi/c;->a:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {p0}, Ldj/b;->a()Ldj/c;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    const-string v1, "fqName"

    .line 138
    .line 139
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    sget-object v1, LDi/c;->h:Ljava/util/HashMap;

    .line 143
    .line 144
    iget-object v0, v0, Ldj/c;->a:Ldj/d;

    .line 145
    .line 146
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Ldj/b;

    .line 151
    .line 152
    if-eqz v0, :cond_6

    .line 153
    .line 154
    return-object v0

    .line 155
    :cond_6
    return-object p0
.end method

.method public final B()LEi/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/y;->c:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lyi/y$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Lyi/y$a;->b()LEi/e;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    sget-object v0, LKi/f;->a:Ljava/util/List;

    .line 2
    .line 3
    iget-object p0, p0, Lyi/y;->b:Ljava/lang/Class;

    .line 4
    .line 5
    const-string v0, "<this>"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v0, LKi/f;->d:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-static {p0, p1}, Lkotlin/jvm/internal/J;->e(ILjava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0

    .line 29
    :cond_0
    sget-object v0, LKi/f;->c:Ljava/util/Map;

    .line 30
    .line 31
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/lang/Class;

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object p0, v0

    .line 41
    :goto_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lyi/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lni/a;->i(Lvi/d;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p1, Lvi/d;

    .line 10
    .line 11
    invoke-static {p1}, Lni/a;->i(Lvi/d;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final f()Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lvi/g<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyi/y;->c:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lyi/y$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lyi/y$a;->n:[Lvi/l;

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    aget-object v0, v0, v1

    .line 16
    .line 17
    iget-object p0, p0, Lyi/y$a;->f:Lyi/j0$a;

    .line 18
    .line 19
    invoke-virtual {p0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v0, "getValue(...)"

    .line 24
    .line 25
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast p0, Ljava/util/Collection;

    .line 29
    .line 30
    return-object p0
.end method

.method public final g()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyi/y;->b:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bridge synthetic getDescriptor()LEi/h;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final h()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lyi/y;->c:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lyi/y$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lyi/y$a;->n:[Lvi/l;

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    aget-object v0, v0, v1

    .line 16
    .line 17
    iget-object p0, p0, Lyi/y$a;->e:Lyi/j0$a;

    .line 18
    .line 19
    invoke-virtual {p0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Ljava/lang/String;

    .line 24
    .line 25
    return-object p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    invoke-static {p0}, Lni/a;->i(Lvi/d;)Ljava/lang/Class;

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

.method public final i()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lyi/y;->c:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lyi/y$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lyi/y$a;->n:[Lvi/l;

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    aget-object v0, v0, v1

    .line 16
    .line 17
    iget-object p0, p0, Lyi/y$a;->d:Lyi/j0$a;

    .line 18
    .line 19
    invoke-virtual {p0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Ljava/lang/String;

    .line 24
    .line 25
    return-object p0
.end method

.method public final n()Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LEi/j;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/e;->getKind()LEi/f;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, LEi/f;->INTERFACE:LEi/f;

    .line 10
    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, LEi/e;->getKind()LEi/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LEi/f;->OBJECT:LEi/f;

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {p0}, LEi/e;->f()Ljava/util/Collection;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v0, "getConstructors(...)"

    .line 27
    .line 28
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    :goto_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 33
    .line 34
    return-object p0
.end method

.method public final o(Ldj/f;)Ljava/util/Collection;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            ")",
            "Ljava/util/Collection<",
            "LEi/v;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LEi/e;->m()Luj/H;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Luj/z;->l()Lnj/l;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, LMi/c;->FROM_REFLECTION:LMi/c;

    .line 14
    .line 15
    invoke-interface {v0, p1, v1}, Lnj/l;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p0}, LEi/e;->j0()Lnj/l;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v2, "getStaticScope(...)"

    .line 28
    .line 29
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p0, p1, v1}, Lnj/l;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Ljava/lang/Iterable;

    .line 37
    .line 38
    invoke-static {p0, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public final p(I)LEi/U;
    .locals 9

    .line 1
    iget-object v0, p0, Lyi/y;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "DefaultImpls"

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Class;->isInterface()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lyi/y;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lyi/y;->p(I)LEi/U;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_0
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    instance-of v1, v0, Lsj/j;

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    check-cast v0, Lsj/j;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move-object v0, v2

    .line 51
    :goto_0
    if-eqz v0, :cond_2

    .line 52
    .line 53
    sget-object v1, Lbj/a;->j:Lej/h$f;

    .line 54
    .line 55
    const-string v3, "classLocalVariable"

    .line 56
    .line 57
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object v3, v0, Lsj/j;->e:LYi/b;

    .line 61
    .line 62
    invoke-static {v3, v1, p1}, Laj/e;->b(Lej/h$d;Lej/h$f;I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    move-object v4, p1

    .line 67
    check-cast v4, LYi/m;

    .line 68
    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    iget-object p1, v0, Lsj/j;->x:Lqj/n;

    .line 72
    .line 73
    iget-object v5, p1, Lqj/n;->b:Laj/c;

    .line 74
    .line 75
    iget-object v6, p1, Lqj/n;->d:Laj/g;

    .line 76
    .line 77
    sget-object v8, Lyi/y$c;->a:Lyi/y$c;

    .line 78
    .line 79
    iget-object v3, p0, Lyi/y;->b:Ljava/lang/Class;

    .line 80
    .line 81
    iget-object v7, v0, Lsj/j;->f:Laj/a;

    .line 82
    .line 83
    invoke-static/range {v3 .. v8}, Lyi/p0;->f(Ljava/lang/Class;Lej/h$d;Laj/c;Laj/g;Laj/a;Loi/p;)LEi/a;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    check-cast p0, LEi/U;

    .line 88
    .line 89
    return-object p0

    .line 90
    :cond_2
    return-object v2
.end method

.method public final q()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/e;->q()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final t(Ldj/f;)Ljava/util/Collection;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            ")",
            "Ljava/util/Collection<",
            "LEi/U;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LEi/e;->m()Luj/H;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Luj/z;->l()Lnj/l;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, LMi/c;->FROM_REFLECTION:LMi/c;

    .line 14
    .line 15
    invoke-interface {v0, p1, v1}, Lnj/l;->b(Ldj/f;LMi/c;)Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p0}, LEi/e;->j0()Lnj/l;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v2, "getStaticScope(...)"

    .line 28
    .line 29
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p0, p1, v1}, Lnj/l;->b(Ldj/f;LMi/c;)Ljava/util/Collection;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Ljava/lang/Iterable;

    .line 37
    .line 38
    invoke-static {p0, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "class "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lyi/y;->A()Ldj/b;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    iget-object v1, p0, Ldj/b;->a:Ldj/c;

    .line 13
    .line 14
    iget-object v2, v1, Ldj/c;->a:Ldj/d;

    .line 15
    .line 16
    invoke-virtual {v2}, Ldj/d;->c()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/16 v3, 0x2e

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const-string v1, ""

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    iget-object v1, v1, Ldj/c;->a:Ldj/d;

    .line 33
    .line 34
    iget-object v1, v1, Ldj/d;->a:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v2, v1, v3}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :goto_0
    iget-object p0, p0, Ldj/b;->b:Ldj/c;

    .line 41
    .line 42
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 43
    .line 44
    iget-object p0, p0, Ldj/d;->a:Ljava/lang/String;

    .line 45
    .line 46
    const/16 v2, 0x24

    .line 47
    .line 48
    invoke-static {p0, v3, v2}, LGj/w;->C(Ljava/lang/String;CC)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    new-instance v2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0
.end method
