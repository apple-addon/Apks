.class Lcom/auraudio/music/dingfang/ClassifyActivity$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity;->initListeren()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$1;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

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
    .locals 2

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$1;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$200(Lcom/auraudio/music/dingfang/ClassifyActivity;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$1;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$300(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/ProgressBar;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/4 p2, 0x0

    .line 30
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$1;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$400(Lcom/auraudio/music/dingfang/ClassifyActivity;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAlbumListByArtistId(J)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method
