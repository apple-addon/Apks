.class Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->initListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 0

    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x1

    .line 12
    sub-int/2addr p1, v0

    .line 13
    if-ne p2, p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$000(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Landroid/widget/ProgressBar;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$100(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$200(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$300(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    int-to-long v1, p2

    .line 48
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->getMenuContent(J)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 52
    .line 53
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$202(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Z)Z

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
.end method
