.class public Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/view/View;

.field public final b:I

.field public final c:I

.field public final synthetic d:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;Landroid/view/View;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->d:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->a:Landroid/view/View;

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->b:I

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->c:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onPreDraw()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->d:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->d:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->b(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;I)I

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->d:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;

    .line 24
    .line 25
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {v1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->x(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;I)I

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->d:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 37
    .line 38
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->b:I

    .line 39
    .line 40
    iget v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->c:I

    .line 41
    .line 42
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;II)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->a:Landroid/view/View;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->d:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;

    .line 52
    .line 53
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 54
    .line 55
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->y(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;->d:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;

    .line 62
    .line 63
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->y(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const/4 v1, 0x4

    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    :cond_0
    const/4 v0, 0x1

    .line 74
    return v0
.end method
