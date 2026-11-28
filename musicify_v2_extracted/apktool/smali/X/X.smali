.class public final LX/X;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:LX/X$b;

.field public static final c:LX/J;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    const/16 v0, 0x38

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, LX/X;->a:F

    .line 5
    .line 6
    new-instance v12, LX/X$b;

    .line 7
    .line 8
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    sput-object v12, LX/X;->b:LX/X$b;

    .line 12
    .line 13
    sget-object v5, LO/D0;->Horizontal:LO/D0;

    .line 14
    .line 15
    sget-object v9, LP/o$a;->a:LP/o$a;

    .line 16
    .line 17
    new-instance v10, LX/X$a;

    .line 18
    .line 19
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    sget-object v0, Lei/f;->a:Lei/f;

    .line 23
    .line 24
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 25
    .line 26
    .line 27
    move-result-object v11

    .line 28
    const/16 v0, 0xf

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-static {v1, v1, v0}, LO1/b;->b(III)J

    .line 32
    .line 33
    .line 34
    move-result-wide v13

    .line 35
    new-instance v1, LX/J;

    .line 36
    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    const/4 v2, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    invoke-direct/range {v1 .. v14}, LX/J;-><init>(IIILO/D0;IIILP/o$a;Lm1/b0;LNj/G;LO1/c;J)V

    .line 44
    .line 45
    .line 46
    sput-object v1, LX/X;->c:LX/J;

    .line 47
    .line 48
    return-void
.end method

.method public static final a(LX/B;I)J
    .locals 6

    .line 1
    invoke-interface {p0}, LX/B;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, LX/B;->h()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    int-to-long v2, p1

    .line 11
    int-to-long v0, v1

    .line 12
    mul-long/2addr v2, v0

    .line 13
    invoke-interface {p0}, LX/B;->d()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    int-to-long v0, p1

    .line 18
    add-long/2addr v2, v0

    .line 19
    invoke-interface {p0}, LX/B;->f()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    int-to-long v0, p1

    .line 24
    add-long/2addr v2, v0

    .line 25
    invoke-interface {p0}, LX/B;->k()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    int-to-long v0, p1

    .line 30
    sub-long/2addr v2, v0

    .line 31
    invoke-interface {p0}, LX/B;->a()LO/D0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 36
    .line 37
    if-ne p1, v0, :cond_0

    .line 38
    .line 39
    invoke-interface {p0}, LX/B;->c()J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    const/16 p1, 0x20

    .line 44
    .line 45
    shr-long/2addr v0, p1

    .line 46
    :goto_0
    long-to-int p1, v0

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    invoke-interface {p0}, LX/B;->c()J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    const-wide v4, 0xffffffffL

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    and-long/2addr v0, v4

    .line 58
    goto :goto_0

    .line 59
    :goto_1
    invoke-interface {p0}, LX/B;->l()LP/o;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    const/4 p0, 0x0

    .line 67
    invoke-static {p0, p0, p1}, Lui/j;->h(III)I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    sub-int/2addr p1, p0

    .line 72
    int-to-long p0, p1

    .line 73
    sub-long/2addr v2, p0

    .line 74
    const-wide/16 p0, 0x0

    .line 75
    .line 76
    cmp-long v0, v2, p0

    .line 77
    .line 78
    if-gez v0, :cond_1

    .line 79
    .line 80
    return-wide p0

    .line 81
    :cond_1
    return-wide v2
.end method

.method public static final b(Loi/a;ILz0/n;I)LX/d;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    sget-object v2, LX/d;->K:LL0/u;

    .line 5
    .line 6
    and-int/lit8 v3, p3, 0xe

    .line 7
    .line 8
    xor-int/lit8 v3, v3, 0x6

    .line 9
    .line 10
    const/4 v4, 0x4

    .line 11
    const/4 v5, 0x1

    .line 12
    if-le v3, v4, :cond_0

    .line 13
    .line 14
    invoke-interface {p2, p1}, Lz0/n;->e(I)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-nez v3, :cond_2

    .line 19
    .line 20
    :cond_0
    and-int/lit8 p3, p3, 0x6

    .line 21
    .line 22
    if-ne p3, v4, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v5, v0

    .line 26
    :cond_2
    :goto_0
    const/4 p3, 0x0

    .line 27
    invoke-interface {p2, p3}, Lz0/n;->d(F)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    or-int/2addr p3, v5

    .line 32
    invoke-interface {p2, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    or-int/2addr p3, v3

    .line 37
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-nez p3, :cond_3

    .line 42
    .line 43
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 44
    .line 45
    if-ne v3, p3, :cond_4

    .line 46
    .line 47
    :cond_3
    new-instance v3, LX/W;

    .line 48
    .line 49
    invoke-direct {v3, p1, p0}, LX/W;-><init>(ILoi/a;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_4
    check-cast v3, Loi/a;

    .line 56
    .line 57
    invoke-static {v1, v2, v3, p2, v0}, LL0/d;->b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, LX/d;

    .line 62
    .line 63
    iget-object p2, p1, LX/d;->J:Lz0/C0;

    .line 64
    .line 65
    invoke-virtual {p2, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-object p1
.end method
