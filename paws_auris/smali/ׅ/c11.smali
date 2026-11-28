.class public final Lׅ/c11;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Landroid/media/AudioFocusRequest;

.field public final B:Ljava/lang/Object;

.field public X:Z

.field public x:Z

.field public y:Z

.field public А:Lׅ/b11;

.field public final В:Lcom/auris/audioplayer/player/PlayerServiceCore;

.field public Х:Z

.field public final у:Lׅ/a11;

.field public х:Z


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/c11;->B:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance p1, Lׅ/a11;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lׅ/a11;-><init>(Lׅ/c11;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lׅ/c11;->у:Lׅ/a11;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/c11;->y:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lׅ/c11;->X:Z

    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

    .line 9
    .line 10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    const/16 v2, 0x1a

    .line 13
    .line 14
    iget-object v3, p0, Lׅ/c11;->у:Lׅ/a11;

    .line 15
    .line 16
    const/4 v4, 0x3

    .line 17
    const/4 v5, 0x1

    .line 18
    if-lt v1, v2, :cond_3

    .line 19
    .line 20
    :try_start_1
    iget-object v2, p0, Lׅ/c11;->A:Landroid/media/AudioFocusRequest;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v2}, Landroid/media/AudioFocusRequest;->willPauseWhenDucked()Z

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    sget-object v7, Lׅ/b40;->i0:Lׅ/xu1;

    .line 29
    .line 30
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 31
    .line 32
    if-ne v6, v7, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    new-instance v2, Landroid/media/AudioAttributes$Builder;

    .line 38
    .line 39
    invoke-direct {v2}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 40
    .line 41
    .line 42
    const/4 v6, 0x2

    .line 43
    invoke-virtual {v2, v6}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2, v4}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2, v5}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const/16 v4, 0x1d

    .line 56
    .line 57
    if-lt v1, v4, :cond_1

    .line 58
    .line 59
    invoke-virtual {v2, v5}, Landroid/media/AudioAttributes$Builder;->setAllowedCapturePolicy(I)Landroid/media/AudioAttributes$Builder;

    .line 60
    .line 61
    .line 62
    :cond_1
    new-instance v1, Landroid/media/AudioFocusRequest$Builder;

    .line 63
    .line 64
    new-instance v1, Landroid/media/AudioFocusRequest$Builder;

    .line 65
    .line 66
    invoke-direct {v1, v5}, Landroid/media/AudioFocusRequest$Builder;-><init>(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v1, v2}, Landroid/media/AudioFocusRequest$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1, v5}, Landroid/media/AudioFocusRequest$Builder;->setWillPauseWhenDucked(Z)Landroid/media/AudioFocusRequest$Builder;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1, v3}, Landroid/media/AudioFocusRequest$Builder;->setOnAudioFocusChangeListener(Landroid/media/AudioManager$OnAudioFocusChangeListener;)Landroid/media/AudioFocusRequest$Builder;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, Landroid/media/AudioFocusRequest$Builder;->build()Landroid/media/AudioFocusRequest;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    iput-object v2, p0, Lׅ/c11;->A:Landroid/media/AudioFocusRequest;

    .line 90
    .line 91
    :cond_2
    invoke-virtual {v0, v2}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioFocusRequest;)I

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_3
    invoke-virtual {v0, v3, v4, v5}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :goto_1
    const-string v1, "PSAudioFocusHelper"

    .line 100
    .line 101
    const-string v2, ""

    .line 102
    .line 103
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public final B(IIZZ)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/c11;->х:Z

    .line 2
    .line 3
    const-string v1, "AUDIOFOCUS_LOSS_TRANSIENT"

    .line 4
    .line 5
    const-string v2, "PSAudioFocusHelper"

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string p1, "ignoreShortAudioFocus"

    .line 11
    .line 12
    invoke-static {v3, v2, v1, p1}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    if-ne p2, v3, :cond_5

    .line 17
    .line 18
    if-eqz p4, :cond_1

    .line 19
    .line 20
    const-string p1, "inPhone"

    .line 21
    .line 22
    invoke-static {v3, v2, v1, p1}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lׅ/c11;->х()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    sget-object p2, Lׅ/b40;->h0:Lׅ/xu1;

    .line 30
    .line 31
    iget-boolean p2, p2, Lׅ/ih;->А:Z

    .line 32
    .line 33
    iget-object p4, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 34
    .line 35
    if-eqz p2, :cond_2

    .line 36
    .line 37
    const-string p2, "PAUSE"

    .line 38
    .line 39
    invoke-static {v3, v2, v1, p2}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string p2, "audioFocusLossTransient"

    .line 43
    .line 44
    invoke-virtual {p4, p2, v3}, Lcom/auris/audioplayer/player/PlayerServiceCore;->о(Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    iput-boolean v3, p0, Lׅ/c11;->y:Z

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-object p2, p4, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-virtual {p2, v3, v0}, Lׅ/wv;->x(ZZ)V

    .line 54
    .line 55
    .line 56
    if-eqz p3, :cond_3

    .line 57
    .line 58
    const-string p2, "IGNORE !inPhone && !af_short"

    .line 59
    .line 60
    invoke-static {v3, v2, v1, p2}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_0
    if-nez p3, :cond_4

    .line 64
    .line 65
    iget-object p2, p4, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 66
    .line 67
    const/16 p3, 0x1c

    .line 68
    .line 69
    invoke-virtual {p2, p3, p1, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const-wide/16 p3, 0xfa

    .line 74
    .line 75
    invoke-virtual {p2, p1, p3, p4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 76
    .line 77
    .line 78
    :cond_4
    return-void

    .line 79
    :cond_5
    if-eqz p3, :cond_6

    .line 80
    .line 81
    iput-boolean p4, p0, Lׅ/c11;->X:Z

    .line 82
    .line 83
    const-string p1, "=>wasPausedByPhone !playing"

    .line 84
    .line 85
    invoke-static {v3, v2, v1, p1}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_6
    const-string p1, "IGNORE !playing"

    .line 90
    .line 91
    invoke-static {v3, v2, v1, p1}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final X()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 4
    .line 5
    const/16 v2, 0x14

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 11
    .line 12
    iget-object v3, v3, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    iget-object v4, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 17
    .line 18
    const/16 v5, 0x15

    .line 19
    .line 20
    invoke-virtual {v4, v5, v3}, Lcom/auris/audioplayer/plugin/NativePluginManager;->у(ILׅ/g61;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v4, 0x22

    .line 26
    .line 27
    if-lt v3, v4, :cond_2

    .line 28
    .line 29
    iget-boolean v0, p0, Lׅ/c11;->X:Z

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    sget v0, Lׅ/d11;->B:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    sget v0, Lׅ/d11;->A:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const/16 v4, 0x1f

    .line 40
    .line 41
    if-lt v3, v4, :cond_3

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    iget-object v3, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

    .line 46
    .line 47
    invoke-virtual {v3}, Landroid/media/AudioManager;->isSpeakerphoneOn()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_4

    .line 52
    .line 53
    iget-boolean v3, p0, Lׅ/c11;->X:Z

    .line 54
    .line 55
    if-eqz v3, :cond_4

    .line 56
    .line 57
    sget v0, Lׅ/d11;->А:I

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_4
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 61
    .line 62
    iget v0, v0, Lׅ/c21;->р:I

    .line 63
    .line 64
    const/4 v3, 0x2

    .line 65
    if-ne v0, v3, :cond_5

    .line 66
    .line 67
    sget v0, Lׅ/d11;->В:I

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_5
    iget-boolean v0, p0, Lׅ/c11;->X:Z

    .line 71
    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    sget v0, Lׅ/d11;->B:I

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_6
    sget v0, Lׅ/d11;->A:I

    .line 78
    .line 79
    :goto_0
    int-to-long v3, v0

    .line 80
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final А()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/media/AudioManager;->getMode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sget v1, Lׅ/d11;->В:I

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :pswitch_0
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final В()V
    .locals 5

    .line 1
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/c11;->A:Landroid/media/AudioFocusRequest;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 12
    .line 13
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

    .line 24
    .line 25
    iget-object v1, p0, Lׅ/c11;->у:Lׅ/a11;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :goto_0
    const-string v1, "PSAudioFocusHelper"

    .line 32
    .line 33
    const-string v2, ""

    .line 34
    .line 35
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_1
    iget-object v0, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 41
    .line 42
    const-string v1, "phone"

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "null cannot be cast to non-null type android.telephony.TelephonyManager"

    .line 49
    .line 50
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    check-cast v0, Landroid/telephony/TelephonyManager;

    .line 54
    .line 55
    iget-object v1, p0, Lׅ/c11;->B:Ljava/lang/Object;

    .line 56
    .line 57
    monitor-enter v1

    .line 58
    :try_start_1
    iget-object v2, p0, Lׅ/c11;->А:Lׅ/b11;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 59
    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    :try_start_2
    invoke-virtual {v0, v2, v3}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :catchall_1
    move-exception v0

    .line 68
    :try_start_3
    const-string v3, "PSAudioFocusHelper"

    .line 69
    .line 70
    const-string v4, ""

    .line 71
    .line 72
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 73
    .line 74
    .line 75
    :goto_2
    const/4 v0, 0x0

    .line 76
    iput-object v0, v2, Lׅ/b11;->В:Lׅ/k21;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :catchall_2
    move-exception v0

    .line 80
    goto :goto_4

    .line 81
    :cond_2
    :goto_3
    monitor-exit v1

    .line 82
    return-void

    .line 83
    :goto_4
    monitor-exit v1

    .line 84
    throw v0
.end method

.method public final Х()V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 10
    .line 11
    const-string v1, "phone"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "null cannot be cast to non-null type android.telephony.TelephonyManager"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast v0, Landroid/telephony/TelephonyManager;

    .line 23
    .line 24
    iget-object v1, p0, Lׅ/c11;->B:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter v1

    .line 27
    :try_start_0
    new-instance v2, Lׅ/b11;

    .line 28
    .line 29
    iget-object v3, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 30
    .line 31
    iget-object v3, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 32
    .line 33
    invoke-direct {v2}, Landroid/telephony/PhoneStateListener;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v3, v2, Lׅ/b11;->В:Lׅ/k21;

    .line 37
    .line 38
    iput-object v2, p0, Lׅ/c11;->А:Lׅ/b11;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    const/16 v3, 0x20

    .line 41
    .line 42
    :try_start_1
    invoke-virtual {v0, v2, v3}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V
    :try_end_1
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto :goto_1

    .line 48
    :catch_0
    :goto_0
    monitor-exit v1

    .line 49
    return-void

    .line 50
    :goto_1
    monitor-exit v1

    .line 51
    throw v0

    .line 52
    :cond_0
    return-void
.end method

.method public final х()V
    .locals 7

    .line 1
    sget-object v0, Lׅ/b40;->h0:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 4
    .line 5
    const-string v1, "PAUSE"

    .line 6
    .line 7
    const-string v2, "PSAudioFocusHelper"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    iget-object v4, p0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 11
    .line 12
    const/4 v5, 0x1

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    sget-object v0, Lׅ/b40;->x0:Lׅ/xu1;

    .line 16
    .line 17
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, v4, Lcom/auris/audioplayer/player/PlayerServiceCore;->C:Lׅ/c21;

    .line 22
    .line 23
    iget v0, v0, Lׅ/c21;->р:I

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    if-ne v0, v6, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, v4, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 30
    .line 31
    invoke-virtual {v0, v5, v3}, Lׅ/wv;->x(ZZ)V

    .line 32
    .line 33
    .line 34
    const-string v0, "pauseInCall IGNORE as disabled"

    .line 35
    .line 36
    invoke-static {v5, v2, v1, v0}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    :goto_0
    const-string v0, "pauseInCall"

    .line 41
    .line 42
    invoke-static {v5, v2, v1, v0}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4, v0, v5}, Lcom/auris/audioplayer/player/PlayerServiceCore;->о(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    iget-object v0, v4, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 49
    .line 50
    invoke-virtual {v0, v3, v3}, Lׅ/wv;->x(ZZ)V

    .line 51
    .line 52
    .line 53
    iput-boolean v5, p0, Lׅ/c11;->X:Z

    .line 54
    .line 55
    return-void
.end method
