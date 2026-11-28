.class public final Lׅ/iu;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public final synthetic В:Lׅ/ju;


# direct methods
.method public constructor <init>(Lׅ/ju;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/iu;->В:Lׅ/ju;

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
    .locals 10

    .line 1
    iget-object p1, p0, Lׅ/iu;->В:Lׅ/ju;

    .line 2
    .line 3
    iget-object v0, p1, Lׅ/ju;->B:Lcom/maxmpz/widget/StateBus;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "android.media.STREAM_DEVICES_CHANGED_ACTION"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const v3, 0x7f0d00a7

    .line 17
    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    const-string v5, "android.media.EXTRA_VOLUME_STREAM_TYPE"

    .line 21
    .line 22
    const/4 v6, 0x3

    .line 23
    const/4 v7, -0x1

    .line 24
    if-eqz v1, :cond_3

    .line 25
    .line 26
    invoke-virtual {p2, v5, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eq p2, v6, :cond_0

    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    iget-object p2, p1, Lׅ/ju;->О:Lׅ/m31;

    .line 35
    .line 36
    iget-object p2, p2, Lׅ/m31;->Р:Lׅ/w82;

    .line 37
    .line 38
    iget-boolean p2, p2, Lׅ/w82;->y:Z

    .line 39
    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    goto/16 :goto_1

    .line 43
    .line 44
    :cond_1
    sget-boolean p2, Lׅ/ku;->В:Z

    .line 45
    .line 46
    if-eqz p2, :cond_2

    .line 47
    .line 48
    sget-object p2, Lׅ/p20;->f:Lׅ/pt1;

    .line 49
    .line 50
    iget p2, p2, Lׅ/zf0;->А:I

    .line 51
    .line 52
    if-lez p2, :cond_2

    .line 53
    .line 54
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-eq p2, v4, :cond_2

    .line 59
    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :cond_2
    invoke-virtual {p1, v4, v2, v4}, Lׅ/ju;->у(ZZZ)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    :try_start_0
    invoke-virtual {p2, v5, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 67
    .line 68
    .line 69
    move-result v1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    goto :goto_0

    .line 71
    :catch_0
    move-exception v1

    .line 72
    const-string v8, "DirectVolumeController"

    .line 73
    .line 74
    const-string v9, ""

    .line 75
    .line 76
    invoke-static {v8, v9, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, v5, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    :goto_0
    const-string v5, "android.media.EXTRA_VOLUME_STREAM_VALUE"

    .line 84
    .line 85
    const v8, -0x7fffffff

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2, v5, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    sget-boolean v8, Lׅ/ku;->B:Z

    .line 93
    .line 94
    if-eqz v8, :cond_5

    .line 95
    .line 96
    if-eq v6, v1, :cond_5

    .line 97
    .line 98
    const-string v8, "android.media.EXTRA_VOLUME_STREAM_TYPE_ALIAS"

    .line 99
    .line 100
    invoke-virtual {p2, v8, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-ne v8, v6, :cond_5

    .line 105
    .line 106
    invoke-static {}, Lׅ/ju;->X()Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-eqz v8, :cond_4

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_4
    invoke-virtual {p1, v4, v2, v2}, Lׅ/ju;->у(ZZZ)V

    .line 114
    .line 115
    .line 116
    :cond_5
    iget-object v2, p1, Lׅ/ju;->О:Lׅ/m31;

    .line 117
    .line 118
    iget-object v2, v2, Lׅ/m31;->Р:Lׅ/w82;

    .line 119
    .line 120
    iget-boolean v2, v2, Lׅ/w82;->y:Z

    .line 121
    .line 122
    if-eqz v2, :cond_6

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_6
    if-eq v6, v1, :cond_7

    .line 126
    .line 127
    if-ne v1, v7, :cond_a

    .line 128
    .line 129
    sget-object v1, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_a

    .line 136
    .line 137
    :cond_7
    invoke-static {}, Lׅ/ju;->X()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_8

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_8
    sget-boolean v1, Lׅ/ku;->В:Z

    .line 145
    .line 146
    if-eqz v1, :cond_9

    .line 147
    .line 148
    sget-object v1, Lׅ/p20;->f:Lׅ/pt1;

    .line 149
    .line 150
    iget v1, v1, Lׅ/zf0;->А:I

    .line 151
    .line 152
    if-lez v1, :cond_9

    .line 153
    .line 154
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eq v0, v4, :cond_9

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_9
    iget-object p1, p1, Lׅ/ju;->С:Lׅ/u82;

    .line 162
    .line 163
    invoke-interface {p1, p2, v5}, Lׅ/u82;->К(Landroid/content/Intent;I)V

    .line 164
    .line 165
    .line 166
    :cond_a
    :goto_1
    return-void
.end method
