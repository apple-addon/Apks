.class public final synthetic Lp0/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Loi/l;


# direct methods
.method public synthetic constructor <init>(Loi/a;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/U;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lp0/U;->b:Loi/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const p1, 0x2d4acc1b

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 21
    .line 22
    if-ne p1, p3, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Lp0/U;->a:Loi/a;

    .line 25
    .line 26
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p2, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    check-cast p1, Lz0/D1;

    .line 34
    .line 35
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-ne v0, p3, :cond_1

    .line 40
    .line 41
    new-instance v0, LI/c;

    .line 42
    .line 43
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, LU0/c;

    .line 48
    .line 49
    iget-wide v1, v1, LU0/c;->a:J

    .line 50
    .line 51
    new-instance v3, LU0/c;

    .line 52
    .line 53
    invoke-direct {v3, v1, v2}, LU0/c;-><init>(J)V

    .line 54
    .line 55
    .line 56
    sget-object v1, Lp0/X;->b:LI/T0;

    .line 57
    .line 58
    new-instance v2, LU0/c;

    .line 59
    .line 60
    sget-wide v4, Lp0/X;->c:J

    .line 61
    .line 62
    invoke-direct {v2, v4, v5}, LU0/c;-><init>(J)V

    .line 63
    .line 64
    .line 65
    const/16 v4, 0x8

    .line 66
    .line 67
    invoke-direct {v0, v3, v1, v2, v4}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p2, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    check-cast v0, LI/c;

    .line 74
    .line 75
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    invoke-interface {p2, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    if-nez v2, :cond_2

    .line 86
    .line 87
    if-ne v3, p3, :cond_3

    .line 88
    .line 89
    :cond_2
    new-instance v3, Lp0/W;

    .line 90
    .line 91
    const/4 v2, 0x0

    .line 92
    invoke-direct {v3, p1, v0, v2}, Lp0/W;-><init>(Lz0/D1;LI/c;Lkotlin/coroutines/Continuation;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    check-cast v3, Loi/p;

    .line 99
    .line 100
    invoke-static {v1, v3, p2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, v0, LI/c;->c:LI/n;

    .line 104
    .line 105
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    if-nez v0, :cond_4

    .line 114
    .line 115
    if-ne v1, p3, :cond_5

    .line 116
    .line 117
    :cond_4
    new-instance v1, LF5/j;

    .line 118
    .line 119
    const/16 p3, 0xa

    .line 120
    .line 121
    invoke-direct {v1, p1, p3}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 122
    .line 123
    .line 124
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_5
    check-cast v1, Loi/a;

    .line 128
    .line 129
    iget-object p0, p0, Lp0/U;->b:Loi/l;

    .line 130
    .line 131
    invoke-interface {p0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    check-cast p0, LO0/i;

    .line 136
    .line 137
    invoke-interface {p2}, Lz0/n;->J()V

    .line 138
    .line 139
    .line 140
    return-object p0
.end method
