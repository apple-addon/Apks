.class public final LS0/w;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LO0/i;FLV0/f0;ZJI)LO0/i;
    .locals 9

    .line 1
    and-int/lit8 v1, p6, 0x4

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    if-eqz v1, :cond_1

    .line 5
    .line 6
    int-to-float v1, v3

    .line 7
    invoke-static {p1, v1}, LO1/f;->a(FF)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lez v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v3

    .line 16
    :goto_0
    move v4, v1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move v4, p3

    .line 19
    :goto_1
    sget-wide v5, LV0/N;->a:J

    .line 20
    .line 21
    and-int/lit8 v1, p6, 0x10

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    move-wide v7, v5

    .line 26
    goto :goto_2

    .line 27
    :cond_2
    move-wide v7, p4

    .line 28
    :goto_2
    int-to-float v1, v3

    .line 29
    invoke-static {p1, v1}, LO1/f;->a(FF)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-gtz v1, :cond_4

    .line 34
    .line 35
    if-eqz v4, :cond_3

    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_3
    return-object p0

    .line 39
    :cond_4
    :goto_3
    new-instance v1, LS0/v;

    .line 40
    .line 41
    move v2, p1

    .line 42
    move-object v3, p2

    .line 43
    invoke-direct/range {v1 .. v8}, LS0/v;-><init>(FLV0/f0;ZJJ)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p0, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0
.end method
