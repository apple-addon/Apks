.class Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/client/SilentAuthenticationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->getAuthSilentCallback()Lcom/microsoft/identity/client/SilentAuthenticationCallback;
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Lcom/microsoft/identity/client/exception/MsalException;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/microsoft/identity/client/exception/MsalException;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Lcom/microsoft/identity/client/IAuthenticationResult;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$1400(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/microsoft/identity/client/IAuthenticationResult;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
