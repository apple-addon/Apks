.class public Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;
.super Lcom/microsoft/identity/client/internal/controllers/BrokerBaseStrategy;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "BrokerAccountManagerStrategy"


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


# virtual methods
.method public acquireTokenSilent(Lcom/microsoft/identity/common/internal/commands/parameters/SilentTokenCommandParameters;Ljava/lang/String;)Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;
    .locals 1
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
    new-instance v0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$3;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->invokeBrokerAccountManagerOperation(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/microsoft/identity/common/internal/result/AcquireTokenResult;

    .line 11
    .line 12
    return-object p1
.end method

.method public getBrokerAccounts(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Ljava/lang/String;)Ljava/util/List;
    .locals 1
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
    new-instance v0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$4;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$4;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->invokeBrokerAccountManagerOperation(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/util/List;

    .line 11
    .line 12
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
    sget-object v1, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->TAG:Ljava/lang/String;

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
    const-string v1, "Get the broker authorization intent from AccountManager."

    .line 21
    .line 22
    invoke-static {v0, v1}, Lcom/microsoft/identity/common/internal/logging/Logger;->verbose(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$2;

    .line 26
    .line 27
    invoke-direct {v0, p0, p2, p1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$2;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;Ljava/lang/String;Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1, v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->invokeBrokerAccountManagerOperation(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/content/Intent;

    .line 35
    .line 36
    return-object p1
.end method

.method public getCurrentAccountInSharedDevice(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Ljava/lang/String;)Ljava/util/List;
    .locals 1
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

    .line 1
    new-instance v0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$7;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$7;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->invokeBrokerAccountManagerOperation(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/util/List;

    .line 11
    .line 12
    return-object p1
.end method

.method public getDeviceMode(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Ljava/lang/String;)Z
    .locals 1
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

    .line 1
    new-instance v0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$6;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$6;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->invokeBrokerAccountManagerOperation(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public hello(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;)Ljava/lang/String;
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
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
    invoke-static {v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerMsalController;->isAccountManagerPermissionsGranted(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$1;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$1;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->invokeBrokerAccountManagerOperation(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/lang/String;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    new-instance p1, Lcom/microsoft/identity/client/exception/BrokerCommunicationException;

    .line 24
    .line 25
    const-string v0, "AccountManager permissions are not granted"

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {p1, v0, v1}, Lcom/microsoft/identity/client/exception/BrokerCommunicationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    throw p1
.end method

.method public invokeBrokerAccountManagerOperation(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;)Ljava/lang/Object;
    .locals 11
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;",
            "U:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo<",
            "TT;TU;>;)TU;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/BaseException;
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;->getMethodName()Ljava/lang/String;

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
    const-string v2, "account_manager"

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
    const/4 v1, 0x0

    .line 24
    :try_start_0
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Landroid/accounts/AccountManager;->get(Landroid/content/Context;)Landroid/accounts/AccountManager;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const-string v4, "com.microsoft.workaccount"

    .line 33
    .line 34
    const-string v5, "adal.authtoken.type"

    .line 35
    .line 36
    invoke-interface {p2, p1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;->getRequestBundle(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;)Landroid/os/Bundle;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    invoke-virtual {p0}, Lcom/microsoft/identity/client/internal/controllers/BrokerBaseStrategy;->getPreferredHandler()Landroid/os/Handler;

    .line 41
    .line 42
    .line 43
    move-result-object v10

    .line 44
    const/4 v6, 0x0

    .line 45
    const/4 v8, 0x0

    .line 46
    const/4 v9, 0x0

    .line 47
    invoke-virtual/range {v3 .. v10}, Landroid/accounts/AccountManager;->addAccount(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Landroid/os/Bundle;Landroid/app/Activity;Landroid/accounts/AccountManagerCallback;Landroid/os/Handler;)Landroid/accounts/AccountManagerFuture;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance v2, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    sget-object v3, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->TAG:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const-string v3, "Received result from broker"

    .line 69
    .line 70
    invoke-static {v2, v3}, Lcom/microsoft/identity/common/internal/logging/Logger;->verbose(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {p1}, Landroid/accounts/AccountManagerFuture;->getResult()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Landroid/os/Bundle;

    .line 78
    .line 79
    invoke-interface {p2, p1}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;->getResultFromBundle(Landroid/os/Bundle;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1
    :try_end_0
    .catch Landroid/accounts/AuthenticatorException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/accounts/OperationCanceledException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/microsoft/identity/common/exception/BaseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    new-instance p2, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 84
    .line 85
    invoke-direct {p2}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putAction(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    const/4 v0, 0x1

    .line 93
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->isSuccessful(Z)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-static {p2}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->emit(Lcom/microsoft/identity/common/internal/telemetry/events/BaseEvent;)V

    .line 98
    .line 99
    .line 100
    return-object p1

    .line 101
    :catch_0
    move-exception p1

    .line 102
    goto :goto_0

    .line 103
    :catch_1
    move-exception p1

    .line 104
    goto :goto_1

    .line 105
    :catch_2
    move-exception p1

    .line 106
    goto :goto_1

    .line 107
    :catch_3
    move-exception p1

    .line 108
    goto :goto_1

    .line 109
    :goto_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    sget-object v2, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->TAG:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-virtual {p1}, Lcom/microsoft/identity/common/exception/BaseException;->getMessage()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-static {p2, v2, p1}, Lcom/microsoft/identity/common/internal/logging/Logger;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    new-instance p2, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 134
    .line 135
    invoke-direct {p2}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putAction(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-virtual {p2, v1}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->isSuccessful(Z)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    invoke-virtual {p1}, Lcom/microsoft/identity/common/exception/BaseException;->getErrorCode()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putErrorCode(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p1}, Lcom/microsoft/identity/common/exception/BaseException;->getMessage()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putErrorDescription(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    invoke-static {p2}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->emit(Lcom/microsoft/identity/common/internal/telemetry/events/BaseEvent;)V

    .line 163
    .line 164
    .line 165
    throw p1

    .line 166
    :goto_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    sget-object v2, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->TAG:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-static {p2, v2, p1}, Lcom/microsoft/identity/common/internal/logging/Logger;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 188
    .line 189
    .line 190
    new-instance p2, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 191
    .line 192
    invoke-direct {p2}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;-><init>()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putAction(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    invoke-virtual {p2, v1}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->isSuccessful(Z)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    const-string v0, "io_error"

    .line 204
    .line 205
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putErrorCode(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {p2, v0}, Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;->putErrorDescription(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/events/BrokerEndEvent;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    invoke-static {p2}, Lcom/microsoft/identity/common/internal/telemetry/Telemetry;->emit(Lcom/microsoft/identity/common/internal/telemetry/events/BaseEvent;)V

    .line 218
    .line 219
    .line 220
    new-instance p2, Lcom/microsoft/identity/client/exception/BrokerCommunicationException;

    .line 221
    .line 222
    const-string v0, "Failed to connect to AccountManager"

    .line 223
    .line 224
    invoke-direct {p2, v0, p1}, Lcom/microsoft/identity/client/exception/BrokerCommunicationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 225
    .line 226
    .line 227
    throw p2
.end method

.method public removeBrokerAccount(Lcom/microsoft/identity/common/internal/commands/parameters/RemoveAccountCommandParameters;Ljava/lang/String;)V
    .locals 1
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
    new-instance v0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$5;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$5;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->invokeBrokerAccountManagerOperation(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public signOutFromSharedDevice(Lcom/microsoft/identity/common/internal/commands/parameters/RemoveAccountCommandParameters;Ljava/lang/String;)V
    .locals 1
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

    .line 1
    new-instance v0, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$8;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$8;-><init>(Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy;->invokeBrokerAccountManagerOperation(Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;Lcom/microsoft/identity/client/internal/controllers/BrokerAccountManagerStrategy$OperationInfo;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method
