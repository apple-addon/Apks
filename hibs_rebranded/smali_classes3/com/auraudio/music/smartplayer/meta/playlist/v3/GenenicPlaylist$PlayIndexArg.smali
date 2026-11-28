.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayIndexArg"
.end annotation


# instance fields
.field index:I

.field playExtra:Ljava/lang/String;

.field startLocation:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;IILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;->index:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;->startLocation:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;->playExtra:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method
