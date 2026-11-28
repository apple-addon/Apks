.class Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MOnItemClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MOnItemClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 9
    .line 10
    invoke-static {p1, p3}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->access$1300(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;I)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 14
    .line 15
    invoke-static {p1, p3}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->access$1400(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
