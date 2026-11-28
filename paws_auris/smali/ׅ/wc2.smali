.class public final Lׅ/wc2;
.super Lׅ/vs;
.source "_"


# instance fields
.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/wc2;->o:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public synthetic A(Landroid/content/Context;Landroid/os/Looper;Lׅ/l10;Ljava/lang/Object;Lׅ/bd2;Lׅ/bd2;)Lׅ/y5;
    .locals 7

    .line 1
    iget v0, p0, Lׅ/wc2;->o:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super/range {p0 .. p6}, Lׅ/vs;->A(Landroid/content/Context;Landroid/os/Looper;Lׅ/l10;Ljava/lang/Object;Lׅ/bd2;Lׅ/bd2;)Lׅ/y5;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    move-object v4, p4

    .line 12
    check-cast v4, Lׅ/g02;

    .line 13
    .line 14
    new-instance v0, Lׅ/yd2;

    .line 15
    .line 16
    move-object v1, p1

    .line 17
    move-object v2, p2

    .line 18
    move-object v3, p3

    .line 19
    move-object v5, p5

    .line 20
    move-object v6, p6

    .line 21
    invoke-direct/range {v0 .. v6}, Lׅ/yd2;-><init>(Landroid/content/Context;Landroid/os/Looper;Lׅ/l10;Lׅ/g02;Lׅ/bd2;Lׅ/bd2;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public А(Landroid/content/Context;Landroid/os/Looper;Lׅ/l10;Ljava/lang/Object;Lׅ/ia0;Lׅ/ja0;)Lׅ/y5;
    .locals 13

    .line 1
    iget v0, p0, Lׅ/wc2;->o:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    invoke-super/range {p0 .. p6}, Lׅ/vs;->А(Landroid/content/Context;Landroid/os/Looper;Lׅ/l10;Ljava/lang/Object;Lׅ/ia0;Lׅ/ja0;)Lׅ/y5;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_1
    move-object/from16 v0, p4

    .line 12
    .line 13
    check-cast v0, Lׅ/w5;

    .line 14
    .line 15
    new-instance v1, Lׅ/kq2;

    .line 16
    .line 17
    const/16 v4, 0xa1

    .line 18
    .line 19
    const/4 v8, 0x0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object/from16 v5, p3

    .line 23
    .line 24
    move-object/from16 v6, p5

    .line 25
    .line 26
    move-object/from16 v7, p6

    .line 27
    .line 28
    invoke-direct/range {v1 .. v8}, Lׅ/da0;-><init>(Landroid/content/Context;Landroid/os/Looper;ILׅ/l10;Lׅ/ia0;Lׅ/ja0;I)V

    .line 29
    .line 30
    .line 31
    return-object v1

    .line 32
    :pswitch_2
    move-object/from16 v0, p4

    .line 33
    .line 34
    check-cast v0, Lׅ/hm2;

    .line 35
    .line 36
    new-instance v2, Lׅ/vm2;

    .line 37
    .line 38
    move-object/from16 v6, p5

    .line 39
    .line 40
    check-cast v6, Lׅ/bd2;

    .line 41
    .line 42
    move-object/from16 v7, p6

    .line 43
    .line 44
    check-cast v7, Lׅ/bd2;

    .line 45
    .line 46
    move-object v3, p1

    .line 47
    move-object v4, p2

    .line 48
    move-object/from16 v5, p3

    .line 49
    .line 50
    invoke-direct/range {v2 .. v7}, Lׅ/vm2;-><init>(Landroid/content/Context;Landroid/os/Looper;Lׅ/l10;Lׅ/bd2;Lׅ/bd2;)V

    .line 51
    .line 52
    .line 53
    return-object v2

    .line 54
    :pswitch_3
    move-object/from16 v0, p4

    .line 55
    .line 56
    check-cast v0, Lׅ/rj;

    .line 57
    .line 58
    const-string v1, "Setting the API options is required."

    .line 59
    .line 60
    invoke-static {v0, v1}, Lׅ/uh;->H(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    new-instance v2, Lׅ/rv2;

    .line 64
    .line 65
    iget-object v6, v0, Lׅ/rj;->B:Lcom/google/android/gms/cast/CastDevice;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    int-to-long v7, v1

    .line 69
    iget-object v9, v0, Lׅ/rj;->A:Lׅ/gw2;

    .line 70
    .line 71
    iget-object v10, v0, Lׅ/rj;->X:Landroid/os/Bundle;

    .line 72
    .line 73
    move-object/from16 v11, p5

    .line 74
    .line 75
    check-cast v11, Lׅ/bd2;

    .line 76
    .line 77
    move-object/from16 v12, p6

    .line 78
    .line 79
    check-cast v12, Lׅ/bd2;

    .line 80
    .line 81
    move-object v3, p1

    .line 82
    move-object v4, p2

    .line 83
    move-object/from16 v5, p3

    .line 84
    .line 85
    invoke-direct/range {v2 .. v12}, Lׅ/rv2;-><init>(Landroid/content/Context;Landroid/os/Looper;Lׅ/l10;Lcom/google/android/gms/cast/CastDevice;JLׅ/sj;Landroid/os/Bundle;Lׅ/bd2;Lׅ/bd2;)V

    .line 86
    .line 87
    .line 88
    return-object v2

    .line 89
    :pswitch_4
    move-object/from16 v0, p4

    .line 90
    .line 91
    check-cast v0, Lׅ/rj;

    .line 92
    .line 93
    const-string v1, "Setting the API options is required."

    .line 94
    .line 95
    invoke-static {v0, v1}, Lׅ/uh;->H(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    new-instance v2, Lׅ/ew2;

    .line 99
    .line 100
    iget-object v6, v0, Lׅ/rj;->B:Lcom/google/android/gms/cast/CastDevice;

    .line 101
    .line 102
    const/4 v1, 0x0

    .line 103
    int-to-long v7, v1

    .line 104
    iget-object v9, v0, Lׅ/rj;->X:Landroid/os/Bundle;

    .line 105
    .line 106
    iget-object v10, v0, Lׅ/rj;->x:Ljava/lang/String;

    .line 107
    .line 108
    move-object/from16 v11, p5

    .line 109
    .line 110
    check-cast v11, Lׅ/bd2;

    .line 111
    .line 112
    move-object/from16 v12, p6

    .line 113
    .line 114
    check-cast v12, Lׅ/bd2;

    .line 115
    .line 116
    move-object v3, p1

    .line 117
    move-object v4, p2

    .line 118
    move-object/from16 v5, p3

    .line 119
    .line 120
    invoke-direct/range {v2 .. v12}, Lׅ/ew2;-><init>(Landroid/content/Context;Landroid/os/Looper;Lׅ/l10;Lcom/google/android/gms/cast/CastDevice;JLandroid/os/Bundle;Ljava/lang/String;Lׅ/bd2;Lׅ/bd2;)V

    .line 121
    .line 122
    .line 123
    return-object v2

    .line 124
    :pswitch_5
    invoke-static/range {p4 .. p4}, Lׅ/fw1;->A(Ljava/lang/Object;)Ljava/lang/ClassCastException;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    throw p1

    .line 129
    :pswitch_6
    move-object/from16 v0, p4

    .line 130
    .line 131
    check-cast v0, Lׅ/kv1;

    .line 132
    .line 133
    new-instance v2, Lׅ/jv1;

    .line 134
    .line 135
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    move-object/from16 v5, p3

    .line 139
    .line 140
    iget-object v0, v5, Lׅ/l10;->Х:Ljava/io/Serializable;

    .line 141
    .line 142
    check-cast v0, Ljava/lang/Integer;

    .line 143
    .line 144
    new-instance v6, Landroid/os/Bundle;

    .line 145
    .line 146
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 147
    .line 148
    .line 149
    const-string v1, "com.google.android.gms.signin.internal.clientRequestedAccount"

    .line 150
    .line 151
    const/4 v3, 0x0

    .line 152
    invoke-virtual {v6, v1, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 153
    .line 154
    .line 155
    if-eqz v0, :cond_0

    .line 156
    .line 157
    const-string v1, "com.google.android.gms.common.internal.ClientSettings.sessionId"

    .line 158
    .line 159
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    invoke-virtual {v6, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 164
    .line 165
    .line 166
    :cond_0
    const-string v0, "com.google.android.gms.signin.internal.offlineAccessRequested"

    .line 167
    .line 168
    const/4 v1, 0x0

    .line 169
    invoke-virtual {v6, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 170
    .line 171
    .line 172
    const-string v0, "com.google.android.gms.signin.internal.idTokenRequested"

    .line 173
    .line 174
    invoke-virtual {v6, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 175
    .line 176
    .line 177
    const-string v0, "com.google.android.gms.signin.internal.serverClientId"

    .line 178
    .line 179
    invoke-virtual {v6, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    const-string v0, "com.google.android.gms.signin.internal.usePromptModeForAuthCode"

    .line 183
    .line 184
    const/4 v4, 0x1

    .line 185
    invoke-virtual {v6, v0, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 186
    .line 187
    .line 188
    const-string v0, "com.google.android.gms.signin.internal.forceCodeForRefreshToken"

    .line 189
    .line 190
    invoke-virtual {v6, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 191
    .line 192
    .line 193
    const-string v0, "com.google.android.gms.signin.internal.hostedDomain"

    .line 194
    .line 195
    invoke-virtual {v6, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    const-string v0, "com.google.android.gms.signin.internal.logSessionId"

    .line 199
    .line 200
    invoke-virtual {v6, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    const-string v0, "com.google.android.gms.signin.internal.waitForAccessTokenRefresh"

    .line 204
    .line 205
    invoke-virtual {v6, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 206
    .line 207
    .line 208
    move-object v3, p1

    .line 209
    move-object v4, p2

    .line 210
    move-object/from16 v7, p5

    .line 211
    .line 212
    move-object/from16 v8, p6

    .line 213
    .line 214
    invoke-direct/range {v2 .. v8}, Lׅ/jv1;-><init>(Landroid/content/Context;Landroid/os/Looper;Lׅ/l10;Landroid/os/Bundle;Lׅ/ia0;Lׅ/ja0;)V

    .line 215
    .line 216
    .line 217
    return-object v2

    .line 218
    nop

    .line 219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
