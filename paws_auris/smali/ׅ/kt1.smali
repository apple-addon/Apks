.class public final synthetic Lׅ/kt1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/nt1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/nt1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/kt1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/kt1;->B:Lׅ/nt1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 6

    .line 1
    iget p1, p0, Lׅ/kt1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/kt1;->B:Lׅ/nt1;

    .line 7
    .line 8
    iget-object v0, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const-string v1, " android.permission.SET_VOLUME_KEY_LONG_PRESS_LISTENER"

    .line 11
    .line 12
    const-string v2, "pm grant "

    .line 13
    .line 14
    :try_start_0
    const-string v3, "clipboard"

    .line 15
    .line 16
    invoke-virtual {v0, v3}, Lcom/auris/audioplayer/preference/SettingsActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Landroid/content/ClipboardManager;

    .line 21
    .line 22
    const-string v4, "adb/console command"

    .line 23
    .line 24
    new-instance v5, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v4, v0}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v3, v0}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p1, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 51
    .line 52
    const v0, 0x7f080179

    .line 53
    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    const-string v0, "SettingsHelperMisc"

    .line 66
    .line 67
    const-string v1, ""

    .line 68
    .line 69
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 70
    .line 71
    .line 72
    :goto_0
    const/4 p1, 0x1

    .line 73
    return p1

    .line 74
    :pswitch_0
    new-instance p1, Lׅ/jt1;

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    iget-object v1, p0, Lׅ/kt1;->B:Lׅ/nt1;

    .line 78
    .line 79
    invoke-direct {p1, v1, v0}, Lׅ/jt1;-><init>(Lׅ/nt1;I)V

    .line 80
    .line 81
    .line 82
    const/4 v0, 0x0

    .line 83
    const/4 v2, 0x0

    .line 84
    invoke-virtual {v1, p1, v0, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 85
    .line 86
    .line 87
    :goto_1
    const/4 p1, 0x1

    .line 88
    return p1

    .line 89
    :pswitch_1
    new-instance p1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 90
    .line 91
    iget-object v0, p0, Lׅ/kt1;->B:Lׅ/nt1;

    .line 92
    .line 93
    iget-object v1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 94
    .line 95
    invoke-direct {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 96
    .line 97
    .line 98
    const v1, 0x7f0805af

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    const v1, 0x7f0806f1

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    const/4 v1, 0x0

    .line 113
    invoke-virtual {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    new-instance v1, Lׅ/X;

    .line 118
    .line 119
    const/16 v2, 0xc

    .line 120
    .line 121
    invoke-direct {v1, v2, v0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setOnActivityRequestPermissionResultListener(Lׅ/y91;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    new-instance v1, Lׅ/xf;

    .line 129
    .line 130
    const/16 v2, 0xe

    .line 131
    .line 132
    invoke-direct {v1, v2, v0}, Lׅ/xf;-><init>(ILjava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    const v2, 0x7f0805ae

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, v2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    const v1, 0x7f0800f9

    .line 143
    .line 144
    .line 145
    const/4 v2, 0x0

    .line 146
    invoke-virtual {p1, v1, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->create()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 155
    .line 156
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iput-object v1, v0, Lׅ/nt1;->j:Ljava/lang/ref/WeakReference;

    .line 160
    .line 161
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog;->show()V

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
