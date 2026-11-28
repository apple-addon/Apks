.class public Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver$a;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/ScanMusicDialogTool;

.field public final synthetic b:Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver;Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver$a;->b:Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver$a;->a:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver$a;->a:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->checkEnableScan(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
