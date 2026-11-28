.class public final synthetic Lq0/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lq0/E0;

    .line 3
    .line 4
    move-object v10, p2

    .line 5
    check-cast v10, Lz0/n;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    and-int/lit8 p1, p0, 0x6

    .line 14
    .line 15
    if-nez p1, :cond_2

    .line 16
    .line 17
    and-int/lit8 p1, p0, 0x8

    .line 18
    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    invoke-interface {v10, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-interface {v10, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    :goto_0
    if-eqz p1, :cond_1

    .line 31
    .line 32
    const/4 p1, 0x4

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 p1, 0x2

    .line 35
    :goto_1
    or-int/2addr p0, p1

    .line 36
    :cond_2
    and-int/lit8 p1, p0, 0x13

    .line 37
    .line 38
    const/16 p2, 0x12

    .line 39
    .line 40
    if-eq p1, p2, :cond_3

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    const/4 p1, 0x0

    .line 45
    :goto_2
    and-int/lit8 p2, p0, 0x1

    .line 46
    .line 47
    invoke-interface {v10, p2, p1}, Lz0/n;->s(IZ)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_4

    .line 52
    .line 53
    and-int/lit8 v11, p0, 0xe

    .line 54
    .line 55
    const-wide/16 v7, 0x0

    .line 56
    .line 57
    const/4 v9, 0x0

    .line 58
    const/4 v1, 0x0

    .line 59
    const/4 v2, 0x0

    .line 60
    const-wide/16 v3, 0x0

    .line 61
    .line 62
    const-wide/16 v5, 0x0

    .line 63
    .line 64
    invoke-static/range {v0 .. v11}, Lq0/W0;->c(Lq0/E0;LO0/i;La0/a;JJJFLz0/n;I)V

    .line 65
    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    invoke-interface {v10}, Lz0/n;->I()V

    .line 69
    .line 70
    .line 71
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0
.end method
