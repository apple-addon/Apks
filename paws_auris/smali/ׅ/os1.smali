.class public final synthetic Lׅ/os1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/qs1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/qs1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/os1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/os1;->B:Lׅ/qs1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 3

    .line 1
    iget p1, p0, Lׅ/os1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object p2, p0, Lׅ/os1;->B:Lׅ/qs1;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    new-instance p1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 17
    .line 18
    iget-object v0, p2, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 19
    .line 20
    invoke-direct {p1, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 21
    .line 22
    .line 23
    const v0, 0x7f0805b6

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const v0, 0x7f080587

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const v0, 0x7f080001

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {p1, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 46
    .line 47
    .line 48
    :cond_0
    iget-object p1, p2, Lׅ/js1;->B:Landroid/os/Handler;

    .line 49
    .line 50
    new-instance v0, Lׅ/ps1;

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    invoke-direct {v0, p2, v1}, Lׅ/ps1;-><init>(Lׅ/qs1;I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 57
    .line 58
    .line 59
    :goto_0
    const/4 p1, 0x1

    .line 60
    return p1

    .line 61
    :pswitch_0
    iget-object p1, p0, Lׅ/os1;->B:Lׅ/qs1;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    check-cast p2, Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    const/4 v0, 0x2

    .line 73
    if-ne p2, v0, :cond_1

    .line 74
    .line 75
    new-instance p2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 76
    .line 77
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 78
    .line 79
    invoke-direct {p2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 80
    .line 81
    .line 82
    const p1, 0x7f0800be

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const p2, 0x7f080587

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    const p2, 0x7f080001

    .line 97
    .line 98
    .line 99
    const/4 v0, 0x0

    .line 100
    invoke-virtual {p1, p2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 105
    .line 106
    .line 107
    :cond_1
    const/4 p1, 0x1

    .line 108
    return p1

    .line 109
    :pswitch_1
    check-cast p2, Ljava/lang/Integer;

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    const/4 p2, 0x2

    .line 116
    iget-object v0, p0, Lׅ/os1;->B:Lׅ/qs1;

    .line 117
    .line 118
    if-ne p1, p2, :cond_2

    .line 119
    .line 120
    new-instance p1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 121
    .line 122
    iget-object p2, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 123
    .line 124
    invoke-direct {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 125
    .line 126
    .line 127
    const p2, 0x7f0809cc

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    const p2, 0x7f080587

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    const p2, 0x7f080001

    .line 142
    .line 143
    .line 144
    const/4 v1, 0x0

    .line 145
    invoke-virtual {p1, p2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 150
    .line 151
    .line 152
    :cond_2
    iget-object p1, v0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 153
    .line 154
    new-instance p2, Lׅ/ps1;

    .line 155
    .line 156
    const/4 v1, 0x0

    .line 157
    invoke-direct {p2, v0, v1}, Lׅ/ps1;-><init>(Lׅ/qs1;I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 161
    .line 162
    .line 163
    goto :goto_0

    .line 164
    :pswitch_2
    iget-object p1, p0, Lׅ/os1;->B:Lׅ/qs1;

    .line 165
    .line 166
    iget-object v0, p1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 167
    .line 168
    new-instance v1, Lׅ/ka;

    .line 169
    .line 170
    const/16 v2, 0x1d

    .line 171
    .line 172
    invoke-direct {v1, p1, v2, p2}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 176
    .line 177
    .line 178
    goto :goto_0

    .line 179
    :pswitch_3
    check-cast p2, Ljava/lang/Boolean;

    .line 180
    .line 181
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    if-eqz p1, :cond_3

    .line 186
    .line 187
    const p1, 0x7f08063d

    .line 188
    .line 189
    .line 190
    const p2, 0x7f0807a9

    .line 191
    .line 192
    .line 193
    iget-object v0, p0, Lׅ/os1;->B:Lׅ/qs1;

    .line 194
    .line 195
    invoke-virtual {v0, p1, p2}, Lׅ/js1;->D(II)V

    .line 196
    .line 197
    .line 198
    :cond_3
    const/4 p1, 0x1

    .line 199
    return p1

    .line 200
    nop

    .line 201
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
