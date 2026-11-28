.class final Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;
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
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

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
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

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
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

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
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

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
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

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
    new-instance v1, Landroid/os/Handler;

    .line 47
    .line 48
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getParameters()Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    instance-of v2, v2, Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;

    .line 62
    .line 63
    const-string v3, ":submitSilent"

    .line 64
    .line 65
    if-eqz v2, :cond_0

    .line 66
    .line 67
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getParameters()Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;

    .line 74
    .line 75
    invoke-static {v3, v2}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$000(Ljava/lang/String;Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;)V

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->getInstance()Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iget-object v4, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 83
    .line 84
    invoke-virtual {v4}, Lcom/microsoft/identity/common/internal/commands/BaseCommand;->getParameters()Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    check-cast v4, Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;

    .line 89
    .line 90
    invoke-virtual {v4}, Lcom/microsoft/identity/common/internal/commands/parameters/TokenCommandParameters;->isForceRefresh()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    invoke-virtual {v2, v4}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->emitForceRefresh(Z)V

    .line 95
    .line 96
    .line 97
    :cond_0
    invoke-static {}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$100()Lcom/microsoft/identity/common/internal/controllers/CommandResultCache;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    iget-object v4, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 102
    .line 103
    invoke-virtual {v2, v4}, Lcom/microsoft/identity/common/internal/controllers/CommandResultCache;->get(Lcom/microsoft/identity/common/internal/commands/BaseCommand;)Lcom/microsoft/identity/common/internal/controllers/CommandResult;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    if-nez v2, :cond_1

    .line 108
    .line 109
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 110
    .line 111
    invoke-static {v2}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$200(Lcom/microsoft/identity/common/internal/commands/BaseCommand;)Lcom/microsoft/identity/common/internal/controllers/CommandResult;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 116
    .line 117
    invoke-static {v3, v2}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$300(Lcom/microsoft/identity/common/internal/commands/BaseCommand;Lcom/microsoft/identity/common/internal/controllers/CommandResult;)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-static {}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$400()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    const-string v4, "Silent command result returned from cache."

    .line 141
    .line 142
    invoke-static {v3, v4}, Lcom/microsoft/identity/common/internal/logging/Logger;->info(Ljava/lang/String;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :goto_0
    invoke-static {}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->getInstance()Lcom/microsoft/identity/common/internal/telemetry/Telemetry;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v3, v0}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->flush(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-static {}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->getInstance()Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 157
    .line 158
    invoke-virtual {v0, v3, v2}, Lcom/microsoft/identity/common/internal/eststelemetry/EstsTelemetry;->flush(Lcom/microsoft/identity/common/internal/commands/BaseCommand;Lcom/microsoft/identity/common/internal/controllers/CommandResult;)V

    .line 159
    .line 160
    .line 161
    invoke-static {}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$500()Ljava/util/Set;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 166
    .line 167
    invoke-interface {v0, v3}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$2;->val$command:Lcom/microsoft/identity/common/internal/commands/BaseCommand;

    .line 171
    .line 172
    invoke-static {v0, v2, v1}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$600(Lcom/microsoft/identity/common/internal/commands/BaseCommand;Lcom/microsoft/identity/common/internal/controllers/CommandResult;Landroid/os/Handler;)V

    .line 173
    .line 174
    .line 175
    return-void
.end method
