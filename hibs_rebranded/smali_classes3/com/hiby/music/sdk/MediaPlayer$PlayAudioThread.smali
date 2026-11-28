.class Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;
.super Landroid/os/HandlerThread;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayAudioThread"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;
    }
.end annotation


# static fields
.field static final PLAY:I = 0x1

.field static final PLAYAUDIO_THREAD_NAME:Ljava/lang/String; = "PlayAudioThread"


# instance fields
.field private mHandler:Landroid/os/Handler;

.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    const-string p1, "PlayAudioThread"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 9

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v3, "PlayAudioThread unknow action : "

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget p1, p1, Landroid/os/Message;->what:I

    .line 21
    .line 22
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 38
    .line 39
    iget-object v3, p1, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->uri:Ljava/lang/String;

    .line 40
    .line 41
    iget v4, p1, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->start:I

    .line 42
    .line 43
    iget v5, p1, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->end:I

    .line 44
    .line 45
    iget v6, p1, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->index:I

    .line 46
    .line 47
    iget-object v7, p1, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->extra:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v8, p1, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->playExtra:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual/range {v2 .. v8}, Lcom/hiby/music/sdk/MediaPlayer;->play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 58
    .line 59
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1500(Lcom/hiby/music/sdk/MediaPlayer;I)V

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_0
    return v1
.end method

.method public onLooperPrepared()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/os/HandlerThread;->onLooperPrepared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;->mHandler:Landroid/os/Handler;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;->mHandler:Landroid/os/Handler;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public requestPlay(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V
    .locals 11

    .line 1
    move-object v2, p1

    .line 2
    const-string v0, "sonyselect.com.cn"

    .line 3
    .line 4
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v3, "requestPlay, uri "

    .line 20
    .line 21
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v3, ", start "

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    move v3, p2

    .line 33
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v4, ", end "

    .line 37
    .line 38
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    move v4, p3

    .line 42
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v5, ", index "

    .line 46
    .line 47
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    move v5, p4

    .line 51
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    move-object v8, p0

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    move v3, p2

    .line 64
    move v4, p3

    .line 65
    move v5, p4

    .line 66
    goto :goto_0

    .line 67
    :goto_1
    iget-object v9, v8, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;->mHandler:Landroid/os/Handler;

    .line 68
    .line 69
    new-instance v10, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;

    .line 70
    .line 71
    move-object v0, v10

    .line 72
    move-object v1, p0

    .line 73
    move-object v2, p1

    .line 74
    move v3, p2

    .line 75
    move v4, p3

    .line 76
    move v5, p4

    .line 77
    move-object/from16 v6, p5

    .line 78
    .line 79
    move-object/from16 v7, p6

    .line 80
    .line 81
    invoke-direct/range {v0 .. v7}, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;-><init>(Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const/4 v0, 0x1

    .line 85
    invoke-virtual {v9, v0, v10}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 90
    .line 91
    .line 92
    return-void
.end method
