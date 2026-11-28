.class public final LS/D0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Loi/l;)LO0/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Loi/l<",
            "-",
            "LO1/c;",
            "LO1/j;",
            ">;)",
            "LO0/i;"
        }
    .end annotation

    .line 1
    new-instance v0, LS/G0;

    .line 2
    .line 3
    new-instance v1, LS/B0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p1, v2}, LS/B0;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, LS/G0;-><init>(Loi/l;LS/B0;)V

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

.method public static final b(LO0/i;FF)LO0/i;
    .locals 2

    .line 1
    new-instance v0, LS/A0;

    .line 2
    .line 3
    new-instance v1, LS/C0;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, LS/C0;-><init>(FF)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, p1, p2, v1}, LS/A0;-><init>(FFLS/C0;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static c(LO0/i;FFI)LO0/i;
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
    invoke-static {p0, p1, p2}, LS/D0;->b(LO0/i;FF)LO0/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
