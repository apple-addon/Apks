.class public final synthetic Lp0/t0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Lp0/p0;


# direct methods
.method public synthetic constructor <init>(Lp0/p0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/t0;->a:Lp0/p0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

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
    const p3, 0x760d4197

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    sget-object p3, Lp1/o0;->h:Lz0/E1;

    .line 17
    .line 18
    invoke-interface {p2, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    check-cast p3, LO1/c;

    .line 23
    .line 24
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 29
    .line 30
    if-ne v0, v1, :cond_0

    .line 31
    .line 32
    new-instance v0, LO1/l;

    .line 33
    .line 34
    const-wide/16 v2, 0x0

    .line 35
    .line 36
    invoke-direct {v0, v2, v3}, LO1/l;-><init>(J)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {p2, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    check-cast v0, Lz0/t0;

    .line 47
    .line 48
    iget-object p0, p0, Lp0/t0;->a:Lp0/p0;

    .line 49
    .line 50
    invoke-interface {p2, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-nez v2, :cond_1

    .line 59
    .line 60
    if-ne v3, v1, :cond_2

    .line 61
    .line 62
    :cond_1
    new-instance v3, LRb/F;

    .line 63
    .line 64
    const/4 v2, 0x4

    .line 65
    invoke-direct {v3, p0, v2, v0}, LRb/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    check-cast v3, Loi/a;

    .line 72
    .line 73
    invoke-interface {p2, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    if-nez p0, :cond_3

    .line 82
    .line 83
    if-ne v2, v1, :cond_4

    .line 84
    .line 85
    :cond_3
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/J1;

    .line 86
    .line 87
    const/4 p0, 0x3

    .line 88
    invoke-direct {v2, p3, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/J1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    check-cast v2, Loi/l;

    .line 95
    .line 96
    sget-object p0, Lp0/X;->a:LI/p;

    .line 97
    .line 98
    new-instance p0, Lp0/U;

    .line 99
    .line 100
    invoke-direct {p0, v3, v2}, Lp0/U;-><init>(Loi/a;Loi/l;)V

    .line 101
    .line 102
    .line 103
    sget-object p3, Lp1/G0;->a:Lp1/G0$a;

    .line 104
    .line 105
    invoke-static {p1, p3, p0}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-interface {p2}, Lz0/n;->J()V

    .line 110
    .line 111
    .line 112
    return-object p0
.end method
