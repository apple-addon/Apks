.class public final synthetic Lcom/auraudio/music/Presenter/N2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

.field public final synthetic b:LH4/t;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LH4/t;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/N2;->a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/N2;->b:LH4/t;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Presenter/N2;->c:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onItemClick(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/N2;->a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/N2;->b:LH4/t;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/N2;->c:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    invoke-static {v0, v1, v2, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->f(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LH4/t;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    return-void
.end method
