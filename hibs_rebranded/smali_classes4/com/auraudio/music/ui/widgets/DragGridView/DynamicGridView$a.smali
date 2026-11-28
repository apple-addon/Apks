.class public Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;->a:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;->a:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->W()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;->a:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;->a:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/widget/AdapterView$OnItemClickListener;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$a;->a:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->d(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/widget/AdapterView$OnItemClickListener;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    move-object v2, p1

    .line 32
    move-object v3, p2

    .line 33
    move v4, p3

    .line 34
    move-wide v5, p4

    .line 35
    invoke-interface/range {v1 .. v6}, Landroid/widget/AdapterView$OnItemClickListener;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method
