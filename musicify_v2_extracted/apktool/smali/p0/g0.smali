.class public final Lp0/g0;
.super Lp0/k;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lp0/k<",
        "Lp0/g0;",
        ">;"
    }
.end annotation


# instance fields
.field public final h:LE1/L;

.field public final i:Lb0/O1;


# direct methods
.method public constructor <init>(LE1/L;LE1/B;Lb0/O1;Lp0/z0;)V
    .locals 7

    .line 1
    iget-object v1, p1, LE1/L;->a:Lz1/c;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    iget-object v0, p3, Lb0/O1;->a:Lz1/Q;

    .line 6
    .line 7
    :goto_0
    move-object v4, v0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :goto_1
    iget-wide v2, p1, LE1/L;->b:J

    .line 12
    .line 13
    move-object v0, p0

    .line 14
    move-object v5, p2

    .line 15
    move-object v6, p4

    .line 16
    invoke-direct/range {v0 .. v6}, Lp0/k;-><init>(Lz1/c;JLz1/Q;LE1/B;Lp0/z0;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, v0, Lp0/g0;->h:LE1/L;

    .line 20
    .line 21
    iput-object p3, v0, Lp0/g0;->i:Lb0/O1;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final q(Loi/l;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lp0/g0;",
            "+",
            "LE1/j;",
            ">;)",
            "Ljava/util/List<",
            "LE1/j;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-wide v1, p0, Lp0/k;->f:J

    .line 3
    .line 4
    invoke-static {v1, v2}, Lz1/W;->d(J)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, LE1/j;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance p1, LE1/b;

    .line 26
    .line 27
    const-string v1, ""

    .line 28
    .line 29
    invoke-direct {p1, v1, v0}, LE1/b;-><init>(Ljava/lang/String;I)V

    .line 30
    .line 31
    .line 32
    new-instance v1, LE1/I;

    .line 33
    .line 34
    iget-wide v2, p0, Lp0/k;->f:J

    .line 35
    .line 36
    invoke-static {v2, v3}, Lz1/W;->g(J)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    iget-wide v3, p0, Lp0/k;->f:J

    .line 41
    .line 42
    invoke-static {v3, v4}, Lz1/W;->g(J)I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-direct {v1, v2, p0}, LE1/I;-><init>(II)V

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x2

    .line 50
    new-array p0, p0, [LE1/j;

    .line 51
    .line 52
    aput-object p1, p0, v0

    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    aput-object v1, p0, p1

    .line 56
    .line 57
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final r(Lb0/O1;I)I
    .locals 7

    .line 1
    iget-object v0, p1, Lb0/O1;->b:Lm1/A;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p1, Lb0/O1;->c:Lm1/A;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-interface {v1, v0, v2}, Lm1/A;->N(Lm1/A;Z)LU0/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-nez v0, :cond_2

    .line 17
    .line 18
    :cond_1
    sget-object v0, LU0/d;->e:LU0/d;

    .line 19
    .line 20
    :cond_2
    iget-object v1, p0, Lp0/g0;->h:LE1/L;

    .line 21
    .line 22
    iget-wide v1, v1, LE1/L;->b:J

    .line 23
    .line 24
    sget v3, Lz1/W;->c:I

    .line 25
    .line 26
    const-wide v3, 0xffffffffL

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    and-long/2addr v1, v3

    .line 32
    long-to-int v1, v1

    .line 33
    iget-object p0, p0, Lp0/k;->d:LE1/B;

    .line 34
    .line 35
    invoke-interface {p0, v1}, LE1/B;->b(I)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    iget-object p1, p1, Lb0/O1;->a:Lz1/Q;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Lz1/Q;->c(I)LU0/d;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0}, LU0/d;->e()J

    .line 46
    .line 47
    .line 48
    move-result-wide v5

    .line 49
    and-long/2addr v5, v3

    .line 50
    long-to-int v0, v5

    .line 51
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    int-to-float p2, p2

    .line 56
    mul-float/2addr v0, p2

    .line 57
    iget p2, v1, LU0/d;->b:F

    .line 58
    .line 59
    add-float/2addr v0, p2

    .line 60
    iget p2, v1, LU0/d;->a:F

    .line 61
    .line 62
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    int-to-long v1, p2

    .line 67
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    int-to-long v5, p2

    .line 72
    const/16 p2, 0x20

    .line 73
    .line 74
    shl-long v0, v1, p2

    .line 75
    .line 76
    and-long v2, v5, v3

    .line 77
    .line 78
    or-long/2addr v0, v2

    .line 79
    iget-object p1, p1, Lz1/Q;->b:Lz1/s;

    .line 80
    .line 81
    invoke-virtual {p1, v0, v1}, Lz1/s;->g(J)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    invoke-interface {p0, p1}, LE1/B;->a(I)I

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    return p0
.end method
