.class public final Lij/t;
.super Lij/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lij/t$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lij/g<",
        "Lij/t$a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ldj/b;I)V
    .locals 1

    .line 1
    new-instance v0, Lij/f;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lij/f;-><init>(Ldj/b;I)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lij/t$a$b;

    .line 7
    .line 8
    invoke-direct {p1, v0}, Lij/t$a$b;-><init>(Lij/f;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(LEi/D;)Luj/z;
    .locals 7

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Luj/W;->b:Luj/W$a;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object v0, Luj/W;->c:Luj/W;

    .line 12
    .line 13
    invoke-interface {p1}, LEi/D;->j()LBi/m;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object v2, LBi/s$a;->Q:Ldj/d;

    .line 21
    .line 22
    invoke-virtual {v2}, Ldj/d;->g()Ldj/c;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, LBi/m;->j(Ldj/c;)LEi/e;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Luj/f0;

    .line 31
    .line 32
    iget-object p0, p0, Lij/g;->a:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v3, p0

    .line 35
    check-cast v3, Lij/t$a;

    .line 36
    .line 37
    instance-of v4, v3, Lij/t$a$a;

    .line 38
    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    check-cast p0, Lij/t$a$a;

    .line 42
    .line 43
    iget-object p0, p0, Lij/t$a$a;->a:Luj/z;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    instance-of v3, v3, Lij/t$a$b;

    .line 47
    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    check-cast p0, Lij/t$a$b;

    .line 51
    .line 52
    iget-object p0, p0, Lij/t$a$b;->a:Lij/f;

    .line 53
    .line 54
    iget-object v3, p0, Lij/f;->a:Ldj/b;

    .line 55
    .line 56
    invoke-static {p1, v3}, LEi/u;->a(LEi/D;Ldj/b;)LEi/e;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    iget p0, p0, Lij/f;->b:I

    .line 61
    .line 62
    if-nez v4, :cond_1

    .line 63
    .line 64
    sget-object p1, Lwj/k;->UNRESOLVED_KCLASS_CONSTANT_VALUE:Lwj/k;

    .line 65
    .line 66
    invoke-virtual {v3}, Ldj/b;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    filled-new-array {v3, p0}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-static {p1, p0}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    goto :goto_1

    .line 83
    :cond_1
    invoke-interface {v4}, LEi/e;->m()Luj/H;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const-string v4, "getDefaultType(...)"

    .line 88
    .line 89
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v3}, LD1/c;->v(Luj/z;)Luj/o0;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    const/4 v4, 0x0

    .line 97
    :goto_0
    if-ge v4, p0, :cond_2

    .line 98
    .line 99
    invoke-interface {p1}, LEi/D;->j()LBi/m;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    sget-object v6, Luj/p0;->INVARIANT:Luj/p0;

    .line 104
    .line 105
    invoke-virtual {v5, v6, v3}, LBi/m;->i(Luj/p0;Luj/o0;)Luj/H;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    add-int/lit8 v4, v4, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_2
    move-object p0, v3

    .line 113
    :goto_1
    invoke-direct {v2, p0}, Luj/f0;-><init>(Luj/z;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-static {v0, v1, p0}, Luj/C;->b(Luj/W;LEi/e;Ljava/util/List;)Luj/H;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0

    .line 125
    :cond_3
    new-instance p0, Lai/n;

    .line 126
    .line 127
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 128
    .line 129
    .line 130
    throw p0
.end method
