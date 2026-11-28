.class public Lcom/auraudio/music/ui/view/PointerTable$a;
.super Landroid/graphics/Canvas;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/view/PointerTable;->g(IIILcom/auraudio/music/ui/view/PointerTable$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/ui/view/PointerTable$c;

.field public final synthetic d:Lcom/auraudio/music/ui/view/PointerTable;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/PointerTable;IILcom/auraudio/music/ui/view/PointerTable$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/PointerTable$a;->d:Lcom/auraudio/music/ui/view/PointerTable;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/view/PointerTable$a;->a:I

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/view/PointerTable$a;->b:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/ui/view/PointerTable$a;->c:Lcom/auraudio/music/ui/view/PointerTable$c;

    .line 8
    .line 9
    invoke-direct {p0}, Landroid/graphics/Canvas;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/PointerTable$a;->c:Lcom/auraudio/music/ui/view/PointerTable$c;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/ui/view/PointerTable$c;->a(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/PointerTable$a;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public getWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/PointerTable$a;->a:I

    .line 2
    .line 3
    return v0
.end method
