.class Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$12;
.super Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$12;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public toAudioUnitItem()Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
