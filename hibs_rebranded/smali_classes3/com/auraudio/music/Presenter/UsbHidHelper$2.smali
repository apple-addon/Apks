.class Lcom/auraudio/music/Presenter/UsbHidHelper$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper;->beginCoverPlayback(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

.field final synthetic val$epoch:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$2;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$2;->val$epoch:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$2;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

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
    const-string v2, "cover cancellation end failed: "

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
    move-result-object p1

    .line 24
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$2;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 28
    .line 29
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$2;->val$epoch:I

    .line 30
    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1700(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$2;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$2;->val$epoch:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1700(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
