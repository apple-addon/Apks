.class public final Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2ProviderCover;
.super Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;
.source "_"


# static fields
.field public static final c:Lׅ/y3;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/y3;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v2, v1}, Lׅ/y3;-><init>(BI)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2ProviderCover;->c:Lׅ/y3;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final O(Landroid/content/Context;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-static {p1}, Lׅ/r92;->В(Landroid/content/Context;)Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final j(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;)I
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->j(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v0, 0x1f

    .line 8
    .line 9
    if-lt p3, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 20
    .line 21
    const/high16 p3, 0x41000000    # 8.0f

    .line 22
    .line 23
    mul-float p1, p1, p3

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const p1, 0x7f0d0345

    .line 30
    .line 31
    .line 32
    const p3, 0x7f0d0346

    .line 33
    .line 34
    .line 35
    const v0, 0x7f0d0343

    .line 36
    .line 37
    .line 38
    const v1, 0x7f0d0344

    .line 39
    .line 40
    .line 41
    filled-new-array {v0, v1, p1, p3}, [I

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 p3, 0x0

    .line 46
    :goto_0
    const/4 v0, 0x4

    .line 47
    if-ge p3, v0, :cond_0

    .line 48
    .line 49
    aget v1, p1, p3

    .line 50
    .line 51
    const/high16 v0, 0x42400000    # 48.0f

    .line 52
    .line 53
    const/4 v3, 0x1

    .line 54
    invoke-virtual {p4, v1, v0, v3}, Landroid/widget/RemoteViews;->setViewLayoutWidth(IFI)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p4, v1, v0, v3}, Landroid/widget/RemoteViews;->setViewLayoutHeight(IFI)V

    .line 58
    .line 59
    .line 60
    move v3, v2

    .line 61
    move v4, v2

    .line 62
    move v5, v2

    .line 63
    move-object v0, p4

    .line 64
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 p3, p3, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    return p2
.end method

.method public final К()Ljava/lang/Class;
    .locals 1

    .line 1
    const-class v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2ConfigureCover;

    .line 2
    .line 3
    return-object v0
.end method

.method public final р()Lׅ/y3;
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2ProviderCover;->c:Lׅ/y3;

    .line 2
    .line 3
    return-object v0
.end method
