.class public final Lׅ/hq1;
.super Lׅ/yq1;
.source "_"


# instance fields
.field public final synthetic l:I

.field public m:Ljava/lang/Object;

.field public n:Ljava/lang/Object;

.field public q:Ljava/lang/Object;

.field public r:Ljava/lang/Object;

.field public s:Ljava/lang/Object;

.field public final t:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/hq1;->l:I

    .line 2
    .line 3
    packed-switch p4, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const p4, 0x7f16000a

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lׅ/hq1;->q:Ljava/lang/Object;

    .line 18
    .line 19
    new-instance p1, Lcom/maxmpz/audioplayer/player/AudioPlatform;

    .line 20
    .line 21
    invoke-direct {p1}, Lcom/maxmpz/audioplayer/player/AudioPlatform;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lׅ/hq1;->t:Ljava/lang/Object;

    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_0
    const p4, 0x7f160026

    .line 28
    .line 29
    .line 30
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Ljava/lang/Object;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lׅ/hq1;->n:Ljava/lang/Object;

    .line 39
    .line 40
    new-instance p1, Lׅ/ps1;

    .line 41
    .line 42
    const/4 p2, 0x1

    .line 43
    invoke-direct {p1, p0, p2}, Lׅ/ps1;-><init>(Lׅ/hq1;I)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lׅ/hq1;->r:Ljava/lang/Object;

    .line 47
    .line 48
    new-instance p1, Lׅ/ps1;

    .line 49
    .line 50
    const/4 p3, 0x2

    .line 51
    invoke-direct {p1, p0, p3}, Lׅ/ps1;-><init>(Lׅ/hq1;I)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lׅ/hq1;->s:Ljava/lang/Object;

    .line 55
    .line 56
    new-instance p1, Lׅ/vq1;

    .line 57
    .line 58
    invoke-direct {p1, p0, p2}, Lׅ/vq1;-><init>(Lׅ/yq1;I)V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Lׅ/hq1;->t:Ljava/lang/Object;

    .line 62
    .line 63
    iget-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 64
    .line 65
    const-string p2, "pref initial rescan"

    .line 66
    .line 67
    const/4 p3, 0x0

    .line 68
    invoke-static {p1, p2, p3}, Lcom/maxmpz/milk/scanner/MilkScanService;->B(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public J(Landroid/content/SharedPreferences;Landroid/preference/PreferenceGroup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/preference/SwitchPreference;
    .locals 2

    .line 1
    new-instance v0, Landroid/preference/SwitchPreference;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/preference/SwitchPreference;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2, v0}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p3}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p4}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 p2, 0x0

    .line 20
    invoke-virtual {v0, p2}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 21
    .line 22
    .line 23
    iget-object p3, p0, Lׅ/hq1;->t:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p3, Lׅ/vq1;

    .line 26
    .line 27
    invoke-virtual {v0, p3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p5}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1, p5, p2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    xor-int/lit8 p1, p1, 0x1

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method public L()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/ul0;->Р(Landroid/content/Context;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "/storage/emulated/"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x2f

    .line 20
    .line 21
    const/16 v2, 0x12

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->indexOf(II)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, -0x1

    .line 28
    if-eq v1, v2, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_0
    return-object v0
.end method

.method public M(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/hq1;->q:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/hq1;->r:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lcom/maxmpz/audioplayer/preference/LargeRawTextPreference;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lcom/maxmpz/audioplayer/preference/LargeRawTextPreference;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v1, v2, v3}, Lcom/maxmpz/audioplayer/preference/LargeRawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lׅ/hq1;->r:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 22
    .line 23
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-static {v0}, Lkotlin/text/StringsKt;->А(Ljava/lang/StringBuilder;)V

    .line 27
    .line 28
    .line 29
    new-instance v3, Ljava/text/SimpleDateFormat;

    .line 30
    .line 31
    const-string v4, "HH:mm:ss.SSS"

    .line 32
    .line 33
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 34
    .line 35
    invoke-direct {v3, v4, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Ljava/util/Date;

    .line 39
    .line 40
    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 v3, 0x20

    .line 51
    .line 52
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    :try_start_0
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    const/4 v6, 0x0

    .line 64
    invoke-virtual {v4, v5, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    iget-object v4, v4, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const/16 v4, 0xa

    .line 74
    .line 75
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catchall_0
    nop

    .line 80
    :goto_0
    const-string v4, "Device: "

    .line 81
    .line 82
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    sget-object v4, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    sget-object v4, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    sget-object v4, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string v4, " \""

    .line 123
    .line 124
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    sget-object v4, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v4, "\" "

    .line 133
    .line 134
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    sget-object v4, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    sget-object v4, Landroid/os/Build;->DISPLAY:Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    sget-object v3, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    .line 154
    .line 155
    if-eqz v3, :cond_1

    .line 156
    .line 157
    invoke-static {v3}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    :cond_1
    iget-object v3, p0, Lׅ/hq1;->t:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v3, Lcom/maxmpz/audioplayer/player/AudioPlatform;

    .line 167
    .line 168
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/player/AudioPlatform;->В()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    const v4, 0x7f080005

    .line 173
    .line 174
    .line 175
    if-eqz v3, :cond_2

    .line 176
    .line 177
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    if-nez v5, :cond_3

    .line 182
    .line 183
    :cond_2
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    :cond_3
    const-string v5, "USB Exclusive:"

    .line 188
    .line 189
    const-string v6, "\n"

    .line 190
    .line 191
    invoke-static {v0, v3, v6, v5, v6}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iget-object v3, p0, Lׅ/hq1;->s:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v3, Ljava/lang/String;

    .line 197
    .line 198
    if-eqz v3, :cond_4

    .line 199
    .line 200
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    if-nez v5, :cond_5

    .line 205
    .line 206
    :cond_4
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    :cond_5
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-virtual {v1, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 218
    .line 219
    .line 220
    if-eqz p1, :cond_6

    .line 221
    .line 222
    const/4 v6, 0x0

    .line 223
    const/4 v7, 0x0

    .line 224
    iget-object v2, p0, Lׅ/yq1;->О:Lcom/maxmpz/widget/MsgBus;

    .line 225
    .line 226
    const v4, 0x7f0d053e

    .line 227
    .line 228
    .line 229
    const/4 v5, 0x0

    .line 230
    move-object v3, p0

    .line 231
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :cond_6
    return-void
.end method

.method public N(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    const-string v1, "vis_rescan"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 12
    .line 13
    const-string v2, "vis_full_rescan"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object v2, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 24
    .line 25
    iget-object v3, p0, Lׅ/hq1;->n:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget v2, Lcom/maxmpz/milk/scanner/MilkScanService;->B:I

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    if-ne v2, v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0, v3}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-virtual {v0, p1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v3}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance v2, Lׅ/m;

    .line 50
    .line 51
    const/16 v3, 0x14

    .line 52
    .line 53
    invoke-direct {v2, p0, v0, v1, v3}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object p1, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 59
    .line 60
    iget-object v0, p0, Lׅ/hq1;->n:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 63
    .line 64
    .line 65
    move-result-wide v3

    .line 66
    invoke-virtual {p1, v2, v0, v3, v4}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_1
    invoke-virtual {v2}, Lׅ/m;->run()V

    .line 71
    .line 72
    .line 73
    :cond_2
    return-void
.end method

.method public o(Landroid/view/Menu;)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/hq1;->l:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    const v0, 0x7f0d0724

    .line 8
    .line 9
    .line 10
    const v1, 0x7f080810

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-interface {p1, v2, v0, v2, v1}, Landroid/view/Menu;->add(IIII)Landroid/view/MenuItem;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0d0378

    .line 29
    .line 30
    .line 31
    const v3, 0x7f0801e0

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v2, v0, v2, v3}, Landroid/view/Menu;->add(IIII)Landroid/view/MenuItem;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 45
    .line 46
    .line 47
    new-instance v0, Landroid/content/Intent;

    .line 48
    .line 49
    const-string v3, "android.intent.action.SEND"

    .line 50
    .line 51
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lׅ/hq1;->n:Ljava/lang/Object;

    .line 55
    .line 56
    const-string v3, "text/plain"

    .line 57
    .line 58
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    const-string v3, "android.intent.extra.TEXT"

    .line 62
    .line 63
    const-string v4, ""

    .line 64
    .line 65
    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 66
    .line 67
    .line 68
    new-instance v3, Landroid/widget/ShareActionProvider;

    .line 69
    .line 70
    iget-object v4, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 71
    .line 72
    invoke-direct {v3, v4}, Landroid/widget/ShareActionProvider;-><init>(Landroid/content/Context;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v0}, Landroid/widget/ShareActionProvider;->setShareIntent(Landroid/content/Intent;)V

    .line 76
    .line 77
    .line 78
    iput-object v3, p0, Lׅ/hq1;->m:Ljava/lang/Object;

    .line 79
    .line 80
    const v0, 0x7f0d0377

    .line 81
    .line 82
    .line 83
    const v3, 0x7f080963

    .line 84
    .line 85
    .line 86
    invoke-interface {p1, v2, v0, v2, v3}, Landroid/view/Menu;->add(IIII)Landroid/view/MenuItem;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lׅ/hq1;->m:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, Landroid/widget/ShareActionProvider;

    .line 96
    .line 97
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionProvider(Landroid/view/ActionProvider;)Landroid/view/MenuItem;

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 101
    .line 102
    .line 103
    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/hq1;->l:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0d04e6

    .line 8
    .line 9
    .line 10
    if-eq p2, v0, :cond_0

    .line 11
    .line 12
    const v0, 0x7f0d04e5

    .line 13
    .line 14
    .line 15
    if-ne p2, v0, :cond_1

    .line 16
    .line 17
    :cond_0
    iget v0, p0, Lׅ/yq1;->A:I

    .line 18
    .line 19
    const v2, 0x7f160038

    .line 20
    .line 21
    .line 22
    if-ne v0, v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lׅ/hq1;->N(Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    invoke-super/range {p0 .. p5}, Lׅ/yq1;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_0
    invoke-super/range {p0 .. p5}, Lׅ/yq1;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    move-object p1, p0

    .line 35
    const p3, 0x7f0d0676

    .line 36
    .line 37
    .line 38
    if-ne p2, p3, :cond_3

    .line 39
    .line 40
    instance-of p2, p5, Ljava/lang/String;

    .line 41
    .line 42
    if-eqz p2, :cond_2

    .line 43
    .line 44
    check-cast p5, Ljava/lang/String;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p5, 0x0

    .line 48
    :goto_0
    iput-object p5, p1, Lׅ/hq1;->s:Ljava/lang/Object;

    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    invoke-virtual {p0, p2}, Lׅ/hq1;->M(Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const p3, 0x7f0d0092

    .line 56
    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Lׅ/hq1;->M(Z)V

    .line 61
    .line 62
    .line 63
    :cond_4
    :goto_1
    return-void

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final w()V
    .locals 14

    .line 1
    iget v0, p0, Lׅ/hq1;->l:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lׅ/hq1;->r:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/ps1;

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/hq1;->s:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Lׅ/ps1;

    .line 14
    .line 15
    const-string v3, "enable_vis"

    .line 16
    .line 17
    iget-object v4, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 18
    .line 19
    invoke-virtual {v4, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    move-object v4, v3

    .line 24
    check-cast v4, Landroid/preference/SwitchPreference;

    .line 25
    .line 26
    sget-object v5, Lׅ/q20;->f:Lׅ/pt1;

    .line 27
    .line 28
    iget v5, v5, Lׅ/zf0;->А:I

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v5, 0x0

    .line 36
    :goto_0
    invoke-virtual {v4, v5}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lׅ/ps1;

    .line 40
    .line 41
    const/4 v5, 0x3

    .line 42
    invoke-direct {v4, p0, v5}, Lׅ/ps1;-><init>(Lׅ/hq1;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 46
    .line 47
    .line 48
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 49
    .line 50
    const-string v4, "vis_frs_type"

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    new-instance v4, Lׅ/ps1;

    .line 59
    .line 60
    const/4 v5, 0x4

    .line 61
    invoke-direct {v4, p0, v5}, Lׅ/ps1;-><init>(Lׅ/hq1;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 68
    .line 69
    const-string v4, "vis_in_lib"

    .line 70
    .line 71
    invoke-virtual {v3, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    iget-object v4, p0, Lׅ/yq1;->i:Lׅ/nq1;

    .line 76
    .line 77
    if-eqz v3, :cond_2

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 83
    .line 84
    const-string v5, "vis_controls_faded_alpha"

    .line 85
    .line 86
    invoke-virtual {v3, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    if-eqz v3, :cond_3

    .line 91
    .line 92
    invoke-virtual {v3, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 93
    .line 94
    .line 95
    :cond_3
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 96
    .line 97
    const-string v5, "vis_panel_faded_alpha"

    .line 98
    .line 99
    invoke-virtual {v3, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    if-eqz v3, :cond_4

    .line 104
    .line 105
    invoke-virtual {v3, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 106
    .line 107
    .line 108
    :cond_4
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 109
    .line 110
    const-string v5, "vis_use_compact_bars"

    .line 111
    .line 112
    invoke-virtual {v3, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    if-eqz v3, :cond_5

    .line 117
    .line 118
    invoke-virtual {v3, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 119
    .line 120
    .line 121
    :cond_5
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 122
    .line 123
    const-string v5, "vis_list_faded_alpha"

    .line 124
    .line 125
    invoke-virtual {v3, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    if-eqz v3, :cond_6

    .line 130
    .line 131
    invoke-virtual {v3, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 132
    .line 133
    .line 134
    :cond_6
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 135
    .line 136
    const-string v5, "vis_aa_visible"

    .line 137
    .line 138
    invoke-virtual {v3, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    if-eqz v3, :cond_7

    .line 143
    .line 144
    invoke-virtual {v3, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 145
    .line 146
    .line 147
    :cond_7
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 148
    .line 149
    const-string v3, "milk_hd"

    .line 150
    .line 151
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    if-eqz v2, :cond_8

    .line 156
    .line 157
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 158
    .line 159
    .line 160
    :cond_8
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 161
    .line 162
    const-string v3, "milk_crop_aspect"

    .line 163
    .line 164
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    if-eqz v2, :cond_9

    .line 169
    .line 170
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 171
    .line 172
    .line 173
    :cond_9
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 174
    .line 175
    const-string v3, "milk_30_fps"

    .line 176
    .line 177
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    if-eqz v2, :cond_a

    .line 182
    .line 183
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 184
    .line 185
    .line 186
    :cond_a
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 187
    .line 188
    const-string v3, "milk_strict"

    .line 189
    .line 190
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    if-eqz v2, :cond_b

    .line 195
    .line 196
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 197
    .line 198
    .line 199
    :cond_b
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 200
    .line 201
    const-string v2, "vis_rescan"

    .line 202
    .line 203
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    new-instance v2, Lׅ/rs1;

    .line 208
    .line 209
    invoke-direct {v2, p0, v6}, Lׅ/rs1;-><init>(Lׅ/hq1;I)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 213
    .line 214
    .line 215
    const-string v0, "vis_rescan_hint"

    .line 216
    .line 217
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 218
    .line 219
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-virtual {p0}, Lׅ/hq1;->L()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    new-array v3, v1, [Ljava/lang/Object;

    .line 228
    .line 229
    aput-object v2, v3, v6

    .line 230
    .line 231
    iget-object v2, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 232
    .line 233
    const v5, 0x7f08068e

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2, v5, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 241
    .line 242
    .line 243
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 244
    .line 245
    const-string v3, "vis_full_rescan"

    .line 246
    .line 247
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    new-instance v5, Lׅ/ws1;

    .line 252
    .line 253
    invoke-direct {v5, p0, v2, v1}, Lׅ/ws1;-><init>(Lׅ/yq1;Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, v5}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 257
    .line 258
    .line 259
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 260
    .line 261
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    new-instance v3, Lׅ/rs1;

    .line 266
    .line 267
    invoke-direct {v3, p0, v1}, Lׅ/rs1;-><init>(Lׅ/hq1;I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0, v6}, Lׅ/hq1;->N(Z)V

    .line 274
    .line 275
    .line 276
    const-string v0, "vis_extra_delay_info"

    .line 277
    .line 278
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 279
    .line 280
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    if-eqz v0, :cond_c

    .line 285
    .line 286
    check-cast v0, Lcom/maxmpz/audioplayer/preference/RedirectPreference;

    .line 287
    .line 288
    const-string v1, "audio_outputs"

    .line 289
    .line 290
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/PrefBase;->setTarget(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    :cond_c
    const-string v0, "vis_fs_hide_bars"

    .line 294
    .line 295
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 296
    .line 297
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    if-eqz v0, :cond_d

    .line 302
    .line 303
    invoke-virtual {v0, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 304
    .line 305
    .line 306
    :cond_d
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 307
    .line 308
    const-string v1, "restore_defaults"

    .line 309
    .line 310
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    new-instance v1, Lׅ/rs1;

    .line 315
    .line 316
    const/4 v3, 0x2

    .line 317
    invoke-direct {v1, p0, v3}, Lׅ/rs1;-><init>(Lׅ/hq1;I)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 321
    .line 322
    .line 323
    iget-object v0, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 324
    .line 325
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    const-string v1, "vis_presets_pak"

    .line 330
    .line 331
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    const-string v3, "vis_presets"

    .line 340
    .line 341
    invoke-virtual {v0, v3, v6}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 342
    .line 343
    .line 344
    move-result-object v8

    .line 345
    iput-object v8, p0, Lׅ/hq1;->m:Ljava/lang/Object;

    .line 346
    .line 347
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 348
    .line 349
    const-string v3, "list"

    .line 350
    .line 351
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    move-object v9, v0

    .line 356
    check-cast v9, Landroid/preference/PreferenceGroup;

    .line 357
    .line 358
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 359
    .line 360
    const-string v3, "list_3rdparty"

    .line 361
    .line 362
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    move-object v3, v0

    .line 367
    check-cast v3, Landroid/preference/PreferenceGroup;

    .line 368
    .line 369
    if-eqz v8, :cond_e

    .line 370
    .line 371
    if-eqz v9, :cond_e

    .line 372
    .line 373
    if-nez v3, :cond_f

    .line 374
    .line 375
    :cond_e
    move-object v7, p0

    .line 376
    goto/16 :goto_6

    .line 377
    .line 378
    :cond_f
    const v0, 0x7f08081c

    .line 379
    .line 380
    .line 381
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v10

    .line 385
    const/4 v11, 0x0

    .line 386
    const-string v12, "builtin:"

    .line 387
    .line 388
    move-object v7, p0

    .line 389
    invoke-virtual/range {v7 .. v12}, Lׅ/hq1;->J(Landroid/content/SharedPreferences;Landroid/preference/PreferenceGroup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/preference/SwitchPreference;

    .line 390
    .line 391
    .line 392
    new-instance v0, Ljava/lang/StringBuilder;

    .line 393
    .line 394
    const-string v4, "apk://"

    .line 395
    .line 396
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    invoke-static {v5}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v5

    .line 407
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v12

    .line 414
    const v0, 0x7f08082c

    .line 415
    .line 416
    .line 417
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v10

    .line 421
    invoke-virtual/range {v7 .. v12}, Lׅ/hq1;->J(Landroid/content/SharedPreferences;Landroid/preference/PreferenceGroup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/preference/SwitchPreference;

    .line 422
    .line 423
    .line 424
    move-object v5, v12

    .line 425
    const v0, 0x7f080820

    .line 426
    .line 427
    .line 428
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v10

    .line 432
    invoke-virtual {p0}, Lׅ/hq1;->L()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v11

    .line 436
    const-string v12, "dir:"

    .line 437
    .line 438
    move-object v9, v3

    .line 439
    invoke-virtual/range {v7 .. v12}, Lׅ/hq1;->J(Landroid/content/SharedPreferences;Landroid/preference/PreferenceGroup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/preference/SwitchPreference;

    .line 440
    .line 441
    .line 442
    new-instance v3, Ljava/util/ArrayList;

    .line 443
    .line 444
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 445
    .line 446
    .line 447
    :try_start_0
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    const/16 v7, 0x80

    .line 452
    .line 453
    invoke-virtual {v0, v7}, Landroid/content/pm/PackageManager;->getInstalledApplications(I)Ljava/util/List;

    .line 454
    .line 455
    .line 456
    move-result-object v7

    .line 457
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 458
    .line 459
    .line 460
    move-result-object v7

    .line 461
    :cond_10
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 462
    .line 463
    .line 464
    move-result v10

    .line 465
    if-eqz v10, :cond_11

    .line 466
    .line 467
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v10

    .line 471
    check-cast v10, Landroid/content/pm/ApplicationInfo;

    .line 472
    .line 473
    invoke-static {v0, v10}, Lׅ/tt0;->C(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;)Lׅ/yt0;

    .line 474
    .line 475
    .line 476
    move-result-object v10

    .line 477
    if-eqz v10, :cond_10

    .line 478
    .line 479
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 480
    .line 481
    .line 482
    goto :goto_1

    .line 483
    :catchall_0
    move-exception v0

    .line 484
    const-string v7, "MilkPresetDiscovery"

    .line 485
    .line 486
    const-string v10, "Failed to scan presets from apks"

    .line 487
    .line 488
    invoke-static {v7, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 489
    .line 490
    .line 491
    :cond_11
    instance-of v0, v8, Ljava/lang/Iterable;

    .line 492
    .line 493
    if-eqz v0, :cond_12

    .line 494
    .line 495
    move-object v0, v8

    .line 496
    check-cast v0, Ljava/lang/Iterable;

    .line 497
    .line 498
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    goto :goto_2

    .line 503
    :cond_12
    invoke-interface {v8}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    :goto_2
    new-instance v13, Ljava/util/HashSet;

    .line 516
    .line 517
    invoke-direct {v13}, Ljava/util/HashSet;-><init>()V

    .line 518
    .line 519
    .line 520
    :cond_13
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 521
    .line 522
    .line 523
    move-result v7

    .line 524
    if-eqz v7, :cond_15

    .line 525
    .line 526
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v7

    .line 530
    check-cast v7, Ljava/lang/String;

    .line 531
    .line 532
    if-eqz v7, :cond_13

    .line 533
    .line 534
    invoke-virtual {v7, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 535
    .line 536
    .line 537
    move-result v10

    .line 538
    if-nez v10, :cond_14

    .line 539
    .line 540
    goto :goto_3

    .line 541
    :cond_14
    invoke-virtual {v13, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 542
    .line 543
    .line 544
    goto :goto_3

    .line 545
    :cond_15
    invoke-virtual {v13, v5}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 549
    .line 550
    .line 551
    move-result v0

    .line 552
    const/4 v5, 0x0

    .line 553
    :goto_4
    if-ge v5, v0, :cond_17

    .line 554
    .line 555
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v7

    .line 559
    add-int/lit8 v5, v5, 0x1

    .line 560
    .line 561
    check-cast v7, Lׅ/yt0;

    .line 562
    .line 563
    new-instance v10, Ljava/lang/StringBuilder;

    .line 564
    .line 565
    invoke-direct {v10, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    iget-object v11, v7, Lׅ/yt0;->B:Ljava/lang/String;

    .line 569
    .line 570
    move-object v12, v11

    .line 571
    iget-object v11, v7, Lׅ/yt0;->B:Ljava/lang/String;

    .line 572
    .line 573
    invoke-static {v12}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v12

    .line 577
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 578
    .line 579
    .line 580
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v12

    .line 584
    iget-object v10, v7, Lׅ/yt0;->В:Ljava/lang/String;

    .line 585
    .line 586
    move-object v7, p0

    .line 587
    invoke-virtual/range {v7 .. v12}, Lׅ/hq1;->J(Landroid/content/SharedPreferences;Landroid/preference/PreferenceGroup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/preference/SwitchPreference;

    .line 588
    .line 589
    .line 590
    move-result-object v10

    .line 591
    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 592
    .line 593
    .line 594
    move-result v11

    .line 595
    if-eqz v11, :cond_16

    .line 596
    .line 597
    iput-object v10, v7, Lׅ/yq1;->о:Landroid/preference/Preference;

    .line 598
    .line 599
    :cond_16
    invoke-virtual {v13, v12}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 600
    .line 601
    .line 602
    goto :goto_4

    .line 603
    :cond_17
    move-object v7, p0

    .line 604
    invoke-virtual {v13}, Ljava/util/HashSet;->isEmpty()Z

    .line 605
    .line 606
    .line 607
    move-result v0

    .line 608
    if-nez v0, :cond_19

    .line 609
    .line 610
    invoke-interface {v8}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    invoke-virtual {v13}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 615
    .line 616
    .line 617
    move-result-object v1

    .line 618
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 619
    .line 620
    .line 621
    move-result v3

    .line 622
    if-eqz v3, :cond_18

    .line 623
    .line 624
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 625
    .line 626
    .line 627
    move-result-object v3

    .line 628
    check-cast v3, Ljava/lang/String;

    .line 629
    .line 630
    invoke-interface {v0, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 631
    .line 632
    .line 633
    goto :goto_5

    .line 634
    :cond_18
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 635
    .line 636
    .line 637
    :cond_19
    invoke-virtual {v9}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 638
    .line 639
    .line 640
    move-result v0

    .line 641
    if-nez v0, :cond_1a

    .line 642
    .line 643
    new-instance v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 644
    .line 645
    const/4 v1, 0x0

    .line 646
    invoke-direct {v0, v2, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 647
    .line 648
    .line 649
    const v1, 0x7f080643

    .line 650
    .line 651
    .line 652
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setSummary(I)V

    .line 653
    .line 654
    .line 655
    invoke-virtual {v9, v0}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 656
    .line 657
    .line 658
    :cond_1a
    const-string v0, "milk_hide_unliked"

    .line 659
    .line 660
    iget-object v1, v7, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 661
    .line 662
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    new-instance v1, Lׅ/ps1;

    .line 667
    .line 668
    invoke-direct {v1, p0, v6}, Lׅ/ps1;-><init>(Lׅ/hq1;I)V

    .line 669
    .line 670
    .line 671
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 672
    .line 673
    .line 674
    :goto_6
    return-void

    .line 675
    :pswitch_0
    move-object v7, p0

    .line 676
    invoke-virtual {p0, v1}, Lׅ/hq1;->M(Z)V

    .line 677
    .line 678
    .line 679
    return-void

    .line 680
    nop

    .line 681
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public С(Landroid/view/MenuItem;)Z
    .locals 4

    .line 1
    iget v0, p0, Lׅ/hq1;->l:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lׅ/yq1;->С(Landroid/view/MenuItem;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/hq1;->q:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const v1, 0x7f0d0724

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    if-ne p1, v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v2}, Lׅ/hq1;->M(Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const v1, 0x7f0d0378

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 33
    .line 34
    if-ne p1, v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string v0, "clipboard"

    .line 41
    .line 42
    invoke-virtual {v3, v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "null cannot be cast to non-null type android.content.ClipboardManager"

    .line 47
    .line 48
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast v0, Landroid/content/ClipboardManager;

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const v1, 0x7f0d0377

    .line 58
    .line 59
    .line 60
    if-ne p1, v1, :cond_2

    .line 61
    .line 62
    iget-object p1, p0, Lׅ/hq1;->n:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p1, Landroid/content/Intent;

    .line 65
    .line 66
    iget-object v1, p0, Lׅ/hq1;->m:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v1, Landroid/widget/ShareActionProvider;

    .line 69
    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const v1, 0x7f080664

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string v3, "android.intent.extra.SUBJECT"

    .line 86
    .line 87
    invoke-virtual {p1, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 88
    .line 89
    .line 90
    const-string v1, "android.intent.extra.TEXT"

    .line 91
    .line 92
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lׅ/hq1;->m:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v0, Landroid/widget/ShareActionProvider;

    .line 98
    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    invoke-virtual {v0, p1}, Landroid/widget/ShareActionProvider;->setShareIntent(Landroid/content/Intent;)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_2
    const/4 v2, 0x0

    .line 106
    :cond_3
    :goto_0
    return v2

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
