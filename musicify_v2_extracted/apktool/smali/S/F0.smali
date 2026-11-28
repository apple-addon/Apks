.class public final LS/F0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;


# instance fields
.field public L:F

.field public M:F

.field public Q:Z


# virtual methods
.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 2

    .line 1
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget p3, p2, Lm1/y0;->a:I

    .line 6
    .line 7
    iget p4, p2, Lm1/y0;->b:I

    .line 8
    .line 9
    new-instance v0, LS/E0;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p0, v1, p2}, LS/E0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 16
    .line 17
    invoke-interface {p1, p3, p4, p0, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
