.class public final Lru/rustore/sdk/pay/internal/o6;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/text/TextWatcher;


# instance fields
.field public final a:Lcom/google/android/material/textfield/TextInputLayout;

.field public final b:I


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/o6;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 5
    .line 6
    iput p2, p0, Lru/rustore/sdk/pay/internal/o6;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/o6;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p2, ""

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/google/android/material/textfield/TextInputLayout;->О(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/o6;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iget p2, p0, Lru/rustore/sdk/pay/internal/o6;->b:I

    .line 17
    .line 18
    iget p3, p1, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 19
    .line 20
    if-eq p3, p2, :cond_2

    .line 21
    .line 22
    iput p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 25
    .line 26
    .line 27
    :cond_2
    :goto_1
    return-void
.end method
