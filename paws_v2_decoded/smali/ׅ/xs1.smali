.class public final synthetic Lׅ/xs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

.field public final synthetic B:I

.field public final synthetic X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lcom/maxmpz/widget/app/PseudoAlertDialog;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/xs1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/xs1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    iput-object p2, p0, Lׅ/xs1;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/maxmpz/widget/app/PseudoAlertDialog;Lcom/maxmpz/audioplayer/preference/SettingsActivity;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/xs1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/xs1;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    iput-object p2, p0, Lׅ/xs1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lׅ/xs1;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/xs1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/xs1;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const v0, 0x7f08021e

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    const-wide/16 v3, 0x1f4

    .line 22
    .line 23
    invoke-static {v3, v4}, Landroid/os/SystemClock;->sleep(J)V

    .line 24
    .line 25
    .line 26
    invoke-static {v1}, Lׅ/tt0;->Н(Landroid/content/Context;)[Ljava/io/File;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    :goto_0
    const/4 v5, 0x5

    .line 33
    if-ge v4, v5, :cond_1

    .line 34
    .line 35
    aget-object v5, v0, v4

    .line 36
    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_0

    .line 44
    .line 45
    invoke-virtual {v5}, Ljava/io/File;->isDirectory()Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_0

    .line 50
    .line 51
    new-instance v6, Lׅ/a6;

    .line 52
    .line 53
    invoke-direct {v6, v3}, Lׅ/a6;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v5, v6}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    .line 57
    .line 58
    .line 59
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const v0, 0x7f0d015c

    .line 63
    .line 64
    .line 65
    invoke-static {v1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const v4, 0x7f0d003c

    .line 70
    .line 71
    .line 72
    const/4 v5, 0x0

    .line 73
    invoke-interface {v0, v4, v3, v3, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, v1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->A:Landroid/os/Handler;

    .line 77
    .line 78
    new-instance v3, Lׅ/xs1;

    .line 79
    .line 80
    invoke-direct {v3, v2, v1}, Lׅ/xs1;-><init>(Lcom/maxmpz/widget/app/PseudoAlertDialog;Lcom/maxmpz/audioplayer/preference/SettingsActivity;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
