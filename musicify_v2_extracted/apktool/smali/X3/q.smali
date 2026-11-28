.class public final LX3/q;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX3/q$a;,
        LX3/q$c;,
        LX3/q$b;
    }
.end annotation


# instance fields
.field public final a:LX3/f;

.field public final b:Landroid/content/Context;

.field public c:LX3/q$a;

.field public d:Z

.field public e:Landroid/view/Surface;

.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:I

.field public k:J

.field public l:J

.field public m:J

.field public n:J

.field public o:J

.field public p:J

.field public q:J

.field public r:J

.field public s:J


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX3/q;->b:Landroid/content/Context;

    .line 5
    .line 6
    new-instance p1, LX3/f;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v0, LX3/f$a;

    .line 12
    .line 13
    invoke-direct {v0}, LX3/f$a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p1, LX3/f;->a:LX3/f$a;

    .line 17
    .line 18
    new-instance v0, LX3/f$a;

    .line 19
    .line 20
    invoke-direct {v0}, LX3/f$a;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p1, LX3/f;->b:LX3/f$a;

    .line 24
    .line 25
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    iput-wide v0, p1, LX3/f;->d:J

    .line 31
    .line 32
    iput-object p1, p0, LX3/q;->a:LX3/f;

    .line 33
    .line 34
    const/high16 p1, -0x40800000    # -1.0f

    .line 35
    .line 36
    iput p1, p0, LX3/q;->f:F

    .line 37
    .line 38
    const/high16 p1, 0x3f800000    # 1.0f

    .line 39
    .line 40
    iput p1, p0, LX3/q;->i:F

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    iput p1, p0, LX3/q;->j:I

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, LX3/q;->e:Landroid/view/Surface;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, p0, LX3/q;->j:I

    .line 6
    .line 7
    const/high16 v2, -0x80000000

    .line 8
    .line 9
    if-eq v1, v2, :cond_1

    .line 10
    .line 11
    iget v1, p0, LX3/q;->h:F

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    cmpl-float v1, v1, v2

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iput v2, p0, LX3/q;->h:F

    .line 26
    .line 27
    iget-object p0, p0, LX3/q;->e:Landroid/view/Surface;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    :try_start_0
    invoke-virtual {p0, v2, v0}, Landroid/view/Surface;->setFrameRate(FI)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    move-exception p0

    .line 35
    const-string v0, "Failed to call Surface.setFrameRate"

    .line 36
    .line 37
    invoke-static {v0, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method

.method public final b()V
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, LX3/q;->m:J

    .line 4
    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    iput-wide v2, p0, LX3/q;->q:J

    .line 8
    .line 9
    iput-wide v2, p0, LX3/q;->n:J

    .line 10
    .line 11
    iput-wide v0, p0, LX3/q;->k:J

    .line 12
    .line 13
    iput-wide v0, p0, LX3/q;->l:J

    .line 14
    .line 15
    return-void
.end method

.method public final c()V
    .locals 8

    .line 1
    iget-object v0, p0, LX3/q;->e:Landroid/view/Surface;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_5

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, LX3/q;->a:LX3/f;

    .line 8
    .line 9
    iget-object v1, v0, LX3/f;->a:LX3/f$a;

    .line 10
    .line 11
    invoke-virtual {v1}, LX3/f$a;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/high16 v2, -0x40800000    # -1.0f

    .line 16
    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    iget-object v1, v0, LX3/f;->a:LX3/f$a;

    .line 20
    .line 21
    invoke-virtual {v1}, LX3/f$a;->a()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    iget-object v1, v0, LX3/f;->a:LX3/f$a;

    .line 28
    .line 29
    iget-wide v3, v1, LX3/f$a;->e:J

    .line 30
    .line 31
    const-wide/16 v5, 0x0

    .line 32
    .line 33
    cmp-long v7, v3, v5

    .line 34
    .line 35
    if-nez v7, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-wide v5, v1, LX3/f$a;->f:J

    .line 39
    .line 40
    div-long/2addr v5, v3

    .line 41
    :goto_0
    long-to-double v3, v5

    .line 42
    const-wide v5, 0x41cdcd6500000000L    # 1.0E9

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    div-double/2addr v5, v3

    .line 48
    double-to-float v1, v5

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move v1, v2

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    iget v1, p0, LX3/q;->f:F

    .line 53
    .line 54
    :goto_1
    iget v3, p0, LX3/q;->g:F

    .line 55
    .line 56
    cmpl-float v4, v1, v3

    .line 57
    .line 58
    if-nez v4, :cond_4

    .line 59
    .line 60
    goto :goto_5

    .line 61
    :cond_4
    cmpl-float v4, v1, v2

    .line 62
    .line 63
    if-eqz v4, :cond_7

    .line 64
    .line 65
    cmpl-float v2, v3, v2

    .line 66
    .line 67
    if-eqz v2, :cond_7

    .line 68
    .line 69
    iget-object v2, v0, LX3/f;->a:LX3/f$a;

    .line 70
    .line 71
    invoke-virtual {v2}, LX3/f$a;->a()Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_6

    .line 76
    .line 77
    iget-object v2, v0, LX3/f;->a:LX3/f$a;

    .line 78
    .line 79
    invoke-virtual {v2}, LX3/f$a;->a()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_5

    .line 84
    .line 85
    iget-object v0, v0, LX3/f;->a:LX3/f$a;

    .line 86
    .line 87
    iget-wide v2, v0, LX3/f$a;->f:J

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    :goto_2
    const-wide v4, 0x12a05f200L

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    cmp-long v0, v2, v4

    .line 101
    .line 102
    if-ltz v0, :cond_6

    .line 103
    .line 104
    const v0, 0x3dcccccd    # 0.1f

    .line 105
    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 109
    .line 110
    :goto_3
    iget v2, p0, LX3/q;->g:F

    .line 111
    .line 112
    sub-float v2, v1, v2

    .line 113
    .line 114
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    cmpl-float v0, v2, v0

    .line 119
    .line 120
    if-ltz v0, :cond_9

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_7
    if-eqz v4, :cond_8

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_8
    iget v0, v0, LX3/f;->e:I

    .line 127
    .line 128
    const/16 v2, 0x1e

    .line 129
    .line 130
    if-lt v0, v2, :cond_9

    .line 131
    .line 132
    :goto_4
    iput v1, p0, LX3/q;->g:F

    .line 133
    .line 134
    const/4 v0, 0x0

    .line 135
    invoke-virtual {p0, v0}, LX3/q;->d(Z)V

    .line 136
    .line 137
    .line 138
    :cond_9
    :goto_5
    return-void
.end method

.method public final d(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, LX3/q;->e:Landroid/view/Surface;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget v1, p0, LX3/q;->j:I

    .line 6
    .line 7
    const/high16 v2, -0x80000000

    .line 8
    .line 9
    if-eq v1, v2, :cond_4

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    iget-boolean v0, p0, LX3/q;->d:Z

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget v0, p0, LX3/q;->g:F

    .line 24
    .line 25
    const/high16 v2, -0x40800000    # -1.0f

    .line 26
    .line 27
    cmpl-float v2, v0, v2

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    iget v2, p0, LX3/q;->i:F

    .line 32
    .line 33
    mul-float/2addr v0, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move v0, v1

    .line 36
    :goto_0
    if-nez p1, :cond_2

    .line 37
    .line 38
    iget p1, p0, LX3/q;->h:F

    .line 39
    .line 40
    cmpl-float p1, p1, v0

    .line 41
    .line 42
    if-nez p1, :cond_2

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    iput v0, p0, LX3/q;->h:F

    .line 46
    .line 47
    iget-object p0, p0, LX3/q;->e:Landroid/view/Surface;

    .line 48
    .line 49
    cmpl-float p1, v0, v1

    .line 50
    .line 51
    if-nez p1, :cond_3

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 p1, 0x1

    .line 56
    :goto_1
    :try_start_0
    invoke-virtual {p0, v0, p1}, Landroid/view/Surface;->setFrameRate(FI)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catch_0
    move-exception p0

    .line 61
    const-string p1, "Failed to call Surface.setFrameRate"

    .line 62
    .line 63
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    :cond_4
    :goto_2
    return-void
.end method
