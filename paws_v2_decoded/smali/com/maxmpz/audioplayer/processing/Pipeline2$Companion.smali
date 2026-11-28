.class public final Lcom/maxmpz/audioplayer/processing/Pipeline2$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/maxmpz/audioplayer/processing/Pipeline2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method private final native native_calc_rg(IFFFF)I
.end method


# virtual methods
.method public final В(Lׅ/m22;)I
    .locals 6

    .line 1
    invoke-static {}, Lׅ/yn1;->С()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    iget v1, p1, Lׅ/m22;->N:I

    .line 10
    .line 11
    iget v2, p1, Lׅ/m22;->S:F

    .line 12
    .line 13
    iget v3, p1, Lׅ/m22;->T:F

    .line 14
    .line 15
    iget v4, p1, Lׅ/m22;->Q:F

    .line 16
    .line 17
    iget v5, p1, Lׅ/m22;->R:F

    .line 18
    .line 19
    move-object v0, p0

    .line 20
    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2$Companion;->native_calc_rg(IFFFF)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method
