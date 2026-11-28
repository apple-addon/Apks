.class public final LK/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK/X0;


# instance fields
.field public final a:LO1/c;

.field public b:J

.field public final c:LK/g0;

.field public final d:Lz0/C0;

.field public final e:Z

.field public f:Z

.field public g:J

.field public h:J

.field public final i:Lo1/m;


# direct methods
.method public constructor <init>(Landroid/content/Context;LO1/c;JLS/T0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LK/k;->a:LO1/c;

    .line 5
    .line 6
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    iput-wide v0, p0, LK/k;->b:J

    .line 12
    .line 13
    new-instance p2, LK/g0;

    .line 14
    .line 15
    invoke-static {p3, p4}, LF3/m;->L(J)I

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    invoke-direct {p2, p1, p3}, LK/g0;-><init>(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, LK/k;->c:LK/g0;

    .line 23
    .line 24
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    sget-object p3, Lz0/v0;->a:Lz0/v0;

    .line 27
    .line 28
    new-instance p4, Lz0/C0;

    .line 29
    .line 30
    invoke-direct {p4, p1, p3}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 31
    .line 32
    .line 33
    iput-object p4, p0, LK/k;->d:Lz0/C0;

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, LK/k;->e:Z

    .line 37
    .line 38
    const-wide/16 p3, 0x0

    .line 39
    .line 40
    iput-wide p3, p0, LK/k;->g:J

    .line 41
    .line 42
    const-wide/16 p3, -0x1

    .line 43
    .line 44
    iput-wide p3, p0, LK/k;->h:J

    .line 45
    .line 46
    new-instance p1, LK/j;

    .line 47
    .line 48
    invoke-direct {p1, p0}, LK/j;-><init>(LK/k;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Li1/M;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Li1/T;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 56
    .line 57
    const/16 p4, 0x1f

    .line 58
    .line 59
    if-lt p3, p4, :cond_0

    .line 60
    .line 61
    new-instance p3, LK/u1;

    .line 62
    .line 63
    invoke-direct {p3, p1, p0, p2}, LK/u1;-><init>(Li1/T;LK/k;LK/g0;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    new-instance p3, LK/p0;

    .line 68
    .line 69
    invoke-direct {p3, p1, p0, p2, p5}, LK/p0;-><init>(Li1/T;LK/k;LK/g0;LS/T0;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    iput-object p3, p0, LK/k;->i:Lo1/m;

    .line 73
    .line 74
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, LK/k;->c:LK/g0;

    .line 2
    .line 3
    iget-object v1, v0, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    xor-int/2addr v1, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v1, v3

    .line 19
    :goto_0
    iget-object v4, v0, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 20
    .line 21
    if-eqz v4, :cond_3

    .line 22
    .line 23
    invoke-virtual {v4}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_2

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v1, v3

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    :goto_1
    move v1, v2

    .line 38
    :cond_3
    :goto_2
    iget-object v4, v0, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 39
    .line 40
    if-eqz v4, :cond_6

    .line 41
    .line 42
    invoke-virtual {v4}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_5

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    move v1, v3

    .line 55
    goto :goto_4

    .line 56
    :cond_5
    :goto_3
    move v1, v2

    .line 57
    :cond_6
    :goto_4
    iget-object v0, v0, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 58
    .line 59
    if-eqz v0, :cond_9

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_8

    .line 69
    .line 70
    if-eqz v1, :cond_7

    .line 71
    .line 72
    goto :goto_5

    .line 73
    :cond_7
    move v2, v3

    .line 74
    :cond_8
    :goto_5
    move v1, v2

    .line 75
    :cond_9
    if-eqz v1, :cond_a

    .line 76
    .line 77
    invoke-virtual {p0}, LK/k;->c()V

    .line 78
    .line 79
    .line 80
    :cond_a
    return-void
.end method

.method public final b()J
    .locals 8

    .line 1
    iget-wide v0, p0, LK/k;->b:J

    .line 2
    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    and-long/2addr v2, v0

    .line 9
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v2, v2, v4

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-wide v0, p0, LK/k;->g:J

    .line 20
    .line 21
    invoke-static {v0, v1}, LJ2/a;->g(J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    :goto_0
    const/16 v2, 0x20

    .line 26
    .line 27
    shr-long v3, v0, v2

    .line 28
    .line 29
    long-to-int v3, v3

    .line 30
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    iget-wide v4, p0, LK/k;->g:J

    .line 35
    .line 36
    shr-long/2addr v4, v2

    .line 37
    long-to-int v4, v4

    .line 38
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    div-float/2addr v3, v4

    .line 43
    const-wide v4, 0xffffffffL

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    and-long/2addr v0, v4

    .line 49
    long-to-int v0, v0

    .line 50
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iget-wide v6, p0, LK/k;->g:J

    .line 55
    .line 56
    and-long/2addr v6, v4

    .line 57
    long-to-int p0, v6

    .line 58
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    div-float/2addr v0, p0

    .line 63
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    int-to-long v6, p0

    .line 68
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    int-to-long v0, p0

    .line 73
    shl-long v2, v6, v2

    .line 74
    .line 75
    and-long/2addr v0, v4

    .line 76
    or-long/2addr v0, v2

    .line 77
    return-wide v0
.end method

.method public final c()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LK/k;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LK/k;->d:Lz0/C0;

    .line 6
    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final d(J)F
    .locals 8

    .line 1
    invoke-virtual {p0}, LK/k;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-wide v1, 0xffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    and-long/2addr p1, v1

    .line 19
    long-to-int p1, p1

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iget-wide v3, p0, LK/k;->g:J

    .line 25
    .line 26
    and-long/2addr v3, v1

    .line 27
    long-to-int v3, v3

    .line 28
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    div-float/2addr p2, v3

    .line 33
    iget-object v3, p0, LK/k;->c:LK/g0;

    .line 34
    .line 35
    invoke-virtual {v3}, LK/g0;->b()Landroid/widget/EdgeEffect;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    neg-float p2, p2

    .line 40
    const/4 v4, 0x1

    .line 41
    int-to-float v4, v4

    .line 42
    sub-float/2addr v4, v0

    .line 43
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 44
    .line 45
    const/16 v5, 0x1f

    .line 46
    .line 47
    if-lt v0, v5, :cond_0

    .line 48
    .line 49
    invoke-static {v3, p2, v4}, LK/u;->c(Landroid/widget/EdgeEffect;FF)F

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-virtual {v3, p2, v4}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 55
    .line 56
    .line 57
    :goto_0
    neg-float p2, p2

    .line 58
    iget-wide v6, p0, LK/k;->g:J

    .line 59
    .line 60
    and-long/2addr v1, v6

    .line 61
    long-to-int p0, v1

    .line 62
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    mul-float/2addr p0, p2

    .line 67
    const/4 p2, 0x0

    .line 68
    if-lt v0, v5, :cond_1

    .line 69
    .line 70
    invoke-static {v3}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    move v0, p2

    .line 76
    :goto_1
    cmpg-float p2, v0, p2

    .line 77
    .line 78
    if-nez p2, :cond_2

    .line 79
    .line 80
    return p0

    .line 81
    :cond_2
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    return p0
.end method

.method public final e(J)F
    .locals 7

    .line 1
    invoke-virtual {p0}, LK/k;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    and-long/2addr v0, v2

    .line 11
    long-to-int v0, v0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/16 v1, 0x20

    .line 17
    .line 18
    shr-long/2addr p1, v1

    .line 19
    long-to-int p1, p1

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iget-wide v2, p0, LK/k;->g:J

    .line 25
    .line 26
    shr-long/2addr v2, v1

    .line 27
    long-to-int v2, v2

    .line 28
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    div-float/2addr p2, v2

    .line 33
    iget-object v2, p0, LK/k;->c:LK/g0;

    .line 34
    .line 35
    invoke-virtual {v2}, LK/g0;->c()Landroid/widget/EdgeEffect;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const/4 v3, 0x1

    .line 40
    int-to-float v3, v3

    .line 41
    sub-float/2addr v3, v0

    .line 42
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 43
    .line 44
    const/16 v4, 0x1f

    .line 45
    .line 46
    if-lt v0, v4, :cond_0

    .line 47
    .line 48
    invoke-static {v2, p2, v3}, LK/u;->c(Landroid/widget/EdgeEffect;FF)F

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-virtual {v2, p2, v3}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 54
    .line 55
    .line 56
    :goto_0
    iget-wide v5, p0, LK/k;->g:J

    .line 57
    .line 58
    shr-long/2addr v5, v1

    .line 59
    long-to-int p0, v5

    .line 60
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    mul-float/2addr p0, p2

    .line 65
    const/4 p2, 0x0

    .line 66
    if-lt v0, v4, :cond_1

    .line 67
    .line 68
    invoke-static {v2}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move v0, p2

    .line 74
    :goto_1
    cmpg-float p2, v0, p2

    .line 75
    .line 76
    if-nez p2, :cond_2

    .line 77
    .line 78
    return p0

    .line 79
    :cond_2
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    return p0
.end method

.method public final f(J)F
    .locals 7

    .line 1
    invoke-virtual {p0}, LK/k;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    and-long/2addr v0, v2

    .line 11
    long-to-int v0, v0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/16 v1, 0x20

    .line 17
    .line 18
    shr-long/2addr p1, v1

    .line 19
    long-to-int p1, p1

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iget-wide v2, p0, LK/k;->g:J

    .line 25
    .line 26
    shr-long/2addr v2, v1

    .line 27
    long-to-int v2, v2

    .line 28
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    div-float/2addr p2, v2

    .line 33
    iget-object v2, p0, LK/k;->c:LK/g0;

    .line 34
    .line 35
    invoke-virtual {v2}, LK/g0;->d()Landroid/widget/EdgeEffect;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    neg-float p2, p2

    .line 40
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 41
    .line 42
    const/16 v4, 0x1f

    .line 43
    .line 44
    if-lt v3, v4, :cond_0

    .line 45
    .line 46
    invoke-static {v2, p2, v0}, LK/u;->c(Landroid/widget/EdgeEffect;FF)F

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {v2, p2, v0}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 52
    .line 53
    .line 54
    :goto_0
    neg-float p2, p2

    .line 55
    iget-wide v5, p0, LK/k;->g:J

    .line 56
    .line 57
    shr-long v0, v5, v1

    .line 58
    .line 59
    long-to-int p0, v0

    .line 60
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    mul-float/2addr p0, p2

    .line 65
    const/4 p2, 0x0

    .line 66
    if-lt v3, v4, :cond_1

    .line 67
    .line 68
    invoke-static {v2}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move v0, p2

    .line 74
    :goto_1
    cmpg-float p2, v0, p2

    .line 75
    .line 76
    if-nez p2, :cond_2

    .line 77
    .line 78
    return p0

    .line 79
    :cond_2
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    return p0
.end method

.method public final g()Lo1/j;
    .locals 0

    .line 1
    iget-object p0, p0, LK/k;->i:Lo1/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(JILO/g1;)J
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    iget-wide v5, v0, LK/k;->g:J

    .line 10
    .line 11
    invoke-static {v5, v6}, LU0/f;->e(J)Z

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    if-eqz v5, :cond_0

    .line 16
    .line 17
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v0, v4, LO/g1;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, LO/m1;

    .line 23
    .line 24
    iget-object v3, v0, LO/m1;->k:LO/O0;

    .line 25
    .line 26
    iget v4, v0, LO/m1;->j:I

    .line 27
    .line 28
    invoke-virtual {v0, v3, v1, v2, v4}, LO/m1;->c(LO/O0;JI)J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    new-instance v2, LU0/c;

    .line 33
    .line 34
    invoke-direct {v2, v0, v1}, LU0/c;-><init>(J)V

    .line 35
    .line 36
    .line 37
    iget-wide v0, v2, LU0/c;->a:J

    .line 38
    .line 39
    return-wide v0

    .line 40
    :cond_0
    iget-boolean v5, v0, LK/k;->f:Z

    .line 41
    .line 42
    const-wide/16 v6, 0x0

    .line 43
    .line 44
    const/4 v8, 0x1

    .line 45
    iget-object v9, v0, LK/k;->c:LK/g0;

    .line 46
    .line 47
    if-nez v5, :cond_5

    .line 48
    .line 49
    iget-object v5, v9, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 50
    .line 51
    invoke-static {v5}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_1

    .line 56
    .line 57
    invoke-virtual {v0, v6, v7}, LK/k;->e(J)F

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-object v5, v9, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 61
    .line 62
    invoke-static {v5}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0, v6, v7}, LK/k;->f(J)F

    .line 69
    .line 70
    .line 71
    :cond_2
    iget-object v5, v9, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 72
    .line 73
    invoke-static {v5}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_3

    .line 78
    .line 79
    invoke-virtual {v0, v6, v7}, LK/k;->k(J)F

    .line 80
    .line 81
    .line 82
    :cond_3
    iget-object v5, v9, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 83
    .line 84
    invoke-static {v5}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_4

    .line 89
    .line 90
    invoke-virtual {v0, v6, v7}, LK/k;->d(J)F

    .line 91
    .line 92
    .line 93
    :cond_4
    iput-boolean v8, v0, LK/k;->f:Z

    .line 94
    .line 95
    :cond_5
    sget v5, LK/t;->a:I

    .line 96
    .line 97
    const/4 v5, 0x2

    .line 98
    if-ne v3, v5, :cond_6

    .line 99
    .line 100
    const/high16 v5, 0x40800000    # 4.0f

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_6
    const/high16 v5, 0x3f800000    # 1.0f

    .line 104
    .line 105
    :goto_0
    invoke-static {v1, v2, v5}, LU0/c;->g(JF)J

    .line 106
    .line 107
    .line 108
    move-result-wide v10

    .line 109
    const-wide v12, 0xffffffffL

    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    and-long v14, v1, v12

    .line 115
    .line 116
    long-to-int v14, v14

    .line 117
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 118
    .line 119
    .line 120
    move-result v15

    .line 121
    const/16 v16, 0x0

    .line 122
    .line 123
    cmpg-float v15, v15, v16

    .line 124
    .line 125
    if-nez v15, :cond_8

    .line 126
    .line 127
    move-wide/from16 v17, v12

    .line 128
    .line 129
    :cond_7
    move/from16 v12, v16

    .line 130
    .line 131
    goto/16 :goto_1

    .line 132
    .line 133
    :cond_8
    iget-object v15, v9, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 134
    .line 135
    invoke-static {v15}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 136
    .line 137
    .line 138
    move-result v15

    .line 139
    if-eqz v15, :cond_b

    .line 140
    .line 141
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 142
    .line 143
    .line 144
    move-result v15

    .line 145
    cmpg-float v15, v15, v16

    .line 146
    .line 147
    if-gez v15, :cond_b

    .line 148
    .line 149
    invoke-virtual {v0, v10, v11}, LK/k;->k(J)F

    .line 150
    .line 151
    .line 152
    move-result v15

    .line 153
    move-wide/from16 v17, v12

    .line 154
    .line 155
    iget-object v12, v9, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 156
    .line 157
    invoke-static {v12}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 158
    .line 159
    .line 160
    move-result v12

    .line 161
    if-nez v12, :cond_9

    .line 162
    .line 163
    invoke-virtual {v9}, LK/g0;->e()Landroid/widget/EdgeEffect;

    .line 164
    .line 165
    .line 166
    move-result-object v12

    .line 167
    invoke-virtual {v12}, Landroid/widget/EdgeEffect;->finish()V

    .line 168
    .line 169
    .line 170
    :cond_9
    and-long v12, v10, v17

    .line 171
    .line 172
    long-to-int v12, v12

    .line 173
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 174
    .line 175
    .line 176
    move-result v12

    .line 177
    cmpg-float v12, v15, v12

    .line 178
    .line 179
    if-nez v12, :cond_a

    .line 180
    .line 181
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 182
    .line 183
    .line 184
    move-result v12

    .line 185
    goto :goto_1

    .line 186
    :cond_a
    div-float v12, v15, v5

    .line 187
    .line 188
    goto :goto_1

    .line 189
    :cond_b
    move-wide/from16 v17, v12

    .line 190
    .line 191
    iget-object v12, v9, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 192
    .line 193
    invoke-static {v12}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 194
    .line 195
    .line 196
    move-result v12

    .line 197
    if-eqz v12, :cond_7

    .line 198
    .line 199
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 200
    .line 201
    .line 202
    move-result v12

    .line 203
    cmpl-float v12, v12, v16

    .line 204
    .line 205
    if-lez v12, :cond_7

    .line 206
    .line 207
    invoke-virtual {v0, v10, v11}, LK/k;->d(J)F

    .line 208
    .line 209
    .line 210
    move-result v12

    .line 211
    iget-object v13, v9, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 212
    .line 213
    invoke-static {v13}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 214
    .line 215
    .line 216
    move-result v13

    .line 217
    if-nez v13, :cond_c

    .line 218
    .line 219
    invoke-virtual {v9}, LK/g0;->b()Landroid/widget/EdgeEffect;

    .line 220
    .line 221
    .line 222
    move-result-object v13

    .line 223
    invoke-virtual {v13}, Landroid/widget/EdgeEffect;->finish()V

    .line 224
    .line 225
    .line 226
    :cond_c
    and-long v6, v10, v17

    .line 227
    .line 228
    long-to-int v6, v6

    .line 229
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 230
    .line 231
    .line 232
    move-result v6

    .line 233
    cmpg-float v6, v12, v6

    .line 234
    .line 235
    if-nez v6, :cond_d

    .line 236
    .line 237
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 238
    .line 239
    .line 240
    move-result v12

    .line 241
    goto :goto_1

    .line 242
    :cond_d
    div-float/2addr v12, v5

    .line 243
    :goto_1
    const/16 v13, 0x20

    .line 244
    .line 245
    shr-long v6, v1, v13

    .line 246
    .line 247
    long-to-int v6, v6

    .line 248
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 249
    .line 250
    .line 251
    move-result v7

    .line 252
    cmpg-float v7, v7, v16

    .line 253
    .line 254
    if-nez v7, :cond_f

    .line 255
    .line 256
    :cond_e
    move/from16 v5, v16

    .line 257
    .line 258
    goto :goto_2

    .line 259
    :cond_f
    iget-object v7, v9, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 260
    .line 261
    invoke-static {v7}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 262
    .line 263
    .line 264
    move-result v7

    .line 265
    if-eqz v7, :cond_12

    .line 266
    .line 267
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 268
    .line 269
    .line 270
    move-result v7

    .line 271
    cmpg-float v7, v7, v16

    .line 272
    .line 273
    if-gez v7, :cond_12

    .line 274
    .line 275
    invoke-virtual {v0, v10, v11}, LK/k;->e(J)F

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    iget-object v15, v9, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 280
    .line 281
    invoke-static {v15}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 282
    .line 283
    .line 284
    move-result v15

    .line 285
    if-nez v15, :cond_10

    .line 286
    .line 287
    invoke-virtual {v9}, LK/g0;->c()Landroid/widget/EdgeEffect;

    .line 288
    .line 289
    .line 290
    move-result-object v15

    .line 291
    invoke-virtual {v15}, Landroid/widget/EdgeEffect;->finish()V

    .line 292
    .line 293
    .line 294
    :cond_10
    shr-long/2addr v10, v13

    .line 295
    long-to-int v10, v10

    .line 296
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 297
    .line 298
    .line 299
    move-result v10

    .line 300
    cmpg-float v10, v7, v10

    .line 301
    .line 302
    if-nez v10, :cond_11

    .line 303
    .line 304
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 305
    .line 306
    .line 307
    move-result v5

    .line 308
    goto :goto_2

    .line 309
    :cond_11
    div-float v5, v7, v5

    .line 310
    .line 311
    goto :goto_2

    .line 312
    :cond_12
    iget-object v7, v9, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 313
    .line 314
    invoke-static {v7}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 315
    .line 316
    .line 317
    move-result v7

    .line 318
    if-eqz v7, :cond_e

    .line 319
    .line 320
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 321
    .line 322
    .line 323
    move-result v7

    .line 324
    cmpl-float v7, v7, v16

    .line 325
    .line 326
    if-lez v7, :cond_e

    .line 327
    .line 328
    invoke-virtual {v0, v10, v11}, LK/k;->f(J)F

    .line 329
    .line 330
    .line 331
    move-result v7

    .line 332
    iget-object v15, v9, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 333
    .line 334
    invoke-static {v15}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 335
    .line 336
    .line 337
    move-result v15

    .line 338
    if-nez v15, :cond_13

    .line 339
    .line 340
    invoke-virtual {v9}, LK/g0;->d()Landroid/widget/EdgeEffect;

    .line 341
    .line 342
    .line 343
    move-result-object v15

    .line 344
    invoke-virtual {v15}, Landroid/widget/EdgeEffect;->finish()V

    .line 345
    .line 346
    .line 347
    :cond_13
    shr-long/2addr v10, v13

    .line 348
    long-to-int v10, v10

    .line 349
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 350
    .line 351
    .line 352
    move-result v10

    .line 353
    cmpg-float v10, v7, v10

    .line 354
    .line 355
    if-nez v10, :cond_11

    .line 356
    .line 357
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    :goto_2
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    int-to-long v10, v5

    .line 366
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 367
    .line 368
    .line 369
    move-result v5

    .line 370
    move v12, v13

    .line 371
    move v7, v14

    .line 372
    int-to-long v13, v5

    .line 373
    shl-long/2addr v10, v12

    .line 374
    and-long v13, v13, v17

    .line 375
    .line 376
    or-long/2addr v10, v13

    .line 377
    const-wide/16 v13, 0x0

    .line 378
    .line 379
    invoke-static {v10, v11, v13, v14}, LU0/c;->b(JJ)Z

    .line 380
    .line 381
    .line 382
    move-result v5

    .line 383
    if-nez v5, :cond_14

    .line 384
    .line 385
    invoke-virtual {v0}, LK/k;->c()V

    .line 386
    .line 387
    .line 388
    :cond_14
    invoke-static {v1, v2, v10, v11}, LU0/c;->e(JJ)J

    .line 389
    .line 390
    .line 391
    move-result-wide v1

    .line 392
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 393
    .line 394
    .line 395
    iget-object v4, v4, LO/g1;->b:Ljava/lang/Object;

    .line 396
    .line 397
    check-cast v4, LO/m1;

    .line 398
    .line 399
    iget-object v5, v4, LO/m1;->k:LO/O0;

    .line 400
    .line 401
    iget v13, v4, LO/m1;->j:I

    .line 402
    .line 403
    invoke-virtual {v4, v5, v1, v2, v13}, LO/m1;->c(LO/O0;JI)J

    .line 404
    .line 405
    .line 406
    move-result-wide v4

    .line 407
    new-instance v13, LU0/c;

    .line 408
    .line 409
    invoke-direct {v13, v4, v5}, LU0/c;-><init>(J)V

    .line 410
    .line 411
    .line 412
    iget-wide v4, v13, LU0/c;->a:J

    .line 413
    .line 414
    invoke-static {v1, v2, v4, v5}, LU0/c;->e(JJ)J

    .line 415
    .line 416
    .line 417
    move-result-wide v13

    .line 418
    move v15, v12

    .line 419
    move-wide/from16 p1, v13

    .line 420
    .line 421
    shr-long v12, v1, v15

    .line 422
    .line 423
    long-to-int v12, v12

    .line 424
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 425
    .line 426
    .line 427
    move-result v12

    .line 428
    cmpg-float v12, v12, v16

    .line 429
    .line 430
    if-nez v12, :cond_15

    .line 431
    .line 432
    and-long v12, v1, v17

    .line 433
    .line 434
    long-to-int v12, v12

    .line 435
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 436
    .line 437
    .line 438
    move-result v12

    .line 439
    cmpg-float v12, v12, v16

    .line 440
    .line 441
    if-nez v12, :cond_15

    .line 442
    .line 443
    goto :goto_3

    .line 444
    :cond_15
    shr-long v12, v4, v15

    .line 445
    .line 446
    long-to-int v12, v12

    .line 447
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 448
    .line 449
    .line 450
    move-result v12

    .line 451
    cmpg-float v12, v12, v16

    .line 452
    .line 453
    if-nez v12, :cond_16

    .line 454
    .line 455
    and-long v12, v4, v17

    .line 456
    .line 457
    long-to-int v12, v12

    .line 458
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 459
    .line 460
    .line 461
    move-result v12

    .line 462
    cmpg-float v12, v12, v16

    .line 463
    .line 464
    if-nez v12, :cond_16

    .line 465
    .line 466
    goto :goto_3

    .line 467
    :cond_16
    iget-object v12, v9, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 468
    .line 469
    invoke-static {v12}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 470
    .line 471
    .line 472
    move-result v12

    .line 473
    if-nez v12, :cond_17

    .line 474
    .line 475
    iget-object v12, v9, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 476
    .line 477
    invoke-static {v12}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 478
    .line 479
    .line 480
    move-result v12

    .line 481
    if-nez v12, :cond_17

    .line 482
    .line 483
    iget-object v12, v9, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 484
    .line 485
    invoke-static {v12}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 486
    .line 487
    .line 488
    move-result v12

    .line 489
    if-nez v12, :cond_17

    .line 490
    .line 491
    iget-object v12, v9, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 492
    .line 493
    invoke-static {v12}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 494
    .line 495
    .line 496
    move-result v12

    .line 497
    if-eqz v12, :cond_18

    .line 498
    .line 499
    :cond_17
    invoke-virtual {v0}, LK/k;->a()V

    .line 500
    .line 501
    .line 502
    :cond_18
    :goto_3
    if-ne v3, v8, :cond_1e

    .line 503
    .line 504
    shr-long v13, p1, v15

    .line 505
    .line 506
    long-to-int v3, v13

    .line 507
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 508
    .line 509
    .line 510
    move-result v13

    .line 511
    const/high16 v14, 0x3f000000    # 0.5f

    .line 512
    .line 513
    cmpl-float v13, v13, v14

    .line 514
    .line 515
    const/high16 v15, -0x41000000    # -0.5f

    .line 516
    .line 517
    if-lez v13, :cond_19

    .line 518
    .line 519
    move-wide/from16 v12, p1

    .line 520
    .line 521
    invoke-virtual {v0, v12, v13}, LK/k;->e(J)F

    .line 522
    .line 523
    .line 524
    :goto_4
    move v3, v8

    .line 525
    move/from16 p1, v14

    .line 526
    .line 527
    move/from16 p2, v15

    .line 528
    .line 529
    goto :goto_5

    .line 530
    :cond_19
    move-wide/from16 v12, p1

    .line 531
    .line 532
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    cmpg-float v3, v3, v15

    .line 537
    .line 538
    if-gez v3, :cond_1a

    .line 539
    .line 540
    invoke-virtual {v0, v12, v13}, LK/k;->f(J)F

    .line 541
    .line 542
    .line 543
    goto :goto_4

    .line 544
    :cond_1a
    move/from16 p1, v14

    .line 545
    .line 546
    move/from16 p2, v15

    .line 547
    .line 548
    const/4 v3, 0x0

    .line 549
    :goto_5
    and-long v14, v12, v17

    .line 550
    .line 551
    long-to-int v14, v14

    .line 552
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 553
    .line 554
    .line 555
    move-result v15

    .line 556
    cmpl-float v15, v15, p1

    .line 557
    .line 558
    if-lez v15, :cond_1b

    .line 559
    .line 560
    invoke-virtual {v0, v12, v13}, LK/k;->k(J)F

    .line 561
    .line 562
    .line 563
    :goto_6
    move v12, v8

    .line 564
    goto :goto_7

    .line 565
    :cond_1b
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 566
    .line 567
    .line 568
    move-result v14

    .line 569
    cmpg-float v14, v14, p2

    .line 570
    .line 571
    if-gez v14, :cond_1c

    .line 572
    .line 573
    invoke-virtual {v0, v12, v13}, LK/k;->d(J)F

    .line 574
    .line 575
    .line 576
    goto :goto_6

    .line 577
    :cond_1c
    const/4 v12, 0x0

    .line 578
    :goto_7
    if-nez v3, :cond_1d

    .line 579
    .line 580
    if-eqz v12, :cond_1e

    .line 581
    .line 582
    :cond_1d
    move v3, v8

    .line 583
    :goto_8
    const-wide/16 v13, 0x0

    .line 584
    .line 585
    goto :goto_9

    .line 586
    :cond_1e
    const/4 v3, 0x0

    .line 587
    goto :goto_8

    .line 588
    :goto_9
    invoke-static {v1, v2, v13, v14}, LU0/c;->b(JJ)Z

    .line 589
    .line 590
    .line 591
    move-result v1

    .line 592
    if-nez v1, :cond_33

    .line 593
    .line 594
    iget-object v1, v9, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 595
    .line 596
    invoke-static {v1}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 597
    .line 598
    .line 599
    move-result v1

    .line 600
    if-eqz v1, :cond_21

    .line 601
    .line 602
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 603
    .line 604
    .line 605
    move-result v1

    .line 606
    cmpg-float v1, v1, v16

    .line 607
    .line 608
    if-gez v1, :cond_21

    .line 609
    .line 610
    invoke-virtual {v9}, LK/g0;->c()Landroid/widget/EdgeEffect;

    .line 611
    .line 612
    .line 613
    move-result-object v1

    .line 614
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 615
    .line 616
    .line 617
    move-result v2

    .line 618
    instance-of v12, v1, LK/o0;

    .line 619
    .line 620
    if-eqz v12, :cond_1f

    .line 621
    .line 622
    check-cast v1, LK/o0;

    .line 623
    .line 624
    iget v12, v1, LK/o0;->b:F

    .line 625
    .line 626
    add-float/2addr v12, v2

    .line 627
    iput v12, v1, LK/o0;->b:F

    .line 628
    .line 629
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 630
    .line 631
    .line 632
    move-result v2

    .line 633
    iget v12, v1, LK/o0;->a:F

    .line 634
    .line 635
    cmpl-float v2, v2, v12

    .line 636
    .line 637
    if-lez v2, :cond_20

    .line 638
    .line 639
    invoke-virtual {v1}, LK/o0;->onRelease()V

    .line 640
    .line 641
    .line 642
    goto :goto_a

    .line 643
    :cond_1f
    invoke-virtual {v1}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 644
    .line 645
    .line 646
    :cond_20
    :goto_a
    iget-object v1, v9, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 647
    .line 648
    invoke-static {v1}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 649
    .line 650
    .line 651
    move-result v1

    .line 652
    goto :goto_b

    .line 653
    :cond_21
    const/4 v1, 0x0

    .line 654
    :goto_b
    iget-object v2, v9, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 655
    .line 656
    invoke-static {v2}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 657
    .line 658
    .line 659
    move-result v2

    .line 660
    if-eqz v2, :cond_26

    .line 661
    .line 662
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 663
    .line 664
    .line 665
    move-result v2

    .line 666
    cmpl-float v2, v2, v16

    .line 667
    .line 668
    if-lez v2, :cond_26

    .line 669
    .line 670
    invoke-virtual {v9}, LK/g0;->d()Landroid/widget/EdgeEffect;

    .line 671
    .line 672
    .line 673
    move-result-object v2

    .line 674
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 675
    .line 676
    .line 677
    move-result v6

    .line 678
    instance-of v12, v2, LK/o0;

    .line 679
    .line 680
    if-eqz v12, :cond_22

    .line 681
    .line 682
    check-cast v2, LK/o0;

    .line 683
    .line 684
    iget v12, v2, LK/o0;->b:F

    .line 685
    .line 686
    add-float/2addr v12, v6

    .line 687
    iput v12, v2, LK/o0;->b:F

    .line 688
    .line 689
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 690
    .line 691
    .line 692
    move-result v6

    .line 693
    iget v12, v2, LK/o0;->a:F

    .line 694
    .line 695
    cmpl-float v6, v6, v12

    .line 696
    .line 697
    if-lez v6, :cond_23

    .line 698
    .line 699
    invoke-virtual {v2}, LK/o0;->onRelease()V

    .line 700
    .line 701
    .line 702
    goto :goto_c

    .line 703
    :cond_22
    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 704
    .line 705
    .line 706
    :cond_23
    :goto_c
    if-nez v1, :cond_25

    .line 707
    .line 708
    iget-object v1, v9, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 709
    .line 710
    invoke-static {v1}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 711
    .line 712
    .line 713
    move-result v1

    .line 714
    if-eqz v1, :cond_24

    .line 715
    .line 716
    goto :goto_d

    .line 717
    :cond_24
    const/4 v1, 0x0

    .line 718
    goto :goto_e

    .line 719
    :cond_25
    :goto_d
    move v1, v8

    .line 720
    :cond_26
    :goto_e
    iget-object v2, v9, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 721
    .line 722
    invoke-static {v2}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 723
    .line 724
    .line 725
    move-result v2

    .line 726
    if-eqz v2, :cond_2b

    .line 727
    .line 728
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 729
    .line 730
    .line 731
    move-result v2

    .line 732
    cmpg-float v2, v2, v16

    .line 733
    .line 734
    if-gez v2, :cond_2b

    .line 735
    .line 736
    invoke-virtual {v9}, LK/g0;->e()Landroid/widget/EdgeEffect;

    .line 737
    .line 738
    .line 739
    move-result-object v2

    .line 740
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 741
    .line 742
    .line 743
    move-result v6

    .line 744
    instance-of v12, v2, LK/o0;

    .line 745
    .line 746
    if-eqz v12, :cond_27

    .line 747
    .line 748
    check-cast v2, LK/o0;

    .line 749
    .line 750
    iget v12, v2, LK/o0;->b:F

    .line 751
    .line 752
    add-float/2addr v12, v6

    .line 753
    iput v12, v2, LK/o0;->b:F

    .line 754
    .line 755
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 756
    .line 757
    .line 758
    move-result v6

    .line 759
    iget v12, v2, LK/o0;->a:F

    .line 760
    .line 761
    cmpl-float v6, v6, v12

    .line 762
    .line 763
    if-lez v6, :cond_28

    .line 764
    .line 765
    invoke-virtual {v2}, LK/o0;->onRelease()V

    .line 766
    .line 767
    .line 768
    goto :goto_f

    .line 769
    :cond_27
    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 770
    .line 771
    .line 772
    :cond_28
    :goto_f
    if-nez v1, :cond_2a

    .line 773
    .line 774
    iget-object v1, v9, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 775
    .line 776
    invoke-static {v1}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 777
    .line 778
    .line 779
    move-result v1

    .line 780
    if-eqz v1, :cond_29

    .line 781
    .line 782
    goto :goto_10

    .line 783
    :cond_29
    const/4 v1, 0x0

    .line 784
    goto :goto_11

    .line 785
    :cond_2a
    :goto_10
    move v1, v8

    .line 786
    :cond_2b
    :goto_11
    iget-object v2, v9, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 787
    .line 788
    invoke-static {v2}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 789
    .line 790
    .line 791
    move-result v2

    .line 792
    if-eqz v2, :cond_30

    .line 793
    .line 794
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 795
    .line 796
    .line 797
    move-result v2

    .line 798
    cmpl-float v2, v2, v16

    .line 799
    .line 800
    if-lez v2, :cond_30

    .line 801
    .line 802
    invoke-virtual {v9}, LK/g0;->b()Landroid/widget/EdgeEffect;

    .line 803
    .line 804
    .line 805
    move-result-object v2

    .line 806
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 807
    .line 808
    .line 809
    move-result v6

    .line 810
    instance-of v7, v2, LK/o0;

    .line 811
    .line 812
    if-eqz v7, :cond_2c

    .line 813
    .line 814
    check-cast v2, LK/o0;

    .line 815
    .line 816
    iget v7, v2, LK/o0;->b:F

    .line 817
    .line 818
    add-float/2addr v7, v6

    .line 819
    iput v7, v2, LK/o0;->b:F

    .line 820
    .line 821
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 822
    .line 823
    .line 824
    move-result v6

    .line 825
    iget v7, v2, LK/o0;->a:F

    .line 826
    .line 827
    cmpl-float v6, v6, v7

    .line 828
    .line 829
    if-lez v6, :cond_2d

    .line 830
    .line 831
    invoke-virtual {v2}, LK/o0;->onRelease()V

    .line 832
    .line 833
    .line 834
    goto :goto_12

    .line 835
    :cond_2c
    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 836
    .line 837
    .line 838
    :cond_2d
    :goto_12
    if-nez v1, :cond_2f

    .line 839
    .line 840
    iget-object v1, v9, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 841
    .line 842
    invoke-static {v1}, LK/g0;->f(Landroid/widget/EdgeEffect;)Z

    .line 843
    .line 844
    .line 845
    move-result v1

    .line 846
    if-eqz v1, :cond_2e

    .line 847
    .line 848
    goto :goto_13

    .line 849
    :cond_2e
    const/4 v1, 0x0

    .line 850
    goto :goto_14

    .line 851
    :cond_2f
    :goto_13
    move v1, v8

    .line 852
    :cond_30
    :goto_14
    if-nez v1, :cond_32

    .line 853
    .line 854
    if-eqz v3, :cond_31

    .line 855
    .line 856
    goto :goto_15

    .line 857
    :cond_31
    const/4 v8, 0x0

    .line 858
    :cond_32
    :goto_15
    move v3, v8

    .line 859
    :cond_33
    if-eqz v3, :cond_34

    .line 860
    .line 861
    invoke-virtual {v0}, LK/k;->c()V

    .line 862
    .line 863
    .line 864
    :cond_34
    invoke-static {v10, v11, v4, v5}, LU0/c;->f(JJ)J

    .line 865
    .line 866
    .line 867
    move-result-wide v0

    .line 868
    return-wide v0
.end method

.method public final i()Z
    .locals 4

    .line 1
    iget-object p0, p0, LK/k;->c:LK/g0;

    .line 2
    .line 3
    iget-object v0, p0, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 4
    .line 5
    const/16 v1, 0x1f

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    if-lt v3, v1, :cond_0

    .line 13
    .line 14
    invoke-static {v0}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v2

    .line 20
    :goto_0
    cmpg-float v0, v0, v2

    .line 21
    .line 22
    if-nez v0, :cond_7

    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 25
    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 29
    .line 30
    if-lt v3, v1, :cond_2

    .line 31
    .line 32
    invoke-static {v0}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    move v0, v2

    .line 38
    :goto_1
    cmpg-float v0, v0, v2

    .line 39
    .line 40
    if-nez v0, :cond_7

    .line 41
    .line 42
    :cond_3
    iget-object v0, p0, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 43
    .line 44
    if-eqz v0, :cond_5

    .line 45
    .line 46
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    .line 48
    if-lt v3, v1, :cond_4

    .line 49
    .line 50
    invoke-static {v0}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    goto :goto_2

    .line 55
    :cond_4
    move v0, v2

    .line 56
    :goto_2
    cmpg-float v0, v0, v2

    .line 57
    .line 58
    if-nez v0, :cond_7

    .line 59
    .line 60
    :cond_5
    iget-object p0, p0, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 61
    .line 62
    if-eqz p0, :cond_8

    .line 63
    .line 64
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 65
    .line 66
    if-lt v0, v1, :cond_6

    .line 67
    .line 68
    invoke-static {p0}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    move p0, v2

    .line 74
    :goto_3
    cmpg-float p0, p0, v2

    .line 75
    .line 76
    if-nez p0, :cond_7

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_7
    const/4 p0, 0x1

    .line 80
    return p0

    .line 81
    :cond_8
    :goto_4
    const/4 p0, 0x0

    .line 82
    return p0
.end method

.method public final j(JLO/k1;Lgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    instance-of v5, v4, LK/i;

    .line 10
    .line 11
    if-eqz v5, :cond_0

    .line 12
    .line 13
    move-object v5, v4

    .line 14
    check-cast v5, LK/i;

    .line 15
    .line 16
    iget v6, v5, LK/i;->d:I

    .line 17
    .line 18
    const/high16 v7, -0x80000000

    .line 19
    .line 20
    and-int v8, v6, v7

    .line 21
    .line 22
    if-eqz v8, :cond_0

    .line 23
    .line 24
    sub-int/2addr v6, v7

    .line 25
    iput v6, v5, LK/i;->d:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v5, LK/i;

    .line 29
    .line 30
    invoke-direct {v5, v0, v4}, LK/i;-><init>(LK/k;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v4, v5, LK/i;->b:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v7, v5, LK/i;->d:I

    .line 38
    .line 39
    const/4 v8, 0x2

    .line 40
    const/4 v9, 0x1

    .line 41
    const/4 v10, 0x0

    .line 42
    iget-object v11, v0, LK/k;->c:LK/g0;

    .line 43
    .line 44
    if-eqz v7, :cond_3

    .line 45
    .line 46
    if-eq v7, v9, :cond_2

    .line 47
    .line 48
    if-ne v7, v8, :cond_1

    .line 49
    .line 50
    iget-wide v1, v5, LK/i;->a:J

    .line 51
    .line 52
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_6

    .line 56
    .line 57
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_2
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-wide v12, v0, LK/k;->g:J

    .line 73
    .line 74
    invoke-static {v12, v13}, LU0/f;->e(J)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_5

    .line 79
    .line 80
    iput v9, v5, LK/i;->d:I

    .line 81
    .line 82
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    new-instance v0, LO/k1;

    .line 86
    .line 87
    iget-object v3, v3, LO/k1;->d:LO/m1;

    .line 88
    .line 89
    invoke-direct {v0, v3, v5}, LO/k1;-><init>(LO/m1;Lkotlin/coroutines/Continuation;)V

    .line 90
    .line 91
    .line 92
    iput-wide v1, v0, LO/k1;->c:J

    .line 93
    .line 94
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    invoke-virtual {v0, v1}, LO/k1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    if-ne v0, v6, :cond_4

    .line 101
    .line 102
    goto/16 :goto_5

    .line 103
    .line 104
    :cond_4
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object v0

    .line 107
    :cond_5
    iget-object v4, v11, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 108
    .line 109
    invoke-static {v4}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    const/16 v7, 0x20

    .line 114
    .line 115
    iget-object v9, v0, LK/k;->a:LO1/c;

    .line 116
    .line 117
    if-eqz v4, :cond_6

    .line 118
    .line 119
    invoke-static {v1, v2}, LO1/s;->b(J)F

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    cmpg-float v4, v4, v10

    .line 124
    .line 125
    if-gez v4, :cond_6

    .line 126
    .line 127
    invoke-virtual {v11}, LK/g0;->c()Landroid/widget/EdgeEffect;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-static {v1, v2}, LO1/s;->b(J)F

    .line 132
    .line 133
    .line 134
    move-result v12

    .line 135
    iget-wide v13, v0, LK/k;->g:J

    .line 136
    .line 137
    shr-long/2addr v13, v7

    .line 138
    long-to-int v7, v13

    .line 139
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    invoke-static {v4, v12, v7, v9}, LK/e0;->a(Landroid/widget/EdgeEffect;FFLO1/c;)F

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    goto :goto_2

    .line 148
    :cond_6
    iget-object v4, v11, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 149
    .line 150
    invoke-static {v4}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-eqz v4, :cond_7

    .line 155
    .line 156
    invoke-static {v1, v2}, LO1/s;->b(J)F

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    cmpl-float v4, v4, v10

    .line 161
    .line 162
    if-lez v4, :cond_7

    .line 163
    .line 164
    invoke-virtual {v11}, LK/g0;->d()Landroid/widget/EdgeEffect;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-static {v1, v2}, LO1/s;->b(J)F

    .line 169
    .line 170
    .line 171
    move-result v12

    .line 172
    neg-float v12, v12

    .line 173
    iget-wide v13, v0, LK/k;->g:J

    .line 174
    .line 175
    shr-long/2addr v13, v7

    .line 176
    long-to-int v7, v13

    .line 177
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    invoke-static {v4, v12, v7, v9}, LK/e0;->a(Landroid/widget/EdgeEffect;FFLO1/c;)F

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    neg-float v4, v4

    .line 186
    goto :goto_2

    .line 187
    :cond_7
    move v4, v10

    .line 188
    :goto_2
    iget-object v7, v11, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 189
    .line 190
    invoke-static {v7}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 191
    .line 192
    .line 193
    move-result v7

    .line 194
    if-eqz v7, :cond_8

    .line 195
    .line 196
    invoke-static {v1, v2}, LO1/s;->c(J)F

    .line 197
    .line 198
    .line 199
    move-result v7

    .line 200
    cmpg-float v7, v7, v10

    .line 201
    .line 202
    if-gez v7, :cond_8

    .line 203
    .line 204
    invoke-virtual {v11}, LK/g0;->e()Landroid/widget/EdgeEffect;

    .line 205
    .line 206
    .line 207
    move-result-object v7

    .line 208
    invoke-static {v1, v2}, LO1/s;->c(J)F

    .line 209
    .line 210
    .line 211
    move-result v14

    .line 212
    const-wide v15, 0xffffffffL

    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    iget-wide v12, v0, LK/k;->g:J

    .line 218
    .line 219
    and-long/2addr v12, v15

    .line 220
    long-to-int v12, v12

    .line 221
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 222
    .line 223
    .line 224
    move-result v12

    .line 225
    invoke-static {v7, v14, v12, v9}, LK/e0;->a(Landroid/widget/EdgeEffect;FFLO1/c;)F

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    goto :goto_3

    .line 230
    :cond_8
    const-wide v15, 0xffffffffL

    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    iget-object v7, v11, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 236
    .line 237
    invoke-static {v7}, LK/g0;->g(Landroid/widget/EdgeEffect;)Z

    .line 238
    .line 239
    .line 240
    move-result v7

    .line 241
    if-eqz v7, :cond_9

    .line 242
    .line 243
    invoke-static {v1, v2}, LO1/s;->c(J)F

    .line 244
    .line 245
    .line 246
    move-result v7

    .line 247
    cmpl-float v7, v7, v10

    .line 248
    .line 249
    if-lez v7, :cond_9

    .line 250
    .line 251
    invoke-virtual {v11}, LK/g0;->b()Landroid/widget/EdgeEffect;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    invoke-static {v1, v2}, LO1/s;->c(J)F

    .line 256
    .line 257
    .line 258
    move-result v12

    .line 259
    neg-float v12, v12

    .line 260
    iget-wide v13, v0, LK/k;->g:J

    .line 261
    .line 262
    and-long/2addr v13, v15

    .line 263
    long-to-int v13, v13

    .line 264
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 265
    .line 266
    .line 267
    move-result v13

    .line 268
    invoke-static {v7, v12, v13, v9}, LK/e0;->a(Landroid/widget/EdgeEffect;FFLO1/c;)F

    .line 269
    .line 270
    .line 271
    move-result v7

    .line 272
    neg-float v7, v7

    .line 273
    goto :goto_3

    .line 274
    :cond_9
    move v7, v10

    .line 275
    :goto_3
    invoke-static {v4, v7}, LJi/e;->b(FF)J

    .line 276
    .line 277
    .line 278
    move-result-wide v12

    .line 279
    const-wide/16 v14, 0x0

    .line 280
    .line 281
    cmp-long v4, v12, v14

    .line 282
    .line 283
    if-nez v4, :cond_a

    .line 284
    .line 285
    goto :goto_4

    .line 286
    :cond_a
    invoke-virtual {v0}, LK/k;->c()V

    .line 287
    .line 288
    .line 289
    :goto_4
    invoke-static {v1, v2, v12, v13}, LO1/s;->d(JJ)J

    .line 290
    .line 291
    .line 292
    move-result-wide v1

    .line 293
    iput-wide v1, v5, LK/i;->a:J

    .line 294
    .line 295
    iput v8, v5, LK/i;->d:I

    .line 296
    .line 297
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    new-instance v4, LO/k1;

    .line 301
    .line 302
    iget-object v3, v3, LO/k1;->d:LO/m1;

    .line 303
    .line 304
    invoke-direct {v4, v3, v5}, LO/k1;-><init>(LO/m1;Lkotlin/coroutines/Continuation;)V

    .line 305
    .line 306
    .line 307
    iput-wide v1, v4, LO/k1;->c:J

    .line 308
    .line 309
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 310
    .line 311
    invoke-virtual {v4, v3}, LO/k1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    if-ne v4, v6, :cond_b

    .line 316
    .line 317
    :goto_5
    return-object v6

    .line 318
    :cond_b
    :goto_6
    check-cast v4, LO1/s;

    .line 319
    .line 320
    iget-wide v3, v4, LO1/s;->a:J

    .line 321
    .line 322
    invoke-static {v1, v2, v3, v4}, LO1/s;->d(JJ)J

    .line 323
    .line 324
    .line 325
    move-result-wide v1

    .line 326
    const/4 v3, 0x0

    .line 327
    iput-boolean v3, v0, LK/k;->f:Z

    .line 328
    .line 329
    invoke-static {v1, v2}, LO1/s;->b(J)F

    .line 330
    .line 331
    .line 332
    move-result v3

    .line 333
    cmpl-float v3, v3, v10

    .line 334
    .line 335
    const/16 v4, 0x1f

    .line 336
    .line 337
    if-lez v3, :cond_d

    .line 338
    .line 339
    invoke-virtual {v11}, LK/g0;->c()Landroid/widget/EdgeEffect;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    invoke-static {v1, v2}, LO1/s;->b(J)F

    .line 344
    .line 345
    .line 346
    move-result v5

    .line 347
    invoke-static {v5}, Lqi/a;->b(F)I

    .line 348
    .line 349
    .line 350
    move-result v5

    .line 351
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 352
    .line 353
    if-lt v6, v4, :cond_c

    .line 354
    .line 355
    invoke-virtual {v3, v5}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 356
    .line 357
    .line 358
    goto :goto_7

    .line 359
    :cond_c
    invoke-virtual {v3}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 360
    .line 361
    .line 362
    move-result v6

    .line 363
    if-eqz v6, :cond_f

    .line 364
    .line 365
    invoke-virtual {v3, v5}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 366
    .line 367
    .line 368
    goto :goto_7

    .line 369
    :cond_d
    invoke-static {v1, v2}, LO1/s;->b(J)F

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    cmpg-float v3, v3, v10

    .line 374
    .line 375
    if-gez v3, :cond_f

    .line 376
    .line 377
    invoke-virtual {v11}, LK/g0;->d()Landroid/widget/EdgeEffect;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    invoke-static {v1, v2}, LO1/s;->b(J)F

    .line 382
    .line 383
    .line 384
    move-result v5

    .line 385
    invoke-static {v5}, Lqi/a;->b(F)I

    .line 386
    .line 387
    .line 388
    move-result v5

    .line 389
    neg-int v5, v5

    .line 390
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 391
    .line 392
    if-lt v6, v4, :cond_e

    .line 393
    .line 394
    invoke-virtual {v3, v5}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 395
    .line 396
    .line 397
    goto :goto_7

    .line 398
    :cond_e
    invoke-virtual {v3}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 399
    .line 400
    .line 401
    move-result v6

    .line 402
    if-eqz v6, :cond_f

    .line 403
    .line 404
    invoke-virtual {v3, v5}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 405
    .line 406
    .line 407
    :cond_f
    :goto_7
    invoke-static {v1, v2}, LO1/s;->c(J)F

    .line 408
    .line 409
    .line 410
    move-result v3

    .line 411
    cmpl-float v3, v3, v10

    .line 412
    .line 413
    if-lez v3, :cond_11

    .line 414
    .line 415
    invoke-virtual {v11}, LK/g0;->e()Landroid/widget/EdgeEffect;

    .line 416
    .line 417
    .line 418
    move-result-object v3

    .line 419
    invoke-static {v1, v2}, LO1/s;->c(J)F

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 428
    .line 429
    if-lt v2, v4, :cond_10

    .line 430
    .line 431
    invoke-virtual {v3, v1}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 432
    .line 433
    .line 434
    goto :goto_8

    .line 435
    :cond_10
    invoke-virtual {v3}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 436
    .line 437
    .line 438
    move-result v2

    .line 439
    if-eqz v2, :cond_13

    .line 440
    .line 441
    invoke-virtual {v3, v1}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 442
    .line 443
    .line 444
    goto :goto_8

    .line 445
    :cond_11
    invoke-static {v1, v2}, LO1/s;->c(J)F

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    cmpg-float v3, v3, v10

    .line 450
    .line 451
    if-gez v3, :cond_13

    .line 452
    .line 453
    invoke-virtual {v11}, LK/g0;->b()Landroid/widget/EdgeEffect;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    invoke-static {v1, v2}, LO1/s;->c(J)F

    .line 458
    .line 459
    .line 460
    move-result v1

    .line 461
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 462
    .line 463
    .line 464
    move-result v1

    .line 465
    neg-int v1, v1

    .line 466
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 467
    .line 468
    if-lt v2, v4, :cond_12

    .line 469
    .line 470
    invoke-virtual {v3, v1}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 471
    .line 472
    .line 473
    goto :goto_8

    .line 474
    :cond_12
    invoke-virtual {v3}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 475
    .line 476
    .line 477
    move-result v2

    .line 478
    if-eqz v2, :cond_13

    .line 479
    .line 480
    invoke-virtual {v3, v1}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 481
    .line 482
    .line 483
    :cond_13
    :goto_8
    invoke-virtual {v0}, LK/k;->a()V

    .line 484
    .line 485
    .line 486
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 487
    .line 488
    return-object v0
.end method

.method public final k(J)F
    .locals 8

    .line 1
    invoke-virtual {p0}, LK/k;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-wide v1, 0xffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    and-long/2addr p1, v1

    .line 19
    long-to-int p1, p1

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iget-wide v3, p0, LK/k;->g:J

    .line 25
    .line 26
    and-long/2addr v3, v1

    .line 27
    long-to-int v3, v3

    .line 28
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    div-float/2addr p2, v3

    .line 33
    iget-object v3, p0, LK/k;->c:LK/g0;

    .line 34
    .line 35
    invoke-virtual {v3}, LK/g0;->e()Landroid/widget/EdgeEffect;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 40
    .line 41
    const/16 v5, 0x1f

    .line 42
    .line 43
    if-lt v4, v5, :cond_0

    .line 44
    .line 45
    invoke-static {v3, p2, v0}, LK/u;->c(Landroid/widget/EdgeEffect;FF)F

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {v3, p2, v0}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 51
    .line 52
    .line 53
    :goto_0
    iget-wide v6, p0, LK/k;->g:J

    .line 54
    .line 55
    and-long v0, v6, v1

    .line 56
    .line 57
    long-to-int p0, v0

    .line 58
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    mul-float/2addr p0, p2

    .line 63
    const/4 p2, 0x0

    .line 64
    if-lt v4, v5, :cond_1

    .line 65
    .line 66
    invoke-static {v3}, LK/u;->b(Landroid/widget/EdgeEffect;)F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    move v0, p2

    .line 72
    :goto_1
    cmpg-float p2, v0, p2

    .line 73
    .line 74
    if-nez p2, :cond_2

    .line 75
    .line 76
    return p0

    .line 77
    :cond_2
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    return p0
.end method

.method public final l(J)V
    .locals 10

    .line 1
    iget-wide v0, p0, LK/k;->g:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    invoke-static {v0, v1, v2, v3}, LU0/f;->a(JJ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-wide v1, p0, LK/k;->g:J

    .line 10
    .line 11
    invoke-static {p1, p2, v1, v2}, LU0/f;->a(JJ)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput-wide p1, p0, LK/k;->g:J

    .line 16
    .line 17
    if-nez v1, :cond_7

    .line 18
    .line 19
    const/16 v2, 0x20

    .line 20
    .line 21
    shr-long v3, p1, v2

    .line 22
    .line 23
    long-to-int v3, v3

    .line 24
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const-wide v4, 0xffffffffL

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    and-long/2addr p1, v4

    .line 38
    long-to-int p1, p1

    .line 39
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    int-to-long v6, v3

    .line 48
    shl-long/2addr v6, v2

    .line 49
    int-to-long p1, p1

    .line 50
    and-long/2addr p1, v4

    .line 51
    or-long/2addr p1, v6

    .line 52
    iget-object v3, p0, LK/k;->c:LK/g0;

    .line 53
    .line 54
    iput-wide p1, v3, LK/g0;->c:J

    .line 55
    .line 56
    iget-object v6, v3, LK/g0;->d:Landroid/widget/EdgeEffect;

    .line 57
    .line 58
    if-eqz v6, :cond_0

    .line 59
    .line 60
    shr-long v7, p1, v2

    .line 61
    .line 62
    long-to-int v7, v7

    .line 63
    and-long v8, p1, v4

    .line 64
    .line 65
    long-to-int v8, v8

    .line 66
    invoke-virtual {v6, v7, v8}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 67
    .line 68
    .line 69
    :cond_0
    iget-object v6, v3, LK/g0;->e:Landroid/widget/EdgeEffect;

    .line 70
    .line 71
    if-eqz v6, :cond_1

    .line 72
    .line 73
    shr-long v7, p1, v2

    .line 74
    .line 75
    long-to-int v7, v7

    .line 76
    and-long v8, p1, v4

    .line 77
    .line 78
    long-to-int v8, v8

    .line 79
    invoke-virtual {v6, v7, v8}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 80
    .line 81
    .line 82
    :cond_1
    iget-object v6, v3, LK/g0;->f:Landroid/widget/EdgeEffect;

    .line 83
    .line 84
    if-eqz v6, :cond_2

    .line 85
    .line 86
    and-long v7, p1, v4

    .line 87
    .line 88
    long-to-int v7, v7

    .line 89
    shr-long v8, p1, v2

    .line 90
    .line 91
    long-to-int v8, v8

    .line 92
    invoke-virtual {v6, v7, v8}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 93
    .line 94
    .line 95
    :cond_2
    iget-object v6, v3, LK/g0;->g:Landroid/widget/EdgeEffect;

    .line 96
    .line 97
    if-eqz v6, :cond_3

    .line 98
    .line 99
    and-long v7, p1, v4

    .line 100
    .line 101
    long-to-int v7, v7

    .line 102
    shr-long v8, p1, v2

    .line 103
    .line 104
    long-to-int v8, v8

    .line 105
    invoke-virtual {v6, v7, v8}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 106
    .line 107
    .line 108
    :cond_3
    iget-object v6, v3, LK/g0;->h:Landroid/widget/EdgeEffect;

    .line 109
    .line 110
    if-eqz v6, :cond_4

    .line 111
    .line 112
    shr-long v7, p1, v2

    .line 113
    .line 114
    long-to-int v7, v7

    .line 115
    and-long v8, p1, v4

    .line 116
    .line 117
    long-to-int v8, v8

    .line 118
    invoke-virtual {v6, v7, v8}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 119
    .line 120
    .line 121
    :cond_4
    iget-object v6, v3, LK/g0;->i:Landroid/widget/EdgeEffect;

    .line 122
    .line 123
    if-eqz v6, :cond_5

    .line 124
    .line 125
    shr-long v7, p1, v2

    .line 126
    .line 127
    long-to-int v7, v7

    .line 128
    and-long v8, p1, v4

    .line 129
    .line 130
    long-to-int v8, v8

    .line 131
    invoke-virtual {v6, v7, v8}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 132
    .line 133
    .line 134
    :cond_5
    iget-object v6, v3, LK/g0;->j:Landroid/widget/EdgeEffect;

    .line 135
    .line 136
    if-eqz v6, :cond_6

    .line 137
    .line 138
    and-long v7, p1, v4

    .line 139
    .line 140
    long-to-int v7, v7

    .line 141
    shr-long v8, p1, v2

    .line 142
    .line 143
    long-to-int v8, v8

    .line 144
    invoke-virtual {v6, v7, v8}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 145
    .line 146
    .line 147
    :cond_6
    iget-object v3, v3, LK/g0;->k:Landroid/widget/EdgeEffect;

    .line 148
    .line 149
    if-eqz v3, :cond_7

    .line 150
    .line 151
    and-long/2addr v4, p1

    .line 152
    long-to-int v4, v4

    .line 153
    shr-long/2addr p1, v2

    .line 154
    long-to-int p1, p1

    .line 155
    invoke-virtual {v3, v4, p1}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 156
    .line 157
    .line 158
    :cond_7
    if-nez v0, :cond_8

    .line 159
    .line 160
    if-nez v1, :cond_8

    .line 161
    .line 162
    invoke-virtual {p0}, LK/k;->a()V

    .line 163
    .line 164
    .line 165
    :cond_8
    return-void
.end method
