.class public Lcom/maxmpz/audioplayer/preference/BuiltinSkinsPreferenceCategory;
.super Lcom/maxmpz/audioplayer/preference/BaseSkinsPreferenceCategory;
.source "_"


# static fields
.field public static final synthetic B:I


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
    invoke-virtual {v1, v0, p1}, Lׅ/ka1;->О(ILjava/util/ArrayList;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final А(Landroid/os/Bundle;)I
    .locals 5

    .line 1
    const-string v0, "theme_pak"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    const-string v0, "theme_id"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->d(Landroid/os/Bundle;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const-string v4, "style"

    .line 42
    .line 43
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Х()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v3, v0, v4, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    nop

    .line 59
    :cond_0
    :goto_0
    if-eqz v1, :cond_2

    .line 60
    .line 61
    const-string v0, ""

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    const-string v0, "hash"

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-nez p1, :cond_1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    sget-object p1, Lׅ/q20;->Р:Lׅ/ci0;

    .line 76
    .line 77
    iget p1, p1, Lׅ/zf0;->А:I

    .line 78
    .line 79
    if-eq v1, p1, :cond_2

    .line 80
    .line 81
    :goto_1
    return v1

    .line 82
    :cond_2
    const/4 p1, 0x0

    .line 83
    return p1
.end method

.method public final В(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Z)Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;
    .locals 0

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    new-instance p2, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;

    .line 4
    .line 5
    invoke-direct {p2, p1}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance p2, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;

    .line 10
    .line 11
    invoke-direct {p2, p1}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-virtual {p2, p1}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;->setIndentPrefs(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, p1}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;->setShowOptions(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;->setShowOwnDividers(Z)V

    .line 22
    .line 23
    .line 24
    :goto_0
    new-instance p1, Lׅ/ei;

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-direct {p1, p3, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, p1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 31
    .line 32
    .line 33
    return-object p2
.end method
