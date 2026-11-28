.class public final synthetic LZ2/h1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/p;

.field public final synthetic b:J

.field public final synthetic c:LZ2/k1;


# direct methods
.method public synthetic constructor <init>(Loi/p;JLZ2/k1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ2/h1;->a:Loi/p;

    .line 5
    .line 6
    iput-wide p2, p0, LZ2/h1;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LZ2/h1;->c:LZ2/k1;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    :goto_0
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 30
    .line 31
    if-ne p2, v0, :cond_2

    .line 32
    .line 33
    sget-object p2, LZ2/j1$a;->a:LZ2/j1$a;

    .line 34
    .line 35
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    check-cast p2, Lvi/g;

    .line 39
    .line 40
    check-cast p2, Loi/a;

    .line 41
    .line 42
    const v0, -0x28c122f7

    .line 43
    .line 44
    .line 45
    invoke-interface {p1, v0}, Lz0/n;->z(I)V

    .line 46
    .line 47
    .line 48
    const v0, -0x20ad3f64

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, v0}, Lz0/n;->z(I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    instance-of v0, v0, LX2/b;

    .line 59
    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    invoke-interface {p1}, Lz0/n;->l()V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-interface {p1, p2}, Lz0/n;->H(Loi/a;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 76
    .line 77
    .line 78
    :goto_1
    new-instance p2, LO1/h;

    .line 79
    .line 80
    iget-wide v0, p0, LZ2/h1;->b:J

    .line 81
    .line 82
    invoke-direct {p2, v0, v1}, LO1/h;-><init>(J)V

    .line 83
    .line 84
    .line 85
    new-instance v0, LS/c;

    .line 86
    .line 87
    const/4 v1, 0x2

    .line 88
    invoke-direct {v0, v1}, LS/c;-><init>(I)V

    .line 89
    .line 90
    .line 91
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 92
    .line 93
    .line 94
    new-instance p2, LS/d;

    .line 95
    .line 96
    const/4 v0, 0x1

    .line 97
    const/4 v1, 0x0

    .line 98
    invoke-direct {p2, v0, v1}, LS/d;-><init>(IB)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, LZ2/h1;->c:LZ2/k1;

    .line 102
    .line 103
    invoke-static {v0, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    const/4 p2, 0x0

    .line 107
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    iget-object p0, p0, LZ2/h1;->a:Loi/p;

    .line 112
    .line 113
    invoke-interface {p0, p1, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    invoke-interface {p1}, Lz0/n;->u()V

    .line 117
    .line 118
    .line 119
    invoke-interface {p1}, Lz0/n;->N()V

    .line 120
    .line 121
    .line 122
    invoke-interface {p1}, Lz0/n;->N()V

    .line 123
    .line 124
    .line 125
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0

    .line 128
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 129
    .line 130
    .line 131
    const/4 p0, 0x0

    .line 132
    throw p0
.end method
