.class final Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->beginInteractive(Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field final synthetic val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

.field final synthetic val$localBroadcastManager:LK0/a;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;LK0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$localBroadcastManager:LK0/a;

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
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getParameters()Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getCorrelationId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->initializeDiagnosticContext(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getParameters()Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->setCorrelationId(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->getInstance()Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->initTelemetryForCommand(Lcom/microsoft/identity/common/internal/commands/BaseCommand;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->getInstance()Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getPublicApiId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->emitApiId(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getParameters()Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    instance-of v1, v1, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;

    .line 53
    .line 54
    if-eqz v1, :cond_0

    .line 55
    .line 56
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getParameters()Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;

    .line 63
    .line 64
    const-string v2, ":beginInteractive"

    .line 65
    .line 66
    invoke-static {v2, v1}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$700(Ljava/lang/String;Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    new-instance v1, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4$1;

    .line 70
    .line 71
    invoke-direct {v1, p0}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4$1;-><init>(Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;)V

    .line 72
    .line 73
    .line 74
    new-instance v2, Landroid/os/Handler;

    .line 75
    .line 76
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 81
    .line 82
    .line 83
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$localBroadcastManager:LK0/a;

    .line 84
    .line 85
    new-instance v4, Landroid/content/IntentFilter;

    .line 86
    .line 87
    const-string v5, "return_interactive_request_result"

    .line 88
    .line 89
    invoke-direct {v4, v5}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v1, v4}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 93
    .line 94
    .line 95
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 96
    .line 97
    invoke-static {v3}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$902(Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;)Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 98
    .line 99
    .line 100
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 101
    .line 102
    invoke-static {v3}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$200(Lcom/microsoft/identity/common/internal/commands/BaseCommand;)Lcom/microsoft/identity/common/internal/controllers/CommandResult;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    const/4 v4, 0x0

    .line 107
    invoke-static {v4}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$902(Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;)Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 108
    .line 109
    .line 110
    iget-object v4, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$localBroadcastManager:LK0/a;

    .line 111
    .line 112
    invoke-virtual {v4, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->getInstance()Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    iget-object v4, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 120
    .line 121
    invoke-virtual {v1, v4, v3}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->flush(Lcom/microsoft/identity/common/internal/commands/BaseCommand;Lcom/microsoft/identity/common/internal/controllers/CommandResult;)V

    .line 122
    .line 123
    .line 124
    invoke-static {}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->getInstance()Lcom/microsoft/identity/common/internal/telemetry/Telemetry;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v1, v0}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->flush(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->val$command:Lcom/microsoft/identity/common/internal/commands/InteractiveTokenCommand;

    .line 132
    .line 133
    invoke-static {v0, v3, v2}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$600(Lcom/microsoft/identity/common/internal/commands/BaseCommand;Lcom/microsoft/identity/common/internal/controllers/CommandResult;Landroid/os/Handler;)V

    .line 134
    .line 135
    .line 136
    return-void
.end method
