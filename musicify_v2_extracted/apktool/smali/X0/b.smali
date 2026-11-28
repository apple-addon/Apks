.class public final LX0/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LX0/g;


# instance fields
.field public final synthetic a:LX0/a$b;


# direct methods
.method public constructor <init>(LX0/a$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX0/b;->a:LX0/a$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(FF)V
    .locals 0

    .line 1
    iget-object p0, p0, LX0/b;->a:LX0/a$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p1, p2}, LV0/x;->a(FF)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final b(FFJ)V
    .locals 4

    .line 1
    iget-object p0, p0, LX0/b;->a:LX0/a$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/16 v0, 0x20

    .line 8
    .line 9
    shr-long v0, p3, v0

    .line 10
    .line 11
    long-to-int v0, v0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const-wide v2, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr p3, v2

    .line 22
    long-to-int p3, p3

    .line 23
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result p4

    .line 27
    invoke-interface {p0, v1, p4}, LV0/x;->a(FF)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p0, p1, p2}, LV0/x;->b(FF)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    neg-float p1, p1

    .line 38
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    neg-float p2, p2

    .line 43
    invoke-interface {p0, p1, p2}, LV0/x;->a(FF)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-object p0, p0, LX0/b;->a:LX0/a$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final d(JF)V
    .locals 4

    .line 1
    iget-object p0, p0, LX0/b;->a:LX0/a$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/16 v0, 0x20

    .line 8
    .line 9
    shr-long v0, p1, v0

    .line 10
    .line 11
    long-to-int v0, v0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const-wide v2, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr p1, v2

    .line 22
    long-to-int p1, p1

    .line 23
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    invoke-interface {p0, v1, p2}, LV0/x;->a(FF)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p0, p3}, LV0/x;->m(F)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    neg-float p2, p2

    .line 38
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    neg-float p1, p1

    .line 43
    invoke-interface {p0, p2, p1}, LV0/x;->a(FF)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final f(LV0/k;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LX0/b;->a:LX0/a$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p1, p2}, LV0/x;->j(LV0/X;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final g(FFFFI)V
    .locals 6

    .line 1
    iget-object p0, p0, LX0/b;->a:LX0/a$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move v5, p5

    .line 12
    invoke-interface/range {v0 .. v5}, LV0/x;->f(FFFFI)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final h(FFFF)V
    .locals 8

    .line 1
    iget-object p0, p0, LX0/b;->a:LX0/a$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    const/16 v3, 0x20

    .line 12
    .line 13
    shr-long/2addr v1, v3

    .line 14
    long-to-int v1, v1

    .line 15
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-float/2addr p3, p1

    .line 20
    sub-float/2addr v1, p3

    .line 21
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    const-wide v6, 0xffffffffL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    and-long/2addr v4, v6

    .line 31
    long-to-int p3, v4

    .line 32
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    add-float/2addr p4, p2

    .line 37
    sub-float/2addr p3, p4

    .line 38
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 39
    .line 40
    .line 41
    move-result p4

    .line 42
    int-to-long v1, p4

    .line 43
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    int-to-long p3, p3

    .line 48
    shl-long/2addr v1, v3

    .line 49
    and-long/2addr p3, v6

    .line 50
    or-long/2addr p3, v1

    .line 51
    shr-long v1, p3, v3

    .line 52
    .line 53
    long-to-int v1, v1

    .line 54
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    const/4 v2, 0x0

    .line 59
    cmpl-float v1, v1, v2

    .line 60
    .line 61
    if-ltz v1, :cond_0

    .line 62
    .line 63
    and-long v3, p3, v6

    .line 64
    .line 65
    long-to-int v1, v3

    .line 66
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    cmpl-float v1, v1, v2

    .line 71
    .line 72
    if-ltz v1, :cond_0

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const-string v1, "Width and height must be greater than or equal to zero"

    .line 76
    .line 77
    invoke-static {v1}, LV0/Q;->a(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    invoke-virtual {p0, p3, p4}, LX0/a$b;->h(J)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v0, p1, p2}, LV0/x;->a(FF)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final t()J
    .locals 2

    .line 1
    iget-object p0, p0, LX0/b;->a:LX0/a$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, LJ2/a;->g(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method
