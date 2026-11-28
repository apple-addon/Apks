.class public Lcom/auraudio/music/Activity/UsbAudioSettingActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;,
        Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/ImageButton;

.field public c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public j:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;

.field public k:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setUacWorkMode(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$onCreate$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;LZ6/n;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->G3(LZ6/n;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->H3(Z)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->I3(Landroid/content/DialogInterface;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->J3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->B3()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final B3()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkRender()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const v1, 0x7f130757

    .line 10
    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/16 v2, 0xe6

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/MediaPlayer;->getRender(I)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isVolCtrlEnable()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    return v1

    .line 31
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkRender()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/16 v2, 0xe3

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/MediaPlayer;->getRender(I)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isVolCtrlEnable()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacVolumeLockFormOnline()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    :cond_1
    return v1

    .line 68
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacDsdVolumeLock()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_3

    .line 77
    .line 78
    const v0, 0x7f13075a

    .line 79
    .line 80
    .line 81
    return v0

    .line 82
    :cond_3
    const v0, 0x7f130759

    .line 83
    .line 84
    .line 85
    return v0
.end method

.method public final C3()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacSampleBit()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x7f13074a

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v2, 0x1

    .line 27
    new-array v2, v2, [Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    aput-object v0, v2, v3

    .line 31
    .line 32
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const v1, 0x7f130656

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :goto_0
    return-object v0
.end method

.method public final D3(I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130656

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq p1, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const v0, 0x7f130658

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const v0, 0x7f130657

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :goto_0
    return-object v0
.end method

.method public final E3()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;-><init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->j:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;

    .line 7
    .line 8
    const v0, 0x7f0a09a7

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacWorkMode()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "usb_audio_work_mode"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p0}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 45
    .line 46
    const v1, 0x7f130718

    .line 47
    .line 48
    .line 49
    const v2, 0x7f080546

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p0, v2, v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0a09a6

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 65
    .line 66
    new-instance v1, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$b;

    .line 67
    .line 68
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$b;-><init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 75
    .line 76
    const v1, 0x7f130758

    .line 77
    .line 78
    .line 79
    const v3, 0x7f080547

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, p0, v3, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->f(Landroid/content/Context;II)V

    .line 83
    .line 84
    .line 85
    const v0, 0x7f0a0295

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 93
    .line 94
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->L3()V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 100
    .line 101
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->j:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 107
    .line 108
    const v1, 0x7f130233

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, p0, v3, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->f(Landroid/content/Context;II)V

    .line 112
    .line 113
    .line 114
    const v0, 0x7f0a09ac

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 122
    .line 123
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 124
    .line 125
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->j:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 131
    .line 132
    const v1, 0x7f130756

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, p0, v2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->f(Landroid/content/Context;II)V

    .line 136
    .line 137
    .line 138
    const v0, 0x7f0a09a4

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 146
    .line 147
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 148
    .line 149
    const v1, 0x7f1305b5

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, p0, v2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->f(Landroid/content/Context;II)V

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 156
    .line 157
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->j:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    .line 161
    .line 162
    const v0, 0x7f0a09ab

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 170
    .line 171
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 172
    .line 173
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacResetAlt()Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 182
    .line 183
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 191
    .line 192
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    const-string v1, "USB_RESET_ALT"

    .line 197
    .line 198
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 202
    .line 203
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {v0, p0}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 208
    .line 209
    .line 210
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 211
    .line 212
    const v1, 0x7f1305a3

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, p0, v2, v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 216
    .line 217
    .line 218
    const v0, 0x7f0a09a8

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 226
    .line 227
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 228
    .line 229
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 234
    .line 235
    const/16 v2, 0x21

    .line 236
    .line 237
    if-ne v1, v2, :cond_0

    .line 238
    .line 239
    const/4 v1, 0x1

    .line 240
    goto :goto_0

    .line 241
    :cond_0
    const/4 v1, 0x0

    .line 242
    :goto_0
    const-string v2, "dac_out_send_mutedata_config"

    .line 243
    .line 244
    invoke-virtual {v0, v2, p0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 249
    .line 250
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 258
    .line 259
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 264
    .line 265
    .line 266
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 267
    .line 268
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v0, p0}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 273
    .line 274
    .line 275
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 276
    .line 277
    const v1, 0x7f130348

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0, p0, v3, v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->F3()V

    .line 284
    .line 285
    .line 286
    return-void
.end method

.method public final F3()V
    .locals 6

    .line 1
    const v0, 0x7f0a007b

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 9
    .line 10
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const/4 v4, 0x1

    .line 23
    const-string v5, "usbhid_cover_enable"

    .line 24
    .line 25
    invoke-virtual {v2, v5, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, LZ6/n;->s1(Z)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v2, Lcom/auraudio/music/Activity/a4;

    .line 44
    .line 45
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/Activity/a4;-><init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;LZ6/n;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final synthetic G3(LZ6/n;Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string v0, "usbhid_cover_enable"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p2, v0, p3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    invoke-virtual {p1, p2}, LZ6/n;->s1(Z)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendCurrentCover()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p1}, LZ6/n;->R0()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-virtual {p1, p2}, LZ6/n;->s1(Z)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    new-instance p3, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$c;

    .line 44
    .line 45
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$c;-><init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;LZ6/n;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, p3}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendDefaultCover(LZ6/q;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    return-void
.end method

.method public final synthetic I3(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->L3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final J3()V
    .locals 2

    .line 1
    new-instance v0, LP6/b0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/b0;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LP6/b0;->m()LP6/A;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/auraudio/music/Activity/c4;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/c4;-><init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final K3(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "dac_out_send_mutedata_config"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->startTrackMuteData()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->clickstopTrackMuteData()V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public final L3()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacDsdCompensate()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 10
    .line 11
    const-string v2, "dB"

    .line 12
    .line 13
    new-instance v3, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "+"

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :goto_1
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, -0x1

    .line 15
    sparse-switch v0, :sswitch_data_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :sswitch_0
    const-string v0, "dac_out_send_mutedata_config"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x2

    .line 29
    goto :goto_0

    .line 30
    :sswitch_1
    const-string v0, "usb_audio_work_mode"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :sswitch_2
    const-string v0, "USB_RESET_ALT"

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v1, 0x0

    .line 51
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :pswitch_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->K3(Z)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :pswitch_1
    new-instance p1, Ljava/lang/Thread;

    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/music/Activity/b4;

    .line 62
    .line 63
    invoke-direct {v0, p2}, Lcom/auraudio/music/Activity/b4;-><init>(Z)V

    .line 64
    .line 65
    .line 66
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :pswitch_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setUacResetAlt(Z)V

    .line 78
    .line 79
    .line 80
    :goto_1
    return-void

    .line 81
    :sswitch_data_0
    .sparse-switch
        -0x26e306a2 -> :sswitch_2
        -0xc7d3bd3 -> :sswitch_1
        0x6b8cc1f1 -> :sswitch_0
    .end sparse-switch

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d02e8

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0a07d2

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 18
    .line 19
    new-instance v0, Lcom/auraudio/music/Activity/Z3;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Z3;-><init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 25
    .line 26
    .line 27
    const p1, 0x7f0a094a

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/widget/TextView;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->a:Landroid/widget/TextView;

    .line 37
    .line 38
    const v0, 0x7f13074b

    .line 39
    .line 40
    .line 41
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    const p1, 0x7f0a03e9

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Landroid/widget/ImageButton;

    .line 56
    .line 57
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->b:Landroid/widget/ImageButton;

    .line 58
    .line 59
    new-instance v0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$a;

    .line 60
    .line 61
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$a;-><init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->E3()V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->k:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 71
    .line 72
    if-nez p1, :cond_0

    .line 73
    .line 74
    new-instance p1, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 75
    .line 76
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;-><init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->k:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 80
    .line 81
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->k:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 88
    .line 89
    .line 90
    const p1, 0x7f0a01ec

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->k:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->k:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->k:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 16
    .line 17
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacBusSpeed()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->D3(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->C3()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->B3()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
