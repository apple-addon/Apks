.class public abstract Lׅ/x00;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public final B:Landroid/content/Context;

.field public final А:Lcom/google/android/material/internal/CheckableImageButton;

.field public final В:Lcom/google/android/material/textfield/TextInputLayout;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lׅ/x00;->B:Landroid/content/Context;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 13
    .line 14
    iput-object p1, p0, Lׅ/x00;->А:Lcom/google/android/material/internal/CheckableImageButton;

    .line 15
    .line 16
    iput p2, p0, Lׅ/x00;->A:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public B(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public А(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract В()V
.end method
