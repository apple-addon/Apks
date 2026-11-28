.class public Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceConnection;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# static fields
.field private static final TAG:Ljava/lang/String; = "MicrosoftAuthServiceConnection"


# instance fields
.field private mMicrosoftAuthService:Lcom/microsoft/identity/client/IMicrosoftAuthService;

.field private mMicrosoftAuthServiceFuture:Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceFuture;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceFuture;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceConnection;->mMicrosoftAuthServiceFuture:Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceFuture;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceConnection;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "MicrosoftAuthService is connected."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/microsoft/identity/common/internal/logging/Logger;->info(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, Lcom/microsoft/identity/client/IMicrosoftAuthService$Stub;->asInterface(Landroid/os/IBinder;)Lcom/microsoft/identity/client/IMicrosoftAuthService;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceConnection;->mMicrosoftAuthService:Lcom/microsoft/identity/client/IMicrosoftAuthService;

    .line 13
    .line 14
    iget-object p2, p0, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceConnection;->mMicrosoftAuthServiceFuture:Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceFuture;

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceFuture;->setMicrosoftAuthService(Lcom/microsoft/identity/client/IMicrosoftAuthService;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/microsoft/identity/common/internal/broker/MicrosoftAuthServiceConnection;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "MicrosoftAuthService is disconnected."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/microsoft/identity/common/internal/logging/Logger;->info(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
