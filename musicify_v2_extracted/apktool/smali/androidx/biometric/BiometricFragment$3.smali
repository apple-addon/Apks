.class Landroidx/biometric/BiometricFragment$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/CharSequence;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Landroidx/biometric/f;


# direct methods
.method public constructor <init>(Landroidx/biometric/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/BiometricFragment$3;->this$0:Landroidx/biometric/f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/CharSequence;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 2
    iget-object p1, p0, Landroidx/biometric/BiometricFragment$3;->this$0:Landroidx/biometric/f;

    .line 3
    invoke-virtual {p1}, Landroidx/biometric/f;->d1()V

    .line 4
    iget-object p0, p0, Landroidx/biometric/BiometricFragment$3;->this$0:Landroidx/biometric/f;

    iget-object p0, p0, Landroidx/biometric/f;->a:Landroidx/biometric/BiometricViewModel;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroidx/biometric/BiometricViewModel;->setAuthenticationError(Landroidx/biometric/b;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/CharSequence;

    invoke-virtual {p0, p1}, Landroidx/biometric/BiometricFragment$3;->onChanged(Ljava/lang/CharSequence;)V

    return-void
.end method
