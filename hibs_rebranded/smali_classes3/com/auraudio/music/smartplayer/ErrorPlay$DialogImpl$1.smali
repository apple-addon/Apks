.class Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Landroid/os/Message;->what:I

    .line 5
    .line 6
    const/4 v0, 0x6

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x7

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_4

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 29
    .line 30
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->access$302(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Z)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 50
    .line 51
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$500(Lcom/auraudio/music/smartplayer/ErrorPlay;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->next(Z)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 64
    .line 65
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->access$402(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Z)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->access$402(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Z)Z

    .line 73
    .line 74
    .line 75
    :cond_4
    :goto_0
    return-void
.end method
