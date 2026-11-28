.class public final synthetic Lׅ/rs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lׅ/m52;Lׅ/ob;ILjava/lang/Runnable;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/rs1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/rs1;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/rs1;->x:Ljava/lang/Object;

    iput p3, p0, Lׅ/rs1;->A:I

    iput-object p4, p0, Lׅ/rs1;->y:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/xs1;ILcom/auris/audioplayer/preference/ProgressPreference;Lcom/auris/audioplayer/preference/ProgressPreference;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/rs1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/rs1;->X:Ljava/lang/Object;

    iput p2, p0, Lׅ/rs1;->A:I

    iput-object p3, p0, Lׅ/rs1;->x:Ljava/lang/Object;

    iput-object p4, p0, Lׅ/rs1;->y:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget v0, p0, Lׅ/rs1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/rs1;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/m52;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/rs1;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/ob;

    .line 13
    .line 14
    iget v2, p0, Lׅ/rs1;->A:I

    .line 15
    .line 16
    iget-object v3, p0, Lׅ/rs1;->y:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v3, Ljava/lang/Runnable;

    .line 19
    .line 20
    iget-object v4, v0, Lׅ/m52;->Х:Lׅ/zy1;

    .line 21
    .line 22
    :try_start_0
    iget-object v5, v0, Lׅ/m52;->А:Lׅ/c20;

    .line 23
    .line 24
    new-instance v6, Lׅ/X;

    .line 25
    .line 26
    const/16 v7, 0x11

    .line 27
    .line 28
    invoke-direct {v6, v7, v5}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    move-object v5, v4

    .line 32
    check-cast v5, Lׅ/zl1;

    .line 33
    .line 34
    invoke-virtual {v5, v6}, Lׅ/zl1;->Х(Lׅ/yy1;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    iget-object v5, v0, Lׅ/m52;->В:Landroid/content/Context;

    .line 38
    .line 39
    const-string v6, "connectivity"

    .line 40
    .line 41
    invoke-virtual {v5, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Landroid/net/ConnectivityManager;

    .line 46
    .line 47
    invoke-virtual {v5}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    if-eqz v5, :cond_0

    .line 52
    .line 53
    invoke-virtual {v5}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_0

    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, Lׅ/m52;->В(Lׅ/ob;I)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    goto :goto_2

    .line 65
    :cond_0
    new-instance v5, Lׅ/j52;

    .line 66
    .line 67
    invoke-direct {v5, v0, v1, v2}, Lׅ/j52;-><init>(Lׅ/m52;Lׅ/ob;I)V

    .line 68
    .line 69
    .line 70
    check-cast v4, Lׅ/zl1;

    .line 71
    .line 72
    invoke-virtual {v4, v5}, Lׅ/zl1;->Х(Lׅ/yy1;)Ljava/lang/Object;
    :try_end_0
    .catch Lׅ/xy1; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    .line 75
    :goto_0
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catch_0
    :try_start_1
    iget-object v0, v0, Lׅ/m52;->A:Lׅ/ft0;

    .line 80
    .line 81
    add-int/lit8 v2, v2, 0x1

    .line 82
    .line 83
    const/4 v4, 0x0

    .line 84
    invoke-virtual {v0, v1, v2, v4}, Lׅ/ft0;->w(Lׅ/ob;IZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :goto_1
    return-void

    .line 89
    :goto_2
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 90
    .line 91
    .line 92
    throw v0

    .line 93
    :pswitch_0
    iget-object v0, p0, Lׅ/rs1;->X:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, Lׅ/xs1;

    .line 96
    .line 97
    iget-object v1, p0, Lׅ/rs1;->x:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v1, Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 100
    .line 101
    iget-object v2, p0, Lׅ/rs1;->y:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v2, Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 104
    .line 105
    iget-boolean v3, v0, Lׅ/js1;->С:Z

    .line 106
    .line 107
    if-eqz v3, :cond_1

    .line 108
    .line 109
    goto/16 :goto_4

    .line 110
    .line 111
    :cond_1
    iget v3, p0, Lׅ/rs1;->A:I

    .line 112
    .line 113
    const/4 v4, 0x0

    .line 114
    const/4 v5, 0x1

    .line 115
    if-ne v3, v5, :cond_2

    .line 116
    .line 117
    invoke-virtual {v1, v5}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 118
    .line 119
    .line 120
    const v3, 0x7f080826

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setTitle(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 130
    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_2
    const/4 v6, 0x2

    .line 134
    if-ne v3, v6, :cond_3

    .line 135
    .line 136
    invoke-virtual {v1, v5}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 137
    .line 138
    .line 139
    const v3, 0x7f080827

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setTitle(I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v2, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_3
    if-nez v3, :cond_4

    .line 153
    .line 154
    invoke-virtual {v2, v5}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1, v4}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 158
    .line 159
    .line 160
    const v2, 0x7f08062e

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setTitle(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1, v5}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 167
    .line 168
    .line 169
    :cond_4
    :goto_3
    iget-object v2, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 170
    .line 171
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    const-string v3, "__DataAPI"

    .line 176
    .line 177
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Lׅ/fs;

    .line 182
    .line 183
    invoke-virtual {v2}, Lׅ/fs;->В()Lׅ/oc;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    new-instance v4, Lׅ/oc;

    .line 188
    .line 189
    const/4 v5, 0x7

    .line 190
    invoke-direct {v4, v0, v1, v5}, Lׅ/oc;-><init>(Lcom/auris/widget/MsgBusSubscriber;Ljava/lang/Object;I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v3, v4}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 194
    .line 195
    .line 196
    iget-object v1, v2, Lׅ/fs;->А:Lׅ/p20;

    .line 197
    .line 198
    iget-object v1, v1, Lׅ/p20;->В:Lׅ/gd;

    .line 199
    .line 200
    invoke-virtual {v4, v1}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 201
    .line 202
    .line 203
    new-instance v5, Lׅ/em0;

    .line 204
    .line 205
    const-string v1, "sum(folders.num_files)"

    .line 206
    .line 207
    const-string v2, "(SELECT COUNT(*) FROM playlists)"

    .line 208
    .line 209
    const-string v3, "count(*)"

    .line 210
    .line 211
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    iget-object v0, v0, Lׅ/js1;->Р:Lׅ/mg1;

    .line 216
    .line 217
    invoke-virtual {v0}, Lׅ/mg1;->getFolders()Lׅ/yf1;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 222
    .line 223
    .line 224
    move-result-object v7

    .line 225
    const/4 v11, -0x1

    .line 226
    const/4 v9, -0x1

    .line 227
    const/4 v8, 0x0

    .line 228
    const/4 v10, 0x0

    .line 229
    invoke-direct/range {v5 .. v11}, Lׅ/em0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4, v5}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 233
    .line 234
    .line 235
    :goto_4
    return-void

    .line 236
    nop

    .line 237
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
