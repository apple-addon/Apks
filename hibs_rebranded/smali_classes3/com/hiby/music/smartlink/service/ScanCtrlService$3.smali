.class Lcom/hiby/music/smartlink/service/ScanCtrlService$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/service/ScanCtrlService;->stopScanMusic(Ljava/lang/String;)I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$tem:[I


# direct methods
.method public constructor <init>([I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$3;->val$tem:[I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCancelComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$3;->val$tem:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput v1, v0, v1

    .line 5
    .line 6
    return-void
.end method

.method public onCancelFail()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$3;->val$tem:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    aput v2, v0, v1

    .line 6
    .line 7
    return-void
.end method

.method public onTimeout()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$3;->val$tem:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    aput v2, v0, v1

    .line 6
    .line 7
    return-void
.end method
