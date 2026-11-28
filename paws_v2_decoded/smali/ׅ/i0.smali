.class public Lׅ/i0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:F

.field public X:F

.field public x:I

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
    iput v0, p0, Lׅ/i0;->В:F

    .line 7
    .line 8
    iput v0, p0, Lׅ/i0;->B:F

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    iput v1, p0, Lׅ/i0;->А:I

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    iput v1, p0, Lׅ/i0;->A:I

    .line 15
    .line 16
    const/high16 v1, -0x40800000    # -1.0f

    .line 17
    .line 18
    iput v1, p0, Lׅ/i0;->х:F

    .line 19
    .line 20
    iput v0, p0, Lׅ/i0;->X:F

    .line 21
    .line 22
    return-void
.end method
