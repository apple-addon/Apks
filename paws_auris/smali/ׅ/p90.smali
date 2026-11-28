.class public Lׅ/p90;
.super Lׅ/h5;
.source "_"


# instance fields
.field public final P:F

.field public final p:Lkotlin/jvm/functions/Function1;

.field public final О:D

.field public final р:F


# direct methods
.method public constructor <init>(FFLkotlin/jvm/functions/Function1;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lׅ/h5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 3
    .line 4
    .line 5
    iput p1, p0, Lׅ/p90;->P:F

    .line 6
    .line 7
    iput p2, p0, Lׅ/p90;->р:F

    .line 8
    .line 9
    iput-object p3, p0, Lׅ/p90;->p:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    float-to-double p2, p2

    .line 12
    float-to-double v0, p1

    .line 13
    sub-double/2addr p2, v0

    .line 14
    iput-wide p2, p0, Lׅ/p90;->О:D

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/p90;->P:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    iget-wide v2, p0, Lׅ/p90;->О:D

    .line 5
    .line 6
    mul-double v2, v2, p1

    .line 7
    .line 8
    add-double/2addr v2, v0

    .line 9
    double-to-float p1, v2

    .line 10
    iget-object p2, p0, Lׅ/p90;->p:Lkotlin/jvm/functions/Function1;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public А(Z)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/p90;->р:F

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lׅ/p90;->p:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method
