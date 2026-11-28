.class public final LRi/w;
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
    iput p2, p0, LRi/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRi/w;->b:Ljava/lang/Object;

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
    .locals 7

    .line 1
    iget v0, p0, LRi/w;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRi/w;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/y$a;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/y$a;->a()Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lyi/y$a;->n:[Lvi/l;

    .line 15
    .line 16
    const/16 v2, 0xb

    .line 17
    .line 18
    aget-object v1, v1, v2

    .line 19
    .line 20
    iget-object p0, p0, Lyi/y$a;->j:Lyi/j0$a;

    .line 21
    .line 22
    invoke-virtual {p0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v1, "getValue(...)"

    .line 27
    .line 28
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    check-cast p0, Ljava/util/Collection;

    .line 32
    .line 33
    check-cast p0, Ljava/lang/Iterable;

    .line 34
    .line 35
    invoke-static {p0, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :pswitch_0
    iget-object p0, p0, LRi/w;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LRi/z;

    .line 43
    .line 44
    iget-object v0, p0, LRi/z;->h:LQi/i;

    .line 45
    .line 46
    iget-object v0, v0, LQi/i;->a:LQi/c;

    .line 47
    .line 48
    iget-object v1, p0, LHi/P;->e:Ldj/c;

    .line 49
    .line 50
    iget-object v1, v1, Ldj/c;->a:Ldj/d;

    .line 51
    .line 52
    iget-object v1, v1, Ldj/d;->a:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v0, v0, LQi/c;->l:LWi/z;

    .line 55
    .line 56
    invoke-interface {v0, v1}, LWi/z;->a(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 62
    .line 63
    .line 64
    sget-object v1, Lbi/w;->a:Lbi/w;

    .line 65
    .line 66
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {v2}, Llj/b;->c(Ljava/lang/String;)Llj/b;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    new-instance v4, Ldj/c;

    .line 83
    .line 84
    const/16 v5, 0x2e

    .line 85
    .line 86
    iget-object v3, v3, Llj/b;->a:Ljava/lang/String;

    .line 87
    .line 88
    const/16 v6, 0x2f

    .line 89
    .line 90
    invoke-virtual {v3, v6, v5}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-direct {v4, v3}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v3, Ldj/b;

    .line 98
    .line 99
    invoke-virtual {v4}, Ldj/c;->b()Ldj/c;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    iget-object v4, v4, Ldj/c;->a:Ldj/d;

    .line 104
    .line 105
    invoke-virtual {v4}, Ldj/d;->f()Ldj/f;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-direct {v3, v5, v4}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 110
    .line 111
    .line 112
    iget-object v4, p0, LRi/z;->h:LQi/i;

    .line 113
    .line 114
    iget-object v4, v4, LQi/i;->a:LQi/c;

    .line 115
    .line 116
    iget-object v5, p0, LRi/z;->j:Lcj/e;

    .line 117
    .line 118
    iget-object v4, v4, LQi/c;->c:LJi/g;

    .line 119
    .line 120
    invoke-static {v4, v3, v5}, LWi/t;->a(LWi/s;Ldj/b;Lcj/e;)LWi/u;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    if-eqz v3, :cond_1

    .line 125
    .line 126
    new-instance v4, Lkotlin/Pair;

    .line 127
    .line 128
    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_1
    const/4 v4, 0x0

    .line 133
    :goto_1
    if-eqz v4, :cond_0

    .line 134
    .line 135
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_2
    invoke-static {v0}, Lbi/H;->y(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    return-object p0

    .line 144
    nop

    .line 145
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
