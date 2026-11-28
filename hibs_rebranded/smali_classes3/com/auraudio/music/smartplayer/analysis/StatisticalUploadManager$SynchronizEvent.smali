.class Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizEvent;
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
    name = "SynchronizEvent"
.end annotation


# instance fields
.field audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizEvent;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizEvent;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    .line 8
    return-void
.end method
