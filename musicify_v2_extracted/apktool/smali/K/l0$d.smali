.class public final synthetic LK/l0$d;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK/l0;-><init>(LQ/k;ILoi/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1019
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/p<",
        "LT0/G;",
        "LT0/G;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LT0/G;

    .line 2
    .line 3
    check-cast p2, LT0/G;

    .line 4
    .line 5
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, LK/l0;

    .line 8
    .line 9
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    invoke-interface {p2}, LT0/G;->a()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-interface {p1}, LT0/G;->a()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-ne p2, p1, :cond_1

    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_1
    iget-object p1, p0, LK/l0;->T:Loi/l;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    :cond_2
    const/4 p1, 0x0

    .line 39
    if-eqz p2, :cond_5

    .line 40
    .line 41
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    new-instance v1, LK/m0;

    .line 46
    .line 47
    invoke-direct {v1, p0, p1}, LK/m0;-><init>(LK/l0;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    const/4 v2, 0x3

    .line 51
    invoke-static {v0, p1, p1, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 52
    .line 53
    .line 54
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 55
    .line 56
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 57
    .line 58
    .line 59
    new-instance v1, LK/k0;

    .line 60
    .line 61
    const/4 v2, 0x0

    .line 62
    invoke-direct {v1, v0, v2, p0}, LK/k0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p0, v1}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v0, Lm1/w0;

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-interface {v0}, Lm1/w0;->a()LW/b0;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    move-object v0, p1

    .line 80
    :goto_0
    iput-object v0, p0, LK/l0;->V:Lm1/w0$a;

    .line 81
    .line 82
    iget-object v0, p0, LK/l0;->W:Lo1/d0;

    .line 83
    .line 84
    if-eqz v0, :cond_7

    .line 85
    .line 86
    invoke-virtual {v0}, Lo1/d0;->n1()LO0/i$c;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 91
    .line 92
    if-eqz v0, :cond_7

    .line 93
    .line 94
    invoke-virtual {p0}, LK/l0;->v2()LK/n0;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-nez v0, :cond_4

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    throw p1

    .line 102
    :cond_5
    iget-object v0, p0, LK/l0;->V:Lm1/w0$a;

    .line 103
    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    invoke-interface {v0}, Lm1/w0$a;->release()V

    .line 107
    .line 108
    .line 109
    :cond_6
    iput-object p1, p0, LK/l0;->V:Lm1/w0$a;

    .line 110
    .line 111
    invoke-virtual {p0}, LK/l0;->v2()LK/n0;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-nez v0, :cond_b

    .line 116
    .line 117
    :cond_7
    :goto_1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0}, Lo1/E;->Q()V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, LK/l0;->Q:LQ/k;

    .line 125
    .line 126
    if-eqz v0, :cond_a

    .line 127
    .line 128
    if-eqz p2, :cond_9

    .line 129
    .line 130
    iget-object p2, p0, LK/l0;->U:LQ/d;

    .line 131
    .line 132
    if-eqz p2, :cond_8

    .line 133
    .line 134
    new-instance v1, LQ/e;

    .line 135
    .line 136
    invoke-direct {v1, p2}, LQ/e;-><init>(LQ/d;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, v0, v1}, LK/l0;->u2(LQ/k;LQ/j;)V

    .line 140
    .line 141
    .line 142
    iput-object p1, p0, LK/l0;->U:LQ/d;

    .line 143
    .line 144
    :cond_8
    new-instance p1, LQ/d;

    .line 145
    .line 146
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, v0, p1}, LK/l0;->u2(LQ/k;LQ/j;)V

    .line 150
    .line 151
    .line 152
    iput-object p1, p0, LK/l0;->U:LQ/d;

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_9
    iget-object p2, p0, LK/l0;->U:LQ/d;

    .line 156
    .line 157
    if-eqz p2, :cond_a

    .line 158
    .line 159
    new-instance v1, LQ/e;

    .line 160
    .line 161
    invoke-direct {v1, p2}, LQ/e;-><init>(LQ/d;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0, v0, v1}, LK/l0;->u2(LQ/k;LQ/j;)V

    .line 165
    .line 166
    .line 167
    iput-object p1, p0, LK/l0;->U:LQ/d;

    .line 168
    .line 169
    :cond_a
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 170
    .line 171
    return-object p0

    .line 172
    :cond_b
    throw p1
.end method
