.class public final LR0/h;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/L0;
.implements LR0/k;
.implements Lo1/A;
.implements LR0/l;


# instance fields
.field public final L:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LR0/d;",
            "LR0/k;",
            ">;"
        }
    .end annotation
.end field

.field public final M:LR0/f;

.field public Q:LR0/h;

.field public T:LR0/k;

.field public U:J


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    .line 1
    invoke-direct {p0, v0, v1}, LR0/h;-><init>(LR0/i;I)V

    return-void
.end method

.method public constructor <init>(LR0/i;I)V
    .locals 0

    and-int/lit8 p2, p2, 0x2

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 2
    :cond_0
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 3
    iput-object p1, p0, LR0/h;->L:Loi/l;

    .line 4
    sget-object p1, LR0/f;->a:LR0/f;

    iput-object p1, p0, LR0/h;->M:LR0/f;

    const-wide/16 p1, 0x0

    .line 5
    iput-wide p1, p0, LR0/h;->U:J

    return-void
.end method


# virtual methods
.method public final A0(LR0/d;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR0/h;->Q:LR0/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LH1/a;->k(LR0/d;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    invoke-static {v0, v1, v2}, LR0/j;->a(LR0/h;J)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object v1, p0, LO0/i$c;->a:LO0/i$c;

    .line 19
    .line 20
    iget-boolean v1, v1, LO0/i$c;->H:Z

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 27
    .line 28
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v2, LR0/h$b;

    .line 32
    .line 33
    invoke-direct {v2, v1, p0, p1}, LR0/h$b;-><init>(Lkotlin/jvm/internal/F;LR0/h;LR0/d;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p0, v2}, LR6/b;->l(Lo1/L0;Loi/l;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, Lo1/L0;

    .line 42
    .line 43
    :goto_0
    check-cast v1, LR0/h;

    .line 44
    .line 45
    :goto_1
    if-eqz v1, :cond_2

    .line 46
    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v1, p1}, LR0/h;->z1(LR0/d;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p1}, LR0/h;->A0(LR0/d;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, LR0/h;->T:LR0/k;

    .line 56
    .line 57
    if-eqz v0, :cond_8

    .line 58
    .line 59
    invoke-interface {v0, p1}, LR0/k;->t1(LR0/d;)V

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    if-nez v1, :cond_4

    .line 64
    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    iget-object v2, p0, LR0/h;->T:LR0/k;

    .line 68
    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    invoke-interface {v2, p1}, LR0/k;->z1(LR0/d;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v2, p1}, LR0/k;->A0(LR0/d;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    invoke-virtual {v0, p1}, LR0/h;->t1(LR0/d;)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_6

    .line 86
    .line 87
    if-eqz v1, :cond_5

    .line 88
    .line 89
    invoke-virtual {v1, p1}, LR0/h;->z1(LR0/d;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, p1}, LR0/h;->A0(LR0/d;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    if-eqz v0, :cond_8

    .line 96
    .line 97
    invoke-virtual {v0, p1}, LR0/h;->t1(LR0/d;)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_6
    if-eqz v1, :cond_7

    .line 102
    .line 103
    invoke-virtual {v1, p1}, LR0/h;->A0(LR0/d;)V

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_7
    iget-object v0, p0, LR0/h;->T:LR0/k;

    .line 108
    .line 109
    if-eqz v0, :cond_8

    .line 110
    .line 111
    invoke-interface {v0, p1}, LR0/k;->A0(LR0/d;)V

    .line 112
    .line 113
    .line 114
    :cond_8
    :goto_2
    iput-object v1, p0, LR0/h;->Q:LR0/h;

    .line 115
    .line 116
    return-void
.end method

.method public final B0(LR0/d;)V
    .locals 2

    .line 1
    new-instance v0, LR0/h$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LR0/h$a;-><init>(LR0/d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LR0/h$a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v1, Lo1/K0;->ContinueTraversal:Lo1/K0;

    .line 11
    .line 12
    if-eq p1, v1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {p0, v0}, LR6/b;->l(Lo1/L0;Loi/l;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final Q(LR0/d;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LR0/h;->Q:LR0/h;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LR0/h;->T:LR0/k;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0, p1}, LR0/k;->Q(LR0/d;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    invoke-virtual {v0, p1}, LR0/h;->Q(LR0/d;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public final f(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LR0/h;->U:J

    .line 2
    .line 3
    return-void
.end method

.method public final i1(LR0/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR0/h;->T:LR0/k;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LR0/h;->Q:LR0/h;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LR0/h;->i1(LR0/d;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    invoke-interface {v0, p1}, LR0/k;->i1(LR0/d;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final k2()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LR0/h;->T:LR0/k;

    .line 3
    .line 4
    iput-object v0, p0, LR0/h;->Q:LR0/h;

    .line 5
    .line 6
    return-void
.end method

.method public final t1(LR0/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR0/h;->T:LR0/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, LR0/k;->t1(LR0/d;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LR0/h;->Q:LR0/h;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LR0/h;->t1(LR0/d;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, LR0/h;->Q:LR0/h;

    .line 17
    .line 18
    return-void
.end method

.method public final x()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LR0/h;->M:LR0/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z1(LR0/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR0/h;->T:LR0/k;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LR0/h;->Q:LR0/h;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LR0/h;->z1(LR0/d;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    invoke-interface {v0, p1}, LR0/k;->z1(LR0/d;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
