.class Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/common/internal/controllers/TaskCompletedCallbackWithError;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/common/internal/platform/DevicePopManager;->getRequestConfirmation()Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/microsoft/identity/common/internal/controllers/TaskCompletedCallbackWithError<",
        "Ljava/lang/String;",
        "Lcom/microsoft/identity/common/exception/ClientException;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/microsoft/identity/common/internal/platform/DevicePopManager;

.field final synthetic val$errorResult:[Lcom/microsoft/identity/common/exception/ClientException;

.field final synthetic val$latch:Ljava/util/concurrent/CountDownLatch;

.field final synthetic val$result:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/common/internal/platform/DevicePopManager;[Ljava/lang/String;Ljava/util/concurrent/CountDownLatch;[Lcom/microsoft/identity/common/exception/ClientException;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->this$0:Lcom/microsoft/identity/common/internal/platform/DevicePopManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->val$result:[Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->val$latch:Ljava/util/concurrent/CountDownLatch;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->val$errorResult:[Lcom/microsoft/identity/common/exception/ClientException;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onError(Lcom/microsoft/identity/common/exception/ClientException;)V
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/exception/ClientException;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->val$errorResult:[Lcom/microsoft/identity/common/exception/ClientException;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 3
    iget-object p1, p0, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->val$latch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method

.method public bridge synthetic onError(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/microsoft/identity/common/exception/ClientException;

    invoke-virtual {p0, p1}, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->onError(Lcom/microsoft/identity/common/exception/ClientException;)V

    return-void
.end method

.method public bridge synthetic onTaskCompleted(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->onTaskCompleted(Ljava/lang/String;)V

    return-void
.end method

.method public onTaskCompleted(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->val$result:[Ljava/lang/String;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 3
    iget-object p1, p0, Lcom/microsoft/identity/common/internal/platform/DevicePopManager$2;->val$latch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method
