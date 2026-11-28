.class Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient;->loadOpenIdProviderConfiguration(Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$OpenIdProviderConfigurationCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient;

.field final synthetic val$callback:Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$OpenIdProviderConfigurationCallback;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient;Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$OpenIdProviderConfigurationCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$1;->this$0:Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$1;->val$callback:Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$OpenIdProviderConfigurationCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$1;->val$callback:Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$OpenIdProviderConfigurationCallback;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$1;->this$0:Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient;->loadOpenIdProviderConfiguration()Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfiguration;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Lcom/microsoft/identity/common/internal/controllers/TaskCompletedCallback;->onTaskCompleted(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/microsoft/identity/common/exception/ServiceException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception v0

    .line 14
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$1;->val$callback:Lcom/microsoft/identity/common/internal/providers/oauth2/OpenIdProviderConfigurationClient$OpenIdProviderConfigurationCallback;

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lcom/microsoft/identity/common/internal/controllers/TaskCompletedCallbackWithError;->onError(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method
