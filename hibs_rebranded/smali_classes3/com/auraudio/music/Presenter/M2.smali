.class public final synthetic Lcom/auraudio/music/Presenter/M2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

.field public final synthetic b:Lcom/hiby/music/sdk/net/smb/SmbDevice;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/M2;->a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/M2;->b:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/M2;->c:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    return-void
.end method


# virtual methods
.method public final onItemClick(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/M2;->a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/M2;->b:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/M2;->c:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    invoke-static {v0, v1, v2, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->n(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    return-void
.end method
