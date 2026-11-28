.class public Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;
.super Lcom/microsoft/identity/client/internal/controllers/BrokerBaseStrategy;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "BrokerAuthServiceStrategy"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/microsoft/identity/client/internal/controllers/BrokerBaseStrategy;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getBrokerAuthorizationIntentFromAuthService(Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;)Landroid/content/Intent;
    .locals 1
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$2;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$2;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p1, v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->performAuthServiceOperation(Landroid/content/Context;Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroid/content/Intent;

    .line 15
    .line 16
    return-object p1
.end method

.method private performAuthServiceOperation(Landroid/content/Context;Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/content/Context;",
            "Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;->getOperationName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerStartEvent;

    .line 6
    .line 7
    invoke-direct {v1}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerStartEvent;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerStartEvent;->putAction(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerStartEvent;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "bound_service"

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerStartEvent;->putStrategy(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerStartEvent;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->emit(Lcom/microsoft/identity/common/internal/telemetry/events/BaseEvent;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthClient;

    .line 24
    .line 25
    invoke-direct {v1, p1}, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthClient;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    :try_start_0
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthClient;->connect()Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceFuture;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceFuture;->get()Lcom/microsoft/identity/client/IMicrosoftAuthService;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {p2, v2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;->perform(Lcom/microsoft/identity/client/IMicrosoftAuthService;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/microsoft/identity/common/exception/BaseException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthClient;->disconnect()V

    .line 42
    .line 43
    .line 44
    new-instance p2, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 45
    .line 46
    invoke-direct {p2}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putAction(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    const/4 v0, 0x1

    .line 54
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->isSuccessful(Z)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-static {p2}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->emit(Lcom/microsoft/identity/common/internal/telemetry/events/BaseEvent;)V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    goto/16 :goto_3

    .line 64
    .line 65
    :catch_0
    move-exception p2

    .line 66
    goto :goto_0

    .line 67
    :catch_1
    move-exception p2

    .line 68
    goto :goto_1

    .line 69
    :catch_2
    move-exception p2

    .line 70
    goto :goto_1

    .line 71
    :catch_3
    move-exception p2

    .line 72
    goto :goto_1

    .line 73
    :goto_0
    :try_start_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    sget-object v3, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->TAG:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {p2}, Lcom/microsoft/identity/common/exception/BaseException;->getMessage()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-static {v2, v3, p2}, Lcom/microsoft/identity/common/internal/logging/Logger;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    new-instance v2, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 98
    .line 99
    invoke-direct {v2}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putAction(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0, p1}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->isSuccessful(Z)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p2}, Lcom/microsoft/identity/common/exception/BaseException;->getErrorCode()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {p1, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putErrorCode(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p2}, Lcom/microsoft/identity/common/exception/BaseException;->getMessage()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {p1, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putErrorDescription(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-static {p1}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->emit(Lcom/microsoft/identity/common/internal/telemetry/events/BaseEvent;)V

    .line 127
    .line 128
    .line 129
    throw p2

    .line 130
    :goto_1
    instance-of v2, p2, Landroid/os/RemoteException;

    .line 131
    .line 132
    if-eqz v2, :cond_0

    .line 133
    .line 134
    const-string v2, "RemoteException occurred while attempting to invoke remote service"

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_0
    const-string v2, "Exception occurred while awaiting (get) return of MicrosoftAuthService"

    .line 138
    .line 139
    :goto_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    sget-object v4, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->TAG:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-static {v3, v2, p2}, Lcom/microsoft/identity/common/internal/logging/Logger;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 157
    .line 158
    .line 159
    new-instance v3, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 160
    .line 161
    invoke-direct {v3}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;-><init>()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v3, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putAction(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v0, p1}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->isSuccessful(Z)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    const-string v0, "io_error"

    .line 173
    .line 174
    invoke-virtual {p1, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putErrorCode(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {p1, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putErrorDescription(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-static {p1}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->emit(Lcom/microsoft/identity/common/internal/telemetry/events/BaseEvent;)V

    .line 187
    .line 188
    .line 189
    new-instance p1, Lcom/microsoft/identity/client/exception/BrokerCommunicationException;

    .line 190
    .line 191
    invoke-direct {p1, v2, p2}, Lcom/microsoft/identity/client/exception/BrokerCommunicationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 195
    :goto_3
    invoke-virtual {v1}, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthClient;->disconnect()V

    .line 196
    .line 197
    .line 198
    throw p1
.end method


# virtual methods
.method public acquireTokenSilent(Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;Ljava/lang/String;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$3;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v0, v1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->performAuthServiceOperation(Landroid/content/Context;Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;

    .line 15
    .line 16
    return-object p1
.end method

.method public getBrokerAccounts(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/microsoft/identity/common/internal/cache/ICacheRecord;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$4;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$4;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v0, v1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->performAuthServiceOperation(Landroid/content/Context;Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/util/List;

    .line 15
    .line 16
    return-object p1
.end method

.method public getBrokerAuthorizationIntent(Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ":getBrokerAuthorizationIntent"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "Get the broker authorization intent from auth service."

    .line 21
    .line 22
    invoke-static {v0, v1}, Lcom/microsoft/identity/common/internal/logging/Logger;->verbose(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0, p1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->getBrokerAuthorizationIntentFromAuthService(Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0, p1, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerBaseStrategy;->completeInteractiveRequestIntent(Landroid/content/Intent;Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;Ljava/lang/String;)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public getCurrentAccountInSharedDevice(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/microsoft/identity/common/internal/cache/ICacheRecord;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$7;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$7;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v0, v1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->performAuthServiceOperation(Landroid/content/Context;Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/util/List;

    .line 15
    .line 16
    return-object p1
.end method

.method public getDeviceMode(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Ljava/lang/String;)Z
    .locals 0
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$6;

    .line 6
    .line 7
    invoke-direct {p2, p0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$6;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p1, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->performAuthServiceOperation(Landroid/content/Context;Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method public hello(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;)Ljava/lang/String;
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$1;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$1;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v0, v1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->performAuthServiceOperation(Landroid/content/Context;Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/String;

    .line 15
    .line 16
    return-object p1
.end method

.method public removeBrokerAccount(Lcom/microsoft/identity/common/internal/commands/parameters/RemoveAccountCommandParameters;Ljava/lang/String;)V
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/RemoveAccountCommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$5;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$5;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;Lcom/microsoft/identity/common/internal/commands/parameters/RemoveAccountCommandParameters;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v0, v1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->performAuthServiceOperation(Landroid/content/Context;Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public signOutFromSharedDevice(Lcom/microsoft/identity/common/internal/commands/parameters/RemoveAccountCommandParameters;Ljava/lang/String;)V
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/RemoveAccountCommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$8;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$8;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;Lcom/microsoft/identity/common/internal/commands/parameters/RemoveAccountCommandParameters;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v0, v1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy;->performAuthServiceOperation(Landroid/content/Context;Lcom/microsoft/identity/client/internal/controllers/BrokerAuthServiceStrategy$AuthServiceOperation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method
