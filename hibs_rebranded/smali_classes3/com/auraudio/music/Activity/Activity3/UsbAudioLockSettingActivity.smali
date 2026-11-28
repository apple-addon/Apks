.class public Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;,
        Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;,
        Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;

.field public c:I

.field public d:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->c:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->J3(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;

    .line 2
    .line 3
    return-object p0
.end method

.method private D3()[I
    .locals 3

    .line 1
    const v0, 0x7f130231

    .line 2
    .line 3
    .line 4
    const v1, 0x7f130368

    .line 5
    .line 6
    .line 7
    const v2, 0x7f13074d

    .line 8
    .line 9
    .line 10
    filled-new-array {v2, v0, v1}, [I

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method private F3()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f130757

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    const v1, 0x7f130759

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    const v1, 0x7f13075a

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public static synthetic G3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic H3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private J3(Landroid/content/Context;I)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5d

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->F3()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/CharSequence;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0d00ca

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const v2, 0x7f0a092c

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/widget/TextView;

    .line 48
    .line 49
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->D3()[I

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    aget p2, v2, p2

    .line 54
    .line 55
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 63
    .line 64
    new-instance p2, LB4/Q4;

    .line 65
    .line 66
    invoke-direct {p2, v0}, LB4/Q4;-><init>(LP6/A;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, LP6/A;->show()V

    .line 73
    .line 74
    .line 75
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

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic v3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->G3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->H3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->I3(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->C3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final C3(I)V
    .locals 5

    .line 1
    const/16 v0, 0xe3

    .line 2
    .line 3
    const/16 v1, 0xe6

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz p1, :cond_4

    .line 8
    .line 9
    if-eq p1, v3, :cond_0

    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    if-eq p1, v4, :cond_1

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v4}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkRender()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_1

    .line 24
    .line 25
    const p1, 0x7f1301fd

    .line 26
    .line 27
    .line 28
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->c:I

    .line 33
    .line 34
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;

    .line 35
    .line 36
    invoke-virtual {v4}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v4}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkRender()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->getRender(I)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0, v3, v3}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->enableVolCtrl(ZZ)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->getRender(I)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0, v3, v3}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->enableVolCtrl(ZZ)V

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-ne p1, v3, :cond_3

    .line 77
    .line 78
    const/4 v2, 0x1

    .line 79
    :cond_3
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setUacDsdVolumeLock(Z)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    iput v2, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->c:I

    .line 84
    .line 85
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkRender()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_5

    .line 94
    .line 95
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1, v1}, Lcom/hiby/music/sdk/MediaPlayer;->getRender(I)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1, v2, v3}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->enableVolCtrl(ZZ)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_5
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->getRender(I)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1, v2, v3}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->enableVolCtrl(ZZ)V

    .line 116
    .line 117
    .line 118
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;

    .line 119
    .line 120
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public final E3()I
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
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/16 v2, 0xe6

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/MediaPlayer;->getRender(I)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isVolCtrlEnable()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    return v1

    .line 29
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const/16 v2, 0xe3

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/MediaPlayer;->getRender(I)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isVolCtrlEnable()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacVolumeLockFormOnline()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    :cond_1
    return v1

    .line 66
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacDsdVolumeLock()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    const/4 v0, 0x1

    .line 77
    return v0

    .line 78
    :cond_3
    const/4 v0, 0x2

    .line 79
    return v0
.end method

.method public final I3(Ljava/lang/String;I)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    const v3, 0x7f1306da

    .line 18
    .line 19
    .line 20
    invoke-static {p0, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-direct {v2, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    const/high16 p1, 0x41200000    # 10.0f

    .line 36
    .line 37
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-virtual {v2, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 45
    .line 46
    .line 47
    const/high16 p1, 0x41700000    # 15.0f

    .line 48
    .line 49
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 50
    .line 51
    .line 52
    const p1, -0x777778

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 62
    .line 63
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$b;

    .line 64
    .line 65
    invoke-direct {v1, p0, p2, v0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;ILP6/A;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 72
    .line 73
    new-instance p2, LB4/R4;

    .line 74
    .line 75
    invoke-direct {p2, v0}, LB4/R4;-><init>(LP6/A;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, LP6/A;->show()V

    .line 82
    .line 83
    .line 84
    new-instance p1, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$c;

    .line 85
    .line 86
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;LP6/A;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d005e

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
    new-instance v0, LB4/P4;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LB4/P4;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)V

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
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v1, 0x7f13074c

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    const v0, 0x7f0a03e9

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/ImageButton;

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 61
    .line 62
    .line 63
    const v1, 0x7f1300fa

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$a;

    .line 74
    .line 75
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->E3()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    iput v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->c:I

    .line 86
    .line 87
    const v1, 0x7f0a04b2

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Landroid/widget/ListView;

    .line 95
    .line 96
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->a:Landroid/widget/ListView;

    .line 97
    .line 98
    const/4 v2, 0x0

    .line 99
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 100
    .line 101
    .line 102
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;

    .line 103
    .line 104
    invoke-direct {v1, p0, p0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;Landroid/content/Context;)V

    .line 105
    .line 106
    .line 107
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;

    .line 108
    .line 109
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->F3()Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v1, v2}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->b(Ljava/util/List;)V

    .line 114
    .line 115
    .line 116
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->a:Landroid/widget/ListView;

    .line 117
    .line 118
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 121
    .line 122
    .line 123
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->a:Landroid/widget/ListView;

    .line 124
    .line 125
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;

    .line 126
    .line 127
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 131
    .line 132
    .line 133
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_0

    .line 138
    .line 139
    const/4 v1, 0x0

    .line 140
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 144
    .line 145
    .line 146
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->d:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;

    .line 147
    .line 148
    if-nez p1, :cond_1

    .line 149
    .line 150
    new-instance p1, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;

    .line 151
    .line 152
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)V

    .line 153
    .line 154
    .line 155
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->d:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;

    .line 156
    .line 157
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->d:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;

    .line 162
    .line 163
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 164
    .line 165
    .line 166
    const p1, 0x7f0a01ec

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 174
    .line 175
    .line 176
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->d:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
