.class Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MOnItemClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MOnItemClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$700(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lorg/json/JSONObject;

    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 21
    .line 22
    new-instance p3, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;

    .line 23
    .line 24
    invoke-direct {p3, p1}, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;-><init>(Lorg/json/JSONObject;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p2, p3}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1400(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Lcom/auraudio/music/dingfang/CollectionAlbumInfo;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
