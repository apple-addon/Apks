.class public final Lw0/J3;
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
.field public final synthetic a:LH0/h;

.field public final synthetic b:Lw0/L3;


# direct methods
.method public constructor <init>(LH0/h;Lw0/L3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/J3;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/J3;->b:Lw0/L3;

    .line 7
    .line 8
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
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    move v0, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v2

    .line 19
    :goto_0
    and-int/2addr p2, v3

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
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 29
    .line 30
    invoke-static {v0, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {p1}, Lz0/n;->K()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 52
    .line 53
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    if-eqz v4, :cond_4

    .line 58
    .line 59
    invoke-interface {p1}, Lz0/n;->G()V

    .line 60
    .line 61
    .line 62
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_1

    .line 67
    .line 68
    invoke-interface {p1, v3}, Lz0/n;->H(Loi/a;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 73
    .line 74
    .line 75
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 76
    .line 77
    invoke-static {v0, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 78
    .line 79
    .line 80
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 81
    .line 82
    invoke-static {v2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 83
    .line 84
    .line 85
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 86
    .line 87
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-nez v2, :cond_2

    .line 92
    .line 93
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_3

    .line 106
    .line 107
    :cond_2
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 108
    .line 109
    .line 110
    :cond_3
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 111
    .line 112
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    const/4 p2, 0x6

    .line 116
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    iget-object v0, p0, Lw0/J3;->a:LH0/h;

    .line 121
    .line 122
    iget-object p0, p0, Lw0/J3;->b:Lw0/L3;

    .line 123
    .line 124
    invoke-virtual {v0, p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    invoke-interface {p1}, Lz0/n;->u()V

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 132
    .line 133
    .line 134
    const/4 p0, 0x0

    .line 135
    throw p0

    .line 136
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 137
    .line 138
    .line 139
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0
.end method
