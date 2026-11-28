.class Lcom/auraudio/music/smartplayer/player/LocalPlayer$LocalOnPositionChangedListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/player/LocalPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "LocalOnPositionChangedListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$LocalOnPositionChangedListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPositionChanged(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$LocalOnPositionChangedListener;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPositionChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
