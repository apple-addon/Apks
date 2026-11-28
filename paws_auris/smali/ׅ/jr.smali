.class public final Lׅ/jr;
.super Lׅ/x00;
.source "_"


# instance fields
.field public final synthetic х:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;II)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/jr;->х:I

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lׅ/x00;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/jr;->х:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v1}, Lcom/google/android/material/textfield/TextInputLayout;->С(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->H(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget v0, p0, Lׅ/x00;->A:I

    .line 25
    .line 26
    iget-object v1, p0, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lcom/google/android/material/textfield/TextInputLayout;->Р(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Lcom/google/android/material/textfield/TextInputLayout;->С(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Lcom/google/android/material/textfield/TextInputLayout;->С(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
