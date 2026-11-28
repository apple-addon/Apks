.class public Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/H;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$TrackMediaList;
    }
.end annotation


# static fields
.field static final AUTHORITY:Ljava/lang/String; = "https://login.microsoftonline.com/common"


# instance fields
.field private currentState:I

.field private currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

.field private mAccount:Lcom/microsoft/identity/client/IAccount;

.field private mActivity:Landroid/app/Activity;

.field private mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

.field private mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

.field mFirstAccount:Lcom/microsoft/identity/client/IAccount;

.field private mMap_OffsetCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mMap_PositionCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field mSingleAccountApp:Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;

.field private mTrackFileIndex:I

.field private mView:Lt5/H$a;

.field private final onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

.field private playfirstAudioTrackDialog:LP6/r1;

.field private tracks:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentState:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 13
    .line 14
    new-instance v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mSingleAccountApp:Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mFirstAccount:Lcom/microsoft/identity/client/IAccount;

    .line 25
    .line 26
    new-instance v0, Lcom/auraudio/music/Presenter/m2;

    .line 27
    .line 28
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/m2;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->lambda$initOneDrive$1()V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/tools/BatchModeTool;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/microsoft/identity/client/exception/MsalException;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->displayError(Lcom/microsoft/identity/client/exception/MsalException;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/microsoft/identity/client/IAccount;)Lcom/microsoft/identity/client/IAccount;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mAccount:Lcom/microsoft/identity/client/IAccount;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->showToastOnSignOut()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->refreshFileExplorerToRoot()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/microsoft/identity/client/IAuthenticationResult;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->callGraphAPI(Lcom/microsoft/identity/client/IAuthenticationResult;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->doSignIn()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mTrackFileIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$402(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mTrackFileIndex:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$502(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentState:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Landroid/util/SparseArray;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->updateTrackList(Landroid/util/SparseArray;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)LP6/r1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->playfirstAudioTrackDialog:LP6/r1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;LP6/r1;)LP6/r1;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->playfirstAudioTrackDialog:LP6/r1;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->updateFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->lambda$init$2(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->lambda$init$3(Landroid/view/View;)V

    return-void
.end method

.method private callGraphAPI(Lcom/microsoft/identity/client/IAuthenticationResult;)V
    .locals 0

    return-void
.end method

.method private checkIsFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method private checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsTrackFile(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->lambda$initOneDrive$0()V

    return-void
.end method

.method private displayError(Lcom/microsoft/identity/client/exception/MsalException;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/microsoft/identity/client/exception/MsalException;->getMessage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private doLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    return-void
.end method

.method private doSignIn()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mSingleAccountApp:Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getScopes()[Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getAuthInteractiveCallback()Lcom/microsoft/identity/client/AuthenticationCallback;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-interface {v0, v1, v4, v2, v3}, Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;->signIn(Landroid/app/Activity;Ljava/lang/String;[Ljava/lang/String;Lcom/microsoft/identity/client/AuthenticationCallback;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->lambda$new$4(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method private getAuthInteractiveCallback()Lcom/microsoft/identity/client/AuthenticationCallback;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private getAuthSilentCallback()Lcom/microsoft/identity/client/SilentAuthenticationCallback;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$10;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$10;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getFirstPositionInCache()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Integer;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method private getOffsetInCache()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Integer;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method private getScopes()[Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "Files.Read"

    .line 2
    .line 3
    const-string v1, "Files.ReadWrite.All"

    .line 4
    .line 5
    const-string v2, "User.Read"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method private init()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/i2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/i2;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    throw v0
.end method

.method private initData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->checkIsLogin(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->readHistoryPath()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 15
    .line 16
    invoke-interface {v0}, Lt5/H$a;->B()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->initOneDrive()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private initExplorer()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "media_explorer"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->hasFeature(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->registerExplorerListener()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method private initOneDrive()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/l2;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/l2;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->init(LX6/a$d;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$7;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$7;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 18
    .line 19
    .line 20
    const v2, 0x7f120002

    .line 21
    .line 22
    .line 23
    invoke-static {v0, v2, v1}, Lcom/microsoft/identity/client/PublicClientApplication;->createSingleAccountPublicClientApplication(Landroid/content/Context;ILcom/microsoft/identity/client/IPublicClientApplication$ISingleAccountApplicationCreatedListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private synthetic lambda$init$2(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mSingleAccountApp:Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getScopes()[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getAuthInteractiveCallback()Lcom/microsoft/identity/client/AuthenticationCallback;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {p1, v0, v1, v2}, Lcom/microsoft/identity/client/IPublicClientApplication;->acquireToken(Landroid/app/Activity;[Ljava/lang/String;Lcom/microsoft/identity/client/AuthenticationCallback;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic lambda$init$3(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mSingleAccountApp:Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getScopes()[Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "https://login.microsoftonline.com/common"

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getAuthSilentCallback()Lcom/microsoft/identity/client/SilentAuthenticationCallback;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {p1, v0, v1, v2}, Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;->acquireTokenSilentAsync([Ljava/lang/String;Ljava/lang/String;Lcom/microsoft/identity/client/SilentAuthenticationCallback;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic lambda$initOneDrive$0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    const v1, 0x7f1304a2

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private synthetic lambda$initOneDrive$1()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/Presenter/k2;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/k2;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 31
    .line 32
    invoke-interface {v0}, Lt5/H$a;->A()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :catch_0
    move-exception v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    return-void

    .line 39
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    :goto_2
    :try_start_1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->doAuth()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 43
    .line 44
    .line 45
    goto :goto_3

    .line 46
    :catch_1
    move-exception v0

    .line 47
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :goto_3
    return-void
.end method

.method private static synthetic lambda$new$4(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->findPlayingPosition(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private loadAccount()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mSingleAccountApp:Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$8;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$8;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;->getCurrentAccountAsync(Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication$CurrentAccountCallback;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 21
    .line 22
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->play(I)V

    .line 23
    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p2, p1}, Lt5/H$a;->o(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private onClickTrackAudio(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->tracks:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->playTrack(Landroid/util/SparseArray;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private playTrack(Landroid/util/SparseArray;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;I)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setOnPlaylistChangeListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 31
    .line 32
    .line 33
    iget-object v5, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    new-instance v6, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$13;

    .line 54
    .line 55
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$13;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 56
    .line 57
    .line 58
    const/4 v3, 0x0

    .line 59
    const/4 v4, 0x0

    .line 60
    move-object v0, p2

    .line 61
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    :goto_0
    const-string p1, "###tracks is null or empty"

    .line 69
    .line 70
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private playTrackByRandom(Landroid/util/SparseArray;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_2

    .line 1
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 3
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    .line 4
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getRandomPos(I)I

    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v3

    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 11
    :cond_1
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->acquire(Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    :cond_2
    :goto_1
    return-void
.end method

.method private playTrackByRandom(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    .line 12
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    if-eqz v0, :cond_1

    .line 14
    new-instance v1, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;

    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    :cond_1
    return-void
.end method

.method private refreshFileExplorerToRoot()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaPath;

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    const-string v3, "root"

    .line 8
    .line 9
    invoke-direct {v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaPath;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private registerExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->registerMediaExplorerEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private resetRecyclerViewPosition()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/H$a;->d()Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getFirstPositionInCache()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getOffsetInCache()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->scrollToPositionWithOffset(II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private saveRecyclerViewPositionCache(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 20
    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {v1, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 29
    .line 30
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method private showToastOnSignOut()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "signOut"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private unregisterExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->removeMediaExplorerEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private updateFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/H$a;->p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 9
    .line 10
    invoke-interface {p1}, Lt5/H$a;->updateUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->resetRecyclerViewPosition()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->name()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {p1, v0}, Lt5/H$a;->h(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private updateTrackList(Landroid/util/SparseArray;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->tracks:Landroid/util/SparseArray;

    .line 2
    new-instance v0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$TrackMediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$TrackMediaList;-><init>(Landroid/util/SparseArray;)V

    iput-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    invoke-interface {p1, v0}, Lt5/H$a;->n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    invoke-interface {p1, p2}, Lt5/H$a;->h(Ljava/lang/String;)V

    return-void
.end method

.method private updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 1

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    invoke-interface {v0, p1}, Lt5/H$a;->n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    invoke-interface {p1, p2}, Lt5/H$a;->h(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public doAuth()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mSingleAccountApp:Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/H$a;->l()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mSingleAccountApp:Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$11;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$11;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;->signOut(Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication$SignOutCallback;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public getSongCount(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->getSongCount(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->k(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->onClickBackButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickBackButton()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->back()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->refresh()V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 8

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->OneDrive2:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentState:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_1

    .line 7
    .line 8
    :cond_0
    :goto_0
    move-object v7, v0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    const/4 v2, 0x2

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->TrackAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :goto_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 25
    .line 26
    invoke-interface {v0}, Lt5/H$a;->e()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 31
    .line 32
    invoke-interface {v0}, Lt5/H$a;->g()Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    new-instance v6, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$1;

    .line 37
    .line 38
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 45
    .line 46
    invoke-interface {v0}, Lt5/H$a;->updateUI()V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 50
    .line 51
    const/16 v1, 0x8

    .line 52
    .line 53
    invoke-interface {v0, v1}, Lt5/H$a;->i(I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public onClickCloseButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->onItemLongClick(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onClickPlayAllMusicButton()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->tracks:Landroid/util/SparseArray;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->playTrackByRandom(Landroid/util/SparseArray;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 15
    .line 16
    invoke-static {v1, v2, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRamdomForFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, -0x1

    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/lit8 v0, v0, -0x1

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getRandomPos(I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 52
    .line 53
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->playTrackByRandom(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 68
    .line 69
    const v2, 0x7f13047e

    .line 70
    .line 71
    .line 72
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method public onClickPlayRandomButton()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->nextPlayMode()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->unregisterExplorerListener()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/H$a;->b(I)V

    :cond_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/BatchModeTool;->toggleBatchSelec(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentState:I

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    if-ne p1, v0, :cond_3

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->checkIsFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->onClickTrackAudio(I)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    const/16 v2, 0x1e

    .line 28
    .line 29
    invoke-static {v0, v1, p2, v2, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 36
    .line 37
    const/4 v1, 0x7

    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-static {p1, v0, p2, v1, v2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    return-void
.end method

.method public onListViewScrolledBottom()V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "path"

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getListFilesResponse(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;)LV6/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public onLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->doLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onLongClickInInvalidPosition()V
    .locals 0

    return-void
.end method

.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->getPosition(Landroid/view/View;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->saveRecyclerViewPositionCache(II)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method

.method public onStop()V
    .locals 0

    return-void
.end method

.method public refreshFileExplorer()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->initData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public setView(Lt5/H$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mView:Lt5/H$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->initExplorer()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->initData()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->registerEventBus()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public showTracksDialog()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 4
    .line 5
    new-instance v2, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$12;

    .line 6
    .line 7
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$12;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
