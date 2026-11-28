.class public final synthetic Lׅ/qi1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:Landroid/content/Context;

.field public final synthetic А:Ljava/io/Serializable;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/io/Serializable;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/qi1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/qi1;->B:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/qi1;->А:Ljava/io/Serializable;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/qi1;->A:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 6

    .line 1
    iget p1, p0, Lׅ/qi1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    iget-object v2, p0, Lׅ/qi1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/qi1;->А:Ljava/io/Serializable;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/qi1;->B:Landroid/content/Context;

    .line 10
    .line 11
    packed-switch p1, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast v4, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 15
    .line 16
    check-cast v3, [Z

    .line 17
    .line 18
    check-cast v2, Lׅ/zo1;

    .line 19
    .line 20
    sget-boolean p1, Lׅ/p31;->K:Z

    .line 21
    .line 22
    if-nez p1, :cond_2

    .line 23
    .line 24
    sget-boolean p1, Lׅ/p31;->К:Z

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    new-instance p1, Landroid/content/Intent;

    .line 40
    .line 41
    const-string v2, "com.samsung.settings.BLUETOOTH_AVC_SETTINGS"

    .line 42
    .line 43
    invoke-direct {p1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 47
    .line 48
    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    array-length p1, v3

    .line 52
    if-ne p1, v0, :cond_3

    .line 53
    .line 54
    aput-boolean v0, v3, v1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    const p1, 0x7f08059e

    .line 58
    .line 59
    .line 60
    const v1, 0x7f080578

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, p1, v1}, Lׅ/yq1;->G(II)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    :goto_0
    new-instance p1, Landroid/content/Intent;

    .line 68
    .line 69
    const-string v2, "android.settings.BLUETOOTH_SETTINGS"

    .line 70
    .line 71
    invoke-direct {p1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 75
    .line 76
    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    array-length p1, v3

    .line 80
    if-ne p1, v0, :cond_3

    .line 81
    .line 82
    aput-boolean v0, v3, v1

    .line 83
    .line 84
    :cond_3
    :goto_1
    return v0

    .line 85
    :pswitch_0
    check-cast v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 86
    .line 87
    check-cast v2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 88
    .line 89
    sget p1, Lcom/maxmpz/audioplayer/preference/RestorePlayUnlockerPurchasePref;->k:I

    .line 90
    .line 91
    invoke-static {v4}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    instance-of v5, p1, Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;

    .line 96
    .line 97
    if-eqz v5, :cond_4

    .line 98
    .line 99
    check-cast p1, Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;

    .line 100
    .line 101
    invoke-interface {p1}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;->getAlertDialogBuilder()Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    goto :goto_2

    .line 106
    :cond_4
    const/4 p1, 0x0

    .line 107
    :goto_2
    if-nez p1, :cond_5

    .line 108
    .line 109
    const/4 v0, 0x0

    .line 110
    goto :goto_4

    .line 111
    :cond_5
    const v1, 0x7f0803da

    .line 112
    .line 113
    .line 114
    invoke-interface {p1, v1}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setTitle(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    iget-object v1, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v1, Ljava/lang/CharSequence;

    .line 121
    .line 122
    invoke-interface {p1, v1}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iget-boolean v1, v2, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 127
    .line 128
    if-eqz v1, :cond_6

    .line 129
    .line 130
    const v1, 0x7f080205

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_6
    const v1, 0x7f08033d

    .line 135
    .line 136
    .line 137
    :goto_3
    new-instance v3, Lׅ/z2;

    .line 138
    .line 139
    const/16 v5, 0xc

    .line 140
    .line 141
    invoke-direct {v3, v2, v5, v4}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-interface {p1, v1, v3}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-interface {p1}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->show()Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 149
    .line 150
    .line 151
    :goto_4
    return v0

    .line 152
    nop

    .line 153
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
