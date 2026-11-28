.class public final LH/r$c$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/r$c;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LI/C0$b<",
        "TS;>;",
        "LI/E<",
        "LO1/l;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH/r$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH/r$c<",
            "TS;>;"
        }
    .end annotation
.end field

.field public final synthetic b:J


# direct methods
.method public constructor <init>(LH/r$c;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/r$c<",
            "TS;>;J)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/r$c$b;->a:LH/r$c;

    .line 2
    .line 3
    iput-wide p2, p0, LH/r$c$b;->b:J

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LI/C0$b;

    .line 2
    .line 3
    invoke-interface {p1}, LI/C0$b;->e()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LH/r$c$b;->a:LH/r$c;

    .line 8
    .line 9
    iget-object v2, v1, LH/r$c;->Q:LH/r;

    .line 10
    .line 11
    invoke-virtual {v2}, LH/r;->e()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-wide v4, v1, LH/r$c;->T:J

    .line 24
    .line 25
    sget-wide v6, LH/c;->a:J

    .line 26
    .line 27
    invoke-static {v4, v5, v6, v7}, LO1/l;->b(JJ)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-wide v4, p0, LH/r$c$b;->b:J

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-wide v4, v1, LH/r$c;->T:J

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object p0, v1, LH/r$c;->Q:LH/r;

    .line 40
    .line 41
    iget-object p0, p0, LH/r;->e:LF/K;

    .line 42
    .line 43
    invoke-interface {p1}, LI/C0$b;->e()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p0, v0}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lz0/D1;

    .line 52
    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, LO1/l;

    .line 60
    .line 61
    iget-wide v4, p0, LO1/l;->a:J

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    move-wide v4, v2

    .line 65
    :goto_0
    iget-object p0, v1, LH/r$c;->Q:LH/r;

    .line 66
    .line 67
    iget-object p0, p0, LH/r;->e:LF/K;

    .line 68
    .line 69
    invoke-interface {p1}, LI/C0$b;->b()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, Lz0/D1;

    .line 78
    .line 79
    if-eqz p0, :cond_3

    .line 80
    .line 81
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, LO1/l;

    .line 86
    .line 87
    iget-wide v2, p0, LO1/l;->a:J

    .line 88
    .line 89
    :cond_3
    iget-object p0, v1, LH/r$c;->M:Lz0/t0;

    .line 90
    .line 91
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, LH/a1;

    .line 96
    .line 97
    if-eqz p0, :cond_5

    .line 98
    .line 99
    invoke-interface {p0, v4, v5, v2, v3}, LH/a1;->b(JJ)LI/E;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    if-nez p0, :cond_4

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_4
    return-object p0

    .line 107
    :cond_5
    :goto_1
    const/high16 p0, 0x43c80000    # 400.0f

    .line 108
    .line 109
    const/4 p1, 0x5

    .line 110
    const/4 v0, 0x0

    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-static {v0, p0, v1, p1}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0
.end method
