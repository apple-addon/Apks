.class Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ListViewItemClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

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
    .locals 0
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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$800(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p3}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->getItemViewType(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$800(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    if-ne p1, p2, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 21
    .line 22
    invoke-static {p1, p3}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1500(Lcom/auraudio/music/dingfang/ClassifyActivity;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
