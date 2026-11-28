.class public Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Result"
.end annotation


# instance fields
.field public percent:I

.field public success:Z

.field public target:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;->target:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;->success:Z

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;->percent:I

    .line 9
    .line 10
    return-void
.end method
