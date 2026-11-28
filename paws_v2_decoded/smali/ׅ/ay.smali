.class public final Lׅ/ay;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final Х:I


# instance fields
.field public final A:I

.field public final B:I

.field public final А:I

.field public final В:Z

.field public final х:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide v0, 0x4014666666666667L    # 5.1000000000000005

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    long-to-int v1, v0

    .line 11
    sput v1, Lׅ/ay;->Х:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 5

    .line 1
    const v0, 0x7f010a23

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p1, v0, v1}, Lׅ/vp0;->R(Landroid/content/Context;IZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const v2, 0x7f010a22

    .line 10
    .line 11
    .line 12
    invoke-static {p1, v2}, Lׅ/vp0;->Q(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    iget v2, v2, Landroid/util/TypedValue;->data:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    :goto_0
    const v3, 0x7f010a21

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v3}, Lׅ/vp0;->Q(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    iget v3, v3, Landroid/util/TypedValue;->data:I

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 v3, 0x0

    .line 35
    :goto_1
    const v4, 0x7f0109a9

    .line 36
    .line 37
    .line 38
    invoke-static {p1, v4}, Lׅ/vp0;->Q(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    iget v1, v4, Landroid/util/TypedValue;->data:I

    .line 45
    .line 46
    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 55
    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-boolean v0, p0, Lׅ/ay;->В:Z

    .line 60
    .line 61
    iput v2, p0, Lׅ/ay;->B:I

    .line 62
    .line 63
    iput v3, p0, Lׅ/ay;->А:I

    .line 64
    .line 65
    iput v1, p0, Lׅ/ay;->A:I

    .line 66
    .line 67
    iput p1, p0, Lׅ/ay;->х:F

    .line 68
    .line 69
    return-void
.end method
