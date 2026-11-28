.class public Lcom/maxmpz/widget/app/PseudoAlertDialog;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/PseudoAlertDialogAPI;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    }
.end annotation


# static fields
.field public static final H:Lׅ/xf0;

.field public static final K:Lׅ/xf0;

.field public static final x:Lׅ/xf0;

.field public static final y:Lׅ/xf0;

.field public static Р:I


# instance fields
.field public final A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

.field public final B:Landroid/app/Activity;

.field public final X:Lׅ/l81;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/xf0;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/xf0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->x:Lׅ/xf0;

    .line 7
    .line 8
    new-instance v0, Lׅ/xf0;

    .line 9
    .line 10
    invoke-direct {v0}, Lׅ/xf0;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->y:Lׅ/xf0;

    .line 14
    .line 15
    new-instance v0, Lׅ/xf0;

    .line 16
    .line 17
    invoke-direct {v0}, Lׅ/xf0;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->K:Lׅ/xf0;

    .line 21
    .line 22
    new-instance v0, Lׅ/xf0;

    .line 23
    .line 24
    invoke-direct {v0}, Lׅ/xf0;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->H:Lׅ/xf0;

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    sput v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->Р:I

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->B:Landroid/app/Activity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 7
    .line 8
    iget-object p1, p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->B:Lׅ/m81;

    .line 9
    .line 10
    invoke-interface {p1}, Lׅ/m81;->getAlertDialogSupport()Lׅ/l81;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 15
    .line 16
    return-void
.end method

