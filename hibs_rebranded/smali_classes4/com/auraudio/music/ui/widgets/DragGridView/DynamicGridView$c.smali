.class public Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/TypeEvaluator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->B(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/animation/TypeEvaluator<",
        "Landroid/graphics/Rect;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$c;->a:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(FLandroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;
    .locals 5

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Rect;->left:I

    .line 4
    .line 5
    iget v2, p3, Landroid/graphics/Rect;->left:I

    .line 6
    .line 7
    invoke-virtual {p0, v1, v2, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$c;->b(IIF)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget v2, p2, Landroid/graphics/Rect;->top:I

    .line 12
    .line 13
    iget v3, p3, Landroid/graphics/Rect;->top:I

    .line 14
    .line 15
    invoke-virtual {p0, v2, v3, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$c;->b(IIF)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget v3, p2, Landroid/graphics/Rect;->right:I

    .line 20
    .line 21
    iget v4, p3, Landroid/graphics/Rect;->right:I

    .line 22
    .line 23
    invoke-virtual {p0, v3, v4, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$c;->b(IIF)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget p2, p2, Landroid/graphics/Rect;->bottom:I

    .line 28
    .line 29
    iget p3, p3, Landroid/graphics/Rect;->bottom:I

    .line 30
    .line 31
    invoke-virtual {p0, p2, p3, p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$c;->b(IIF)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-direct {v0, v1, v2, v3, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public b(IIF)I
    .locals 1

    .line 1
    int-to-float v0, p1

    sub-int/2addr p2, p1

    int-to-float p1, p2

    mul-float p3, p3, p1

    add-float/2addr v0, p3

    float-to-int p1, v0

    return p1
.end method

.method public bridge synthetic evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p2, Landroid/graphics/Rect;

    .line 2
    .line 3
    check-cast p3, Landroid/graphics/Rect;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$c;->a(FLandroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
