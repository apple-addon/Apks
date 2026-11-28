.class public final Lׅ/v82;
.super Lׅ/sq;
.source "_"


# direct methods
.method public constructor <init>(IZ)V
    .locals 14

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    move-wide v6, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-wide v6, v0

    .line 10
    :goto_0
    if-eqz p2, :cond_1

    .line 11
    .line 12
    move-wide v10, v2

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    move-wide v10, v0

    .line 15
    :goto_1
    const v12, 0x7f080264

    .line 16
    .line 17
    .line 18
    const/4 v13, 0x0

    .line 19
    const-wide/high16 v8, 0x4059000000000000L    # 100.0

    .line 20
    .line 21
    move-object v4, p0

    .line 22
    move v5, p1

    .line 23
    invoke-direct/range {v4 .. v13}, Lׅ/sq;-><init>(IDDDII)V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final B(D)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/v82;->P(D)D

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public final P(D)D
    .locals 10

    .line 1
    iget-wide v6, p0, Lׅ/sq;->K:D

    .line 2
    .line 3
    iget-wide v8, p0, Lׅ/sq;->H:D

    .line 4
    .line 5
    iget-wide v2, p0, Lׅ/sq;->A:D

    .line 6
    .line 7
    iget-wide v4, p0, Lׅ/sq;->X:D

    .line 8
    .line 9
    move-wide v0, p1

    .line 10
    invoke-static/range {v0 .. v9}, Lcom/maxmpz/utils/Utils;->р(DDDDD)D

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    return-wide p1
.end method

.method public final x(D)D
    .locals 0

    .line 1
    return-wide p1
.end method

.method public final В(D)D
    .locals 10

    .line 1
    iget-wide v2, p0, Lׅ/sq;->A:D

    .line 2
    .line 3
    iget-wide v4, p0, Lׅ/sq;->X:D

    .line 4
    .line 5
    cmpg-double v0, v2, v4

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-wide/high16 p1, 0x7ff8000000000000L    # Double.NaN

    .line 10
    .line 11
    return-wide p1

    .line 12
    :cond_0
    iget-wide v6, p0, Lׅ/sq;->K:D

    .line 13
    .line 14
    iget-wide v8, p0, Lׅ/sq;->H:D

    .line 15
    .line 16
    move-wide v0, p1

    .line 17
    invoke-static/range {v0 .. v9}, Lcom/maxmpz/utils/Utils;->Н(DDDDD)D

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    return-wide p1
.end method

.method public final Р(DZ)D
    .locals 0

    .line 1
    return-wide p1
.end method
