.class public final Lcom/maxmpz/audioplayer/preference/NumberListPreference;
.super Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;
.source "_"


# instance fields
.field public final H:[Ljava/lang/CharSequence;

.field public K:[Ljava/lang/CharSequence;

.field public P:I

.field public final p:I

.field public О:Z

.field public Р:[I

.field public р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, v0}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    sget-object v0, Lׅ/m91;->d0:[I

    const/4 v1, 0x0

    invoke-virtual {p1, p2, v0, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 3
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->K:[Ljava/lang/CharSequence;

    const/4 p2, 0x1

    .line 4
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    if-eqz p2, :cond_0

    .line 5
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getIntArray(I)[I

    move-result-object p2

    goto :goto_0

    :cond_0
    sget-object p2, Lׅ/kx1;->x:[I

    :goto_0
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->Р:[I

    const/4 p2, 0x3

    .line 6
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    if-eqz p2, :cond_1

    .line 7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p2

    goto :goto_1

    :cond_1
    const/4 p2, 0x0

    :goto_1
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->H:[Ljava/lang/CharSequence;

    const/4 p2, 0x4

    .line 8
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->p:I

    .line 9
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public final B(Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->K:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->P:I

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->А(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    new-instance v2, Lׅ/yf;

    .line 12
    .line 13
    const/4 v3, 0x6

    .line 14
    invoke-direct {v2, v3, p0}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0, v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setSingleChoiceItems([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 18
    .line 19
    .line 20
    array-length v0, v0

    .line 21
    if-ge v0, v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const v1, 0x7f0b0043

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setListHeight(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 39
    .line 40
    .line 41
    :cond_0
    const v0, 0x7f080205

    .line 42
    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-virtual {p1, v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v0, "NumberListPreference requires an entries array and an entryValues array."

    .line 55
    .line 56
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1
.end method

.method public getEntries()[Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->K:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSummary()Ljava/lang/CharSequence;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->K:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->P:I

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->А(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ltz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->K:[Ljava/lang/CharSequence;

    .line 14
    .line 15
    array-length v2, v1

    .line 16
    if-ge v0, v2, :cond_0

    .line 17
    .line 18
    aget-object v1, v1, v0

    .line 19
    .line 20
    :try_start_0
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->H:[Ljava/lang/CharSequence;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    array-length v3, v2

    .line 27
    if-ge v0, v3, :cond_0

    .line 28
    .line 29
    aget-object v0, v2, v0

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v2, 0x1

    .line 38
    new-array v2, v2, [Ljava/lang/Object;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    aput-object v1, v2, v3

    .line 42
    .line 43
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    return-object v0

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    const-string v1, "NumberListPreference"

    .line 50
    .line 51
    const-string v2, ""

    .line 52
    .line 53
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 54
    .line 55
    .line 56
    const-string v0, "BAD TRANSLATION"

    .line 57
    .line 58
    return-object v0

    .line 59
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->getSummary()Ljava/lang/CharSequence;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    return-object v0
.end method

.method public getValue()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->P:I

    .line 2
    .line 3
    return v0
.end method

.method public getValues()[I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->Р:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public final onDialogClosed(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/preference/DialogPreference;->onDialogClosed(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_2

    .line 5
    .line 6
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->р:I

    .line 7
    .line 8
    if-ltz p1, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->Р:[I

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    if-lt p1, v1, :cond_0

    .line 14
    .line 15
    array-length v1, v0

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    :cond_0
    array-length v1, v0

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    aget p1, v0, p1

    .line 23
    .line 24
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->setValue(I)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
.end method

.method public final onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final onSetInitialValue(ZLjava/lang/Object;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->P:I

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->setValue(I)V

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :catch_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    instance-of p1, p2, Ljava/lang/Integer;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    check-cast p2, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->setValue(I)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    instance-of p1, p2, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    :try_start_1
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->setValue(I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catch_1
    move-exception p1

    .line 44
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_2
    .catch Ljava/lang/ClassCastException; {:try_start_2 .. :try_end_2} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_1
    return-void
.end method

.method public setEntries(I)V
    .locals 1

    .line 2
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->setEntries([Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setEntries([Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->K:[Ljava/lang/CharSequence;

    return-void
.end method

.method public setValue(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->P:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->О:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    :goto_0
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->P:I

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->О:Z

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->persistInt(I)Z

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->shouldDisableDependents()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->notifyDependencyChange(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->notifyChanged()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public setValues([I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->Р:[I

    .line 2
    .line 3
    return-void
.end method

.method public shouldDisableDependents()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->p:I

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->P:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-super {p0}, Landroid/preference/DialogPreference;->shouldDisableDependents()Z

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

.method public final А(I)I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->Р:[I

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->Р:[I

    .line 10
    .line 11
    array-length v3, v2

    .line 12
    if-ge v1, v3, :cond_2

    .line 13
    .line 14
    aget v2, v2, v1

    .line 15
    .line 16
    if-ne v2, p1, :cond_1

    .line 17
    .line 18
    return v1

    .line 19
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    return v0
.end method

.method public final В()Ljava/lang/CharSequence;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->K:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->P:I

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->А(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ltz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->K:[Ljava/lang/CharSequence;

    .line 14
    .line 15
    array-length v2, v1

    .line 16
    if-ge v0, v2, :cond_0

    .line 17
    .line 18
    aget-object v0, v1, v0

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return-object v0
.end method
