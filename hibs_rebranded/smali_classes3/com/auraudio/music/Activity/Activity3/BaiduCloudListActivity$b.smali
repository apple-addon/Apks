.class public Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK6/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->D3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)Z
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->z3(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onItemLongClick(Landroid/view/View;I)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public b(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->z3(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onItemClick(Landroid/view/View;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
