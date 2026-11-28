.class public Lׅ/f0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:F

.field public B:F

.field public А:I

.field public В:F

.field public Х:F

.field public х:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput v0, p0, Lׅ/f0;->В:F

    .line 7
    .line 8
    iput v0, p0, Lׅ/f0;->B:F

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    iput v1, p0, Lׅ/f0;->А:I

    .line 12
    .line 13
    const/high16 v1, -0x40800000    # -1.0f

    .line 14
    .line 15
    iput v1, p0, Lׅ/f0;->A:F

    .line 16
    .line 17
    iput v0, p0, Lׅ/f0;->Х:F

    .line 18
    .line 19
    return-void
.end method
