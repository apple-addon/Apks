.class public final Lw0/I1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static a(Lz0/n;)Lw0/H1;
    .locals 10

    .line 1
    sget-object v0, Lw0/w0;->a:Lz0/T;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LV0/y;

    .line 8
    .line 9
    iget-wide v4, v0, LV0/y;->a:J

    .line 10
    .line 11
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 12
    .line 13
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lw0/o0;

    .line 18
    .line 19
    iget-object v0, p0, Lw0/o0;->f0:Lw0/H1;

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    new-instance v1, Lw0/H1;

    .line 24
    .line 25
    sget-wide v2, LV0/y;->h:J

    .line 26
    .line 27
    sget v0, Ly0/P;->a:F

    .line 28
    .line 29
    invoke-static {v4, v5, v0}, LV0/y;->b(JF)J

    .line 30
    .line 31
    .line 32
    move-result-wide v8

    .line 33
    move-wide v6, v2

    .line 34
    invoke-direct/range {v1 .. v9}, Lw0/H1;-><init>(JJJJ)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lw0/o0;->f0:Lw0/H1;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move-object v1, v0

    .line 41
    :goto_0
    iget-wide v2, v1, Lw0/H1;->b:J

    .line 42
    .line 43
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_1

    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_1
    sget p0, Ly0/P;->a:F

    .line 51
    .line 52
    invoke-static {v4, v5, p0}, LV0/y;->b(JF)J

    .line 53
    .line 54
    .line 55
    move-result-wide v6

    .line 56
    const/4 v8, 0x5

    .line 57
    const-wide/16 v2, 0x0

    .line 58
    .line 59
    invoke-static/range {v1 .. v8}, Lw0/H1;->a(Lw0/H1;JJJI)Lw0/H1;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public static b()J
    .locals 2

    .line 1
    sget v0, Ly0/N;->c:F

    .line 2
    .line 3
    add-float/2addr v0, v0

    .line 4
    sget v1, Ly0/N;->d:F

    .line 5
    .line 6
    add-float/2addr v1, v0

    .line 7
    sget v0, Ly0/N;->a:F

    .line 8
    .line 9
    invoke-static {v1, v0}, LEi/k0;->b(FF)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method
