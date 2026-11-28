.class Lcom/microsoft/identity/client/PublicClientApplication$12$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/client/PublicClientApplication$12;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/microsoft/identity/client/PublicClientApplication$12;

.field final synthetic val$baseException:Lcom/microsoft/identity/common/exception/BaseException;

.field final synthetic val$localAuthenticationCallback:Lcom/microsoft/identity/common/internal/commands/CommandCallback;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/client/PublicClientApplication$12;Lcom/microsoft/identity/common/internal/commands/CommandCallback;Lcom/microsoft/identity/common/exception/BaseException;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/client/PublicClientApplication$12$1;->this$1:Lcom/microsoft/identity/client/PublicClientApplication$12;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/microsoft/identity/client/PublicClientApplication$12$1;->val$localAuthenticationCallback:Lcom/microsoft/identity/common/internal/commands/CommandCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/microsoft/identity/client/PublicClientApplication$12$1;->val$baseException:Lcom/microsoft/identity/common/exception/BaseException;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/client/PublicClientApplication$12$1;->val$localAuthenticationCallback:Lcom/microsoft/identity/common/internal/commands/CommandCallback;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/microsoft/identity/client/PublicClientApplication$12$1;->val$baseException:Lcom/microsoft/identity/common/exception/BaseException;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/microsoft/identity/common/internal/controllers/TaskCompletedCallbackWithError;->onError(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
