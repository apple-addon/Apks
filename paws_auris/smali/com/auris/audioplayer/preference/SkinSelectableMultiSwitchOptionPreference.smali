.class public Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;
.super Lcom/auris/audioplayer/preference/TagListPreference;
.source "_"

# interfaces
.implements Lׅ/rv1;


# instance fields
.field public final f:Lׅ/qv1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/auris/audioplayer/preference/TagListPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    .line 4
    .line 5
    new-instance p1, Lׅ/qv1;

    .line 6
    .line 7
    invoke-direct {p1, p0}, Lׅ/qv1;-><init>(Landroid/preference/Preference;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/qv1;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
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

.method public final getPersistedInt(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/qv1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/qv1;->B(I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/qv1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/qv1;->А()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->onAttachedToActivity()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onBindView(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/qv1;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lׅ/qv1;->A(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/qv1;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    instance-of v1, p1, Lcom/auris/widget/base/FastLayout;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    move-object v1, p1

    .line 15
    check-cast v1, Lcom/auris/widget/base/FastLayout;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    add-int/lit8 v2, v2, -0x1

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    instance-of v2, v1, Lׅ/r40;

    .line 34
    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    check-cast v1, Lׅ/r40;

    .line 38
    .line 39
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 40
    .line 41
    iput v1, v0, Lׅ/qv1;->Р:I

    .line 42
    .line 43
    :cond_0
    return-object p1
.end method

.method public final persistInt(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/qv1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/qv1;->A:Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, v1, Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    :goto_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auris/audioplayer/plugin/SkinOption;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lׅ/qv1;->В(Lcom/auris/audioplayer/plugin/SkinOption;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    return p1
.end method

.method public setIndent(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/qv1;

    .line 2
    .line 3
    iput-boolean p1, v0, Lׅ/qv1;->y:Z

    .line 4
    .line 5
    return-void
.end method

.method public setShowOwnDivider(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/qv1;

    .line 2
    .line 3
    iput-boolean p1, v0, Lׅ/qv1;->K:Z

    .line 4
    .line 5
    return-void
.end method

.method public setSkinOptions(Lׅ/o30;Lcom/auris/audioplayer/plugin/SkinInfo;Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;I)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/qv1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/qv1;->setSkinOptions(Lׅ/o30;Lcom/auris/audioplayer/plugin/SkinInfo;Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;I)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p3, Lcom/auris/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, v0, Lׅ/qv1;->A:Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    new-array v0, p3, [Ljava/lang/CharSequence;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    new-array v2, v2, [Ljava/lang/CharSequence;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, -0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    move-object v5, v3

    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v7, -0x1

    .line 37
    :goto_0
    if-ge v6, p3, :cond_3

    .line 38
    .line 39
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    check-cast v8, Lcom/auris/audioplayer/plugin/SkinOption;

    .line 44
    .line 45
    iget-object v9, v8, Lcom/auris/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 46
    .line 47
    aput-object v9, v2, v6

    .line 48
    .line 49
    invoke-virtual {v8, v1}, Lcom/auris/audioplayer/plugin/SkinOption;->В(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    aput-object v9, v0, v6

    .line 54
    .line 55
    if-ne v7, v4, :cond_0

    .line 56
    .line 57
    invoke-virtual {v8, p4}, Lcom/auris/audioplayer/plugin/SkinOption;->A(I)Z

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    if-eqz v9, :cond_0

    .line 62
    .line 63
    move v7, v6

    .line 64
    :cond_0
    iget-object v9, v8, Lcom/auris/audioplayer/plugin/SkinOption;->y:Lׅ/sr0;

    .line 65
    .line 66
    if-eqz v9, :cond_2

    .line 67
    .line 68
    if-nez v3, :cond_1

    .line 69
    .line 70
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    new-array v3, v3, [Landroid/graphics/drawable/Drawable;

    .line 75
    .line 76
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    new-array v5, v5, [I

    .line 81
    .line 82
    :cond_1
    iget-object v9, v8, Lcom/auris/audioplayer/plugin/SkinOption;->y:Lׅ/sr0;

    .line 83
    .line 84
    iget-object v10, v8, Lcom/auris/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v9, v10, p2}, Lׅ/sr0;->В(Ljava/lang/String;Lcom/auris/audioplayer/plugin/SkinInfo;)Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    aput-object v9, v3, v6

    .line 91
    .line 92
    iget v8, v8, Lcom/auris/audioplayer/plugin/SkinOption;->у:I

    .line 93
    .line 94
    aput v8, v5, v6

    .line 95
    .line 96
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_3
    invoke-virtual {p0, v7}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValueRaw(I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v2}, Lcom/auris/audioplayer/preference/TagListPreference;->setSummaries([Ljava/lang/CharSequence;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v3, v5}, Lcom/auris/audioplayer/preference/TagListPreference;->setIcons([Landroid/graphics/drawable/Drawable;[I)V

    .line 109
    .line 110
    .line 111
    return-void
.end method
