.class public final synthetic Lb0/B1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:LQ/k;


# direct methods
.method public synthetic constructor <init>(Loi/l;LQ/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/B1;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/B1;->b:LQ/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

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
    const p1, -0x620472b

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
    sget-object p1, Lz0/V;->a:Lz0/S;

    .line 25
    .line 26
    invoke-interface {p2}, Lz0/n;->p()Lei/e;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Lz0/e1;

    .line 31
    .line 32
    invoke-direct {v0, p1}, Lz0/e1;-><init>(Lei/e;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p2, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    move-object p1, v0

    .line 39
    :cond_0
    check-cast p1, LNj/G;

    .line 40
    .line 41
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-ne v0, p3, :cond_1

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {p2, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    check-cast v0, Lz0/t0;

    .line 56
    .line 57
    iget-object v1, p0, Lb0/B1;->a:Loi/l;

    .line 58
    .line 59
    invoke-static {v1, p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget-object p0, p0, Lb0/B1;->b:LQ/k;

    .line 64
    .line 65
    invoke-interface {p2, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    if-nez v2, :cond_2

    .line 74
    .line 75
    if-ne v3, p3, :cond_3

    .line 76
    .line 77
    :cond_2
    new-instance v3, Lb0/C1;

    .line 78
    .line 79
    invoke-direct {v3, p0, v0}, Lb0/C1;-><init>(LQ/k;Lz0/t0;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    check-cast v3, Loi/l;

    .line 86
    .line 87
    invoke-static {p0, v3, p2}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 88
    .line 89
    .line 90
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 91
    .line 92
    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    invoke-interface {p2, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    or-int/2addr v3, v4

    .line 101
    invoke-interface {p2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    or-int/2addr v3, v4

    .line 106
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    if-nez v3, :cond_4

    .line 111
    .line 112
    if-ne v4, p3, :cond_5

    .line 113
    .line 114
    :cond_4
    new-instance v4, Lb0/E1;

    .line 115
    .line 116
    invoke-direct {v4, p1, v0, p0, v1}, Lb0/E1;-><init>(LNj/G;Lz0/t0;LQ/k;Lz0/t0;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p2, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    :cond_5
    check-cast v4, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 123
    .line 124
    invoke-static {v2, p0, v4}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-interface {p2}, Lz0/n;->J()V

    .line 129
    .line 130
    .line 131
    return-object p0
.end method
