.class public final synthetic Lׅ/qp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic А:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/qp1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/qp1;->А:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/qp1;->B:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 9

    .line 1
    iget v0, p0, Lׅ/qp1;->В:I

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type kotlin.Int"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lׅ/qp1;->B:Ljava/lang/Object;

    .line 7
    .line 8
    iget-object v4, p0, Lׅ/qp1;->А:Ljava/lang/Object;

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast v4, Lׅ/lo1;

    .line 14
    .line 15
    check-cast v3, Landroid/preference/Preference;

    .line 16
    .line 17
    iget-object p1, v4, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 18
    .line 19
    new-instance p2, Lׅ/tq1;

    .line 20
    .line 21
    const/16 v0, 0xb

    .line 22
    .line 23
    invoke-direct {p2, v4, v0, v3}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return v2

    .line 30
    :pswitch_0
    check-cast v4, Lׅ/lo1;

    .line 31
    .line 32
    check-cast v3, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;

    .line 33
    .line 34
    iget-object p1, v4, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 35
    .line 36
    new-instance p2, Lׅ/tq1;

    .line 37
    .line 38
    const/16 v0, 0x9

    .line 39
    .line 40
    invoke-direct {p2, v4, v0, v3}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 44
    .line 45
    .line 46
    return v2

    .line 47
    :pswitch_1
    check-cast v4, Lׅ/cs1;

    .line 48
    .line 49
    check-cast v3, Ljava/io/File;

    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    :try_start_0
    check-cast p2, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_0

    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/io/File;->createNewFile()Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object p1, v0

    .line 68
    goto :goto_1

    .line 69
    :cond_0
    invoke-virtual {v4}, Lׅ/cs1;->L()V

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-virtual {v4, v2}, Lׅ/yq1;->k(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :goto_1
    const-string p2, "SettingsHelperMisc"

    .line 77
    .line 78
    const-string v0, ""

    .line 79
    .line 80
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 81
    .line 82
    .line 83
    :goto_2
    return v2

    .line 84
    :pswitch_2
    check-cast v4, Lׅ/vr1;

    .line 85
    .line 86
    check-cast v3, Landroid/preference/Preference;

    .line 87
    .line 88
    invoke-static {v4, v3, p2}, Lׅ/vr1;->J(Lׅ/vr1;Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    return p1

    .line 93
    :pswitch_3
    move-object v0, v4

    .line 94
    check-cast v0, Lׅ/lo1;

    .line 95
    .line 96
    move-object v5, v3

    .line 97
    check-cast v5, Lcom/maxmpz/audioplayer/preference/NumberListPreference;

    .line 98
    .line 99
    iget-object v1, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 100
    .line 101
    move-object v3, p2

    .line 102
    check-cast v3, Ljava/lang/Integer;

    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    new-instance v3, Lׅ/iq1;

    .line 109
    .line 110
    move-object v7, p1

    .line 111
    move-object v8, p2

    .line 112
    move-object v4, v0

    .line 113
    invoke-direct/range {v3 .. v8}, Lׅ/iq1;-><init>(Lׅ/lo1;Lcom/maxmpz/audioplayer/preference/NumberListPreference;ILandroid/preference/Preference;Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    if-eqz v6, :cond_2

    .line 117
    .line 118
    const p1, 0x7f080838

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    new-instance p2, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    const v2, 0x7f080839

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v2, "\n\n"

    .line 141
    .line 142
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const v4, 0x7f0805c5

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 159
    .line 160
    const/16 v5, 0x16

    .line 161
    .line 162
    if-ge v4, v5, :cond_1

    .line 163
    .line 164
    const v4, 0x7f08083c

    .line 165
    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_1
    const v4, 0x7f080834

    .line 169
    .line 170
    .line 171
    :goto_3
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const v2, 0x7f080555

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    const p2, 0x7f08021e

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    const v4, 0x7f0805b7

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    move-object v1, p1

    .line 210
    move-object v5, v3

    .line 211
    move-object v3, p2

    .line 212
    invoke-virtual/range {v0 .. v5}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 213
    .line 214
    .line 215
    const/4 v2, 0x0

    .line 216
    goto :goto_4

    .line 217
    :cond_2
    invoke-virtual {v3}, Lׅ/iq1;->run()V

    .line 218
    .line 219
    .line 220
    :goto_4
    return v2

    .line 221
    :pswitch_4
    move-object v7, p1

    .line 222
    move-object v8, p2

    .line 223
    check-cast v4, Lׅ/ni;

    .line 224
    .line 225
    check-cast v3, Lׅ/zp1;

    .line 226
    .line 227
    invoke-static {v8, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    move-object p2, v8

    .line 231
    check-cast p2, Ljava/lang/Integer;

    .line 232
    .line 233
    invoke-virtual {v4, p2}, Lׅ/ni;->set(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    const/16 p1, 0x64

    .line 237
    .line 238
    invoke-virtual {v3, p1, v7}, Lׅ/zp1;->g0(ILandroid/preference/Preference;)V

    .line 239
    .line 240
    .line 241
    return v2

    .line 242
    :pswitch_5
    move-object v7, p1

    .line 243
    move-object v8, p2

    .line 244
    check-cast v4, Lׅ/ni;

    .line 245
    .line 246
    check-cast v3, Lׅ/zp1;

    .line 247
    .line 248
    invoke-static {v8, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    move-object p2, v8

    .line 252
    check-cast p2, Ljava/lang/Integer;

    .line 253
    .line 254
    invoke-interface {v4, p2}, Lkotlin/reflect/KMutableProperty0;->set(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    const/16 p1, 0x3e8

    .line 258
    .line 259
    invoke-virtual {v3, p1, v7}, Lׅ/zp1;->g0(ILandroid/preference/Preference;)V

    .line 260
    .line 261
    .line 262
    return v2

    .line 263
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
