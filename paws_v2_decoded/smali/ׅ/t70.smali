.class public final Lׅ/t70;
.super Lׅ/e5;
.source "_"


# instance fields
.field public P:F

.field public p:Z

.field public final synthetic О:Lcom/maxmpz/widget/player/FrequencyResponseScroller;

.field public р:F


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/FrequencyResponseScroller;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/t70;->О:Lcom/maxmpz/widget/player/FrequencyResponseScroller;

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
    .locals 4

    .line 1
    iget v0, p0, Lׅ/t70;->P:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    iget v2, p0, Lׅ/t70;->р:F

    .line 5
    .line 6
    float-to-double v2, v2

    .line 7
    mul-double v2, v2, p1

    .line 8
    .line 9
    add-double/2addr v2, v0

    .line 10
    const-wide/high16 p1, 0x3fe0000000000000L    # 0.5

    .line 11
    .line 12
    add-double/2addr v2, p1

    .line 13
    double-to-int p1, v2

    .line 14
    iget-object p2, p0, Lׅ/t70;->О:Lcom/maxmpz/widget/player/FrequencyResponseScroller;

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->B(I)V

    .line 17
    .line 18
    .line 19
    iget-boolean p1, p0, Lׅ/t70;->p:Z

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget p1, p2, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->h:I

    .line 24
    .line 25
    iput p1, p2, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->q:I

    .line 26
    .line 27
    :cond_0
    return-void
.end method
