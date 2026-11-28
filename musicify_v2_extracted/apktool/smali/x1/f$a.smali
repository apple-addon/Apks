.class public final Lx1/f$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx1/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:I

.field public final b:LW/c$a;

.field public final c:LK/I;

.field public d:Lx1/f$a;

.field public e:J

.field public f:J

.field public g:J

.field public final synthetic h:Lx1/f;


# direct methods
.method public constructor <init>(Lx1/f;ILW/c$a;LK/I;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx1/f$a;->h:Lx1/f;

    .line 5
    .line 6
    iput p2, p0, Lx1/f$a;->a:I

    .line 7
    .line 8
    iput-object p3, p0, Lx1/f$a;->b:LW/c$a;

    .line 9
    .line 10
    iput-object p4, p0, Lx1/f$a;->c:LK/I;

    .line 11
    .line 12
    const-wide/high16 p1, -0x8000000000000000L

    .line 13
    .line 14
    iput-wide p1, p0, Lx1/f$a;->g:J

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(JJJJ[F)V
    .locals 15

    .line 1
    iget-object v1, p0, Lx1/f$a;->h:Lx1/f;

    .line 2
    .line 3
    iget-wide v11, v1, Lx1/f;->f:J

    .line 4
    .line 5
    iget-object v14, p0, Lx1/f$a;->b:LW/c$a;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-static {v14, v1}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v14}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Lo1/E;->h()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v2, v2, Lo1/E;->i0:Lo1/b0;

    .line 25
    .line 26
    iget-object v3, v2, Lo1/b0;->d:Lo1/d0;

    .line 27
    .line 28
    if-eq v3, v1, :cond_1

    .line 29
    .line 30
    const/16 v3, 0x20

    .line 31
    .line 32
    shr-long v4, p1, v3

    .line 33
    .line 34
    long-to-int v4, v4

    .line 35
    int-to-float v4, v4

    .line 36
    const-wide v5, 0xffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    and-long v7, p1, v5

    .line 42
    .line 43
    long-to-int v7, v7

    .line 44
    int-to-float v7, v7

    .line 45
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    int-to-long v8, v4

    .line 50
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    move/from16 p3, v3

    .line 55
    .line 56
    int-to-long v3, v4

    .line 57
    shl-long v7, v8, p3

    .line 58
    .line 59
    and-long/2addr v3, v5

    .line 60
    or-long/2addr v3, v7

    .line 61
    iget-wide v7, v1, Lm1/y0;->c:J

    .line 62
    .line 63
    iget-object v2, v2, Lo1/b0;->d:Lo1/d0;

    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v1, v3, v4}, Lo1/d0;->H(Lm1/A;J)J

    .line 69
    .line 70
    .line 71
    move-result-wide v1

    .line 72
    invoke-static {v1, v2}, LE1/M;->s(J)J

    .line 73
    .line 74
    .line 75
    move-result-wide v3

    .line 76
    new-instance v2, Lx1/e;

    .line 77
    .line 78
    shr-long v9, v3, p3

    .line 79
    .line 80
    long-to-int v1, v9

    .line 81
    shr-long v9, v7, p3

    .line 82
    .line 83
    long-to-int v9, v9

    .line 84
    add-int/2addr v1, v9

    .line 85
    and-long v9, v3, v5

    .line 86
    .line 87
    long-to-int v9, v9

    .line 88
    and-long/2addr v7, v5

    .line 89
    long-to-int v7, v7

    .line 90
    add-int/2addr v9, v7

    .line 91
    int-to-long v7, v1

    .line 92
    shl-long v7, v7, p3

    .line 93
    .line 94
    int-to-long v9, v9

    .line 95
    and-long/2addr v5, v9

    .line 96
    or-long/2addr v5, v7

    .line 97
    move-wide/from16 v7, p5

    .line 98
    .line 99
    move-wide/from16 v9, p7

    .line 100
    .line 101
    move-object/from16 v13, p9

    .line 102
    .line 103
    invoke-direct/range {v2 .. v14}, Lx1/e;-><init>(JJJJJ[FLW/c$a;)V

    .line 104
    .line 105
    .line 106
    :goto_0
    move-object v1, v2

    .line 107
    goto :goto_1

    .line 108
    :cond_1
    new-instance v2, Lx1/e;

    .line 109
    .line 110
    move-wide/from16 v3, p1

    .line 111
    .line 112
    move-wide/from16 v5, p3

    .line 113
    .line 114
    move-wide/from16 v7, p5

    .line 115
    .line 116
    move-wide/from16 v9, p7

    .line 117
    .line 118
    move-object/from16 v13, p9

    .line 119
    .line 120
    invoke-direct/range {v2 .. v14}, Lx1/e;-><init>(JJJJJ[FLW/c$a;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :goto_1
    if-nez v1, :cond_2

    .line 125
    .line 126
    return-void

    .line 127
    :cond_2
    iget-object v0, p0, Lx1/f$a;->c:LK/I;

    .line 128
    .line 129
    invoke-virtual {v0, v1}, LK/I;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public final b()V
    .locals 9

    .line 1
    iget-object v0, p0, Lx1/f$a;->h:Lx1/f;

    .line 2
    .line 3
    iget-object v1, v0, Lx1/f;->a:LF/B;

    .line 4
    .line 5
    iget v2, p0, Lx1/f$a;->a:I

    .line 6
    .line 7
    invoke-virtual {v1, v2}, LF/B;->g(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    check-cast v3, Lx1/f$a;

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    if-eqz v5, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lx1/f$a;->d:Lx1/f$a;

    .line 24
    .line 25
    iput-object v4, p0, Lx1/f$a;->d:Lx1/f$a;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, v2}, LF/B;->d(I)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    iget-object v3, v1, LF/k;->c:[Ljava/lang/Object;

    .line 34
    .line 35
    aget-object v4, v3, p0

    .line 36
    .line 37
    iget-object v1, v1, LF/k;->b:[I

    .line 38
    .line 39
    aput v2, v1, p0

    .line 40
    .line 41
    aput-object v0, v3, p0

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    iget-object p0, p0, Lx1/f$a;->b:LW/c$a;

    .line 45
    .line 46
    iget-object p0, p0, LO0/i$c;->a:LO0/i$c;

    .line 47
    .line 48
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    iget-boolean v0, p0, Lo1/E;->h:Z

    .line 53
    .line 54
    if-eqz v0, :cond_7

    .line 55
    .line 56
    invoke-static {p0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Lo1/q0;->getRectManager()Lx1/d;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget p0, p0, Lo1/E;->b:I

    .line 68
    .line 69
    iget-object v0, v0, Lx1/d;->a:Lx1/a;

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    invoke-virtual {v0, p0, v1}, Lx1/a;->c(IZ)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_2
    invoke-virtual {v1, v2}, LF/B;->d(I)I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    iget-object v6, v1, LF/k;->c:[Ljava/lang/Object;

    .line 81
    .line 82
    aget-object v7, v6, v5

    .line 83
    .line 84
    iget-object v1, v1, LF/k;->b:[I

    .line 85
    .line 86
    aput v2, v1, v5

    .line 87
    .line 88
    aput-object v3, v6, v5

    .line 89
    .line 90
    :goto_0
    iget-object v1, v3, Lx1/f$a;->d:Lx1/f$a;

    .line 91
    .line 92
    if-nez v1, :cond_8

    .line 93
    .line 94
    :goto_1
    iget-object v1, v0, Lx1/f;->b:Lx1/f$a;

    .line 95
    .line 96
    if-ne v1, p0, :cond_3

    .line 97
    .line 98
    iget-object v1, v1, Lx1/f$a;->d:Lx1/f$a;

    .line 99
    .line 100
    iput-object v1, v0, Lx1/f;->b:Lx1/f$a;

    .line 101
    .line 102
    iput-object v4, p0, Lx1/f$a;->d:Lx1/f$a;

    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    if-eqz v1, :cond_4

    .line 106
    .line 107
    iget-object v0, v1, Lx1/f$a;->d:Lx1/f$a;

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_4
    move-object v0, v4

    .line 111
    :goto_2
    move-object v8, v1

    .line 112
    move-object v1, v0

    .line 113
    move-object v0, v8

    .line 114
    if-eqz v1, :cond_7

    .line 115
    .line 116
    if-ne v1, p0, :cond_6

    .line 117
    .line 118
    if-eqz v0, :cond_5

    .line 119
    .line 120
    iget-object v1, v1, Lx1/f$a;->d:Lx1/f$a;

    .line 121
    .line 122
    iput-object v1, v0, Lx1/f$a;->d:Lx1/f$a;

    .line 123
    .line 124
    :cond_5
    iput-object v4, p0, Lx1/f$a;->d:Lx1/f$a;

    .line 125
    .line 126
    return-void

    .line 127
    :cond_6
    iget-object v0, v1, Lx1/f$a;->d:Lx1/f$a;

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_7
    return-void

    .line 131
    :cond_8
    if-ne v1, p0, :cond_9

    .line 132
    .line 133
    iget-object v0, p0, Lx1/f$a;->d:Lx1/f$a;

    .line 134
    .line 135
    iput-object v0, v3, Lx1/f$a;->d:Lx1/f$a;

    .line 136
    .line 137
    iput-object v4, p0, Lx1/f$a;->d:Lx1/f$a;

    .line 138
    .line 139
    return-void

    .line 140
    :cond_9
    move-object v3, v1

    .line 141
    goto :goto_0
.end method
