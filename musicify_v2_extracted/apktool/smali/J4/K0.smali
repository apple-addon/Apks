.class public final synthetic LJ4/K0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LW0/i;
.implements Landroidx/fragment/app/M;
.implements LVe/g;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/K0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    iget-object p0, p0, LJ4/K0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/commerce/fragments/C;

    .line 4
    .line 5
    const-string p1, "sdk_auth_result_code"

    .line 6
    .line 7
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const-string v0, "sdk_auth_result_data"

    .line 12
    .line 13
    invoke-virtual {p2, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Landroid/content/Intent;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    const-string v0, "\');"

    .line 23
    .line 24
    const-string v1, "javascript:"

    .line 25
    .line 26
    if-nez p1, :cond_3

    .line 27
    .line 28
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-virtual {p0, v2, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->O1(ILandroid/content/Intent;)V

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/C;->Q:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Lcom/apple/android/music/commerce/fragments/C;->Q:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v1, "(\'canceled\', \'"

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/commerce/fragments/C;->M:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    if-eqz p2, :cond_6

    .line 70
    .line 71
    const-string v0, "music_user_token_error"

    .line 72
    .line 73
    invoke-virtual {p2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_6

    .line 78
    .line 79
    sget-object v1, LCa/d;->USER_CANCELLED:LCa/d;

    .line 80
    .line 81
    invoke-virtual {v1}, LCa/d;->a()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p2, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    sget-object v1, LCa/d;->NO_SUBSCRIPTION:LCa/d;

    .line 90
    .line 91
    invoke-virtual {v1}, LCa/d;->a()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eq v0, v1, :cond_2

    .line 96
    .line 97
    sget-object v1, LCa/d;->SUBSCRIPTION_EXPIRED:LCa/d;

    .line 98
    .line 99
    invoke-virtual {v1}, LCa/d;->a()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-ne v0, v1, :cond_1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->O1(ILandroid/content/Intent;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/C;->T:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz p1, :cond_6

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/C;->Q1()V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_3
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    if-eqz p2, :cond_6

    .line 125
    .line 126
    const-string p1, "music_user_token"

    .line 127
    .line 128
    invoke-virtual {p2, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    const/4 p1, -0x1

    .line 132
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->O1(ILandroid/content/Intent;)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/C;->Q:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz p1, :cond_4

    .line 138
    .line 139
    new-instance p1, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    iget-object p2, p0, Lcom/apple/android/music/commerce/fragments/C;->Q:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string p2, "(\'success\', \'"

    .line 150
    .line 151
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    iget-object p2, p0, Lcom/apple/android/music/commerce/fragments/C;->M:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/C;->T:Ljava/lang/String;

    .line 171
    .line 172
    if-eqz p1, :cond_5

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/C;->Q1()V

    .line 175
    .line 176
    .line 177
    :cond_5
    :goto_1
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 178
    .line 179
    .line 180
    :cond_6
    return-void
.end method

.method public h(D)D
    .locals 7

    .line 1
    iget-object p0, p0, LJ4/K0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LW0/o;

    .line 4
    .line 5
    iget-object v0, p0, LW0/o;->k:LW0/i;

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, LW0/i;->h(D)D

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    iget p1, p0, LW0/o;->e:F

    .line 12
    .line 13
    float-to-double v3, p1

    .line 14
    iget p0, p0, LW0/o;->f:F

    .line 15
    .line 16
    float-to-double v5, p0

    .line 17
    invoke-static/range {v1 .. v6}, Lui/j;->f(DDD)D

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    return-wide p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/K0;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/m4;->q:Lz3/f;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onAudioAttributesChanged(Lz3/f;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/K0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Landroid/content/Context;

    .line 4
    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->c(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
