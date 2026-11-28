.class public Lcom/maxmpz/audioplayer/preference/RadioPreference;
.super Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public C:Landroid/view/View;

.field public O:Z

.field public o:Z

.field public О:Landroid/preference/PreferenceGroup;

.field public С:F

.field public о:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->O:Z

    const/high16 v2, 0x3f800000    # 1.0f

    .line 3
    iput v2, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->С:F

    const/4 v2, 0x0

    .line 4
    sget-object v3, Lׅ/m91;->l0:[I

    invoke-virtual {p1, v0, v3, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 5
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->setTarget(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    const p1, 0x7f04012a

    .line 7
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 8
    invoke-static {p0, v1}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 9
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->O:Z

    const/high16 v1, 0x3f800000    # 1.0f

    .line 11
    iput v1, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->С:F

    const/4 v1, 0x0

    .line 12
    sget-object v2, Lׅ/m91;->l0:[I

    invoke-virtual {p1, p2, v2, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 13
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/PrefBase;->setTarget(Ljava/lang/String;)V

    .line 14
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    const p1, 0x7f04012a

    .line 15
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 16
    invoke-static {p0, v0}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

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

.method public getSummaryLineSpacingMultiplier()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->С:F

    .line 2
    .line 3
    return v0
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

.method public onBindView(Landroid/view/View;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    move-object v0, p1

    .line 5
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 6
    .line 7
    const v1, 0x7f0d01f2

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/CompoundButton;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    .line 21
    .line 22
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->P:Z

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->C:Landroid/view/View;

    .line 31
    .line 32
    if-eq v0, p1, :cond_a

    .line 33
    .line 34
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->C:Landroid/view/View;

    .line 35
    .line 36
    const v0, 0x1020010

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/TextView;

    .line 44
    .line 45
    const/16 v2, 0x8

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    if-eqz v0, :cond_6

    .line 49
    .line 50
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->P:Z

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->H:Ljava/lang/CharSequence;

    .line 55
    .line 56
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_1

    .line 61
    .line 62
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->H:Ljava/lang/CharSequence;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    const/4 v1, 0x0

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->P:Z

    .line 70
    .line 71
    if-nez v1, :cond_2

    .line 72
    .line 73
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->Р:Ljava/lang/CharSequence;

    .line 74
    .line 75
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_2

    .line 80
    .line 81
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->Р:Ljava/lang/CharSequence;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    const/4 v1, 0x1

    .line 88
    :goto_1
    if-eqz v1, :cond_3

    .line 89
    .line 90
    invoke-virtual {p0}, Landroid/preference/Preference;->getSummary()Ljava/lang/CharSequence;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-nez v5, :cond_3

    .line 99
    .line 100
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    const/4 v1, 0x0

    .line 104
    :cond_3
    if-nez v1, :cond_4

    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    goto :goto_2

    .line 108
    :cond_4
    const/16 v1, 0x8

    .line 109
    .line 110
    :goto_2
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-eq v1, v4, :cond_5

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    :cond_5
    move-object v1, v0

    .line 120
    :cond_6
    if-eqz v1, :cond_7

    .line 121
    .line 122
    const/4 v0, 0x0

    .line 123
    iget v4, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->С:F

    .line 124
    .line 125
    invoke-virtual {v1, v0, v4}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 126
    .line 127
    .line 128
    :cond_7
    const v0, 0x7f0d02f9

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Landroid/widget/TextView;

    .line 136
    .line 137
    if-eqz v0, :cond_9

    .line 138
    .line 139
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->о:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-eqz v1, :cond_8

    .line 146
    .line 147
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->о:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 153
    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_8
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 157
    .line 158
    .line 159
    :cond_9
    :goto_3
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->o:Z

    .line 160
    .line 161
    invoke-static {p1, v0}, Lׅ/ls0;->W(Landroid/view/View;Z)V

    .line 162
    .line 163
    .line 164
    :cond_a
    return-void
.end method

.method public onClick()V
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->O:Z

    if-nez v0, :cond_2

    :cond_0
    invoke-virtual {p0}, Landroid/preference/Preference;->getFragment()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->onClick()V

    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->О:Landroid/preference/PreferenceGroup;

    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RadioPreference;->А(Landroid/preference/PreferenceGroup;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0d01f2

    if-ne p1, v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RadioPreference;->onClick()V

    :cond_0
    return-void
.end method

.method public onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/view/ViewGroup;

    .line 6
    .line 7
    const/high16 v0, 0x60000

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->о:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setGroupForUnsettingOtherRadios(Landroid/preference/PreferenceGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->О:Landroid/preference/PreferenceGroup;

    .line 2
    .line 3
    return-void
.end method

.method public setShowOwnDivider(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->o:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSummaryLineSpacingMultiplier(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RadioPreference;->С:F

    .line 2
    .line 3
    return-void
.end method

.method public final А(Landroid/preference/PreferenceGroup;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v1, 0x1a

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/preference/Preference;->getParent()Landroid/preference/PreferenceGroup;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    if-eqz p1, :cond_4

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-ge v2, v0, :cond_4

    .line 22
    .line 23
    invoke-virtual {p1, v2}, Landroid/preference/PreferenceGroup;->getPreference(I)Landroid/preference/Preference;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-ne v3, p0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    instance-of v4, v3, Lcom/maxmpz/audioplayer/preference/RadioPreference;

    .line 31
    .line 32
    if-eqz v4, :cond_2

    .line 33
    .line 34
    check-cast v3, Lcom/maxmpz/audioplayer/preference/RadioPreference;

    .line 35
    .line 36
    invoke-virtual {v3, v1}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->setChecked(Z)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    instance-of v4, v3, Landroid/preference/PreferenceGroup;

    .line 41
    .line 42
    if-eqz v4, :cond_3

    .line 43
    .line 44
    check-cast v3, Landroid/preference/PreferenceGroup;

    .line 45
    .line 46
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/RadioPreference;->А(Landroid/preference/PreferenceGroup;)V

    .line 47
    .line 48
    .line 49
    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_4
    return-void
.end method
