.class public Lcom/auraudio/music/Activity/AudioPlayActivity$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AudioPlayActivity;->y4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public isMmqMusic(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/16 v1, 0x8

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 61
    .line 62
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->g4(Lcom/auraudio/music/Activity/AudioPlayActivity;Z)Z

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->h4(Lcom/auraudio/music/Activity/AudioPlayActivity;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    :goto_1
    return-void
.end method

.method public onMmqUIUpdateForMeta(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto/16 :goto_1

    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x1

    .line 20
    const/4 v1, 0x0

    .line 21
    if-ne p1, v0, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 24
    .line 25
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->g4(Lcom/auraudio/music/Activity/AudioPlayActivity;Z)Z

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const v0, 0x7f1303cf

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v2, 0x2

    .line 60
    if-ne p1, v2, :cond_2

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 63
    .line 64
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->g4(Lcom/auraudio/music/Activity/AudioPlayActivity;Z)Z

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 77
    .line 78
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 86
    .line 87
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const v0, 0x7f1303e4

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    const/4 v2, 0x3

    .line 99
    if-ne p1, v2, :cond_3

    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 102
    .line 103
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->g4(Lcom/auraudio/music/Activity/AudioPlayActivity;Z)Z

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 125
    .line 126
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    const v0, 0x7f1303e2

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 138
    .line 139
    invoke-static {p1, v1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->g4(Lcom/auraudio/music/Activity/AudioPlayActivity;Z)Z

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 143
    .line 144
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    const/16 v0, 0x8

    .line 149
    .line 150
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 154
    .line 155
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 160
    .line 161
    .line 162
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 163
    .line 164
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->h4(Lcom/auraudio/music/Activity/AudioPlayActivity;)V

    .line 165
    .line 166
    .line 167
    :cond_4
    :goto_1
    return-void
.end method

.method public onMmqUIUpdateForPathWhenCurrentMusicNotPlaying()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->g4(Lcom/auraudio/music/Activity/AudioPlayActivity;Z)Z

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->e4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageView;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->f4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const v1, 0x7f1303cf

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->h4(Lcom/auraudio/music/Activity/AudioPlayActivity;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_0
    return-void
.end method

.method public onSampleRateUpdate(ZFLjava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->T3(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsSonyHires(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 32
    .line 33
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/AudioPlayActivity;->U3(Lcom/auraudio/music/Activity/AudioPlayActivity;F)F

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->T3(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance p3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const/high16 v0, 0x447a0000    # 1000.0f

    .line 48
    .line 49
    div-float/2addr p2, v0

    .line 50
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string p2, " kHz"

    .line 54
    .line 55
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 67
    .line 68
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->T3(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/TextView;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$i;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 76
    .line 77
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->h4(Lcom/auraudio/music/Activity/AudioPlayActivity;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
