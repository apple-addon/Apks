.class Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ISynchronizEvent;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AddDacEventInfo"
.end annotation


# instance fields
.field pid:Ljava/lang/String;

.field product:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

.field usbVersion:I

.field vid:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;->pid:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;->vid:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;->usbVersion:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;->product:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method
