.class public final Lw0/f2;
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
.field public final synthetic a:LO0/i;

.field public final synthetic b:LK/p1;

.field public final synthetic c:LH0/h;


# direct methods
.method public constructor <init>(LO0/i;LK/p1;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/f2;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/f2;->b:LK/p1;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/f2;->c:LH0/h;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    const/4 v2, 0x2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    move v0, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v3

    .line 19
    :goto_0
    and-int/2addr p2, v1

    .line 20
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-eqz p2, :cond_5

    .line 25
    .line 26
    sget p2, Lw0/j2;->d:F

    .line 27
    .line 28
    iget-object v0, p0, Lw0/f2;->a:LO0/i;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-static {v0, v2, p2, v1}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    sget-object v0, LS/r0;->Max:LS/r0;

    .line 36
    .line 37
    invoke-static {p2, v0}, LS/q0;->b(LO0/i;LS/r0;)LO0/i;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    iget-object v0, p0, Lw0/f2;->b:LK/p1;

    .line 42
    .line 43
    invoke-static {p2, v0, v1, v1}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    sget-object v0, LS/e;->c:LS/e$l;

    .line 48
    .line 49
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    .line 50
    .line 51
    invoke-static {v0, v1, p1, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {p1}, Lz0/n;->K()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 73
    .line 74
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    if-eqz v4, :cond_4

    .line 79
    .line 80
    invoke-interface {p1}, Lz0/n;->G()V

    .line 81
    .line 82
    .line 83
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_1

    .line 88
    .line 89
    invoke-interface {p1, v3}, Lz0/n;->H(Loi/a;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 94
    .line 95
    .line 96
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 97
    .line 98
    invoke-static {v0, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 99
    .line 100
    .line 101
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 102
    .line 103
    invoke-static {v2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 107
    .line 108
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_2

    .line 113
    .line 114
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-nez v2, :cond_3

    .line 127
    .line 128
    :cond_2
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 129
    .line 130
    .line 131
    :cond_3
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 132
    .line 133
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 134
    .line 135
    .line 136
    sget-object p2, LS/B;->a:LS/B;

    .line 137
    .line 138
    const/4 v0, 0x6

    .line 139
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object p0, p0, Lw0/f2;->c:LH0/h;

    .line 144
    .line 145
    invoke-virtual {p0, p2, p1, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    invoke-interface {p1}, Lz0/n;->u()V

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 153
    .line 154
    .line 155
    const/4 p0, 0x0

    .line 156
    throw p0

    .line 157
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 158
    .line 159
    .line 160
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    return-object p0
.end method
