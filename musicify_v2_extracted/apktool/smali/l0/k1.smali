.class public final Ll0/k1;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/B;
.implements Lo1/t;
.implements Lo1/h;


# instance fields
.field public Q:Ll0/l1;

.field public T:Z

.field public final U:LY/f;

.field public V:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ll0/l1;Ll0/m1;Lz1/X;ZLb0/T0;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/k1;->Q:Ll0/l1;

    .line 5
    .line 6
    iput-boolean p4, p0, Ll0/k1;->T:Z

    .line 7
    .line 8
    new-instance p4, LY/f;

    .line 9
    .line 10
    iget-object p1, p1, Ll0/l1;->g:LY/d;

    .line 11
    .line 12
    invoke-direct {p4, p1}, LY/f;-><init>(LY/a;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p4}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 16
    .line 17
    .line 18
    iput-object p4, p0, Ll0/k1;->U:LY/f;

    .line 19
    .line 20
    iget-object p1, p0, Ll0/k1;->Q:Ll0/l1;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    iget-boolean v3, p0, Ll0/k1;->T:Z

    .line 26
    .line 27
    xor-int/lit8 v4, v3, 0x1

    .line 28
    .line 29
    iget-object p0, p1, Ll0/l1;->a:Ll0/i1;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    new-instance v0, Ll0/i1$c;

    .line 35
    .line 36
    iget p1, p5, Lb0/T0;->c:I

    .line 37
    .line 38
    const/4 p4, 0x4

    .line 39
    if-ne p1, p4, :cond_0

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    :goto_0
    move v5, p1

    .line 43
    move-object v1, p2

    .line 44
    move-object v2, p3

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    const/4 p1, 0x0

    .line 47
    goto :goto_0

    .line 48
    :goto_1
    invoke-direct/range {v0 .. v5}, Ll0/i1$c;-><init>(Ll0/m1;Lz1/X;ZZZ)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Ll0/i1;->a:Lz0/C0;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final m(Lo1/d0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/k1;->Q:Ll0/l1;

    .line 2
    .line 3
    iget-object p0, p0, Ll0/l1;->c:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 7

    .line 1
    iget-object v0, p0, Ll0/k1;->Q:Ll0/l1;

    .line 2
    .line 3
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    sget-object v1, Lp1/o0;->k:Lz0/E1;

    .line 8
    .line 9
    invoke-static {p0, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    move-object v4, v1

    .line 14
    check-cast v4, LD1/f$a;

    .line 15
    .line 16
    iget-object v0, v0, Ll0/l1;->a:Ll0/i1;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance v1, Ll0/i1$b;

    .line 22
    .line 23
    move-object v2, p1

    .line 24
    move-wide v5, p3

    .line 25
    invoke-direct/range {v1 .. v6}, Ll0/i1$b;-><init>(Lm1/d0;LO1/n;LD1/f$a;J)V

    .line 26
    .line 27
    .line 28
    iget-object p1, v0, Ll0/i1;->b:Lz0/C0;

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, v0, Ll0/i1;->a:Lz0/C0;

    .line 34
    .line 35
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Ll0/i1$c;

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0, p1, v1}, Ll0/i1;->e(Ll0/i1$c;Ll0/i1$b;)Lz1/Q;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const/16 p3, 0x20

    .line 48
    .line 49
    iget-wide v0, p1, Lz1/Q;->c:J

    .line 50
    .line 51
    shr-long p3, v0, p3

    .line 52
    .line 53
    long-to-int p3, p3

    .line 54
    const-wide v3, 0xffffffffL

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    and-long/2addr v0, v3

    .line 60
    long-to-int p4, v0

    .line 61
    invoke-static {p3, p3, p4, p4}, LO1/a$a;->b(IIII)J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    iget-object v0, p0, Ll0/k1;->Q:Ll0/l1;

    .line 70
    .line 71
    iget-boolean v1, p0, Ll0/k1;->T:Z

    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    if-eqz v1, :cond_0

    .line 75
    .line 76
    iget-object v1, p1, Lz1/Q;->b:Lz1/s;

    .line 77
    .line 78
    invoke-virtual {v1, v3}, Lz1/s;->b(I)F

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    invoke-static {v1}, Lb0/l1;->a(F)I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    invoke-interface {v2, v1}, LO1/c;->q1(I)F

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    goto :goto_0

    .line 91
    :cond_0
    int-to-float v1, v3

    .line 92
    :goto_0
    iget-object v0, v0, Ll0/l1;->f:Lz0/C0;

    .line 93
    .line 94
    new-instance v3, LO1/f;

    .line 95
    .line 96
    invoke-direct {v3, v1}, LO1/f;-><init>(F)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Ll0/k1;->V:Ljava/util/Map;

    .line 103
    .line 104
    if-nez v0, :cond_1

    .line 105
    .line 106
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 107
    .line 108
    const/4 v1, 0x2

    .line 109
    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 110
    .line 111
    .line 112
    :cond_1
    sget-object v1, Lm1/b;->a:Lm1/o;

    .line 113
    .line 114
    iget v3, p1, Lz1/Q;->d:F

    .line 115
    .line 116
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-interface {v0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    sget-object v1, Lm1/b;->b:Lm1/o;

    .line 128
    .line 129
    iget p1, p1, Lz1/Q;->e:F

    .line 130
    .line 131
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    iput-object v0, p0, Ll0/k1;->V:Ljava/util/Map;

    .line 143
    .line 144
    new-instance p0, LSa/J;

    .line 145
    .line 146
    const/4 p1, 0x5

    .line 147
    invoke-direct {p0, p2, p1}, LSa/J;-><init>(Ljava/lang/Object;I)V

    .line 148
    .line 149
    .line 150
    invoke-interface {v2, p3, p4, v0, p0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    return-object p0

    .line 155
    :cond_2
    const-string p0, "Called layoutWithNewMeasureInputs before updateNonMeasureInputs"

    .line 156
    .line 157
    invoke-static {p0}, LR/d;->d(Ljava/lang/String;)Ljava/lang/Void;

    .line 158
    .line 159
    .line 160
    new-instance p0, Lai/h;

    .line 161
    .line 162
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 163
    .line 164
    .line 165
    throw p0
.end method
