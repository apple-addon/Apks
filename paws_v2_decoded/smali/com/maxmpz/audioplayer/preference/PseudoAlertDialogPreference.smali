.class public abstract Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;
.super Landroid/preference/DialogPreference;
.source "_"

# interfaces
.implements Lׅ/l71;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

.field public B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public X:I

.field public final x:Lׅ/n71;

.field public y:Lׅ/v81;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1}, Landroid/preference/DialogPreference;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance v0, Lׅ/n71;

    invoke-super {p0}, Landroid/preference/DialogPreference;->getSummary()Ljava/lang/CharSequence;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v2, 0x0

    move-object v3, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lׅ/n71;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V

    iput-object v0, v3, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->x:Lׅ/n71;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 3
    invoke-direct {p0, p1, p2}, Landroid/preference/DialogPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    new-instance v0, Lׅ/n71;

    invoke-super {p0}, Landroid/preference/DialogPreference;->getSummary()Ljava/lang/CharSequence;

    move-result-object v4

    const/4 v5, 0x0

    move-object v3, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lׅ/n71;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V

    iput-object v0, v3, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->x:Lׅ/n71;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 6

    .line 5
    invoke-direct {p0, p1, p2, p3}, Landroid/preference/DialogPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 6
    new-instance v0, Lׅ/n71;

    invoke-super {p0}, Landroid/preference/DialogPreference;->getSummary()Ljava/lang/CharSequence;

    move-result-object v4

    const/4 v5, 0x0

    move-object v3, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lׅ/n71;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V

    iput-object v0, v3, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->x:Lׅ/n71;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    .line 7
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/preference/DialogPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 8
    new-instance v0, Lׅ/n71;

    invoke-super {p0}, Landroid/preference/DialogPreference;->getSummary()Ljava/lang/CharSequence;

    move-result-object v4

    const/4 v5, 0x0

    move-object v3, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lׅ/n71;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V

    iput-object v0, v3, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->x:Lׅ/n71;

    return-void
.end method


# virtual methods
.method public B(Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;)V
    .locals 0

    .line 1
    return-void
.end method

.method public getPseudoDialog()Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSummary()Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->x:Lׅ/n71;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->В()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lׅ/n71;->А(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final notifyChanged()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->x:Lׅ/n71;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Lׅ/n71;->O:Landroid/text/SpannableStringBuilder;

    .line 5
    .line 6
    invoke-super {p0}, Landroid/preference/DialogPreference;->notifyChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public notifyChanged2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onBindView(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->x:Lׅ/n71;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v5, 0x0

    .line 7
    const/16 v6, 0x30

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x1

    .line 12
    move-object v1, p1

    .line 13
    invoke-static/range {v0 .. v6}, Lׅ/n71;->A(Lׅ/n71;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZZI)Lׅ/m71;

    .line 14
    .line 15
    .line 16
    invoke-super {p0, v1}, Landroid/preference/DialogPreference;->onBindView(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0189

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 7
    .line 8
    if-ne p5, p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->dismiss()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 2
    iput p2, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->X:I

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->onClick()V

    return-void
.end method

.method public onCreateDialogView()Landroid/view/View;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/preference/DialogPreference;->getDialogLayoutResource()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->y:Lׅ/v81;

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-virtual {v3}, Landroid/view/LayoutInflater;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v4}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    if-eq v4, v2, :cond_2

    .line 34
    .line 35
    :cond_1
    new-instance v3, Lׅ/v81;

    .line 36
    .line 37
    new-instance v4, Lׅ/tv1;

    .line 38
    .line 39
    invoke-direct {v4, v0, v2}, Lׅ/tv1;-><init>(Landroid/content/Context;Landroid/content/res/Resources$Theme;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v3, v4}, Lׅ/v81;-><init>(Landroid/content/ContextWrapper;)V

    .line 43
    .line 44
    .line 45
    iput-object v3, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->y:Lׅ/v81;

    .line 46
    .line 47
    :cond_2
    invoke-virtual {p0}, Landroid/preference/DialogPreference;->getDialogLayoutResource()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const/4 v2, 0x0

    .line 52
    invoke-virtual {v3, v0, v1, v2}, Lׅ/od;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method

.method public onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/preference/DialogPreference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->x:Lׅ/n71;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lׅ/n71;->х(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-object p1
.end method

.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f0d015d

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 17
    .line 18
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->X:I

    .line 19
    .line 20
    const/4 v0, -0x1

    .line 21
    if-ne p1, v0, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    :goto_0
    invoke-virtual {p0, p1}, Landroid/preference/DialogPreference;->onDialogClosed(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public setSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->x:Lׅ/n71;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/n71;->Х(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/preference/DialogPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final showDialog(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-class v0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->р(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 14
    .line 15
    const v1, 0x7f0d015d

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v1, p0}, Lcom/maxmpz/widget/MsgBusHelper;->B(Landroid/content/Context;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    const/4 p1, -0x2

    .line 22
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->X:I

    .line 23
    .line 24
    new-instance p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 25
    .line 26
    invoke-direct {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/preference/DialogPreference;->getDialogTitle()Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0}, Landroid/preference/DialogPreference;->getDialogIcon()Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIcon(Landroid/graphics/drawable/Drawable;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0}, Landroid/preference/DialogPreference;->getPositiveButtonText()Ljava/lang/CharSequence;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1, v0, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0}, Landroid/preference/DialogPreference;->getNegativeButtonText()Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p1, v0, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->onCreateDialogView()Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_0

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroid/preference/DialogPreference;->onBindDialogView(Landroid/view/View;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setView(Landroid/view/View;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual {p0}, Landroid/preference/DialogPreference;->getDialogMessage()Ljava/lang/CharSequence;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 83
    .line 84
    .line 85
    :goto_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->B(Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public abstract В()Ljava/lang/CharSequence;
.end method
