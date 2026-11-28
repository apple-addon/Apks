.class public Lcom/auraudio/music/ui/widgets/PlayPositioningView$a;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/widgets/PlayPositioningView;->getRecyclerScrollListener()Landroidx/recyclerview/widget/RecyclerView$t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/PlayPositioningView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$a;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$t;->onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$a;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->c(Lcom/auraudio/music/ui/widgets/PlayPositioningView;)Landroidx/recyclerview/widget/RecyclerView$t;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$a;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->c(Lcom/auraudio/music/ui/widgets/PlayPositioningView;)Landroidx/recyclerview/widget/RecyclerView$t;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$t;->onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x2

    .line 22
    if-eq p2, p1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$a;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->n()V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method
