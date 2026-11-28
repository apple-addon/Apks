.class Lcom/hiby/music/smartlink/service/ScanCtrlService$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/service/ScanCtrlService;->setScanMusic(Z)Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$tem:[Ljava/lang/String;


# direct methods
.method public constructor <init>([Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$1;->val$tem:[Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDisable()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$1;->val$tem:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, ""

    .line 5
    .line 6
    aput-object v2, v0, v1

    .line 7
    .line 8
    return-void
.end method

.method public onEnable()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$1;->val$tem:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "\\"

    .line 5
    .line 6
    aput-object v2, v0, v1

    .line 7
    .line 8
    return-void
.end method

.method public onTimeOut()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/service/ScanCtrlService$1;->val$tem:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, ""

    .line 5
    .line 6
    aput-object v2, v0, v1

    .line 7
    .line 8
    return-void
.end method
