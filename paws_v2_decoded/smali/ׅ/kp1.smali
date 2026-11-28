.class public final synthetic Lׅ/kp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lׅ/zp1;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/x10;


# direct methods
.method public synthetic constructor <init>(ILׅ/x10;Lׅ/zp1;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/kp1;->B:I

    iput-object p3, p0, Lׅ/kp1;->A:Lׅ/zp1;

    iput-object p2, p0, Lׅ/kp1;->X:Lׅ/x10;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/x10;Lׅ/zp1;)V
    .locals 1

    .line 2
    const/4 v0, 0x3

    iput v0, p0, Lׅ/kp1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/kp1;->X:Lׅ/x10;

    iput-object p2, p0, Lׅ/kp1;->A:Lׅ/zp1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lׅ/kp1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object v0, p0, Lׅ/kp1;->A:Lׅ/zp1;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iget-object v1, p0, Lׅ/kp1;->X:Lׅ/x10;

    .line 18
    .line 19
    invoke-virtual {v0, v1, p1}, Lׅ/zp1;->p0(Lׅ/x10;Z)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, v0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :pswitch_0
    check-cast p1, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 33
    .line 34
    iget-object v0, p0, Lׅ/kp1;->X:Lׅ/x10;

    .line 35
    .line 36
    iget-object v1, v0, Lׅ/x10;->r:Lׅ/ci0;

    .line 37
    .line 38
    iget v1, v1, Lׅ/zf0;->А:I

    .line 39
    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1, v1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setValue(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    new-instance v1, Lׅ/pp1;

    .line 48
    .line 49
    iget-object v2, p0, Lׅ/kp1;->A:Lׅ/zp1;

    .line 50
    .line 51
    invoke-direct {v1, v0, v2}, Lׅ/pp1;-><init>(Lׅ/x10;Lׅ/zp1;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 55
    .line 56
    .line 57
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_1
    check-cast p1, Landroid/content/Intent;

    .line 61
    .line 62
    const-string v0, "device"

    .line 63
    .line 64
    iget-object v1, p0, Lׅ/kp1;->A:Lׅ/zp1;

    .line 65
    .line 66
    iget-object v2, v1, Lׅ/zp1;->I:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const-string v0, "profileName"

    .line 73
    .line 74
    iget-object v1, v1, Lׅ/zp1;->L:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 77
    .line 78
    .line 79
    const/4 p1, 0x0

    .line 80
    iget-object v0, p0, Lׅ/kp1;->X:Lׅ/x10;

    .line 81
    .line 82
    invoke-virtual {v0, p1}, Lׅ/m30;->c(Z)V

    .line 83
    .line 84
    .line 85
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p1

    .line 88
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    iget-object v0, p0, Lׅ/kp1;->X:Lׅ/x10;

    .line 95
    .line 96
    if-lez p1, :cond_2

    .line 97
    .line 98
    iget-object v1, v0, Lׅ/x10;->D:Lׅ/ci0;

    .line 99
    .line 100
    iget v2, v1, Lׅ/zf0;->А:I

    .line 101
    .line 102
    if-ne v2, p1, :cond_1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_1
    invoke-virtual {v1, p1}, Lׅ/zf0;->у(I)V

    .line 106
    .line 107
    .line 108
    :cond_2
    :goto_1
    const/4 p1, 0x1

    .line 109
    iget-object v1, v0, Lׅ/x10;->z:Lׅ/zh0;

    .line 110
    .line 111
    invoke-virtual {v1, p1}, Lׅ/hh;->у(Z)V

    .line 112
    .line 113
    .line 114
    const/4 p1, 0x0

    .line 115
    invoke-virtual {v0, p1}, Lׅ/m30;->c(Z)V

    .line 116
    .line 117
    .line 118
    const-string p1, "set_codec_sr"

    .line 119
    .line 120
    iget-object v0, p0, Lׅ/kp1;->A:Lׅ/zp1;

    .line 121
    .line 122
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 123
    .line 124
    invoke-virtual {v1, p1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    const/4 v1, 0x5

    .line 129
    invoke-static {v0, v1}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 130
    .line 131
    .line 132
    const/16 v1, 0x64

    .line 133
    .line 134
    invoke-virtual {v0, v1, p1}, Lׅ/zp1;->g0(ILandroid/preference/Preference;)V

    .line 135
    .line 136
    .line 137
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p1

    .line 140
    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    iget-object v0, p0, Lׅ/kp1;->A:Lׅ/zp1;

    .line 147
    .line 148
    iget-object v1, p0, Lׅ/kp1;->X:Lׅ/x10;

    .line 149
    .line 150
    invoke-static {v0, v1, p1}, Lׅ/zp1;->c0(Lׅ/zp1;Lׅ/x10;Z)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    return-object p1

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
