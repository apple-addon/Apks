.class Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/client/IPublicClientApplication$ISingleAccountApplicationCreatedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->initOneDrive()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCreated(Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->mSingleAccountApp:Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->checkIsLogin(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Lt5/H$a;->A()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->doAuth()V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public onError(Lcom/microsoft/identity/client/exception/MsalException;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/microsoft/identity/client/exception/MsalException;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
