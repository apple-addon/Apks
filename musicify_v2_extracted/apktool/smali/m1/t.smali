.class public final Lm1/t;
.super Lx2/U$b;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;
.implements Lx2/q;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public b:Z

.field public c:I

.field public d:Lx2/V;

.field public final e:LF/K;

.field public final f:Lz0/A0;

.field public final g:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "Lz0/t0<",
            "Landroid/graphics/Rect;",
            ">;>;"
        }
    .end annotation
.end field

.field public final h:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Lm1/A0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lx2/U$b;-><init>(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, LF/K;

    .line 6
    .line 7
    const/16 v1, 0x9

    .line 8
    .line 9
    invoke-direct {v0, v1}, LF/K;-><init>(I)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Lm1/U0;->a:Lm1/U0$a;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget-object v1, Lm1/U0$a;->b:Lm1/V0;

    .line 18
    .line 19
    new-instance v2, Lm1/X0;

    .line 20
    .line 21
    const-string v3, "caption bar"

    .line 22
    .line 23
    invoke-direct {v2, v3}, Lm1/X0;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Lm1/U0$a;->c:Lm1/V0;

    .line 30
    .line 31
    new-instance v2, Lm1/X0;

    .line 32
    .line 33
    const-string v3, "display cutout"

    .line 34
    .line 35
    invoke-direct {v2, v3}, Lm1/X0;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    sget-object v1, Lm1/U0$a;->d:Lm1/V0;

    .line 42
    .line 43
    new-instance v2, Lm1/X0;

    .line 44
    .line 45
    const-string v3, "ime"

    .line 46
    .line 47
    invoke-direct {v2, v3}, Lm1/X0;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object v1, Lm1/U0$a;->e:Lm1/V0;

    .line 54
    .line 55
    new-instance v2, Lm1/X0;

    .line 56
    .line 57
    const-string v3, "mandatory system gestures"

    .line 58
    .line 59
    invoke-direct {v2, v3}, Lm1/X0;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    sget-object v1, Lm1/U0$a;->f:Lm1/V0;

    .line 66
    .line 67
    new-instance v2, Lm1/X0;

    .line 68
    .line 69
    const-string v3, "navigation bars"

    .line 70
    .line 71
    invoke-direct {v2, v3}, Lm1/X0;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    sget-object v1, Lm1/U0$a;->g:Lm1/V0;

    .line 78
    .line 79
    new-instance v2, Lm1/X0;

    .line 80
    .line 81
    const-string v3, "status bars"

    .line 82
    .line 83
    invoke-direct {v2, v3}, Lm1/X0;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    sget-object v1, Lm1/U0$a;->h:Lm1/V0;

    .line 90
    .line 91
    new-instance v2, Lm1/X0;

    .line 92
    .line 93
    const-string v3, "system gestures"

    .line 94
    .line 95
    invoke-direct {v2, v3}, Lm1/X0;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    sget-object v1, Lm1/U0$a;->i:Lm1/V0;

    .line 102
    .line 103
    new-instance v2, Lm1/X0;

    .line 104
    .line 105
    const-string v3, "tappable element"

    .line 106
    .line 107
    invoke-direct {v2, v3}, Lm1/X0;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    sget-object v1, Lm1/U0$a;->j:Lm1/V0;

    .line 114
    .line 115
    new-instance v2, Lm1/X0;

    .line 116
    .line 117
    const-string v3, "waterfall"

    .line 118
    .line 119
    invoke-direct {v2, v3}, Lm1/X0;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iput-object v0, p0, Lm1/t;->e:LF/K;

    .line 126
    .line 127
    new-instance v0, Lz0/A0;

    .line 128
    .line 129
    const/4 v1, 0x0

    .line 130
    invoke-direct {v0, v1}, Lz0/A0;-><init>(I)V

    .line 131
    .line 132
    .line 133
    iput-object v0, p0, Lm1/t;->f:Lz0/A0;

    .line 134
    .line 135
    new-instance v0, LF/H;

    .line 136
    .line 137
    const/4 v1, 0x4

    .line 138
    invoke-direct {v0, v1}, LF/H;-><init>(I)V

    .line 139
    .line 140
    .line 141
    iput-object v0, p0, Lm1/t;->g:LF/H;

    .line 142
    .line 143
    new-instance v0, LM0/q;

    .line 144
    .line 145
    invoke-direct {v0}, LM0/q;-><init>()V

    .line 146
    .line 147
    .line 148
    iput-object v0, p0, Lm1/t;->h:LM0/q;

    .line 149
    .line 150
    return-void
.end method


# virtual methods
.method public final a(Lx2/U;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lm1/t;->b:Z

    .line 3
    .line 4
    iget-object p1, p1, Lx2/U;->a:Lx2/U$c;

    .line 5
    .line 6
    iget-object p1, p1, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/WindowInsetsAnimation;->getTypeMask()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget v1, p0, Lm1/t;->c:I

    .line 13
    .line 14
    not-int v2, p1

    .line 15
    and-int/2addr v1, v2

    .line 16
    iput v1, p0, Lm1/t;->c:I

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-object v1, p0, Lm1/t;->d:Lx2/V;

    .line 20
    .line 21
    sget-object v1, Lm1/W0;->a:LF/B;

    .line 22
    .line 23
    invoke-virtual {v1, p1}, LF/k;->b(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lm1/U0;

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Lm1/t;->e:LF/K;

    .line 32
    .line 33
    invoke-virtual {v1, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    check-cast p1, Lm1/X0;

    .line 41
    .line 42
    iget-object v1, p1, Lm1/X0;->c:Lz0/z0;

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-virtual {v1, v2}, Lz0/p1;->o(F)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p1, Lm1/X0;->e:Lz0/z0;

    .line 49
    .line 50
    const/high16 v3, 0x3f800000    # 1.0f

    .line 51
    .line 52
    invoke-virtual {v1, v3}, Lz0/p1;->o(F)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p1, Lm1/X0;->d:Lz0/B0;

    .line 56
    .line 57
    const-wide/16 v3, 0x0

    .line 58
    .line 59
    invoke-virtual {v1, v3, v4}, Lz0/r1;->r(J)V

    .line 60
    .line 61
    .line 62
    iget-object v1, p1, Lm1/X0;->c:Lz0/z0;

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Lz0/p1;->o(F)V

    .line 65
    .line 66
    .line 67
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 68
    .line 69
    iget-object v2, p1, Lm1/X0;->b:Lz0/C0;

    .line 70
    .line 71
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const-wide/16 v1, -0x1

    .line 75
    .line 76
    iput-wide v1, p1, Lm1/X0;->j:J

    .line 77
    .line 78
    iput-wide v1, p1, Lm1/X0;->k:J

    .line 79
    .line 80
    iget-object p0, p0, Lm1/t;->f:Lz0/A0;

    .line 81
    .line 82
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    const/4 v1, 0x1

    .line 87
    add-int/2addr p1, v1

    .line 88
    invoke-virtual {p0, p1}, Lz0/q1;->f(I)V

    .line 89
    .line 90
    .line 91
    sget-object p0, LM0/n;->c:Ljava/lang/Object;

    .line 92
    .line 93
    monitor-enter p0

    .line 94
    :try_start_0
    sget-object p1, LM0/n;->j:LM0/a;

    .line 95
    .line 96
    iget-object p1, p1, LM0/b;->h:LF/L;

    .line 97
    .line 98
    if-eqz p1, :cond_0

    .line 99
    .line 100
    invoke-virtual {p1}, LF/X;->c()Z

    .line 101
    .line 102
    .line 103
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    if-ne p1, v1, :cond_0

    .line 105
    .line 106
    move v0, v1

    .line 107
    goto :goto_0

    .line 108
    :catchall_0
    move-exception p1

    .line 109
    goto :goto_1

    .line 110
    :cond_0
    :goto_0
    monitor-exit p0

    .line 111
    if-eqz v0, :cond_1

    .line 112
    .line 113
    invoke-static {}, LM0/n;->a()V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :goto_1
    monitor-exit p0

    .line 118
    throw p1

    .line 119
    :cond_1
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lm1/t;->b:Z

    .line 3
    .line 4
    return-void
.end method

.method public final c(Lx2/V;Ljava/util/List;)Lx2/V;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx2/V;",
            "Ljava/util/List<",
            "Lx2/U;",
            ">;)",
            "Lx2/V;"
        }
    .end annotation

    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lx2/U;

    .line 16
    .line 17
    iget-object v3, v2, Lx2/U;->a:Lx2/U$c;

    .line 18
    .line 19
    iget-object v3, v3, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 20
    .line 21
    invoke-virtual {v3}, Landroid/view/WindowInsetsAnimation;->getTypeMask()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    sget-object v4, Lm1/W0;->a:LF/B;

    .line 26
    .line 27
    invoke-virtual {v4, v3}, LF/k;->b(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Lm1/U0;

    .line 32
    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    iget-object v4, p0, Lm1/t;->e:LF/K;

    .line 36
    .line 37
    invoke-virtual {v4, v3}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    check-cast v3, Lm1/X0;

    .line 45
    .line 46
    iget-object v4, v3, Lm1/X0;->b:Lz0/C0;

    .line 47
    .line 48
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_0

    .line 59
    .line 60
    iget-object v4, v2, Lx2/U;->a:Lx2/U$c;

    .line 61
    .line 62
    iget-object v4, v4, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 63
    .line 64
    invoke-virtual {v4}, Landroid/view/WindowInsetsAnimation;->getInterpolatedFraction()F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    iget-object v5, v3, Lm1/X0;->c:Lz0/z0;

    .line 69
    .line 70
    invoke-virtual {v5, v4}, Lz0/p1;->o(F)V

    .line 71
    .line 72
    .line 73
    iget-object v2, v2, Lx2/U;->a:Lx2/U$c;

    .line 74
    .line 75
    iget-object v4, v2, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 76
    .line 77
    invoke-virtual {v4}, Landroid/view/WindowInsetsAnimation;->getAlpha()F

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    iget-object v5, v3, Lm1/X0;->e:Lz0/z0;

    .line 82
    .line 83
    invoke-virtual {v5, v4}, Lz0/p1;->o(F)V

    .line 84
    .line 85
    .line 86
    iget-object v2, v2, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 87
    .line 88
    invoke-virtual {v2}, Landroid/view/WindowInsetsAnimation;->getDurationMillis()J

    .line 89
    .line 90
    .line 91
    move-result-wide v4

    .line 92
    iget-object v2, v3, Lm1/X0;->d:Lz0/B0;

    .line 93
    .line 94
    invoke-virtual {v2, v4, v5}, Lz0/r1;->r(J)V

    .line 95
    .line 96
    .line 97
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_1
    invoke-virtual {p0, p1}, Lm1/t;->e(Lx2/V;)V

    .line 101
    .line 102
    .line 103
    return-object p1
.end method

.method public final d(Lx2/U;Lx2/U$a;)Lx2/U$a;
    .locals 8

    .line 1
    iget-object v0, p0, Lm1/t;->d:Lx2/V;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Lm1/t;->b:Z

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    iput-object v2, p0, Lm1/t;->d:Lx2/V;

    .line 8
    .line 9
    iget-object v2, p1, Lx2/U;->a:Lx2/U$c;

    .line 10
    .line 11
    iget-object v2, v2, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/view/WindowInsetsAnimation;->getDurationMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    const-wide/16 v4, 0x0

    .line 18
    .line 19
    cmp-long v2, v2, v4

    .line 20
    .line 21
    if-lez v2, :cond_1

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v2, p1, Lx2/U;->a:Lx2/U$c;

    .line 26
    .line 27
    iget-object v2, v2, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/view/WindowInsetsAnimation;->getTypeMask()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iget v3, p0, Lm1/t;->c:I

    .line 34
    .line 35
    or-int/2addr v3, v2

    .line 36
    iput v3, p0, Lm1/t;->c:I

    .line 37
    .line 38
    sget-object v3, Lm1/W0;->a:LF/B;

    .line 39
    .line 40
    invoke-virtual {v3, v2}, LF/k;->b(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Lm1/U0;

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    iget-object v4, p0, Lm1/t;->e:LF/K;

    .line 49
    .line 50
    invoke-virtual {v4, v3}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    check-cast v3, Lm1/X0;

    .line 58
    .line 59
    iget-object v0, v0, Lx2/V;->a:Lx2/V$k;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Lx2/V$k;->g(I)Ln2/b;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget v2, v0, Ln2/b;->a:I

    .line 66
    .line 67
    int-to-long v4, v2

    .line 68
    const/16 v2, 0x30

    .line 69
    .line 70
    shl-long/2addr v4, v2

    .line 71
    iget v2, v0, Ln2/b;->b:I

    .line 72
    .line 73
    int-to-long v6, v2

    .line 74
    const/16 v2, 0x20

    .line 75
    .line 76
    shl-long/2addr v6, v2

    .line 77
    or-long/2addr v4, v6

    .line 78
    iget v2, v0, Ln2/b;->c:I

    .line 79
    .line 80
    int-to-long v6, v2

    .line 81
    const/16 v2, 0x10

    .line 82
    .line 83
    shl-long/2addr v6, v2

    .line 84
    or-long/2addr v4, v6

    .line 85
    iget v0, v0, Ln2/b;->d:I

    .line 86
    .line 87
    int-to-long v6, v0

    .line 88
    or-long/2addr v4, v6

    .line 89
    iget-wide v6, v3, Lm1/X0;->h:J

    .line 90
    .line 91
    invoke-static {v4, v5, v6, v7}, Lm1/P0;->a(JJ)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_1

    .line 96
    .line 97
    iput-wide v6, v3, Lm1/X0;->j:J

    .line 98
    .line 99
    iput-wide v4, v3, Lm1/X0;->k:J

    .line 100
    .line 101
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 102
    .line 103
    iget-object v2, v3, Lm1/X0;->b:Lz0/C0;

    .line 104
    .line 105
    invoke-virtual {v2, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p1, Lx2/U;->a:Lx2/U$c;

    .line 109
    .line 110
    iget-object v0, v0, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 111
    .line 112
    invoke-virtual {v0}, Landroid/view/WindowInsetsAnimation;->getInterpolatedFraction()F

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    iget-object v2, v3, Lm1/X0;->c:Lz0/z0;

    .line 117
    .line 118
    invoke-virtual {v2, v0}, Lz0/p1;->o(F)V

    .line 119
    .line 120
    .line 121
    iget-object p1, p1, Lx2/U;->a:Lx2/U$c;

    .line 122
    .line 123
    iget-object v0, p1, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 124
    .line 125
    invoke-virtual {v0}, Landroid/view/WindowInsetsAnimation;->getAlpha()F

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    iget-object v2, v3, Lm1/X0;->e:Lz0/z0;

    .line 130
    .line 131
    invoke-virtual {v2, v0}, Lz0/p1;->o(F)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p1, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 135
    .line 136
    invoke-virtual {p1}, Landroid/view/WindowInsetsAnimation;->getDurationMillis()J

    .line 137
    .line 138
    .line 139
    move-result-wide v4

    .line 140
    iget-object p1, v3, Lm1/X0;->d:Lz0/B0;

    .line 141
    .line 142
    invoke-virtual {p1, v4, v5}, Lz0/r1;->r(J)V

    .line 143
    .line 144
    .line 145
    iget-object p0, p0, Lm1/t;->f:Lz0/A0;

    .line 146
    .line 147
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    const/4 v0, 0x1

    .line 152
    add-int/2addr p1, v0

    .line 153
    invoke-virtual {p0, p1}, Lz0/q1;->f(I)V

    .line 154
    .line 155
    .line 156
    sget-object p0, LM0/n;->c:Ljava/lang/Object;

    .line 157
    .line 158
    monitor-enter p0

    .line 159
    :try_start_0
    sget-object p1, LM0/n;->j:LM0/a;

    .line 160
    .line 161
    iget-object p1, p1, LM0/b;->h:LF/L;

    .line 162
    .line 163
    if-eqz p1, :cond_0

    .line 164
    .line 165
    invoke-virtual {p1}, LF/X;->c()Z

    .line 166
    .line 167
    .line 168
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 169
    if-ne p1, v0, :cond_0

    .line 170
    .line 171
    move v1, v0

    .line 172
    goto :goto_0

    .line 173
    :catchall_0
    move-exception p1

    .line 174
    goto :goto_1

    .line 175
    :cond_0
    :goto_0
    monitor-exit p0

    .line 176
    if-eqz v1, :cond_1

    .line 177
    .line 178
    invoke-static {}, LM0/n;->a()V

    .line 179
    .line 180
    .line 181
    return-object p2

    .line 182
    :goto_1
    monitor-exit p0

    .line 183
    throw p1

    .line 184
    :cond_1
    return-object p2
.end method

.method public final e(Lx2/V;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, Lm1/W0;->a:LF/B;

    .line 6
    .line 7
    iget-object v3, v2, LF/k;->b:[I

    .line 8
    .line 9
    iget-object v4, v2, LF/k;->c:[Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v2, v2, LF/k;->a:[J

    .line 12
    .line 13
    array-length v5, v2

    .line 14
    add-int/lit8 v5, v5, -0x2

    .line 15
    .line 16
    if-ltz v5, :cond_6

    .line 17
    .line 18
    const/4 v13, 0x0

    .line 19
    const/4 v14, 0x0

    .line 20
    const/4 v15, 0x0

    .line 21
    const/16 v16, 0x10

    .line 22
    .line 23
    const/16 v17, 0x20

    .line 24
    .line 25
    :goto_0
    aget-wide v7, v2, v13

    .line 26
    .line 27
    move/from16 v18, v13

    .line 28
    .line 29
    not-long v12, v7

    .line 30
    const/16 v19, 0x7

    .line 31
    .line 32
    shl-long v12, v12, v19

    .line 33
    .line 34
    and-long/2addr v12, v7

    .line 35
    const-wide v19, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    and-long v12, v12, v19

    .line 41
    .line 42
    cmp-long v12, v12, v19

    .line 43
    .line 44
    if-eqz v12, :cond_5

    .line 45
    .line 46
    sub-int v13, v18, v5

    .line 47
    .line 48
    not-int v12, v13

    .line 49
    ushr-int/lit8 v12, v12, 0x1f

    .line 50
    .line 51
    const/16 v13, 0x8

    .line 52
    .line 53
    rsub-int/lit8 v12, v12, 0x8

    .line 54
    .line 55
    const/4 v9, 0x0

    .line 56
    const/16 v19, 0x30

    .line 57
    .line 58
    :goto_1
    if-ge v9, v12, :cond_4

    .line 59
    .line 60
    const-wide/16 v20, 0xff

    .line 61
    .line 62
    and-long v20, v7, v20

    .line 63
    .line 64
    const-wide/16 v22, 0x80

    .line 65
    .line 66
    cmp-long v20, v20, v22

    .line 67
    .line 68
    if-gez v20, :cond_3

    .line 69
    .line 70
    shl-int/lit8 v20, v18, 0x3

    .line 71
    .line 72
    add-int v20, v20, v9

    .line 73
    .line 74
    const/16 v21, 0x1

    .line 75
    .line 76
    aget v6, v3, v20

    .line 77
    .line 78
    aget-object v20, v4, v20

    .line 79
    .line 80
    move-object/from16 v13, v20

    .line 81
    .line 82
    check-cast v13, Lm1/U0;

    .line 83
    .line 84
    iget-object v10, v1, Lx2/V;->a:Lx2/V$k;

    .line 85
    .line 86
    invoke-virtual {v10, v6}, Lx2/V$k;->g(I)Ln2/b;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    iget v11, v10, Ln2/b;->a:I

    .line 91
    .line 92
    move-object/from16 v24, v2

    .line 93
    .line 94
    move-object/from16 v20, v3

    .line 95
    .line 96
    int-to-long v2, v11

    .line 97
    shl-long v2, v2, v19

    .line 98
    .line 99
    iget v11, v10, Ln2/b;->b:I

    .line 100
    .line 101
    move-wide/from16 v25, v2

    .line 102
    .line 103
    int-to-long v2, v11

    .line 104
    shl-long v2, v2, v17

    .line 105
    .line 106
    or-long v2, v25, v2

    .line 107
    .line 108
    iget v11, v10, Ln2/b;->c:I

    .line 109
    .line 110
    move-wide/from16 v25, v2

    .line 111
    .line 112
    int-to-long v2, v11

    .line 113
    shl-long v2, v2, v16

    .line 114
    .line 115
    or-long v2, v25, v2

    .line 116
    .line 117
    iget v10, v10, Ln2/b;->d:I

    .line 118
    .line 119
    int-to-long v10, v10

    .line 120
    or-long/2addr v2, v10

    .line 121
    iget-object v10, v0, Lm1/t;->e:LF/K;

    .line 122
    .line 123
    invoke-virtual {v10, v13}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    check-cast v10, Lm1/X0;

    .line 131
    .line 132
    move-wide/from16 v25, v7

    .line 133
    .line 134
    iget-wide v7, v10, Lm1/X0;->h:J

    .line 135
    .line 136
    invoke-static {v2, v3, v7, v8}, Lm1/P0;->a(JJ)Z

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    if-nez v7, :cond_0

    .line 141
    .line 142
    iput-wide v2, v10, Lm1/X0;->h:J

    .line 143
    .line 144
    const-wide/16 v7, 0x0

    .line 145
    .line 146
    invoke-static {v2, v3, v7, v8}, Lm1/P0;->a(JJ)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    move/from16 v14, v21

    .line 151
    .line 152
    if-nez v2, :cond_0

    .line 153
    .line 154
    move v15, v14

    .line 155
    :cond_0
    const/16 v2, 0x8

    .line 156
    .line 157
    if-eq v6, v2, :cond_1

    .line 158
    .line 159
    iget-object v2, v1, Lx2/V;->a:Lx2/V$k;

    .line 160
    .line 161
    invoke-virtual {v2, v6}, Lx2/V$k;->h(I)Ln2/b;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    iget v3, v2, Ln2/b;->a:I

    .line 166
    .line 167
    int-to-long v7, v3

    .line 168
    shl-long v7, v7, v19

    .line 169
    .line 170
    iget v3, v2, Ln2/b;->b:I

    .line 171
    .line 172
    move-object v11, v4

    .line 173
    int-to-long v3, v3

    .line 174
    shl-long v3, v3, v17

    .line 175
    .line 176
    or-long/2addr v3, v7

    .line 177
    iget v7, v2, Ln2/b;->c:I

    .line 178
    .line 179
    int-to-long v7, v7

    .line 180
    shl-long v7, v7, v16

    .line 181
    .line 182
    or-long/2addr v3, v7

    .line 183
    iget v2, v2, Ln2/b;->d:I

    .line 184
    .line 185
    int-to-long v7, v2

    .line 186
    or-long v2, v3, v7

    .line 187
    .line 188
    iget-wide v7, v10, Lm1/X0;->i:J

    .line 189
    .line 190
    invoke-static {v7, v8, v2, v3}, Lm1/P0;->a(JJ)Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    if-nez v4, :cond_2

    .line 195
    .line 196
    iput-wide v2, v10, Lm1/X0;->i:J

    .line 197
    .line 198
    const-wide/16 v7, 0x0

    .line 199
    .line 200
    invoke-static {v2, v3, v7, v8}, Lm1/P0;->a(JJ)Z

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    move/from16 v14, v21

    .line 205
    .line 206
    if-nez v2, :cond_2

    .line 207
    .line 208
    move v15, v14

    .line 209
    goto :goto_2

    .line 210
    :cond_1
    move-object v11, v4

    .line 211
    :cond_2
    :goto_2
    iget-object v2, v1, Lx2/V;->a:Lx2/V$k;

    .line 212
    .line 213
    invoke-virtual {v2, v6}, Lx2/V$k;->q(I)Z

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    iget-object v3, v10, Lm1/X0;->a:Lz0/C0;

    .line 222
    .line 223
    invoke-virtual {v3, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    const/16 v2, 0x8

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_3
    move-object/from16 v24, v2

    .line 230
    .line 231
    move-object/from16 v20, v3

    .line 232
    .line 233
    move-object v11, v4

    .line 234
    move-wide/from16 v25, v7

    .line 235
    .line 236
    const/16 v21, 0x1

    .line 237
    .line 238
    move v2, v13

    .line 239
    :goto_3
    shr-long v7, v25, v2

    .line 240
    .line 241
    add-int/lit8 v9, v9, 0x1

    .line 242
    .line 243
    move v13, v2

    .line 244
    move-object v4, v11

    .line 245
    move-object/from16 v3, v20

    .line 246
    .line 247
    move-object/from16 v2, v24

    .line 248
    .line 249
    goto/16 :goto_1

    .line 250
    .line 251
    :cond_4
    move-object/from16 v24, v2

    .line 252
    .line 253
    move-object/from16 v20, v3

    .line 254
    .line 255
    move-object v11, v4

    .line 256
    move v2, v13

    .line 257
    const/16 v21, 0x1

    .line 258
    .line 259
    if-ne v12, v2, :cond_7

    .line 260
    .line 261
    :goto_4
    move/from16 v12, v18

    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_5
    move-object/from16 v24, v2

    .line 265
    .line 266
    move-object/from16 v20, v3

    .line 267
    .line 268
    move-object v11, v4

    .line 269
    const/16 v19, 0x30

    .line 270
    .line 271
    const/16 v21, 0x1

    .line 272
    .line 273
    goto :goto_4

    .line 274
    :goto_5
    if-eq v12, v5, :cond_7

    .line 275
    .line 276
    add-int/lit8 v13, v12, 0x1

    .line 277
    .line 278
    move-object v4, v11

    .line 279
    move-object/from16 v3, v20

    .line 280
    .line 281
    move-object/from16 v2, v24

    .line 282
    .line 283
    goto/16 :goto_0

    .line 284
    .line 285
    :cond_6
    const/16 v16, 0x10

    .line 286
    .line 287
    const/16 v17, 0x20

    .line 288
    .line 289
    const/16 v19, 0x30

    .line 290
    .line 291
    const/16 v21, 0x1

    .line 292
    .line 293
    const/4 v14, 0x0

    .line 294
    const/4 v15, 0x0

    .line 295
    :cond_7
    iget-object v1, v1, Lx2/V;->a:Lx2/V$k;

    .line 296
    .line 297
    invoke-virtual {v1}, Lx2/V$k;->f()Lx2/e;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    if-nez v1, :cond_8

    .line 302
    .line 303
    const-wide/16 v7, 0x0

    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_8
    iget-object v2, v1, Lx2/e;->a:Landroid/view/DisplayCutout;

    .line 307
    .line 308
    invoke-virtual {v2}, Landroid/view/DisplayCutout;->getWaterfallInsets()Landroid/graphics/Insets;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    invoke-static {v2}, Ln2/b;->b(Landroid/graphics/Insets;)Ln2/b;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    iget v3, v2, Ln2/b;->a:I

    .line 317
    .line 318
    int-to-long v3, v3

    .line 319
    shl-long v3, v3, v19

    .line 320
    .line 321
    iget v5, v2, Ln2/b;->b:I

    .line 322
    .line 323
    int-to-long v5, v5

    .line 324
    shl-long v5, v5, v17

    .line 325
    .line 326
    or-long/2addr v3, v5

    .line 327
    iget v5, v2, Ln2/b;->c:I

    .line 328
    .line 329
    int-to-long v5, v5

    .line 330
    shl-long v5, v5, v16

    .line 331
    .line 332
    or-long/2addr v3, v5

    .line 333
    iget v2, v2, Ln2/b;->d:I

    .line 334
    .line 335
    int-to-long v5, v2

    .line 336
    or-long v2, v3, v5

    .line 337
    .line 338
    move-wide v7, v2

    .line 339
    :goto_6
    iget-object v2, v0, Lm1/t;->e:LF/K;

    .line 340
    .line 341
    sget-object v3, Lm1/U0;->a:Lm1/U0$a;

    .line 342
    .line 343
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 344
    .line 345
    .line 346
    sget-object v3, Lm1/U0$a;->j:Lm1/V0;

    .line 347
    .line 348
    invoke-virtual {v2, v3}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    check-cast v2, Lm1/X0;

    .line 356
    .line 357
    const-wide/16 v3, 0x0

    .line 358
    .line 359
    invoke-static {v7, v8, v3, v4}, Lm1/P0;->a(JJ)Z

    .line 360
    .line 361
    .line 362
    move-result v5

    .line 363
    xor-int/lit8 v3, v5, 0x1

    .line 364
    .line 365
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    iget-object v4, v2, Lm1/X0;->a:Lz0/C0;

    .line 370
    .line 371
    invoke-virtual {v4, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    iget-wide v3, v2, Lm1/X0;->h:J

    .line 375
    .line 376
    invoke-static {v3, v4, v7, v8}, Lm1/P0;->a(JJ)Z

    .line 377
    .line 378
    .line 379
    move-result v3

    .line 380
    if-nez v3, :cond_9

    .line 381
    .line 382
    iput-wide v7, v2, Lm1/X0;->h:J

    .line 383
    .line 384
    iput-wide v7, v2, Lm1/X0;->i:J

    .line 385
    .line 386
    const-wide/16 v3, 0x0

    .line 387
    .line 388
    invoke-static {v7, v8, v3, v4}, Lm1/P0;->a(JJ)Z

    .line 389
    .line 390
    .line 391
    move-result v2

    .line 392
    move/from16 v14, v21

    .line 393
    .line 394
    if-nez v2, :cond_9

    .line 395
    .line 396
    move v15, v14

    .line 397
    :cond_9
    if-nez v1, :cond_a

    .line 398
    .line 399
    iget-object v1, v0, Lm1/t;->g:LF/H;

    .line 400
    .line 401
    iget v2, v1, LF/P;->b:I

    .line 402
    .line 403
    if-lez v2, :cond_f

    .line 404
    .line 405
    invoke-virtual {v1}, LF/H;->j()V

    .line 406
    .line 407
    .line 408
    iget-object v1, v0, Lm1/t;->h:LM0/q;

    .line 409
    .line 410
    invoke-virtual {v1}, LM0/q;->clear()V

    .line 411
    .line 412
    .line 413
    move/from16 v14, v21

    .line 414
    .line 415
    goto/16 :goto_a

    .line 416
    .line 417
    :cond_a
    iget-object v1, v1, Lx2/e;->a:Landroid/view/DisplayCutout;

    .line 418
    .line 419
    invoke-virtual {v1}, Landroid/view/DisplayCutout;->getBoundingRects()Ljava/util/List;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 424
    .line 425
    .line 426
    move-result v2

    .line 427
    iget-object v3, v0, Lm1/t;->g:LF/H;

    .line 428
    .line 429
    iget v4, v3, LF/P;->b:I

    .line 430
    .line 431
    if-ge v2, v4, :cond_b

    .line 432
    .line 433
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    iget-object v4, v0, Lm1/t;->g:LF/H;

    .line 438
    .line 439
    iget v4, v4, LF/P;->b:I

    .line 440
    .line 441
    invoke-virtual {v3, v2, v4}, LF/H;->m(II)V

    .line 442
    .line 443
    .line 444
    iget-object v2, v0, Lm1/t;->h:LM0/q;

    .line 445
    .line 446
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 447
    .line 448
    .line 449
    move-result v3

    .line 450
    iget-object v4, v0, Lm1/t;->h:LM0/q;

    .line 451
    .line 452
    invoke-virtual {v4}, LM0/q;->size()I

    .line 453
    .line 454
    .line 455
    move-result v4

    .line 456
    invoke-virtual {v2, v3, v4}, LM0/q;->f(II)V

    .line 457
    .line 458
    .line 459
    move/from16 v14, v21

    .line 460
    .line 461
    goto :goto_8

    .line 462
    :cond_b
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 463
    .line 464
    .line 465
    move-result v2

    .line 466
    iget-object v3, v0, Lm1/t;->g:LF/H;

    .line 467
    .line 468
    iget v3, v3, LF/P;->b:I

    .line 469
    .line 470
    sub-int/2addr v2, v3

    .line 471
    const/4 v3, 0x0

    .line 472
    :goto_7
    if-ge v3, v2, :cond_c

    .line 473
    .line 474
    iget-object v4, v0, Lm1/t;->g:LF/H;

    .line 475
    .line 476
    iget v5, v4, LF/P;->b:I

    .line 477
    .line 478
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v5

    .line 482
    invoke-static {v5}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 483
    .line 484
    .line 485
    move-result-object v5

    .line 486
    invoke-virtual {v4, v5}, LF/H;->g(Ljava/lang/Object;)V

    .line 487
    .line 488
    .line 489
    iget-object v4, v0, Lm1/t;->h:LM0/q;

    .line 490
    .line 491
    new-instance v5, Ljava/lang/StringBuilder;

    .line 492
    .line 493
    const-string v6, "display cutout rect "

    .line 494
    .line 495
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    iget-object v6, v0, Lm1/t;->g:LF/H;

    .line 499
    .line 500
    iget v6, v6, LF/P;->b:I

    .line 501
    .line 502
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v5

    .line 509
    new-instance v6, Lm1/B0;

    .line 510
    .line 511
    invoke-direct {v6, v5}, Lm1/B0;-><init>(Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v4, v6}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 515
    .line 516
    .line 517
    add-int/lit8 v3, v3, 0x1

    .line 518
    .line 519
    move/from16 v14, v21

    .line 520
    .line 521
    goto :goto_7

    .line 522
    :cond_c
    :goto_8
    move-object v2, v1

    .line 523
    check-cast v2, Ljava/util/Collection;

    .line 524
    .line 525
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 526
    .line 527
    .line 528
    move-result v3

    .line 529
    const/4 v4, 0x0

    .line 530
    :goto_9
    if-ge v4, v3, :cond_e

    .line 531
    .line 532
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v5

    .line 536
    check-cast v5, Landroid/graphics/Rect;

    .line 537
    .line 538
    iget-object v6, v0, Lm1/t;->g:LF/H;

    .line 539
    .line 540
    invoke-virtual {v6, v4}, LF/P;->b(I)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v6

    .line 544
    check-cast v6, Lz0/t0;

    .line 545
    .line 546
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v7

    .line 550
    invoke-static {v7, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    move-result v7

    .line 554
    if-nez v7, :cond_d

    .line 555
    .line 556
    invoke-interface {v6, v5}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 557
    .line 558
    .line 559
    move/from16 v14, v21

    .line 560
    .line 561
    :cond_d
    add-int/lit8 v4, v4, 0x1

    .line 562
    .line 563
    goto :goto_9

    .line 564
    :cond_e
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 565
    .line 566
    .line 567
    move-result v1

    .line 568
    if-nez v1, :cond_f

    .line 569
    .line 570
    move/from16 v15, v21

    .line 571
    .line 572
    :cond_f
    :goto_a
    if-nez v15, :cond_10

    .line 573
    .line 574
    iget-object v1, v0, Lm1/t;->f:Lz0/A0;

    .line 575
    .line 576
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 577
    .line 578
    .line 579
    move-result v1

    .line 580
    if-eqz v1, :cond_12

    .line 581
    .line 582
    :cond_10
    if-eqz v14, :cond_12

    .line 583
    .line 584
    iget-object v0, v0, Lm1/t;->f:Lz0/A0;

    .line 585
    .line 586
    invoke-virtual {v0}, Lz0/q1;->p()I

    .line 587
    .line 588
    .line 589
    move-result v1

    .line 590
    add-int/lit8 v1, v1, 0x1

    .line 591
    .line 592
    invoke-virtual {v0, v1}, Lz0/q1;->f(I)V

    .line 593
    .line 594
    .line 595
    sget-object v1, LM0/n;->c:Ljava/lang/Object;

    .line 596
    .line 597
    monitor-enter v1

    .line 598
    :try_start_0
    sget-object v0, LM0/n;->j:LM0/a;

    .line 599
    .line 600
    iget-object v0, v0, LM0/b;->h:LF/L;

    .line 601
    .line 602
    if-eqz v0, :cond_11

    .line 603
    .line 604
    invoke-virtual {v0}, LF/X;->c()Z

    .line 605
    .line 606
    .line 607
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 608
    move/from16 v2, v21

    .line 609
    .line 610
    if-ne v0, v2, :cond_11

    .line 611
    .line 612
    move v6, v2

    .line 613
    goto :goto_b

    .line 614
    :cond_11
    const/4 v6, 0x0

    .line 615
    goto :goto_b

    .line 616
    :catchall_0
    move-exception v0

    .line 617
    goto :goto_c

    .line 618
    :goto_b
    monitor-exit v1

    .line 619
    if-eqz v6, :cond_12

    .line 620
    .line 621
    invoke-static {}, LM0/n;->a()V

    .line 622
    .line 623
    .line 624
    return-void

    .line 625
    :goto_c
    monitor-exit v1

    .line 626
    throw v0

    .line 627
    :cond_12
    return-void
.end method

.method public final f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lm1/t;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput-object p2, p0, Lm1/t;->d:Lx2/V;

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x1e

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-object p2

    .line 17
    :cond_0
    iget p1, p0, Lm1/t;->c:I

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, p2}, Lm1/t;->e(Lx2/V;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-object p2
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/view/View;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/view/View;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move-object p1, v0

    .line 17
    :goto_1
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 18
    .line 19
    invoke-static {p1, p0}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1, p0}, Lx2/E;->m(Landroid/view/View;Lx2/U$b;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Landroid/view/View;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Landroid/view/View;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p0, v1

    .line 14
    :goto_0
    if-nez p0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move-object p1, p0

    .line 18
    :goto_1
    sget-object p0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 19
    .line 20
    invoke-static {p1, v1}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/view/View;->setWindowInsetsAnimationCallback(Landroid/view/WindowInsetsAnimation$Callback;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final run()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lm1/t;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lm1/t;->c:I

    .line 7
    .line 8
    iput-boolean v0, p0, Lm1/t;->b:Z

    .line 9
    .line 10
    iget-object v0, p0, Lm1/t;->d:Lx2/V;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lm1/t;->e(Lx2/V;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lm1/t;->d:Lx2/V;

    .line 19
    .line 20
    :cond_0
    return-void
.end method
