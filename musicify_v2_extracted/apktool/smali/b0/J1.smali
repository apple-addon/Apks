.class public final Lb0/J1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final g:LL0/u;


# instance fields
.field public final a:Lz0/z0;

.field public final b:Lz0/z0;

.field public final c:Lz0/A0;

.field public d:LU0/d;

.field public e:J

.field public final f:Lz0/C0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, La9/p;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, La9/p;-><init>(IB)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LCc/a;

    .line 9
    .line 10
    const/4 v2, 0x6

    .line 11
    invoke-direct {v1, v2}, LCc/a;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v1, v0}, LL0/a;->q(Loi/l;Loi/p;)LL0/u;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lb0/J1;->g:LL0/u;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 16
    sget-object v0, LO/D0;->Vertical:LO/D0;

    invoke-direct {p0, v0}, Lb0/J1;-><init>(LO/D0;)V

    return-void
.end method

.method public synthetic constructor <init>(LO/D0;)V
    .locals 1

    const/4 v0, 0x0

    .line 15
    invoke-direct {p0, p1, v0}, Lb0/J1;-><init>(LO/D0;F)V

    return-void
.end method

.method public constructor <init>(LO/D0;F)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lz0/z0;

    invoke-direct {v0, p2}, Lz0/z0;-><init>(F)V

    .line 3
    iput-object v0, p0, Lb0/J1;->a:Lz0/z0;

    .line 4
    new-instance p2, Lz0/z0;

    const/4 v0, 0x0

    invoke-direct {p2, v0}, Lz0/z0;-><init>(F)V

    .line 5
    iput-object p2, p0, Lb0/J1;->b:Lz0/z0;

    .line 6
    new-instance p2, Lz0/A0;

    const/4 v0, 0x0

    invoke-direct {p2, v0}, Lz0/A0;-><init>(I)V

    .line 7
    iput-object p2, p0, Lb0/J1;->c:Lz0/A0;

    .line 8
    sget-object p2, LU0/d;->e:LU0/d;

    iput-object p2, p0, Lb0/J1;->d:LU0/d;

    .line 9
    sget-wide v0, Lz1/W;->b:J

    .line 10
    iput-wide v0, p0, Lb0/J1;->e:J

    .line 11
    sget-object p2, Lz0/G1;->a:Lz0/G1;

    .line 12
    new-instance v0, Lz0/C0;

    .line 13
    invoke-direct {v0, p1, p2}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 14
    iput-object v0, p0, Lb0/J1;->f:Lz0/C0;

    return-void
.end method


# virtual methods
.method public final a(LO/D0;LU0/d;II)V
    .locals 8

    .line 1
    sub-int/2addr p4, p3

    .line 2
    int-to-float p4, p4

    .line 3
    iget-object v0, p0, Lb0/J1;->b:Lz0/z0;

    .line 4
    .line 5
    invoke-virtual {v0, p4}, Lz0/p1;->o(F)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lb0/J1;->d:LU0/d;

    .line 9
    .line 10
    iget v1, v0, LU0/d;->a:F

    .line 11
    .line 12
    iget v2, p2, LU0/d;->a:F

    .line 13
    .line 14
    cmpg-float v1, v2, v1

    .line 15
    .line 16
    iget-object v3, p0, Lb0/J1;->a:Lz0/z0;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    iget v5, p2, LU0/d;->b:F

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    iget v0, v0, LU0/d;->b:F

    .line 24
    .line 25
    cmpg-float v0, v5, v0

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto :goto_4

    .line 30
    :cond_0
    sget-object v0, LO/D0;->Vertical:LO/D0;

    .line 31
    .line 32
    if-ne p1, v0, :cond_1

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    :goto_0
    if-eqz p1, :cond_2

    .line 38
    .line 39
    move v2, v5

    .line 40
    :cond_2
    if-eqz p1, :cond_3

    .line 41
    .line 42
    iget p1, p2, LU0/d;->d:F

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    iget p1, p2, LU0/d;->c:F

    .line 46
    .line 47
    :goto_1
    invoke-virtual {v3}, Lz0/p1;->a()F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    int-to-float v1, p3

    .line 52
    add-float v5, v0, v1

    .line 53
    .line 54
    cmpl-float v6, p1, v5

    .line 55
    .line 56
    if-lez v6, :cond_4

    .line 57
    .line 58
    :goto_2
    sub-float/2addr p1, v5

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    cmpg-float v6, v2, v0

    .line 61
    .line 62
    if-gez v6, :cond_5

    .line 63
    .line 64
    sub-float v7, p1, v2

    .line 65
    .line 66
    cmpl-float v7, v7, v1

    .line 67
    .line 68
    if-lez v7, :cond_5

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_5
    if-gez v6, :cond_6

    .line 72
    .line 73
    sub-float/2addr p1, v2

    .line 74
    cmpg-float p1, p1, v1

    .line 75
    .line 76
    if-gtz p1, :cond_6

    .line 77
    .line 78
    sub-float p1, v2, v0

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_6
    move p1, v4

    .line 82
    :goto_3
    invoke-virtual {v3}, Lz0/p1;->a()F

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    add-float/2addr v0, p1

    .line 87
    invoke-virtual {v3, v0}, Lz0/p1;->o(F)V

    .line 88
    .line 89
    .line 90
    iput-object p2, p0, Lb0/J1;->d:LU0/d;

    .line 91
    .line 92
    :goto_4
    invoke-virtual {v3}, Lz0/p1;->a()F

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-static {p1, v4, p4}, Lui/j;->g(FFF)F

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-virtual {v3, p1}, Lz0/p1;->o(F)V

    .line 101
    .line 102
    .line 103
    iget-object p0, p0, Lb0/J1;->c:Lz0/A0;

    .line 104
    .line 105
    invoke-virtual {p0, p3}, Lz0/q1;->f(I)V

    .line 106
    .line 107
    .line 108
    return-void
.end method
