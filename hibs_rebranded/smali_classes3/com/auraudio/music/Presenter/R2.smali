.class public final synthetic Lcom/auraudio/music/Presenter/R2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;


# direct methods
.method public synthetic constructor <init>(LP6/A;Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/R2;->a:LP6/A;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/R2;->b:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Presenter/R2;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/Presenter/R2;->d:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/R2;->a:LP6/A;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/R2;->b:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/R2;->c:Ljava/util/List;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/R2;->d:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    move-object v4, p1

    move-object v5, p2

    move v6, p3

    move-wide v7, p4

    invoke-static/range {v0 .. v8}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->g(LP6/A;Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method
