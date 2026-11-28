.class public final synthetic Lׅ/vp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/wp1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/wp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/vp1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/vp1;->B:Lׅ/wp1;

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
    .locals 3

    .line 1
    iget v0, p0, Lׅ/vp1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/vp1;->B:Lׅ/wp1;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    invoke-direct {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f080632

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const v1, 0x7f0805b2

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance v1, Lׅ/xf;

    .line 35
    .line 36
    const/16 v2, 0x9

    .line 37
    .line 38
    invoke-direct {v1, v2, v0}, Lׅ/xf;-><init>(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    const v0, 0x7f080001

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const v0, 0x7f0800f9

    .line 49
    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-virtual {p1, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 57
    .line 58
    .line 59
    :goto_0
    const/4 p1, 0x1

    .line 60
    return p1

    .line 61
    :pswitch_0
    new-instance p1, Lׅ/u70;

    .line 62
    .line 63
    const/16 v0, 0x1c

    .line 64
    .line 65
    iget-object v1, p0, Lׅ/vp1;->B:Lׅ/wp1;

    .line 66
    .line 67
    invoke-direct {p1, v0, v1}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-virtual {v1, v2, p1, v0}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_1
    iget-object v0, p0, Lׅ/vp1;->B:Lׅ/wp1;

    .line 77
    .line 78
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 79
    .line 80
    check-cast p1, Landroid/preference/TwoStatePreference;

    .line 81
    .line 82
    invoke-virtual {p1}, Landroid/preference/TwoStatePreference;->isChecked()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    const/4 v1, 0x0

    .line 87
    if-eqz p1, :cond_0

    .line 88
    .line 89
    new-instance p1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 90
    .line 91
    invoke-direct {p1, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 92
    .line 93
    .line 94
    const v2, 0x7f0804bd

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    const v2, 0x7f0804be

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const v2, 0x7f080001

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 116
    .line 117
    .line 118
    :cond_0
    const p1, 0x7f0d015c

    .line 119
    .line 120
    .line 121
    invoke-static {v0, p1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    const v0, 0x7f0d003c

    .line 126
    .line 127
    .line 128
    const/4 v2, 0x0

    .line 129
    invoke-interface {p1, v0, v2, v2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
