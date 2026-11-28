.class public Lcom/maxmpz/audioplayer/preference/ThirdPartySkinsPreferenceCategory;
.super Lcom/maxmpz/audioplayer/preference/BaseSkinsPreferenceCategory;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/audioplayer/preference/BaseSkinsPreferenceCategory;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/BaseSkinsPreferenceCategory;->A()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v0, v1, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 18
    .line 19
    .line 20
    const v1, 0x7f080642

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setSummary(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final B(Ljava/util/ArrayList;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/ka1;

    .line 6
    .line 7
    const/4 v2, 0x6

    .line 8
    invoke-direct {v1, v0, v2}, Lׅ/ka1;-><init>(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {v1, v0, p1}, Lׅ/ka1;->p(ILjava/util/ArrayList;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final В(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Z)Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;
    .locals 3

    .line 1
    new-instance p3, Lcom/maxmpz/audioplayer/preference/SkinGearRadioPreference;

    .line 2
    .line 3
    invoke-direct {p3, p1}, Lcom/maxmpz/audioplayer/preference/SkinGearRadioPreference;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "target"

    .line 11
    .line 12
    const-string v1, "ui_theme_opts"

    .line 13
    .line 14
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 18
    .line 19
    const-string v2, "theme_pak"

    .line 20
    .line 21
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget p2, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 25
    .line 26
    const-string v0, "theme_id"

    .line 27
    .line 28
    invoke-virtual {p1, v0, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p3, v1}, Lcom/maxmpz/audioplayer/preference/PrefBase;->setTarget(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-object p3
.end method
