.class public final synthetic Lmh/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LX0/e;

.field public final synthetic b:J

.field public final synthetic c:Lmh/z;

.field public final synthetic d:LV0/v;


# direct methods
.method public synthetic constructor <init>(LX0/e;JLmh/z;LV0/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmh/b;->a:LX0/e;

    .line 5
    .line 6
    iput-wide p2, p0, Lmh/b;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lmh/b;->c:Lmh/z;

    .line 9
    .line 10
    iput-object p5, p0, Lmh/b;->d:LV0/v;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LY0/e;

    .line 2
    .line 3
    const-string v0, "layer"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, LY0/e;->a:LY0/h;

    .line 9
    .line 10
    iget v1, v0, LY0/h;->y:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iput v2, v0, LY0/h;->y:I

    .line 17
    .line 18
    invoke-virtual {v0}, LY0/h;->f()V

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object v0, p0, Lmh/b;->a:LX0/e;

    .line 22
    .line 23
    invoke-interface {v0}, LX0/e;->c()J

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    invoke-static {v1, v2}, LO1/m;->b(J)J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/k0;

    .line 32
    .line 33
    iget-object v4, p0, Lmh/b;->c:Lmh/z;

    .line 34
    .line 35
    iget-object v5, p0, Lmh/b;->d:LV0/v;

    .line 36
    .line 37
    const/4 v6, 0x3

    .line 38
    invoke-direct {v3, v4, v6, v5}, Lcom/apple/android/music/collection/mediaapi/fragment/k0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0, v1, v2, p1, v3}, LX0/e;->h1(JLY0/e;Loi/l;)V

    .line 42
    .line 43
    .line 44
    iget-wide v1, p0, Lmh/b;->b:J

    .line 45
    .line 46
    const-wide v3, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    and-long v5, v1, v3

    .line 52
    .line 53
    xor-long/2addr v3, v5

    .line 54
    const-wide v5, 0x100000001L

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    sub-long/2addr v3, v5

    .line 60
    const-wide v5, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    and-long/2addr v3, v5

    .line 66
    const-wide/16 v5, 0x0

    .line 67
    .line 68
    cmp-long p0, v3, v5

    .line 69
    .line 70
    if-nez p0, :cond_1

    .line 71
    .line 72
    invoke-static {v1, v2, v5, v6}, LU0/c;->b(JJ)Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    if-nez p0, :cond_1

    .line 77
    .line 78
    const/16 p0, 0x20

    .line 79
    .line 80
    shr-long v3, v1, p0

    .line 81
    .line 82
    long-to-int p0, v3

    .line 83
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    const-wide v3, 0xffffffffL

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    and-long/2addr v1, v3

    .line 93
    long-to-int v1, v1

    .line 94
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    invoke-interface {v0}, LX0/e;->E1()LX0/a$b;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    iget-object v2, v2, LX0/a$b;->a:LX0/b;

    .line 103
    .line 104
    invoke-virtual {v2, p0, v1}, LX0/b;->a(FF)V

    .line 105
    .line 106
    .line 107
    :try_start_0
    invoke-static {v0, p1}, LY0/g;->a(LX0/e;LY0/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    .line 109
    .line 110
    invoke-interface {v0}, LX0/e;->E1()LX0/a$b;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    iget-object p1, p1, LX0/a$b;->a:LX0/b;

    .line 115
    .line 116
    neg-float p0, p0

    .line 117
    neg-float v0, v1

    .line 118
    invoke-virtual {p1, p0, v0}, LX0/b;->a(FF)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :catchall_0
    move-exception p1

    .line 123
    invoke-interface {v0}, LX0/e;->E1()LX0/a$b;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iget-object v0, v0, LX0/a$b;->a:LX0/b;

    .line 128
    .line 129
    neg-float p0, p0

    .line 130
    neg-float v1, v1

    .line 131
    invoke-virtual {v0, p0, v1}, LX0/b;->a(FF)V

    .line 132
    .line 133
    .line 134
    throw p1

    .line 135
    :cond_1
    invoke-static {v0, p1}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 136
    .line 137
    .line 138
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0
.end method
