.class public Lcom/auris/audioplayer/preference/SkinRadioPreference;
.super Lcom/auris/audioplayer/preference/RadioPreference;
.source "_"


# instance fields
.field public a:Z

.field public b:Z

.field public c:Lcom/auris/audioplayer/plugin/SkinInfo;

.field public d:Z

.field public e:Lׅ/l81;

.field public с:Landroid/preference/PreferenceGroup;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/auris/audioplayer/preference/RadioPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public A(Lcom/auris/audioplayer/plugin/SkinInfo;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->о:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->с:Ljava/lang/String;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->с:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, " | "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object p1, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->о:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public callChangeListener(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->c:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    :goto_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    check-cast p1, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/4 v1, 0x1

    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    iget-object p1, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 24
    .line 25
    iget v0, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const-string v3, "__ThemeManager"

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lׅ/wv1;

    .line 44
    .line 45
    invoke-virtual {v2, v0, p1}, Lׅ/wv1;->O(ILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return v1
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/fw1;->В(Lׅ/sw;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public getSkinInfo()Lcom/auris/audioplayer/plugin/SkinInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->c:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 2
    .line 3
    return-object v0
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

.method public final onAttachedToActivity()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->onAttachedToActivity()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->e:Lׅ/l81;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v1, v0, Lׅ/k81;

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    check-cast v0, Lׅ/k81;

    .line 23
    .line 24
    invoke-interface {v0}, Lׅ/k81;->getPrefHost()Lׅ/l81;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    iput-object v0, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->e:Lׅ/l81;

    .line 29
    .line 30
    :cond_1
    if-eqz v0, :cond_2

    .line 31
    .line 32
    check-cast v0, Lׅ/js1;

    .line 33
    .line 34
    iget-object v0, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/RadioPreference;->setGroupForUnsettingOtherRadios(Landroid/preference/PreferenceGroup;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final onAttachedToHierarchy(Landroid/preference/PreferenceManager;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/preference/PrefBase;->onAttachedToHierarchy(Landroid/preference/PreferenceManager;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->c:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->с:Landroid/preference/PreferenceGroup;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    iget-boolean v1, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->b:Z

    .line 15
    .line 16
    if-eqz v1, :cond_5

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    instance-of v2, v1, Lׅ/k81;

    .line 27
    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    check-cast v1, Lׅ/k81;

    .line 33
    .line 34
    invoke-interface {v1}, Lׅ/k81;->getPrefHost()Lׅ/l81;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :goto_0
    iput-object v1, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->e:Lׅ/l81;

    .line 39
    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    check-cast v1, Lׅ/js1;

    .line 44
    .line 45
    iget-object v2, v1, Lׅ/js1;->K:Lׅ/is1;

    .line 46
    .line 47
    invoke-interface {v2}, Lׅ/is1;->getArguments()Landroid/os/Bundle;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_4

    .line 52
    .line 53
    const-string v1, "theme_page_path"

    .line 54
    .line 55
    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    new-instance v2, Lׅ/ft0;

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-direct {v2, v3, p1}, Lׅ/ft0;-><init>(Landroid/content/Context;Lcom/auris/audioplayer/plugin/SkinInfo;)V

    .line 66
    .line 67
    .line 68
    iget-boolean p1, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->a:Z

    .line 69
    .line 70
    iget-boolean v3, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->d:Z

    .line 71
    .line 72
    invoke-virtual {v2, v0, p1, v3, v1}, Lׅ/ft0;->Н(Landroid/preference/PreferenceGroup;ZZLjava/lang/String;)Lcom/auris/audioplayer/plugin/SkinPageOptions;

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    .line 77
    .line 78
    invoke-direct {p1, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :cond_5
    :goto_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0d02e9

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->c:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/auris/audioplayer/plugin/SkinInfo;->X()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 25
    .line 26
    iget p1, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 27
    .line 28
    invoke-static {p1, v0, v1}, Lׅ/lp1;->с(ILandroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object p1, p0, Lcom/auris/audioplayer/preference/PrefBase;->A:Lׅ/ft0;

    .line 33
    .line 34
    invoke-virtual {p1}, Lׅ/ft0;->m()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/preference/RadioPreference;->onClick(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onParentChanged(Landroid/preference/Preference;Z)V
    .locals 1

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Landroid/preference/PreferenceGroup;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->с:Landroid/preference/PreferenceGroup;

    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/auris/audioplayer/preference/PrefBase;->onParentChanged(Landroid/preference/Preference;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setIndentPrefs(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->a:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowOptions(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->b:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowOwnDividers(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->d:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSkinInfo(Lcom/auris/audioplayer/plugin/SkinInfo;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auris/audioplayer/preference/SkinRadioPreference;->c:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auris/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->c:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/RadioPreference;->setDescription(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-boolean v0, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->Р:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/SkinRadioPreference;->A(Lcom/auris/audioplayer/plugin/SkinInfo;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const v0, 0x7f0800ca

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setSummary(I)V

    .line 29
    .line 30
    .line 31
    :goto_0
    const/4 v0, 0x1

    .line 32
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->a:Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/4 p1, 0x0

    .line 45
    :goto_1
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
