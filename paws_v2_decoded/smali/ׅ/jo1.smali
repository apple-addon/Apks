.class public final Lׅ/jo1;
.super Lׅ/yq1;
.source "_"


# instance fields
.field public final l:Lׅ/ho1;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V
    .locals 1

    .line 1
    const v0, 0x7f160026

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 5
    .line 6
    .line 7
    new-instance p1, Lׅ/ho1;

    .line 8
    .line 9
    const/4 p2, 0x4

    .line 10
    invoke-direct {p1, p0, p2}, Lׅ/ho1;-><init>(Lׅ/jo1;I)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lׅ/jo1;->l:Lׅ/ho1;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final w()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    const-string v1, "download_album_art"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lׅ/ho1;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, Lׅ/ho1;-><init>(Lׅ/jo1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 19
    .line 20
    const-string v1, "download_artist_art"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lׅ/ho1;

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    invoke-direct {v1, p0, v2}, Lׅ/ho1;-><init>(Lׅ/jo1;I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "clear_aa_cache"

    .line 36
    .line 37
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lׅ/si1;

    .line 44
    .line 45
    const/16 v2, 0x19

    .line 46
    .line 47
    invoke-direct {v1, v2, p0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 54
    .line 55
    const-string v1, "prefer_downloaded_aa"

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, Lׅ/ho1;

    .line 62
    .line 63
    const/4 v2, 0x2

    .line 64
    invoke-direct {v1, p0, v2}, Lׅ/ho1;-><init>(Lׅ/jo1;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 71
    .line 72
    const-string v1, "aa_download_hd"

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Lׅ/io1;

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-direct {v1, p0, v2}, Lׅ/io1;-><init>(Lׅ/jo1;I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 88
    .line 89
    const-string v1, "aa_8888"

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const/4 v1, 0x0

    .line 96
    const/16 v2, 0x80

    .line 97
    .line 98
    if-eqz v0, :cond_1

    .line 99
    .line 100
    sget v3, Lׅ/p31;->о:I

    .line 101
    .line 102
    if-ge v3, v2, :cond_0

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_0
    new-instance v3, Lׅ/nq1;

    .line 109
    .line 110
    const/4 v4, 0x1

    .line 111
    invoke-direct {v3, p0, v4}, Lׅ/nq1;-><init>(Lׅ/yq1;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 115
    .line 116
    .line 117
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 118
    .line 119
    const-string v3, "aa_higher_res"

    .line 120
    .line 121
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-eqz v0, :cond_3

    .line 126
    .line 127
    sget v3, Lׅ/p31;->о:I

    .line 128
    .line 129
    if-ge v3, v2, :cond_2

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_2
    new-instance v1, Lׅ/nq1;

    .line 136
    .line 137
    const/4 v2, 0x1

    .line 138
    invoke-direct {v1, p0, v2}, Lׅ/nq1;-><init>(Lׅ/yq1;I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 142
    .line 143
    .line 144
    :cond_3
    :goto_1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 145
    .line 146
    const-string v1, "aa_force_default"

    .line 147
    .line 148
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    iget-object v1, p0, Lׅ/jo1;->l:Lׅ/ho1;

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 155
    .line 156
    .line 157
    new-instance v0, Lׅ/ho1;

    .line 158
    .line 159
    const/4 v2, 0x3

    .line 160
    invoke-direct {v0, p0, v2}, Lׅ/ho1;-><init>(Lׅ/jo1;I)V

    .line 161
    .line 162
    .line 163
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 164
    .line 165
    const-string v3, "aa_hi_res_for_apis"

    .line 166
    .line 167
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 172
    .line 173
    .line 174
    const-string v0, "aa_per_stream_track"

    .line 175
    .line 176
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 177
    .line 178
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    if-eqz v0, :cond_4

    .line 183
    .line 184
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 185
    .line 186
    .line 187
    :cond_4
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 188
    .line 189
    const-string v1, "restore_defaults"

    .line 190
    .line 191
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    new-instance v1, Lׅ/io1;

    .line 196
    .line 197
    const/4 v2, 0x1

    .line 198
    invoke-direct {v1, p0, v2}, Lׅ/io1;-><init>(Lׅ/jo1;I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 202
    .line 203
    .line 204
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 205
    .line 206
    const-string v1, "aa_aspect"

    .line 207
    .line 208
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    iget-object v1, p0, Lׅ/yq1;->j:Lׅ/nq1;

    .line 213
    .line 214
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 215
    .line 216
    .line 217
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 218
    .line 219
    const-string v1, "reset_negative_aa_status"

    .line 220
    .line 221
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    new-instance v1, Lׅ/io1;

    .line 226
    .line 227
    const/4 v2, 0x2

    .line 228
    invoke-direct {v1, p0, v2}, Lׅ/io1;-><init>(Lׅ/jo1;I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 232
    .line 233
    .line 234
    return-void
.end method
