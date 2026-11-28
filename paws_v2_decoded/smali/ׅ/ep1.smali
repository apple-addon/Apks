.class public final synthetic Lׅ/ep1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/zp1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/zp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ep1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ep1;->B:Lׅ/zp1;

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
    .locals 9

    .line 1
    iget p1, p0, Lׅ/ep1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object v1, p0, Lׅ/ep1;->B:Lׅ/zp1;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    packed-switch p1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance p1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v5, Lׅ/tp1;

    .line 16
    .line 17
    iget-object v3, p0, Lׅ/ep1;->B:Lׅ/zp1;

    .line 18
    .line 19
    invoke-direct {v5, p1, v3, v0}, Lׅ/tp1;-><init>(Lkotlin/jvm/internal/Ref$BooleanRef;Lׅ/zp1;I)V

    .line 20
    .line 21
    .line 22
    new-instance v6, Lׅ/tp1;

    .line 23
    .line 24
    invoke-direct {v6, p1, v3, v2}, Lׅ/tp1;-><init>(Lkotlin/jvm/internal/Ref$BooleanRef;Lׅ/zp1;I)V

    .line 25
    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x0

    .line 29
    const v4, 0x7f0806c8

    .line 30
    .line 31
    .line 32
    invoke-virtual/range {v3 .. v8}, Lׅ/yq1;->m(ILjava/lang/Runnable;Ljava/lang/Runnable;IZ)V

    .line 33
    .line 34
    .line 35
    return v2

    .line 36
    :pswitch_0
    iget-wide v3, v1, Lׅ/zp1;->S:J

    .line 37
    .line 38
    const-wide/16 v5, 0x0

    .line 39
    .line 40
    cmp-long p1, v3, v5

    .line 41
    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iget p1, v1, Lׅ/zp1;->J:I

    .line 45
    .line 46
    invoke-static {p1}, Lׅ/cz0;->y(I)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    new-instance p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 53
    .line 54
    iget-object v0, v1, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 55
    .line 56
    invoke-direct {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 57
    .line 58
    .line 59
    const v0, 0x7f080257

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const v0, 0x7f080863

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance v0, Lׅ/yf;

    .line 74
    .line 75
    const/16 v3, 0xb

    .line 76
    .line 77
    invoke-direct {v0, v3, v1}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const v1, 0x7f080a50

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const v0, 0x7f080205

    .line 88
    .line 89
    .line 90
    const/4 v1, 0x0

    .line 91
    invoke-virtual {p1, v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 96
    .line 97
    .line 98
    :cond_0
    return v2

    .line 99
    :pswitch_1
    new-instance p1, Landroid/content/Intent;

    .line 100
    .line 101
    const-string v0, "android.intent.action.MAIN"

    .line 102
    .line 103
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 107
    .line 108
    const-class v3, Lcom/maxmpz/audioplayer/dialogs/EqPresetsActivity;

    .line 109
    .line 110
    invoke-virtual {p1, v0, v3}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    const-string v0, "selectAndAssignMode"

    .line 115
    .line 116
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 117
    .line 118
    .line 119
    const-string v0, "selectAndAssignDeviceId"

    .line 120
    .line 121
    iget v3, v1, Lׅ/zp1;->J:I

    .line 122
    .line 123
    invoke-virtual {p1, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    const-string v0, "selectAndAssignProfileName"

    .line 127
    .line 128
    iget-object v3, v1, Lׅ/zp1;->L:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {p1, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 131
    .line 132
    .line 133
    iget-object v0, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 134
    .line 135
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 136
    .line 137
    .line 138
    return v2

    .line 139
    :pswitch_2
    new-instance p1, Landroid/content/Intent;

    .line 140
    .line 141
    iget-object v2, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 142
    .line 143
    const-class v3, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;

    .line 144
    .line 145
    invoke-direct {p1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 146
    .line 147
    .line 148
    iget-object v2, v1, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 149
    .line 150
    iget-object v2, v2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 151
    .line 152
    const-string v3, "uniqName"

    .line 153
    .line 154
    invoke-virtual {p1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 155
    .line 156
    .line 157
    const-string v2, "device"

    .line 158
    .line 159
    iget-object v3, v1, Lׅ/zp1;->I:Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {p1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 162
    .line 163
    .line 164
    const-string v2, "profileName"

    .line 165
    .line 166
    iget-object v3, v1, Lׅ/zp1;->L:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {p1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    .line 170
    .line 171
    iget-object v1, v1, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 172
    .line 173
    invoke-static {v1, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->addParentActivityIntentInfo(Landroid/app/Activity;Landroid/content/Intent;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 177
    .line 178
    .line 179
    return v0

    .line 180
    nop

    .line 181
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
