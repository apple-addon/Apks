.class final Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->returnCommandResult(Lcom/microsoft/identity/common/internal/commands/BaseCommand;Lcom/microsoft/identity/common/internal/controllers/CommandResult;Landroid/os/Handler;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field final synthetic val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

.field final synthetic val$result:Lcom/microsoft/identity/common/internal/controllers/CommandResult;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/common/internal/controllers/CommandResult;Lcom/microsoft/identity/common/internal/commands/BaseCommand;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$3;->val$result:Lcom/microsoft/identity/common/internal/controllers/CommandResult;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$3;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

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
    sget-object v0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$5;->$SwitchMap$com$microsoft$identity$common$internal$controllers$CommandResult$ResultStatus:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$3;->val$result:Lcom/microsoft/identity/common/internal/controllers/CommandResult;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/controllers/CommandResult;->getStatus()Lcom/microsoft/identity/common/internal/controllers/CommandResult$ResultStatus;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    aget v0, v0, v1

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$3;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getCallback()Lcom/microsoft/identity/common/internal/commands/CommandCallback;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Lcom/microsoft/identity/common/internal/commands/CommandCallback;->onCancel()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$3;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getCallback()Lcom/microsoft/identity/common/internal/commands/CommandCallback;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$3;->val$result:Lcom/microsoft/identity/common/internal/controllers/CommandResult;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/controllers/CommandResult;->getResult()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v0, v1}, Lcom/microsoft/identity/common/internal/controllers/TaskCompletedCallback;->onTaskCompleted(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$3;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getCallback()Lcom/microsoft/identity/common/internal/commands/CommandCallback;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$3;->val$result:Lcom/microsoft/identity/common/internal/controllers/CommandResult;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/controllers/CommandResult;->getResult()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v0, v1}, Lcom/microsoft/identity/common/internal/controllers/TaskCompletedCallbackWithError;->onError(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    return-void
.end method
