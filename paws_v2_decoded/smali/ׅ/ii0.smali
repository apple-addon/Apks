.class public final Lׅ/ii0;
.super Lׅ/e5;
.source "_"


# instance fields
.field public O:F

.field public P:F

.field public final synthetic o:Lcom/maxmpz/widget/player/KnobLabelAndValue;

.field public p:F

.field public О:F

.field public о:F

.field public р:F


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/KnobLabelAndValue;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ii0;->o:Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/ii0;->P:F

    .line 2
    .line 3
    float-to-double v1, v0

    .line 4
    iget v3, p0, Lׅ/ii0;->р:F

    .line 5
    .line 6
    sub-float/2addr v3, v0

    .line 7
    float-to-double v3, v3

    .line 8
    mul-double v3, v3, p1

    .line 9
    .line 10
    add-double/2addr v3, v1

    .line 11
    double-to-float v0, v3

    .line 12
    iget-object v1, p0, Lׅ/ii0;->o:Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 13
    .line 14
    iput v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->С:F

    .line 15
    .line 16
    double-to-float p1, p1

    .line 17
    iget p2, p0, Lׅ/ii0;->p:F

    .line 18
    .line 19
    iget v0, p0, Lׅ/ii0;->О:F

    .line 20
    .line 21
    invoke-static {p1, p2, v0}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    iput p2, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->c:F

    .line 26
    .line 27
    iget p2, p0, Lׅ/ii0;->O:F

    .line 28
    .line 29
    iget v0, p0, Lׅ/ii0;->о:F

    .line 30
    .line 31
    invoke-static {p1, p2, v0}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iput p1, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->с:F

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 38
    .line 39
    .line 40
    return-void
.end method
