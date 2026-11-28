.class public final synthetic LL1/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:[Ljava/lang/Object;

.field public final synthetic d:Lz0/r0;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Lz0/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL1/h;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LL1/h;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LL1/h;->c:[Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, LL1/h;->d:Lz0/r0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LS/R0;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    sget v0, Landroidx/compose/ui/tooling/PreviewActivity;->W:I

    .line 12
    .line 13
    and-int/lit8 v0, p3, 0x6

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x2

    .line 26
    :goto_0
    or-int/2addr p3, v0

    .line 27
    :cond_1
    and-int/lit8 v0, p3, 0x13

    .line 28
    .line 29
    const/16 v1, 0x12

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eq v0, v1, :cond_2

    .line 34
    .line 35
    move v0, v3

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    move v0, v2

    .line 38
    :goto_1
    and-int/2addr p3, v3

    .line 39
    invoke-interface {p2, p3, v0}, Lz0/n;->s(IZ)Z

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    if-eqz p3, :cond_5

    .line 44
    .line 45
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 46
    .line 47
    invoke-static {p3, p1}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    sget-object p3, LO0/c$a;->a:LO0/e;

    .line 52
    .line 53
    invoke-static {p3, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-interface {p2}, Lz0/n;->m()J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-interface {p2}, Lz0/n;->q()Lz0/J0;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {p1, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 79
    .line 80
    invoke-interface {p2}, Lz0/n;->k()Lz0/c;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    if-eqz v3, :cond_4

    .line 85
    .line 86
    invoke-interface {p2}, Lz0/n;->G()V

    .line 87
    .line 88
    .line 89
    invoke-interface {p2}, Lz0/n;->g()Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_3

    .line 94
    .line 95
    invoke-interface {p2, v2}, Lz0/n;->H(Loi/a;)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    invoke-interface {p2}, Lz0/n;->r()V

    .line 100
    .line 101
    .line 102
    :goto_2
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 103
    .line 104
    invoke-static {p3, v2, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 105
    .line 106
    .line 107
    sget-object p3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 108
    .line 109
    invoke-static {v1, p3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object p3

    .line 116
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 117
    .line 118
    invoke-static {p2, p3, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 119
    .line 120
    .line 121
    sget-object p3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 122
    .line 123
    invoke-static {p2, p3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 124
    .line 125
    .line 126
    sget-object p3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 127
    .line 128
    invoke-static {p1, p3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 129
    .line 130
    .line 131
    iget-object p1, p0, LL1/h;->d:Lz0/r0;

    .line 132
    .line 133
    invoke-interface {p1}, Lz0/r0;->p()I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    iget-object p3, p0, LL1/h;->c:[Ljava/lang/Object;

    .line 138
    .line 139
    aget-object p1, p3, p1

    .line 140
    .line 141
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iget-object p3, p0, LL1/h;->a:Ljava/lang/String;

    .line 146
    .line 147
    iget-object p0, p0, LL1/h;->b:Ljava/lang/String;

    .line 148
    .line 149
    invoke-static {p3, p0, p2, p1}, LL1/a;->b(Ljava/lang/String;Ljava/lang/String;Lz0/n;[Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    invoke-interface {p2}, Lz0/n;->u()V

    .line 153
    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 157
    .line 158
    .line 159
    const/4 p0, 0x0

    .line 160
    throw p0

    .line 161
    :cond_5
    invoke-interface {p2}, Lz0/n;->I()V

    .line 162
    .line 163
    .line 164
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object p0
.end method
