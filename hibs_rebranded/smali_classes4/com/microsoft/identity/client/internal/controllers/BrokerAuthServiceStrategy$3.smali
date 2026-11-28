.class Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->acquireTokenSilent(Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;Ljava/lang/String;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation<",
        "Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;

.field final synthetic val$negotiatedBrokerProtocolVersion:Ljava/lang/String;

.field final synthetic val$parameters:Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;->this$0:Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;->val$parameters:Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;->val$negotiatedBrokerProtocolVersion:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getOperationName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ":acquireTokenSilentWithAuthService"

    .line 2
    .line 3
    return-object v0
.end method

.method public perform(Lcom/microsoft/identity/client/IMicrosoftAuthService;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;,
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;->this$0:Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;

    iget-object v0, v0, Lcom/microsoft/identity/client/internal/controllers/BrokerBaseStrategy;->mRequestAdapter:Lcom/microsoft/identity/common/internal/request/MsalBrokerRequestAdapter;

    iget-object v1, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;->val$parameters:Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;

    iget-object v2, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;->val$negotiatedBrokerProtocolVersion:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lcom/microsoft/identity/common/internal/request/MsalBrokerRequestAdapter;->getRequestBundleForAcquireTokenSilent(Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    .line 3
    const-string v1, "common.broker.protocol.version.name"

    iget-object v2, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;->val$negotiatedBrokerProtocolVersion:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object v1, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;->this$0:Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;

    iget-object v1, v1, Lcom/microsoft/identity/client/internal/controllers/BrokerBaseStrategy;->mResultAdapter:Lcom/microsoft/identity/common/internal/result/MsalBrokerResultAdapter;

    .line 5
    invoke-interface {p1, v0}, Lcom/microsoft/identity/client/IMicrosoftAuthService;->acquireTokenSilently(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p1

    .line 6
    invoke-virtual {v1, p1}, Lcom/microsoft/identity/common/internal/result/MsalBrokerResultAdapter;->getAcquireTokenResultFromResultBundle(Landroid/os/Bundle;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic perform(Lcom/microsoft/identity/client/IMicrosoftAuthService;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;,
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;->perform(Lcom/microsoft/identity/client/IMicrosoftAuthService;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;

    move-result-object p1

    return-object p1
.end method
