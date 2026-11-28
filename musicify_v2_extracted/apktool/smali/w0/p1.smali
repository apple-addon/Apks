.class public final Lw0/p1;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lui/f;

.field public final b:Ljava/util/Locale;

.field public final c:Lx0/N;

.field public final d:Lz0/C0;

.field public final e:Lz0/C0;

.field public final f:Lz0/C0;

.field public final g:Lz0/C0;

.field public final h:Lz0/C0;


# direct methods
.method public constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lui/f;ILw0/Z3;Ljava/util/Locale;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lw0/p1;->a:Lui/f;

    .line 5
    .line 6
    iput-object p7, p0, Lw0/p1;->b:Ljava/util/Locale;

    .line 7
    .line 8
    new-instance v0, Lx0/N;

    .line 9
    .line 10
    invoke-direct {v0, p7}, Lx0/N;-><init>(Ljava/util/Locale;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lw0/p1;->c:Lx0/N;

    .line 14
    .line 15
    invoke-static {p6}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 16
    .line 17
    .line 18
    move-result-object p6

    .line 19
    iput-object p6, p0, Lw0/p1;->d:Lz0/C0;

    .line 20
    .line 21
    const/4 p6, 0x1

    .line 22
    if-eqz p3, :cond_0

    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    invoke-virtual {v0, v1, v2}, Lx0/N;->f(J)Lx0/P;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    iget p7, p3, Lx0/P;->a:I

    .line 33
    .line 34
    invoke-virtual {p4, p7}, Lui/f;->g(I)Z

    .line 35
    .line 36
    .line 37
    move-result p4

    .line 38
    if-nez p4, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, Lx0/N;->g()Lx0/L;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    iget p4, p3, Lx0/L;->b:I

    .line 45
    .line 46
    iget p3, p3, Lx0/L;->a:I

    .line 47
    .line 48
    invoke-static {p3, p4, p6}, Ljava/time/LocalDate;->of(III)Ljava/time/LocalDate;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    invoke-virtual {v0, p3}, Lx0/N;->k(Ljava/time/LocalDate;)Lx0/P;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-virtual {v0}, Lx0/N;->g()Lx0/L;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    iget p4, p3, Lx0/L;->b:I

    .line 62
    .line 63
    iget p3, p3, Lx0/L;->a:I

    .line 64
    .line 65
    invoke-static {p3, p4, p6}, Ljava/time/LocalDate;->of(III)Ljava/time/LocalDate;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    invoke-virtual {v0, p3}, Lx0/N;->k(Ljava/time/LocalDate;)Lx0/P;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    :cond_1
    :goto_0
    invoke-static {p3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    iput-object p3, p0, Lw0/p1;->e:Lz0/C0;

    .line 78
    .line 79
    const/4 p3, 0x0

    .line 80
    invoke-static {p3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 81
    .line 82
    .line 83
    move-result-object p4

    .line 84
    iput-object p4, p0, Lw0/p1;->f:Lz0/C0;

    .line 85
    .line 86
    invoke-static {p3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    iput-object p3, p0, Lw0/p1;->g:Lz0/C0;

    .line 91
    .line 92
    invoke-virtual {p0, p1, p2}, Lw0/p1;->f(Ljava/lang/Long;Ljava/lang/Long;)V

    .line 93
    .line 94
    .line 95
    new-instance p1, Lw0/y1;

    .line 96
    .line 97
    invoke-direct {p1, p5}, Lw0/y1;-><init>(I)V

    .line 98
    .line 99
    .line 100
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, Lw0/p1;->h:Lz0/C0;

    .line 105
    .line 106
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, Lw0/p1;->h:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw0/y1;

    .line 8
    .line 9
    iget p0, p0, Lw0/y1;->a:I

    .line 10
    .line 11
    return p0
.end method

.method public final b()J
    .locals 2

    .line 1
    iget-object p0, p0, Lw0/p1;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lx0/P;

    .line 8
    .line 9
    iget-wide v0, p0, Lx0/P;->e:J

    .line 10
    .line 11
    return-wide v0
.end method

.method public final c()Ljava/lang/Long;
    .locals 2

    .line 1
    iget-object p0, p0, Lw0/p1;->g:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lx0/L;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-wide v0, p0, Lx0/L;->d:J

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final d()Ljava/lang/Long;
    .locals 2

    .line 1
    iget-object p0, p0, Lw0/p1;->f:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lx0/L;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-wide v0, p0, Lx0/L;->d:J

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final e(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw0/p1;->c:Lx0/N;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lx0/N;->f(J)Lx0/P;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lw0/p1;->a:Lui/f;

    .line 8
    .line 9
    iget v0, p1, Lx0/P;->a:I

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Lui/f;->g(I)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lw0/p1;->e:Lz0/C0;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final f(Ljava/lang/Long;Ljava/lang/Long;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lw0/p1;->a:Lui/f;

    .line 2
    .line 3
    iget-object v1, p0, Lw0/p1;->c:Lx0/N;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    invoke-virtual {v1, v3, v4}, Lx0/N;->b(J)Lx0/L;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget v3, p1, Lx0/L;->a:I

    .line 17
    .line 18
    invoke-virtual {v0, v3}, Lui/f;->g(I)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object p1, v2

    .line 26
    :goto_0
    if-eqz p2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    invoke-virtual {v1, v3, v4}, Lx0/N;->b(J)Lx0/L;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget v1, p2, Lx0/L;->a:I

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lui/f;->g(I)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-object p2, v2

    .line 46
    :goto_1
    iget-object v0, p0, Lw0/p1;->g:Lz0/C0;

    .line 47
    .line 48
    iget-object p0, p0, Lw0/p1;->f:Lz0/C0;

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    if-eqz p2, :cond_2

    .line 53
    .line 54
    iget-wide v3, p1, Lx0/L;->d:J

    .line 55
    .line 56
    iget-wide v5, p2, Lx0/L;->d:J

    .line 57
    .line 58
    cmp-long v1, v3, v5

    .line 59
    .line 60
    if-gtz v1, :cond_3

    .line 61
    .line 62
    :cond_2
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_3
    invoke-virtual {p0, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method
