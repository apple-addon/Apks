.class public final synthetic Lׅ/fs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/js1;

.field public final synthetic B:I

.field public final synthetic X:Landroid/content/DialogInterface;


# direct methods
.method public synthetic constructor <init>(Lׅ/js1;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/fs1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/fs1;->A:Lׅ/js1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/fs1;->X:Landroid/content/DialogInterface;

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
    .locals 3

    .line 1
    iget v0, p0, Lׅ/fs1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/fs1;->A:Lׅ/js1;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lׅ/fs1;->X:Landroid/content/DialogInterface;

    .line 12
    .line 13
    check-cast v1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 14
    .line 15
    const v2, 0x7f0801b7

    .line 16
    .line 17
    .line 18
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v1, v0}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    iget-object v0, p0, Lׅ/fs1;->A:Lׅ/js1;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lׅ/fs1;->X:Landroid/content/DialogInterface;

    .line 34
    .line 35
    check-cast v1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 36
    .line 37
    const v2, 0x7f0801b7

    .line 38
    .line 39
    .line 40
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v1, v0}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
