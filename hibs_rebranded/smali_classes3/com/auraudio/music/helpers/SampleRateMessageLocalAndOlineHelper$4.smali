.class Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->initPlayEventListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public Dragchange()V
    .locals 0

    return-void
.end method

.method public playMusicwillChange()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$000(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$100(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$600(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$200(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget-object v2, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 30
    .line 31
    invoke-static {v2}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$300(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)F

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const-string v3, ""

    .line 36
    .line 37
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$400(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;ZFLjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$700(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    return-void
.end method

.method public playStateChange(Z)V
    .locals 0

    return-void
.end method
