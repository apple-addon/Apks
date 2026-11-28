.class public final LVi/j;
.super Luj/o;
.source "MusicApp"

# interfaces
.implements Luj/l;


# instance fields
.field public final b:Luj/H;


# direct methods
.method public constructor <init>(Luj/H;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Luj/o;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LVi/j;->b:Luj/H;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final I0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final N0(Luj/W;)Luj/o0;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LVi/j;

    .line 7
    .line 8
    iget-object p0, p0, LVi/j;->b:Luj/H;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Luj/H;->P0(Luj/W;)Luj/H;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, LVi/j;-><init>(Luj/H;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final O0(Z)Luj/H;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iget-object p0, p0, LVi/j;->b:Luj/H;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Luj/H;->O0(Z)Luj/H;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_0
    return-object p0
.end method

.method public final P0(Luj/W;)Luj/H;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LVi/j;

    .line 7
    .line 8
    iget-object p0, p0, LVi/j;->b:Luj/H;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Luj/H;->P0(Luj/W;)Luj/H;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, LVi/j;-><init>(Luj/H;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final Q0()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, LVi/j;->b:Luj/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final S0(Luj/H;)Luj/o;
    .locals 0

    .line 1
    new-instance p0, LVi/j;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LVi/j;-><init>(Luj/H;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final o(Luj/z;)Luj/o0;
    .locals 3

    .line 1
    const-string p0, "replacement"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Luj/z;->K0()Luj/o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Luj/m0;->f(Luj/z;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-static {p0}, Luj/m0;->e(Luj/z;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    instance-of p1, p0, Luj/H;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    check-cast p0, Luj/H;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Luj/H;->O0(Z)Luj/H;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p0}, Luj/m0;->f(Luj/z;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-nez p0, :cond_1

    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_1
    new-instance p0, LVi/j;

    .line 42
    .line 43
    invoke-direct {p0, p1}, LVi/j;-><init>(Luj/H;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_2
    instance-of p1, p0, Luj/t;

    .line 48
    .line 49
    if-eqz p1, :cond_5

    .line 50
    .line 51
    move-object p1, p0

    .line 52
    check-cast p1, Luj/t;

    .line 53
    .line 54
    iget-object v1, p1, Luj/t;->b:Luj/H;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Luj/H;->O0(Z)Luj/H;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v1}, Luj/m0;->f(Luj/z;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_3

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    new-instance v1, LVi/j;

    .line 68
    .line 69
    invoke-direct {v1, v2}, LVi/j;-><init>(Luj/H;)V

    .line 70
    .line 71
    .line 72
    move-object v2, v1

    .line 73
    :goto_0
    iget-object p1, p1, Luj/t;->c:Luj/H;

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Luj/H;->O0(Z)Luj/H;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {p1}, Luj/m0;->f(Luj/z;)Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-nez p1, :cond_4

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    new-instance p1, LVi/j;

    .line 87
    .line 88
    invoke-direct {p1, v0}, LVi/j;-><init>(Luj/H;)V

    .line 89
    .line 90
    .line 91
    move-object v0, p1

    .line 92
    :goto_1
    invoke-static {v2, v0}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {p0}, LP0/o;->j(Luj/z;)Luj/z;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-static {p1, p0}, LP0/o;->p(Luj/o0;Luj/z;)Luj/o0;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :cond_5
    new-instance p0, Lai/n;

    .line 106
    .line 107
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 108
    .line 109
    .line 110
    throw p0
.end method

.method public final u()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
