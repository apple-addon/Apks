.class public Lcom/auraudio/music/Presenter/PeqActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/K;
.implements LP6/Q0$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;,
        Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;,
        Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnlinePeqData;,
        Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldPeqData;,
        Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldBandItem;,
        Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnResetConfirmCallback;
    }
.end annotation


# static fields
.field public static final REQUEST_IMAGE:I = 0x9


# instance fields
.field private final bandItemsMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;",
            ">;"
        }
    .end annotation
.end field

.field private destroyed:Z

.field private formDialog:Landroid/app/Dialog;

.field private final getAllPeqValuesTimeoutRunnable:Ljava/lang/Runnable;

.field private localDataAdapter:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;",
            ">;"
        }
    .end annotation
.end field

.field public mActivity:Landroid/app/Activity;

.field private onlineDataAdapter:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;",
            ">;"
        }
    .end annotation
.end field

.field peqActivity:Lt5/K$a;

.field private final peqData:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

.field private preamp:I

.field private retrofit:Lretrofit2/Retrofit;

.field private timeoutDialog:Landroid/app/AlertDialog;

.field private final usbHiDDevicesConnectedLisenter:Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;

.field private final usbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

.field private final waitForUsbHidRunnable:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lt5/K$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/Presenter/F2;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/F2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->usbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/Presenter/G2;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/G2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->waitForUsbHidRunnable:Ljava/lang/Runnable;

    .line 17
    .line 18
    new-instance v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$9;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$9;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->usbHiDDevicesConnectedLisenter:Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 26
    .line 27
    invoke-direct {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqData:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 31
    .line 32
    new-instance v0, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->bandItemsMap:Ljava/util/Map;

    .line 38
    .line 39
    new-instance v0, Lcom/auraudio/music/Presenter/H2;

    .line 40
    .line 41
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/H2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getAllPeqValuesTimeoutRunnable:Ljava/lang/Runnable;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 47
    .line 48
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 49
    .line 50
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1, p0}, LP6/Q0;->c(LP6/Q0$a;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public static synthetic a(Landroid/widget/CheckBox;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$showPluginEditFormDialog$11(Landroid/widget/CheckBox;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->importDataToLocal(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)LK6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->onlineDataAdapter:LK6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->preamp:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/Presenter/PeqActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->preamp:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqData:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->bandItemsMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getAllPeqValuesTimeoutRunnable:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/PeqActivityPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getAllPeqValuesFromUsbHid(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$new$7(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$importDataFromLocal$5(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    return-void
.end method

.method private currentPeqDataToBytes(Ljava/lang/String;)[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v1, 0x4

    .line 11
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    array-length v3, p1

    .line 16
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v2}, Ljava/io/OutputStream;->write([B)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 28
    .line 29
    .line 30
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 35
    .line 36
    invoke-interface {v2}, Lt5/K$a;->U1()D

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    double-to-float v2, v2

    .line 41
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 53
    .line 54
    invoke-interface {p1}, Lt5/K$a;->m0()Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_0

    .line 67
    .line 68
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Lq6/a;

    .line 73
    .line 74
    iget v3, v2, Lq6/a;->h:I

    .line 75
    .line 76
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 77
    .line 78
    .line 79
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v2}, Lq6/a;->a()D

    .line 84
    .line 85
    .line 86
    move-result-wide v4

    .line 87
    double-to-float v4, v4

    .line 88
    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v0, v3}, Ljava/io/OutputStream;->write([B)V

    .line 97
    .line 98
    .line 99
    iget-boolean v3, v2, Lq6/a;->b:Z

    .line 100
    .line 101
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 102
    .line 103
    .line 104
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v2}, Lq6/a;->b()D

    .line 109
    .line 110
    .line 111
    move-result-wide v4

    .line 112
    double-to-float v4, v4

    .line 113
    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v0, v3}, Ljava/io/OutputStream;->write([B)V

    .line 122
    .line 123
    .line 124
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v2}, Lq6/a;->c()D

    .line 129
    .line 130
    .line 131
    move-result-wide v4

    .line 132
    double-to-float v2, v4

    .line 133
    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v0, v2}, Ljava/io/OutputStream;->write([B)V

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_0
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    return-object p1
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$onSaveMixerValueClick$2(Ljava/lang/String;)V

    return-void
.end method

.method private doParseAndImportPeqData(Ljava/lang/String;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/qr/QrManager;->decodeQrcodeByDecoder(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;
    :try_end_0
    .catch Lcom/auraudio/music/qr/QrManager$BusinessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 16
    .line 17
    const-string v2, "KEY_PEQ"

    .line 18
    .line 19
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->isExists(Ljava/lang/String;Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 30
    .line 31
    const v2, 0x7f13052e

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lcom/auraudio/music/Presenter/s2;

    .line 42
    .line 43
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/s2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 44
    .line 45
    .line 46
    const-string v1, "peq"

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    invoke-virtual {p0, v1, v2, p1, v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->importDataFromLocal(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :catch_0
    move-exception p1

    .line 58
    goto :goto_0

    .line 59
    :catch_1
    move-exception p1

    .line 60
    goto :goto_1

    .line 61
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 69
    .line 70
    const v1, 0x7f130340

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method private doSaveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    const p3, 0x7f130534

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    const p3, 0x7f13029a

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const-string v4, ""

    .line 70
    .line 71
    invoke-virtual {p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    move-object v1, p1

    .line 76
    move-object v6, p2

    .line 77
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    new-instance v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$13;

    .line 86
    .line 87
    invoke-direct {v1, p0, p3}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$13;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->savePluginConfigToServer(Ljava/lang/String;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method private downloadPeqData(Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getRetrofit()Lretrofit2/Retrofit;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;->getUrl()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;->downloadFile(Ljava/lang/String;)Lja/B;

    move-result-object v0

    .line 2
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 3
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$2;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;)V

    .line 4
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    return-void
.end method

.method public static synthetic e(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$showResetMixerSettings$16(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$showPluginEditFormDialog$13(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$showPluginEditFormDialog$14()V

    return-void
.end method

.method private getAllPeqValuesFromUsbHid(I)V
    .locals 2

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 4
    .line 5
    invoke-interface {p1}, Lt5/K$a;->I()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lt5/K$a;->Q0(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p1, v1}, LZ6/n;->o1(ILZ6/d;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private getDataFromLocal()V
    .locals 0

    return-void
.end method

.method private getRetrofit()Lretrofit2/Retrofit;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->retrofit:Lretrofit2/Retrofit;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lokhttp3/logging/HttpLoggingInterceptor;

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/Presenter/J2;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/J2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Lokhttp3/logging/HttpLoggingInterceptor;-><init>(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lokhttp3/logging/HttpLoggingInterceptor$Level;->BODY:Lokhttp3/logging/HttpLoggingInterceptor$Level;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lokhttp3/logging/HttpLoggingInterceptor;->setLevel(Lokhttp3/logging/HttpLoggingInterceptor$Level;)Lokhttp3/logging/HttpLoggingInterceptor;

    .line 19
    .line 20
    .line 21
    new-instance v1, Lokhttp3/OkHttpClient$Builder;

    .line 22
    .line 23
    invoke-direct {v1}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 31
    .line 32
    const-wide/16 v2, 0xa

    .line 33
    .line 34
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getX509TrustManager()Ljavax/net/ssl/X509TrustManager;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v1, v2}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, LH2/p;

    .line 67
    .line 68
    invoke-direct {v1}, LH2/p;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/OkHttpClient$Builder;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const/4 v1, 0x1

    .line 76
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->retryOnConnectionFailure(Z)Lokhttp3/OkHttpClient$Builder;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, Lretrofit2/Retrofit$Builder;

    .line 85
    .line 86
    invoke-direct {v1}, Lretrofit2/Retrofit$Builder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, v0}, Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->otaServerUrl()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {}, Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;->create()Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addCallAdapterFactory(Lretrofit2/CallAdapter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v1}, Lretrofit2/converter/gson/GsonConverterFactory;->create(Lcom/google/gson/Gson;)Lretrofit2/converter/gson/GsonConverterFactory;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->retrofit:Lretrofit2/Retrofit;

    .line 126
    .line 127
    return-object v0
.end method

.method public static synthetic h(Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnResetConfirmCallback;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$showResetMixerSettings$15(Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnResetConfirmCallback;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p10}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$showPluginEditFormDialog$12(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method

.method private importDataToLocal(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method private isValidPeqData(Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string v0, "hiby://plg_peq/"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public static synthetic j(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$importDataFromLocal$4(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$new$8()V

    return-void
.end method

.method public static synthetic l(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$showPluginEditFormDialog$10(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method private synthetic lambda$doParseAndImportPeqData$9(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const v2, 0x7f1304e6

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 18
    .line 19
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private static synthetic lambda$getDataFromServer$0(Lokhttp3/ResponseBody;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnlinePeqData;

    .line 10
    .line 11
    invoke-virtual {v0, p0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnlinePeqData;

    .line 16
    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    const-string p0, "onlinePeqData is null"

    .line 20
    .line 21
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance p0, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnlinePeqData;->result:Ljava/util/List;

    .line 31
    .line 32
    return-object p0
.end method

.method private synthetic lambda$getRetrofit$1(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isApkInDebug(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v1, "log: "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v0, "http request"

    .line 27
    .line 28
    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method private synthetic lambda$importDataFromLocal$4(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const v2, 0x7f1304e6

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 18
    .line 19
    iget-object p2, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v0, p2}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 25
    .line 26
    invoke-interface {p2, p1}, Lt5/K$a;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private synthetic lambda$importDataFromLocal$5(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const v2, 0x7f13052e

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/Presenter/E2;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/E2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "peq"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {p0, v1, v2, p1, v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private synthetic lambda$new$6(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$new$7(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 2
    .line 3
    .line 4
    const/16 p1, 0xb

    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getAllPeqValuesFromUsbHid(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$new$8()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/K$a;->I()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->timeoutDialog:Landroid/app/AlertDialog;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    const-string v1, ""

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const v1, 0x7f13059e

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Lcom/auraudio/music/Presenter/C2;

    .line 43
    .line 44
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/C2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 45
    .line 46
    .line 47
    const v2, 0x7f1300ec

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, Lcom/auraudio/music/Presenter/D2;

    .line 55
    .line 56
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/D2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 57
    .line 58
    .line 59
    const v2, 0x7f1305ab

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->timeoutDialog:Landroid/app/AlertDialog;

    .line 71
    .line 72
    return-void
.end method

.method private synthetic lambda$onSaveMixerValueClick$2(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    const v1, 0x7f1302a5

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showSavePeqFormDialog()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    const v1, 0x7f1302a6

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->createQrcodeAndShow()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 40
    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v2, "from:"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method private synthetic lambda$showImport$3(Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    const v1, 0x7f130326

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showImportExportDialog()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    const v1, 0x7f130327

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const-string p1, "android.permission.CAMERA"

    .line 36
    .line 37
    filled-new-array {p1}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const/4 p1, 0x0

    .line 42
    aget-object p1, v2, p1

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    invoke-static {v0, p1}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 55
    .line 56
    invoke-direct {v0, p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;-><init>(Landroid/app/Activity;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 60
    .line 61
    const p1, 0x7f1304f8

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 69
    .line 70
    const v4, 0x7f130509

    .line 71
    .line 72
    .line 73
    invoke-static {p1, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    new-instance v5, Lcom/auraudio/music/Presenter/PeqActivityPresenter$5;

    .line 78
    .line 79
    invoke-direct {v5, p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->checkPermissionsAndAcquire(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_1
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 91
    .line 92
    const/4 v1, 0x2

    .line 93
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/qr/QrManager;->startScan(Landroid/app/Activity;I)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 98
    .line 99
    const v1, 0x7f130325

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_3

    .line 111
    .line 112
    new-instance p1, Landroid/content/Intent;

    .line 113
    .line 114
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v0, "android.intent.action.PICK"

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 120
    .line 121
    .line 122
    const-string v0, "image/*"

    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 125
    .line 126
    .line 127
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 128
    .line 129
    const/16 v1, 0x9

    .line 130
    .line 131
    invoke-virtual {v0, p1, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :catchall_0
    move-exception p1

    .line 136
    goto :goto_0

    .line 137
    :catch_0
    move-exception p1

    .line 138
    goto :goto_1

    .line 139
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    const v1, 0x7f130485

    .line 148
    .line 149
    .line 150
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 154
    .line 155
    .line 156
    :goto_2
    return-void

    .line 157
    :cond_3
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 158
    .line 159
    new-instance v1, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 162
    .line 163
    .line 164
    const-string v2, "from:"

    .line 165
    .line 166
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    return-void
.end method

.method private static synthetic lambda$showPluginEditFormDialog$10(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "soundConfigSaveToServer"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, v0, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static synthetic lambda$showPluginEditFormDialog$11(Landroid/widget/CheckBox;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    xor-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$showPluginEditFormDialog$12(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p10

    .line 5
    invoke-static {p10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result p10

    .line 9
    if-eqz p10, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    const p3, 0x7f13044e

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 29
    .line 30
    .line 31
    move-result-object p10

    .line 32
    invoke-interface {p10}, Ljava/lang/CharSequence;->length()I

    .line 33
    .line 34
    .line 35
    move-result p10

    .line 36
    const/16 v0, 0x1e

    .line 37
    .line 38
    if-le p10, v0, :cond_1

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    const p3, 0x7f13044d

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    invoke-virtual {p3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 58
    .line 59
    .line 60
    move-result-object p10

    .line 61
    invoke-interface {p10}, Ljava/lang/CharSequence;->length()I

    .line 62
    .line 63
    .line 64
    move-result p10

    .line 65
    const/16 v0, 0x32

    .line 66
    .line 67
    if-le p10, v0, :cond_2

    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance p2, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    iget-object p3, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 79
    .line 80
    const p4, 0x7f1301f6

    .line 81
    .line 82
    .line 83
    invoke-virtual {p3, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_2
    invoke-virtual {p4}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 102
    .line 103
    .line 104
    move-result p10

    .line 105
    const v0, 0x7f13029a

    .line 106
    .line 107
    .line 108
    const v1, 0x7f130534

    .line 109
    .line 110
    .line 111
    if-eqz p10, :cond_4

    .line 112
    .line 113
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 114
    .line 115
    .line 116
    move-result-object p10

    .line 117
    invoke-virtual {p10}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 118
    .line 119
    .line 120
    move-result-object p10

    .line 121
    if-nez p10, :cond_3

    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 128
    .line 129
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_3
    iget-object p10, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 138
    .line 139
    invoke-virtual {p10}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 140
    .line 141
    .line 142
    move-result-object p10

    .line 143
    invoke-static {p10}, LO5/g;->h(Landroid/content/Context;)Z

    .line 144
    .line 145
    .line 146
    move-result p10

    .line 147
    if-nez p10, :cond_4

    .line 148
    .line 149
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 154
    .line 155
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_4
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-virtual {p3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p3

    .line 187
    if-eqz p5, :cond_5

    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_5
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->newPeqDataWithCurrent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 191
    .line 192
    .line 193
    move-result-object p5

    .line 194
    :goto_0
    const-string p10, "KEY_PEQ"

    .line 195
    .line 196
    if-eqz p6, :cond_7

    .line 197
    .line 198
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 199
    .line 200
    .line 201
    move-result-object p6

    .line 202
    invoke-virtual {p6, p10, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->isExists(Ljava/lang/String;Ljava/lang/String;)Z

    .line 203
    .line 204
    .line 205
    move-result p6

    .line 206
    if-eqz p6, :cond_6

    .line 207
    .line 208
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 213
    .line 214
    const p3, 0x7f13052e

    .line 215
    .line 216
    .line 217
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :cond_6
    new-instance p6, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 226
    .line 227
    invoke-direct {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-virtual {p6, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {p6, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    new-instance p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 240
    .line 241
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p3

    .line 245
    invoke-direct {p2, p3, p1, p5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 249
    .line 250
    .line 251
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    invoke-virtual {p2, p10, p6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 256
    .line 257
    .line 258
    new-instance p8, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 259
    .line 260
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    const/4 p3, 0x0

    .line 265
    invoke-direct {p8, p2, p1, p3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 266
    .line 267
    .line 268
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    invoke-virtual {p2, p8}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 273
    .line 274
    .line 275
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 276
    .line 277
    invoke-interface {p2, p1}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    if-eqz p7, :cond_9

    .line 281
    .line 282
    invoke-interface {p7, p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;->onSuccess(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 283
    .line 284
    .line 285
    goto :goto_1

    .line 286
    :cond_7
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 287
    .line 288
    .line 289
    move-result-object p6

    .line 290
    invoke-virtual {p8}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object p7

    .line 294
    invoke-virtual {p6, p10, p7}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 295
    .line 296
    .line 297
    move-result-object p6

    .line 298
    invoke-virtual {p6, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p6, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    new-instance p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 308
    .line 309
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object p3

    .line 313
    invoke-direct {p2, p3, p1, p5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 317
    .line 318
    .line 319
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 320
    .line 321
    .line 322
    move-result-object p2

    .line 323
    invoke-virtual {p2, p10, p6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->updateDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)Z

    .line 324
    .line 325
    .line 326
    move-result p2

    .line 327
    if-nez p2, :cond_8

    .line 328
    .line 329
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    const-string p2, "update filed"

    .line 334
    .line 335
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    return-void

    .line 339
    :catch_0
    move-exception p1

    .line 340
    goto :goto_2

    .line 341
    :cond_8
    invoke-virtual {p8, p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setName(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 345
    .line 346
    .line 347
    move-result-object p2

    .line 348
    invoke-virtual {p2, p8}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getServerDataId()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object p2

    .line 355
    invoke-virtual {p8, p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerDataId(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 359
    .line 360
    invoke-interface {p2, p1}, Lt5/K$a;->o0(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 361
    .line 362
    .line 363
    :cond_9
    :goto_1
    invoke-virtual {p4}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 364
    .line 365
    .line 366
    move-result p1

    .line 367
    if-eqz p1, :cond_c

    .line 368
    .line 369
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    if-nez p1, :cond_a

    .line 378
    .line 379
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 384
    .line 385
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object p2

    .line 389
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    return-void

    .line 393
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 394
    .line 395
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 396
    .line 397
    .line 398
    move-result-object p1

    .line 399
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 400
    .line 401
    .line 402
    move-result p1

    .line 403
    if-nez p1, :cond_b

    .line 404
    .line 405
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 406
    .line 407
    .line 408
    move-result-object p1

    .line 409
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 410
    .line 411
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object p2

    .line 415
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    return-void

    .line 419
    :cond_b
    invoke-direct {p0, p9, p8, p6}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->doSaveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 420
    .line 421
    .line 422
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 423
    .line 424
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 425
    .line 426
    .line 427
    return-void

    .line 428
    :goto_2
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 429
    .line 430
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object p1

    .line 434
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    return-void
.end method

.method private synthetic lambda$showPluginEditFormDialog$13(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$showPluginEditFormDialog$14()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$showResetMixerSettings$15(Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnResetConfirmCallback;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnResetConfirmCallback;->onReset()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showResetMixerSettings$16(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$showImport$3(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic n(Lokhttp3/ResponseBody;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$getDataFromServer$0(Lokhttp3/ResponseBody;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic o(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$new$6(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic p(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$getRetrofit$1(Ljava/lang/String;)V

    return-void
.end method

.method private parseAutoEQ(Ljava/lang/String;Ljava/io/File;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-string v0, "\n"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "Filter\\s+(\\d{1,2}):\\s+(ON|OFF)\\s+(LSC|PK|HSC)\\s+Fc\\s+(.+)\\s+Hz\\s+Gain\\s+(.+)\\s+dB\\s+Q\\s+(.+)"

    .line 10
    .line 11
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "Preamp:\\s+(.+)\\s+dB"

    .line 16
    .line 17
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 22
    .line 23
    invoke-direct {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    const-string v5, "."

    .line 31
    .line 32
    invoke-virtual {v4, v5}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    const/4 v6, -0x1

    .line 37
    const/4 v7, 0x0

    .line 38
    if-eq v5, v6, :cond_0

    .line 39
    .line 40
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-nez v6, :cond_0

    .line 45
    .line 46
    invoke-virtual {v4, v7, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    :cond_0
    iput-object v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 51
    .line 52
    const-string v4, ""

    .line 53
    .line 54
    iput-object v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 57
    .line 58
    new-instance v4, Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 64
    .line 65
    array-length v4, v0

    .line 66
    const/4 v5, 0x0

    .line 67
    :goto_0
    if-ge v5, v4, :cond_8

    .line 68
    .line 69
    aget-object v6, v0, v5

    .line 70
    .line 71
    invoke-virtual {v1, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->find()Z

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    const/4 v10, 0x1

    .line 80
    if-eqz v9, :cond_5

    .line 81
    .line 82
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->groupCount()I

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    const/4 v9, 0x6

    .line 87
    if-ne v6, v9, :cond_4

    .line 88
    .line 89
    invoke-virtual {v8, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v8, v10}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    const/4 v6, 0x2

    .line 96
    invoke-virtual {v8, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    const/4 v12, 0x3

    .line 101
    invoke-virtual {v8, v12}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    const/4 v13, 0x4

    .line 106
    invoke-virtual {v8, v13}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v13

    .line 110
    const/4 v14, 0x5

    .line 111
    invoke-virtual {v8, v14}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v14

    .line 115
    invoke-virtual {v8, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    new-instance v9, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 120
    .line 121
    invoke-direct {v9}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string v15, "ON"

    .line 125
    .line 126
    invoke-virtual {v15, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v11

    .line 130
    iput v11, v9, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 131
    .line 132
    const-string v11, "PK"

    .line 133
    .line 134
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v11

    .line 138
    if-eqz v11, :cond_1

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_1
    const-string v10, "LSC"

    .line 142
    .line 143
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    if-eqz v10, :cond_3

    .line 148
    .line 149
    :cond_2
    const/4 v10, 0x0

    .line 150
    goto :goto_1

    .line 151
    :cond_3
    const-string v10, "HSC"

    .line 152
    .line 153
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    if-eqz v10, :cond_2

    .line 158
    .line 159
    const/4 v10, 0x2

    .line 160
    :goto_1
    iput v10, v9, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 161
    .line 162
    invoke-static {v13}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 163
    .line 164
    .line 165
    move-result-wide v10

    .line 166
    iput-wide v10, v9, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 167
    .line 168
    invoke-static {v14}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 169
    .line 170
    .line 171
    move-result-wide v10

    .line 172
    iput-wide v10, v9, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 173
    .line 174
    invoke-static {v8}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 175
    .line 176
    .line 177
    move-result-wide v10

    .line 178
    iput-wide v10, v9, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 179
    .line 180
    iget-object v6, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 181
    .line 182
    invoke-interface {v6, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_4
    new-instance v0, Ljava/lang/Exception;

    .line 187
    .line 188
    const-string v1, "autoEq \u6587\u4ef6\u683c\u5f0f\u5f02\u5e38 filter\u9700\u8981\u683c\u5f0f\u4e3a: Filter 1: ON LSC Fc 105 Hz Gain 0.5 dB Q 0.70"

    .line 189
    .line 190
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw v0

    .line 194
    :cond_5
    invoke-virtual {v2, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->find()Z

    .line 199
    .line 200
    .line 201
    move-result v8

    .line 202
    if-eqz v8, :cond_7

    .line 203
    .line 204
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->groupCount()I

    .line 205
    .line 206
    .line 207
    move-result v8

    .line 208
    if-ne v8, v10, :cond_6

    .line 209
    .line 210
    invoke-virtual {v6, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v6, v10}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    invoke-static {v6}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 218
    .line 219
    .line 220
    move-result-wide v8

    .line 221
    iput-wide v8, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 222
    .line 223
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 224
    .line 225
    goto/16 :goto_0

    .line 226
    .line 227
    :cond_6
    new-instance v0, Ljava/lang/Exception;

    .line 228
    .line 229
    const-string v1, "autoEq \u6587\u4ef6\u683c\u5f0f\u5f02\u5e38 preamp\u9700\u8981\u683c\u5f0f\u4e3a: Preamp: -6.1 dB"

    .line 230
    .line 231
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    throw v0

    .line 235
    :cond_7
    new-instance v0, Ljava/lang/Exception;

    .line 236
    .line 237
    const-string v1, "autoEq \u6587\u4ef6\u683c\u5f0f\u5f02\u5e38 \u53ea\u80fd\u6709 Filter \u53ca Preamp"

    .line 238
    .line 239
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    throw v0

    .line 243
    :cond_8
    return-object v3
.end method

.method public static synthetic q(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->lambda$doParseAndImportPeqData$9(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

.method private saveTempPeqData()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "_none_"

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 36
    .line 37
    iget-object v3, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 38
    .line 39
    const v4, 0x7f1303fe

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    iget-object v5, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 47
    .line 48
    invoke-virtual {v5, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const-string v5, ""

    .line 53
    .line 54
    invoke-virtual {p0, v4, v5, v5}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->newPeqDataWithCurrent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-direct {v2, v1, v3, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const-string v1, "KEY_PEQ"

    .line 62
    .line 63
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void
.end method

.method private showDeleteDialog(I)V
    .locals 0

    return-void
.end method

.method private showImportExportDialog()V
    .locals 2

    .line 1
    new-instance v0, LP6/d1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LP6/d1;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, LP6/d1;->Q(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private showSavePeqFormDialog()V
    .locals 2

    .line 1
    new-instance v0, LP6/d1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LP6/d1;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, LP6/d1;->u()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LP6/d1;->J()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private showTuningStyleDialog()V
    .locals 0

    return-void
.end method


# virtual methods
.method public changeToNone()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f1303fe

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/4 v3, 0x0

    .line 28
    const-string v4, "_none_"

    .line 29
    .line 30
    invoke-direct {v1, v4, v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public createQrcodeAndShow()V
    .locals 7

    .line 1
    :try_start_0
    const-string v0, "\u7528\u6237\u81ea\u5b9a\u4e49name"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->currentPeqDataToBytes(Ljava/lang/String;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "hiby://plg_peq/v1/"

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v4, 0x7f100004

    .line 20
    .line 21
    .line 22
    invoke-static {v0, v4}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    const/16 v4, 0x12c

    .line 27
    .line 28
    const/16 v5, 0x12c

    .line 29
    .line 30
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/qr/QrManager;->createQrcodeByEncoder(Ljava/lang/String;[BIILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 35
    .line 36
    check-cast v1, Lcom/auraudio/music/Activity/PEQActivity;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lcom/auraudio/music/Activity/PEQActivity;->f0(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Lcom/auraudio/music/qr/QrManager$BusinessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :catch_0
    move-exception v0

    .line 43
    goto :goto_0

    .line 44
    :catch_1
    move-exception v0

    .line 45
    goto :goto_1

    .line 46
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :goto_2
    return-void
.end method

.method public downloadPeqData(Ljava/lang/String;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lja/B<",
            "Lokhttp3/ResponseBody;",
            ">;"
        }
    .end annotation

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getRetrofit()Lretrofit2/Retrofit;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    invoke-interface {v0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;->downloadFile(Ljava/lang/String;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public getCachedConfigs()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v3, "peq"

    .line 22
    .line 23
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getCachedConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/ServerConfigList;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigList;->getList()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigList;->getList()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;->getList()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;->getList()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_1

    .line 74
    .line 75
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 80
    .line 81
    new-instance v4, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 82
    .line 83
    new-instance v5, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getId()Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v6, ""

    .line 96
    .line 97
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getTitle()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    const/4 v7, 0x0

    .line 109
    invoke-direct {v4, v5, v6, v7}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 110
    .line 111
    .line 112
    const/4 v5, 0x1

    .line 113
    invoke-virtual {v4, v5}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerConfig(Z)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getConfigInfo()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {v4, v5}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setConfigData(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerConfigData(Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_2
    return-object v0
.end method

.method public getCachedSystems()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "peq"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getCachedSystemPrefabs(Ljava/lang/String;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object v0
.end method

.method public getConfigsOnServer()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    invoke-direct {v1, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const-string v5, "peq"

    .line 66
    .line 67
    invoke-virtual {v2, v3, v5, v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->getPluginConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    new-instance v3, Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;

    .line 72
    .line 73
    invoke-direct {v3, p0, v0, v1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V

    .line 74
    .line 75
    .line 76
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 77
    .line 78
    .line 79
    :try_start_0
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 80
    .line 81
    const-wide/16 v3, 0x3

    .line 82
    .line 83
    invoke-virtual {v1, v3, v4, v2}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :catch_0
    move-exception v1

    .line 88
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    return-object v0
.end method

.method public getCurrentLanguage()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, "-"

    .line 32
    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public getDataFromServer()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getCurrentLanguage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 18
    .line 19
    const-string v3, " "

    .line 20
    .line 21
    const-string v4, ""

    .line 22
    .line 23
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const-string v3, "PEQ"

    .line 28
    .line 29
    invoke-interface {v0, v1, v2, v3}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;->getDataList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, Lcom/auraudio/music/Presenter/I2;

    .line 42
    .line 43
    invoke-direct {v1}, Lcom/auraudio/music/Presenter/I2;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$3;

    .line 59
    .line 60
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public getPeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v2, Lcom/auraudio/music/Presenter/PeqActivityPresenter$11;

    .line 23
    .line 24
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$11;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 25
    .line 26
    .line 27
    const-string v3, "KEY_PEQ"

    .line 28
    .line 29
    invoke-virtual {v0, v3, p1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 34
    .line 35
    if-eqz p1, :cond_4

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const-class v3, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    .line 53
    .line 54
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    .line 59
    .line 60
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 61
    .line 62
    invoke-direct {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->getBands()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iput-object v3, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->getPre_amp()D

    .line 72
    .line 73
    .line 74
    move-result-wide v3

    .line 75
    iput-wide v3, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iput-object v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iput-object p1, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    .line 103
    move-object v1, v2

    .line 104
    goto :goto_3

    .line 105
    :catch_0
    move-exception p1

    .line 106
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-static {v1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_3

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-eqz v2, :cond_2

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    goto :goto_0

    .line 139
    :catch_1
    move-exception p1

    .line 140
    goto :goto_1

    .line 141
    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    const-class v2, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    .line 146
    .line 147
    invoke-virtual {p1, v2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    check-cast p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    .line 152
    .line 153
    invoke-interface {p1, v1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;->downloadFileByCall(Ljava/lang/String;)Lretrofit2/Call;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p1}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    check-cast p1, Lokhttp3/ResponseBody;

    .line 166
    .line 167
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 171
    goto :goto_2

    .line 172
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    :cond_3
    :goto_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    const-class v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 180
    .line 181
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    move-object v1, p1

    .line 186
    check-cast v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 187
    .line 188
    :cond_4
    :goto_3
    return-object v1
.end method

.method public getSystemPrefabs()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getCurrentLanguage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 18
    .line 19
    const-string v3, " "

    .line 20
    .line 21
    const-string v4, ""

    .line 22
    .line 23
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const-string v3, "PEQ"

    .line 28
    .line 29
    invoke-interface {v0, v1, v2, v3}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqApiInterface;->getDataListByCall(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-nez v1, :cond_0

    .line 42
    .line 43
    new-instance v0, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_0
    invoke-virtual {v0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lokhttp3/ResponseBody;

    .line 54
    .line 55
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const-class v2, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnlinePeqData;

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnlinePeqData;

    .line 70
    .line 71
    if-nez v0, :cond_1

    .line 72
    .line 73
    const-string v0, "onlinePeqData is null"

    .line 74
    .line 75
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 81
    .line 82
    .line 83
    return-object v0

    .line 84
    :cond_1
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnlinePeqData;->result:Ljava/util/List;

    .line 85
    .line 86
    return-object v0
.end method

.method public importCallback(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "importEqName:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public importDataFromLocal(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, "KEY_PEQ"

    .line 8
    .line 9
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->isExists(Ljava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/Presenter/r2;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/r2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 25
    .line 26
    invoke-direct {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setIschecked(Z)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    new-instance v1, Ljava/text/SimpleDateFormat;

    .line 49
    .line 50
    const-string v3, "yyyyMMddHHmmss"

    .line 51
    .line 52
    invoke-direct {v1, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance v3, Ljava/util/Date;

    .line 56
    .line 57
    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iput-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 65
    .line 66
    :cond_1
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    iget-object v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 83
    .line 84
    invoke-direct {v1, v3, v4, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 91
    .line 92
    iget-object v3, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 93
    .line 94
    invoke-interface {v1, v3}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 98
    .line 99
    invoke-interface {v1, p1}, Lt5/K$a;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 107
    .line 108
    .line 109
    new-instance v1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 116
    .line 117
    const/4 v3, 0x0

    .line 118
    invoke-direct {v1, v2, p1, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 119
    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-eqz p1, :cond_2

    .line 130
    .line 131
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 132
    .line 133
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-eqz p1, :cond_2

    .line 138
    .line 139
    const-string p1, "peq"

    .line 140
    .line 141
    invoke-direct {p0, p1, v1, v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->doSaveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 142
    .line 143
    .line 144
    :cond_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p1, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 149
    .line 150
    .line 151
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 156
    .line 157
    const v1, 0x7f1304e6

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    return-void
.end method

.method public importDataToLocal(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/lang/Object;
    .locals 10

    .line 2
    const-string v0, ""

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    move-result v1

    const-string v2, "KEY_PEQ"

    const/4 v3, 0x0

    if-nez v1, :cond_2

    .line 3
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 5
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v1

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lcom/auraudio/music/Presenter/PeqActivityPresenter$6;

    invoke-direct {v5, p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$6;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    invoke-virtual {v1, v4, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/Object;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    .line 6
    new-instance v4, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    invoke-direct {v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    :try_start_1
    iput-object v0, v4, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 8
    iput-object v0, v4, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 9
    const-string v0, "bands"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    .line 10
    new-instance v5, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v5, v4, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 11
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/gson/internal/LinkedTreeMap;

    .line 12
    iget-object v6, v4, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    new-instance v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    invoke-direct {v7}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;-><init>()V

    const-string v8, "freq"

    invoke-virtual {v5, v8}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Double;

    invoke-virtual {v8}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v8

    invoke-virtual {v7, v8, v9}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setFreq(D)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v7

    const-string v8, "q"

    invoke-virtual {v5, v8}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Double;

    invoke-virtual {v8}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v8

    invoke-virtual {v7, v8, v9}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setQ(D)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v7

    const-string v8, "gain"

    invoke-virtual {v5, v8}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Double;

    invoke-virtual {v8}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v8

    invoke-virtual {v7, v8, v9}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setGain(D)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v7

    const-string v8, "on"

    invoke-virtual {v5, v8}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Double;

    invoke-virtual {v8}, Ljava/lang/Double;->intValue()I

    move-result v8

    invoke-virtual {v7, v8}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setOn(I)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v7

    const-string v8, "filter"

    invoke-virtual {v5, v8}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Double;

    invoke-virtual {v5}, Ljava/lang/Double;->intValue()I

    move-result v5

    invoke-virtual {v7, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setFilter(I)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v5

    invoke-interface {v6, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    .line 13
    :cond_0
    const-string v0, "pre_amp"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    iput-wide v0, v4, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 14
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v1, v5, v6, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_1
    move-exception v0

    move-object v4, v3

    .line 15
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    goto :goto_2

    .line 16
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v1

    new-instance v4, Lcom/auraudio/music/Presenter/PeqActivityPresenter$7;

    invoke-direct {v4, p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$7;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    invoke-virtual {v0, v2, v1, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 17
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    invoke-interface {v0, v4}, Lt5/K$a;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lt5/K$a;->o0(Ljava/lang/String;)V

    return-object v3

    .line 19
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->downloadPeqData(Ljava/lang/String;)Lja/B;

    move-result-object v0

    .line 21
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 22
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 23
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    goto :goto_3

    .line 24
    :cond_3
    :try_start_2
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    move-result-object v0

    .line 25
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v1

    const-class v4, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    invoke-virtual {v1, v0, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v1

    .line 27
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v4

    new-instance v5, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    iget-object v6, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    invoke-direct {v5, v1, v6, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v4, v2, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    invoke-interface {v1, v0}, Lt5/K$a;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 30
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object p1

    const/4 v4, 0x1

    invoke-direct {v1, v2, p1, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_3

    :catch_0
    move-exception p1

    .line 31
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_3
    return-object v3
.end method

.method public importDataToLocal(Ljava/lang/String;Ljava/io/File;)V
    .locals 5

    .line 32
    const-string v0, ""

    .line 33
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v1

    const-class v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    invoke-virtual {v1, p1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    .line 34
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_0

    .line 35
    iget-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    if-eqz v2, :cond_0

    iget-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    if-nez v2, :cond_1

    .line 36
    :cond_0
    :try_start_1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->parseAutoEQ(Ljava/lang/String;Ljava/io/File;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p2

    .line 37
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_1
    :goto_1
    if-eqz v1, :cond_2

    .line 38
    iget-object p2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    if-eqz p2, :cond_2

    iget-object p2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    if-nez p2, :cond_4

    .line 39
    :cond_2
    new-instance p2, Lcom/google/gson/Gson;

    invoke-direct {p2}, Lcom/google/gson/Gson;-><init>()V

    .line 40
    :try_start_2
    const-class v2, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldPeqData;

    invoke-virtual {p2, p1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldPeqData;

    .line 41
    new-instance p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    invoke-direct {p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 42
    :try_start_3
    iget-object v1, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldPeqData;->name:Ljava/lang/String;

    iput-object v1, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 43
    iput-object v0, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 44
    iput-object v0, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 45
    iget-wide v0, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldPeqData;->preamp:D

    iput-wide v0, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 46
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 47
    iget-object p1, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldPeqData;->bands:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldBandItem;

    .line 48
    iget-object v1, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    invoke-direct {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;-><init>()V

    iget-wide v3, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldBandItem;->gain:D

    invoke-virtual {v2, v3, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setGain(D)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v2

    iget-wide v3, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldBandItem;->freq:D

    invoke-virtual {v2, v3, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setFreq(D)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v2

    iget-wide v3, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldBandItem;->q:D

    invoke-virtual {v2, v3, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setQ(D)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v2

    iget v3, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldBandItem;->on:I

    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setOn(I)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v2

    iget v0, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$OldBandItem;->filter:I

    invoke-virtual {v2, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setFilter(I)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_2

    :catch_2
    move-exception p1

    move-object v1, p2

    goto :goto_3

    :cond_3
    move-object v1, p2

    goto :goto_4

    :catch_3
    move-exception p1

    .line 49
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_4
    :goto_4
    if-nez v1, :cond_5

    .line 50
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p1

    const-string p2, "data error"

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 51
    :cond_5
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->importDataFromLocal(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    return-void
.end method

.method public init()V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    const v2, 0x7f1303fe

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    new-instance v4, Lcom/auraudio/music/Presenter/PeqActivityPresenter$1;

    .line 35
    .line 36
    invoke-direct {v4, p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 37
    .line 38
    .line 39
    const-string v5, "KEY_PEQ"

    .line 40
    .line 41
    invoke-virtual {v1, v5, v3, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const-string v4, "_none_"

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    move-object v0, v3

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const/4 v0, 0x0

    .line 73
    move-object v6, v1

    .line 74
    move-object v1, v0

    .line 75
    move-object v0, v6

    .line 76
    :goto_0
    if-nez v1, :cond_2

    .line 77
    .line 78
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->newNonePeqData()Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 87
    .line 88
    invoke-interface {v2, v0}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 92
    .line 93
    invoke-interface {v0, v1}, Lt5/K$a;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public newMixerLocalSetting(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "newMixerLocalSetting localFilePath:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    :try_start_0
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 23
    .line 24
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 30
    .line 31
    invoke-interface {p1}, Lt5/K$a;->U1()D

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    iput-wide v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 36
    .line 37
    new-instance p1, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 45
    .line 46
    invoke-interface {p1}, Lt5/K$a;->m0()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    const/4 v3, 0x1

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Lq6/a;

    .line 66
    .line 67
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 68
    .line 69
    invoke-direct {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;-><init>()V

    .line 70
    .line 71
    .line 72
    iget v4, v2, Lq6/a;->h:I

    .line 73
    .line 74
    iput v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 75
    .line 76
    invoke-virtual {v2}, Lq6/a;->a()D

    .line 77
    .line 78
    .line 79
    move-result-wide v4

    .line 80
    iput-wide v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 81
    .line 82
    iget-boolean v4, v2, Lq6/a;->b:Z

    .line 83
    .line 84
    iput v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 85
    .line 86
    invoke-virtual {v2}, Lq6/a;->b()D

    .line 87
    .line 88
    .line 89
    move-result-wide v4

    .line 90
    iput-wide v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 91
    .line 92
    invoke-virtual {v2}, Lq6/a;->c()D

    .line 93
    .line 94
    .line 95
    move-result-wide v4

    .line 96
    iput-wide v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 97
    .line 98
    iget-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :catch_0
    move-exception p1

    .line 105
    goto :goto_1

    .line 106
    :cond_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/util/FileUtil;->writeBytesToFile([BLjava/lang/String;)V

    .line 119
    .line 120
    .line 121
    new-instance p1, Ljava/io/File;

    .line 122
    .line 123
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    if-eqz p2, :cond_1

    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 133
    .line 134
    .line 135
    move-result-wide p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 136
    const-wide/16 v1, 0x0

    .line 137
    .line 138
    cmp-long v4, p1, v1

    .line 139
    .line 140
    if-lez v4, :cond_1

    .line 141
    .line 142
    const/4 v0, 0x1

    .line 143
    :cond_1
    return v0

    .line 144
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 145
    .line 146
    .line 147
    return v0
.end method

.method public newPeqDataWithCurrent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p3, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 13
    .line 14
    invoke-interface {p1}, Lt5/K$a;->U1()D

    .line 15
    .line 16
    .line 17
    move-result-wide p1

    .line 18
    iput-wide p1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 19
    .line 20
    new-instance p1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/K$a;->m0()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_0

    .line 42
    .line 43
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Lq6/a;

    .line 48
    .line 49
    new-instance p3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 50
    .line 51
    invoke-direct {p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;-><init>()V

    .line 52
    .line 53
    .line 54
    iget v1, p2, Lq6/a;->h:I

    .line 55
    .line 56
    iput v1, p3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 57
    .line 58
    invoke-virtual {p2}, Lq6/a;->a()D

    .line 59
    .line 60
    .line 61
    move-result-wide v1

    .line 62
    iput-wide v1, p3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 63
    .line 64
    iget-boolean v1, p2, Lq6/a;->b:Z

    .line 65
    .line 66
    iput v1, p3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 67
    .line 68
    invoke-virtual {p2}, Lq6/a;->b()D

    .line 69
    .line 70
    .line 71
    move-result-wide v1

    .line 72
    iput-wide v1, p3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 73
    .line 74
    invoke-virtual {p2}, Lq6/a;->c()D

    .line 75
    .line 76
    .line 77
    move-result-wide v1

    .line 78
    iput-wide v1, p3, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 79
    .line 80
    iget-object p2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 81
    .line 82
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    return-object v0
.end method

.method public newSettings(ZLjava/lang/String;)Z
    .locals 9

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "settingsName:"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string p2, "empty"

    .line 34
    .line 35
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    return p1

    .line 40
    :cond_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v0, "KEY_PEQ"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItemsFromLocal(Ljava/lang/String;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 65
    .line 66
    iget-object v3, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    const/4 v2, 0x0

    .line 76
    :goto_0
    const v1, 0x7f13066a

    .line 77
    .line 78
    .line 79
    const/4 v3, 0x1

    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    new-instance v4, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 83
    .line 84
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    invoke-virtual {p0, p2, v7, v8}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->newPeqDataWithCurrent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-direct {v4, v5, v6, v7}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 108
    .line 109
    .line 110
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v2, v0, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->saveDataItems(Ljava/lang/String;Ljava/util/List;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 118
    .line 119
    invoke-interface {p1, p2}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 123
    .line 124
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 129
    .line 130
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    return v3

    .line 142
    :cond_3
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 143
    .line 144
    invoke-direct {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 145
    .line 146
    .line 147
    iput-boolean v3, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->ischecked:Z

    .line 148
    .line 149
    iput-object p2, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 150
    .line 151
    new-instance v4, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 152
    .line 153
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    invoke-virtual {p0, p2, v7, v8}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->newPeqDataWithCurrent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    invoke-direct {v4, v5, v6, v7}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v2, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 177
    .line 178
    .line 179
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-virtual {v2, v0, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->saveDataItems(Ljava/lang/String;Ljava/util/List;)V

    .line 187
    .line 188
    .line 189
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 190
    .line 191
    invoke-interface {p1, p2}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 195
    .line 196
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 201
    .line 202
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    return v3
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->destroyed:Z

    .line 3
    .line 4
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->usbHiDDevicesConnectedLisenter:Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->unregesisterUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->usbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->removeOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->waitForUsbHidRunnable:Ljava/lang/Runnable;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getAllPeqValuesTimeoutRunnable:Ljava/lang/Runnable;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public onImportExportClick()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showImport()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/K$a;->h1()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->saveTempPeqData()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onQrcodeDecoded(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->isValidPeqData(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    const v1, 0x7f130340

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->doParseAndImportPeqData(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/K$a;->h1()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->updateUsbHidMessage()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onSaveMixerValueClick()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    const v2, 0x7f1302a5

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    const v2, 0x7f1302a6

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 35
    .line 36
    new-instance v3, Lcom/auraudio/music/Presenter/t2;

    .line 37
    .line 38
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/t2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v0, v2, v3}, Lcom/auraudio/music/qr/QrManager;->showExportDesDialog(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onTuningStyleClick()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showTuningStyleDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onUsbPrepared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/K$a;->h1()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->updateUsbHidMessage()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public registerUsbHid()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->usbHiDDevicesConnectedLisenter:Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->regeristerUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->usbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->addOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public resetMixerSettings()V
    .locals 1

    .line 1
    const-string v0, "resetMixerSettings:"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPEQEnable(ZFZ)V
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 2
    .line 3
    invoke-interface {p3}, Lt5/K$a;->h1()Z

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/high16 v0, 0x42c80000    # 100.0f

    .line 14
    .line 15
    mul-float p2, p2, v0

    .line 16
    .line 17
    float-to-int p2, p2

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p3, p2, v0}, LZ6/n;->x1(ILZ6/q;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p2, p1, v0}, LZ6/n;->w1(ILZ6/q;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    const-string v0, "enable"

    .line 35
    .line 36
    invoke-virtual {p3, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    const-string v0, "preamp"

    .line 44
    .line 45
    invoke-virtual {p3, v0, p2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const-string p3, "en_preamp"

    .line 53
    .line 54
    invoke-virtual {p2, p3, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public setPeqValue(Lq6/a;D)[F
    .locals 11

    .line 1
    const/4 p2, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object p2

    .line 5
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 6
    .line 7
    invoke-interface {p3}, Lt5/K$a;->h1()Z

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    if-eqz p3, :cond_1

    .line 12
    .line 13
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget v1, p1, Lq6/a;->a:I

    .line 18
    .line 19
    iget-boolean v2, p1, Lq6/a;->b:Z

    .line 20
    .line 21
    iget v3, p1, Lq6/a;->h:I

    .line 22
    .line 23
    invoke-virtual {p1}, Lq6/a;->a()D

    .line 24
    .line 25
    .line 26
    move-result-wide v4

    .line 27
    double-to-int v4, v4

    .line 28
    invoke-virtual {p1}, Lq6/a;->c()D

    .line 29
    .line 30
    .line 31
    move-result-wide v5

    .line 32
    const-wide/high16 v7, 0x4059000000000000L    # 100.0

    .line 33
    .line 34
    mul-double v5, v5, v7

    .line 35
    .line 36
    double-to-int v5, v5

    .line 37
    invoke-virtual {p1}, Lq6/a;->b()D

    .line 38
    .line 39
    .line 40
    move-result-wide v9

    .line 41
    mul-double v9, v9, v7

    .line 42
    .line 43
    double-to-int v6, v9

    .line 44
    const/4 v7, 0x0

    .line 45
    invoke-virtual/range {v0 .. v7}, LZ6/n;->v1(IIIIIILZ6/q;)V

    .line 46
    .line 47
    .line 48
    return-object p2

    .line 49
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    const-string v0, "index"

    .line 54
    .line 55
    iget v1, p1, Lq6/a;->a:I

    .line 56
    .line 57
    invoke-virtual {p3, v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    iget-boolean v0, p1, Lq6/a;->b:Z

    .line 65
    .line 66
    const-string v1, "on"

    .line 67
    .line 68
    invoke-virtual {p3, v1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    invoke-virtual {p1}, Lq6/a;->a()D

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    double-to-float v0, v0

    .line 80
    const-string v1, "freq"

    .line 81
    .line 82
    invoke-virtual {p3, v1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    invoke-virtual {p1}, Lq6/a;->c()D

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    double-to-float v0, v0

    .line 94
    const-string v1, "Q"

    .line 95
    .line 96
    invoke-virtual {p3, v1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 97
    .line 98
    .line 99
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    invoke-virtual {p1}, Lq6/a;->b()D

    .line 104
    .line 105
    .line 106
    move-result-wide v0

    .line 107
    double-to-float v0, v0

    .line 108
    const-string v1, "boost"

    .line 109
    .line 110
    invoke-virtual {p3, v1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 111
    .line 112
    .line 113
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 114
    .line 115
    .line 116
    move-result-object p3

    .line 117
    const-string v0, "mode"

    .line 118
    .line 119
    iget p1, p1, Lq6/a;->h:I

    .line 120
    .line 121
    invoke-virtual {p3, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 122
    .line 123
    .line 124
    return-object p2
.end method

.method public setPeqValues(Ljava/util/List;D)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lq6/a;",
            ">;D)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lq6/a;

    .line 16
    .line 17
    invoke-virtual {p0, v0, p2, p3}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->setPeqValue(Lq6/a;D)[F

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void
.end method

.method public showAddDialog()V
    .locals 2

    .line 1
    const-string v0, "peq"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1, v1, v1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public showEditDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    const-string v0, "peq"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, p1, v1, v1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public showImport()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    const v2, 0x7f130326

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    const v2, 0x7f130327

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 37
    .line 38
    const v2, 0x7f130325

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 53
    .line 54
    new-instance v3, Lcom/auraudio/music/Presenter/B2;

    .line 55
    .line 56
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/B2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v0, v2, v3}, Lcom/auraudio/music/qr/QrManager;->showImportSourceDialog(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V
    .locals 15

    .line 1
    move-object v11, p0

    .line 2
    move-object/from16 v6, p3

    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    if-eqz v2, :cond_7

    .line 9
    .line 10
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_7

    .line 15
    .line 16
    iget-object v2, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 17
    .line 18
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    iget-object v2, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 27
    .line 28
    iget-object v3, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {v3}, Landroid/app/Dialog;->isShowing()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    iget-object v3, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 39
    .line 40
    invoke-virtual {v3}, Landroid/app/Dialog;->dismiss()V

    .line 41
    .line 42
    .line 43
    :cond_1
    new-instance v3, Landroid/app/Dialog;

    .line 44
    .line 45
    const v4, 0x7f14013e

    .line 46
    .line 47
    .line 48
    invoke-direct {v3, v2, v4}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 49
    .line 50
    .line 51
    iput-object v3, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 52
    .line 53
    invoke-virtual {v3, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 54
    .line 55
    .line 56
    iget-object v2, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 57
    .line 58
    const v3, 0x7f0d025b

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->setContentView(I)V

    .line 62
    .line 63
    .line 64
    iget-object v2, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 65
    .line 66
    const v3, 0x7f0a030f

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Landroid/widget/EditText;

    .line 74
    .line 75
    if-nez p2, :cond_2

    .line 76
    .line 77
    const/4 v7, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    const/4 v7, 0x0

    .line 80
    :goto_0
    if-nez v7, :cond_3

    .line 81
    .line 82
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 87
    .line 88
    .line 89
    iget-object v3, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 90
    .line 91
    const v4, 0x7f0a0939

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3, v4}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    check-cast v3, Landroid/widget/TextView;

    .line 99
    .line 100
    iget-object v4, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 101
    .line 102
    const v5, 0x7f13024b

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 110
    .line 111
    .line 112
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    const-string v4, "KEY_PEQ"

    .line 117
    .line 118
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    invoke-virtual {v3, v4, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    goto :goto_1

    .line 127
    :cond_3
    const/4 v3, 0x0

    .line 128
    :goto_1
    iget-object v4, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 129
    .line 130
    const v5, 0x7f0a030d

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v5}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    check-cast v4, Landroid/widget/EditText;

    .line 138
    .line 139
    iget-object v5, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 140
    .line 141
    const v8, 0x7f0a030a

    .line 142
    .line 143
    .line 144
    invoke-virtual {v5, v8}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    check-cast v5, Landroid/widget/EditText;

    .line 149
    .line 150
    iget-object v8, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 151
    .line 152
    const v9, 0x7f0a0929

    .line 153
    .line 154
    .line 155
    invoke-virtual {v8, v9}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    check-cast v8, Landroid/widget/TextView;

    .line 160
    .line 161
    iget-object v9, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 162
    .line 163
    new-instance v10, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 169
    .line 170
    .line 171
    move-result-object v12

    .line 172
    invoke-interface {v12}, Ljava/lang/CharSequence;->length()I

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    const-string v12, "/"

    .line 180
    .line 181
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const/16 v12, 0x32

    .line 185
    .line 186
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v10

    .line 193
    new-array v12, v0, [Ljava/lang/Object;

    .line 194
    .line 195
    aput-object v10, v12, v1

    .line 196
    .line 197
    const v1, 0x7f13052a

    .line 198
    .line 199
    .line 200
    invoke-virtual {v9, v1, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-virtual {v8, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 205
    .line 206
    .line 207
    new-instance v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter$12;

    .line 208
    .line 209
    invoke-direct {v1, p0, v8, v5}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$12;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Landroid/widget/TextView;Landroid/widget/EditText;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 213
    .line 214
    .line 215
    if-eqz v3, :cond_4

    .line 216
    .line 217
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 229
    .line 230
    .line 231
    :cond_4
    if-eqz v6, :cond_5

    .line 232
    .line 233
    iget-object v1, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 234
    .line 235
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 236
    .line 237
    .line 238
    iget-object v1, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 239
    .line 240
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 241
    .line 242
    .line 243
    iget-object v1, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 246
    .line 247
    .line 248
    :cond_5
    iget-object v1, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 249
    .line 250
    const v3, 0x7f0a0143

    .line 251
    .line 252
    .line 253
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    move-object v8, v1

    .line 258
    check-cast v8, Landroid/widget/CheckBox;

    .line 259
    .line 260
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    const-string v3, "soundConfigSaveToServer"

    .line 265
    .line 266
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 267
    .line 268
    .line 269
    move-result-object v9

    .line 270
    invoke-virtual {v1, v3, v9, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 271
    .line 272
    .line 273
    move-result v1

    .line 274
    invoke-virtual {v8, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 275
    .line 276
    .line 277
    new-instance v1, Lcom/auraudio/music/Presenter/w2;

    .line 278
    .line 279
    invoke-direct {v1}, Lcom/auraudio/music/Presenter/w2;-><init>()V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v8, v1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 283
    .line 284
    .line 285
    iget-object v1, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 286
    .line 287
    const v3, 0x7f0a01cd

    .line 288
    .line 289
    .line 290
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    new-instance v3, Lcom/auraudio/music/Presenter/x2;

    .line 295
    .line 296
    invoke-direct {v3, v8}, Lcom/auraudio/music/Presenter/x2;-><init>(Landroid/widget/CheckBox;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 300
    .line 301
    .line 302
    iget-object v1, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 303
    .line 304
    const v3, 0x7f0a0118

    .line 305
    .line 306
    .line 307
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    move-object v12, v1

    .line 312
    check-cast v12, Landroid/widget/Button;

    .line 313
    .line 314
    iget-object v1, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 315
    .line 316
    const v3, 0x7f0a0128

    .line 317
    .line 318
    .line 319
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    move-object v13, v1

    .line 324
    check-cast v13, Landroid/widget/Button;

    .line 325
    .line 326
    iget-object v1, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 327
    .line 328
    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    const/16 v3, 0x20

    .line 333
    .line 334
    invoke-virtual {v1, v3}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 335
    .line 336
    .line 337
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    invoke-virtual {v1, v12, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 342
    .line 343
    .line 344
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    invoke-virtual {v1, v13, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 349
    .line 350
    .line 351
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    const v1, 0x7f0804c4

    .line 356
    .line 357
    .line 358
    invoke-virtual {v0, v8, v1}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 359
    .line 360
    .line 361
    new-instance v14, Lcom/auraudio/music/Presenter/y2;

    .line 362
    .line 363
    move-object v0, v14

    .line 364
    move-object v1, p0

    .line 365
    move-object v3, v4

    .line 366
    move-object v4, v5

    .line 367
    move-object v5, v8

    .line 368
    move-object/from16 v6, p3

    .line 369
    .line 370
    move-object/from16 v8, p4

    .line 371
    .line 372
    move-object/from16 v9, p2

    .line 373
    .line 374
    move-object/from16 v10, p1

    .line 375
    .line 376
    invoke-direct/range {v0 .. v10}, Lcom/auraudio/music/Presenter/y2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v13, v14}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 380
    .line 381
    .line 382
    new-instance v0, Lcom/auraudio/music/Presenter/z2;

    .line 383
    .line 384
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/z2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v12, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 388
    .line 389
    .line 390
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 391
    .line 392
    .line 393
    move-result v0

    .line 394
    if-eqz v0, :cond_6

    .line 395
    .line 396
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    new-instance v1, Lcom/auraudio/music/Presenter/A2;

    .line 405
    .line 406
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/A2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V

    .line 407
    .line 408
    .line 409
    const-wide/16 v2, 0x12c

    .line 410
    .line 411
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 412
    .line 413
    .line 414
    goto :goto_2

    .line 415
    :cond_6
    iget-object v0, v11, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 416
    .line 417
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 418
    .line 419
    .line 420
    :cond_7
    :goto_2
    return-void
.end method

.method public showResetMixerSettings(Landroid/content/Context;Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnResetConfirmCallback;)V
    .locals 3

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
    const v1, 0x7f0d00ca

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 22
    .line 23
    const v2, 0x7f1305a1

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v2, 0x7f0a092c

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/TextView;

    .line 45
    .line 46
    const v2, 0x7f1305a4

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/Presenter/u2;

    .line 59
    .line 60
    invoke-direct {v1, p2, v0}, Lcom/auraudio/music/Presenter/u2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnResetConfirmCallback;LP6/A;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 67
    .line 68
    new-instance p2, Lcom/auraudio/music/Presenter/v2;

    .line 69
    .line 70
    invoke-direct {p2, v0}, Lcom/auraudio/music/Presenter/v2;-><init>(LP6/A;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, LP6/A;->show()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public storageCallback(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "eqName:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public updateUsbHidMessage()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->waitForUsbHidRunnable:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->destroyed:Z

    .line 15
    .line 16
    if-nez v0, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 19
    .line 20
    invoke-interface {v0}, Lt5/K$a;->h1()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, LZ6/n;->Q0()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 38
    .line 39
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, LZ6/n;->C0()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v0, v1}, Lt5/K$a;->S0(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqData:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 51
    .line 52
    iget-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 53
    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    new-instance v1, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getAllPeqValuesTimeoutRunnable:Ljava/lang/Runnable;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getAllPeqValuesTimeoutRunnable:Ljava/lang/Runnable;

    .line 89
    .line 90
    const-wide/16 v2, 0x1770

    .line 91
    .line 92
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 93
    .line 94
    .line 95
    const/16 v0, 0xb

    .line 96
    .line 97
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getAllPeqValuesFromUsbHid(I)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->waitForUsbHidRunnable:Ljava/lang/Runnable;

    .line 110
    .line 111
    const-wide/16 v2, 0x3e8

    .line 112
    .line 113
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 114
    .line 115
    .line 116
    :cond_3
    :goto_1
    return-void
.end method
