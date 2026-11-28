.class public final Lcom/maxmpz/audioplayer/preference/TagsPreference;
.super Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;
.source "_"

# interfaces
.implements Lׅ/tz1;


# static fields
.field public static final synthetic o:I


# instance fields
.field public H:Ljava/lang/String;

.field public K:Lcom/maxmpz/audioplayer/preference/TagsEdit;

.field public O:I

.field public P:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public О:I

.field public Р:Z

.field public о:Z

.field public р:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;-><init>(Landroid/content/Context;)V

    const/16 v0, 0x14

    .line 2
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->О:I

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1, v1}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->А(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/16 v0, 0x14

    .line 5
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->О:I

    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, p2, v0, v0}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->А(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 7
    invoke-direct {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 v0, 0x14

    .line 8
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->О:I

    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->А(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    .line 10
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/16 v0, 0x14

    .line 11
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->О:I

    .line 12
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->А(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->getPseudoDialog()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->K:Lcom/maxmpz/audioplayer/preference/TagsEdit;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    iget v2, v1, Lׅ/vz1;->z:I

    .line 12
    .line 13
    iget v1, v1, Lׅ/vz1;->w:I

    .line 14
    .line 15
    if-ge v2, v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setNeutralButtonEnabled(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final B(Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->р:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnNeutral(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCustomNoPadding(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 12
    .line 13
    .line 14
    const/16 v0, 0x10

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferGravity(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 17
    .line 18
    .line 19
    new-instance v0, Lׅ/wz1;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, p0, v1}, Lׅ/wz1;-><init>(Landroid/content/DialogInterface$OnDismissListener;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnShowListener(Landroid/content/DialogInterface$OnShowListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getText()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->H:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final onBindDialogView(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/preference/DialogPreference;->onBindDialogView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->K:Lcom/maxmpz/audioplayer/preference/TagsEdit;

    .line 5
    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/preference/DialogPreference;->getDialogMessage()Ljava/lang/CharSequence;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p1, Lׅ/vz1;->t:Landroid/widget/TextView;

    .line 13
    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    const/16 v0, 0x8

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->getText()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/TagsEdit;->y1(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    return-void
.end method

.method public final onBindView(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d03ad

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/maxmpz/audioplayer/preference/TagsEdit;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p1, Lׅ/vz1;->E:Z

    .line 15
    .line 16
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->p:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v0, ""

    .line 22
    .line 23
    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    const-string v0, "\u001f"

    .line 30
    .line 31
    :cond_1
    iput-object v0, p1, Lcom/maxmpz/audioplayer/preference/TagsEdit;->N:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->P:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v0, p1, Lׅ/vz1;->v:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v0, p1, Lׅ/vz1;->u:Landroid/widget/TextView;

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-object v1, p1, Lׅ/vz1;->L:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->О:I

    .line 47
    .line 48
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->O:I

    .line 49
    .line 50
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iput v0, p1, Lׅ/vz1;->w:I

    .line 55
    .line 56
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->H:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/TagsEdit;->y1(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->onClick(Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, -0x3

    .line 5
    if-ne p2, p1, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    instance-of p2, p1, Lׅ/m81;

    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    const/4 p2, 0x1

    .line 16
    new-array v0, p2, [Z

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aput-boolean v1, v0, v1

    .line 20
    .line 21
    new-instance v1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 22
    .line 23
    check-cast p1, Lׅ/m81;

    .line 24
    .line 25
    invoke-direct {v1, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 26
    .line 27
    .line 28
    const/16 p1, 0x10

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferGravity(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->р:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const v1, 0x7f0400d8

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setView(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->р:Ljava/lang/String;

    .line 48
    .line 49
    new-instance v2, Lׅ/z2;

    .line 50
    .line 51
    const/16 v3, 0xe

    .line 52
    .line 53
    invoke-direct {v2, p0, v3, v0}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const v1, 0x7f080169

    .line 61
    .line 62
    .line 63
    const/4 v2, 0x0

    .line 64
    invoke-virtual {p1, v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->о:Z

    .line 69
    .line 70
    if-eqz v1, :cond_0

    .line 71
    .line 72
    new-instance v1, Lׅ/i21;

    .line 73
    .line 74
    invoke-direct {v1, v0, p2}, Lׅ/i21;-><init>([ZI)V

    .line 75
    .line 76
    .line 77
    const p2, 0x7f080032

    .line 78
    .line 79
    .line 80
    const v0, 0x7f080033

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, p2, v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCheckbox(IILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 84
    .line 85
    .line 86
    :cond_0
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 87
    .line 88
    .line 89
    :cond_1
    return-void
.end method

.method public final onCreateDialogView()Landroid/view/View;
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    const v0, 0x7f040136

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/preference/DialogPreference;->setDialogLayoutResource(I)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->onCreateDialogView()Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    move-object v6, v0

    .line 15
    check-cast v6, Lcom/maxmpz/widget/base/FastLayout;

    .line 16
    .line 17
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v0, 0x7f0d03ad

    .line 22
    .line 23
    .line 24
    invoke-virtual {v6, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/maxmpz/audioplayer/preference/TagsEdit;

    .line 29
    .line 30
    new-instance v1, Lׅ/f30;

    .line 31
    .line 32
    const/4 v3, -0x1

    .line 33
    const/4 v4, -0x2

    .line 34
    invoke-direct {v1, v3, v4}, Lׅ/f30;-><init>(II)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v6, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 38
    .line 39
    .line 40
    new-instance v1, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-direct/range {v1 .. v6}, Lcom/maxmpz/widget/base/ScrollingBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V

    .line 46
    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    iput-boolean v2, v1, Lׅ/gn1;->C:Z

    .line 50
    .line 51
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->K:Lcom/maxmpz/audioplayer/preference/TagsEdit;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->p:Ljava/lang/String;

    .line 54
    .line 55
    if-eqz v1, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const-string v1, ""

    .line 59
    .line 60
    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_1

    .line 65
    .line 66
    const-string v1, "\u001f"

    .line 67
    .line 68
    :cond_1
    iput-object v1, v0, Lcom/maxmpz/audioplayer/preference/TagsEdit;->N:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->P:Ljava/lang/String;

    .line 71
    .line 72
    iput-object v1, v0, Lׅ/vz1;->v:Ljava/lang/String;

    .line 73
    .line 74
    iget-object v1, v0, Lׅ/vz1;->u:Landroid/widget/TextView;

    .line 75
    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    iget-object v2, v0, Lׅ/vz1;->L:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    iput-object p0, v0, Lׅ/vz1;->D:Lcom/maxmpz/audioplayer/preference/TagsPreference;

    .line 84
    .line 85
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->О:I

    .line 86
    .line 87
    iput v1, v0, Lׅ/vz1;->w:I

    .line 88
    .line 89
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->о:Z

    .line 90
    .line 91
    iput-boolean v1, v0, Lcom/maxmpz/audioplayer/preference/TagsEdit;->M:Z

    .line 92
    .line 93
    return-object v6
.end method

.method public final onDialogClosed(Z)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/preference/DialogPreference;->onDialogClosed(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_5

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->K:Lcom/maxmpz/audioplayer/preference/TagsEdit;

    .line 7
    .line 8
    if-eqz p1, :cond_5

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance v0, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const/4 v4, 0x0

    .line 32
    :goto_0
    if-ge v4, v2, :cond_4

    .line 33
    .line 34
    invoke-virtual {p1, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const-string v6, "TAG"

    .line 39
    .line 40
    invoke-virtual {v5}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-lez v6, :cond_0

    .line 55
    .line 56
    iget-object v6, p1, Lcom/maxmpz/audioplayer/preference/TagsEdit;->N:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    :cond_0
    check-cast v5, Lcom/maxmpz/widget/base/FastTextView;

    .line 62
    .line 63
    iget-object v5, v5, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 64
    .line 65
    invoke-static {v5}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    if-nez v5, :cond_1

    .line 70
    .line 71
    const-string v5, ""

    .line 72
    .line 73
    :cond_1
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-nez v6, :cond_2

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-virtual {v5, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-virtual {v0, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-nez v7, :cond_3

    .line 89
    .line 90
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    :cond_3
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->setText(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :cond_5
    const/4 p1, 0x0

    .line 117
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->K:Lcom/maxmpz/audioplayer/preference/TagsEdit;

    .line 118
    .line 119
    return-void
.end method

.method public final onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final onSetInitialValue(ZLjava/lang/Object;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->H:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object p1, p2

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->setText(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onTagAdded(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onTagRemoved(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onTagsCleared()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setPositiveButtonEnabled(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->getPseudoDialog()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->isShowing()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setPositiveButtonEnabled(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setText(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->H:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->Р:Z

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    :cond_0
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->H:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->Р:Z

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->persistString(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->shouldDisableDependents()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->notifyDependencyChange(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->notifyChanged()V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public shouldDisableDependents()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->H:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-super {p0}, Landroid/preference/DialogPreference;->shouldDisableDependents()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    return v0
.end method

.method public final А(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m91;->H0:[I

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    iput-object p3, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->P:Ljava/lang/String;

    .line 13
    .line 14
    const/4 p3, 0x3

    .line 15
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    iput-object p3, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->р:Ljava/lang/String;

    .line 20
    .line 21
    const/4 p3, 0x2

    .line 22
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    iput-object p3, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->p:Ljava/lang/String;

    .line 27
    .line 28
    const/4 p3, 0x4

    .line 29
    iget p4, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->О:I

    .line 30
    .line 31
    invoke-virtual {p1, p3, p4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    const/16 p4, 0x64

    .line 36
    .line 37
    invoke-static {p3, p2, p4}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    iput p3, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->О:I

    .line 42
    .line 43
    const/4 p3, 0x5

    .line 44
    iget p4, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->O:I

    .line 45
    .line 46
    invoke-virtual {p1, p3, p4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    const/16 p4, 0x14

    .line 51
    .line 52
    invoke-static {p3, p2, p4}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    iput p2, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->O:I

    .line 57
    .line 58
    const/4 p2, 0x0

    .line 59
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->о:Z

    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->р:Ljava/lang/String;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_0

    .line 75
    .line 76
    const-string p1, "+"

    .line 77
    .line 78
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->р:Ljava/lang/String;

    .line 79
    .line 80
    :cond_0
    const p1, 0x7f040135

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final В()Ljava/lang/CharSequence;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->H:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, ""

    .line 7
    .line 8
    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagsPreference;->P:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/16 v2, 0x80

    .line 24
    .line 25
    if-le v1, v2, :cond_2

    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v0, "..."

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :cond_2
    return-object v0
.end method
