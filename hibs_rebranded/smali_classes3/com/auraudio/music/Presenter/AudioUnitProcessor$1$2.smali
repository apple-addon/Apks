.class Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$2;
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$2;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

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
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$2;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->audioSource()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x7f100011

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconRes(I)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$2;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 26
    .line 27
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 28
    .line 29
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->pathNet()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$2;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 38
    .line 39
    iget-object v2, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 40
    .line 41
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$400(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->audioPathItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 50
    .line 51
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->latency:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    return-object v0
.end method
