.class public final Lmc/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lmc/v;


# direct methods
.method public constructor <init>(Lmc/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmc/u;->a:Lmc/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    sget-object p2, LO0/c$a;->a:LO0/e;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-static {p2, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-interface {v5}, Lz0/n;->m()J

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {p1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 58
    .line 59
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    if-eqz v4, :cond_5

    .line 64
    .line 65
    invoke-interface {v5}, Lz0/n;->G()V

    .line 66
    .line 67
    .line 68
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_2

    .line 73
    .line 74
    invoke-interface {v5, v3}, Lz0/n;->H(Loi/a;)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    invoke-interface {v5}, Lz0/n;->r()V

    .line 79
    .line 80
    .line 81
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 82
    .line 83
    invoke-static {p2, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 84
    .line 85
    .line 86
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 87
    .line 88
    invoke-static {v2, p2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 89
    .line 90
    .line 91
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 96
    .line 97
    invoke-static {v5, p2, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 98
    .line 99
    .line 100
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 101
    .line 102
    invoke-static {v5, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 103
    .line 104
    .line 105
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 106
    .line 107
    invoke-static {p1, p2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 108
    .line 109
    .line 110
    iget-object p0, p0, Lmc/u;->a:Lmc/v;

    .line 111
    .line 112
    invoke-virtual {p0, v5, v0}, Lmc/v;->PageContent(Lz0/n;I)V

    .line 113
    .line 114
    .line 115
    sget-object v0, LBa/C;->a:LBa/C;

    .line 116
    .line 117
    const p1, 0x1547cdad

    .line 118
    .line 119
    .line 120
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v5, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    if-nez p1, :cond_3

    .line 132
    .line 133
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 134
    .line 135
    if-ne p2, p1, :cond_4

    .line 136
    .line 137
    :cond_3
    new-instance p2, LK/L0;

    .line 138
    .line 139
    const/16 p1, 0x8

    .line 140
    .line 141
    invoke-direct {p2, p0, p1}, LK/L0;-><init>(Ljava/lang/Object;I)V

    .line 142
    .line 143
    .line 144
    invoke-interface {v5, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_4
    move-object v4, p2

    .line 148
    check-cast v4, Loi/a;

    .line 149
    .line 150
    invoke-interface {v5}, Lz0/n;->J()V

    .line 151
    .line 152
    .line 153
    const/16 v6, 0x6000

    .line 154
    .line 155
    const/4 v7, 0x7

    .line 156
    const/4 v1, 0x0

    .line 157
    const/4 v2, 0x0

    .line 158
    const/4 v3, 0x0

    .line 159
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v5}, Lz0/n;->u()V

    .line 163
    .line 164
    .line 165
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0

    .line 168
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 169
    .line 170
    .line 171
    const/4 p0, 0x0

    .line 172
    throw p0
.end method
