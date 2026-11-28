.class public final Lcom/maxmpz/audioplayer/preference/ButtonPref;
.super Lcom/maxmpz/audioplayer/preference/RawTextPreference;
.source "_"


# instance fields
.field public h:I

.field public i:Z

.field public j:Z

.field public k:Landroid/preference/Preference$OnPreferenceClickListener;

.field public final l:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    const/4 v4, 0x4

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v3, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, v0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->i:Z

    .line 12
    .line 13
    iput-boolean p1, v0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->l:Z

    .line 14
    .line 15
    sget-object p2, Lׅ/m91;->О:[I

    .line 16
    .line 17
    invoke-virtual {v1, v2, p2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    iget v1, v0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->h:I

    .line 22
    .line 23
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setButtonIcon(I)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->j:Z

    .line 32
    .line 33
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iput-boolean p1, v0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->j:Z

    .line 38
    .line 39
    const/4 p1, 0x2

    .line 40
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->i:Z

    .line 41
    .line 42
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setButtonIsVisible(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 50
    .line 51
    .line 52
    return-void
.end method


# virtual methods
.method public final X(Lcom/maxmpz/widget/base/FastButton;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->h:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->i:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->h:I

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-virtual {p1, v1}, Landroid/view/View;->setClickable(Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    const/16 v0, 0x8

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final getBorderlessButton()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getButtonIcon()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public final getButtonIsVisible()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->i:Z

    .line 2
    .line 3
    return v0
.end method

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

.method public final getOnClickListener()Landroid/preference/Preference$OnPreferenceClickListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->k:Landroid/preference/Preference$OnPreferenceClickListener;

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

.method public final onBindView(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d0265

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->X(Lcom/maxmpz/widget/base/FastButton;)V

    .line 16
    .line 17
    .line 18
    :cond_0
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
    const v1, 0x7f0d0265

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->k:Landroid/preference/Preference$OnPreferenceClickListener;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0, p0}, Landroid/preference/Preference$OnPreferenceClickListener;->onPreferenceClick(Landroid/preference/Preference;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onClick(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/view/ViewGroup;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "layout_inflater"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "null cannot be cast to non-null type android.view.LayoutInflater"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast v0, Landroid/view/LayoutInflater;

    .line 23
    .line 24
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->j:Z

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    const v1, 0x7f040122

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const v1, 0x7f040123

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-virtual {v0, v1, p1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    return-object p1
.end method

.method public final setBorderlessButton(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->j:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setButtonIcon(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->h:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->h:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->notifyChanged()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setButtonIsVisible(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->i:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->i:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->notifyChanged()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setButtonIsVisibleDirect(Z)Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->i:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->getLastBoundValidView()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const v3, 0x7f0d0265

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->e:Z

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setButtonIsVisible(Z)V

    .line 28
    .line 29
    .line 30
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->e:Z

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->X(Lcom/maxmpz/widget/base/FastButton;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_1
    return v2
.end method

.method public final setOnClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->k:Landroid/preference/Preference$OnPreferenceClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public final А()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/ButtonPref;->l:Z

    .line 2
    .line 3
    return v0
.end method
