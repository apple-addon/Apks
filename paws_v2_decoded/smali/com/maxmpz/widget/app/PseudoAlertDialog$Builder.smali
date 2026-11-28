.class public Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/maxmpz/widget/app/PseudoAlertDialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field public A:Landroid/content/DialogInterface$OnClickListener;

.field public final B:Lׅ/m81;

.field public H:Landroid/content/DialogInterface$OnClickListener;

.field public K:Lׅ/s81;

.field public P:Landroid/content/DialogInterface$OnShowListener;

.field public X:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

.field public mSerial:I

.field public x:Landroid/content/DialogInterface$OnCancelListener;

.field public y:Landroid/content/DialogInterface$OnDismissListener;

.field public А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

.field public final В:Landroid/app/Activity;

.field public К:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

.field public Н:Lׅ/r81;

.field public Р:Landroid/content/DialogInterface$OnClickListener;

.field public Х:Landroid/content/DialogInterface$OnClickListener;

.field public final р:Landroid/content/Intent;

.field public у:Landroid/content/DialogInterface$OnClickListener;

.field public х:Landroid/content/DialogInterface$OnClickListener;


# direct methods
.method public constructor <init>(Lׅ/m81;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->B:Lׅ/m81;

    .line 5
    .line 6
    invoke-interface {p1}, Lׅ/m81;->getActivityForAlertDialogSupport()Landroid/app/Activity;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    .line 11
    .line 12
    new-instance v0, Landroid/content/Intent;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v1, Landroid/content/ComponentName;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-class v3, Lcom/maxmpz/widget/app/AlertDialogActivity;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-direct {v1, v2, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    .line 36
    .line 37
    invoke-static {p1, v0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->addParentActivityIntentInfo(Landroid/app/Activity;Landroid/content/Intent;)V

    .line 38
    .line 39
    .line 40
    sget p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;->Р:I

    .line 41
    .line 42
    add-int/lit8 v1, p1, 0x1

    .line 43
    .line 44
    sput v1, Lcom/maxmpz/widget/app/PseudoAlertDialog;->Р:I

    .line 45
    .line 46
    iput p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 47
    .line 48
    const-string v1, "EXTRA_SERIAL"

    .line 49
    .line 50
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public bridge synthetic create()Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    move-result-object v0

    return-object v0
.end method

.method public create()Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 2

    .line 2
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-direct {v0, v1, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;-><init>(Landroid/app/Activity;Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;)V

    .line 3
    iput-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    return-object v0
.end method

.method public getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic setAutoDismissDelay(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setAutoDismissDelay(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setAutoDismissDelay(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_AUTODISMISS_DELAY"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setBackgroundShim(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setBackgroundShim(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setBackgroundShim(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_BG"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setCancelable(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCancelable(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setCancelable(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_CANCELABLE"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setCheckbox(ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCheckbox(ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setCheckbox(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCheckbox(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setCheckbox(IILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 1

    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    if-eqz p2, :cond_0

    invoke-virtual {v0, p2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCheckbox(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setCheckbox(ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCheckbox(IILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setCheckbox(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p1, v0, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCheckbox(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setCheckbox(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 6
    const-string v0, "EXTRA_CHECKBOX"

    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    invoke-virtual {v1, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 7
    const-string p1, "EXTRA_CHECKBOX_HINT"

    invoke-virtual {v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 8
    iput-object p3, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->X:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    return-object p0
.end method

.method public setCustomNoPadding(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "EXTRA_CUSTOM_NO_PADDING"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public bridge synthetic setDismissOnNegative(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnNegative(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setDismissOnNegative(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_DISMISS_ON_NEGATIVE"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setDismissOnNeutral(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnNeutral(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setDismissOnNeutral(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_DISMISS_ON_NEUTRAL"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setDismissOnPositive(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_DISMISS_ON_POSITIVE"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setIcon(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setIcon(Landroid/graphics/drawable/Drawable;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIcon(Landroid/graphics/drawable/Drawable;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setIcon(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_ICON"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    return-object p0
.end method

.method public setIcon(Landroid/graphics/drawable/Drawable;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 3

    .line 4
    sget-object v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->x:Lׅ/xf0;

    iget v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v1, v2}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    const-string p1, "EXTRA_HAS_WEAK_MAP_ICON"

    const/4 v0, 0x1

    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    invoke-virtual {v1, p1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setIconAttribute(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIconAttribute(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setIconAttribute(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 3

    .line 2
    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 3
    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 4
    const-string p1, "EXTRA_ICON"

    iget v0, v0, Landroid/util/TypedValue;->resourceId:I

    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    invoke-virtual {v1, p1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setItems(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setItems(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setItems(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p1

    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_ITEMS"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 4
    iput-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->у:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_ITEMS"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 6
    iput-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->у:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public setListHeight(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "EXTRA_LIST_HEIGHT"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public setListHeightSmall(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const v0, 0x7f0b0043

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setListHeight(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    .line 23
    .line 24
    const-string v0, "EXTRA_LIST_HEIGHT"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public bridge synthetic setMessage(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_MESSAGE"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    return-object p0
.end method

.method public setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 3

    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_MESSAGE"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 5
    instance-of v0, p1, Landroid/text/Spanned;

    if-eqz v0, :cond_0

    .line 6
    sget-object v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->K:Lׅ/xf0;

    iget v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    new-instance v2, Ljava/lang/ref/WeakReference;

    check-cast p1, Landroid/text/Spanned;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v1, v2}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-object p0
.end method

.method public setMultiChoiceItems([Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[Z[ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 1
    const-string v0, "EXTRA_ITEMS"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    .line 4
    .line 5
    invoke-virtual {v1, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 6
    .line 7
    .line 8
    const-string p1, "EXTRA_HINT_ITEMS"

    .line 9
    .line 10
    invoke-virtual {v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string p1, "EXTRA_HINT_ICONS"

    .line 14
    .line 15
    invoke-virtual {v1, p1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[I)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    const-string p1, "EXTRA_ITEM_IDS"

    .line 19
    .line 20
    invoke-virtual {v1, p1, p5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[I)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    iput-object p6, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->К:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    .line 24
    .line 25
    const-string p1, "EXTRA_CHECKED_ITEMS"

    .line 26
    .line 27
    invoke-virtual {v1, p1, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Z)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    const-string p1, "EXTRA_CHOICE_MODE"

    .line 31
    .line 32
    const/4 p2, 0x2

    .line 33
    invoke-virtual {v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    return-object p0
.end method

.method public bridge synthetic setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_NEGATIVE_BUTTON"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 4
    iput-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->х:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_NEGATIVE_BUTTON"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 6
    iput-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->х:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public bridge synthetic setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_NEUTRAL_BUTTON"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 4
    iput-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->Х:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_NEUTRAL_BUTTON"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 6
    iput-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->Х:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public setOnActivityRequestPermissionResultListener(Lׅ/r81;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->Н:Lׅ/r81;

    .line 2
    .line 3
    return-object p0
.end method

.method public setOnActivityResultListener(Lׅ/s81;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->K:Lׅ/s81;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->x:Landroid/content/DialogInterface$OnCancelListener;

    return-object p0
.end method

.method public bridge synthetic setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->y:Landroid/content/DialogInterface$OnDismissListener;

    return-object p0
.end method

.method public bridge synthetic setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 0

    .line 1
    return-object p0
.end method

.method public setOnShowListener(Landroid/content/DialogInterface$OnShowListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->P:Landroid/content/DialogInterface$OnShowListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_POSITIVE_BUTTON"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 4
    iput-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->A:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_POSITIVE_BUTTON"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 6
    iput-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->A:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public setPreferGravity(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "EXTRA_PREFER_GRAVITY"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public bridge synthetic setPreferVerticalButtons(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_PREFER_VERTICAL_BUTTONS"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setProgressButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setProgressButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setProgressButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 2
    const-string v0, "EXTRA_PROGRESS_BUTTON_ICON"

    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    invoke-virtual {v1, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 3
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {p1, p2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    const-string p2, "EXTRA_PROGRESS_BUTTON_TEXT"

    invoke-virtual {v1, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 4
    iput-object p3, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->Р:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public bridge synthetic setSingleChoiceItems(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setSingleChoiceItems(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setSingleChoiceItems([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setSingleChoiceItems([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setSingleChoiceItems(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p1

    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_ITEMS"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 4
    iput-object p3, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->у:Landroid/content/DialogInterface$OnClickListener;

    .line 5
    const-string p1, "EXTRA_CHECKED_ITEM"

    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 6
    const-string p1, "EXTRA_CHOICE_MODE"

    const/4 p2, 0x1

    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    return-object p0
.end method

.method public setSingleChoiceItems([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 7
    const-string v0, "EXTRA_ITEMS"

    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    invoke-virtual {v1, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 8
    iput-object p3, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->у:Landroid/content/DialogInterface$OnClickListener;

    .line 9
    const-string p1, "EXTRA_CHECKED_ITEM"

    invoke-virtual {v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 10
    const-string p1, "EXTRA_CHOICE_MODE"

    const/4 p2, 0x1

    invoke-virtual {v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setTitle(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_TITLE"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    return-object p0
.end method

.method public setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_TITLE"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    return-object p0
.end method

.method public bridge synthetic setToastButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setToastButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setToastButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 2
    const-string v0, "EXTRA_TOAST_BUTTON_ICON"

    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    invoke-virtual {v1, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 3
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->В:Landroid/app/Activity;

    invoke-virtual {p1, p2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    const-string p2, "EXTRA_TOAST_BUTTON_TEXT"

    invoke-virtual {v1, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 4
    iput-object p3, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->H:Landroid/content/DialogInterface$OnClickListener;

    return-object p0
.end method

.method public bridge synthetic setView(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setView(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setView(Landroid/view/View;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setView(Landroid/view/View;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setView(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    const-string v1, "EXTRA_VIEW"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    return-object p0
.end method

.method public setView(Landroid/view/View;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 3

    if-eqz p1, :cond_0

    .line 4
    sget-object v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->y:Lׅ/xf0;

    iget v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v1, v2}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    const-string p1, "EXTRA_HAS_WEAK_MAP_VIEW"

    const/4 v0, 0x1

    iget-object v1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    invoke-virtual {v1, p1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-object p0

    .line 6
    :cond_0
    sget-object p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;->y:Lׅ/xf0;

    iget v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    invoke-virtual {p1, v0}, Lׅ/xf0;->remove(I)Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic show()Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic show(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    move-result-object p1

    return-object p1
.end method

.method public show()Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 1

    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    move-result-object v0

    return-object v0
.end method

.method public show(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    move-result-object v0

    .line 4
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show(Z)V

    return-object v0
.end method
