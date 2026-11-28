.class Lcom/auraudio/music/dingfang/bills/OrderListActivity$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/bills/OrderListActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$1;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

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
    .locals 0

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
    add-int/lit8 p1, p1, -0x1

    .line 12
    .line 13
    if-ne p2, p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$1;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$000(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$1;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 22
    .line 23
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$100(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-ge p1, p2, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$1;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$000(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    add-int/lit8 p2, p2, 0x1

    .line 36
    .line 37
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$200(Lcom/auraudio/music/dingfang/bills/OrderListActivity;I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
