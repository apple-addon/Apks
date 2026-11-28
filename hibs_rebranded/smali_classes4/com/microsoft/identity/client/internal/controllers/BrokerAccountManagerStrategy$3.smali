.class Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->acquireTokenSilent(Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;Ljava/lang/String;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo<",
        "Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;",
        "Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;

.field final synthetic val$negotiatedBrokerProtocolVersion:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;->this$0:Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;->val$negotiatedBrokerProtocolVersion:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getMethodName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ":acquireTokenSilentWithAccountManager"

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getRequestBundle(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;)Landroid/os/Bundle;
    .locals 0

    .line 1
    check-cast p1, Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;

    invoke-virtual {p0, p1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;->getRequestBundle(Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;)Landroid/os/Bundle;

    move-result-object p1

    return-object p1
.end method

.method public getRequestBundle(Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;)Landroid/os/Bundle;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;->this$0:Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;

    iget-object v0, v0, Lcom/microsoft/identity/client/internal/controllers/BrokerBaseStrategy;->mRequestAdapter:Lcom/microsoft/identity/common/internal/request/MsalBrokerRequestAdapter;

    iget-object v1, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;->val$negotiatedBrokerProtocolVersion:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Lcom/microsoft/identity/common/internal/request/MsalBrokerRequestAdapter;->getRequestBundleForAcquireTokenSilent(Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    .line 3
    const-string v0, "com.microsoft.broker_accountmanager_operation_key"

    const-string v1, "ACQUIRE_TOKEN_SILENT"

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    const-string v0, "common.broker.protocol.version.name"

    iget-object v1, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;->val$negotiatedBrokerProtocolVersion:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1
.end method

.method public getResultFromBundle(Landroid/os/Bundle;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;->this$0:Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;

    iget-object v0, v0, Lcom/microsoft/identity/client/internal/controllers/BrokerBaseStrategy;->mResultAdapter:Lcom/microsoft/identity/common/internal/result/MsalBrokerResultAdapter;

    invoke-virtual {v0, p1}, Lcom/microsoft/identity/common/internal/result/MsalBrokerResultAdapter;->getAcquireTokenResultFromResultBundle(Landroid/os/Bundle;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getResultFromBundle(Landroid/os/Bundle;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;->getResultFromBundle(Landroid/os/Bundle;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;

    move-result-object p1

    return-object p1
.end method
