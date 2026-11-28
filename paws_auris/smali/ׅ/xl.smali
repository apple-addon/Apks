.class public final Lׅ/xl;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic B:Lׅ/x00;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/x00;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/xl;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/xl;->B:Lׅ/x00;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/xl;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/xl;->B:Lׅ/x00;

    .line 7
    .line 8
    check-cast p1, Lׅ/jy;

    .line 9
    .line 10
    iget-object v0, p1, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, Landroid/view/View;->setActivated(Z)V

    .line 15
    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-virtual {p1, p2}, Lׅ/jy;->X(Z)V

    .line 21
    .line 22
    .line 23
    iput-boolean p2, p1, Lׅ/jy;->у:Z

    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :pswitch_0
    iget-object p1, p0, Lׅ/xl;->B:Lׅ/x00;

    .line 27
    .line 28
    check-cast p1, Lׅ/cm;

    .line 29
    .line 30
    invoke-static {p1}, Lׅ/cm;->A(Lׅ/cm;)Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    invoke-virtual {p1, p2}, Lׅ/cm;->х(Z)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
