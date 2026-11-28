.class Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/client/AuthenticationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getAuthInteractiveCallback()Lcom/microsoft/identity/client/AuthenticationCallback;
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/H$a;->k()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lt5/H$a;->A()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onError(Lcom/microsoft/identity/client/exception/MsalException;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/client/exception/MsalException;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 6
    .line 7
    invoke-static {v1, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/microsoft/identity/client/exception/MsalException;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, Lt5/H$a;->k()V

    .line 17
    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const-string p1, "Sdk cancelled"

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public onSuccess(Lcom/microsoft/identity/client/IAuthenticationResult;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 6
    .line 7
    invoke-interface {p1}, Lcom/microsoft/identity/client/IAuthenticationResult;->getAccessToken()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->saveLastTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$1300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
