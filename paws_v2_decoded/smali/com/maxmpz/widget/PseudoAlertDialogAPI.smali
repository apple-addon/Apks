.class public interface abstract Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;,
        Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;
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

.method public abstract forceDismiss()Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract forceDismiss(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract isShowing()Z
.end method

.method public abstract setCancelable(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract setPositiveButtonEnabled(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract show()V
.end method

.method public abstract show(Z)V
.end method

.method public abstract toProgress(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toProgress(IZ)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toProgress(Ljava/lang/String;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toProgress(Ljava/lang/String;Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(II)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(III)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(IIII)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method

.method public abstract toToast(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;
.end method
