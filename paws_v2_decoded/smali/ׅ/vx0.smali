.class public final Lׅ/vx0;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic O:Lׅ/wx0;

.field public P:I

.field public p:Ljava/lang/String;

.field public О:I

.field public р:I


# direct methods
.method public constructor <init>(Lׅ/wx0;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lׅ/vx0;->O:Lׅ/wx0;

    .line 2
    .line 3
    new-instance p1, Landroid/view/animation/DecelerateInterpolator;

    .line 4
    .line 5
    const/high16 v0, 0x40800000    # 4.0f

    .line 6
    .line 7
    invoke-direct {p1, v0}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 11
    .line 12
    .line 13
    const/high16 p1, -0x80000000

    .line 14
    .line 15
    iput p1, p0, Lׅ/vx0;->О:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/vx0;->P:I

    .line 2
    .line 3
    int-to-double v1, v0

    .line 4
    iget v3, p0, Lׅ/vx0;->р:I

    .line 5
    .line 6
    sub-int/2addr v3, v0

    .line 7
    int-to-double v3, v3

    .line 8
    mul-double v3, v3, p1

    .line 9
    .line 10
    add-double/2addr v3, v1

    .line 11
    invoke-static {v3, v4}, Lkotlin/math/MathKt;->B(D)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget p2, p0, Lׅ/vx0;->О:I

    .line 16
    .line 17
    if-eq p1, p2, :cond_0

    .line 18
    .line 19
    iput p1, p0, Lׅ/vx0;->О:I

    .line 20
    .line 21
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, Lׅ/vx0;->O:Lׅ/wx0;

    .line 30
    .line 31
    invoke-virtual {v0, p2, p1}, Lׅ/wx0;->Y(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final А(Z)V
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/vx0;->p:Ljava/lang/String;

    .line 2
    .line 3
    iget v0, p0, Lׅ/vx0;->р:I

    .line 4
    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lׅ/vx0;->O:Lׅ/wx0;

    .line 10
    .line 11
    invoke-virtual {v1, p1, v0}, Lׅ/wx0;->Y(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final Р()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vx0;->O:Lׅ/wx0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 4
    .line 5
    if-ne v1, p0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, v0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 9
    .line 10
    :cond_0
    return-void
.end method
