.class public final Lׅ/pq1;
.super Lׅ/js1;
.source "_"


# virtual methods
.method public final t()V
    .locals 3

    .line 1
    const-string v0, "eq_labels"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lׅ/js1;->g:Lׅ/as1;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "tone_labels"

    .line 15
    .line 16
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 26
    .line 27
    const-string v1, "dsp_border_gain"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lׅ/js1;->d:Lׅ/as1;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 39
    .line 40
    const-string v1, "reset_eq_presets"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Lׅ/oq1;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    invoke-direct {v1, p0, v2}, Lׅ/oq1;-><init>(Lׅ/pq1;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 53
    .line 54
    .line 55
    const-string v0, "_autosave"

    .line 56
    .line 57
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 58
    .line 59
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;

    .line 64
    .line 65
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 66
    .line 67
    const v2, 0x7f0d0035

    .line 68
    .line 69
    .line 70
    invoke-static {v1, v2}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const v2, 0x7f0d0431

    .line 75
    .line 76
    .line 77
    invoke-interface {v1, v2}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-virtual {v0, v1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 82
    .line 83
    .line 84
    new-instance v1, Lׅ/ei;

    .line 85
    .line 86
    const/4 v2, 0x2

    .line 87
    invoke-direct {v1, v2, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 91
    .line 92
    .line 93
    const-string v0, "_presets_to_peq"

    .line 94
    .line 95
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 96
    .line 97
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 102
    .line 103
    const/16 v2, 0x1c

    .line 104
    .line 105
    if-lt v1, v2, :cond_0

    .line 106
    .line 107
    new-instance v1, Lׅ/oq1;

    .line 108
    .line 109
    const/4 v2, 0x1

    .line 110
    invoke-direct {v1, p0, v2}, Lׅ/oq1;-><init>(Lׅ/pq1;I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_0
    const/4 v1, 0x0

    .line 118
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 119
    .line 120
    .line 121
    const-string v1, "Android 9+"

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 124
    .line 125
    .line 126
    :goto_0
    const-string v0, "_clear_autoeq_known_devices"

    .line 127
    .line 128
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 129
    .line 130
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    new-instance v1, Lׅ/oq1;

    .line 135
    .line 136
    const/4 v2, 0x2

    .line 137
    invoke-direct {v1, p0, v2}, Lׅ/oq1;-><init>(Lׅ/pq1;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 141
    .line 142
    .line 143
    const-string v0, "_import_autoeq"

    .line 144
    .line 145
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 146
    .line 147
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    new-instance v1, Lׅ/oq1;

    .line 152
    .line 153
    const/4 v2, 0x3

    .line 154
    invoke-direct {v1, p0, v2}, Lׅ/oq1;-><init>(Lׅ/pq1;I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 158
    .line 159
    .line 160
    const-string v0, "restore_defaults"

    .line 161
    .line 162
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 163
    .line 164
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    new-instance v1, Lׅ/oq1;

    .line 169
    .line 170
    const/4 v2, 0x4

    .line 171
    invoke-direct {v1, p0, v2}, Lׅ/oq1;-><init>(Lׅ/pq1;I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 175
    .line 176
    .line 177
    return-void
.end method
