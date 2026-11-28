.class public final LBi/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LBi/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBi/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LBi/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LBi/j;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lyi/p;

    .line 11
    .line 12
    invoke-virtual {v2}, Lyi/p;->getParameters()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/lang/Iterable;

    .line 17
    .line 18
    instance-of v2, p0, Ljava/util/Collection;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    move-object v2, p0

    .line 23
    check-cast v2, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lvi/k;

    .line 47
    .line 48
    invoke-interface {v2}, Lvi/k;->getType()Lyi/e0;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Lyi/p0;->h(Lvi/p;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    move v0, v1

    .line 59
    :cond_2
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :pswitch_0
    check-cast v2, LRi/v;

    .line 65
    .line 66
    iget-object p0, v2, LRi/v;->o:LUi/g;

    .line 67
    .line 68
    invoke-interface {p0}, LUi/g;->t()Ljava/util/Collection;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Ljava/lang/Iterable;

    .line 73
    .line 74
    invoke-static {p0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :pswitch_1
    check-cast v2, LBi/m;

    .line 80
    .line 81
    invoke-virtual {v2}, LBi/m;->l()LHi/N;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    sget-object v3, LBi/s;->l:Ldj/c;

    .line 86
    .line 87
    invoke-virtual {p0, v3}, LHi/N;->o0(Ldj/c;)LEi/P;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {v2}, LBi/m;->l()LHi/N;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    sget-object v4, LBi/s;->n:Ldj/c;

    .line 96
    .line 97
    invoke-virtual {v3, v4}, LHi/N;->o0(Ldj/c;)LEi/P;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {v2}, LBi/m;->l()LHi/N;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    sget-object v5, LBi/s;->o:Ldj/c;

    .line 106
    .line 107
    invoke-virtual {v4, v5}, LHi/N;->o0(Ldj/c;)LEi/P;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-virtual {v2}, LBi/m;->l()LHi/N;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    sget-object v5, LBi/s;->m:Ldj/c;

    .line 116
    .line 117
    invoke-virtual {v2, v5}, LHi/N;->o0(Ldj/c;)LEi/P;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    const/4 v5, 0x4

    .line 122
    new-array v5, v5, [LEi/P;

    .line 123
    .line 124
    aput-object p0, v5, v0

    .line 125
    .line 126
    aput-object v3, v5, v1

    .line 127
    .line 128
    const/4 p0, 0x2

    .line 129
    aput-object v4, v5, p0

    .line 130
    .line 131
    const/4 p0, 0x3

    .line 132
    aput-object v2, v5, p0

    .line 133
    .line 134
    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
