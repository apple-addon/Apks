.class public final LH/r$c;
.super LH/U0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "LH/U0;"
    }
.end annotation


# instance fields
.field public L:LI/C0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "TS;>.a<",
            "LO1/l;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public M:Lz0/t0;

.field public Q:LH/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH/r<",
            "TS;>;"
        }
    .end annotation
.end field

.field public T:J


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final l2()V
    .locals 2

    .line 1
    sget-wide v0, LH/c;->a:J

    .line 2
    .line 3
    iput-wide v0, p0, LH/r$c;->T:J

    .line 4
    .line 5
    return-void
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 7

    .line 1
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Lm1/v;->k0()Z

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    const-wide v0, 0xffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    const/16 p4, 0x20

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    iget p3, p2, Lm1/y0;->a:I

    .line 19
    .line 20
    iget v2, p2, Lm1/y0;->b:I

    .line 21
    .line 22
    int-to-long v3, p3

    .line 23
    shl-long/2addr v3, p4

    .line 24
    int-to-long v5, v2

    .line 25
    and-long/2addr v5, v0

    .line 26
    or-long v2, v3, v5

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p3, p0, LH/r$c;->L:LI/C0$a;

    .line 30
    .line 31
    if-nez p3, :cond_1

    .line 32
    .line 33
    iget p3, p2, Lm1/y0;->a:I

    .line 34
    .line 35
    iget v2, p2, Lm1/y0;->b:I

    .line 36
    .line 37
    int-to-long v3, p3

    .line 38
    shl-long/2addr v3, p4

    .line 39
    int-to-long v5, v2

    .line 40
    and-long/2addr v5, v0

    .line 41
    or-long v2, v3, v5

    .line 42
    .line 43
    iput-wide v2, p0, LH/r$c;->T:J

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget v2, p2, Lm1/y0;->a:I

    .line 47
    .line 48
    iget v3, p2, Lm1/y0;->b:I

    .line 49
    .line 50
    int-to-long v4, v2

    .line 51
    shl-long/2addr v4, p4

    .line 52
    int-to-long v2, v3

    .line 53
    and-long/2addr v2, v0

    .line 54
    or-long/2addr v2, v4

    .line 55
    new-instance v4, LH/r$c$b;

    .line 56
    .line 57
    invoke-direct {v4, p0, v2, v3}, LH/r$c$b;-><init>(LH/r$c;J)V

    .line 58
    .line 59
    .line 60
    new-instance v5, LH/r$c$c;

    .line 61
    .line 62
    invoke-direct {v5, p0, v2, v3}, LH/r$c$c;-><init>(LH/r$c;J)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3, v4, v5}, LI/C0$a;->a(Loi/l;Loi/l;)LI/C0$a$a;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    iget-object v2, p0, LH/r$c;->Q:LH/r;

    .line 70
    .line 71
    iput-object p3, v2, LH/r;->f:LI/C0$a$a;

    .line 72
    .line 73
    invoke-virtual {p3}, LI/C0$a$a;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, LO1/l;

    .line 78
    .line 79
    iget-wide v2, v2, LO1/l;->a:J

    .line 80
    .line 81
    invoke-virtual {p3}, LI/C0$a$a;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    check-cast p3, LO1/l;

    .line 86
    .line 87
    iget-wide v4, p3, LO1/l;->a:J

    .line 88
    .line 89
    iput-wide v4, p0, LH/r$c;->T:J

    .line 90
    .line 91
    :goto_0
    shr-long p3, v2, p4

    .line 92
    .line 93
    long-to-int p3, p3

    .line 94
    and-long/2addr v0, v2

    .line 95
    long-to-int p4, v0

    .line 96
    new-instance v0, LH/r$c$a;

    .line 97
    .line 98
    invoke-direct {v0, p0, p2, v2, v3}, LH/r$c$a;-><init>(LH/r$c;Lm1/y0;J)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 102
    .line 103
    invoke-interface {p1, p3, p4, p0, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0
.end method