.method public static getHostIfCompatible(Landroid/content/Context;)Landroid/app/Activity;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->isCompatibleHost(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Landroid/app/Activity;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public static isCompatibleHost(Landroid/content/Context;)Z
    .locals 1

    .line 1
    instance-of v0, p0, Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of p0, p0, Lׅ/m81;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method


# virtual methods
.method public cancel()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 2
    .line 3
    move-object v2, v0

    .line 4
    check-cast v2, Lcom/maxmpz/widget/app/B;

    .line 5
    .line 6
    iget-object v1, v2, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    .line 10
    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    const v3, 0x7f0d0180

    .line 14
    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public dismiss()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->dismiss(Z)V

    return-void
.end method

.method public dismiss(Z)V
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    move-object v2, v0

    check-cast v2, Lcom/maxmpz/widget/app/B;

    .line 3
    iget-object v1, v2, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    if-eqz p1, :cond_0

    .line 5
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_0
    move-object v6, p1

    goto :goto_1

    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_0

    :goto_1
    const v3, 0x7f0d0180

    const/4 v4, 0x2

    .line 6
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    return-void
.end method

.method public forceDismiss()Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->forceDismiss(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    move-result-object v0

    return-object v0
.end method

.method public forceDismiss(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setCancelable(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 3
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->dismiss(Z)V

    return-object p0
.end method

.method public getView()Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    iget v0, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 4
    .line 5
    sget-object v1, Lcom/maxmpz/widget/app/PseudoAlertDialog;->y:Lׅ/xf0;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/view/View;

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method

.method public isShowing()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public requestPermissions([Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/widget/app/B;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 8
    .line 9
    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 10
    .line 11
    const v3, 0x7f0d0180

    .line 12
    .line 13
    .line 14
    const/16 v4, 0xc

    .line 15
    .line 16
    move-object v2, p0

    .line 17
    move-object v6, p1

    .line 18
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public bridge synthetic setCancelable(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setCancelable(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    move-result-object p1

    return-object p1
.end method

.method public setCancelable(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    check-cast v0, Lcom/maxmpz/widget/app/B;

    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    if-eqz p1, :cond_0

    .line 5
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_0
    move-object v6, p1

    goto :goto_1

    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_0

    :goto_1
    const v3, 0x7f0d0180

    const/16 v4, 0x12

    move-object v2, p0

    .line 6
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    return-object v2
.end method

.method public setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 2
    .line 3
    move-object v2, v0

    .line 4
    check-cast v2, Lcom/maxmpz/widget/app/B;

    .line 5
    .line 6
    iget-object v1, v2, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    .line 10
    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    const v3, 0x7f0d0180

    .line 17
    .line 18
    .line 19
    const/16 v4, 0x15

    .line 20
    .line 21
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 2
    .line 3
    move-object v2, v0

    .line 4
    check-cast v2, Lcom/maxmpz/widget/app/B;

    .line 5
    .line 6
    iget-object v1, v2, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    .line 10
    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 11
    .line 12
    const v3, 0x7f0d0180

    .line 13
    .line 14
    .line 15
    const/16 v4, 0x13

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public setMessageHint(I)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->B:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, Lcom/maxmpz/widget/app/B;

    .line 11
    .line 12
    iget-object v1, v2, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 15
    .line 16
    iget v5, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 17
    .line 18
    const v3, 0x7f0d0180

    .line 19
    .line 20
    .line 21
    const/16 v4, 0x1a

    .line 22
    .line 23
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method

.method public setMultiChoiceItems(I[Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[Z[ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 1

    .line 1
    move-object v0, p6

    .line 2
    new-instance p6, Lׅ/q81;

    .line 3
    .line 4
    invoke-direct {p6, p2}, Lׅ/q81;-><init>([Ljava/lang/CharSequence;)V

    .line 5
    .line 6
    .line 7
    iput-object p3, p6, Lׅ/q81;->B:[Ljava/lang/CharSequence;

    .line 8
    .line 9
    iput-object p4, p6, Lׅ/q81;->А:[I

    .line 10
    .line 11
    iput-object p5, p6, Lׅ/q81;->A:[Z

    .line 12
    .line 13
    iput-object v0, p6, Lׅ/q81;->х:[I

    .line 14
    .line 15
    iput p1, p6, Lׅ/q81;->Х:I

    .line 16
    .line 17
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 18
    .line 19
    move-object p2, p1

    .line 20
    check-cast p2, Lcom/maxmpz/widget/app/B;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 26
    .line 27
    iput-object p7, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->К:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    .line 28
    .line 29
    move-object p3, p1

    .line 30
    iget-object p1, p2, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 31
    .line 32
    const/16 p4, 0x14

    .line 33
    .line 34
    iget p5, p3, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 35
    .line 36
    const p3, 0x7f0d0180

    .line 37
    .line 38
    .line 39
    invoke-interface/range {p1 .. p6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public setNeutralButtonEnabled(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/widget/app/B;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 8
    .line 9
    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    :goto_0
    move-object v6, p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :goto_1
    const v3, 0x7f0d0180

    .line 21
    .line 22
    .line 23
    const/16 v4, 0x10

    .line 24
    .line 25
    move-object v2, p0

    .line 26
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-object v2
.end method

.method public setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/widget/app/B;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    .line 10
    iput-object p1, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->y:Landroid/content/DialogInterface$OnDismissListener;

    .line 11
    .line 12
    return-object p0
.end method

.method public setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 2
    .line 3
    move-object v2, v0

    .line 4
    check-cast v2, Lcom/maxmpz/widget/app/B;

    .line 5
    .line 6
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 10
    .line 11
    iput-object p2, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->A:Landroid/content/DialogInterface$OnClickListener;

    .line 12
    .line 13
    iget-object v1, v2, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    const v3, 0x7f0d0180

    .line 22
    .line 23
    .line 24
    const/16 v4, 0x16

    .line 25
    .line 26
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public setPositiveButtonEnabled(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/widget/app/B;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 8
    .line 9
    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    :goto_0
    move-object v6, p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :goto_1
    const v3, 0x7f0d0180

    .line 21
    .line 22
    .line 23
    const/16 v4, 0xa

    .line 24
    .line 25
    move-object v2, p0

    .line 26
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-object v2
.end method

.method public setProgressButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 2
    .line 3
    move-object v2, v0

    .line 4
    check-cast v2, Lcom/maxmpz/widget/app/B;

    .line 5
    .line 6
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 10
    .line 11
    iput-object p3, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->Р:Landroid/content/DialogInterface$OnClickListener;

    .line 12
    .line 13
    iget-object v1, v2, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 16
    .line 17
    new-instance v6, Lׅ/p81;

    .line 18
    .line 19
    invoke-direct {v6, p1, p2}, Lׅ/p81;-><init>(II)V

    .line 20
    .line 21
    .line 22
    const v3, 0x7f0d0180

    .line 23
    .line 24
    .line 25
    const/16 v4, 0x11

    .line 26
    .line 27
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->B:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, Lcom/maxmpz/widget/app/B;

    .line 11
    .line 12
    iget-object v1, v2, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 15
    .line 16
    iget v5, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 17
    .line 18
    const v3, 0x7f0d0180

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x5

    .line 22
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method

.method public show()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show(Z)V

    return-void
.end method

.method public show(Z)V
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    check-cast v0, Lcom/maxmpz/widget/app/B;

    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/app/B;->B:Landroid/app/Activity;

    .line 4
    move-object v2, v1

    check-cast v2, Lׅ/m81;

    invoke-interface {v2}, Lׅ/m81;->getActivityHelper()Lׅ/l2;

    move-result-object v2

    invoke-virtual {v2}, Lׅ/l2;->B()V

    .line 5
    iget-object v2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    iget-object v3, v2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->р:Landroid/content/Intent;

    .line 6
    const-string v4, "EXTRA_ANIM"

    invoke-virtual {v3, v4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    if-nez p1, :cond_0

    const/high16 p1, 0x10000

    .line 7
    invoke-virtual {v3, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 8
    :cond_0
    iget-object p1, v0, Lcom/maxmpz/widget/app/B;->A:Lׅ/xf0;

    iget v0, v2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    invoke-virtual {p1, v0, v2}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    invoke-virtual {v1, v3}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public toNormal()Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toNormal(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    move-result-object v0

    return-object v0
.end method

.method public toNormal(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    check-cast v0, Lcom/maxmpz/widget/app/B;

    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    const v3, 0x7f0d0180

    const/16 v4, 0x18

    move-object v2, p0

    .line 6
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    return-object v2
.end method

.method public toProgress(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(IZ)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    move-result-object p1

    return-object p1
.end method

.method public toProgress(IZ)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->B:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(Ljava/lang/String;Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    move-result-object p1

    return-object p1
.end method

.method public toProgress(Ljava/lang/String;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(Ljava/lang/String;Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    move-result-object p1

    return-object p1
.end method

.method public toProgress(Ljava/lang/String;Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 7

    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    check-cast v0, Lcom/maxmpz/widget/app/B;

    .line 5
    iget-object v1, v0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    if-eqz p2, :cond_0

    const/4 p2, 0x7

    const/4 v4, 0x7

    goto :goto_0

    :cond_0
    const/4 p2, 0x6

    const/4 v4, 0x6

    .line 6
    :goto_0
    iget-object p2, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    iget v5, p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    const v3, 0x7f0d0180

    move-object v2, p0

    move-object v6, p1

    .line 7
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    return-object v2
.end method

.method public toToast(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->B:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    move-result-object p1

    return-object p1
.end method

.method public toToast(II)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 2

    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->B:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    if-eqz p2, :cond_0

    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    const/4 v0, -0x1

    const/4 v1, 0x0

    invoke-virtual {p0, v1, p1, p2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    move-result-object p1

    return-object p1
.end method

.method public toToast(III)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    .line 6
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->B:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    if-eqz p2, :cond_0

    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    move-result-object p1

    return-object p1
.end method

.method public toToast(IIII)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->B:Landroid/app/Activity;

    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-eqz p3, :cond_0

    invoke-virtual {v0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p3

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    move-result-object p1

    return-object p1
.end method

.method public toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 6

    if-nez p4, :cond_0

    const/16 p4, 0x3e8

    .line 8
    :cond_0
    new-instance v5, Lׅ/n81;

    .line 9
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 10
    iput p1, v5, Lׅ/n81;->В:I

    .line 11
    iput-object p2, v5, Lׅ/n81;->B:Ljava/lang/CharSequence;

    .line 12
    iput-object p3, v5, Lׅ/n81;->А:Ljava/lang/CharSequence;

    .line 13
    iput p4, v5, Lׅ/n81;->A:I

    .line 14
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    check-cast p1, Lcom/maxmpz/widget/app/B;

    .line 15
    iget-object v0, p1, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 16
    iget-object p1, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    iget v4, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    const v2, 0x7f0d0180

    const/16 v3, 0x8

    move-object v1, p0

    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    return-object v1
.end method

.method public toToast(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->X:Lׅ/l81;

    check-cast v0, Lcom/maxmpz/widget/app/B;

    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    iget v5, v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    const v3, 0x7f0d0180

    const/16 v4, 0x8

    move-object v2, p0

    move-object v6, p1

    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    return-object v2
.end method
