.class Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/client/ISingleAccountPublicClientApplication$CurrentAccountCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->loadAccount()V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAccountChanged(Lcom/microsoft/identity/client/IAccount;Lcom/microsoft/identity/client/IAccount;)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$1200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onAccountLoaded(Lcom/microsoft/identity/client/IAccount;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lt5/H$a;->A()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->doAuth()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 19
    .line 20
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$1102(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/microsoft/identity/client/IAccount;)Lcom/microsoft/identity/client/IAccount;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onError(Lcom/microsoft/identity/client/exception/MsalException;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/microsoft/identity/client/exception/MsalException;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
