.class public final LW/r0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/G0;


# instance fields
.field public L:Lvi/m;

.field public M:LW/o0;

.field public Q:LO/D0;

.field public T:Z

.field public U:Lw1/n;

.field public final V:LF7/r;

.field public W:LAa/a;


# direct methods
.method public constructor <init>(Lvi/m;LW/o0;LO/D0;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/r0;->L:Lvi/m;

    .line 5
    .line 6
    iput-object p2, p0, LW/r0;->M:LW/o0;

    .line 7
    .line 8
    iput-object p3, p0, LW/r0;->Q:LO/D0;

    .line 9
    .line 10
    iput-boolean p4, p0, LW/r0;->T:Z

    .line 11
    .line 12
    new-instance p1, LF7/r;

    .line 13
    .line 14
    const/4 p2, 0x3

    .line 15
    invoke-direct {p1, p0, p2}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LW/r0;->V:LF7/r;

    .line 19
    .line 20
    invoke-virtual {p0}, LW/r0;->r2()V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 5

    .line 1
    invoke-static {p1}, Lw1/H;->r(Lw1/L;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lw1/D;->M:Lw1/K;

    .line 5
    .line 6
    iget-object v1, p0, LW/r0;->V:LF7/r;

    .line 7
    .line 8
    invoke-interface {p1, v0, v1}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LW/r0;->Q:LO/D0;

    .line 12
    .line 13
    sget-object v1, LO/D0;->Vertical:LO/D0;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const-string v3, "scrollAxisRange"

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, LW/r0;->U:Lw1/n;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    sget-object v1, Lw1/D;->v:Lw1/K;

    .line 25
    .line 26
    sget-object v3, Lw1/H;->a:[Lvi/l;

    .line 27
    .line 28
    const/16 v4, 0xd

    .line 29
    .line 30
    aget-object v3, v3, v4

    .line 31
    .line 32
    invoke-interface {p1, v1, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v2

    .line 40
    :cond_1
    iget-object v0, p0, LW/r0;->U:Lw1/n;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    sget-object v1, Lw1/D;->u:Lw1/K;

    .line 45
    .line 46
    sget-object v3, Lw1/H;->a:[Lvi/l;

    .line 47
    .line 48
    const/16 v4, 0xc

    .line 49
    .line 50
    aget-object v3, v3, v4

    .line 51
    .line 52
    invoke-interface {p1, v1, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    iget-object v0, p0, LW/r0;->W:LAa/a;

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    sget-object v1, Lw1/p;->f:Lw1/K;

    .line 60
    .line 61
    new-instance v3, Lw1/a;

    .line 62
    .line 63
    invoke-direct {v3, v2, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v1, v3}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    new-instance v0, LF7/v;

    .line 70
    .line 71
    const/4 v1, 0x2

    .line 72
    invoke-direct {v0, p0, v1}, LF7/v;-><init>(Ljava/lang/Object;I)V

    .line 73
    .line 74
    .line 75
    sget-object v1, Lw1/p;->C:Lw1/K;

    .line 76
    .line 77
    new-instance v3, Lw1/a;

    .line 78
    .line 79
    new-instance v4, Lw1/G;

    .line 80
    .line 81
    invoke-direct {v4, v0}, Lw1/G;-><init>(LF7/v;)V

    .line 82
    .line 83
    .line 84
    invoke-direct {v3, v2, v4}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p1, v1, v3}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object p0, p0, LW/r0;->M:LW/o0;

    .line 91
    .line 92
    invoke-interface {p0}, LW/o0;->c()Lw1/d;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    sget-object v0, Lw1/D;->f:Lw1/K;

    .line 97
    .line 98
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 99
    .line 100
    const/16 v2, 0x17

    .line 101
    .line 102
    aget-object v1, v1, v2

    .line 103
    .line 104
    invoke-interface {p1, v0, p0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw v2
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final r2()V
    .locals 4

    .line 1
    new-instance v0, Lw1/n;

    .line 2
    .line 3
    new-instance v1, LO4/A;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v1, p0, v2}, LO4/A;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    new-instance v2, LO4/B;

    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    invoke-direct {v2, p0, v3}, LO4/B;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Lw1/n;-><init>(Loi/a;Loi/a;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LW/r0;->U:Lw1/n;

    .line 19
    .line 20
    iget-boolean v0, p0, LW/r0;->T:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    new-instance v0, LAa/a;

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    invoke-direct {v0, p0, v1}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    iput-object v0, p0, LW/r0;->W:LAa/a;

    .line 33
    .line 34
    return-void
.end method
