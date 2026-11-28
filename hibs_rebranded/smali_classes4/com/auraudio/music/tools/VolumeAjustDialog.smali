.class public Lcom/auraudio/music/tools/VolumeAjustDialog;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mDialog:Landroid/app/Dialog;

.field private mImgv:Landroid/widget/ImageView;

.field private progressBar:Landroid/widget/SeekBar;

.field private volume_text:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/VolumeAjustDialog;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/VolumeAjustDialog;->updateVolumeText(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private updateVolumeText(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    sget-object v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 14
    .line 15
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->volume_text:Landroid/widget/TextView;

    .line 22
    .line 23
    new-instance p2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v0, "HiByLink:"

    .line 29
    .line 30
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_2

    .line 44
    .line 45
    :cond_0
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    const/16 v1, 0xe3

    .line 50
    .line 51
    const-string v2, ":"

    .line 52
    .line 53
    if-eq p2, v1, :cond_3

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    const/16 v1, 0xe6

    .line 60
    .line 61
    if-ne p2, v1, :cond_1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    const/16 v1, 0xe8

    .line 69
    .line 70
    const v3, 0x7f13078f

    .line 71
    .line 72
    .line 73
    if-ne p2, v1, :cond_2

    .line 74
    .line 75
    iget-object p2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->volume_text:Landroid/widget/TextView;

    .line 76
    .line 77
    new-instance v0, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v1, "UAT "

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_2

    .line 108
    .line 109
    :cond_2
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    const/16 v0, 0xe7

    .line 114
    .line 115
    if-ne p2, v0, :cond_6

    .line 116
    .line 117
    iget-object p2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->volume_text:Landroid/widget/TextView;

    .line 118
    .line 119
    new-instance v0, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string v1, "HWA "

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 147
    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_3
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p2, v0}, Lcom/hiby/music/sdk/MediaPlayer;->getForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)I

    .line 155
    .line 156
    .line 157
    move-result p2

    .line 158
    const/4 v1, 0x2

    .line 159
    const-string v3, "USB "

    .line 160
    .line 161
    if-eq p2, v1, :cond_5

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasHwVolCtrl()Z

    .line 164
    .line 165
    .line 166
    move-result p2

    .line 167
    if-nez p2, :cond_4

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->volume_text:Landroid/widget/TextView;

    .line 171
    .line 172
    new-instance v0, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    const v1, 0x7f130792

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 205
    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_5
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->volume_text:Landroid/widget/TextView;

    .line 209
    .line 210
    new-instance v0, Ljava/lang/StringBuilder;

    .line 211
    .line 212
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    const v1, 0x7f130794

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 243
    .line 244
    .line 245
    :cond_6
    :goto_2
    return-void
.end method


# virtual methods
.method public dismissDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 18
    .line 19
    return-void
.end method

