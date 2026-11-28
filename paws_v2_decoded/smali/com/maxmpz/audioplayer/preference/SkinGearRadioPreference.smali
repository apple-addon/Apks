.class public Lcom/maxmpz/audioplayer/preference/SkinGearRadioPreference;
.super Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;
.source "_"


# instance fields
.field public f:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f080708

    .line 5
    .line 6
    .line 7
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/SkinGearRadioPreference;->f:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;->A(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->X()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "\ud83d\udeab "

    .line 14
    .line 15
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const v2, 0x7f0809c7

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, "\n\n"

    .line 33
    .line 34
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_0
    return-object v0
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
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/RadioPreference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d02fa

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/maxmpz/widget/base/FastLayout;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;->c:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-lez v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const v1, 0x7f04012f

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1, p1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    :cond_1
    const v0, 0x7f0d02e9

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 65
    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SkinGearRadioPreference;->f:I

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    return-void
.end method

.method public setSkinInfo(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;->setSkinInfo(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->X()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const p1, 0x7f0809ad

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const p1, 0x7f080708

    .line 15
    .line 16
    .line 17
    :goto_0
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/SkinGearRadioPreference;->f:I

    .line 18
    .line 19
    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;->c:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->X()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lׅ/dw1;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Landroid/text/style/StrikethroughSpan;

    .line 17
    .line 18
    invoke-direct {p1}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/16 v2, 0x21

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {v0, p1, v3, v1, v2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 29
    .line 30
    .line 31
    invoke-super {p0, v0}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-super {p0, p1}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
