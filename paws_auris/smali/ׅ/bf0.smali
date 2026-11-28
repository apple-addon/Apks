.class public final synthetic Lׅ/bf0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/bf0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/bf0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/bf0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/bf0;->x:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 4

    .line 1
    iget p2, p0, Lׅ/bf0;->B:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lׅ/bf0;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p2, Lׅ/xs1;

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/bf0;->X:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, [Ljava/lang/String;

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/bf0;->x:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Landroid/preference/Preference;

    .line 17
    .line 18
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v3, 0x17

    .line 21
    .line 22
    if-lt v2, v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {p2, v0}, Lׅ/js1;->X([Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    check-cast p1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/auris/widget/app/PseudoAlertDialog;->requestPermissions([Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    :cond_1
    check-cast v1, Landroid/preference/TwoStatePreference;

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    invoke-virtual {v1, p1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, Lׅ/xs1;->G()V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void

    .line 49
    :pswitch_0
    iget-object p2, p0, Lׅ/bf0;->A:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p2, Lׅ/js1;

    .line 52
    .line 53
    iget-object v0, p0, Lׅ/bf0;->X:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Ljava/lang/Runnable;

    .line 56
    .line 57
    iget-object v1, p0, Lׅ/bf0;->x:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v1, Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 62
    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    iget-object p2, p2, Lׅ/js1;->B:Landroid/os/Handler;

    .line 67
    .line 68
    new-instance v0, Lׅ/ka;

    .line 69
    .line 70
    const/16 v2, 0x1a

    .line 71
    .line 72
    invoke-direct {v0, p1, v2, v1}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const-wide/16 v1, 0x33

    .line 76
    .line 77
    invoke-virtual {p2, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 78
    .line 79
    .line 80
    :cond_2
    return-void

    .line 81
    :pswitch_1
    iget-object p1, p0, Lׅ/bf0;->A:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p1, Landroid/preference/Preference;

    .line 84
    .line 85
    iget-object p2, p0, Lׅ/bf0;->X:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p2, Lׅ/gq1;

    .line 88
    .line 89
    const-string v0, "null cannot be cast to non-null type com.auris.audioplayer.preference.MultilineSwitchPreference"

    .line 90
    .line 91
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    move-object v0, p1

    .line 95
    check-cast v0, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;

    .line 96
    .line 97
    const/4 v1, 0x1

    .line 98
    invoke-virtual {v0, v1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 99
    .line 100
    .line 101
    iget-object p2, p2, Lׅ/gq1;->G:Lׅ/cq1;

    .line 102
    .line 103
    iget-object v0, p0, Lׅ/bf0;->x:Ljava/lang/Object;

    .line 104
    .line 105
    invoke-virtual {p2, p1, v0}, Lׅ/cq1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :pswitch_2
    iget-object p1, p0, Lׅ/bf0;->A:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p1, Lׅ/s;

    .line 112
    .line 113
    iget-object p2, p0, Lׅ/bf0;->X:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p2, Lׅ/cf0;

    .line 116
    .line 117
    iget-object v0, p0, Lׅ/bf0;->x:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, Landroid/net/Uri;

    .line 120
    .line 121
    iget-object v1, p2, Lׅ/cf0;->X:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 122
    .line 123
    if-eqz v1, :cond_3

    .line 124
    .line 125
    const/4 v2, 0x0

    .line 126
    invoke-virtual {v1, v2}, Lcom/auris/widget/app/PseudoAlertDialog;->setCancelable(Z)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 127
    .line 128
    .line 129
    :cond_3
    iget-object v1, p2, Lׅ/cf0;->X:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 130
    .line 131
    if-eqz v1, :cond_4

    .line 132
    .line 133
    const v2, 0x7f0809cd

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1, v2}, Lcom/auris/widget/app/PseudoAlertDialog;->toProgress(I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 137
    .line 138
    .line 139
    :cond_4
    iget-object v1, p2, Lׅ/cf0;->y:Landroid/os/Handler;

    .line 140
    .line 141
    new-instance v2, Lׅ/ze0;

    .line 142
    .line 143
    const/4 v3, 0x2

    .line 144
    invoke-direct {v2, p2, v0, p1, v3}, Lׅ/ze0;-><init>(Lׅ/cf0;Landroid/net/Uri;Lׅ/s;I)V

    .line 145
    .line 146
    .line 147
    const-wide/16 p1, 0xfa

    .line 148
    .line 149
    invoke-virtual {v1, v2, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
