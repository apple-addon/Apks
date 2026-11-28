.class public interface abstract LU/E;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static synthetic d(LU/E;ILoi/l;LH0/h;I)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    sget-object p4, LU/D;->a:LU/D;

    .line 7
    .line 8
    invoke-interface {p0, p1, p2, p4, p3}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic f(LU/E;Ljava/lang/String;Loi/q;I)V
    .locals 1

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    invoke-interface {p0, p1, v0, p2}, LU/E;->g(Ljava/lang/Object;Ljava/lang/String;Loi/q;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public b(ILoi/l;Loi/l;LH0/h;)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string p1, "The method is not implemented"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public e(Ljava/lang/String;LH0/h;)V
    .locals 3

    .line 1
    new-instance v0, LU/C;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p2, v1}, LU/C;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    new-instance p2, LH0/h;

    .line 8
    .line 9
    const v1, 0x64d8a50b

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {p2, v1, v0, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-interface {p0, p1, v0, p2}, LU/E;->g(Ljava/lang/Object;Ljava/lang/String;Loi/q;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public g(Ljava/lang/Object;Ljava/lang/String;Loi/q;)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string p1, "The method is not implemented"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