.method public isShowDialog()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public setProgress(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->progressBar:Landroid/widget/SeekBar;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-ltz p3, :cond_0

    .line 10
    .line 11
    if-ltz p4, :cond_0

    .line 12
    .line 13
    if-lt p4, p3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p4}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 16
    .line 17
    .line 18
    iget-object p4, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->progressBar:Landroid/widget/SeekBar;

    .line 19
    .line 20
    invoke-virtual {p4, p3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/VolumeAjustDialog;->updateVolumeText(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x1

    .line 28
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->progressBar:Landroid/widget/SeekBar;

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public showVolDialog(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/os/Handler;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/app/Dialog;

    .line 6
    .line 7
    const v1, 0x7f140322

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const v2, 0x7f0d02f0

    .line 29
    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-virtual {v0, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Lcom/auraudio/music/tools/VolumeAjustDialog$1;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Lcom/auraudio/music/tools/VolumeAjustDialog$1;-><init>(Lcom/auraudio/music/tools/VolumeAjustDialog;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 47
    .line 48
    .line 49
    const v2, 0x7f0a0788

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Landroid/widget/SeekBar;

    .line 57
    .line 58
    iput-object v2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->progressBar:Landroid/widget/SeekBar;

    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    iget-object v3, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->progressBar:Landroid/widget/SeekBar;

    .line 65
    .line 66
    invoke-virtual {v2, v3, v1}, Lcom/auraudio/music/skinloader/a;->l0(Landroid/widget/SeekBar;Z)V

    .line 67
    .line 68
    .line 69
    const v1, 0x7f0a0a03

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Landroid/widget/ImageView;

    .line 77
    .line 78
    iput-object v1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mImgv:Landroid/widget/ImageView;

    .line 79
    .line 80
    const v1, 0x7f0a0a05

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Landroid/widget/TextView;

    .line 88
    .line 89
    iput-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->volume_text:Landroid/widget/TextView;

    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 92
    .line 93
    new-instance v1, Lcom/auraudio/music/tools/VolumeAjustDialog$2;

    .line 94
    .line 95
    invoke-direct {v1, p0, p2, p3, p1}, Lcom/auraudio/music/tools/VolumeAjustDialog$2;-><init>(Lcom/auraudio/music/tools/VolumeAjustDialog;Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/os/Handler;Landroid/app/Activity;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->progressBar:Landroid/widget/SeekBar;

    .line 102
    .line 103
    new-instance v1, Lcom/auraudio/music/tools/VolumeAjustDialog$3;

    .line 104
    .line 105
    invoke-direct {v1, p0, p3, p2, p1}, Lcom/auraudio/music/tools/VolumeAjustDialog$3;-><init>(Lcom/auraudio/music/tools/VolumeAjustDialog;Landroid/os/Handler;Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/app/Activity;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 109
    .line 110
    .line 111
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 116
    .line 117
    .line 118
    move-result-object p3

    .line 119
    invoke-virtual {p3}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 120
    .line 121
    .line 122
    move-result p3

    .line 123
    if-eqz p2, :cond_5

    .line 124
    .line 125
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    sget-object v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    const v1, 0x7f0801f7

    .line 136
    .line 137
    .line 138
    if-eqz v0, :cond_1

    .line 139
    .line 140
    iget-object p3, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mImgv:Landroid/widget/ImageView;

    .line 141
    .line 142
    invoke-virtual {p3, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_1
    const/16 v0, 0xe3

    .line 147
    .line 148
    if-eq p3, v0, :cond_3

    .line 149
    .line 150
    const/16 v0, 0xe6

    .line 151
    .line 152
    if-ne p3, v0, :cond_2

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_2
    iget-object p3, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mImgv:Landroid/widget/ImageView;

    .line 156
    .line 157
    invoke-virtual {p3, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_3
    :goto_0
    iget-object p3, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mImgv:Landroid/widget/ImageView;

    .line 162
    .line 163
    const v0, 0x7f080543

    .line 164
    .line 165
    .line 166
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 167
    .line 168
    .line 169
    :goto_1
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->hasVolCtrl()Z

    .line 170
    .line 171
    .line 172
    move-result p3

    .line 173
    if-eqz p3, :cond_4

    .line 174
    .line 175
    iget-object p3, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->progressBar:Landroid/widget/SeekBar;

    .line 176
    .line 177
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getMaxVolLevel()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    invoke-virtual {p3, v0}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 182
    .line 183
    .line 184
    :cond_4
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurVolLevel()I

    .line 185
    .line 186
    .line 187
    move-result p3

    .line 188
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/VolumeAjustDialog;->updateVolumeText(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    .line 189
    .line 190
    .line 191
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 192
    .line 193
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    if-nez p1, :cond_6

    .line 198
    .line 199
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 200
    .line 201
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 202
    .line 203
    .line 204
    :cond_6
    invoke-virtual {p0}, Lcom/auraudio/music/tools/VolumeAjustDialog;->translucentStatusbar()V

    .line 205
    .line 206
    .line 207
    return-void
.end method

.method public translucentStatusbar()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog;->mDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v2, 0x1c

    .line 14
    .line 15
    if-lt v1, v2, :cond_0

    .line 16
    .line 17
    const/high16 v1, -0x1000000

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
