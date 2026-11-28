.class public final Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4ProviderCover;
.super Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4Provider;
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
    sput-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4ProviderCover;->c:Lׅ/y3;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4Provider;-><init>()V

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
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4Provider;->j(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 14
    .line 15
    const/high16 p3, 0x42000000    # 32.0f

    .line 16
    .line 17
    mul-float p1, p1, p3

    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    const/high16 v1, 0x1020000

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    move-object v0, p4

    .line 29
    invoke-virtual/range {v0 .. v5}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 30
    .line 31
    .line 32
    return p2
.end method

.method public final К()Ljava/lang/Class;
    .locals 1

    .line 1
    const-class v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4ConfigureCover;

    .line 2
    .line 3
    return-object v0
.end method

.method public final С()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final р()Lׅ/y3;
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4ProviderCover;->c:Lׅ/y3;

    .line 2
    .line 3
    return-object v0
.end method
