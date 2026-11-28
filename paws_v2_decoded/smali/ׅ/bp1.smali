.class public final Lׅ/bp1;
.super Lׅ/yq1;
.source "_"


# virtual methods
.method public final w()V
    .locals 5

    .line 1
    const-string v0, "eq_labels"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lׅ/yq1;->i:Lׅ/nq1;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "tone_labels"

    .line 15
    .line 16
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v1, p0, Lׅ/yq1;->f:Lׅ/nq1;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    new-instance v1, Lׅ/ap1;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    invoke-direct {v1, p0, v2}, Lׅ/ap1;-><init>(Lׅ/bp1;I)V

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
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 58
    .line 59
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 64
    .line 65
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 66
    .line 67
    const v3, 0x7f0d0035

    .line 68
    .line 69
    .line 70
    invoke-static {v1, v3}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const v3, 0x7f0d0431

    .line 75
    .line 76
    .line 77
    invoke-interface {v1, v3}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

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
    const/4 v3, 0x2

    .line 87
    invoke-direct {v1, v3, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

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
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    const/16 v4, 0x1c

    .line 104
    .line 105
    if-lt v1, v4, :cond_0

    .line 106
    .line 107
    new-instance v1, Lׅ/ap1;

    .line 108
    .line 109
    const/4 v2, 0x1

    .line 110
    invoke-direct {v1, p0, v2}, Lׅ/ap1;-><init>(Lׅ/bp1;I)V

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
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 118
    .line 119
    .line 120
    const-string v1, "Android 9+"

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    :goto_0
    const-string v0, "_clear_autoeq_known_devices"

    .line 126
    .line 127
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 128
    .line 129
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    new-instance v1, Lׅ/ap1;

    .line 134
    .line 135
    invoke-direct {v1, p0, v3}, Lׅ/ap1;-><init>(Lׅ/bp1;I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 139
    .line 140
    .line 141
    const-string v0, "_import_autoeq"

    .line 142
    .line 143
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 144
    .line 145
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    new-instance v1, Lׅ/ap1;

    .line 150
    .line 151
    const/4 v2, 0x3

    .line 152
    invoke-direct {v1, p0, v2}, Lׅ/ap1;-><init>(Lׅ/bp1;I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 156
    .line 157
    .line 158
    const-string v0, "restore_defaults"

    .line 159
    .line 160
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 161
    .line 162
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    new-instance v1, Lׅ/ap1;

    .line 167
    .line 168
    const/4 v2, 0x4

    .line 169
    invoke-direct {v1, p0, v2}, Lׅ/ap1;-><init>(Lׅ/bp1;I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 173
    .line 174
    .line 175
    return-void
.end method
