.class public final synthetic Lׅ/vq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/nr1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/nr1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/vq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/vq1;->B:Lׅ/nr1;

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
    iget p1, p0, Lׅ/vq1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/content/Intent;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/vq1;->B:Lׅ/nr1;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    const-class v2, Lcom/auris/audioplayer/dialogs/AudioBufferActivity;

    .line 13
    .line 14
    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, Lׅ/nr1;->L:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 18
    .line 19
    iget-object v1, v1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "uniqName"

    .line 22
    .line 23
    invoke-virtual {p1, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    const-string v1, "device"

    .line 27
    .line 28
    iget-object v2, v0, Lׅ/nr1;->F:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    const-string v1, "profileName"

    .line 34
    .line 35
    iget-object v2, v0, Lׅ/nr1;->I:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 38
    .line 39
    .line 40
    iget-object v0, v0, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 41
    .line 42
    invoke-static {v0, p1}, Lcom/auris/widget/app/BasePowerWidgetActivity;->addParentActivityIntentInfo(Landroid/app/Activity;Landroid/content/Intent;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    return p1

    .line 50
    :pswitch_0
    new-instance p1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 51
    .line 52
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    new-instance v2, Lׅ/gr1;

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    const/4 v1, 0x0

    .line 59
    iget-object v0, p0, Lׅ/vq1;->B:Lׅ/nr1;

    .line 60
    .line 61
    invoke-direct {v2, p1, v0, v1}, Lׅ/gr1;-><init>(Lkotlin/jvm/internal/Ref$BooleanRef;Lׅ/nr1;I)V

    .line 62
    .line 63
    .line 64
    new-instance v3, Lׅ/gr1;

    .line 65
    .line 66
    const/4 v1, 0x1

    .line 67
    invoke-direct {v3, p1, v0, v1}, Lׅ/gr1;-><init>(Lkotlin/jvm/internal/Ref$BooleanRef;Lׅ/nr1;I)V

    .line 68
    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    const/4 v5, 0x0

    .line 72
    const v1, 0x7f080636

    .line 73
    .line 74
    .line 75
    invoke-virtual/range {v0 .. v5}, Lׅ/js1;->j(ILjava/lang/Runnable;Ljava/lang/Runnable;IZ)V

    .line 76
    .line 77
    .line 78
    const/4 p1, 0x1

    .line 79
    return p1

    .line 80
    :pswitch_1
    iget-object p1, p0, Lׅ/vq1;->B:Lׅ/nr1;

    .line 81
    .line 82
    iget-wide v0, p1, Lׅ/nr1;->Q:J

    .line 83
    .line 84
    const-wide/16 v2, 0x0

    .line 85
    .line 86
    cmp-long v4, v0, v2

    .line 87
    .line 88
    if-eqz v4, :cond_0

    .line 89
    .line 90
    iget v0, p1, Lׅ/nr1;->G:I

    .line 91
    .line 92
    invoke-static {v0}, Lׅ/su0;->Н(I)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_0

    .line 97
    .line 98
    new-instance v0, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 99
    .line 100
    iget-object v1, p1, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 101
    .line 102
    invoke-direct {v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 103
    .line 104
    .line 105
    const v1, 0x7f0801e9

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const v1, 0x7f0807ce

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    new-instance v1, Lׅ/xf;

    .line 120
    .line 121
    const/16 v2, 0xa

    .line 122
    .line 123
    invoke-direct {v1, v2, p1}, Lׅ/xf;-><init>(ILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    const p1, 0x7f080986

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const v0, 0x7f080205

    .line 134
    .line 135
    .line 136
    const/4 v1, 0x0

    .line 137
    invoke-virtual {p1, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 142
    .line 143
    .line 144
    :cond_0
    const/4 p1, 0x1

    .line 145
    return p1

    .line 146
    :pswitch_2
    new-instance p1, Landroid/content/Intent;

    .line 147
    .line 148
    const-string v0, "android.intent.action.MAIN"

    .line 149
    .line 150
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    iget-object v0, p0, Lׅ/vq1;->B:Lׅ/nr1;

    .line 154
    .line 155
    iget-object v1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 156
    .line 157
    const-class v2, Lcom/auris/audioplayer/dialogs/EqPresetsActivity;

    .line 158
    .line 159
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    const-string v1, "selectAndAssignMode"

    .line 164
    .line 165
    const/4 v2, 0x1

    .line 166
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 167
    .line 168
    .line 169
    const-string v1, "selectAndAssignDeviceId"

    .line 170
    .line 171
    iget v3, v0, Lׅ/nr1;->G:I

    .line 172
    .line 173
    invoke-virtual {p1, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 174
    .line 175
    .line 176
    const-string v1, "selectAndAssignProfileName"

    .line 177
    .line 178
    iget-object v3, v0, Lׅ/nr1;->I:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {p1, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 181
    .line 182
    .line 183
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 184
    .line 185
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 186
    .line 187
    .line 188
    return v2

    .line 189
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
