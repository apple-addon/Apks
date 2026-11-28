.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;

.field final synthetic val$this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel$1;->this$1:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel$1;->val$this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public compare(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;)I
    .locals 0

    .line 2
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->start:I

    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;->start:I

    if-le p1, p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-ne p1, p2, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    const/4 p1, -0x1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$ReadChannel$1;->compare(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile$RangeInfo;)I

    move-result p1

    return p1
.end method
