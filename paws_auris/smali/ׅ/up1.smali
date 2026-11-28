.class public final synthetic Lׅ/up1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/wp1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/wp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/up1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/up1;->B:Lׅ/wp1;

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
    .locals 2

    .line 1
    iget p1, p0, Lׅ/up1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/up1;->B:Lׅ/wp1;

    .line 7
    .line 8
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const p2, 0x7f0d015c

    .line 11
    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 p2, 0x0

    .line 18
    const/4 v0, 0x0

    .line 19
    const v1, 0x7f0d003c

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :pswitch_0
    iget-object p1, p0, Lׅ/up1;->B:Lׅ/wp1;

    .line 28
    .line 29
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 30
    .line 31
    const p2, 0x7f0d0034

    .line 32
    .line 33
    .line 34
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const/4 p2, 0x0

    .line 39
    const/4 v0, 0x0

    .line 40
    const v1, 0x7f0d0206

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :pswitch_1
    iget-object p1, p0, Lׅ/up1;->B:Lׅ/wp1;

    .line 48
    .line 49
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 50
    .line 51
    const p2, 0x7f0d015c

    .line 52
    .line 53
    .line 54
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const/4 p2, 0x0

    .line 59
    const/4 v0, 0x0

    .line 60
    const v1, 0x7f0d003c

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :pswitch_2
    iget-object p1, p0, Lׅ/up1;->B:Lׅ/wp1;

    .line 68
    .line 69
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 70
    .line 71
    check-cast p2, Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-eqz p2, :cond_0

    .line 78
    .line 79
    new-instance p2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 80
    .line 81
    invoke-direct {p2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 82
    .line 83
    .line 84
    const v0, 0x7f080521

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    const v0, 0x7f080522

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    const v0, 0x7f080001

    .line 99
    .line 100
    .line 101
    const/4 v1, 0x0

    .line 102
    invoke-virtual {p2, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 107
    .line 108
    .line 109
    const p2, 0x7f0d015c

    .line 110
    .line 111
    .line 112
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    const p2, 0x7f0d003c

    .line 117
    .line 118
    .line 119
    const/4 v0, 0x0

    .line 120
    invoke-interface {p1, p2, v0, v0, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_0
    const/4 p1, 0x1

    .line 124
    return p1

    .line 125
    :pswitch_3
    iget-object p1, p0, Lׅ/up1;->B:Lׅ/wp1;

    .line 126
    .line 127
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 128
    .line 129
    check-cast p2, Ljava/lang/Boolean;

    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    if-eqz p2, :cond_1

    .line 136
    .line 137
    new-instance p2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 138
    .line 139
    invoke-direct {p2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 140
    .line 141
    .line 142
    const v0, 0x7f08051f

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    const v0, 0x7f080520

    .line 150
    .line 151
    .line 152
    invoke-virtual {p2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    const v0, 0x7f080001

    .line 157
    .line 158
    .line 159
    const/4 v1, 0x0

    .line 160
    invoke-virtual {p2, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-virtual {p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 165
    .line 166
    .line 167
    const p2, 0x7f0d015c

    .line 168
    .line 169
    .line 170
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    const p2, 0x7f0d003c

    .line 175
    .line 176
    .line 177
    const/4 v0, 0x0

    .line 178
    invoke-interface {p1, p2, v0, v0, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    :cond_1
    const/4 p1, 0x1

    .line 182
    return p1

    .line 183
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
