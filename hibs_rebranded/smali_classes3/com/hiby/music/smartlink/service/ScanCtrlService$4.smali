.class Lcom/hiby/music/smartlink/service/ScanCtrlService$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/service/ScanCtrlService;->getScanState()I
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
    iput-object p1, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$4;->val$tem:[I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public TimeOut()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$4;->val$tem:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, -0x1

    .line 5
    aput v2, v0, v1

    .line 6
    .line 7
    return-void
.end method

.method public onScanState(Ljava/lang/String;IZZII)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$4;->val$tem:[I

    .line 5
    .line 6
    const/4 p3, -0x1

    .line 7
    aput p3, p2, p1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-nez p2, :cond_1

    .line 11
    .line 12
    const-string p2, "1#1@[01]"

    .line 13
    .line 14
    invoke-static {p2}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkSonglist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_2

    .line 19
    .line 20
    iget-object p3, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$4;->val$tem:[I

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    aput p2, p3, p1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object p3, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$4;->val$tem:[I

    .line 30
    .line 31
    aput p2, p3, p1

    .line 32
    .line 33
    :cond_2
    :goto_0
    return-void
.end method
