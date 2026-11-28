.class public final Lcom/maxmpz/audioplayer/preference/SkinExportSettingsPreference;
.super Lcom/maxmpz/audioplayer/preference/SkinActionPreference;
.source "_"

# interfaces
.implements Lׅ/m2;


# instance fields
.field public x:Lׅ/ev1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f080706

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 8
    .line 9
    .line 10
    const v0, 0x7f0106ec

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setIcon(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method


# virtual methods
.method public onActivityDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinExportSettingsPreference;->x:Lׅ/ev1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/pv1;->В()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinExportSettingsPreference;->x:Lׅ/ev1;

    .line 10
    .line 11
    return-void
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onClick()V
    .locals 12

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->getSkinInfo()Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v2}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    instance-of v3, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    check-cast v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v2, v4

    .line 24
    :goto_0
    if-eqz v1, :cond_b

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto/16 :goto_7

    .line 29
    .line 30
    :cond_1
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/SkinExportSettingsPreference;->x:Lׅ/ev1;

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    invoke-virtual {v3}, Lׅ/pv1;->В()V

    .line 35
    .line 36
    .line 37
    :cond_2
    new-instance v3, Lׅ/ev1;

    .line 38
    .line 39
    invoke-direct {v3, v2, v1}, Lׅ/ev1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V

    .line 40
    .line 41
    .line 42
    iget-object v5, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 43
    .line 44
    if-nez v5, :cond_3

    .line 45
    .line 46
    goto/16 :goto_6

    .line 47
    .line 48
    :cond_3
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    const/4 v7, 0x0

    .line 53
    :try_start_0
    invoke-virtual {v6, v5, v7}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 54
    .line 55
    .line 56
    move-result-object v5
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    goto :goto_1

    .line 58
    :catch_0
    move-exception v5

    .line 59
    const-string v8, "SkinSettingsJson"

    .line 60
    .line 61
    invoke-static {v8, v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 62
    .line 63
    .line 64
    move-object v5, v4

    .line 65
    :goto_1
    :try_start_1
    iget-object v8, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->b:Landroid/content/pm/ApplicationInfo;

    .line 66
    .line 67
    invoke-virtual {v6, v8}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 71
    goto :goto_2

    .line 72
    :catch_1
    move-exception v6

    .line 73
    const-string v8, "SkinSettingsExporterHelper"

    .line 74
    .line 75
    invoke-static {v8, v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 76
    .line 77
    .line 78
    move-object v6, v4

    .line 79
    :goto_2
    const/4 v8, 0x1

    .line 80
    if-eqz v5, :cond_a

    .line 81
    .line 82
    if-nez v6, :cond_4

    .line 83
    .line 84
    goto/16 :goto_5

    .line 85
    .line 86
    :cond_4
    invoke-static {v5}, Lׅ/jv1;->o(Landroid/content/pm/PackageInfo;)J

    .line 87
    .line 88
    .line 89
    move-result-wide v9

    .line 90
    iput-wide v9, v3, Lׅ/ev1;->K:J

    .line 91
    .line 92
    iget-object v5, v5, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 93
    .line 94
    iput-object v5, v3, Lׅ/ev1;->H:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {v6, v1}, Lׅ/jv1;->C(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    if-eqz v5, :cond_5

    .line 101
    .line 102
    const/16 v4, 0x2f

    .line 103
    .line 104
    invoke-static {v5, v4}, Lkotlin/text/StringsKt;->n(Ljava/lang/String;C)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    :cond_5
    iget-wide v5, v3, Lׅ/ev1;->K:J

    .line 109
    .line 110
    iget-object v9, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 111
    .line 112
    if-nez v9, :cond_6

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_6
    move-object v0, v9

    .line 116
    :goto_3
    new-instance v9, Lkotlin/text/Regex;

    .line 117
    .line 118
    const-string v10, "[^A-Za-z0-9._-]"

    .line 119
    .line 120
    invoke-static {v10}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    invoke-direct {v9, v10}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 125
    .line 126
    .line 127
    const-string v10, "_"

    .line 128
    .line 129
    invoke-virtual {v9, v10, v0}, Lkotlin/text/Regex;->replace(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    new-instance v9, Lkotlin/text/Regex;

    .line 134
    .line 135
    const-string v11, "_+"

    .line 136
    .line 137
    invoke-static {v11}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    invoke-direct {v9, v11}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v9, v10, v0}, Lkotlin/text/Regex;->replace(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    new-array v8, v8, [C

    .line 149
    .line 150
    const/16 v9, 0x5f

    .line 151
    .line 152
    aput-char v9, v8, v7

    .line 153
    .line 154
    invoke-static {v0, v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/String;[C)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    if-nez v7, :cond_7

    .line 163
    .line 164
    iget-object v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 165
    .line 166
    if-nez v0, :cond_7

    .line 167
    .line 168
    const-string v0, "skin"

    .line 169
    .line 170
    :cond_7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    const/16 v0, 0x2d

    .line 176
    .line 177
    if-eqz v4, :cond_9

    .line 178
    .line 179
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    if-nez v7, :cond_8

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_8
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    :cond_9
    :goto_4
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string v0, ".json"

    .line 199
    .line 200
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {v3}, Lׅ/pv1;->В()V

    .line 208
    .line 209
    .line 210
    const v1, 0x7f0d015b

    .line 211
    .line 212
    .line 213
    invoke-static {v2, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    iput-object v1, v3, Lׅ/pv1;->X:Lcom/maxmpz/widget/MsgBus;

    .line 218
    .line 219
    invoke-interface {v1, v3}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 220
    .line 221
    .line 222
    new-instance v1, Lׅ/kp;

    .line 223
    .line 224
    const-string v4, "application/json"

    .line 225
    .line 226
    invoke-direct {v1, v0, v4}, Lׅ/kp;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v2, v1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->askToCreateFile(Landroid/app/Activity;Lׅ/kp;)V

    .line 230
    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_a
    :goto_5
    const v0, 0x7f0803e3

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    iget-object v1, v3, Lׅ/ev1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 241
    .line 242
    const v2, 0x7f080706

    .line 243
    .line 244
    .line 245
    invoke-static {v1, v2, v0, v8}, Lׅ/gv1;->В(Lׅ/m81;ILjava/lang/String;Z)V

    .line 246
    .line 247
    .line 248
    :goto_6
    iput-object v3, p0, Lcom/maxmpz/audioplayer/preference/SkinExportSettingsPreference;->x:Lׅ/ev1;

    .line 249
    .line 250
    :cond_b
    :goto_7
    return-void
.end method
