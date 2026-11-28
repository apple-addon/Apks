.class Lcom/auraudio/music/Presenter/UsbHidHelper$18;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper;->startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;ZI)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

.field final synthetic val$imageFormat:I

.field final synthetic val$info:Lo5/a;

.field final synthetic val$myChainGen:I

.field final synthetic val$playbackEpoch:I

.field final synthetic val$retryCover:Landroid/graphics/Bitmap;

.field final synthetic val$sjpgFrameCount:I

.field final synthetic val$sjpgTransfer:Z

.field final synthetic val$transferListener:LZ6/q;

.field final synthetic val$transferSjpg:Lcom/auraudio/music/tools/Sjpg;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;IZILo5/a;LZ6/q;IILcom/auraudio/music/tools/Sjpg;Landroid/graphics/Bitmap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$myChainGen:I

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$sjpgTransfer:Z

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$sjpgFrameCount:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$info:Lo5/a;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$transferListener:LZ6/q;

    .line 12
    .line 13
    iput p7, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$playbackEpoch:I

    .line 14
    .line 15
    iput p8, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$imageFormat:I

    .line 16
    .line 17
    iput-object p9, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$transferSjpg:Lcom/auraudio/music/tools/Sjpg;

    .line 18
    .line 19
    iput-object p10, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$retryCover:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "startTransferImage startImageTransfer failed, "

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$sjpgTransfer:Z

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 32
    .line 33
    iget v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$myChainGen:I

    .line 34
    .line 35
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$4200(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V

    .line 36
    .line 37
    .line 38
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->val$transferListener:LZ6/q;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-interface {v0, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public onSuccess([B)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$18;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "startTransferImage startImageTransfer success"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v0, Lcom/auraudio/music/Presenter/UsbHidHelper$18$1;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$18$1;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper$18;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper$18;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, LZ6/n;->p1(LZ6/q;LZ6/q;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
