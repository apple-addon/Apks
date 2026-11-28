.class public abstract Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;
.super Landroid/preference/Preference;
.source "_"

# interfaces
.implements Lׅ/bv1;


# instance fields
.field public final B:Lׅ/av1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/preference/Preference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f040131

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 8
    .line 9
    .line 10
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v0, 0x1a

    .line 13
    .line 14
    if-lt p1, v0, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setSingleLineTitle(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    new-instance p1, Lׅ/av1;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Lׅ/av1;-><init>(Landroid/preference/Preference;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/av1;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final onAttachedToActivity()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/av1;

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

.method public final onBindView(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/av1;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lׅ/av1;->A(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setIndent(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/av1;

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/av1;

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/av1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/av1;->setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
