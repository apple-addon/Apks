.class public final LS/O0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(FI)LS/T0;
    .locals 3

    .line 1
    sget v0, Lcb/l;->c:F

    .line 2
    .line 3
    and-int/lit8 v1, p1, 0x1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    int-to-float p0, v2

    .line 9
    :cond_0
    and-int/lit8 p1, p1, 0x2

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    int-to-float v0, v2

    .line 14
    :cond_1
    new-instance p1, LS/T0;

    .line 15
    .line 16
    invoke-direct {p1, p0, v0, p0, v0}, LS/T0;-><init>(FFFF)V

    .line 17
    .line 18
    .line 19
    return-object p1
.end method

.method public static b(FFFFI)LS/T0;
    .locals 2

    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    int-to-float p0, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p4, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    int-to-float p1, v1

    .line 12
    :cond_1
    and-int/lit8 v0, p4, 0x4

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    int-to-float p2, v1

    .line 17
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 18
    .line 19
    if-eqz p4, :cond_3

    .line 20
    .line 21
    int-to-float p3, v1

    .line 22
    :cond_3
    new-instance p4, LS/T0;

    .line 23
    .line 24
    invoke-direct {p4, p0, p1, p2, p3}, LS/T0;-><init>(FFFF)V

    .line 25
    .line 26
    .line 27
    return-object p4
.end method

.method public static final c(LS/R0;LO1/n;)F
    .locals 1

    .line 1
    sget-object v0, LO1/n;->Ltr:LO1/n;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, LS/R0;->b(LO1/n;)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-interface {p0, p1}, LS/R0;->c(LO1/n;)F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public static final d(LS/R0;LO1/n;)F
    .locals 1

    .line 1
    sget-object v0, LO1/n;->Ltr:LO1/n;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, LS/R0;->c(LO1/n;)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-interface {p0, p1}, LS/R0;->b(LO1/n;)F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public static final e(LO0/i;LS/R0;)LO0/i;
    .locals 3

    .line 1
    new-instance v0, LS/S0;

    .line 2
    .line 3
    new-instance v1, LS/M0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p1, v2}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, LS/S0;-><init>(LS/R0;LS/M0;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final f(LO0/i;F)LO0/i;
    .locals 6

    .line 1
    new-instance v0, LS/K0;

    .line 2
    .line 3
    new-instance v5, LI/Y0;

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    invoke-direct {v5, v1}, LI/Y0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    move v2, p1

    .line 10
    move v3, p1

    .line 11
    move v4, p1

    .line 12
    move v1, p1

    .line 13
    invoke-direct/range {v0 .. v5}, LS/K0;-><init>(FFFFLoi/l;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static final g(LO0/i;FF)LO0/i;
    .locals 6

    .line 1
    new-instance v0, LS/K0;

    .line 2
    .line 3
    new-instance v5, LS/N0;

    .line 4
    .line 5
    invoke-direct {v5, p1, p2}, LS/N0;-><init>(FF)V

    .line 6
    .line 7
    .line 8
    move v3, p1

    .line 9
    move v4, p2

    .line 10
    move v1, p1

    .line 11
    move v2, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LS/K0;-><init>(FFFFLoi/l;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static h(LO0/i;FFI)LO0/i;
    .locals 2

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    int-to-float p1, v1

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    int-to-float p2, v1

    .line 12
    :cond_1
    invoke-static {p0, p1, p2}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final i(LO0/i;FFFF)LO0/i;
    .locals 6

    .line 1
    new-instance v0, LS/K0;

    .line 2
    .line 3
    new-instance v5, LS/L0;

    .line 4
    .line 5
    invoke-direct {v5, p1, p2, p3, p4}, LS/L0;-><init>(FFFF)V

    .line 6
    .line 7
    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    move v3, p3

    .line 11
    move v4, p4

    .line 12
    invoke-direct/range {v0 .. v5}, LS/K0;-><init>(FFFFLoi/l;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static j(LO0/i;FFFFI)LO0/i;
    .locals 2

    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    int-to-float p1, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p5, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    int-to-float p2, v1

    .line 12
    :cond_1
    and-int/lit8 v0, p5, 0x4

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    int-to-float p3, v1

    .line 17
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 18
    .line 19
    if-eqz p5, :cond_3

    .line 20
    .line 21
    int-to-float p4, v1

    .line 22
    :cond_3
    invoke-static {p0, p1, p2, p3, p4}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
