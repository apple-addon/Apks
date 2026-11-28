.class Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->limit(Landroid/widget/AbsListView;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

.field final synthetic val$context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/LimitListViewLoadImageTool;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;->this$0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;->this$0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->mScrollListener:Landroid/widget/AbsListView$OnScrollListener;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1, p2, p3, p4}, Landroid/widget/AbsListView$OnScrollListener;->onScroll(Landroid/widget/AbsListView;III)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;->this$0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 11
    .line 12
    invoke-static {v0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->access$100(Lcom/auraudio/music/tools/LimitListViewLoadImageTool;Landroid/widget/AbsListView;III)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;->this$0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->mScrollListener:Landroid/widget/AbsListView$OnScrollListener;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, Landroid/widget/AbsListView$OnScrollListener;->onScrollStateChanged(Landroid/widget/AbsListView;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;->this$0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 11
    .line 12
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->access$000(Lcom/auraudio/music/tools/LimitListViewLoadImageTool;Landroid/widget/AbsListView;I)V

    .line 13
    .line 14
    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    if-eq p2, p1, :cond_2

    .line 19
    .line 20
    const/4 p1, 0x2

    .line 21
    if-eq p2, p1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;->val$context:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, LI2/q;->E()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;->val$context:Landroid/content/Context;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, LI2/q;->G()V

    .line 49
    .line 50
    .line 51
    :goto_0
    return-void
.end method
