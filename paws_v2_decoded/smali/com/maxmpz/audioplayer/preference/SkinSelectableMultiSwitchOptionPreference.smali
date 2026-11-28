.class public Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;
.super Lcom/maxmpz/audioplayer/preference/TagListPreference;
.source "_"

# interfaces
.implements Lׅ/bv1;


# instance fields
.field public final f:Lׅ/av1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    .line 4
    .line 5
    new-instance p1, Lׅ/av1;

    .line 6
    .line 7
    invoke-direct {p1, p0}, Lׅ/av1;-><init>(Landroid/preference/Preference;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/av1;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/av1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/av1;->B(I)I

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/av1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/av1;->А()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->onAttachedToActivity()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onBindView(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/av1;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lׅ/av1;->A(Landroid/view/View;)V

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/av1;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    instance-of v1, p1, Lcom/maxmpz/widget/base/FastLayout;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    move-object v1, p1

    .line 15
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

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
    instance-of v2, v1, Lׅ/f30;

    .line 34
    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    check-cast v1, Lׅ/f30;

    .line 38
    .line 39
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 40
    .line 41
    iput v1, v0, Lׅ/av1;->Р:I

    .line 42
    .line 43
    :cond_0
    return-object p1
.end method

.method public final persistInt(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/av1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/av1;->A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, v1, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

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
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lׅ/av1;->В(Lcom/maxmpz/audioplayer/plugin/SkinOption;)V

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/av1;

    .line 2
    .line 3
    iput-boolean p1, v0, Lׅ/av1;->y:Z

    .line 4
    .line 5
    return-void
.end method

.method public setShowOwnDivider(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/av1;

    .line 2
    .line 3
    iput-boolean p1, v0, Lׅ/av1;->K:Z

    .line 4
    .line 5
    return-void
.end method

.method public setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    iget-object v4, v0, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;->f:Lׅ/av1;

    .line 10
    .line 11
    move-object/from16 v5, p1

    .line 12
    .line 13
    invoke-virtual {v4, v5, v1, v2, v3}, Lׅ/av1;->setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;I)V

    .line 14
    .line 15
    .line 16
    iget-object v4, v4, Lׅ/av1;->A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 17
    .line 18
    iget-object v4, v4, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    new-array v6, v5, [Ljava/lang/CharSequence;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    new-array v8, v8, [Ljava/lang/CharSequence;

    .line 35
    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v10, -0x1

    .line 38
    const/4 v11, 0x0

    .line 39
    move-object v11, v9

    .line 40
    const/4 v12, 0x0

    .line 41
    const/4 v13, -0x1

    .line 42
    :goto_0
    if-ge v12, v5, :cond_4

    .line 43
    .line 44
    invoke-interface {v4, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v14

    .line 48
    check-cast v14, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 49
    .line 50
    iget-object v15, v14, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v15, :cond_0

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_0
    iget-object v15, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 56
    .line 57
    :goto_1
    aput-object v15, v8, v12

    .line 58
    .line 59
    invoke-virtual {v14, v7}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 60
    .line 61
    .line 62
    move-result-object v15

    .line 63
    aput-object v15, v6, v12

    .line 64
    .line 65
    if-ne v13, v10, :cond_1

    .line 66
    .line 67
    invoke-virtual {v14, v3}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A(I)Z

    .line 68
    .line 69
    .line 70
    move-result v15

    .line 71
    if-eqz v15, :cond_1

    .line 72
    .line 73
    move v13, v12

    .line 74
    :cond_1
    iget-object v15, v14, Lcom/maxmpz/audioplayer/plugin/SkinOption;->y:Lׅ/yq0;

    .line 75
    .line 76
    if-eqz v15, :cond_3

    .line 77
    .line 78
    if-nez v9, :cond_2

    .line 79
    .line 80
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    new-array v9, v9, [Landroid/graphics/drawable/Drawable;

    .line 85
    .line 86
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 87
    .line 88
    .line 89
    move-result v11

    .line 90
    new-array v11, v11, [I

    .line 91
    .line 92
    :cond_2
    iget-object v15, v14, Lcom/maxmpz/audioplayer/plugin/SkinOption;->y:Lׅ/yq0;

    .line 93
    .line 94
    iget-object v10, v14, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v15, v10, v1}, Lׅ/yq0;->В(Ljava/lang/String;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Landroid/graphics/drawable/Drawable;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    aput-object v10, v9, v12

    .line 101
    .line 102
    iget v10, v14, Lcom/maxmpz/audioplayer/plugin/SkinOption;->у:I

    .line 103
    .line 104
    aput v10, v11, v12

    .line 105
    .line 106
    :cond_3
    add-int/lit8 v12, v12, 0x1

    .line 107
    .line 108
    const/4 v10, -0x1

    .line 109
    goto :goto_0

    .line 110
    :cond_4
    invoke-virtual {v0, v13}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValueRaw(I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v6}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v8}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setSummaries([Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v9, v11}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIcons([Landroid/graphics/drawable/Drawable;[I)V

    .line 120
    .line 121
    .line 122
    if-ltz v13, :cond_5

    .line 123
    .line 124
    aget-object v1, v8, v13

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_5
    iget-object v1, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 128
    .line 129
    :goto_2
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 130
    .line 131
    .line 132
    return-void
.end method
