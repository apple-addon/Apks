.class public abstract Lcom/maxmpz/audioplayer/preference/BaseSkinsPreferenceCategory;
.super Landroid/preference/PreferenceCategory;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/preference/PreferenceCategory;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A()V
    .locals 14

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v1, Lׅ/f71;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    move-object v1, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    check-cast v1, Lׅ/f71;

    .line 21
    .line 22
    invoke-interface {v1}, Lׅ/f71;->getPrefHost()Lׅ/g71;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_0
    if-nez v1, :cond_1

    .line 27
    .line 28
    goto :goto_3

    .line 29
    :cond_1
    check-cast v1, Lׅ/yq1;

    .line 30
    .line 31
    invoke-virtual {v1}, Lׅ/yq1;->H()Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const-string v4, "theme_pak"

    .line 36
    .line 37
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/preference/BaseSkinsPreferenceCategory;->А(Landroid/os/Bundle;)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    sget-object v5, Lׅ/q20;->Р:Lׅ/ci0;

    .line 46
    .line 47
    iget v5, v5, Lׅ/zf0;->А:I

    .line 48
    .line 49
    sget-object v6, Lׅ/q20;->H:Lׅ/fi0;

    .line 50
    .line 51
    iget-object v6, v6, Lׅ/zx1;->А:Ljava/lang/String;

    .line 52
    .line 53
    new-instance v7, Ljava/util/ArrayList;

    .line 54
    .line 55
    const/16 v8, 0x14

    .line 56
    .line 57
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v7}, Lcom/maxmpz/audioplayer/preference/BaseSkinsPreferenceCategory;->B(Ljava/util/ArrayList;)V

    .line 61
    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    const/4 v9, 0x0

    .line 65
    :goto_1
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v10

    .line 69
    if-ge v9, v10, :cond_5

    .line 70
    .line 71
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    check-cast v10, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 76
    .line 77
    iget v11, v10, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 78
    .line 79
    const/4 v12, 0x1

    .line 80
    if-ne v5, v11, :cond_2

    .line 81
    .line 82
    iget-object v11, v10, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v6, v11}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v11

    .line 88
    if-eqz v11, :cond_2

    .line 89
    .line 90
    const/4 v11, 0x1

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    const/4 v11, 0x0

    .line 93
    :goto_2
    invoke-virtual {p0, v0, v10, v11}, Lcom/maxmpz/audioplayer/preference/BaseSkinsPreferenceCategory;->В(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Z)Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;

    .line 94
    .line 95
    .line 96
    move-result-object v13

    .line 97
    invoke-virtual {v13, v8}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v13, v11}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->setChecked(Z)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v13, v10}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;->setSkinInfo(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V

    .line 104
    .line 105
    .line 106
    if-eqz v9, :cond_3

    .line 107
    .line 108
    invoke-virtual {v13, v12}, Lcom/maxmpz/audioplayer/preference/RadioPreference;->setShowOwnDivider(Z)V

    .line 109
    .line 110
    .line 111
    :cond_3
    invoke-virtual {p0, v13}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 112
    .line 113
    .line 114
    if-eqz v2, :cond_4

    .line 115
    .line 116
    iget v11, v10, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 117
    .line 118
    if-ne v11, v2, :cond_4

    .line 119
    .line 120
    iget-object v10, v10, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v10, v4}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 123
    .line 124
    .line 125
    move-result v10

    .line 126
    if-eqz v10, :cond_4

    .line 127
    .line 128
    move-object v3, v13

    .line 129
    :cond_4
    add-int/lit8 v9, v9, 0x1

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_5
    if-eqz v3, :cond_6

    .line 133
    .line 134
    iput-object v3, v1, Lׅ/yq1;->о:Landroid/preference/Preference;

    .line 135
    .line 136
    :cond_6
    :goto_3
    return-void
.end method

.method public abstract B(Ljava/util/ArrayList;)V
.end method

.method public final onAttachedToHierarchy(Landroid/preference/PreferenceManager;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/preference/PreferenceCategory;->onAttachedToHierarchy(Landroid/preference/PreferenceManager;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/BaseSkinsPreferenceCategory;->A()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public А(Landroid/os/Bundle;)I
    .locals 1

    .line 1
    const-string v0, "hash"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->d(Landroid/os/Bundle;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public abstract В(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Z)Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;
.end method
