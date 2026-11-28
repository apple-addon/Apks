.class public final LO0/o;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;


# instance fields
.field public L:F


# virtual methods
.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 1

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
    new-instance v0, LO0/o$a;

    .line 10
    .line 11
    invoke-direct {v0, p2, p0}, LO0/o$a;-><init>(Lm1/y0;LO0/o;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 15
    .line 16
    invoke-interface {p1, p3, p4, p0, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ZIndexModifier(zIndex="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget p0, p0, LO0/o;->L:F

    .line 9
    .line 10
    const/16 v1, 0x29

    .line 11
    .line 12
    invoke-static {v0, p0, v1}, LH/a;->e(Ljava/lang/StringBuilder;FC)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
