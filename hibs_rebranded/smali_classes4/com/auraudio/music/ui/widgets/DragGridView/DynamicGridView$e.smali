.class public Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->B(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;->b:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;->a:Landroid/view/View;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;->b:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;->b:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;->b:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;->a:Landroid/view/View;

    .line 15
    .line 16
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->v(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;->b:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->f(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$e;->b:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->n(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
