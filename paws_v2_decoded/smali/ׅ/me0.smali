.class public final synthetic Lׅ/me0;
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
    iput p4, p0, Lׅ/me0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/me0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/me0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/me0;->x:Ljava/lang/Object;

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
    .locals 5

    .line 1
    iget p2, p0, Lׅ/me0;->B:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    iget-object v2, p0, Lׅ/me0;->x:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/me0;->X:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/me0;->A:Ljava/lang/Object;

    .line 10
    .line 11
    packed-switch p2, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast v4, Lׅ/lr1;

    .line 15
    .line 16
    check-cast v3, [Ljava/lang/String;

    .line 17
    .line 18
    check-cast v2, Landroid/preference/Preference;

    .line 19
    .line 20
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    const/16 v0, 0x17

    .line 23
    .line 24
    if-lt p2, v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v4, v3}, Lׅ/yq1;->X([Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-nez p2, :cond_1

    .line 31
    .line 32
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 33
    .line 34
    invoke-virtual {p1, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->requestPermissions([Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    :cond_1
    check-cast v2, Landroid/preference/TwoStatePreference;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Lׅ/lr1;->L()V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void

    .line 50
    :pswitch_0
    check-cast v4, Lׅ/yq1;

    .line 51
    .line 52
    check-cast v3, Ljava/lang/Runnable;

    .line 53
    .line 54
    check-cast v2, Ljava/lang/String;

    .line 55
    .line 56
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 57
    .line 58
    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    iget-object p2, v4, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 62
    .line 63
    new-instance v1, Lׅ/tq1;

    .line 64
    .line 65
    invoke-direct {v1, p1, v0, v2}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    const-wide/16 v2, 0x33

    .line 69
    .line 70
    invoke-virtual {p2, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 71
    .line 72
    .line 73
    :cond_2
    return-void

    .line 74
    :pswitch_1
    check-cast v4, Landroid/preference/Preference;

    .line 75
    .line 76
    check-cast v3, Lׅ/so1;

    .line 77
    .line 78
    const-string p1, "null cannot be cast to non-null type com.maxmpz.audioplayer.preference.MultilineSwitchPreference"

    .line 79
    .line 80
    invoke-static {v4, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    move-object p1, v4

    .line 84
    check-cast p1, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 85
    .line 86
    invoke-virtual {p1, v1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 87
    .line 88
    .line 89
    iget-object p1, v3, Lׅ/so1;->J:Lׅ/oo1;

    .line 90
    .line 91
    invoke-virtual {p1, v4, v2}, Lׅ/oo1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :pswitch_2
    check-cast v4, Lׅ/s;

    .line 96
    .line 97
    check-cast v3, Lׅ/ne0;

    .line 98
    .line 99
    check-cast v2, Landroid/net/Uri;

    .line 100
    .line 101
    iget-object p1, v3, Lׅ/ne0;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 102
    .line 103
    if-eqz p1, :cond_3

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setCancelable(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 106
    .line 107
    .line 108
    :cond_3
    iget-object p1, v3, Lׅ/ne0;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 109
    .line 110
    if-eqz p1, :cond_4

    .line 111
    .line 112
    const p2, 0x7f080a97

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 116
    .line 117
    .line 118
    :cond_4
    iget-object p1, v3, Lׅ/ne0;->y:Landroid/os/Handler;

    .line 119
    .line 120
    new-instance p2, Lׅ/ke0;

    .line 121
    .line 122
    const/4 v0, 0x2

    .line 123
    invoke-direct {p2, v3, v2, v4, v0}, Lׅ/ke0;-><init>(Lׅ/ne0;Landroid/net/Uri;Lׅ/s;I)V

    .line 124
    .line 125
    .line 126
    const-wide/16 v0, 0xfa

    .line 127
    .line 128
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    nop

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
