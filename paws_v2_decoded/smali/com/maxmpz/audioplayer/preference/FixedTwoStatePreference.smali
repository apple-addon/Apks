.class public abstract Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;
.super Lcom/maxmpz/audioplayer/preference/PrefBase;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference$SavedState;
    }
.end annotation


# instance fields
.field public H:Ljava/lang/CharSequence;

.field public P:Z

.field public p:Z

.field public Р:Ljava/lang/CharSequence;

.field public р:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/PrefBase;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public getDisableDependentsState()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->p:Z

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

.method public getSummaryOff()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->Р:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSummaryOn()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->H:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public isChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->P:Z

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

.method public onClick()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/preference/Preference;->onClick()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->isChecked()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    xor-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->setChecked(Z)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference$SavedState;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    check-cast p1, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference$SavedState;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-super {p0, v0}, Landroid/preference/Preference;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 23
    .line 24
    .line 25
    iget-boolean p1, p1, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference$SavedState;->B:Z

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->setChecked(Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/preference/Preference;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/preference/Preference;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/preference/Preference;->isPersistent()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v1, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference$SavedState;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Landroid/preference/Preference$BaseSavedState;-><init>(Landroid/os/Parcelable;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->isChecked()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput-boolean v0, v1, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference$SavedState;->B:Z

    .line 22
    .line 23
    return-object v1
.end method

.method public final onSetInitialValue(ZLjava/lang/Object;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->P:Z

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedBoolean(Z)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    check-cast p2, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    :goto_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->setChecked(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setChecked(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->P:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, p1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->р:Z

    .line 12
    .line 13
    if-nez v2, :cond_2

    .line 14
    .line 15
    :cond_1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->P:Z

    .line 16
    .line 17
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->р:Z

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->persistBoolean(Z)Z

    .line 20
    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->shouldDisableDependents()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->notifyDependencyChange(Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method public setDisableDependentsState(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->p:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSummaryOff(I)V
    .locals 1

    .line 4
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->setSummaryOff(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setSummaryOff(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->Р:Ljava/lang/CharSequence;

    .line 2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->isChecked()Z

    move-result p1

    if-nez p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroid/preference/Preference;->notifyChanged()V

    :cond_0
    return-void
.end method

.method public setSummaryOn(I)V
    .locals 1

    .line 4
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->setSummaryOn(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setSummaryOn(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->H:Ljava/lang/CharSequence;

    .line 2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->isChecked()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroid/preference/Preference;->notifyChanged()V

    :cond_0
    return-void
.end method

.method public shouldDisableDependents()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->p:Z

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->P:Z

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-super {p0}, Landroid/preference/Preference;->shouldDisableDependents()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    return v0
.end method
