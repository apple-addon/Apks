.class public final synthetic Lׅ/yr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/cs1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/cs1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/yr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/yr1;->B:Lׅ/cs1;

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
    .locals 8

    .line 1
    iget p1, p0, Lׅ/yr1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    iget-object v2, p0, Lׅ/yr1;->B:Lׅ/cs1;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    packed-switch p1, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    new-instance p1, Lׅ/xr1;

    .line 12
    .line 13
    invoke-direct {p1, v2, v3}, Lׅ/xr1;-><init>(Lׅ/cs1;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, p1, v0, v3}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 17
    .line 18
    .line 19
    return v1

    .line 20
    :pswitch_0
    new-instance p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 21
    .line 22
    iget-object v4, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 23
    .line 24
    invoke-direct {p1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 25
    .line 26
    .line 27
    const v4, 0x7f08063d

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const v4, 0x7f080784

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v3, Lׅ/X;

    .line 46
    .line 47
    const/16 v4, 0xc

    .line 48
    .line 49
    invoke-direct {v3, v4, v2}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnActivityRequestPermissionResultListener(Lׅ/r81;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v3, Lׅ/yf;

    .line 57
    .line 58
    const/16 v4, 0xf

    .line 59
    .line 60
    invoke-direct {v3, v4, v2}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const v4, 0x7f08063c

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v4, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const v3, 0x7f080169

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v3, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 82
    .line 83
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iput-object v0, v2, Lׅ/cs1;->l:Ljava/lang/ref/WeakReference;

    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 89
    .line 90
    .line 91
    return v1

    .line 92
    :pswitch_1
    iget-object p1, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 93
    .line 94
    const-string v0, " android.permission.SET_VOLUME_KEY_LONG_PRESS_LISTENER"

    .line 95
    .line 96
    const-string v4, "pm grant "

    .line 97
    .line 98
    :try_start_0
    const-string v5, "clipboard"

    .line 99
    .line 100
    invoke-virtual {p1, v5}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    check-cast v5, Landroid/content/ClipboardManager;

    .line 105
    .line 106
    const-string v6, "adb/console command"

    .line 107
    .line 108
    new-instance v7, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-static {v6, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {v5, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 132
    .line 133
    .line 134
    iget-object p1, v2, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 135
    .line 136
    const v0, 0x7f0801df

    .line 137
    .line 138
    .line 139
    invoke-static {p1, v0, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :catchall_0
    move-exception p1

    .line 148
    const-string v0, "SettingsHelperMisc"

    .line 149
    .line 150
    const-string v2, ""

    .line 151
    .line 152
    invoke-static {v0, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 153
    .line 154
    .line 155
    :goto_0
    return v1

    .line 156
    nop

    .line 157
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
