.class public Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final BROKER_ACCOUNT_SERVICE_CLASS_NAME:Ljava/lang/String; = "com.microsoft.aad.adal.BrokerAccountService"

.field private static final BROKER_ACCOUNT_SERVICE_INTENT_FILTER:Ljava/lang/String; = "com.microsoft.workaccount.BrokerAccount"

.field private static final TAG:Ljava/lang/String; = "InactiveBrokerClient"


# instance fields
.field private mBound:Ljava/lang/Boolean;

.field private mBrokerAccountServiceConnection:Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceConnection;

.field private mContext:Landroid/content/Context;

.field private mInactiveBrokerPackageName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/microsoft/identity/common/internal/broker/BrokerData;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/microsoft/identity/common/internal/broker/BrokerData;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mBound:Ljava/lang/Boolean;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    iget-object p1, p2, Lcom/microsoft/identity/common/internal/broker/BrokerData;->packageName:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mInactiveBrokerPackageName:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method

.method private getIntentForBrokerAccountService()Landroid/content/Intent;
    .locals 3
    .annotation build Lf/Q;
    .end annotation

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "com.microsoft.workaccount.BrokerAccount"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mInactiveBrokerPackageName:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mInactiveBrokerPackageName:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "com.microsoft.aad.adal.BrokerAccountService"

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    return-object v0
.end method


# virtual methods
.method public connect()Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceFuture;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/ClientException;
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceFuture;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceFuture;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceConnection;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceConnection;-><init>(Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceFuture;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mBrokerAccountServiceConnection:Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceConnection;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->getIntentForBrokerAccountService()Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mBrokerAccountServiceConnection:Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceConnection;

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-virtual {v1, v2, v3, v4}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mBound:Ljava/lang/Boolean;

    .line 31
    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    sget-object v2, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->TAG:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, "connect"

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v2, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v3, "The status for BrokerAccountService bindService call is: "

    .line 57
    .line 58
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mBound:Ljava/lang/Boolean;

    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v1, v2}, Lcom/microsoft/identity/common/internal/logging/Logger;->verbose(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mBound:Ljava/lang/Boolean;

    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_0

    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_0
    new-instance v0, Lcom/microsoft/identity/common/exception/ClientException;

    .line 86
    .line 87
    const-string v1, "Service is unavailable or does not support binding. BrokerAccountService."

    .line 88
    .line 89
    invoke-direct {v0, v1}, Lcom/microsoft/identity/common/exception/ClientException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v0
.end method

.method public disconnect()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mBound:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mContext:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mBrokerAccountServiceConnection:Lcom/microsoft/identity/common/internal/broker/BrokerAccountServiceConnection;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/microsoft/identity/common/internal/broker/InactiveBrokerClient;->mBound:Ljava/lang/Boolean;

    .line 19
    .line 20
    :cond_0
    return-void
.end method
