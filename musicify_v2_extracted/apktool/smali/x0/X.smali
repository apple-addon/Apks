.class public final Lx0/X;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LO0/i$c;",
        "Lo1/B;"
    }
.end annotation


# instance fields
.field public L:Lx0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx0/v<",
            "TT;>;"
        }
    .end annotation
.end field

.field public M:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "-",
            "LO1/l;",
            "-",
            "LO1/a;",
            "+",
            "Lkotlin/Pair<",
            "+",
            "Lx0/V<",
            "TT;>;+TT;>;>;"
        }
    .end annotation
.end field

.field public Q:LO/D0;

.field public T:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final k2()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lx0/X;->T:Z

    .line 3
    .line 4
    return-void
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 6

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
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lx0/X;->T:Z

    .line 12
    .line 13
    if-nez v0, :cond_3

    .line 14
    .line 15
    :cond_0
    iget v0, p2, Lm1/y0;->a:I

    .line 16
    .line 17
    iget v1, p2, Lm1/y0;->b:I

    .line 18
    .line 19
    int-to-long v2, v0

    .line 20
    const/16 v0, 0x20

    .line 21
    .line 22
    shl-long/2addr v2, v0

    .line 23
    int-to-long v0, v1

    .line 24
    const-wide v4, 0xffffffffL

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    and-long/2addr v0, v4

    .line 30
    or-long/2addr v0, v2

    .line 31
    iget-object v2, p0, Lx0/X;->M:Loi/p;

    .line 32
    .line 33
    new-instance v3, LO1/l;

    .line 34
    .line 35
    invoke-direct {v3, v0, v1}, LO1/l;-><init>(J)V

    .line 36
    .line 37
    .line 38
    new-instance v0, LO1/a;

    .line 39
    .line 40
    invoke-direct {v0, p3, p4}, LO1/a;-><init>(J)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v2, v3, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    check-cast p3, Lkotlin/Pair;

    .line 48
    .line 49
    iget-object p4, p0, Lx0/X;->L:Lx0/v;

    .line 50
    .line 51
    invoke-virtual {p3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lx0/V;

    .line 56
    .line 57
    invoke-virtual {p3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p4}, Lx0/v;->e()Lx0/V;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_3

    .line 70
    .line 71
    iget-object v1, p4, Lx0/v;->m:Lz0/C0;

    .line 72
    .line 73
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p4, Lx0/v;->e:Lx0/d0;

    .line 77
    .line 78
    iget-object v0, v0, Lx0/d0;->b:LZj/c;

    .line 79
    .line 80
    invoke-virtual {v0}, LZj/c;->f()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_2

    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    :try_start_0
    iget-object v3, p4, Lx0/v;->n:Lx0/s;

    .line 88
    .line 89
    invoke-virtual {p4}, Lx0/v;->e()Lx0/V;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-interface {v4, p3}, Lx0/V;->c(Ljava/lang/Object;)F

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-nez v5, :cond_1

    .line 102
    .line 103
    invoke-static {v3, v4}, Lx0/i;->b(Lx0/s;F)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p4, v2}, Lx0/v;->i(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_1
    invoke-virtual {p4, p3}, Lx0/v;->h(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 113
    .line 114
    invoke-virtual {v0, v2}, LZj/c;->b(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :catchall_0
    move-exception p0

    .line 119
    invoke-virtual {v0, v2}, LZj/c;->b(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    throw p0

    .line 123
    :cond_2
    :goto_0
    if-nez v1, :cond_3

    .line 124
    .line 125
    invoke-virtual {p4, p3}, Lx0/v;->i(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    :cond_3
    invoke-interface {p1}, Lm1/v;->k0()Z

    .line 129
    .line 130
    .line 131
    move-result p3

    .line 132
    if-nez p3, :cond_5

    .line 133
    .line 134
    iget-boolean p3, p0, Lx0/X;->T:Z

    .line 135
    .line 136
    if-eqz p3, :cond_4

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_4
    const/4 p3, 0x0

    .line 140
    goto :goto_2

    .line 141
    :cond_5
    :goto_1
    const/4 p3, 0x1

    .line 142
    :goto_2
    iput-boolean p3, p0, Lx0/X;->T:Z

    .line 143
    .line 144
    iget p3, p2, Lm1/y0;->a:I

    .line 145
    .line 146
    iget p4, p2, Lm1/y0;->b:I

    .line 147
    .line 148
    new-instance v0, Lb0/w1;

    .line 149
    .line 150
    const/4 v1, 0x2

    .line 151
    invoke-direct {v0, p1, p0, p2, v1}, Lb0/w1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 152
    .line 153
    .line 154
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 155
    .line 156
    invoke-interface {p1, p3, p4, p0, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    return-object p0
.end method
