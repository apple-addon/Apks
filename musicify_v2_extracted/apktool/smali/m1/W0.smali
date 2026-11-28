.class public final Lm1/W0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LF/B;

.field public static final b:[Lm1/U0;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    new-instance v3, LF/B;

    .line 5
    .line 6
    const/16 v4, 0x8

    .line 7
    .line 8
    invoke-direct {v3, v4}, LF/B;-><init>(I)V

    .line 9
    .line 10
    .line 11
    sget-object v5, Lm1/U0;->a:Lm1/U0$a;

    .line 12
    .line 13
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v5, Lm1/U0$a;->g:Lm1/V0;

    .line 17
    .line 18
    invoke-virtual {v3, v2, v5}, LF/B;->i(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    sget-object v6, Lm1/U0$a;->f:Lm1/V0;

    .line 22
    .line 23
    invoke-virtual {v3, v1, v6}, LF/B;->i(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object v7, Lm1/U0$a;->b:Lm1/V0;

    .line 27
    .line 28
    invoke-virtual {v3, v0, v7}, LF/B;->i(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    sget-object v8, Lm1/U0$a;->d:Lm1/V0;

    .line 32
    .line 33
    invoke-virtual {v3, v4, v8}, LF/B;->i(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sget-object v9, Lm1/U0$a;->h:Lm1/V0;

    .line 37
    .line 38
    const/16 v10, 0x10

    .line 39
    .line 40
    invoke-virtual {v3, v10, v9}, LF/B;->i(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    sget-object v10, Lm1/U0$a;->e:Lm1/V0;

    .line 44
    .line 45
    const/16 v11, 0x20

    .line 46
    .line 47
    invoke-virtual {v3, v11, v10}, LF/B;->i(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sget-object v11, Lm1/U0$a;->i:Lm1/V0;

    .line 51
    .line 52
    const/16 v12, 0x40

    .line 53
    .line 54
    invoke-virtual {v3, v12, v11}, LF/B;->i(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sget-object v12, Lm1/U0$a;->c:Lm1/V0;

    .line 58
    .line 59
    const/16 v13, 0x80

    .line 60
    .line 61
    invoke-virtual {v3, v13, v12}, LF/B;->i(ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    sput-object v3, Lm1/W0;->a:LF/B;

    .line 65
    .line 66
    const/16 v3, 0x9

    .line 67
    .line 68
    new-array v3, v3, [Lm1/U0;

    .line 69
    .line 70
    const/4 v13, 0x0

    .line 71
    aput-object v5, v3, v13

    .line 72
    .line 73
    aput-object v6, v3, v2

    .line 74
    .line 75
    aput-object v7, v3, v1

    .line 76
    .line 77
    const/4 v1, 0x3

    .line 78
    aput-object v11, v3, v1

    .line 79
    .line 80
    aput-object v9, v3, v0

    .line 81
    .line 82
    const/4 v0, 0x5

    .line 83
    aput-object v10, v3, v0

    .line 84
    .line 85
    const/4 v0, 0x6

    .line 86
    aput-object v8, v3, v0

    .line 87
    .line 88
    sget-object v0, Lm1/U0$a;->j:Lm1/V0;

    .line 89
    .line 90
    const/4 v1, 0x7

    .line 91
    aput-object v0, v3, v1

    .line 92
    .line 93
    aput-object v12, v3, v4

    .line 94
    .line 95
    sput-object v3, Lm1/W0;->b:[Lm1/U0;

    .line 96
    .line 97
    return-void
.end method

.method public static final a(Lm1/H0;Lm1/A0;JII)V
    .locals 6

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    invoke-static {p2, p3, v0, v1}, Lm1/P0;->a(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x30

    .line 10
    .line 11
    ushr-long v0, p2, v0

    .line 12
    .line 13
    const-wide/32 v2, 0xffff

    .line 14
    .line 15
    .line 16
    and-long/2addr v0, v2

    .line 17
    long-to-int v0, v0

    .line 18
    int-to-float v0, v0

    .line 19
    const/16 v1, 0x20

    .line 20
    .line 21
    ushr-long v4, p2, v1

    .line 22
    .line 23
    and-long/2addr v4, v2

    .line 24
    long-to-int v1, v4

    .line 25
    int-to-float v1, v1

    .line 26
    const/16 v4, 0x10

    .line 27
    .line 28
    ushr-long v4, p2, v4

    .line 29
    .line 30
    and-long/2addr v4, v2

    .line 31
    long-to-int v4, v4

    .line 32
    sub-int/2addr p4, v4

    .line 33
    int-to-float p4, p4

    .line 34
    and-long/2addr p2, v2

    .line 35
    long-to-int p2, p2

    .line 36
    sub-int/2addr p5, p2

    .line 37
    int-to-float p2, p5

    .line 38
    invoke-interface {p1}, Lm1/A0;->a()Lm1/T0;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-interface {p0, p3, v0}, Lm1/H0;->C0(Lm1/F0;F)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1}, Lm1/A0;->b()Lm1/r;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-interface {p0, p3, v1}, Lm1/H0;->C0(Lm1/F0;F)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1}, Lm1/A0;->d()Lm1/T0;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    invoke-interface {p0, p3, p4}, Lm1/H0;->C0(Lm1/F0;F)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1}, Lm1/A0;->c()Lm1/r;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-interface {p0, p1, p2}, Lm1/H0;->C0(Lm1/F0;F)V

    .line 64
    .line 65
    .line 66
    :cond_0
    return-void
.end method
