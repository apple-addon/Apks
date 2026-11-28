.class Lcom/auraudio/music/Presenter/UsbHidHelper$17;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper;->setCover(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

.field final synthetic val$epoch:I

.field final synthetic val$request:Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->val$request:Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->val$epoch:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/UsbHidHelper$17;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->lambda$onFaild$0(I)V

    return-void
.end method

.method private synthetic lambda$onFaild$0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3200(Lcom/auraudio/music/Presenter/UsbHidHelper;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 10
    .line 11
    const-wide/16 v0, -0x1

    .line 12
    .line 13
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$3302(Lcom/auraudio/music/Presenter/UsbHidHelper;J)J

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->val$epoch:I

    .line 8
    .line 9
    new-instance v2, Lcom/auraudio/music/Presenter/D5;

    .line 10
    .line 11
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/Presenter/D5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper$17;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->val$request:Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->access$3100(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)LZ6/q;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->val$request:Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->access$3100(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)LZ6/q;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public onSuccess()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->val$request:Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->access$3100(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)LZ6/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->val$request:Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->access$3100(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)LZ6/q;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, LZ6/q;->onSuccess()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
