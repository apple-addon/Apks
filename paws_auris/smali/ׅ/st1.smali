.class public final Lׅ/st1;
.super Lׅ/js1;
.source "_"


# virtual methods
.method public final t()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/js1;->K:Lׅ/is1;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/is1;->getPreferenceScreen()Landroid/preference/PreferenceScreen;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 8
    .line 9
    const-string v1, "send_log"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance v1, Lׅ/rt1;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, p0, v2}, Lׅ/rt1;-><init>(Lׅ/st1;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 27
    .line 28
    const-string v1, "faq"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    new-instance v1, Lׅ/rt1;

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-direct {v1, p0, v2}, Lׅ/rt1;-><init>(Lׅ/st1;I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 46
    .line 47
    const-string v1, "purchase_faq"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    new-instance v1, Lׅ/rt1;

    .line 56
    .line 57
    const/4 v2, 0x2

    .line 58
    invoke-direct {v1, p0, v2}, Lׅ/rt1;-><init>(Lׅ/st1;I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 65
    .line 66
    const-string v1, "auraudio_forum"

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    new-instance v1, Lׅ/rt1;

    .line 75
    .line 76
    const/4 v2, 0x3

    .line 77
    invoke-direct {v1, p0, v2}, Lׅ/rt1;-><init>(Lׅ/st1;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    return-void
.end method
