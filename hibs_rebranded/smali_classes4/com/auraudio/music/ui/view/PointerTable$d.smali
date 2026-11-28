.class public Lcom/auraudio/music/ui/view/PointerTable$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/view/PointerTable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# static fields
.field public static final e:Landroid/graphics/Region;

.field public static final f:Landroid/graphics/Region;


# instance fields
.field public final a:Landroid/graphics/Path;

.field public final b:Landroid/graphics/Paint;

.field public final c:F

.field public final d:Landroid/graphics/Rect;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Region;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/ui/view/PointerTable$d;->e:Landroid/graphics/Region;

    .line 7
    .line 8
    new-instance v0, Landroid/graphics/Region;

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    const v2, 0x7fffffff

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v1, v2, v2}, Landroid/graphics/Region;-><init>(IIII)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/auraudio/music/ui/view/PointerTable$d;->f:Landroid/graphics/Region;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(Landroid/graphics/Path;Landroid/graphics/Paint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/view/PointerTable$d;->a:Landroid/graphics/Path;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/view/PointerTable$d;->b:Landroid/graphics/Paint;

    .line 7
    .line 8
    new-instance p2, Landroid/graphics/PathMeasure;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-direct {p2, p1, v0}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Landroid/graphics/PathMeasure;->getLength()F

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iput p2, p0, Lcom/auraudio/music/ui/view/PointerTable$d;->c:F

    .line 19
    .line 20
    sget-object p2, Lcom/auraudio/music/ui/view/PointerTable$d;->e:Landroid/graphics/Region;

    .line 21
    .line 22
    sget-object v0, Lcom/auraudio/music/ui/view/PointerTable$d;->f:Landroid/graphics/Region;

    .line 23
    .line 24
    invoke-virtual {p2, p1, v0}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Landroid/graphics/Region;->getBounds()Landroid/graphics/Rect;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/auraudio/music/ui/view/PointerTable$d;->d:Landroid/graphics/Rect;

    .line 32
    .line 33
    return-void
.end method
