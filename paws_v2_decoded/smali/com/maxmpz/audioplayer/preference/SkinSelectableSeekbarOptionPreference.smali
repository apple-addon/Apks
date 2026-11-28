.class public Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;
.super Lcom/maxmpz/audioplayer/preference/SeekbarPreference;
.source "_"

# interfaces
.implements Lׅ/bv1;


# instance fields
.field public final i:Lׅ/av1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/av1;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lׅ/av1;-><init>(Landroid/preference/Preference;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;->i:Lׅ/av1;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getPersistedInt(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;->i:Lׅ/av1;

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

.method public final onAttachedToActivity()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;->i:Lׅ/av1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/av1;->А()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/preference/Preference;->onAttachedToActivity()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final persistInt(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;->i:Lׅ/av1;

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;->i:Lׅ/av1;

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;->i:Lׅ/av1;

    .line 2
    .line 3
    iput-boolean p1, v0, Lׅ/av1;->K:Z

    .line 4
    .line 5
    return-void
.end method

.method public setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;->i:Lׅ/av1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/av1;->setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;I)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p3, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p3, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->H:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setSummary2(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p3, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->K:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Р:Ljava/lang/String;

    .line 19
    .line 20
    iget-object p1, p3, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->К:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->H:Ljava/lang/String;

    .line 23
    .line 24
    iget-object p1, p3, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->Н:Ljava/lang/String;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->P:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const p2, 0x7f0204ff

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->р:Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->X:I

    .line 43
    .line 44
    iget-object p1, p3, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    add-int/lit8 p1, p1, -0x1

    .line 51
    .line 52
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A:I

    .line 53
    .line 54
    return-void
.end method

.method public final В(ILjava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;->i:Lׅ/av1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/av1;->A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    new-array v0, v0, [Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aput-object p1, v0, v1

    .line 20
    .line 21
    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
