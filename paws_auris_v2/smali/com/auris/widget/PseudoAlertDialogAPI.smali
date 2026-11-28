.class public interface abstract Lcom/auris/widget/PseudoAlertDialogAPI;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auris/widget/PseudoAlertDialogAPI$BuilderAPI;,
        Lcom/auris/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;
    }
.end annotation


# static fields
.field public static final BUTTON_PROGRESS:I = -0x5

.field public static final BUTTON_TOAST:I = -0x4


# virtual methods
.method public abstract cancel()V
.end method

.method public abstract dismiss()V
.end method

.method public abstract dismiss(Z)V
.end method

.method public abstract forceDismiss()Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract forceDismiss(Z)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract isShowing()Z
.end method

.method public abstract setCancelable(Z)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract setPositiveButtonEnabled(Z)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract show()V
.end method

.method public abstract show(Z)V
.end method

.method public abstract toProgress(I)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toProgress(IZ)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toProgress(Ljava/lang/String;)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toProgress(Ljava/lang/String;Z)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(I)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(II)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(III)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(IIII)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(Ljava/lang/CharSequence;)Lcom/auris/widget/PseudoAlertDialogAPI;
.end method
