.class public final Lׅ/dh0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:F

.field public B:F

.field public X:F

.field public x:Z

.field public А:F

.field public final В:Lׅ/fj;

.field public Х:Z

.field public х:J


# direct methods
.method public constructor <init>(Lׅ/fj;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/dh0;->В:Lׅ/fj;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В(FFFZ)V
    .locals 2

    .line 1
    iput p1, p0, Lׅ/dh0;->А:F

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    cmpg-float v1, p3, v0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const/4 p3, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    div-float p3, p1, p3

    .line 11
    .line 12
    :goto_0
    invoke-static {p2, p3}, Ljava/lang/Math;->max(FF)F

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iput p2, p0, Lׅ/dh0;->B:F

    .line 17
    .line 18
    const/high16 p3, 0x43fa0000    # 500.0f

    .line 19
    .line 20
    mul-float p2, p2, p3

    .line 21
    .line 22
    const/high16 p3, 0x3f800000    # 1.0f

    .line 23
    .line 24
    div-float/2addr p3, p2

    .line 25
    iput p3, p0, Lׅ/dh0;->A:F

    .line 26
    .line 27
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide p2

    .line 31
    iput-wide p2, p0, Lׅ/dh0;->х:J

    .line 32
    .line 33
    const/4 p2, 0x0

    .line 34
    iput-boolean p2, p0, Lׅ/dh0;->Х:Z

    .line 35
    .line 36
    if-eqz p4, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    :goto_1
    iput p1, p0, Lׅ/dh0;->X:F

    .line 41
    .line 42
    iput-boolean p4, p0, Lׅ/dh0;->x:Z

    .line 43
    .line 44
    return-void
.end method
