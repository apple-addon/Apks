.class public final LWi/j$a$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWi/u$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWi/j$a;->f(Ldj/f;)LWi/u$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lij/g<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final synthetic b:LWi/j;

.field public final synthetic c:Ldj/f;

.field public final synthetic d:LWi/j$a;


# direct methods
.method public constructor <init>(LWi/j;Ldj/f;LWi/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWi/j$a$b;->b:LWi/j;

    .line 5
    .line 6
    iput-object p2, p0, LWi/j$a$b;->c:Ldj/f;

    .line 7
    .line 8
    iput-object p3, p0, LWi/j$a$b;->d:LWi/j$a;

    .line 9
    .line 10
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LWi/j$a$b;->a:Ljava/util/ArrayList;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, LWi/j$a$b;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, LWi/j$a$b;->d:LWi/j$a;

    .line 4
    .line 5
    check-cast v1, LWi/k;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string v2, "elements"

    .line 11
    .line 12
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LWi/j$a$b;->c:Ldj/f;

    .line 16
    .line 17
    iget-object v2, v1, LWi/k;->d:LEi/e;

    .line 18
    .line 19
    invoke-static {p0, v2}, LL0/a;->l(Ldj/f;LEi/e;)LEi/n0;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    iget-object v1, v1, LWi/k;->b:Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-static {v0}, LB3/h;->h(Ljava/util/ArrayList;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v2}, LEi/m0;->getType()Luj/z;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const-string v3, "getType(...)"

    .line 36
    .line 37
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, Lij/y;

    .line 41
    .line 42
    invoke-direct {v3, v0, v2}, Lij/y;-><init>(Ljava/util/List;Luj/z;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    iget-object v2, v1, LWi/k;->e:Ldj/b;

    .line 50
    .line 51
    iget-object v3, v1, LWi/k;->c:LWi/j;

    .line 52
    .line 53
    invoke-virtual {v3, v2}, LWi/f;->o(Ldj/b;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Ldj/f;->e()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const-string v2, "value"

    .line 64
    .line 65
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_3

    .line 70
    .line 71
    new-instance p0, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_2

    .line 85
    .line 86
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    instance-of v3, v2, Lij/a;

    .line 91
    .line 92
    if-eqz v3, :cond_1

    .line 93
    .line 94
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    iget-object v0, v1, LWi/k;->f:Ljava/util/List;

    .line 99
    .line 100
    check-cast v0, Ljava/util/Collection;

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_3

    .line 111
    .line 112
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Lij/a;

    .line 117
    .line 118
    iget-object v1, v1, Lij/g;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v1, LFi/b;

    .line 121
    .line 122
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_3
    return-void
.end method

.method public final b(Lij/f;)V
    .locals 2

    .line 1
    iget-object p0, p0, LWi/j$a$b;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v0, Lij/t;

    .line 4
    .line 5
    new-instance v1, Lij/t$a$b;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Lij/t$a$b;-><init>(Lij/f;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final c(Ldj/b;)LWi/u$a;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LEi/b0;->a:LEi/b0$a;

    .line 7
    .line 8
    iget-object v2, p0, LWi/j$a$b;->b:LWi/j;

    .line 9
    .line 10
    invoke-virtual {v2, p1, v1, v0}, LWi/j;->p(Ldj/b;LEi/b0;Ljava/util/List;)LWi/k;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v1, LWi/j$a$b$a;

    .line 15
    .line 16
    invoke-direct {v1, p1, p0, v0}, LWi/j$a$b$a;-><init>(LWi/k;LWi/j$a$b;Ljava/util/ArrayList;)V

    .line 17
    .line 18
    .line 19
    return-object v1
.end method

.method public final d(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LWi/j$a$b;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, LWi/j$a$b;->b:LWi/j;

    .line 4
    .line 5
    iget-object p0, p0, LWi/j$a$b;->c:Ldj/f;

    .line 6
    .line 7
    invoke-static {v1, p0, p1}, LWi/j;->t(LWi/j;Ldj/f;Ljava/lang/Object;)Lij/g;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final e(Ldj/b;Ldj/f;)V
    .locals 1

    .line 1
    iget-object p0, p0, LWi/j$a$b;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v0, Lij/j;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Lij/j;-><init>(Ldj/b;Ldj/f;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
