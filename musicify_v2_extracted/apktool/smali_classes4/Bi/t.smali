.class public final LBi/t;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LHi/O;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LHi/O;

    .line 2
    .line 3
    new-instance v1, LHi/u;

    .line 4
    .line 5
    sget-object v2, Lwj/l;->a:Lwj/l;

    .line 6
    .line 7
    sget-object v2, Lwj/l;->b:Lwj/e;

    .line 8
    .line 9
    sget-object v3, LBi/s;->f:Ldj/c;

    .line 10
    .line 11
    invoke-direct {v1, v2, v3}, LHi/u;-><init>(LEi/D;Ldj/c;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, LEi/f;->INTERFACE:LEi/f;

    .line 15
    .line 16
    sget-object v3, LBi/s;->g:Ldj/c;

    .line 17
    .line 18
    iget-object v3, v3, Ldj/c;->a:Ldj/d;

    .line 19
    .line 20
    invoke-virtual {v3}, Ldj/d;->f()Ldj/f;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    sget-object v4, Ltj/c;->e:Ltj/c$a;

    .line 25
    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, LHi/O;-><init>(LHi/u;LEi/f;Ldj/f;Ltj/c$a;)V

    .line 27
    .line 28
    .line 29
    sget-object v1, LEi/B;->ABSTRACT:LEi/B;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    if-eqz v1, :cond_4

    .line 33
    .line 34
    iput-object v1, v0, LHi/O;->h:LEi/B;

    .line 35
    .line 36
    sget-object v1, LEi/q;->e:LEi/q$h;

    .line 37
    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    iput-object v1, v0, LHi/O;->j:LEi/q$h;

    .line 41
    .line 42
    sget-object v1, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 43
    .line 44
    const-string v3, "T"

    .line 45
    .line 46
    invoke-static {v3}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const/4 v5, 0x0

    .line 51
    invoke-static {v0, v1, v3, v5, v4}, LHi/c0;->Q0(LHi/d;Luj/p0;Ldj/f;ILtj/c;)LHi/c0;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iget-object v3, v0, LHi/O;->l:Ljava/util/ArrayList;

    .line 60
    .line 61
    if-nez v3, :cond_2

    .line 62
    .line 63
    new-instance v3, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 66
    .line 67
    .line 68
    iput-object v3, v0, LHi/O;->l:Ljava/util/ArrayList;

    .line 69
    .line 70
    new-instance v1, Luj/j;

    .line 71
    .line 72
    iget-object v4, v0, LHi/O;->x:Ljava/util/ArrayList;

    .line 73
    .line 74
    iget-object v5, v0, LHi/O;->y:Ltj/c$a;

    .line 75
    .line 76
    invoke-direct {v1, v0, v3, v4, v5}, Luj/j;-><init>(LHi/J;Ljava/util/List;Ljava/util/Collection;Ltj/c;)V

    .line 77
    .line 78
    .line 79
    iput-object v1, v0, LHi/O;->k:Luj/j;

    .line 80
    .line 81
    sget-object v1, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 82
    .line 83
    if-eqz v1, :cond_1

    .line 84
    .line 85
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_0

    .line 94
    .line 95
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, LEi/v;

    .line 100
    .line 101
    check-cast v2, LHi/o;

    .line 102
    .line 103
    invoke-virtual {v0}, LHi/d;->m()Luj/H;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v2, v3}, LHi/D;->V0(Luj/H;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_0
    sput-object v0, LBi/t;->a:LHi/O;

    .line 112
    .line 113
    return-void

    .line 114
    :cond_1
    const/16 v0, 0xd

    .line 115
    .line 116
    invoke-static {v0}, LHi/O;->u(I)V

    .line 117
    .line 118
    .line 119
    throw v2

    .line 120
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 121
    .line 122
    new-instance v2, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    const-string v3, "Type parameters are already set for "

    .line 125
    .line 126
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0}, LHi/d;->getName()Ldj/f;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw v1

    .line 144
    :cond_3
    const/16 v0, 0x9

    .line 145
    .line 146
    invoke-static {v0}, LHi/O;->u(I)V

    .line 147
    .line 148
    .line 149
    throw v2

    .line 150
    :cond_4
    const/4 v0, 0x6

    .line 151
    invoke-static {v0}, LHi/O;->u(I)V

    .line 152
    .line 153
    .line 154
    throw v2
.end method
