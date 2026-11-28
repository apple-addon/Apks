.class public final synthetic Lׅ/ho1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/jo1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/jo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ho1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ho1;->B:Lׅ/jo1;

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
    .locals 7

    .line 1
    iget p1, p0, Lׅ/ho1;->В:I

    .line 2
    .line 3
    const v0, 0x7f080001

    .line 4
    .line 5
    .line 6
    const v1, 0x7f0d003c

    .line 7
    .line 8
    .line 9
    const v2, 0x7f0d015c

    .line 10
    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    iget-object v6, p0, Lׅ/ho1;->B:Lׅ/jo1;

    .line 16
    .line 17
    packed-switch p1, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    iget-object p1, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 21
    .line 22
    invoke-static {p1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1, v1, v5, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return v3

    .line 30
    :pswitch_0
    iget-object p1, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 31
    .line 32
    const p2, 0x7f0d0034

    .line 33
    .line 34
    .line 35
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const p2, 0x7f0d0206

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, p2, v5, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return v3

    .line 46
    :pswitch_1
    iget-object p1, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 47
    .line 48
    invoke-static {p1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-interface {p1, v1, v5, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return v3

    .line 56
    :pswitch_2
    iget-object p1, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 57
    .line 58
    check-cast p2, Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_0

    .line 65
    .line 66
    new-instance p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 67
    .line 68
    invoke-direct {p2, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 69
    .line 70
    .line 71
    const v6, 0x7f0805ac

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    const v6, 0x7f0805ad

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {p2, v0, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    invoke-virtual {p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 90
    .line 91
    .line 92
    invoke-static {p1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-interface {p1, v1, v5, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_0
    return v3

    .line 100
    :pswitch_3
    iget-object p1, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 101
    .line 102
    check-cast p2, Ljava/lang/Boolean;

    .line 103
    .line 104
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_1

    .line 109
    .line 110
    new-instance p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 111
    .line 112
    invoke-direct {p2, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 113
    .line 114
    .line 115
    const v6, 0x7f0805aa

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    const v6, 0x7f0805ab

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-virtual {p2, v0, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-virtual {p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 134
    .line 135
    .line 136
    invoke-static {p1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-interface {p1, v1, v5, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_1
    return v3

    .line 144
    nop

    .line 145
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
