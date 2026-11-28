.class public final synthetic Lׅ/iu1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/auris/widget/app/PseudoAlertDialog;

.field public final synthetic B:I

.field public final synthetic X:Lcom/auris/audioplayer/preference/SettingsActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lcom/auris/widget/app/PseudoAlertDialog;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/iu1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/iu1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    iput-object p2, p0, Lׅ/iu1;->A:Lcom/auris/widget/app/PseudoAlertDialog;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auris/widget/app/PseudoAlertDialog;Lcom/auris/audioplayer/preference/SettingsActivity;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/iu1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/iu1;->A:Lcom/auris/widget/app/PseudoAlertDialog;

    iput-object p2, p0, Lׅ/iu1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lׅ/iu1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/iu1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 7
    .line 8
    const v1, 0x7f0801b7

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lׅ/iu1;->A:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    const-wide/16 v0, 0x1f4

    .line 22
    .line 23
    invoke-static {v0, v1}, Landroid/os/SystemClock;->sleep(J)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lׅ/iu1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 27
    .line 28
    invoke-static {v0}, Lׅ/qq0;->о(Landroid/content/Context;)[Ljava/io/File;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    :goto_0
    const/4 v4, 0x5

    .line 35
    if-ge v3, v4, :cond_1

    .line 36
    .line 37
    aget-object v4, v1, v3

    .line 38
    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_0

    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/io/File;->isDirectory()Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_0

    .line 52
    .line 53
    new-instance v5, Lׅ/d6;

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    invoke-direct {v5, v6}, Lׅ/d6;-><init>(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v5}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    .line 60
    .line 61
    .line 62
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const v1, 0x7f0d015c

    .line 66
    .line 67
    .line 68
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const v3, 0x7f0d003c

    .line 73
    .line 74
    .line 75
    const/4 v4, 0x0

    .line 76
    invoke-interface {v1, v3, v2, v2, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v1, v0, Lcom/auris/audioplayer/preference/SettingsActivity;->A:Landroid/os/Handler;

    .line 80
    .line 81
    new-instance v2, Lׅ/iu1;

    .line 82
    .line 83
    iget-object v3, p0, Lׅ/iu1;->A:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 84
    .line 85
    invoke-direct {v2, v3, v0}, Lׅ/iu1;-><init>(Lcom/auris/widget/app/PseudoAlertDialog;Lcom/auris/audioplayer/preference/SettingsActivity;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
