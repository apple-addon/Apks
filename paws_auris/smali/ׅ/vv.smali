.class public final Lׅ/vv;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public final synthetic В:Lׅ/wv;


# direct methods
.method public constructor <init>(Lׅ/wv;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/vv;->В:Lׅ/wv;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 7

    .line 1
    const-string p1, "android.media.EXTRA_VOLUME_STREAM_TYPE"

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    :try_start_0
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v1

    .line 10
    const-string v2, "DirectVolumeController"

    .line 11
    .line 12
    const-string v3, ""

    .line 13
    .line 14
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    :goto_0
    const-string v1, "android.media.EXTRA_VOLUME_STREAM_VALUE"

    .line 22
    .line 23
    const v2, -0x7fffffff

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    sget-boolean v2, Lׅ/xv;->B:Z

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    const/4 v4, 0x3

    .line 34
    iget-object v5, p0, Lׅ/vv;->В:Lׅ/wv;

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    if-eq v4, p1, :cond_1

    .line 39
    .line 40
    const-string v2, "android.media.EXTRA_VOLUME_STREAM_TYPE_ALIAS"

    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    invoke-virtual {p2, v2, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-ne v2, v4, :cond_1

    .line 48
    .line 49
    invoke-static {}, Lׅ/wv;->Х()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_0

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    invoke-virtual {v5, v3, v6}, Lׅ/wv;->x(ZZ)V

    .line 57
    .line 58
    .line 59
    :cond_1
    iget-object v2, v5, Lׅ/wv;->P:Lׅ/p41;

    .line 60
    .line 61
    iget-object v2, v2, Lׅ/p41;->Р:Lׅ/g92;

    .line 62
    .line 63
    iget-boolean v2, v2, Lׅ/g92;->y:Z

    .line 64
    .line 65
    if-eqz v2, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    if-eq v4, p1, :cond_3

    .line 69
    .line 70
    if-ne p1, v0, :cond_6

    .line 71
    .line 72
    sget-object p1, Lcom/auris/audioplayer/player/AudioPlatform;->B:Lcom/auris/audioplayer/player/AudioPlatform$Companion;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/auris/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_6

    .line 79
    .line 80
    :cond_3
    invoke-static {}, Lׅ/wv;->Х()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_4

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    sget-boolean p1, Lׅ/xv;->В:Z

    .line 88
    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    sget-object p1, Lׅ/b40;->e:Lׅ/av1;

    .line 92
    .line 93
    iget p1, p1, Lׅ/qg0;->А:I

    .line 94
    .line 95
    if-lez p1, :cond_5

    .line 96
    .line 97
    iget-object p1, v5, Lׅ/wv;->B:Lcom/auris/widget/StateBus;

    .line 98
    .line 99
    const v0, 0x7f0d00a7

    .line 100
    .line 101
    .line 102
    invoke-interface {p1, v0}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eq p1, v3, :cond_5

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_5
    iget-object p1, v5, Lׅ/wv;->о:Lׅ/e92;

    .line 110
    .line 111
    invoke-interface {p1, p2, v1}, Lׅ/e92;->К(Landroid/content/Intent;I)V

    .line 112
    .line 113
    .line 114
    :cond_6
    :goto_1
    return-void
.end method
