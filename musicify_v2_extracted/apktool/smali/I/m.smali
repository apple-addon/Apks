.class public final LI/m;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LI/A;LI/h0;I)LI/M;
    .locals 2

    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, LI/h0;->Restart:LI/h0;

    .line 6
    .line 7
    :cond_0
    const/4 p2, 0x0

    .line 8
    int-to-long v0, p2

    .line 9
    new-instance p2, LI/M;

    .line 10
    .line 11
    invoke-direct {p2, p0, p1, v0, v1}, LI/M;-><init>(LI/A;LI/h0;J)V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method

.method public static final b(Loi/l;)LI/X;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "LI/X$b<",
            "TT;>;",
            "Lkotlin/Unit;",
            ">;)",
            "LI/X<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LI/X;

    .line 2
    .line 3
    new-instance v1, LI/X$b;

    .line 4
    .line 5
    invoke-direct {v1}, LI/X$b;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1}, LI/X;-><init>(LI/X$b;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static final c(Loi/l;)LI/Z;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "LI/Z$a<",
            "TT;>;",
            "Lkotlin/Unit;",
            ">;)",
            "LI/Z<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LI/Z;

    .line 2
    .line 3
    new-instance v1, LI/Z$a;

    .line 4
    .line 5
    invoke-direct {v1}, LI/Z$a;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1}, LI/Z;-><init>(LI/Z$a;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static d()LI/j0;
    .locals 2

    .line 1
    new-instance v0, LI/j0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI/j0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static e(FFLjava/lang/Object;I)LI/l0;
    .locals 1

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/high16 p0, 0x3f800000    # 1.0f

    .line 6
    .line 7
    :cond_0
    and-int/lit8 v0, p3, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const p1, 0x44bb8000    # 1500.0f

    .line 12
    .line 13
    .line 14
    :cond_1
    and-int/lit8 p3, p3, 0x4

    .line 15
    .line 16
    if-eqz p3, :cond_2

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    :cond_2
    new-instance p3, LI/l0;

    .line 20
    .line 21
    invoke-direct {p3, p0, p1, p2}, LI/l0;-><init>(FFLjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object p3
.end method

.method public static f(IILI/B;I)LI/R0;
    .locals 1

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 p0, 0x12c

    .line 6
    .line 7
    :cond_0
    and-int/lit8 v0, p3, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    :cond_1
    and-int/lit8 p3, p3, 0x4

    .line 13
    .line 14
    if-eqz p3, :cond_2

    .line 15
    .line 16
    sget-object p2, LI/D;->a:LI/w;

    .line 17
    .line 18
    :cond_2
    new-instance p3, LI/R0;

    .line 19
    .line 20
    invoke-direct {p3, p0, p1, p2}, LI/R0;-><init>(IILI/B;)V

    .line 21
    .line 22
    .line 23
    return-object p3
.end method
