.class Landroidx/biometric/FingerprintDialogFragment$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Landroidx/biometric/l;


# direct methods
.method public constructor <init>(Landroidx/biometric/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/FingerprintDialogFragment$3;->this$0:Landroidx/biometric/l;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Integer;)V
    .locals 9

    .line 2
    iget-object v0, p0, Landroidx/biometric/FingerprintDialogFragment$3;->this$0:Landroidx/biometric/l;

    iget-object v1, v0, Landroidx/biometric/l;->a:Landroid/os/Handler;

    iget-object v0, v0, Landroidx/biometric/l;->b:Landroidx/biometric/l$a;

    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 3
    iget-object v0, p0, Landroidx/biometric/FingerprintDialogFragment$3;->this$0:Landroidx/biometric/l;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 4
    iget-object v2, v0, Landroidx/biometric/l;->f:Landroid/widget/ImageView;

    const/4 v3, 0x2

    if-nez v2, :cond_0

    goto :goto_4

    .line 5
    :cond_0
    iget-object v2, v0, Landroidx/biometric/l;->c:Landroidx/biometric/BiometricViewModel;

    invoke-virtual {v2}, Landroidx/biometric/BiometricViewModel;->getFingerprintDialogPreviousState()I

    move-result v2

    .line 6
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v4

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    const v7, 0x7f080497

    if-nez v2, :cond_2

    if-ne v1, v5, :cond_2

    goto :goto_0

    :cond_2
    if-ne v2, v5, :cond_3

    if-ne v1, v3, :cond_3

    const v7, 0x7f080496

    goto :goto_0

    :cond_3
    if-ne v2, v3, :cond_4

    if-ne v1, v5, :cond_4

    goto :goto_0

    :cond_4
    if-ne v2, v5, :cond_5

    const/4 v8, 0x3

    if-ne v1, v8, :cond_5

    .line 7
    :goto_0
    invoke-virtual {v4, v7}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v6

    :cond_5
    :goto_1
    if-nez v6, :cond_6

    goto :goto_4

    .line 8
    :cond_6
    iget-object v4, v0, Landroidx/biometric/l;->f:Landroid/widget/ImageView;

    invoke-virtual {v4, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    if-nez v2, :cond_7

    if-ne v1, v5, :cond_7

    goto :goto_3

    :cond_7
    if-ne v2, v5, :cond_8

    if-ne v1, v3, :cond_8

    goto :goto_2

    :cond_8
    if-ne v2, v3, :cond_9

    if-ne v1, v5, :cond_9

    .line 9
    :goto_2
    invoke-static {v6}, Landroidx/biometric/l$c;->a(Landroid/graphics/drawable/Drawable;)V

    .line 10
    :cond_9
    :goto_3
    iget-object v0, v0, Landroidx/biometric/l;->c:Landroidx/biometric/BiometricViewModel;

    invoke-virtual {v0, v1}, Landroidx/biometric/BiometricViewModel;->setFingerprintDialogPreviousState(I)V

    .line 11
    :goto_4
    iget-object v0, p0, Landroidx/biometric/FingerprintDialogFragment$3;->this$0:Landroidx/biometric/l;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    .line 12
    iget-object v1, v0, Landroidx/biometric/l;->g:Landroid/widget/TextView;

    if-eqz v1, :cond_b

    if-ne p1, v3, :cond_a

    .line 13
    iget p1, v0, Landroidx/biometric/l;->d:I

    goto :goto_5

    :cond_a
    iget p1, v0, Landroidx/biometric/l;->e:I

    :goto_5
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 14
    :cond_b
    iget-object p0, p0, Landroidx/biometric/FingerprintDialogFragment$3;->this$0:Landroidx/biometric/l;

    iget-object p1, p0, Landroidx/biometric/l;->a:Landroid/os/Handler;

    iget-object p0, p0, Landroidx/biometric/l;->b:Landroidx/biometric/l$a;

    const-wide/16 v0, 0x7d0

    invoke-virtual {p1, p0, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Landroidx/biometric/FingerprintDialogFragment$3;->onChanged(Ljava/lang/Integer;)V

    return-void
.end method
