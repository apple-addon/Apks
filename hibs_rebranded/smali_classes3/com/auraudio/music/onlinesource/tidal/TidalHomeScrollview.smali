.class public Lcom/auraudio/music/onlinesource/tidal/TidalHomeScrollview;
.super Landroid/widget/HorizontalScrollView;
.source "SourceFile"


# instance fields
.field public a:F

.field public b:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 2
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalHomeScrollview;->a:F

    .line 3
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalHomeScrollview;->b:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalHomeScrollview;->a:F

    .line 6
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalHomeScrollview;->b:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalHomeScrollview;->a:F

    .line 9
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalHomeScrollview;->b:F

    return-void
.end method


# virtual methods
.method public canScrollHorizontally(I)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method
