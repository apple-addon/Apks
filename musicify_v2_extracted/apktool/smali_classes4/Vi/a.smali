.class public final LVi/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final a:LVi/a0;

.field public final b:LVi/d$a;


# direct methods
.method public constructor <init>(LVi/a0;LVi/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVi/a;->a:LVi/a0;

    .line 5
    .line 6
    iput-object p2, p0, LVi/a;->b:LVi/d$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    const-string v0, "$this$extractNullability"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LVi/a;->b:LVi/d$a;

    .line 7
    .line 8
    iget-object p0, p0, LVi/a;->a:LVi/a0;

    .line 9
    .line 10
    check-cast p1, LFi/b;

    .line 11
    .line 12
    instance-of v1, p1, LPi/g;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    move-object v1, p1

    .line 17
    check-cast v1, LPi/g;

    .line 18
    .line 19
    invoke-interface {v1}, LPi/g;->b()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_6

    .line 24
    .line 25
    :cond_0
    instance-of v1, p1, LRi/i;

    .line 26
    .line 27
    iget-object v2, p0, LVi/a0;->c:LQi/i;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v1, v2, LQi/i;->a:LQi/c;

    .line 32
    .line 33
    iget-object v1, v1, LQi/c;->t:LQi/d;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-object v1, p1

    .line 39
    check-cast v1, LRi/i;

    .line 40
    .line 41
    iget-boolean v1, v1, LRi/i;->h:Z

    .line 42
    .line 43
    if-nez v1, :cond_6

    .line 44
    .line 45
    sget-object v1, LNi/b;->TYPE_PARAMETER_BOUNDS:LNi/b;

    .line 46
    .line 47
    iget-object v3, p0, LVi/a0;->d:LNi/b;

    .line 48
    .line 49
    if-eq v3, v1, :cond_6

    .line 50
    .line 51
    :cond_1
    iget-object v0, v0, LVi/d$a;->a:Lxj/f;

    .line 52
    .line 53
    if-eqz v0, :cond_7

    .line 54
    .line 55
    check-cast v0, Luj/z;

    .line 56
    .line 57
    invoke-static {v0}, LBi/m;->G(Luj/z;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_7

    .line 62
    .line 63
    invoke-virtual {p0}, LVi/a0;->e()LNi/c;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    const-string v0, "annotation"

    .line 71
    .line 72
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    sget-object v0, LBi/s$a;->t:Ldj/c;

    .line 76
    .line 77
    invoke-virtual {p0, p1, v0}, LNi/a;->c(Ljava/lang/Object;Ldj/c;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const/4 v0, 0x0

    .line 82
    if-nez p1, :cond_2

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    invoke-virtual {p0, p1, v0}, LNi/a;->a(Ljava/lang/Object;Z)Ljava/util/ArrayList;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_3

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_5

    .line 105
    .line 106
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Ljava/lang/String;

    .line 111
    .line 112
    const-string v1, "TYPE"

    .line 113
    .line 114
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_4

    .line 119
    .line 120
    const/4 v0, 0x1

    .line 121
    :cond_5
    :goto_0
    if-eqz v0, :cond_7

    .line 122
    .line 123
    iget-object p0, v2, LQi/i;->a:LQi/c;

    .line 124
    .line 125
    iget-object p0, p0, LQi/c;->t:LQi/d;

    .line 126
    .line 127
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    :cond_6
    const/4 p0, 0x1

    .line 131
    goto :goto_1

    .line 132
    :cond_7
    const/4 p0, 0x0

    .line 133
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0
.end method
