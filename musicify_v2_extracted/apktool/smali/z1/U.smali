.class public final Lz1/U;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz0/n;)Lz1/T;
    .locals 6

    .line 1
    sget-object v0, Lp1/o0;->k:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/f$a;

    .line 8
    .line 9
    sget-object v1, Lp1/o0;->h:Lz0/E1;

    .line 10
    .line 11
    invoke-interface {p0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LO1/c;

    .line 16
    .line 17
    sget-object v2, Lp1/o0;->n:Lz0/E1;

    .line 18
    .line 19
    invoke-interface {p0, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, LO1/n;

    .line 24
    .line 25
    invoke-interface {p0, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-interface {p0, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    or-int/2addr v3, v4

    .line 34
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    invoke-interface {p0, v4}, Lz0/n;->e(I)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    or-int/2addr v3, v4

    .line 43
    const/16 v4, 0x8

    .line 44
    .line 45
    invoke-interface {p0, v4}, Lz0/n;->e(I)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    or-int/2addr v3, v5

    .line 50
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    if-nez v3, :cond_0

    .line 55
    .line 56
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 57
    .line 58
    if-ne v5, v3, :cond_1

    .line 59
    .line 60
    :cond_0
    new-instance v5, Lz1/T;

    .line 61
    .line 62
    invoke-direct {v5, v0, v1, v2, v4}, Lz1/T;-><init>(LD1/f$a;LO1/c;LO1/n;I)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p0, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    check-cast v5, Lz1/T;

    .line 69
    .line 70
    return-object v5
.end method
