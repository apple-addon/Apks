.class Lcom/auraudio/music/smartplayer/SmartPlayer$MyPositionChangedListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/SmartPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyPositionChangedListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyPositionChangedListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyPositionChangedListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyPositionChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
