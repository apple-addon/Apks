.class public final synthetic Lׅ/sq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/yq1;

.field public final synthetic B:I

.field public final synthetic X:Landroid/content/DialogInterface;


# direct methods
.method public synthetic constructor <init>(Lׅ/yq1;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/sq1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/sq1;->A:Lׅ/yq1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/sq1;->X:Landroid/content/DialogInterface;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/sq1;->B:I

    .line 2
    .line 3
    const v1, 0x7f08021e

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, Lׅ/sq1;->X:Landroid/content/DialogInterface;

    .line 7
    .line 8
    iget-object v3, p0, Lׅ/sq1;->A:Lׅ/yq1;

    .line 9
    .line 10
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    check-cast v2, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 17
    .line 18
    iget-object v0, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    check-cast v2, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 29
    .line 30
    iget-object v0, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
