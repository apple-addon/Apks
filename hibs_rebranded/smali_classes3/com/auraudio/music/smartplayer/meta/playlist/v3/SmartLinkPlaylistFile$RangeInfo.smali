.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "RangeInfo"
.end annotation


# instance fields
.field end:I

.field start:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->start:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->end:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public hit(I)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->start:I

    .line 2
    .line 3
    if-lt p1, v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->end:I

    .line 6
    .line 7
    if-gt p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method
