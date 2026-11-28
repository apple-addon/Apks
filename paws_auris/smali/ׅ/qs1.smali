.class public final Lׅ/qs1;
.super Lׅ/js1;
.source "_"


# virtual methods
.method public final t()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    const-string v1, "resume_on_bt"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lׅ/os1;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, Lׅ/os1;-><init>(Lׅ/qs1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 19
    .line 20
    const-string v1, "enable_headset_controls"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    new-instance v1, Lׅ/os1;

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    invoke-direct {v1, p0, v2}, Lׅ/os1;-><init>(Lׅ/qs1;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    const-string v0, "headset_controls"

    .line 38
    .line 39
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    new-instance v1, Lׅ/os1;

    .line 46
    .line 47
    const/4 v2, 0x2

    .line 48
    invoke-direct {v1, p0, v2}, Lׅ/os1;-><init>(Lׅ/qs1;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 52
    .line 53
    .line 54
    const-string v0, "avrcp_controls"

    .line 55
    .line 56
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lׅ/os1;

    .line 63
    .line 64
    const/4 v2, 0x3

    .line 65
    invoke-direct {v1, p0, v2}, Lׅ/os1;-><init>(Lׅ/qs1;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 69
    .line 70
    .line 71
    const-string v0, "headset_buttons"

    .line 72
    .line 73
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Landroid/preference/PreferenceGroup;

    .line 80
    .line 81
    const-string v1, "long_volume_press"

    .line 82
    .line 83
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 84
    .line 85
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 90
    .line 91
    const/16 v3, 0x1a

    .line 92
    .line 93
    if-ge v2, v3, :cond_1

    .line 94
    .line 95
    if-eqz v1, :cond_1

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 98
    .line 99
    .line 100
    :cond_1
    const-string v1, "no_android_long_press"

    .line 101
    .line 102
    iget-object v3, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 103
    .line 104
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_3

    .line 109
    .line 110
    const/16 v3, 0x21

    .line 111
    .line 112
    if-gt v2, v3, :cond_2

    .line 113
    .line 114
    new-instance v0, Lׅ/os1;

    .line 115
    .line 116
    const/4 v2, 0x4

    .line 117
    invoke-direct {v0, p0, v2}, Lׅ/os1;-><init>(Lׅ/qs1;I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_2
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 125
    .line 126
    .line 127
    :cond_3
    :goto_0
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 128
    .line 129
    const-string v1, "restore_defaults"

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    new-instance v1, Lׅ/bk1;

    .line 136
    .line 137
    const/16 v2, 0xc

    .line 138
    .line 139
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 143
    .line 144
    .line 145
    return-void
.end method
