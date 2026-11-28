.class public final La1/d;
.super LZ0/c;
.source "MusicApp"


# instance fields
.field public final f:LV0/f0;

.field public final g:La1/j;

.field public final h:La1/f;

.field public j:F

.field public k:LV0/z;


# direct methods
.method public constructor <init>(LV0/f0;La1/j;La1/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ0/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La1/d;->f:LV0/f0;

    .line 5
    .line 6
    iput-object p2, p0, La1/d;->g:La1/j;

    .line 7
    .line 8
    iput-object p3, p0, La1/d;->h:La1/f;

    .line 9
    .line 10
    const/high16 p1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    iput p1, p0, La1/d;->j:F

    .line 13
    .line 14
    sget-object p0, LO1/n;->Ltr:LO1/n;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(F)Z
    .locals 0

    .line 1
    iput p1, p0, La1/d;->j:F

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final b(LV0/z;)Z
    .locals 0

    .line 1
    iput-object p1, p0, La1/d;->k:LV0/z;

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final h()J
    .locals 2

    .line 1
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public final i(LX0/e;)V
    .locals 12

    .line 1
    invoke-interface {p1}, LX0/e;->c()J

    .line 2
    .line 3
    .line 4
    move-result-wide v3

    .line 5
    invoke-interface {p1}, LX0/e;->getLayoutDirection()LO1/n;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    iget-object v1, p0, La1/d;->h:La1/f;

    .line 10
    .line 11
    iget-object v2, p0, La1/d;->f:LV0/f0;

    .line 12
    .line 13
    iget-object v7, p0, La1/d;->g:La1/j;

    .line 14
    .line 15
    move-object v6, p1

    .line 16
    invoke-interface/range {v1 .. v7}, La1/f;->d(LV0/f0;JLO1/n;LX0/e;La1/j;)La1/e;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v2, v1, La1/e;->i:La1/j;

    .line 21
    .line 22
    iget-object v3, p0, La1/d;->g:La1/j;

    .line 23
    .line 24
    iget-wide v4, v3, La1/j;->c:J

    .line 25
    .line 26
    const/16 v7, 0x20

    .line 27
    .line 28
    shr-long/2addr v4, v7

    .line 29
    long-to-int v4, v4

    .line 30
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    invoke-interface {p1, v4}, LO1/c;->A1(F)F

    .line 35
    .line 36
    .line 37
    move-result v9

    .line 38
    const-wide v4, 0xffffffffL

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    iget-wide v7, v3, La1/j;->c:J

    .line 44
    .line 45
    and-long v3, v7, v4

    .line 46
    .line 47
    long-to-int v3, v3

    .line 48
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-interface {p1, v3}, LO1/c;->A1(F)F

    .line 53
    .line 54
    .line 55
    move-result v10

    .line 56
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    iget-object v3, v3, LX0/a$b;->a:LX0/b;

    .line 61
    .line 62
    invoke-virtual {v3, v9, v10}, LX0/b;->a(FF)V

    .line 63
    .line 64
    .line 65
    :try_start_0
    iget-object v3, p0, La1/d;->k:LV0/z;

    .line 66
    .line 67
    move-object v5, v3

    .line 68
    invoke-interface {p1}, LX0/e;->c()J

    .line 69
    .line 70
    .line 71
    move-result-wide v3

    .line 72
    move-object v7, v5

    .line 73
    iget-wide v5, v2, La1/j;->e:J

    .line 74
    .line 75
    iget v0, p0, La1/d;->j:F

    .line 76
    .line 77
    iget v8, v2, La1/j;->f:F

    .line 78
    .line 79
    mul-float/2addr v0, v8

    .line 80
    const/4 v8, 0x0

    .line 81
    const/high16 v11, 0x3f800000    # 1.0f

    .line 82
    .line 83
    invoke-static {v0, v8, v11}, Lui/j;->g(FFF)F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iget v8, v2, La1/j;->d:I

    .line 88
    .line 89
    move-object v2, v7

    .line 90
    move v7, v0

    .line 91
    move-object v0, v1

    .line 92
    move-object v1, p1

    .line 93
    invoke-virtual/range {v0 .. v8}, La1/l;->b(LX0/e;LV0/z;JJFI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v0, v0, LX0/a$b;->a:LX0/b;

    .line 101
    .line 102
    neg-float v1, v9

    .line 103
    neg-float v2, v10

    .line 104
    invoke-virtual {v0, v1, v2}, LX0/b;->a(FF)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :catchall_0
    move-exception v0

    .line 109
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 114
    .line 115
    neg-float v2, v9

    .line 116
    neg-float v3, v10

    .line 117
    invoke-virtual {v1, v2, v3}, LX0/b;->a(FF)V

    .line 118
    .line 119
    .line 120
    throw v0
.end method
