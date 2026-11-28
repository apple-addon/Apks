.class public final synthetic Lׅ/hr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/lr1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/lr1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/hr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/hr1;->B:Lׅ/lr1;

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
    .locals 13

    .line 1
    iget p1, p0, Lׅ/hr1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/hr1;->B:Lׅ/lr1;

    .line 10
    .line 11
    new-instance v3, Lׅ/n3;

    .line 12
    .line 13
    const/4 v4, 0x4

    .line 14
    invoke-direct {v3, v4}, Lׅ/n3;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0, v3, v1}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 18
    .line 19
    .line 20
    return v2

    .line 21
    :pswitch_0
    iget-object p1, p0, Lׅ/hr1;->B:Lׅ/lr1;

    .line 22
    .line 23
    new-instance v3, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 24
    .line 25
    iget-object v4, p1, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 26
    .line 27
    invoke-direct {v3, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 28
    .line 29
    .line 30
    const v4, 0x7f08087f

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    new-instance v4, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object v5, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 43
    .line 44
    const v6, 0x7f080879

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v6, "\n\n"

    .line 55
    .line 56
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const v6, 0x7f08087e

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v3, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const v4, 0x7f080169

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v4, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    new-instance v1, Lׅ/ir1;

    .line 89
    .line 90
    const/4 v3, 0x2

    .line 91
    invoke-direct {v1, p1, v3}, Lׅ/ir1;-><init>(Lׅ/lr1;I)V

    .line 92
    .line 93
    .line 94
    const p1, 0x7f080877

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 102
    .line 103
    .line 104
    return v2

    .line 105
    :pswitch_1
    iget-object p1, p0, Lׅ/hr1;->B:Lׅ/lr1;

    .line 106
    .line 107
    invoke-static {p1}, Lׅ/lr1;->J(Lׅ/lr1;)V

    .line 108
    .line 109
    .line 110
    return v2

    .line 111
    :pswitch_2
    iget-object p1, p0, Lׅ/hr1;->B:Lׅ/lr1;

    .line 112
    .line 113
    iget-object v0, p1, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 114
    .line 115
    invoke-static {v0}, Lׅ/ip0;->A(Landroid/app/Activity;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    iput-boolean v0, p1, Lׅ/lr1;->n:Z

    .line 120
    .line 121
    return v2

    .line 122
    :pswitch_3
    iget-object p1, p0, Lׅ/hr1;->B:Lׅ/lr1;

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    new-instance v0, Landroid/content/Intent;

    .line 128
    .line 129
    iget-object p1, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 130
    .line 131
    const-class v1, Lcom/maxmpz/audioplayer/dialogs/AutoFindDialogActivity;

    .line 132
    .line 133
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 137
    .line 138
    .line 139
    return v2

    .line 140
    :pswitch_4
    iget-object p1, p0, Lׅ/hr1;->B:Lׅ/lr1;

    .line 141
    .line 142
    iget-object v3, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 143
    .line 144
    sget-boolean p1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 145
    .line 146
    const/4 v5, 0x0

    .line 147
    const-string v4, "pref rescan_folders"

    .line 148
    .line 149
    const/4 v6, 0x0

    .line 150
    const/4 v7, 0x0

    .line 151
    const/4 v8, 0x0

    .line 152
    const/4 v9, 0x0

    .line 153
    const/4 v10, 0x0

    .line 154
    const/4 v11, 0x0

    .line 155
    const/4 v12, 0x1

    .line 156
    invoke-static/range {v3 .. v12}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 157
    .line 158
    .line 159
    return v2

    .line 160
    :pswitch_5
    iget-object p1, p0, Lׅ/hr1;->B:Lׅ/lr1;

    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    new-instance v0, Landroid/content/Intent;

    .line 166
    .line 167
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 168
    .line 169
    .line 170
    iget-object p1, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 171
    .line 172
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    const-string v3, "com.maxmpz.audioplayer.dialogs.MusicFoldersActivity"

    .line 177
    .line 178
    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 183
    .line 184
    .line 185
    return v1

    .line 186
    nop

    .line 187
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
