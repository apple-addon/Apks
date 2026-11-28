.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b0;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/google/android/material/datepicker/r;

    .line 9
    .line 10
    iget-object p1, p0, Lcom/google/android/material/datepicker/r;->c0:Landroid/widget/Button;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/android/material/datepicker/r;->d1()Lcom/google/android/material/datepicker/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lcom/google/android/material/datepicker/d;->U()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/google/android/material/datepicker/r;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/google/android/material/internal/CheckableImageButton;->toggle()V

    .line 26
    .line 27
    .line 28
    iget p1, p0, Lcom/google/android/material/datepicker/r;->H:I

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    if-ne p1, v0, :cond_0

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    :cond_0
    iput v0, p0, Lcom/google/android/material/datepicker/r;->H:I

    .line 35
    .line 36
    iget-object p1, p0, Lcom/google/android/material/datepicker/r;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/r;->h1(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/android/material/datepicker/r;->g1()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b0;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Loi/a;

    .line 48
    .line 49
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
