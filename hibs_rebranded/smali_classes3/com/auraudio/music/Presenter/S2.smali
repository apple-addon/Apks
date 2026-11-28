.class public final synthetic Lcom/auraudio/music/Presenter/S2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

.field public final synthetic b:LP6/A;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

.field public final synthetic d:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/S2;->a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/S2;->b:LP6/A;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Presenter/S2;->c:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/Presenter/S2;->d:Landroid/content/Context;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/S2;->a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/S2;->b:LP6/A;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/S2;->c:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/S2;->d:Landroid/content/Context;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->q(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/content/Context;Landroid/view/View;)V

    return-void
.end method
