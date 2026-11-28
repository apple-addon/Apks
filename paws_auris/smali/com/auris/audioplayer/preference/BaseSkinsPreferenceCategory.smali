.class public abstract Lcom/auris/audioplayer/preference/BaseSkinsPreferenceCategory;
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
    invoke-static {v1}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v1, Lׅ/k81;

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
    check-cast v1, Lׅ/k81;

    .line 21
    .line 22
    invoke-interface {v1}, Lׅ/k81;->getPrefHost()Lׅ/l81;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_0
    if-nez v1, :cond_1

    .line 27
    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :cond_1
    check-cast v1, Lׅ/js1;

    .line 31
    .line 32
    iget-object v2, v1, Lׅ/js1;->K:Lׅ/is1;

    .line 33
    .line 34
    invoke-interface {v2}, Lׅ/is1;->getArguments()Landroid/os/Bundle;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    if-eqz v2, :cond_7

    .line 39
    .line 40
    const-string v4, "theme_pak"

    .line 41
    .line 42
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {p0, v2}, Lcom/auris/audioplayer/preference/BaseSkinsPreferenceCategory;->А(Landroid/os/Bundle;)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    sget-object v5, Lׅ/c40;->H:Lׅ/ti0;

    .line 51
    .line 52
    iget v5, v5, Lׅ/qg0;->А:I

    .line 53
    .line 54
    sget-object v6, Lׅ/c40;->Н:Lׅ/wi0;

    .line 55
    .line 56
    iget-object v6, v6, Lׅ/fy1;->А:Ljava/lang/String;

    .line 57
    .line 58
    new-instance v7, Ljava/util/ArrayList;

    .line 59
    .line 60
    const/16 v8, 0x14

    .line 61
    .line 62
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v7}, Lcom/auris/audioplayer/preference/BaseSkinsPreferenceCategory;->B(Ljava/util/ArrayList;)V

    .line 66
    .line 67
    .line 68
    const/4 v8, 0x0

    .line 69
    const/4 v9, 0x0

    .line 70
    :goto_1
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    if-ge v9, v10, :cond_5

    .line 75
    .line 76
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    check-cast v10, Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 81
    .line 82
    iget v11, v10, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 83
    .line 84
    const/4 v12, 0x1

    .line 85
    if-ne v5, v11, :cond_2

    .line 86
    .line 87
    iget-object v11, v10, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {v6, v11}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 90
    .line 91
    .line 92
    move-result v11

    .line 93
    if-eqz v11, :cond_2

    .line 94
    .line 95
    const/4 v11, 0x1

    .line 96
    goto :goto_2

    .line 97
    :cond_2
    const/4 v11, 0x0

    .line 98
    :goto_2
    invoke-virtual {p0, v0, v10, v11}, Lcom/auris/audioplayer/preference/BaseSkinsPreferenceCategory;->В(Landroid/content/Context;Lcom/auris/audioplayer/plugin/SkinInfo;Z)Lcom/auris/audioplayer/preference/SkinRadioPreference;

    .line 99
    .line 100
    .line 101
    move-result-object v13

    .line 102
    invoke-virtual {v13, v8}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v13, v11}, Lcom/auris/audioplayer/preference/FixedTwoStatePreference;->setChecked(Z)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v13, v10}, Lcom/auris/audioplayer/preference/SkinRadioPreference;->setSkinInfo(Lcom/auris/audioplayer/plugin/SkinInfo;)V

    .line 109
    .line 110
    .line 111
    if-eqz v9, :cond_3

    .line 112
    .line 113
    invoke-virtual {v13, v12}, Lcom/auris/audioplayer/preference/RadioPreference;->setShowOwnDivider(Z)V

    .line 114
    .line 115
    .line 116
    :cond_3
    invoke-virtual {p0, v13}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 117
    .line 118
    .line 119
    if-eqz v2, :cond_4

    .line 120
    .line 121
    iget v11, v10, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 122
    .line 123
    if-ne v11, v2, :cond_4

    .line 124
    .line 125
    iget-object v10, v10, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v10, v4}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 128
    .line 129
    .line 130
    move-result v10

    .line 131
    if-eqz v10, :cond_4

    .line 132
    .line 133
    move-object v3, v13

    .line 134
    :cond_4
    add-int/lit8 v9, v9, 0x1

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_5
    if-eqz v3, :cond_6

    .line 138
    .line 139
    iput-object v3, v1, Lׅ/js1;->о:Landroid/preference/Preference;

    .line 140
    .line 141
    :cond_6
    :goto_3
    return-void

    .line 142
    :cond_7
    new-instance v0, Ljava/lang/AssertionError;

    .line 143
    .line 144
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    throw v0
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
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/BaseSkinsPreferenceCategory;->A()V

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
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auris/utils/AUtils;->d(Landroid/os/Bundle;)I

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

.method public abstract В(Landroid/content/Context;Lcom/auris/audioplayer/plugin/SkinInfo;Z)Lcom/auris/audioplayer/preference/SkinRadioPreference;
.end method
