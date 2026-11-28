.class final Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->submitSilent(Lcom/microsoft/identity/common/internal/commands/BaseCommand;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field final synthetic val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/common/internal/commands/BaseCommand;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$1;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$1;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getCallback()Lcom/microsoft/identity/common/internal/commands/CommandCallback;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/microsoft/identity/common/exception/ClientException;

    .line 8
    .line 9
    const-string v2, "duplicate_command"

    .line 10
    .line 11
    const-string v3, "The same command was already received and is being processed."

    .line 12
    .line 13
    invoke-direct {v1, v2, v3}, Lcom/microsoft/identity/common/exception/ClientException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/microsoft/identity/common/internal/controllers/TaskCompletedCallbackWithError;->onError(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
