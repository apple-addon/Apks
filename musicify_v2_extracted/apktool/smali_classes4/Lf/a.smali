.class public abstract LLf/a;
.super LMe/b;
.source "MusicApp"


# virtual methods
.method public final s(Landroid/os/Parcel;I)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p2, v1, :cond_1

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-eq p2, v2, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    sget-object p2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 10
    .line 11
    invoke-static {p1}, LMe/c;->a(Landroid/os/Parcel;)Landroid/os/Parcelable;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-static {p1}, LMe/c;->b(Landroid/os/Parcel;)V

    .line 18
    .line 19
    .line 20
    check-cast p0, LKf/n;

    .line 21
    .line 22
    iget-object p1, p0, LKf/n;->i:LKf/p;

    .line 23
    .line 24
    iget-object p1, p1, LKf/p;->c:LMe/n;

    .line 25
    .line 26
    iget-object v0, p0, LKf/n;->g:LVe/l;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, LMe/n;->c(LVe/l;)V

    .line 29
    .line 30
    .line 31
    const-string p1, "error.code"

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iget-object p0, p0, LKf/n;->f:LMe/d;

    .line 46
    .line 47
    invoke-virtual {p0, p2}, LMe/d;->a([Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, LKf/c;

    .line 51
    .line 52
    invoke-direct {p0, p1}, LKf/c;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 56
    .line 57
    .line 58
    return v1

    .line 59
    :cond_1
    sget-object p2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 60
    .line 61
    invoke-static {p1}, LMe/c;->a(Landroid/os/Parcel;)Landroid/os/Parcelable;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, Landroid/os/Bundle;

    .line 66
    .line 67
    invoke-static {p1}, LMe/c;->b(Landroid/os/Parcel;)V

    .line 68
    .line 69
    .line 70
    check-cast p0, LKf/n;

    .line 71
    .line 72
    new-array p1, v0, [Ljava/lang/Object;

    .line 73
    .line 74
    iget-object v2, p0, LKf/n;->f:LMe/d;

    .line 75
    .line 76
    const-string v3, "onCompleteRequestAgeSignalsAccess"

    .line 77
    .line 78
    invoke-virtual {v2, v3, p1}, LMe/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, LKf/n;->i:LKf/p;

    .line 82
    .line 83
    iget-object v3, p1, LKf/p;->c:LMe/n;

    .line 84
    .line 85
    iget-object v4, p0, LKf/n;->g:LVe/l;

    .line 86
    .line 87
    invoke-virtual {v3, v4}, LMe/n;->c(LVe/l;)V

    .line 88
    .line 89
    .line 90
    const-string v3, "age.sharing.consent.intent"

    .line 91
    .line 92
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    const/4 v6, 0x0

    .line 97
    if-nez v5, :cond_2

    .line 98
    .line 99
    move-object v3, v6

    .line 100
    goto :goto_0

    .line 101
    :cond_2
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 102
    .line 103
    const/16 v7, 0x21

    .line 104
    .line 105
    if-lt v5, v7, :cond_3

    .line 106
    .line 107
    invoke-static {p2}, LKf/m;->a(Landroid/os/Bundle;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    check-cast v3, Landroid/app/PendingIntent;

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    invoke-virtual {p2, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    check-cast v3, Landroid/app/PendingIntent;

    .line 119
    .line 120
    :goto_0
    if-nez v3, :cond_5

    .line 121
    .line 122
    const-string p0, "age.signals.status"

    .line 123
    .line 124
    invoke-virtual {p2, p0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-eqz p1, :cond_4

    .line 129
    .line 130
    invoke-virtual {p2, p0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    :cond_4
    new-instance p0, LKf/r;

    .line 139
    .line 140
    invoke-direct {p0, v6}, LKf/r;-><init>(Ljava/lang/Integer;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v4, p0}, LVe/l;->d(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    return v1

    .line 147
    :cond_5
    new-array p2, v0, [Ljava/lang/Object;

    .line 148
    .line 149
    const-string v0, "In-app age sharing consent"

    .line 150
    .line 151
    invoke-virtual {v2, v0, p2}, LMe/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    new-instance p2, Landroid/content/Intent;

    .line 155
    .line 156
    const-class v0, Lcom/google/android/play/agesignals/AgeSharingConsentWrapperActivity;

    .line 157
    .line 158
    iget-object p0, p0, LKf/n;->h:Landroid/app/Activity;

    .line 159
    .line 160
    invoke-direct {p2, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 161
    .line 162
    .line 163
    const-string v0, "confirmation_intent"

    .line 164
    .line 165
    invoke-virtual {p2, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 166
    .line 167
    .line 168
    iget-object v0, p1, LKf/p;->a:Landroid/os/Handler;

    .line 169
    .line 170
    new-instance v2, LKf/l;

    .line 171
    .line 172
    invoke-direct {v2, p1, v0, v4}, LKf/l;-><init>(LKf/p;Landroid/os/Handler;LVe/l;)V

    .line 173
    .line 174
    .line 175
    const-string p1, "result_receiver"

    .line 176
    .line 177
    invoke-virtual {p2, p1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 181
    .line 182
    .line 183
    return v1
.end method
