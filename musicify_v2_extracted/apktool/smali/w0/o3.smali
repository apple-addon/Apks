.class public final synthetic Lw0/o3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LI/O$a;

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:LI/O$a;

.field public final synthetic f:LI/O$a;

.field public final synthetic g:J

.field public final synthetic h:LX0/j;

.field public final synthetic j:J


# direct methods
.method public synthetic constructor <init>(LI/O$a;IFFLI/O$a;LI/O$a;JLX0/j;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/o3;->a:LI/O$a;

    .line 5
    .line 6
    iput p2, p0, Lw0/o3;->b:I

    .line 7
    .line 8
    iput p3, p0, Lw0/o3;->c:F

    .line 9
    .line 10
    iput p4, p0, Lw0/o3;->d:F

    .line 11
    .line 12
    iput-object p5, p0, Lw0/o3;->e:LI/O$a;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/o3;->f:LI/O$a;

    .line 15
    .line 16
    iput-wide p7, p0, Lw0/o3;->g:J

    .line 17
    .line 18
    iput-object p9, p0, Lw0/o3;->h:LX0/j;

    .line 19
    .line 20
    iput-wide p10, p0, Lw0/o3;->j:J

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-wide v3, p0, Lw0/o3;->g:J

    .line 2
    .line 3
    iget-object v5, p0, Lw0/o3;->h:LX0/j;

    .line 4
    .line 5
    iget-wide v8, p0, Lw0/o3;->j:J

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LX0/e;

    .line 9
    .line 10
    iget-object p1, p0, Lw0/o3;->a:LI/O$a;

    .line 11
    .line 12
    iget-object p1, p1, LI/O$a;->d:Lz0/C0;

    .line 13
    .line 14
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    const/high16 v1, 0x43b40000    # 360.0f

    .line 25
    .line 26
    mul-float v7, p1, v1

    .line 27
    .line 28
    iget p1, p0, Lw0/o3;->b:I

    .line 29
    .line 30
    iget v2, p0, Lw0/o3;->c:F

    .line 31
    .line 32
    const/16 v6, 0x20

    .line 33
    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v0}, LX0/e;->c()J

    .line 38
    .line 39
    .line 40
    move-result-wide v10

    .line 41
    const-wide v12, 0xffffffffL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr v10, v12

    .line 47
    long-to-int p1, v10

    .line 48
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-interface {v0}, LX0/e;->c()J

    .line 53
    .line 54
    .line 55
    move-result-wide v10

    .line 56
    shr-long/2addr v10, v6

    .line 57
    long-to-int v10, v10

    .line 58
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 59
    .line 60
    .line 61
    move-result v10

    .line 62
    cmpl-float p1, p1, v10

    .line 63
    .line 64
    if-lez p1, :cond_1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iget p1, p0, Lw0/o3;->d:F

    .line 68
    .line 69
    add-float/2addr v2, p1

    .line 70
    :goto_0
    invoke-interface {v0}, LX0/e;->c()J

    .line 71
    .line 72
    .line 73
    move-result-wide v10

    .line 74
    shr-long/2addr v10, v6

    .line 75
    long-to-int p1, v10

    .line 76
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-interface {v0, p1}, LO1/c;->r1(F)F

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    float-to-double v10, p1

    .line 85
    const-wide v12, 0x400921fb54442d18L    # Math.PI

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    mul-double/2addr v10, v12

    .line 91
    double-to-float p1, v10

    .line 92
    div-float/2addr v2, p1

    .line 93
    mul-float/2addr v2, v1

    .line 94
    iget-object p1, p0, Lw0/o3;->e:LI/O$a;

    .line 95
    .line 96
    iget-object p1, p1, LI/O$a;->d:Lz0/C0;

    .line 97
    .line 98
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Ljava/lang/Number;

    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    iget-object p0, p0, Lw0/o3;->f:LI/O$a;

    .line 109
    .line 110
    iget-object p0, p0, LI/O$a;->d:Lz0/C0;

    .line 111
    .line 112
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Ljava/lang/Number;

    .line 117
    .line 118
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    add-float/2addr p0, p1

    .line 123
    invoke-interface {v0}, LX0/e;->t()J

    .line 124
    .line 125
    .line 126
    move-result-wide v10

    .line 127
    invoke-interface {v0}, LX0/e;->E1()LX0/a$b;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1}, LX0/a$b;->d()J

    .line 132
    .line 133
    .line 134
    move-result-wide v12

    .line 135
    invoke-virtual {p1}, LX0/a$b;->a()LV0/x;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    invoke-interface {v6}, LV0/x;->save()V

    .line 140
    .line 141
    .line 142
    :try_start_0
    iget-object v6, p1, LX0/a$b;->a:LX0/b;

    .line 143
    .line 144
    invoke-virtual {v6, v10, v11, p0}, LX0/b;->d(JF)V

    .line 145
    .line 146
    .line 147
    invoke-static {v7, v2}, Ljava/lang/Math;->min(FF)F

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    add-float/2addr p0, v7

    .line 152
    sub-float/2addr v1, v7

    .line 153
    invoke-static {v7, v2}, Ljava/lang/Math;->min(FF)F

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    const/4 v6, 0x2

    .line 158
    int-to-float v6, v6

    .line 159
    mul-float/2addr v2, v6

    .line 160
    sub-float v2, v1, v2

    .line 161
    .line 162
    move v1, p0

    .line 163
    invoke-static/range {v0 .. v5}, Lw0/w3;->e(LX0/e;FFJLX0/j;)V

    .line 164
    .line 165
    .line 166
    const/4 v6, 0x0

    .line 167
    move-object v10, v5

    .line 168
    move-object v5, v0

    .line 169
    invoke-static/range {v5 .. v10}, Lw0/w3;->e(LX0/e;FFJLX0/j;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 170
    .line 171
    .line 172
    invoke-static {p1, v12, v13}, LH/a;->i(LX0/a$b;J)V

    .line 173
    .line 174
    .line 175
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :catchall_0
    move-exception v0

    .line 179
    move-object p0, v0

    .line 180
    invoke-static {p1, v12, v13}, LH/a;->i(LX0/a$b;J)V

    .line 181
    .line 182
    .line 183
    throw p0
.end method
